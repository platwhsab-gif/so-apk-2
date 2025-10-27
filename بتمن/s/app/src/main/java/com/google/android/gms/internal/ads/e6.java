package com.google.android.gms.internal.ads;

import android.view.View;

/* loaded from: classes.dex */
final class e6 implements View.OnAttachStateChangeListener {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzait f6591g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ zzaqx f6592h;

    e6(zzaqx zzaqxVar, zzait zzaitVar) {
        this.f6592h = zzaqxVar;
        this.f6591g = zzaitVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f6592h.c(view, this.f6591g, 10);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
