package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class mg implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final zzr f6912g;

    /* renamed from: h, reason: collision with root package name */
    private final zzx f6913h;

    /* renamed from: i, reason: collision with root package name */
    private final Runnable f6914i;

    public mg(zzi zziVar, zzr zzrVar, zzx zzxVar, Runnable runnable) {
        this.f6912g = zzrVar;
        this.f6913h = zzxVar;
        this.f6914i = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f6912g.h();
        zzx zzxVar = this.f6913h;
        zzae zzaeVar = zzxVar.f9940c;
        if (zzaeVar == null) {
            this.f6912g.q(zzxVar.f9938a);
        } else {
            this.f6912g.r(zzaeVar);
        }
        if (this.f6913h.f9941d) {
            this.f6912g.s("intermediate-response");
        } else {
            this.f6912g.t("done");
        }
        Runnable runnable = this.f6914i;
        if (runnable != null) {
            runnable.run();
        }
    }
}
