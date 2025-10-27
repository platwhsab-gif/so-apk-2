package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.PowerManager;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.common.util.VisibleForTesting;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;

@TargetApi(14)
@zzadh
/* loaded from: classes.dex */
public final class zzfp implements Application.ActivityLifecycleCallbacks, View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener {

    /* renamed from: v, reason: collision with root package name */
    private static final long f9021v = ((Long) zzkb.g().c(zznk.T1)).longValue();

    /* renamed from: g, reason: collision with root package name */
    private final Context f9022g;

    /* renamed from: h, reason: collision with root package name */
    private Application f9023h;

    /* renamed from: i, reason: collision with root package name */
    private final WindowManager f9024i;

    /* renamed from: j, reason: collision with root package name */
    private final PowerManager f9025j;

    /* renamed from: k, reason: collision with root package name */
    private final KeyguardManager f9026k;

    /* renamed from: l, reason: collision with root package name */
    @VisibleForTesting
    private BroadcastReceiver f9027l;

    /* renamed from: m, reason: collision with root package name */
    private WeakReference<ViewTreeObserver> f9028m;

    /* renamed from: n, reason: collision with root package name */
    private WeakReference<View> f9029n;

    /* renamed from: o, reason: collision with root package name */
    private kf f9030o;

    /* renamed from: p, reason: collision with root package name */
    private zzamj f9031p = new zzamj(f9021v);

    /* renamed from: q, reason: collision with root package name */
    private boolean f9032q = false;

    /* renamed from: r, reason: collision with root package name */
    private int f9033r = -1;

    /* renamed from: s, reason: collision with root package name */
    private final HashSet<zzft> f9034s = new HashSet<>();

    /* renamed from: t, reason: collision with root package name */
    private final DisplayMetrics f9035t;

    /* renamed from: u, reason: collision with root package name */
    private final Rect f9036u;

    public zzfp(Context context, View view) {
        Context applicationContext = context.getApplicationContext();
        this.f9022g = applicationContext;
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        this.f9024i = windowManager;
        this.f9025j = (PowerManager) applicationContext.getSystemService("power");
        this.f9026k = (KeyguardManager) context.getSystemService("keyguard");
        if (applicationContext instanceof Application) {
            this.f9023h = (Application) applicationContext;
            this.f9030o = new kf((Application) applicationContext, this);
        }
        this.f9035t = context.getResources().getDisplayMetrics();
        Rect rect = new Rect();
        this.f9036u = rect;
        rect.right = windowManager.getDefaultDisplay().getWidth();
        rect.bottom = windowManager.getDefaultDisplay().getHeight();
        WeakReference<View> weakReference = this.f9029n;
        View view2 = weakReference != null ? weakReference.get() : null;
        if (view2 != null) {
            view2.removeOnAttachStateChangeListener(this);
            h(view2);
        }
        this.f9029n = new WeakReference<>(view);
        if (view != null) {
            if (zzbv.h().b(view)) {
                g(view);
            }
            view.addOnAttachStateChangeListener(this);
        }
    }

    private final Rect a(Rect rect) {
        return new Rect(k(rect.left), k(rect.top), k(rect.right), k(rect.bottom));
    }

    private final void b(Activity activity, int i8) {
        Window window;
        if (this.f9029n == null || (window = activity.getWindow()) == null) {
            return;
        }
        View viewPeekDecorView = window.peekDecorView();
        View view = this.f9029n.get();
        if (view == null || viewPeekDecorView == null || view.getRootView() != viewPeekDecorView.getRootView()) {
            return;
        }
        this.f9033r = i8;
    }

    private final void e() {
        zzbv.f();
        zzakk.f8052h.post(new Cif(this));
    }

