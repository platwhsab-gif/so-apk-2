package com.google.android.gms.internal.ads;

import android.view.View;

/* loaded from: classes.dex */
final class q6 implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ View f7033g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ zzait f7034h;

    /* renamed from: i, reason: collision with root package name */
    private final /* synthetic */ int f7035i;

    /* renamed from: j, reason: collision with root package name */
    private final /* synthetic */ zzasj f7036j;

    q6(zzasj zzasjVar, View view, zzait zzaitVar, int i8) {
        this.f7036j = zzasjVar;
        this.f7033g = view;
        this.f7034h = zzaitVar;
        this.f7035i = i8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7036j.K(this.f7033g, this.f7034h, this.f7035i - 1);
    }
}
