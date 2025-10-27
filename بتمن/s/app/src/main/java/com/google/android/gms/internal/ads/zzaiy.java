package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.common.util.VisibleForTesting;
import java.lang.reflect.Method;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

@zzadh
/* loaded from: classes.dex */
public final class zzaiy {

    /* renamed from: a, reason: collision with root package name */
    private final AtomicReference<ThreadPoolExecutor> f7918a = new AtomicReference<>(null);

    /* renamed from: b, reason: collision with root package name */
    private final Object f7919b = new Object();

    /* renamed from: c, reason: collision with root package name */
    private String f7920c = null;

    /* renamed from: d, reason: collision with root package name */
    @VisibleForTesting
    private final AtomicBoolean f7921d = new AtomicBoolean(false);

    /* renamed from: e, reason: collision with root package name */
    @VisibleForTesting
    private final AtomicInteger f7922e = new AtomicInteger(-1);

    /* renamed from: f, reason: collision with root package name */
    private final AtomicReference<Object> f7923f = new AtomicReference<>(null);

    /* renamed from: g, reason: collision with root package name */
    private final AtomicReference<Object> f7924g = new AtomicReference<>(null);

    /* renamed from: h, reason: collision with root package name */
    private ConcurrentMap<String, Method> f7925h = new ConcurrentHashMap(9);

    private static Bundle a(Context context, String str, boolean z8) {
        Bundle bundle = new Bundle();
        try {
            bundle.putLong("_aeid", Long.parseLong(str));
        } catch (NullPointerException | NumberFormatException e8) {
            String strValueOf = String.valueOf(str);
            zzane.d(strValueOf.length() != 0 ? "Invalid event ID: ".concat(strValueOf) : new String("Invalid event ID: "), e8);
        }
        if (z8) {
            bundle.putInt("_r", 1);
        }
        return bundle;
    }

    private final Object b(String str, Context context) {
        if (!g(context, "com.google.android.gms.measurement.AppMeasurement", this.f7923f, true)) {
            return null;
        }
        try {
            return t(context, str).invoke(this.f7923f.get(), new Object[0]);
        } catch (Exception e8) {
            f(e8, str, true);
            return null;
        }
    }

    private final void c(Context context, String str, Bundle bundle) {
        if (v(context) && g(context, "com.google.android.gms.measurement.AppMeasurement", this.f7923f, true)) {
            try {
                j(context).invoke(this.f7923f.get(), "am", str, bundle);
            } catch (Exception e8) {
                f(e8, "logEventInternal", true);
            }
        }
    }

