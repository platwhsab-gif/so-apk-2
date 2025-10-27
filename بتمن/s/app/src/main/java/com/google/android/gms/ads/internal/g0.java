package com.google.android.gms.ads.internal;

/* loaded from: classes.dex */
final /* synthetic */ class g0 implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final zzbl f4980g;

    private g0(zzbl zzblVar) {
        this.f4980g = zzblVar;
    }

    static Runnable a(zzbl zzblVar) {
        return new g0(zzblVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f4980g.b();
    }
}
