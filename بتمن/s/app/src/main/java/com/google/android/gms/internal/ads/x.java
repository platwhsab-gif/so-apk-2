package com.google.android.gms.internal.ads;

import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
final class x implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ WeakReference f7304g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ zzace f7305h;

    x(zzace zzaceVar, WeakReference weakReference) {
        this.f7305h = zzaceVar;
        this.f7304g = weakReference;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.f7305h.d(this.f7304g, false);
    }
}
