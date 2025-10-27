package anywheresoftware.b4a.objects;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.keywords.Common;
import java.io.ByteArrayOutputStream;
import java.io.PrintWriter;
import java.lang.Thread;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;

@BA.ActivityObject
/* loaded from: classes.dex */
public class ServiceHelper {
    NotificationManager mNM = (NotificationManager) BA.applicationContext.getSystemService("notification");
    private Service service;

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

    @BA.Hide
    public static class StarterHelper {
        private static boolean alreadyRun;
        private static boolean insideHandler;
        private static BA serviceProcessBA;
        public static Runnable waitForLayout;

        public static boolean startFromActivity(BA ba, Runnable waitForLayout2, boolean noStarter) {
            if (alreadyRun || noStarter) {
                return true;
            }
            alreadyRun = true;
            waitForLayout = waitForLayout2;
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

        public static boolean onStartCommand(BA ba) {
            if (ba != null && ba == serviceProcessBA) {
                try {
                    Common.StartService(ba, "starter");
                    serviceProcessBA = null;
                    return false;
                } catch (ClassNotFoundException e) {
                    throw new RuntimeException(e);
                }
            }
            return true;
        }

        public static boolean handleUncaughtException(Throwable t, BA ba) throws IllegalAccessException, NoSuchFieldException, SecurityException, ClassNotFoundException, IllegalArgumentException {
            if (insideHandler) {
                Thread.getDefaultUncaughtExceptionHandler().uncaughtException(Thread.currentThread(), t);
                return true;
            }
            try {
                insideHandler = true;
                if (!alreadyRun || !Common.SubExists(ba, "starter", "application_error")) {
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
                Boolean res = (Boolean) Common.CallSubNew3(ba, "starter", "application_error", exc, new String(b, Charset.forName("UTF8")));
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
