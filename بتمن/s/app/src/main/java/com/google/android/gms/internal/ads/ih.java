package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class ih implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzoq f6739g;

    ih(zzoq zzoqVar) {
        this.f6739g = zzoqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f6739g.f9687t != null) {
            this.f6739g.f9687t.R0();
            this.f6739g.f9687t.V0();
            this.f6739g.f9687t.E0();
        }
        zzoq.m7(this.f6739g, null);
    }
}
