package anywheresoftware.b4a.objects;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.keywords.Common;
import java.lang.reflect.InvocationTargetException;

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
    }
}
