package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import com.google.android.gms.ads.internal.zzbv;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@TargetApi(14)
/* loaded from: classes.dex */
final class sf implements Application.ActivityLifecycleCallbacks {

    /* renamed from: g, reason: collision with root package name */
    private Activity f7115g;

    /* renamed from: h, reason: collision with root package name */
    private Context f7116h;

    /* renamed from: n, reason: collision with root package name */
    private Runnable f7122n;

    /* renamed from: p, reason: collision with root package name */
    private long f7124p;

    /* renamed from: i, reason: collision with root package name */
    private final Object f7117i = new Object();

    /* renamed from: j, reason: collision with root package name */
    private boolean f7118j = true;

    /* renamed from: k, reason: collision with root package name */
    private boolean f7119k = false;

    /* renamed from: l, reason: collision with root package name */
    private final List<zzgj> f7120l = new ArrayList();

    /* renamed from: m, reason: collision with root package name */
    private final List<zzgw> f7121m = new ArrayList();

    /* renamed from: o, reason: collision with root package name */
    private boolean f7123o = false;

    sf() {
    }

    private final void c(Activity activity) {
        synchronized (this.f7117i) {
            if (!activity.getClass().getName().startsWith("com.google.android.gms.ads")) {
                this.f7115g = activity;
            }
        }
    }

    static /* synthetic */ boolean g(sf sfVar, boolean z8) {
        sfVar.f7118j = false;
        return false;
    }

    public final Activity a() {
        return this.f7115g;
    }

    public final Context b() {
        return this.f7116h;
    }

    public final void e(Application application, Context context) {
        if (this.f7123o) {
            return;
        }
        application.registerActivityLifecycleCallbacks(this);
        if (context instanceof Activity) {
            c((Activity) context);
        }
        this.f7116h = application;
        this.f7124p = ((Long) zzkb.g().c(zznk.f9486h1)).longValue();
        this.f7123o = true;
    }

    public final void f(zzgj zzgjVar) {
        synchronized (this.f7117i) {
            this.f7120l.add(zzgjVar);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        synchronized (this.f7117i) {
            Activity activity2 = this.f7115g;
            if (activity2 == null) {
                return;
            }
            if (activity2.equals(activity)) {
                this.f7115g = null;
            }
            Iterator<zzgw> it = this.f7121m.iterator();
            while (it.hasNext()) {
                try {
                    if (it.next().a(activity)) {
                        it.remove();
                    }
                } catch (Exception e8) {
                    zzbv.j().g(e8, "AppActivityTracker.ActivityListener.onActivityDestroyed");
                    zzane.d("", e8);
                }
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        c(activity);
        synchronized (this.f7117i) {
            Iterator<zzgw> it = this.f7121m.iterator();
            while (it.hasNext()) {
                try {
                    it.next().onActivityPaused(activity);
                } catch (Exception e8) {
                    zzbv.j().g(e8, "AppActivityTracker.ActivityListener.onActivityPaused");
                    zzane.d("", e8);
                }
            }
        }
        this.f7119k = true;
        Runnable runnable = this.f7122n;
        if (runnable != null) {
            zzakk.f8052h.removeCallbacks(runnable);
        }
        Handler handler = zzakk.f8052h;
        tf tfVar = new tf(this);
        this.f7122n = tfVar;
        handler.postDelayed(tfVar, this.f7124p);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        c(activity);
        this.f7119k = false;
        boolean z8 = !this.f7118j;
        this.f7118j = true;
        Runnable runnable = this.f7122n;
        if (runnable != null) {
            zzakk.f8052h.removeCallbacks(runnable);
        }
        synchronized (this.f7117i) {
            Iterator<zzgw> it = this.f7121m.iterator();
            while (it.hasNext()) {
                try {
                    it.next().onActivityResumed(activity);
                } catch (Exception e8) {
                    zzbv.j().g(e8, "AppActivityTracker.ActivityListener.onActivityResumed");
                    zzane.d("", e8);
                }
            }
            if (z8) {
                Iterator<zzgj> it2 = this.f7120l.iterator();
                while (it2.hasNext()) {
                    try {
                        it2.next().a(true);
                    } catch (Exception e9) {
                        zzane.d("", e9);
                    }
                }
            } else {
                zzane.f("App is still foreground.");
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        c(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}
