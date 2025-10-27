package com.parse;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import com.parse.ConnectivityNotifier;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
class ParseCommandCache {
    private static final String TAG = "com.parse.ParseCommandCache";
    private static int filenameCounter = 0;
    private static Object lock = new Object();
    private File cachePath;
    private Logger log;
    private Object runningLock;
    private boolean unprocessedCommandsExist;
    private int timeoutMaxRetries = 5;
    private double timeoutRetryWaitSeconds = 600.0d;
    private int maxCacheSizeBytes = 10485760;
    private HashMap<File, Task<Object>.TaskCompletionSource> pendingTasks = new HashMap<>();
    private TestHelper testHelper = null;
    private ConnectivityNotifier.ConnectivityListener connectivityListener = new ConnectivityNotifier.ConnectivityListener() { // from class: com.parse.ParseCommandCache.1
        @Override // com.parse.ConnectivityNotifier.ConnectivityListener
        public void networkConnectivityStatusChanged(Intent intent) {
            boolean connectionLost = intent.getBooleanExtra("noConnectivity", false);
            if (connectionLost) {
                ParseCommandCache.this.setConnected(false);
            } else {
                ParseCommandCache.this.setConnected(ConnectivityNotifier.getNotifier().isConnected());
            }
        }
    };
    private boolean connected = false;
    private boolean shouldStop = false;
    private boolean running = false;

    public ParseCommandCache(Context context) {
        lock = new Object();
        this.runningLock = new Object();
        this.log = Logger.getLogger(TAG);
        File parseDir = Parse.getParseDir();
        this.cachePath = new File(parseDir, "CommandCache");
        this.cachePath.mkdirs();
        if (Parse.hasPermission("android.permission.ACCESS_NETWORK_STATE")) {
            setConnected(ConnectivityNotifier.getNotifier().isConnected());
            ConnectivityNotifier.getNotifier().addListener(this.connectivityListener, context);
            resume();
        }
    }

    public void setTimeoutMaxRetries(int tries) {
        synchronized (lock) {
            this.timeoutMaxRetries = tries;
        }
    }

    public void setTimeoutRetryWaitSeconds(double seconds) {
        synchronized (lock) {
            this.timeoutRetryWaitSeconds = seconds;
        }
    }

    public void setMaxCacheSizeBytes(int bytes) {
        synchronized (lock) {
            this.maxCacheSizeBytes = bytes;
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.parse.ParseCommandCache$2] */
    public void resume() {
        synchronized (this.runningLock) {
            if (!this.running) {
                new Thread("ParseCommandCache.runLoop()") { // from class: com.parse.ParseCommandCache.2
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        ParseCommandCache.this.runLoop();
                    }
                }.start();
                try {
                    this.runningLock.wait();
                } catch (InterruptedException e) {
                    synchronized (lock) {
                        this.shouldStop = true;
                        lock.notifyAll();
                    }
                }
            }
        }
    }

    public void pause() {
        synchronized (this.runningLock) {
            if (this.running) {
                synchronized (lock) {
                    this.shouldStop = true;
                    lock.notifyAll();
                }
            }
            while (this.running) {
                try {
                    this.runningLock.wait();
                } catch (InterruptedException e) {
                }
            }
        }
    }

    private void removeFile(File file) {
        synchronized (lock) {
            this.pendingTasks.remove(file);
            InputStream input = null;
            try {
                InputStream input2 = new BufferedInputStream(new FileInputStream(file));
                try {
                    ByteArrayOutputStream buffer = new ByteArrayOutputStream();
                    byte[] temp = new byte[1024];
                    while (true) {
                        int read = input2.read(temp);
                        if (read <= 0) {
                            break;
                        } else {
                            buffer.write(temp, 0, read);
                        }
                    }
                    JSONObject json = new JSONObject(buffer.toString("UTF-8"));
                    try {
                        ParseCommand command = new ParseCommand(json);
                        command.releaseLocalIds();
                        if (input2 != null) {
                            try {
                                input2.close();
                            } catch (IOException e) {
                            }
                        }
                    } catch (Exception e2) {
                        input = input2;
                        if (input != null) {
                            try {
                                input.close();
                            } catch (IOException e3) {
                            }
                        }
                        file.delete();
                    } catch (Throwable th) {
                        th = th;
                        input = input2;
                        if (input != null) {
                            try {
                                input.close();
                            } catch (IOException e4) {
                            }
                        }
                        throw th;
                    }
                } catch (Exception e5) {
                    input = input2;
                } catch (Throwable th2) {
                    th = th2;
                    input = input2;
                }
            } catch (Exception e6) {
            } catch (Throwable th3) {
                th = th3;
            }
            file.delete();
        }
    }

