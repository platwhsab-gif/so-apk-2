package com.google.android.gms.ads.internal;

/* loaded from: classes.dex */
final /* synthetic */ class h0 implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final zzbl f5051g;

    private h0(zzbl zzblVar) {
        this.f5051g = zzblVar;
    }

    static Runnable a(zzbl zzblVar) {
        return new h0(zzblVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f5051g.c();
    }
}
