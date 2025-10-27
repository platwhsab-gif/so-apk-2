package com.google.android.gms.internal.ads;

import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;

@zzadh
/* loaded from: classes.dex */
abstract class x4 {

    /* renamed from: g, reason: collision with root package name */
    private final WeakReference<View> f7316g;

    public x4(View view) {
        this.f7316g = new WeakReference<>(view);
    }

    private final ViewTreeObserver c() {
        ViewTreeObserver viewTreeObserver;
        View view = this.f7316g.get();
        if (view == null || (viewTreeObserver = view.getViewTreeObserver()) == null || !viewTreeObserver.isAlive()) {
            return null;
        }
        return viewTreeObserver;
    }

    public final void a() {
        ViewTreeObserver viewTreeObserverC = c();
        if (viewTreeObserverC != null) {
            d(viewTreeObserverC);
        }
    }

    public final void b() {
        ViewTreeObserver viewTreeObserverC = c();
        if (viewTreeObserverC != null) {
            e(viewTreeObserverC);
        }
    }

    protected abstract void d(ViewTreeObserver viewTreeObserver);

    protected abstract void e(ViewTreeObserver viewTreeObserver);
}
