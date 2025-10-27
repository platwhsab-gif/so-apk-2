package com.google.android.gms.ads.internal;

import com.google.android.gms.internal.ads.zzjj;

/* loaded from: classes.dex */
final class e implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzjj f4969g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ int f4970h;

    /* renamed from: i, reason: collision with root package name */
    private final /* synthetic */ zzah f4971i;

    e(zzah zzahVar, zzjj zzjjVar, int i8) {
        this.f4971i = zzahVar;
        this.f4969g = zzjjVar;
        this.f4970h = i8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f4971i.f5226y) {
            this.f4971i.q7(this.f4969g, this.f4970h);
        }
    }
}