    void simulateReboot() {
        synchronized (lock) {
            this.pendingTasks.clear();
        }
    }

    void fakeObjectUpdate() {
        if (this.testHelper != null) {
            this.testHelper.notify(3);
            this.testHelper.notify(1);
            this.testHelper.notify(5);
        }
    }

    public Task<Object> runEventuallyAsync(ParseCommand command, ParseObject object) {
        Parse.requirePermission("android.permission.ACCESS_NETWORK_STATE");
        return runEventuallyInternalAsync(command, false, object);
    }

    private Task<Object> runEventuallyInternalAsync(ParseCommand command, boolean preferOldest, ParseObject object) {
        Task<Object>.TaskCompletionSource tcs = Task.create();
        if (object != null) {
            try {
                if (object.getObjectId() == null) {
                    command.setLocalId(object.getOrCreateLocalId());
                }
            } catch (UnsupportedEncodingException e) {
                if (5 >= Parse.getLogLevel()) {
                    this.log.log(Level.WARNING, "UTF-8 isn't supported.  This shouldn't happen.", (Throwable) e);
                }
                if (this.testHelper != null) {
                    this.testHelper.notify(4);
                }
                return Task.forResult(null);
            }
        }
        JSONObject jsonObject = command.toJSONObject();
        byte[] json = jsonObject.toString().getBytes("UTF-8");
        if (json.length > this.maxCacheSizeBytes) {
            if (5 >= Parse.getLogLevel()) {
                this.log.warning("Unable to save command for later because it's too big.");
            }
            if (this.testHelper != null) {
                this.testHelper.notify(4);
            }
            return Task.forResult(null);
        }
        synchronized (lock) {
            try {
                try {
                    String[] fileNames = this.cachePath.list();
                    if (fileNames != null) {
                        Arrays.sort(fileNames);
                        int size = 0;
                        for (String fileName : fileNames) {
                            size += (int) new File(this.cachePath, fileName).length();
                        }
                        int size2 = size + json.length;
                        if (size2 > this.maxCacheSizeBytes) {
                            if (preferOldest) {
                                if (5 >= Parse.getLogLevel()) {
                                    this.log.warning("Unable to save command for later because storage is full.");
                                }
                                return Task.forResult(null);
                            }
                            if (5 >= Parse.getLogLevel()) {
                                this.log.warning("Deleting old commands to make room in command cache.");
                            }
                            for (int indexToDelete = 0; size2 > this.maxCacheSizeBytes && indexToDelete < fileNames.length; indexToDelete++) {
                                File file = new File(this.cachePath, fileNames[indexToDelete]);
                                size2 -= (int) file.length();
                                removeFile(file);
                            }
                        }
                    }
                    String prefix1 = Long.toHexString(System.currentTimeMillis());
                    if (prefix1.length() < 16) {
                        char[] zeroes = new char[16 - prefix1.length()];
                        Arrays.fill(zeroes, '0');
                        prefix1 = new String(zeroes) + prefix1;
                    }
                    int i = filenameCounter;
                    filenameCounter = i + 1;
                    String prefix2 = Integer.toHexString(i);
                    if (prefix2.length() < 8) {
                        char[] zeroes2 = new char[8 - prefix2.length()];
                        Arrays.fill(zeroes2, '0');
                        prefix2 = new String(zeroes2) + prefix2;
                    }
                    String prefix = "CachedCommand_" + prefix1 + "_" + prefix2 + "_";
                    File path = File.createTempFile(prefix, "", this.cachePath);
                    this.pendingTasks.put(path, tcs);
                    command.retainLocalIds();
                    OutputStream output = new BufferedOutputStream(new FileOutputStream(path));
                    output.write(json);
                    output.close();
                    if (this.testHelper != null) {
                        this.testHelper.notify(3);
                    }
                    this.unprocessedCommandsExist = true;
                } catch (IOException e2) {
                    if (5 >= Parse.getLogLevel()) {
                        this.log.log(Level.WARNING, "Unable to save command for later.", (Throwable) e2);
                    }
                    lock.notifyAll();
                }
                return tcs.getTask();
            } finally {
                lock.notifyAll();
            }
        }
    }

