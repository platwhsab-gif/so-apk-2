package anywheresoftware.b4a.objects;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import anywheresoftware.b4a.BA;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

@BA.ActivityObject
/* loaded from: classes.dex */
public class ServiceHelper {
    private static Method mStartForeground;
    private static Method mStopForeground;
    NotificationManager mNM = (NotificationManager) BA.applicationContext.getSystemService("notification");
    private Service service;
    private static final Class<?>[] mStartForegroundSignature = {Integer.TYPE, Notification.class};
    private static final Class<?>[] mStopForegroundSignature = {Boolean.TYPE};

    @BA.Hide
    public static void init() {
        try {
            mStartForeground = Service.class.getMethod("startForeground", mStartForegroundSignature);
            mStopForeground = Service.class.getMethod("stopForeground", mStopForegroundSignature);
        } catch (NoSuchMethodException e) {
            mStopForeground = null;
            mStartForeground = null;
        }
    }

    public ServiceHelper(Service service) {
        this.service = service;
    }

    public void StartForeground(int Id, Notification Notification) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (mStartForeground != null) {
            Object[] args = {Integer.valueOf(Id), Notification};
            mStartForeground.invoke(this.service, args);
        } else {
            this.service.setForeground(true);
            this.mNM.notify(Id, Notification);
        }
    }

    public void StopForeground(int Id) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (mStopForeground != null) {
            mStopForeground.invoke(this.service, Boolean.TRUE);
        } else {
            this.mNM.cancel(Id);
            this.service.setForeground(false);
        }
    }
}
