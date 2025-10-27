package com.parse;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Looper;
import android.os.SystemClock;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.keywords.DateTime;
import com.parse.ConnectivityNotifier;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* loaded from: classes.dex */
class PushConnection {
    private static final int CONNECT_TIMEOUT_MS = 40000;
    private static final long MAX_RETRY_DELAY_MS = 300000;
    private static final long MIN_RETRY_DELAY_MS = 15000;
    private static final double RETRY_MULT_FACTOR_MAX = 2.0d;
    private static final double RETRY_MULT_FACTOR_MIN = 1.5d;
    private static final String TAG = "com.parse.PushConnection";
    private static StateTransitionListener stateTransitionListener;
    private final String host;
    private final int port;
    private final Service service;
    static long KEEP_ALIVE_INTERVAL = 900000;
    static long KEEP_ALIVE_ACK_INTERVAL = DateTime.TicksPerMinute;
    static boolean ENABLE_QUICK_ACK_CHECK = true;
    static boolean ENABLE_RETRY_DELAY = true;
    private final ExecutorService executor = java.util.concurrent.Executors.newSingleThreadExecutor();
    private final EventSet eventSet = new EventSet();
    private final AtomicLong lastReadTime = new AtomicLong();

    private enum Event {
        START,
        STOP,
        CONNECTIVITY_CHANGED,
        KEEP_ALIVE_ERROR,
        READ_ERROR
    }

    public interface StateTransitionListener {
        void onStateChange(PushConnection pushConnection, State state, State state2);
    }

    public PushConnection(Service service, String host, int port) {
        this.service = service;
        this.host = host;
        this.port = port;
        this.executor.execute(new WaitStartState());
    }

    public synchronized void start() {
        this.eventSet.signalEvent(Event.START);
    }