    private final void g(View view) {
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            this.f9028m = new WeakReference<>(viewTreeObserver);
            viewTreeObserver.addOnScrollChangedListener(this);
            viewTreeObserver.addOnGlobalLayoutListener(this);
        }
        if (this.f9027l == null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            this.f9027l = new jf(this);
            zzbv.F().c(this.f9022g, this.f9027l, intentFilter);
        }
        Application application = this.f9023h;
        if (application != null) {
            try {
                application.registerActivityLifecycleCallbacks(this.f9030o);
            } catch (Exception e8) {
                zzane.d("Error registering activity lifecycle callbacks.", e8);
            }
        }
    }

    private final void h(View view) {
        try {
            WeakReference<ViewTreeObserver> weakReference = this.f9028m;
            if (weakReference != null) {
                ViewTreeObserver viewTreeObserver = weakReference.get();
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnScrollChangedListener(this);
                    viewTreeObserver.removeGlobalOnLayoutListener(this);
                }
                this.f9028m = null;
            }
        } catch (Exception e8) {
            zzane.d("Error while unregistering listeners from the last ViewTreeObserver.", e8);
        }
        try {
            ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
            if (viewTreeObserver2.isAlive()) {
                viewTreeObserver2.removeOnScrollChangedListener(this);
                viewTreeObserver2.removeGlobalOnLayoutListener(this);
            }
        } catch (Exception e9) {
            zzane.d("Error while unregistering listeners from the ViewTreeObserver.", e9);
        }
        if (this.f9027l != null) {
            try {
                zzbv.F().b(this.f9022g, this.f9027l);
            } catch (IllegalStateException e10) {
                zzane.d("Failed trying to unregister the receiver", e10);
            } catch (Exception e11) {
                zzbv.j().g(e11, "ActiveViewUnit.stopScreenStatusMonitoring");
            }
            this.f9027l = null;
        }
        Application application = this.f9023h;
        if (application != null) {
            try {
                application.unregisterActivityLifecycleCallbacks(this.f9030o);
            } catch (Exception e12) {
                zzane.d("Error registering activity lifecycle callbacks.", e12);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j(int i8) {
        WeakReference<View> weakReference;
        boolean z8;
        boolean z9;
        if (this.f9034s.size() == 0 || (weakReference = this.f9029n) == null) {
            return;
        }
        View view = weakReference.get();
        boolean z10 = i8 == 1;
        boolean z11 = view == null;
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        Rect rect3 = new Rect();
        Rect rect4 = new Rect();
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        if (view != null) {
            boolean globalVisibleRect = view.getGlobalVisibleRect(rect2);
            boolean localVisibleRect = view.getLocalVisibleRect(rect3);
            view.getHitRect(rect4);
            try {
                view.getLocationOnScreen(iArr);
                view.getLocationInWindow(iArr2);
            } catch (Exception e8) {
                zzane.d("Failure getting view location.", e8);
            }
            int i9 = iArr[0];
            rect.left = i9;
            rect.top = iArr[1];
            rect.right = i9 + view.getWidth();
            rect.bottom = rect.top + view.getHeight();
            z8 = globalVisibleRect;
            z9 = localVisibleRect;
        } else {
            z8 = false;
            z9 = false;
        }
        int windowVisibility = view != null ? view.getWindowVisibility() : 8;
        int i10 = this.f9033r;
        if (i10 != -1) {
            windowVisibility = i10;
        }
        boolean z12 = !z11 && zzbv.f().v(view, this.f9025j, this.f9026k) && z8 && z9 && windowVisibility == 0;
        if (z10 && !this.f9031p.a() && z12 == this.f9032q) {
            return;
        }
        if (z12 || this.f9032q || i8 != 1) {
            zzfs zzfsVar = new zzfs(zzbv.m().a(), this.f9025j.isScreenOn(), view != null ? zzbv.h().b(view) : false, view != null ? view.getWindowVisibility() : 8, a(this.f9036u), a(rect), a(rect2), z8, a(rect3), z9, a(rect4), this.f9035t.density, z12);
            Iterator<zzft> it = this.f9034s.iterator();
            while (it.hasNext()) {
                it.next().b(zzfsVar);
            }
            this.f9032q = z12;
        }
    }

    private final int k(int i8) {
        return (int) (i8 / this.f9035t.density);
    }

    public final void d(zzft zzftVar) {
        this.f9034s.add(zzftVar);
        j(3);
    }

    public final void f(zzft zzftVar) {
        this.f9034s.remove(zzftVar);
    }

    public final void i() {
        j(4);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        b(activity, 0);
        j(3);
        e();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        j(3);
        e();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        b(activity, 4);
        j(3);
        e();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        b(activity, 0);
        j(3);
        e();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        j(3);
        e();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        b(activity, 0);
        j(3);
        e();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        j(3);
        e();
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        j(2);
        e();
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        j(1);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f9033r = -1;
        g(view);
        j(3);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f9033r = -1;
        j(3);
        e();
        h(view);
    }
}
