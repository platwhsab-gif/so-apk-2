package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class u0 implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzaol f7177g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ zzadk f7178h;

    u0(zzadk zzadkVar, zzaol zzaolVar) {
        this.f7178h = zzadkVar;
        this.f7177g = zzaolVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f7178h.f7556f) {
            zzadk zzadkVar = this.f7178h;
            zzadkVar.f7562l = zzadkVar.j(zzadkVar.f7555e.f7615j, this.f7177g);
            zzadk zzadkVar2 = this.f7178h;
            if (zzadkVar2.f7562l == null) {
                zzadkVar2.q(0, "Could not start the ad request service.");
                zzakk.f8052h.removeCallbacks(this.f7178h.f7561k);
            }
        }
    }
}
