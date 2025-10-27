package androidx.core.app;

import android.app.Activity;
import android.app.Application;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

/* loaded from: classes.dex */
final class c {

    /* renamed from: a, reason: collision with root package name */
    protected static final Class<?> f1615a;

    /* renamed from: b, reason: collision with root package name */
    protected static final Field f1616b;

    /* renamed from: c, reason: collision with root package name */
    protected static final Field f1617c;

    /* renamed from: d, reason: collision with root package name */
    protected static final Method f1618d;

    /* renamed from: e, reason: collision with root package name */
    protected static final Method f1619e;

    /* renamed from: f, reason: collision with root package name */
    protected static final Method f1620f;

    /* renamed from: g, reason: collision with root package name */
    private static final Handler f1621g = new Handler(Looper.getMainLooper());

    class a implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ d f1622g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ Object f1623h;

        a(d dVar, Object obj) {
            this.f1622g = dVar;
            this.f1623h = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f1622g.f1628g = this.f1623h;
        }
    }

    class b implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ Application f1624g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ d f1625h;

        b(Application application, d dVar) {
            this.f1624g = application;
            this.f1625h = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f1624g.unregisterActivityLifecycleCallbacks(this.f1625h);
        }
    }

    /* renamed from: androidx.core.app.c$c, reason: collision with other inner class name */
    class RunnableC0023c implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ Object f1626g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ Object f1627h;

        RunnableC0023c(Object obj, Object obj2) {
            this.f1626g = obj;
            this.f1627h = obj2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Method method = c.f1618d;
                if (method != null) {
                    method.invoke(this.f1626g, this.f1627h, Boolean.FALSE, "AppCompat recreation");
                } else {
                    c.f1619e.invoke(this.f1626g, this.f1627h, Boolean.FALSE);
                }
            } catch (RuntimeException e8) {
                if (e8.getClass() == RuntimeException.class && e8.getMessage() != null && e8.getMessage().startsWith("Unable to stop")) {
                    throw e8;
                }
            } catch (Throwable th) {
                Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
            }
        }
    }

    private static final class d implements Application.ActivityLifecycleCallbacks {

        /* renamed from: g, reason: collision with root package name */
        Object f1628g;

        /* renamed from: h, reason: collision with root package name */
        private Activity f1629h;

        /* renamed from: i, reason: collision with root package name */
        private final int f1630i;

        /* renamed from: j, reason: collision with root package name */
        private boolean f1631j = false;

        /* renamed from: k, reason: collision with root package name */
        private boolean f1632k = false;

        /* renamed from: l, reason: collision with root package name */
        private boolean f1633l = false;

        d(Activity activity) {
            this.f1629h = activity;
            this.f1630i = activity.hashCode();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (this.f1629h == activity) {
                this.f1629h = null;
                this.f1632k = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (!this.f1632k || this.f1633l || this.f1631j || !c.h(this.f1628g, this.f1630i, activity)) {
                return;
            }
            this.f1633l = true;
            this.f1628g = null;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (this.f1629h == activity) {
                this.f1631j = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }

    static {
        Class<?> clsA = a();
        f1615a = clsA;
        f1616b = b();
        f1617c = f();
        f1618d = d(clsA);
        f1619e = c(clsA);
        f1620f = e(clsA);
    }

    private static Class<?> a() {
        try {
            return Class.forName("android.app.ActivityThread");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Field b() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mMainThread");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method c(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method d(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE, String.class);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method e(Class<?> cls) {
        if (g() && cls != null) {
            try {
                Class<?> cls2 = Boolean.TYPE;
                Method declaredMethod = cls.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, Integer.TYPE, cls2, Configuration.class, Configuration.class, cls2, cls2);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    private static Field f() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mToken");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static boolean g() {
        int i8 = Build.VERSION.SDK_INT;
        return i8 == 26 || i8 == 27;
    }

    protected static boolean h(Object obj, int i8, Activity activity) {
        try {
            Object obj2 = f1617c.get(activity);
            if (obj2 == obj && activity.hashCode() == i8) {
                f1621g.postAtFrontOfQueue(new RunnableC0023c(f1616b.get(activity), obj2));
                return true;
            }
            return false;
        } catch (Throwable th) {
            Log.e("ActivityRecreator", "Exception while fetching field values", th);
            return false;
        }
    }

    static boolean i(Activity activity) {
        Object obj;
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
            return true;
        }
        if (g() && f1620f == null) {
            return false;
        }
        if (f1619e == null && f1618d == null) {
            return false;
        }
        try {
            Object obj2 = f1617c.get(activity);
            if (obj2 == null || (obj = f1616b.get(activity)) == null) {
                return false;
            }
            Application application = activity.getApplication();
            d dVar = new d(activity);
            application.registerActivityLifecycleCallbacks(dVar);
            Handler handler = f1621g;
            handler.post(new a(dVar, obj2));
            try {
                if (g()) {
                    Method method = f1620f;
                    Boolean bool = Boolean.FALSE;
                    method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                } else {
                    activity.recreate();
                }
                handler.post(new b(application, dVar));
                return true;
            } catch (Throwable th) {
                f1621g.post(new b(application, dVar));
                throw th;
            }
        } catch (Throwable unused) {
            return false;
        }
    }
}
