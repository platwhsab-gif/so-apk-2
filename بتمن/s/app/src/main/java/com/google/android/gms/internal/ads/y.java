package com.google.android.gms.internal.ads;

import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
final class y implements ViewTreeObserver.OnScrollChangedListener {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ WeakReference f7363g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ zzace f7364h;

    y(zzace zzaceVar, WeakReference weakReference) {
        this.f7364h = zzaceVar;
        this.f7363g = weakReference;
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        this.f7364h.d(this.f7363g, true);
    }
}