    public synchronized void stop() {
        this.eventSet.signalEvent(Event.STOP);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean writeLine(Socket socket, String string) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            throw new Error("Wrote to push socket on main thread.");
        }
        try {
            OutputStream stream = socket.getOutputStream();
            stream.write((string + Common.CRLF).getBytes("UTF-8"));
            stream.flush();
            return true;
        } catch (IOException e) {
            Parse.logV(TAG, "PushConnection write failed: " + string + " due to exception: " + e);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void closeSocket(Socket socket) {
        try {
            socket.shutdownInput();
            socket.close();
        } catch (IOException e) {
        }
    }

    public static void setStateTransitionListener(StateTransitionListener listener) {
        synchronized (PushConnection.class) {
            stateTransitionListener = listener;
        }
    }

    public abstract class State implements Runnable {
        public abstract State runState();

        public State() {
        }

        @Override // java.lang.Runnable
        public void run() {
            State nextState = runState();
            synchronized (PushConnection.class) {
                if (PushConnection.stateTransitionListener != null) {
                    PushConnection.stateTransitionListener.onStateChange(PushConnection.this, this, nextState);
                }
            }
            if (isTerminal()) {
                Parse.logI(PushConnection.TAG, this + " finished and is the terminal state. Thread exiting.");
                PushConnection.this.executor.shutdown();
            } else {
                if (nextState != null) {
                    Parse.logI(PushConnection.TAG, "PushConnection transitioning from " + this + " to " + nextState);
                    PushConnection.this.executor.execute(nextState);
                    return;
                }
                throw new NullPointerException(this + " tried to transition to null state.");
            }
        }

        public boolean isTerminal() {
            return false;
        }
    }

    public class WaitStartState extends State {
        public WaitStartState() {
            super();
        }

        @Override // com.parse.PushConnection.State
        public State runState() {
            Set<Event> e = PushConnection.this.eventSet.await(Event.START, Event.STOP);
            if (e.contains(Event.STOP)) {
                State nextState = PushConnection.this.new StoppedState();
                return nextState;
            }
            if (!e.contains(Event.START)) {
                return null;
            }
            State nextState2 = PushConnection.this.new ConnectState(0L);
            return nextState2;
        }
    }

    public class ConnectState extends State {
        private long lastDelay;

        public ConnectState(long lastDelay) {
            super();
            this.lastDelay = lastDelay;
        }

        @Override // com.parse.PushConnection.State
        public State runState() {
            boolean connectedAndSentHandshake = false;
            Socket socket = new Socket();
            Throwable t = null;
            try {
                InetSocketAddress address = new InetSocketAddress(PushConnection.this.host, PushConnection.this.port);
                if (address != null) {
                    socket.connect(address, PushConnection.CONNECT_TIMEOUT_MS);
                    socket.setKeepAlive(true);
                    socket.setTcpNoDelay(true);
                    connectedAndSentHandshake = sendHandshake(socket);
                }
            } catch (IOException e) {
                t = e;
            } catch (SecurityException e2) {
                t = e2;
            }
            if (t != null) {
                Parse.logI(PushConnection.TAG, "Failed to connect to push server due to " + t);
            }
            if (!connectedAndSentHandshake) {
                PushConnection.closeSocket(socket);
                return PushConnection.this.new WaitRetryState(nextDelay());
            }
            return PushConnection.this.new ConnectedState(socket);
        }

        private boolean sendHandshake(Socket socket) {
            Task<JSONObject> handshakeTask = PushRouter.getPushRequestJSONAsync();
            try {
                handshakeTask.waitForCompletion();
            } catch (InterruptedException e) {
                Parse.logE(PushConnection.TAG, "Unexpected interruption when waiting for handshake to be sent", e);
            }
            JSONObject request = handshakeTask.getResult();
            if (request != null) {
                boolean success = PushConnection.writeLine(socket, request.toString());
                return success;
            }
            return false;
        }

        private long nextDelay() {
            long delay = (long) (this.lastDelay * (PushConnection.RETRY_MULT_FACTOR_MIN + (Math.random() * 0.5d)));
            return Math.min(Math.max(PushConnection.MIN_RETRY_DELAY_MS, delay), PushConnection.MAX_RETRY_DELAY_MS);
        }
    }

    public class ConnectedState extends State {
        private Socket socket;

        public ConnectedState(Socket socket) {
            super();
            this.socket = socket;
        }

        @Override // com.parse.PushConnection.State
        public State runState() {
            State nextState = null;
            ReachabilityMonitor reachabilityMonitor = new ReachabilityMonitor();
            KeepAliveMonitor keepAliveMonitor = PushConnection.this.new KeepAliveMonitor(this.socket, PushConnection.KEEP_ALIVE_INTERVAL);
            ReaderThread readerThread = PushConnection.this.new ReaderThread(this.socket);
            reachabilityMonitor.register();
            keepAliveMonitor.register();
            readerThread.start();
            while (nextState == null) {
                Set<Event> e = PushConnection.this.eventSet.await(Event.STOP, Event.CONNECTIVITY_CHANGED, Event.KEEP_ALIVE_ERROR, Event.READ_ERROR);
                if (e.contains(Event.STOP)) {
                    nextState = PushConnection.this.new StoppedState();
                } else if (e.contains(Event.READ_ERROR) || e.contains(Event.KEEP_ALIVE_ERROR) || e.contains(Event.CONNECTIVITY_CHANGED)) {
                    nextState = PushConnection.this.new WaitRetryState(0L);
                }
            }
            reachabilityMonitor.unregister();
            keepAliveMonitor.unregister();
            readerThread.stopReading();
            PushConnection.closeSocket(this.socket);
            PushConnection.this.eventSet.removeEvents(Event.CONNECTIVITY_CHANGED, Event.KEEP_ALIVE_ERROR, Event.READ_ERROR);
            return nextState;
        }
    }

    public class WaitRetryState extends State {
        private long delay;

        public WaitRetryState(long delay) {
            super();
            this.delay = delay;
        }

        public long getDelay() {
            return this.delay;
        }

        @Override // com.parse.PushConnection.State
        public State runState() throws Throwable {
            PushConnection.this.eventSet.removeEvents(Event.START);
            long actualDelay = this.delay;
            if (!PushConnection.ENABLE_RETRY_DELAY) {
                actualDelay = 0;
            }
            Set<Event> e = PushConnection.this.eventSet.timedAwait(actualDelay, Event.STOP, Event.START);
            if (e.contains(Event.STOP)) {
                State nextState = PushConnection.this.new StoppedState();
                return nextState;
            }
            if (e.contains(Event.START)) {
                State nextState2 = PushConnection.this.new ConnectState(0L);
                return nextState2;
            }
            State nextState3 = PushConnection.this.new ConnectState(this.delay);
            return nextState3;
        }
    }

    public class StoppedState extends State {
        public StoppedState() {
            super();
        }

        @Override // com.parse.PushConnection.State
        public State runState() {
            return null;
        }

        @Override // com.parse.PushConnection.State
        public boolean isTerminal() {
            return true;
        }
    }

    private class ReachabilityMonitor {
        private ConnectivityNotifier.ConnectivityListener listener;
        private boolean unregistered;

        private ReachabilityMonitor() {
        }

        public void register() {
            this.listener = new ConnectivityNotifier.ConnectivityListener() { // from class: com.parse.PushConnection.ReachabilityMonitor.1
                @Override // com.parse.ConnectivityNotifier.ConnectivityListener
                public void networkConnectivityStatusChanged(Intent intent) {
                    synchronized (ReachabilityMonitor.this) {
                        if (!ReachabilityMonitor.this.unregistered) {
                            PushConnection.this.eventSet.signalEvent(Event.CONNECTIVITY_CHANGED);
                        }
                    }
                }
            };
            ConnectivityNotifier.getNotifier().addListener(this.listener, PushConnection.this.service);
        }

        public void unregister() {
            ConnectivityNotifier.getNotifier().removeListener(this.listener);
            synchronized (this) {
                this.unregistered = true;
            }
        }
    }

    private class KeepAliveMonitor {
        private PendingIntent broadcast;
        private final long interval;
        private Task<Void> keepAliveTask;
        private AlarmManager manager;
        private BroadcastReceiver readReceiver;
        private final Socket socket;
        private boolean unregistered;
        private BroadcastReceiver writeReceiver;

        public KeepAliveMonitor(Socket socket, long interval) {
            this.socket = socket;
            this.interval = interval;
        }

        public void register() {
            final Context appContext = Parse.applicationContext;
            String packageName = appContext.getPackageName();
            final Intent readIntent = new Intent("com.parse.PushConnection.readKeepAlive");
            readIntent.setPackage(packageName);
            readIntent.addCategory(packageName);
            Intent writeIntent = new Intent("com.parse.PushConnection.writeKeepAlive");
            writeIntent.setPackage(packageName);
            writeIntent.addCategory(packageName);
            this.manager = (AlarmManager) appContext.getSystemService("alarm");
            PendingIntent oldReadBroadcast = PendingIntent.getBroadcast(appContext, 0, readIntent, 0);
            this.manager.cancel(oldReadBroadcast);
            oldReadBroadcast.cancel();
            this.broadcast = PendingIntent.getBroadcast(appContext, 0, writeIntent, 0);
            this.manager.cancel(this.broadcast);
            long start = SystemClock.elapsedRealtime();
            this.manager.setInexactRepeating(2, start, this.interval, this.broadcast);
            this.readReceiver = new BroadcastReceiver() { // from class: com.parse.PushConnection.KeepAliveMonitor.1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    long delta = SystemClock.elapsedRealtime() - PushConnection.this.lastReadTime.get();
                    if (delta > PushConnection.KEEP_ALIVE_ACK_INTERVAL * 2) {
                        Parse.logV(PushConnection.TAG, "Keep alive failure: last read was " + delta + " ms ago.");
                        KeepAliveMonitor.this.signalKeepAliveFailure();
                    }
                }
            };
            this.writeReceiver = new BroadcastReceiver() { // from class: com.parse.PushConnection.KeepAliveMonitor.2
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    final ParseWakeLock wl = ParseWakeLock.acquireNewWakeLock(PushConnection.this.service, 1, "push-keep-alive", 20000L);
                    if (KeepAliveMonitor.this.keepAliveTask == null) {
                        KeepAliveMonitor.this.keepAliveTask = Task.forResult(null).makeVoid();
                    }
                    KeepAliveMonitor.this.keepAliveTask = KeepAliveMonitor.this.keepAliveTask.continueWith(new Continuation<Void, Void>() { // from class: com.parse.PushConnection.KeepAliveMonitor.2.1
                        @Override // com.parse.Continuation
                        public Void then(Task<Void> task) {
                            if (!PushConnection.writeLine(KeepAliveMonitor.this.socket, "{}")) {
                                KeepAliveMonitor.this.signalKeepAliveFailure();
                            }
                            boolean quickAckCheckSucceeded = false;
                            if (PushConnection.ENABLE_QUICK_ACK_CHECK) {
                                try {
                                    Thread.sleep(2500L);
                                } catch (InterruptedException e) {
                                }
                                long delta = SystemClock.elapsedRealtime() - PushConnection.this.lastReadTime.get();
                                quickAckCheckSucceeded = delta <= 2 * 2500;
                            }
                            if (!quickAckCheckSucceeded) {
                                PendingIntent pendingIntent = PendingIntent.getBroadcast(appContext, System.identityHashCode(this), readIntent, 1342177280);
                                KeepAliveMonitor.this.manager.set(2, SystemClock.elapsedRealtime() + PushConnection.KEEP_ALIVE_ACK_INTERVAL, pendingIntent);
                            } else {
                                Parse.logV(PushConnection.TAG, "Keep alive ack was received quickly.");
                            }
                            wl.release();
                            return null;
                        }
                    }, ParseCommand.NETWORK_EXECUTOR);
                }
            };
            IntentFilter readFilter = new IntentFilter("com.parse.PushConnection.readKeepAlive");
            readFilter.addCategory(packageName);
            appContext.registerReceiver(this.readReceiver, readFilter);
            IntentFilter writeFilter = new IntentFilter("com.parse.PushConnection.writeKeepAlive");
            writeFilter.addCategory(packageName);
            appContext.registerReceiver(this.writeReceiver, writeFilter);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized void signalKeepAliveFailure() {
            if (!this.unregistered) {
                PushConnection.this.eventSet.signalEvent(Event.KEEP_ALIVE_ERROR);
            }
        }

        public void unregister() {
            Parse.applicationContext.unregisterReceiver(this.readReceiver);
            Parse.applicationContext.unregisterReceiver(this.writeReceiver);
            this.manager.cancel(this.broadcast);
            this.broadcast.cancel();
            synchronized (this) {
                this.unregistered = true;
            }
        }
    }

