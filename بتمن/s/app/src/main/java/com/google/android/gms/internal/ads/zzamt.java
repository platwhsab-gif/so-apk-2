package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import com.google.android.gms.ads.internal.zzbv;

@zzadh
/* loaded from: classes.dex */
public final class zzamt {

    /* renamed from: a, reason: collision with root package name */
    private final View f8131a;

    /* renamed from: b, reason: collision with root package name */
    private Activity f8132b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f8133c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f8134d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f8135e;

    /* renamed from: f, reason: collision with root package name */
    private ViewTreeObserver.OnGlobalLayoutListener f8136f;

    /* renamed from: g, reason: collision with root package name */
    private ViewTreeObserver.OnScrollChangedListener f8137g;

    public zzamt(Activity activity, View view, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener onScrollChangedListener) {
        this.f8132b = activity;
        this.f8131a = view;
        this.f8136f = onGlobalLayoutListener;
        this.f8137g = onScrollChangedListener;
    }

    private static ViewTreeObserver d(Activity activity) {
        Window window;
        View decorView;
        if (activity == null || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null) {
            return null;
        }
        return decorView.getViewTreeObserver();
    }

    private final void g() {
        ViewTreeObserver viewTreeObserverD;
        ViewTreeObserver viewTreeObserverD2;
        if (this.f8133c) {
            return;
        }
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = this.f8136f;
        if (onGlobalLayoutListener != null) {
            Activity activity = this.f8132b;
            if (activity != null && (viewTreeObserverD2 = d(activity)) != null) {
                viewTreeObserverD2.addOnGlobalLayoutListener(onGlobalLayoutListener);
            }
            zzbv.B();
            zzaor.a(this.f8131a, this.f8136f);
        }
        ViewTreeObserver.OnScrollChangedListener onScrollChangedListener = this.f8137g;
        if (onScrollChangedListener != null) {
            Activity activity2 = this.f8132b;
            if (activity2 != null && (viewTreeObserverD = d(activity2)) != null) {
                viewTreeObserverD.addOnScrollChangedListener(onScrollChangedListener);
            }
            zzbv.B();
            zzaor.b(this.f8131a, this.f8137g);
        }
        this.f8133c = true;
    }

    private final void h() {
        ViewTreeObserver viewTreeObserverD;
        ViewTreeObserver viewTreeObserverD2;
        Activity activity = this.f8132b;
        if (activity != null && this.f8133c) {
            ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = this.f8136f;
            if (onGlobalLayoutListener != null && (viewTreeObserverD2 = d(activity)) != null) {
                zzbv.h().h(viewTreeObserverD2, onGlobalLayoutListener);
            }
            ViewTreeObserver.OnScrollChangedListener onScrollChangedListener = this.f8137g;
            if (onScrollChangedListener != null && (viewTreeObserverD = d(this.f8132b)) != null) {
                viewTreeObserverD.removeOnScrollChangedListener(onScrollChangedListener);
            }
            this.f8133c = false;
        }
    }

    public final void a() {
        this.f8134d = true;
        if (this.f8135e) {
            g();
        }
    }

    public final void b() {
        this.f8134d = false;
        h();
    }

    public final void c(Activity activity) {
        this.f8132b = activity;
    }

    public final void e() {
        this.f8135e = true;
        if (this.f8134d) {
            g();
        }
    }

    public final void f() {
        this.f8135e = false;
        h();
    }
}