    private final void f(Exception exc, String str, boolean z8) {
        if (this.f7921d.get()) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 30);
        sb.append("Invoke Firebase method ");
        sb.append(str);
        sb.append(" error.");
        zzane.i(sb.toString());
        if (z8) {
            zzane.i("The Google Mobile Ads SDK will not integrate with Firebase. Admob/Firebase integration requires the latest Firebase SDK jar, but Firebase SDK is either missing or out of date");
            this.f7921d.set(true);
        }
    }

    private final boolean g(Context context, String str, AtomicReference<Object> atomicReference, boolean z8) {
        if (atomicReference.get() == null) {
            try {
                atomicReference.compareAndSet(null, context.getClassLoader().loadClass(str).getDeclaredMethod("getInstance", Context.class).invoke(null, context));
            } catch (Exception e8) {
                f(e8, "getInstance", z8);
                return false;
            }
        }
        return true;
    }

    private final Method j(Context context) {
        Method method = this.f7925h.get("logEventInternal");
        if (method != null) {
            return method;
        }
        try {
            Method declaredMethod = context.getClassLoader().loadClass("com.google.android.gms.measurement.AppMeasurement").getDeclaredMethod("logEventInternal", String.class, String.class, Bundle.class);
            this.f7925h.put("logEventInternal", declaredMethod);
            return declaredMethod;
        } catch (Exception e8) {
            f(e8, "logEventInternal", true);
            return null;
        }
    }

    private final void m(Context context, String str, String str2) {
        if (g(context, "com.google.android.gms.measurement.AppMeasurement", this.f7923f, true)) {
            try {
                s(context, str2).invoke(this.f7923f.get(), str);
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 37 + String.valueOf(str).length());
                sb.append("Invoke Firebase method ");
                sb.append(str2);
                sb.append(", Ad Unit Id: ");
                sb.append(str);
                zzakb.l(sb.toString());
            } catch (Exception e8) {
                f(e8, str2, false);
            }
        }
    }

    private final Method s(Context context, String str) {
        Method method = this.f7925h.get(str);
        if (method != null) {
            return method;
        }
        try {
            Method declaredMethod = context.getClassLoader().loadClass("com.google.android.gms.measurement.AppMeasurement").getDeclaredMethod(str, String.class);
            this.f7925h.put(str, declaredMethod);
            return declaredMethod;
        } catch (Exception e8) {
            f(e8, str, false);
            return null;
        }
    }

    private final Method t(Context context, String str) {
        Method method = this.f7925h.get(str);
        if (method != null) {
            return method;
        }
        try {
            Method declaredMethod = context.getClassLoader().loadClass("com.google.android.gms.measurement.AppMeasurement").getDeclaredMethod(str, new Class[0]);
            this.f7925h.put(str, declaredMethod);
            return declaredMethod;
        } catch (Exception e8) {
            f(e8, str, false);
            return null;
        }
    }

    private final Method u(Context context, String str) {
        Method method = this.f7925h.get(str);
        if (method != null) {
            return method;
        }
        try {
            Method declaredMethod = context.getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics").getDeclaredMethod(str, Activity.class, String.class, String.class);
            this.f7925h.put(str, declaredMethod);
            return declaredMethod;
        } catch (Exception e8) {
            f(e8, str, false);
            return null;
        }
    }

    public final boolean A(Context context) {
        return ((Boolean) zzkb.g().c(zznk.Q0)).booleanValue() && v(context);
    }

    public final String B(Context context) {
        if (!v(context) || !g(context, "com.google.android.gms.measurement.AppMeasurement", this.f7923f, true)) {
            return "";
        }
        try {
            String str = (String) t(context, "getCurrentScreenName").invoke(this.f7923f.get(), new Object[0]);
            if (str == null) {
                str = (String) t(context, "getCurrentScreenClass").invoke(this.f7923f.get(), new Object[0]);
            }
            return str != null ? str : "";
        } catch (Exception e8) {
            f(e8, "getCurrentScreenName", false);
            return "";
        }
    }

    public final String C(Context context) {
        if (!v(context)) {
            return null;
        }
        synchronized (this.f7919b) {
            String str = this.f7920c;
            if (str != null) {
                return str;
            }
            String str2 = (String) b("getGmpAppId", context);
            this.f7920c = str2;
            return str2;
        }
    }

    public final void d(Context context, String str, String str2) {
        if (v(context)) {
            c(context, str, a(context, str2, "_ac".equals(str)));
        }
    }

    public final void e(Context context, String str, String str2, String str3, int i8) {
        if (v(context)) {
            Bundle bundleA = a(context, str, false);
            bundleA.putString("_ai", str2);
            bundleA.putString("type", str3);
            bundleA.putInt("value", i8);
            c(context, "_ar", bundleA);
            StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 75);
            sb.append("Log a Firebase reward video event, reward type: ");
            sb.append(str3);
            sb.append(", reward value: ");
            sb.append(i8);
            zzakb.l(sb.toString());
        }
    }

    public final String h(final Context context) {
        if (!v(context)) {
            return null;
        }
        long jLongValue = ((Long) zzkb.g().c(zznk.T0)).longValue();
        if (jLongValue < 0) {
            return (String) b("getAppInstanceId", context);
        }
        if (this.f7918a.get() == null) {
            AtomicReference<ThreadPoolExecutor> atomicReference = this.f7918a;
            zzna<Integer> zznaVar = zznk.U0;
            atomicReference.compareAndSet(null, new ThreadPoolExecutor(((Integer) zzkb.g().c(zznaVar)).intValue(), ((Integer) zzkb.g().c(zznaVar)).intValue(), 1L, TimeUnit.MINUTES, new LinkedBlockingQueue(), new f2(this)));
        }
        Future futureSubmit = this.f7918a.get().submit(new Callable(this, context) { // from class: com.google.android.gms.internal.ads.e2

            /* renamed from: a, reason: collision with root package name */
            private final zzaiy f6584a;

            /* renamed from: b, reason: collision with root package name */
            private final Context f6585b;

            {
                this.f6584a = this;
                this.f6585b = context;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f6584a.k(this.f6585b);
            }
        });
        try {
            return (String) futureSubmit.get(jLongValue, TimeUnit.MILLISECONDS);
        } catch (Exception e8) {
            futureSubmit.cancel(true);
            if (e8 instanceof TimeoutException) {
                return "TIME_OUT";
            }
            return null;
        }
    }

    public final String i(Context context) {
        Object objB;
        if (v(context) && (objB = b("generateEventId", context)) != null) {
            return objB.toString();
        }
        return null;
    }

    final /* synthetic */ String k(Context context) throws Exception {
        return (String) b("getAppInstanceId", context);
    }

    public final void l(Context context, String str) {
        if (v(context)) {
            m(context, str, "beginAdUnitExposure");
        }
    }

    public final void n(Context context, String str) {
        if (v(context)) {
            m(context, str, "endAdUnitExposure");
        }
    }

    public final void o(Context context, String str) {
        if (v(context) && (context instanceof Activity) && g(context, "com.google.firebase.analytics.FirebaseAnalytics", this.f7924g, false)) {
            try {
                u(context, "setCurrentScreen").invoke(this.f7924g.get(), (Activity) context, str, context.getPackageName());
            } catch (Exception e8) {
                f(e8, "setCurrentScreen", false);
            }
        }
    }

    public final void p(Context context, String str) {
        d(context, "_ac", str);
    }

    public final void q(Context context, String str) {
        d(context, "_ai", str);
    }

    public final void r(Context context, String str) {
        d(context, "_aq", str);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean v(android.content.Context r5) {
        /*
            r4 = this;
            com.google.android.gms.internal.ads.zzna<java.lang.Boolean> r0 = com.google.android.gms.internal.ads.zznk.J0
            com.google.android.gms.internal.ads.zzni r1 = com.google.android.gms.internal.ads.zzkb.g()
            java.lang.Object r0 = r1.c(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1 = 0
            if (r0 == 0) goto L51
            java.util.concurrent.atomic.AtomicBoolean r0 = r4.f7921d
            boolean r0 = r0.get()
            if (r0 == 0) goto L1c
            goto L51
        L1c:
            java.util.concurrent.atomic.AtomicInteger r0 = r4.f7922e
            int r0 = r0.get()
            r2 = -1
            r3 = 1
            if (r0 != r2) goto L48
            com.google.android.gms.internal.ads.zzkb.b()
            boolean r0 = com.google.android.gms.internal.ads.zzamu.n(r5)
            if (r0 != 0) goto L43
            com.google.android.gms.internal.ads.zzkb.b()
            boolean r5 = com.google.android.gms.internal.ads.zzamu.q(r5)
            if (r5 == 0) goto L43
            java.lang.String r5 = "Google Play Service is out of date, the Google Mobile Ads SDK will not integrate with Firebase. Admob/Firebase integration requires updated Google Play Service."
            com.google.android.gms.internal.ads.zzane.i(r5)
            java.util.concurrent.atomic.AtomicInteger r5 = r4.f7922e
            r5.set(r1)
            goto L48
        L43:
            java.util.concurrent.atomic.AtomicInteger r5 = r4.f7922e
            r5.set(r3)
        L48:
            java.util.concurrent.atomic.AtomicInteger r5 = r4.f7922e
            int r5 = r5.get()
            if (r5 != r3) goto L51
            return r3
        L51:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaiy.v(android.content.Context):boolean");
    }

    public final boolean w(Context context) {
        return ((Boolean) zzkb.g().c(zznk.K0)).booleanValue() && v(context);
    }

    public final boolean x(Context context) {
        return ((Boolean) zzkb.g().c(zznk.L0)).booleanValue() && v(context);
    }

    public final boolean y(Context context) {
        return ((Boolean) zzkb.g().c(zznk.M0)).booleanValue() && v(context);
    }

    public final boolean z(Context context) {
        return ((Boolean) zzkb.g().c(zznk.N0)).booleanValue() && v(context);
    }
}