    private class ReaderThread extends Thread {
        private Socket socket;
        private boolean stopped = false;

        public ReaderThread(Socket socket) {
            this.socket = socket;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            BufferedReader reader = null;
            try {
                BufferedReader reader2 = new BufferedReader(new InputStreamReader(this.socket.getInputStream()));
                reader = reader2;
            } catch (IOException e) {
            }
            if (reader != null) {
                runReaderLoop(reader);
                try {
                    reader.close();
                } catch (IOException e2) {
                }
            }
            synchronized (this) {
                if (!this.stopped) {
                    PushConnection.this.eventSet.signalEvent(Event.READ_ERROR);
                }
            }
        }

        private void runReaderLoop(BufferedReader reader) {
            while (true) {
                String line = null;
                try {
                    line = reader.readLine();
                    PushConnection.this.lastReadTime.set(SystemClock.elapsedRealtime());
                } catch (IOException e) {
                }
                if (line != null) {
                    JSONTokener tokener = new JSONTokener(line);
                    JSONObject message = null;
                    try {
                        JSONObject message2 = new JSONObject(tokener);
                        message = message2;
                    } catch (JSONException e2) {
                        Parse.logE(PushConnection.TAG, "bad json: " + line, e2);
                    }
                    if (message != null) {
                        JSONObject pushData = message;
                        PushRouter.handlePpnsPushAsync(pushData);
                    }
                    synchronized (this) {
                        if (this.stopped) {
                            return;
                        }
                    }
                } else {
                    return;
                }
            }
        }

