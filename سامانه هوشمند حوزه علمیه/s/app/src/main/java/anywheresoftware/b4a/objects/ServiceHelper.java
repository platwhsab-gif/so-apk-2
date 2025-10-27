package anywheresoftware.b4a.objects;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.PowerManager;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.keywords.B4AApplication;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.keywords.DateTime;
import java.io.ByteArrayOutputStream;
import java.io.PrintWriter;
import java.lang.Thread;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;

@BA.ActivityObject
/* loaded from: classes.dex */
public class ServiceHelper {
    public static final int AUTOMATIC_FOREGROUND_ALWAYS = 3;
    public static final int AUTOMATIC_FOREGROUND_NEVER = 1;
    public static final int AUTOMATIC_FOREGROUND_WHEN_NEEDED = 2;
    public Notification AutomaticForegroundNotification;

    @BA.Hide
    public int autoNotificationId;
    private Service service;
    public int AutomaticForegroundMode = 2;
    NotificationManager mNM = (NotificationManager) BA.applicationContext.getSystemService("notification");

    @BA.Hide
    public static void init() {
    }

    public ServiceHelper(Service service) {
        this.service = service;
    }

    public void StartForeground(int Id, Notification Notification) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.service.startForeground(Id, Notification);
    }

    public void StopForeground(int Id) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.service.stopForeground(true);
    }

    public void StopAutomaticForeground() {
        if (this.autoNotificationId > 0) {
            this.service.stopForeground(true);
            this.autoNotificationId = 0;
        }
    }

    @BA.Hide
    public static class StarterHelper {
        private static boolean alreadyRun;
        private static boolean insideHandler;
        private static BA serviceProcessBA;
        private static Runnable waitForLayouts;
        private static int wakeLockId;
        private static final HashMap<Integer, PowerManager.WakeLock> wakeLocks = new HashMap<>();

        public static void startServiceFromReceiver(Context context, Intent intent, boolean starterService, Class<?> baClass) {
            if (starterService) {
                BA.LogError("The Starter service should never be started from a receiver.");
            }
            if (baClass.getName().equals("anywheresoftware.b4a.ShellBA") && BA.applicationContext == null) {
                BA.LogError("Cannot start from a receiver in debug mode.");
                return;
            }
            boolean foreground = BA.isAnyActivityVisible();
            if (!foreground && context.getPackageManager().checkPermission("android.permission.WAKE_LOCK", BA.packageName) == 0) {
                wakeLockId++;
                PowerManager pm = (PowerManager) context.getSystemService("power");
                PowerManager.WakeLock wl = pm.newWakeLock(1, String.valueOf(intent.getComponent()));
                wl.setReferenceCounted(false);
                wl.acquire(DateTime.TicksPerMinute);
                wakeLocks.put(Integer.valueOf(wakeLockId), wl);
                intent.putExtra("b4a_wakelock", wakeLockId);
            }
            if (Build.VERSION.SDK_INT < 26 || foreground) {
                context.startService(intent);
            } else {
                intent.putExtra("b4a_foreground", true);
                context.startForegroundService(intent);
            }
        }

        public static IntentWrapper handleStartIntent(Intent intent, ServiceHelper sh, BA ba) {
            IntentWrapper iw = new IntentWrapper();
            boolean autoNeeded = false;
            if (intent != null) {
                if (intent.getBooleanExtra("b4a_foreground", false)) {
                    autoNeeded = true;
                }
                int wakeLockId2 = intent.getIntExtra("b4a_wakelock", 0);
                if (wakeLockId2 > 0) {
                    PowerManager.WakeLock wl = wakeLocks.remove(Integer.valueOf(wakeLockId2));
                    wl.release();
                }
                if (intent.hasExtra("b4a_internal_intent")) {
                    iw.setObject((Intent) intent.getParcelableExtra("b4a_internal_intent"));
                } else {
                    iw.setObject(intent);
                }
            }
            if (sh.AutomaticForegroundMode != 1 && (sh.AutomaticForegroundMode == 3 || (sh.AutomaticForegroundMode == 2 && autoNeeded))) {
                if (sh.AutomaticForegroundNotification == null) {
                    sh.AutomaticForegroundNotification = createAutoNotification(sh, ba);
                }
                sh.autoNotificationId = 51042;
                try {
                    sh.StartForeground(sh.autoNotificationId, sh.AutomaticForegroundNotification);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }
            return iw;
        }

        private static Notification createAutoNotification(ServiceHelper sh, BA ba) {
            NotificationWrapper nw = new NotificationWrapper();
            nw.Initialize2(2);
            nw.setIcon("icon");
            try {
                B4AApplication b4AApplication = Common.Application;
                String labelName = B4AApplication.getLabelName();
                B4AApplication b4AApplication2 = Common.Application;
                nw.SetInfoNew(ba, labelName, B4AApplication.getLabelName(), Class.forName(String.valueOf(BA.packageName) + ".main"));
                return (Notification) nw.getObject();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

        public static boolean startFromActivity(BA ba, Runnable waitForLayout, boolean noStarter) {
            if (alreadyRun || noStarter) {
                return true;
            }
            alreadyRun = true;
            addWaitForLayout(waitForLayout);
            try {
                Common.StartService(ba, "starter");
                return false;
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            }
        }

        public static boolean startFromServiceCreate(BA ba, boolean noStarter) {
            if (alreadyRun || noStarter) {
                return true;
            }
            alreadyRun = true;
            serviceProcessBA = ba;
            return false;
        }

        public static void runWaitForLayouts() {
            if (waitForLayouts != null) {
                BA.handler.post(waitForLayouts);
            }
        }

        public static void addWaitForLayout(Runnable r) {
            waitForLayouts = r;
        }

        public static void removeWaitForLayout() {
            waitForLayouts = null;
        }

        public static boolean onStartCommand(BA ba, Runnable handleStart) {
            if (ba != null && ba == serviceProcessBA) {
                try {
                    Common.StartService(ba, "starter");
                    serviceProcessBA = null;
                    return false;
                } catch (ClassNotFoundException e) {
                    throw new RuntimeException(e);
                }
            }
            if (ba.isActivityPaused() && waitForLayouts != null) {
                BA.handler.postDelayed(handleStart, 500L);
            } else {
                handleStart.run();
            }
            return true;
        }

        public static boolean handleUncaughtException(Throwable t, BA ba) throws Exception {
            if (insideHandler) {
                Thread.getDefaultUncaughtExceptionHandler().uncaughtException(Thread.currentThread(), t);
                return true;
            }
            try {
                insideHandler = true;
                if (!alreadyRun) {
                    return false;
                }
                if (!Common.SubExists(ba, "starter", "application_error")) {
                    return false;
                }
                if (Common.IsPaused(ba, "starter")) {
                    Thread.getDefaultUncaughtExceptionHandler().uncaughtException(Thread.currentThread(), t);
                    return true;
                }
                ByteArrayOutputStream out = new ByteArrayOutputStream();
                PrintWriter pw = new PrintWriter(out);
                t.printStackTrace(pw);
                pw.close();
                byte[] b = out.toByteArray();
                B4AException exc = new B4AException();
                if (t instanceof Exception) {
                    exc.setObject((Exception) t);
                } else {
                    exc.setObject(new Exception(t));
                }
                Boolean res = (Boolean) Common.CallSubNew3(ba, "starter", "application_error", exc, Common.BytesToString(b, 0, b.length, "UTF8"));
                if (Boolean.TRUE.equals(res)) {
                    Thread.UncaughtExceptionHandler handler = Thread.getDefaultUncaughtExceptionHandler();
                    if (handler instanceof BA.B4AExceptionHandler) {
                        ((BA.B4AExceptionHandler) handler).original.uncaughtException(Thread.currentThread(), t);
                    } else {
                        handler.uncaughtException(Thread.currentThread(), t);
                    }
                }
                return true;
            } finally {
                insideHandler = false;
            }
        }

        public static void callOSExceptionHandler(B4AException e) {
            Thread.UncaughtExceptionHandler handler = Thread.getDefaultUncaughtExceptionHandler();
            if (handler instanceof BA.B4AExceptionHandler) {
                ((BA.B4AExceptionHandler) handler).original.uncaughtException(Thread.currentThread(), e.getObject());
            } else {
                handler.uncaughtException(Thread.currentThread(), e.getObject());
            }
        }
    }
}
