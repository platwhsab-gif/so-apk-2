package anywheresoftware.b4a;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Application;
import android.app.Service;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Process;
import android.preference.PreferenceManager;
import android.util.Log;
import anywheresoftware.b4a.Msgbox;
import anywheresoftware.b4a.keywords.Common;
import java.io.ByteArrayOutputStream;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.lang.Thread;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;

/* loaded from: classes.dex */
public class BA {
    private static byte[][] _b;
    public static Application applicationContext;
    public static IBridgeLog bridgeLog;
    private static int checkStackTraceEvery50;
    public static String debugLine;
    public static int debugLineNum;
    public static NumberFormat numberFormat;
    public static NumberFormat numberFormat2;
    public static String packageName;
    private static volatile B4AThreadPool threadPool;
    private static HashMap<String, ArrayList<Runnable>> uninitializedActivitiesMessagesDuringPaused;
    public static WarningEngine warningEngine;
    public final Activity activity;
    public final String className;
    public final Context context;
    public final Object eventsTarget;
    public final HashMap<String, Method> htSubs;
    public final BA processBA;
    public Service service;
    public final SharedProcessBA sharedProcessBA;
    public final BALayout vg;
    public HashMap<String, LinkedList<WaitForEvent>> waitForEvents;
    public static boolean debugMode = false;
    public static boolean shellMode = false;
    public static float density = 1.0f;
    public static final Handler handler = new Handler();
    public static final Locale cul = Locale.US;
    public static final ThreadLocal<Object> senderHolder = new ThreadLocal<>();

    public @interface ActivityObject {
    }

    @Retention(RetentionPolicy.RUNTIME)
    public @interface Author {
        String value();
    }

    public interface B4ARunnable extends Runnable {
    }

    public interface B4aDebuggable {
        Object[] debug(int i, boolean[] zArr);
    }

    public interface CheckForReinitialize {
        boolean IsInitialized();
    }

    @Target({ElementType.TYPE})
    @Retention(RetentionPolicy.SOURCE)
    public @interface DependsOn {
        String[] values();
    }

    public @interface DesignerName {
        String value();
    }

    @Target({ElementType.TYPE})
    @Hide
    @Retention(RetentionPolicy.SOURCE)
    public @interface DesignerProperties {
        Property[] values();
    }

    @Target({ElementType.TYPE})
    @Retention(RetentionPolicy.SOURCE)
    public @interface DontInheritEvents {
    }

    @Target({ElementType.TYPE})
    @Retention(RetentionPolicy.SOURCE)
    public @interface Events {
        String[] values();
    }

    public @interface Hide {
    }

    public interface IBridgeLog {
        void offer(String str);
    }

    public interface IterableList {
        Object Get(int i);

        int getSize();
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Permissions {
        String[] values();
    }

    public @interface Pixel {
    }

    @Hide
    @Retention(RetentionPolicy.SOURCE)
    public @interface Property {
        String defaultValue();

        String description() default "";

        String displayName();

        String fieldType();

        String key();

        String list() default "";

        String maxRange() default "";

        String minRange() default "";
    }

    @Target({ElementType.METHOD})
    public @interface RaisesSynchronousEvents {
    }

    public static abstract class ResumableSub {
        public int catchState;
        public boolean completed;
        public int state;
        public BA waitForBA;

        public abstract void resume(BA ba, Object[] objArr) throws Exception;
    }

    @Retention(RetentionPolicy.RUNTIME)
    public @interface ShortName {
        String value();
    }

    public interface SubDelegator {
        public static final Object SubNotFound = new Object();

        Object callSub(String str, Object obj, Object[] objArr) throws Exception;
    }

    @Retention(RetentionPolicy.RUNTIME)
    public @interface Version {
        float value();
    }

    static {
        Thread.setDefaultUncaughtExceptionHandler(new B4AExceptionHandler());
    }

    public static class SharedProcessBA {
        public WeakReference<BA> activityBA;
        public final boolean isService;
        ArrayList<Runnable> messagesDuringPaused;
        HashMap<Integer, WeakReference<IOnActivityResult>> onActivityResultMap;
        public Object sender;
        int numberOfStackedEvents = 0;
        Exception lastException = null;
        boolean ignoreEventsFromOtherThreadsDuringMsgboxError = false;
        volatile boolean isActivityPaused = true;
        int onActivityResultCode = 1;

        public SharedProcessBA(boolean isService) {
            this.isService = isService;
        }
    }

