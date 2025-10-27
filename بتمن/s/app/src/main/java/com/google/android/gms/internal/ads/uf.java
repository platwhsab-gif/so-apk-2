package com.google.android.gms.internal.ads;

import android.view.View;

/* loaded from: classes.dex */
final class uf implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ View f7215g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ zzgk f7216h;

    uf(zzgk zzgkVar, View view) {
        this.f7216h = zzgkVar;
        this.f7215g = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7216h.i(this.f7215g);
    }
}
