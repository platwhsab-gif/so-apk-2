package com.google.android.gms.internal.ads;

import android.view.View;

/* loaded from: classes.dex */
final class r6 implements View.OnAttachStateChangeListener {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzait f7070g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ zzasj f7071h;

    r6(zzasj zzasjVar, zzait zzaitVar) {
        this.f7071h = zzasjVar;
        this.f7070g = zzaitVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f7071h.K(view, this.f7070g, 10);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