    public int pendingCount() {
        int length;
        synchronized (lock) {
            String[] files = this.cachePath.list();
            length = files == null ? 0 : files.length;
        }
        return length;
    }

    public void clear() {
        synchronized (lock) {
            File[] files = this.cachePath.listFiles();
            if (files != null) {
                for (File file : files) {
                    removeFile(file);
                }
                this.pendingTasks.clear();
            }
        }
    }

    public void setConnected(boolean connected) {
        synchronized (lock) {
            if (this.connected != connected) {
                this.connected = connected;
                if (connected) {
                    lock.notifyAll();
                }
            }
        }
    }

    private <T> T waitForTaskWithoutLock(Task<T> task) throws ParseException {
        T t;
        synchronized (lock) {
            final Capture capture = new Capture(false);
            task.continueWith(new Continuation<T, Void>() { // from class: com.parse.ParseCommandCache.3
                @Override // com.parse.Continuation
                public Void then(Task<T> task2) throws Exception {
                    capture.set(true);
                    synchronized (ParseCommandCache.lock) {
                        ParseCommandCache.lock.notifyAll();
                    }
                    return null;
                }
            }, Task.BACKGROUND_EXECUTOR);
            while (!((Boolean) capture.get()).booleanValue()) {
                try {
                    lock.wait();
                } catch (InterruptedException e) {
                    this.shouldStop = true;
                }
            }
            t = (T) Parse.waitForTask(task);
        }
        return t;
    }

