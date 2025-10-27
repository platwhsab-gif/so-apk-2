package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class t0 implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzadk f7134g;

    t0(zzadk zzadkVar) {
        this.f7134g = zzadkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f7134g.f7556f) {
            zzadk zzadkVar = this.f7134g;
            if (zzadkVar.f7562l == null) {
                return;
            }
            zzadkVar.f();
            this.f7134g.q(2, "Timed out waiting for ad response.");
        }
    }
}