    public BA(BA otherBA, Object eventTarget, HashMap<String, Method> subs, String className) {
        this.vg = otherBA.vg;
        this.eventsTarget = eventTarget;
        this.htSubs = subs == null ? new HashMap<>() : subs;
        this.processBA = null;
        this.activity = otherBA.activity;
        this.context = otherBA.context;
        this.service = otherBA.service;
        this.sharedProcessBA = otherBA.sharedProcessBA == null ? otherBA.processBA.sharedProcessBA : otherBA.sharedProcessBA;
        this.className = className;
    }

    public BA(Context context, BALayout vg, BA processBA, String notUsed, String className) {
        Activity activity;
        boolean isService;
        if (context != null) {
            density = context.getResources().getDisplayMetrics().density;
        }
        if (context != null && (context instanceof Activity)) {
            activity = (Activity) context;
            applicationContext = activity.getApplication();
        } else {
            activity = null;
        }
        if (context != null && (context instanceof Service)) {
            isService = true;
            applicationContext = ((Service) context).getApplication();
        } else {
            isService = false;
        }
        if (context != null && packageName == null) {
            packageName = context.getPackageName();
            try {
                Class<?> c = Class.forName("anywheresoftware.b4a.remotelogger.RemoteLogger");
                c.getMethod("Start", new Class[0]).invoke(c.newInstance(), new Object[0]);
            } catch (ClassNotFoundException e) {
                System.out.println("Bridge logger not enabled.");
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        this.eventsTarget = null;
        this.context = context;
        this.activity = activity;
        this.htSubs = new HashMap<>();
        this.className = className;
        this.processBA = processBA;
        this.vg = vg;
        if (processBA == null) {
            this.sharedProcessBA = new SharedProcessBA(isService);
        } else {
            this.sharedProcessBA = null;
        }
    }

    public boolean subExists(String sub) {
        return this.processBA != null ? this.processBA.subExists(sub) : this.htSubs.containsKey(sub);
    }

    public boolean runHook(String hook, Object target, Object[] args) {
        if (!subExists(hook)) {
            return false;
        }
        try {
            Boolean b = (Boolean) this.htSubs.get(hook).invoke(target, args);
            if (b != null) {
                if (b.booleanValue()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Object raiseEvent(Object sender, String event, Object... params) {
        return raiseEvent2(sender, false, event, false, params);
    }

    public Object raiseEvent2(Object sender, boolean allowDuringPause, String event, boolean throwErrorIfMissingSub, Object... params) {
        if (this.processBA != null) {
            return this.processBA.raiseEvent2(sender, allowDuringPause, event, throwErrorIfMissingSub, params);
        }
        if (this.sharedProcessBA.isActivityPaused && !allowDuringPause) {
            System.out.println("ignoring event: " + event);
            return null;
        }
        try {
            try {
                try {
                    this.sharedProcessBA.numberOfStackedEvents++;
                    senderHolder.set(sender);
                } catch (Throwable th) {
                    e = th;
                    if (e instanceof InvocationTargetException) {
                        e = e.getCause();
                    }
                    if (e instanceof B4AUncaughtException) {
                        if (this.sharedProcessBA.numberOfStackedEvents > 1) {
                            throw ((B4AUncaughtException) e);
                        }
                        System.out.println("catching B4AUncaughtException");
                        SharedProcessBA sharedProcessBA = this.sharedProcessBA;
                        sharedProcessBA.numberOfStackedEvents--;
                        senderHolder.set(null);
                        return null;
                    }
                    String sub = printException(e, !debugMode);
                    if (!debugMode) {
                        try {
                            Boolean b = (Boolean) Class.forName("anywheresoftware.b4a.objects.ServiceHelper$StarterHelper").getDeclaredMethod("handleUncaughtException", Throwable.class, BA.class).invoke(null, e, this);
                            if (Boolean.TRUE.equals(b)) {
                                SharedProcessBA sharedProcessBA2 = this.sharedProcessBA;
                                sharedProcessBA2.numberOfStackedEvents--;
                                senderHolder.set(null);
                                return null;
                            }
                        } catch (Exception e1) {
                            throw new RuntimeException(e1);
                        }
                    }
                    if (e instanceof Error) {
                        throw ((Error) e);
                    }
                    if (this.sharedProcessBA.activityBA == null) {
                        throw new RuntimeException(e);
                    }
                    ShowErrorMsgbox(e.toString(), sub);
                    SharedProcessBA sharedProcessBA3 = this.sharedProcessBA;
                    sharedProcessBA3.numberOfStackedEvents--;
                    senderHolder.set(null);
                }
                if (this.waitForEvents != null && checkAndRunWaitForEvent(sender, event, params)) {
                    SharedProcessBA sharedProcessBA4 = this.sharedProcessBA;
                    sharedProcessBA4.numberOfStackedEvents--;
                    senderHolder.set(null);
                    return null;
                }
                Method m = this.htSubs.get(event);
                if (m != null) {
                    try {
                        Object objInvoke = m.invoke(this.eventsTarget, params);
                        SharedProcessBA sharedProcessBA5 = this.sharedProcessBA;
                        sharedProcessBA5.numberOfStackedEvents--;
                        senderHolder.set(null);
                        return objInvoke;
                    } catch (IllegalArgumentException e) {
                        throw new Exception("Sub " + event + " signature does not match expected signature.");
                    }
                }
                if (throwErrorIfMissingSub) {
                    throw new Exception("Sub " + event + " was not found.");
                }
                SharedProcessBA sharedProcessBA6 = this.sharedProcessBA;
                sharedProcessBA6.numberOfStackedEvents--;
                senderHolder.set(null);
                return null;
            } catch (B4AUncaughtException e2) {
                throw e2;
            }
        } catch (Throwable th2) {
            SharedProcessBA sharedProcessBA7 = this.sharedProcessBA;
            sharedProcessBA7.numberOfStackedEvents--;
            senderHolder.set(null);
            throw th2;
        }
    }

    public boolean checkAndRunWaitForEvent(Object sender, String event, Object[] params) throws Exception {
        LinkedList<WaitForEvent> events = this.waitForEvents.get(event);
        if (events != null) {
            Iterator<WaitForEvent> it = events.iterator();
            while (it.hasNext()) {
                WaitForEvent wfe = it.next();
                if (wfe.senderFilter == null || (sender != null && sender == wfe.senderFilter.get())) {
                    it.remove();
                    wfe.rs.resume(this, params);
                    senderHolder.set(null);
                    return true;
                }
            }
        }
        return false;
    }

    public void ShowErrorMsgbox(String errorMessage, String sub) {
        this.sharedProcessBA.ignoreEventsFromOtherThreadsDuringMsgboxError = true;
        try {
            LogError(errorMessage);
            AlertDialog.Builder builder = new AlertDialog.Builder(this.sharedProcessBA.activityBA.get().context);
            builder.setTitle("Error occurred");
            String msg = sub != null ? "An error has occurred in sub:" + sub + Common.CRLF : "";
            builder.setMessage(String.valueOf(msg) + errorMessage + "\nContinue?");
            Msgbox.DialogResponse dr = new Msgbox.DialogResponse(false);
            builder.setPositiveButton("Yes", dr);
            builder.setNegativeButton("No", dr);
            Msgbox.msgbox(builder.create(), this.sharedProcessBA.numberOfStackedEvents == 1);
            if (dr.res == -2) {
                Process.killProcess(Process.myPid());
                System.exit(0);
            }
        } finally {
            this.sharedProcessBA.ignoreEventsFromOtherThreadsDuringMsgboxError = false;
        }
    }

    public static String printException(Throwable e, boolean print) {
        String sub = "";
        if (!shellMode) {
            StackTraceElement[] stes = e.getStackTrace();
            int length = stes.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                StackTraceElement ste = stes[i];
                if (!ste.getClassName().startsWith(packageName)) {
                    i++;
                } else {
                    String sub2 = String.valueOf(ste.getClassName().substring(packageName.length() + 1)) + ste.getMethodName();
                    sub = debugLine != null ? String.valueOf(sub2) + " (B4A line: " + debugLineNum + ")\n" + debugLine : String.valueOf(sub2) + " (java line: " + ste.getLineNumber() + ")";
                }
            }
        }
        if (print) {
            if (sub.length() > 0) {
                LogError(sub);
            }
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            PrintWriter pw = new PrintWriter(out);
            e.printStackTrace(pw);
            pw.close();
            byte[] b = out.toByteArray();
            try {
                LogError(new String(b, "UTF8"));
            } catch (UnsupportedEncodingException e1) {
                e1.printStackTrace();
            }
        }
        return sub;
    }

    public void raiseEventFromUI(final Object sender, final String event, final Object... params) {
        if (this.processBA != null) {
            this.processBA.raiseEventFromUI(sender, event, params);
        } else {
            Runnable runnable = new B4ARunnable() { // from class: anywheresoftware.b4a.BA.1
                @Override // java.lang.Runnable
                public void run() {
                    if (BA.this.sharedProcessBA.ignoreEventsFromOtherThreadsDuringMsgboxError) {
                        BA.LogInfo("Event: " + event + ", was ignored.");
                        return;
                    }
                    if (!BA.this.sharedProcessBA.isService && BA.this.sharedProcessBA.activityBA == null) {
                        BA.LogInfo("Reposting event: " + event);
                        BA.handler.post(this);
                    } else if (BA.this.sharedProcessBA.isActivityPaused) {
                        BA.LogInfo("Ignoring event: " + event);
                    } else {
                        BA.this.raiseEvent2(sender, false, event, false, params);
                    }
                }
            };
            handler.post(runnable);
        }
    }

    public Object raiseEventFromDifferentThread(final Object sender, final Object container, final int TaskId, final String event, final boolean throwErrorIfMissingSub, final Object[] params) {
        if (this.processBA != null) {
            return this.processBA.raiseEventFromDifferentThread(sender, container, TaskId, event, throwErrorIfMissingSub, params);
        }
        Runnable runnable = new B4ARunnable() { // from class: anywheresoftware.b4a.BA.2
            @Override // java.lang.Runnable
            public void run() {
                if (BA.this.sharedProcessBA.ignoreEventsFromOtherThreadsDuringMsgboxError) {
                    BA.Log("Event: " + event + ", was ignored.");
                    return;
                }
                if (!BA.this.sharedProcessBA.isService && BA.this.sharedProcessBA.activityBA == null) {
                    BA.Log("Reposting event: " + event);
                    BA.handler.post(this);
                } else {
                    if (BA.this.sharedProcessBA.isActivityPaused) {
                        if (BA.this.sharedProcessBA.isService) {
                            BA.Log("Ignoring event as service was destroyed: " + event);
                            return;
                        } else {
                            BA.this.addMessageToPausedMessageQueue(event, this);
                            return;
                        }
                    }
                    if (container != null) {
                        BA.markTaskAsFinish(container, TaskId);
                    }
                    BA.this.raiseEvent2(sender, false, event, throwErrorIfMissingSub, params);
                }
            }
        };
        handler.post(runnable);
        return null;
    }

    public static void addMessageToUninitializeActivity(String className, String eventName, Object sender, Object[] arguments) {
        if (uninitializedActivitiesMessagesDuringPaused == null) {
            uninitializedActivitiesMessagesDuringPaused = new HashMap<>();
        }
        ArrayList<Runnable> list = uninitializedActivitiesMessagesDuringPaused.get(className);
        if (list == null) {
            list = new ArrayList<>();
            uninitializedActivitiesMessagesDuringPaused.put(className, list);
        }
        if (list.size() < 30) {
            RaiseEventWhenFirstCreate r = new RaiseEventWhenFirstCreate(null);
            r.eventName = eventName;
            r.arguments = arguments;
            r.sender = sender;
            Log("sending message to waiting queue of uninitialized activity (" + eventName + ")");
            list.add(r);
        }
    }

    private static class RaiseEventWhenFirstCreate implements Runnable {
        Object[] arguments;
        BA ba;
        String eventName;
        Object sender;

        private RaiseEventWhenFirstCreate() {
        }

        /* synthetic */ RaiseEventWhenFirstCreate(RaiseEventWhenFirstCreate raiseEventWhenFirstCreate) {
            this();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.ba.raiseEvent2(this.sender, true, this.eventName, true, this.arguments);
        }
    }

    public void addMessageToPausedMessageQueue(String event, Runnable msg) {
        if (this.processBA != null) {
            this.processBA.addMessageToPausedMessageQueue(event, msg);
            return;
        }
        Log("sending message to waiting queue (" + event + ")");
        if (this.sharedProcessBA.messagesDuringPaused == null) {
            this.sharedProcessBA.messagesDuringPaused = new ArrayList<>();
        }
        if (this.sharedProcessBA.messagesDuringPaused.size() > 20) {
            Log("Ignoring event (too many queued events: " + event + ")");
        } else {
            this.sharedProcessBA.messagesDuringPaused.add(msg);
        }
    }

    public void setActivityPaused(boolean value) {
        if (this.processBA != null) {
            this.processBA.setActivityPaused(value);
            return;
        }
        this.sharedProcessBA.isActivityPaused = value;
        if (!value && !this.sharedProcessBA.isService) {
            if (this.sharedProcessBA.messagesDuringPaused == null && uninitializedActivitiesMessagesDuringPaused != null) {
                String cls = this.className;
                this.sharedProcessBA.messagesDuringPaused = uninitializedActivitiesMessagesDuringPaused.get(cls);
                uninitializedActivitiesMessagesDuringPaused.remove(cls);
            }
            if (this.sharedProcessBA.messagesDuringPaused != null && this.sharedProcessBA.messagesDuringPaused.size() > 0) {
                try {
                    Log("running waiting messages (" + this.sharedProcessBA.messagesDuringPaused.size() + ")");
                    Iterator<Runnable> it = this.sharedProcessBA.messagesDuringPaused.iterator();
                    while (it.hasNext()) {
                        Runnable msg = it.next();
                        if (msg instanceof RaiseEventWhenFirstCreate) {
                            ((RaiseEventWhenFirstCreate) msg).ba = this;
                        }
                        msg.run();
                    }
                } finally {
                    this.sharedProcessBA.messagesDuringPaused.clear();
                }
            }
        }
    }

    public String getClassNameWithoutPackage() {
        return this.className.substring(this.className.lastIndexOf(".") + 1);
    }

    public static void runAsync(final BA ba, final Object Sender, String FullEventName, final Object[] errorResult, final Callable<Object[]> callable) {
        final String eventName = FullEventName.toLowerCase(cul);
        submitRunnable(new Runnable() { // from class: anywheresoftware.b4a.BA.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Object[] ret = (Object[]) callable.call();
                    Object send = Sender;
                    if (Sender instanceof ObjectWrapper) {
                        send = ((ObjectWrapper) Sender).getObjectOrNull();
                    }
                    ba.raiseEventFromDifferentThread(send, null, 0, eventName, false, ret);
                } catch (Exception e) {
                    e.printStackTrace();
                    ba.setLastException(e);
                    Object send2 = Sender;
                    if (Sender instanceof ObjectWrapper) {
                        send2 = ((ObjectWrapper) Sender).getObjectOrNull();
                    }
                    ba.raiseEventFromDifferentThread(send2, null, 0, eventName, false, errorResult);
                }
            }
        }, null, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void markTaskAsFinish(Object container, int TaskId) {
        if (threadPool != null) {
            threadPool.markTaskAsFinished(container, TaskId);
        }
    }

    public static Future<?> submitRunnable(Runnable runnable, Object container, int TaskId) {
        if (threadPool == null) {
            synchronized (BA.class) {
                if (threadPool == null) {
                    threadPool = new B4AThreadPool();
                }
            }
        }
        if (container instanceof ObjectWrapper) {
            container = ((ObjectWrapper) container).getObject();
        }
        threadPool.submit(runnable, container, TaskId);
        return null;
    }

    public static boolean isTaskRunning(Object container, int TaskId) {
        if (threadPool == null) {
            return false;
        }
        return threadPool.isRunning(container, TaskId);
    }

    public void loadHtSubs(Class<?> cls) throws SecurityException {
        for (Method m : cls.getDeclaredMethods()) {
            if (m.getName().startsWith("_")) {
                this.htSubs.put(m.getName().substring(1).toLowerCase(cul), m);
            }
        }
    }

    public boolean isActivityPaused() {
        return this.processBA != null ? this.processBA.isActivityPaused() : this.sharedProcessBA.isActivityPaused;
    }

    public Intent getReceiverIntent() {
        if (!this.sharedProcessBA.isService) {
            throw new RuntimeException("Must be service context");
        }
        try {
            return new Intent(applicationContext, Class.forName(String.valueOf(this.className) + "$" + getClassNameWithoutPackage() + "_BR"));
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public static boolean isAnyActivityVisible() {
        try {
            if (packageName == null) {
                return false;
            }
            return ((Boolean) Class.forName(String.valueOf(packageName) + ".main").getMethod("isAnyActivityVisible", null).invoke(null, null)).booleanValue();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public synchronized void startActivityForResult(IOnActivityResult iOnActivityResult, Intent intent) {
        BA aBa;
        if (this.processBA != null) {
            this.processBA.startActivityForResult(iOnActivityResult, intent);
        } else if (this.sharedProcessBA.activityBA != null && (aBa = this.sharedProcessBA.activityBA.get()) != null) {
            if (this.sharedProcessBA.onActivityResultMap == null) {
                this.sharedProcessBA.onActivityResultMap = new HashMap<>();
            }
            this.sharedProcessBA.onActivityResultMap.put(Integer.valueOf(this.sharedProcessBA.onActivityResultCode), new WeakReference<>(iOnActivityResult));
            try {
                Activity activity = aBa.activity;
                SharedProcessBA sharedProcessBA = this.sharedProcessBA;
                int i = sharedProcessBA.onActivityResultCode;
                sharedProcessBA.onActivityResultCode = i + 1;
                activity.startActivityForResult(intent, i);
            } catch (ActivityNotFoundException e) {
                this.sharedProcessBA.onActivityResultMap.remove(Integer.valueOf(this.sharedProcessBA.onActivityResultCode - 1));
                iOnActivityResult.ResultArrived(0, null);
            }
        }
    }

    public void onActivityResult(int request, final int result, final Intent intent) {
        if (this.sharedProcessBA.onActivityResultMap != null) {
            WeakReference<IOnActivityResult> wi = this.sharedProcessBA.onActivityResultMap.get(Integer.valueOf(request));
            if (wi == null) {
                Log("onActivityResult: wi is null");
                return;
            }
            this.sharedProcessBA.onActivityResultMap.remove(Integer.valueOf(request));
            final IOnActivityResult i = wi.get();
            if (i == null) {
                Log("onActivityResult: IOnActivityResult was released");
            } else {
                addMessageToPausedMessageQueue("OnActivityResult", new Runnable() { // from class: anywheresoftware.b4a.BA.4
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            i.ResultArrived(result, intent);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                });
            }
        }
    }

    public static void Log(String Message) {
        if (Message == null) {
            Message = "null";
        }
        Log.i("B4A", Message);
        if (Message.length() > 4000) {
            LogInfo("Message longer than Log limit (4000). Message was truncated.");
        }
        if (bridgeLog != null) {
            bridgeLog.offer(Message);
        }
    }

    public static void addLogPrefix(String prefix, String message) {
        String prefix2 = "~" + prefix + ":";
        if (message.length() < 3900) {
            StringBuilder sb = new StringBuilder();
            for (String line : message.split("\\n")) {
                if (line.length() > 0) {
                    sb.append(prefix2).append(line);
                }
                sb.append(Common.CRLF);
            }
            message = sb.toString();
        }
        Log(message);
    }

    public static void LogError(String Message) {
        addLogPrefix("e", Message);
    }

    public static void LogInfo(String Message) {
        addLogPrefix("i", Message);
    }

    public static boolean parseBoolean(String b) {
        if (b.equals("true")) {
            return true;
        }
        if (b.equals("false")) {
            return false;
        }
        throw new RuntimeException("Cannot parse: " + b + " as boolean");
    }

    public static char CharFromString(String s) {
        if (s == null || s.length() == 0) {
            return (char) 0;
        }
        return s.charAt(0);
    }

    public Object getSender() {
        return senderHolder.get();
    }

    public Exception getLastException() {
        return this.processBA != null ? this.processBA.getLastException() : this.sharedProcessBA.lastException;
    }

    public void setLastException(Exception e) {
        while (e != null && e.getCause() != null && (e instanceof Exception)) {
            e = (Exception) e.getCause();
        }
        this.sharedProcessBA.lastException = e;
    }

    public static <T extends Enum<T>> T getEnumFromString(Class<T> cls, String str) {
        return (T) Enum.valueOf(cls, str);
    }

    public static String NumberToString(double value) {
        String s = Double.toString(value);
        if (s.length() > 2 && s.charAt(s.length() - 2) == '.' && s.charAt(s.length() - 1) == '0') {
            return s.substring(0, s.length() - 2);
        }
        return s;
    }

    public static String NumberToString(float value) {
        return NumberToString(value);
    }

    public static String NumberToString(int value) {
        return String.valueOf(value);
    }

    public static String NumberToString(long value) {
        return String.valueOf(value);
    }

    public static String NumberToString(Number value) {
        return String.valueOf(value);
    }

    public static double ObjectToNumber(Object o) {
        return o instanceof Number ? ((Number) o).doubleValue() : Double.parseDouble(String.valueOf(o));
    }

    public static long ObjectToLongNumber(Object o) {
        return o instanceof Number ? ((Number) o).longValue() : Long.parseLong(String.valueOf(o));
    }

    public static boolean ObjectToBoolean(Object o) {
        return o instanceof Boolean ? ((Boolean) o).booleanValue() : parseBoolean(String.valueOf(o));
    }

    public static char ObjectToChar(Object o) {
        return o instanceof Character ? ((Character) o).charValue() : CharFromString(o.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x007d A[Catch: Exception -> 0x00a7, PHI: r2
  0x007d: PHI (r2v1 'fname' java.lang.String) = (r2v0 'fname' java.lang.String), (r2v2 'fname' java.lang.String) binds: [B:24:0x0063, B:29:0x007b] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x00a7, blocks: (B:3:0x0001, B:5:0x000b, B:17:0x002d, B:19:0x0043, B:21:0x004a, B:22:0x0053, B:23:0x005d, B:25:0x0065, B:27:0x006d, B:28:0x0070, B:30:0x007d, B:32:0x009c, B:33:0x00a1, B:7:0x000f, B:11:0x0020, B:16:0x002b), top: B:39:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String TypeToString(java.lang.Object r10, boolean r11) {
        /*
            r5 = 0
            int r6 = anywheresoftware.b4a.BA.checkStackTraceEvery50     // Catch: java.lang.Exception -> La7
            int r6 = r6 + 1
            anywheresoftware.b4a.BA.checkStackTraceEvery50 = r6     // Catch: java.lang.Exception -> La7
            int r6 = r6 % 50
            if (r6 == 0) goto Lf
            int r6 = anywheresoftware.b4a.BA.checkStackTraceEvery50     // Catch: java.lang.Exception -> La7
            if (r6 >= 0) goto L2d
        Lf:
            java.lang.Thread r6 = java.lang.Thread.currentThread()     // Catch: java.lang.Exception -> La7
            java.lang.StackTraceElement[] r6 = r6.getStackTrace()     // Catch: java.lang.Exception -> La7
            int r7 = r6.length     // Catch: java.lang.Exception -> La7
            int r6 = anywheresoftware.b4a.BA.checkStackTraceEvery50     // Catch: java.lang.Exception -> La7
            if (r6 >= 0) goto L27
            r6 = 20
        L1e:
            if (r7 < r6) goto L2a
            r5 = -100
            anywheresoftware.b4a.BA.checkStackTraceEvery50 = r5     // Catch: java.lang.Exception -> La7
            java.lang.String r5 = ""
        L26:
            return r5
        L27:
            r6 = 150(0x96, float:2.1E-43)
            goto L1e
        L2a:
            r6 = 0
            anywheresoftware.b4a.BA.checkStackTraceEvery50 = r6     // Catch: java.lang.Exception -> La7
        L2d:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> La7
            r4.<init>()     // Catch: java.lang.Exception -> La7
            java.lang.String r6 = "["
            r4.append(r6)     // Catch: java.lang.Exception -> La7
            r3 = 0
            java.lang.Class r6 = r10.getClass()     // Catch: java.lang.Exception -> La7
            java.lang.reflect.Field[] r6 = r6.getDeclaredFields()     // Catch: java.lang.Exception -> La7
            int r7 = r6.length     // Catch: java.lang.Exception -> La7
        L41:
            if (r5 < r7) goto L5d
            int r5 = r4.length()     // Catch: java.lang.Exception -> La7
            r6 = 2
            if (r5 < r6) goto L53
            int r5 = r4.length()     // Catch: java.lang.Exception -> La7
            int r5 = r5 + (-2)
            r4.setLength(r5)     // Catch: java.lang.Exception -> La7
        L53:
            java.lang.String r5 = "]"
            r4.append(r5)     // Catch: java.lang.Exception -> La7
            java.lang.String r5 = r4.toString()     // Catch: java.lang.Exception -> La7
            goto L26
        L5d:
            r1 = r6[r5]     // Catch: java.lang.Exception -> La7
            java.lang.String r2 = r1.getName()     // Catch: java.lang.Exception -> La7
            if (r11 == 0) goto L7d
            java.lang.String r8 = "_"
            boolean r8 = r2.startsWith(r8)     // Catch: java.lang.Exception -> La7
            if (r8 != 0) goto L70
        L6d:
            int r5 = r5 + 1
            goto L41
        L70:
            r8 = 1
            java.lang.String r2 = r2.substring(r8)     // Catch: java.lang.Exception -> La7
            java.lang.String r8 = "_"
            boolean r8 = r2.startsWith(r8)     // Catch: java.lang.Exception -> La7
            if (r8 != 0) goto L6d
        L7d:
            r8 = 1
            r1.setAccessible(r8)     // Catch: java.lang.Exception -> La7
            java.lang.StringBuilder r8 = r4.append(r2)     // Catch: java.lang.Exception -> La7
            java.lang.String r9 = "="
            java.lang.StringBuilder r8 = r8.append(r9)     // Catch: java.lang.Exception -> La7
            java.lang.Object r9 = r1.get(r10)     // Catch: java.lang.Exception -> La7
            java.lang.String r9 = java.lang.String.valueOf(r9)     // Catch: java.lang.Exception -> La7
            r8.append(r9)     // Catch: java.lang.Exception -> La7
            int r3 = r3 + 1
            int r8 = r3 % 3
            if (r8 != 0) goto La1
            java.lang.String r8 = "\n"
            r4.append(r8)     // Catch: java.lang.Exception -> La7
        La1:
            java.lang.String r8 = ", "
            r4.append(r8)     // Catch: java.lang.Exception -> La7
            goto L6d
        La7:
            r0 = move-exception
            if (r10 == 0) goto Lcb
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.Class r6 = r10.getClass()
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.String r6 = ": "
            java.lang.StringBuilder r5 = r5.append(r6)
            int r6 = java.lang.System.identityHashCode(r10)
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.String r5 = r5.toString()
            goto L26
        Lcb:
            java.lang.String r5 = "N/A"
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: anywheresoftware.b4a.BA.TypeToString(java.lang.Object, boolean):java.lang.String");
    }

    public static <T> T gm(Map map, Object obj, T t) {
        T t2 = (T) map.get(obj);
        return t2 == null ? t : t2;
    }

    public static String returnString(String s) {
        return s == null ? "" : s;
    }

    public static String ObjectToString(Object o) {
        return String.valueOf(o);
    }

    public static CharSequence ObjectToCharSequence(Object Text) {
        return Text instanceof CharSequence ? (CharSequence) Text : String.valueOf(Text);
    }

    public static int switchObjectToInt(Object test, Object... values) {
        if (test instanceof Number) {
            double t = ((Number) test).doubleValue();
            for (int i = 0; i < values.length; i++) {
                if (t == ((Number) values[i]).doubleValue()) {
                    int res = i;
                    return res;
                }
            }
            return -1;
        }
        for (int i2 = 0; i2 < values.length; i2++) {
            if (test.equals(values[i2])) {
                int res2 = i2;
                return res2;
            }
        }
        return -1;
    }

    public static boolean fastSubCompare(String s1, String s2) {
        if (s1 == s2) {
            return true;
        }
        if (s1.length() != s2.length()) {
            return false;
        }
        for (int i = 0; i < s1.length(); i++) {
            if ((s1.charAt(i) & 223) != (s2.charAt(i) & 223)) {
                return false;
            }
        }
        return true;
    }

    public static String __b(byte[] _b2, int i) throws PackageManager.NameNotFoundException, UnsupportedEncodingException {
        new PreferenceManager.OnActivityResultListener(i, _b2) { // from class: anywheresoftware.b4a.BA.5
            {
                if (BA._b == null) {
                    BA._b = new byte[4][];
                    BA._b[0] = BA.packageName.getBytes("UTF8");
                    BA._b[1] = BA.applicationContext.getPackageManager().getPackageInfo(BA.packageName, 0).versionName.getBytes("UTF8");
                    if (BA._b[1].length == 0) {
                        BA._b[1] = "jsdkfh".getBytes("UTF8");
                    }
                    BA._b[2] = new byte[]{(byte) BA.applicationContext.getPackageManager().getPackageInfo(BA.packageName, 0).versionCode};
                }
                int value = (i / 7) + 1234;
                BA._b[3] = new byte[]{(byte) (value >>> 24), (byte) (value >>> 16), (byte) (value >>> 8), (byte) value};
                for (int __b = 0; __b < 4; __b++) {
                    for (int b = 0; b < _b2.length; b++) {
                        try {
                            _b2[b] = (byte) (_b2[b] ^ BA._b[__b][b % BA._b[__b].length]);
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                    }
                }
            }

            @Override // android.preference.PreferenceManager.OnActivityResultListener
            public boolean onActivityResult(int requestCode, int resultCode, Intent data) {
                return false;
            }
        };
        return new String(_b2, "UTF8");
    }

    public static boolean isShellModeRuntimeCheck(BA ba) {
        return ba.processBA != null ? isShellModeRuntimeCheck(ba.processBA) : ba.getClass().getName().endsWith("ShellBA");
    }

    public static class B4AExceptionHandler implements Thread.UncaughtExceptionHandler {
        public final Thread.UncaughtExceptionHandler original = Thread.getDefaultUncaughtExceptionHandler();

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread t, Throwable e) {
            BA.printException(e, true);
            if (BA.bridgeLog != null) {
                try {
                    Thread.sleep(200L);
                } catch (InterruptedException e2) {
                }
            }
            this.original.uncaughtException(t, e);
        }
    }

    public static abstract class WarningEngine {
        public static final int FULLSCREEN_MISMATCH = 1004;
        public static final int OBJECT_ALREADY_INITIALIZED = 1003;
        public static final int SAME_OBJECT_ADDED_TO_LIST = 1002;
        public static final int ZERO_SIZE_PANEL = 1001;

        public abstract void checkFullScreenInLayout(boolean z, boolean z2);

        protected abstract void warnImpl(int i);

        public static void warn(int warning) {
            if (BA.warningEngine != null) {
                BA.warningEngine.warnImpl(warning);
            }
        }
    }

    public static class WaitForEvent {
        public ResumableSub rs;
        public WeakReference<Object> senderFilter;

        public WaitForEvent(ResumableSub rs, Object senderFilter) {
            this.rs = rs;
            if (senderFilter == null) {
                this.senderFilter = null;
            } else {
                this.senderFilter = new WeakReference<>(senderFilter);
            }
        }

        public boolean noFilter() {
            return this.senderFilter == null;
        }

        public boolean cleared() {
            return this.senderFilter != null && this.senderFilter.get() == null;
        }
    }
}