    private void maybeRunAllCommandsNow(int retriesRemaining) {
        synchronized (lock) {
            this.unprocessedCommandsExist = false;
            if (this.connected) {
                String[] fileNames = this.cachePath.list();
                if (fileNames == null || fileNames.length == 0) {
                    return;
                }
                Arrays.sort(fileNames);
                for (String fileName : fileNames) {
                    File file = new File(this.cachePath, fileName);
                    InputStream input = null;
                    try {
                        try {
                            InputStream input2 = new BufferedInputStream(new FileInputStream(file));
                            try {
                                ByteArrayOutputStream buffer = new ByteArrayOutputStream();
                                byte[] temp = new byte[1024];
                                while (true) {
                                    int read = input2.read(temp);
                                    if (read <= 0) {
                                        break;
                                    } else {
                                        buffer.write(temp, 0, read);
                                    }
                                }
                                JSONObject json = new JSONObject(buffer.toString("UTF-8"));
                                if (input2 != null) {
                                    try {
                                        input2.close();
                                    } catch (IOException e) {
                                    }
                                }
                                Task<Object>.TaskCompletionSource tcs = this.pendingTasks.containsKey(file) ? this.pendingTasks.get(file) : null;
                                try {
                                    ParseCommand command = new ParseCommand(json);
                                    try {
                                        final String localId = command.getLocalId();
                                        final Task<Object>.TaskCompletionSource taskCompletionSource = tcs;
                                        waitForTaskWithoutLock(command.executeAsync().onSuccess(new Continuation<Object, Void>() { // from class: com.parse.ParseCommandCache.4
                                            @Override // com.parse.Continuation
                                            public Void then(Task<Object> task) throws Exception {
                                                if (taskCompletionSource != null) {
                                                    taskCompletionSource.setResult(task.getResult());
                                                    return null;
                                                }
                                                if (localId != null && (task.getResult() instanceof JSONObject) && ((JSONObject) task.getResult()).has("data") && ((JSONObject) task.getResult()).getJSONObject("data").has("objectId")) {
                                                    String objectId = ((JSONObject) task.getResult()).getJSONObject("data").getString("objectId");
                                                    LocalIdManager.getDefaultInstance().setObjectId(localId, objectId);
                                                    return null;
                                                }
                                                return null;
                                            }
                                        }));
                                        if (tcs != null) {
                                            waitForTaskWithoutLock(tcs.getTask());
                                        }
                                        removeFile(file);
                                        if (this.testHelper != null) {
                                            this.testHelper.notify(1);
                                        }
                                    } catch (ParseException e2) {
                                        if (e2.getCode() != 100) {
                                            if (6 >= Parse.getLogLevel()) {
                                                this.log.log(Level.SEVERE, "Failed to run command.", (Throwable) e2);
                                            }
                                            removeFile(file);
                                            if (this.testHelper != null) {
                                                this.testHelper.notify(2);
                                            }
                                        } else if (retriesRemaining > 0) {
                                            if (4 >= Parse.getLogLevel()) {
                                                this.log.info("Network timeout in command cache. Waiting for " + this.timeoutRetryWaitSeconds + " seconds and then retrying " + retriesRemaining + " times.");
                                            }
                                            long currentTime = System.currentTimeMillis();
                                            long waitUntil = currentTime + ((long) (this.timeoutRetryWaitSeconds * 1000.0d));
                                            while (currentTime < waitUntil) {
                                                if (!this.connected || this.shouldStop) {
                                                    if (4 >= Parse.getLogLevel()) {
                                                        this.log.info("Aborting wait because runEventually thread should stop.");
                                                    }
                                                    return;
                                                } else {
                                                    try {
                                                        lock.wait(waitUntil - currentTime);
                                                    } catch (InterruptedException e3) {
                                                        this.shouldStop = true;
                                                    }
                                                    currentTime = System.currentTimeMillis();
                                                    if (currentTime < waitUntil - ((long) (this.timeoutRetryWaitSeconds * 1000.0d))) {
                                                        currentTime = waitUntil - ((long) (this.timeoutRetryWaitSeconds * 1000.0d));
                                                    }
                                                }
                                            }
                                            maybeRunAllCommandsNow(retriesRemaining - 1);
                                        }
                                    }
                                } catch (JSONException e4) {
                                    if (6 >= Parse.getLogLevel()) {
                                        this.log.log(Level.SEVERE, "Unable to create ParseCommand from JSON.", (Throwable) e4);
                                    }
                                    removeFile(file);
                                }
                            } catch (FileNotFoundException e5) {
                                e = e5;
                                input = input2;
                                if (6 >= Parse.getLogLevel()) {
                                    this.log.log(Level.SEVERE, "File disappeared from cache while being read.", (Throwable) e);
                                }
                                if (input != null) {
                                    try {
                                        input.close();
                                    } catch (IOException e6) {
                                    }
                                }
                            } catch (IOException e7) {
                                e = e7;
                                input = input2;
                                if (6 >= Parse.getLogLevel()) {
                                    this.log.log(Level.SEVERE, "Unable to read contents of file in cache.", (Throwable) e);
                                }
                                removeFile(file);
                                if (input != null) {
                                    try {
                                        input.close();
                                    } catch (IOException e8) {
                                    }
                                }
                            } catch (JSONException e9) {
                                e = e9;
                                input = input2;
                                if (6 >= Parse.getLogLevel()) {
                                    this.log.log(Level.SEVERE, "Error parsing JSON found in cache.", (Throwable) e);
                                }
                                removeFile(file);
                                if (input != null) {
                                    try {
                                        input.close();
                                    } catch (IOException e10) {
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                                input = input2;
                                if (input != null) {
                                    try {
                                        input.close();
                                    } catch (IOException e11) {
                                    }
                                }
                                throw th;
                            }
                        } catch (FileNotFoundException e12) {
                            e = e12;
                        } catch (IOException e13) {
                            e = e13;
                        } catch (JSONException e14) {
                            e = e14;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void runLoop() {
        boolean shouldRun;
        if (4 >= Parse.getLogLevel()) {
            this.log.info("Parse command cache has started processing queued commands.");
        }
        synchronized (this.runningLock) {
            if (!this.running) {
                this.running = true;
                this.runningLock.notifyAll();
                synchronized (lock) {
                    shouldRun = (this.shouldStop || Thread.interrupted()) ? false : true;
                }
                while (shouldRun) {
                    synchronized (lock) {
                        try {
                            try {
                                maybeRunAllCommandsNow(this.timeoutMaxRetries);
                                if (!this.shouldStop) {
                                    try {
                                        if (!this.unprocessedCommandsExist) {
                                            lock.wait();
                                        }
                                    } catch (InterruptedException e) {
                                        this.shouldStop = true;
                                    }
                                }
                                shouldRun = !this.shouldStop;
                            } catch (Throwable th) {
                                if (!this.shouldStop) {
                                }
                                throw th;
                            }
                        } catch (Exception e2) {
                            if (6 >= Parse.getLogLevel()) {
                                this.log.log(Level.SEVERE, "saveEventually thread had an error.", (Throwable) e2);
                            }
                            shouldRun = !this.shouldStop;
                        }
                    }
                }
                synchronized (this.runningLock) {
                    this.running = false;
                    this.runningLock.notifyAll();
                }
                if (4 >= Parse.getLogLevel()) {
                    this.log.info("saveEventually thread has stopped processing commands.");
                }
            }
        }
    }

    public TestHelper getTestHelper() {
        if (this.testHelper == null) {
            this.testHelper = new TestHelper();
        }
        return this.testHelper;
    }

    public class TestHelper {
        public static final int COMMAND_ENQUEUED = 3;
        public static final int COMMAND_FAILED = 2;
        public static final int COMMAND_NOT_ENQUEUED = 4;
        public static final int COMMAND_SUCCESSFUL = 1;
        private static final int MAX_EVENTS = 1000;
        public static final int OBJECT_REMOVED = 6;
        public static final int OBJECT_UPDATED = 5;

        @SuppressLint({"UseSparseArrays"})
        private HashMap<Integer, Semaphore> events;

        private TestHelper() {
            this.events = new HashMap<>();
            clear();
        }

        public void clear() {
            this.events.clear();
            this.events.put(1, new Semaphore(MAX_EVENTS));
            this.events.put(2, new Semaphore(MAX_EVENTS));
            this.events.put(3, new Semaphore(MAX_EVENTS));
            this.events.put(4, new Semaphore(MAX_EVENTS));
            this.events.put(5, new Semaphore(MAX_EVENTS));
            this.events.put(6, new Semaphore(MAX_EVENTS));
            Iterator i$ = this.events.keySet().iterator();
            while (i$.hasNext()) {
                int event = i$.next().intValue();
                this.events.get(Integer.valueOf(event)).acquireUninterruptibly(MAX_EVENTS);
            }
        }

        public int unexpectedEvents() {
            int sum = 0;
            Iterator i$ = this.events.keySet().iterator();
            while (i$.hasNext()) {
                int event = i$.next().intValue();
                sum += this.events.get(Integer.valueOf(event)).availablePermits();
            }
            return sum;
        }

        public void notify(int event) {
            this.events.get(Integer.valueOf(event)).release();
        }

        public boolean waitFor(int event) {
            try {
                return this.events.get(Integer.valueOf(event)).tryAcquire(5000L, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e) {
                e.printStackTrace();
                return false;
            }
        }
    }
}