        public void stopReading() {
            synchronized (this) {
                this.stopped = true;
            }
        }
    }

    private static class EventSet {
        private final Condition condition;
        private final Lock lock;
        private final HashSet<Event> signaledEvents;

        private EventSet() {
            this.lock = new ReentrantLock();
            this.condition = this.lock.newCondition();
            this.signaledEvents = new HashSet<>();
        }

        public void signalEvent(Event event) {
            this.lock.lock();
            try {
                this.signaledEvents.add(event);
                this.condition.signalAll();
            } finally {
                this.lock.unlock();
            }
        }

        public void removeEvents(Event... eventsToRemove) {
            this.lock.lock();
            try {
                for (Event e : eventsToRemove) {
                    this.signaledEvents.remove(e);
                }
            } finally {
                this.lock.unlock();
            }
        }

        public Set<Event> await(Event... eventsToAwait) {
            return timedAwait(Long.MAX_VALUE, eventsToAwait);
        }

        public Set<Event> timedAwait(long timeoutMs, Event... eventsToAwait) throws Throwable {
            long delta;
            Set<Event> e = Collections.EMPTY_SET;
            Set<Event> toAwait = new HashSet<>(Arrays.asList(eventsToAwait));
            long startMs = SystemClock.elapsedRealtime();
            boolean awaitForever = timeoutMs == Long.MAX_VALUE;
            this.lock.lock();
            while (true) {
                try {
                    Set<Event> set = e;
                    delta = SystemClock.elapsedRealtime() - startMs;
                    e = new HashSet<>(toAwait);
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    e.retainAll(this.signaledEvents);
                    this.signaledEvents.removeAll(toAwait);
                    if (e.size() != 0 || (!awaitForever && delta >= timeoutMs)) {
                        break;
                    }
                    if (awaitForever) {
                        this.condition.awaitUninterruptibly();
                    } else {
                        try {
                            this.condition.await(timeoutMs - delta, TimeUnit.MILLISECONDS);
                        } catch (InterruptedException e2) {
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    this.lock.unlock();
                    throw th;
                }
            }
            this.lock.unlock();
            return e;
        }
    }
}
