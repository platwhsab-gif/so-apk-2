package com.google.android.gms.ads.internal;

import com.google.android.gms.internal.ads.zzjj;

/* loaded from: classes.dex */
final class d implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzjj f4966g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ zzah f4967h;

    d(zzah zzahVar, zzjj zzjjVar) {
        this.f4967h = zzahVar;
        this.f4966g = zzjjVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f4967h.f5226y) {
            if (this.f4967h.s7()) {
                this.f4967h.v7(this.f4966g);
            } else {
                this.f4967h.q7(this.f4966g, 1);
            }
        }
    }
}
