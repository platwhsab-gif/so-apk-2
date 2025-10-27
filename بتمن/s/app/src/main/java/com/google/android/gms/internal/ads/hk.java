package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
final class hk implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzvw f6711g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ zzuu f6712h;

    /* renamed from: i, reason: collision with root package name */
    private final /* synthetic */ zzvf f6713i;

    hk(zzvf zzvfVar, zzvw zzvwVar, zzuu zzuuVar) {
        this.f6713i = zzvfVar;
        this.f6711g = zzvwVar;
        this.f6712h = zzuuVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f6713i.f9868a) {
            if (this.f6711g.c() != -1 && this.f6711g.c() != 1) {
                this.f6711g.d();
                Executor executor = zzaoe.f8157a;
                zzuu zzuuVar = this.f6712h;
                zzuuVar.getClass();
                executor.execute(ik.a(zzuuVar));
                zzakb.l("Could not receive loaded message in a timely manner. Rejecting.");
            }
        }
    }
}
