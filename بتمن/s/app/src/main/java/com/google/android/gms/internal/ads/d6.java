package com.google.android.gms.internal.ads;

import android.view.View;

/* loaded from: classes.dex */
final class d6 implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ View f6550g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ zzait f6551h;

    /* renamed from: i, reason: collision with root package name */
    private final /* synthetic */ int f6552i;

    /* renamed from: j, reason: collision with root package name */
    private final /* synthetic */ zzaqx f6553j;

    d6(zzaqx zzaqxVar, View view, zzait zzaitVar, int i8) {
        this.f6553j = zzaqxVar;
        this.f6550g = view;
        this.f6551h = zzaitVar;
        this.f6552i = i8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f6553j.c(this.f6550g, this.f6551h, this.f6552i - 1);
    }
}
