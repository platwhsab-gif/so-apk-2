package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class kk implements zzaom {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ zzvw f6842a;

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ zzvf f6843b;

    kk(zzvf zzvfVar, zzvw zzvwVar) {
        this.f6843b = zzvfVar;
        this.f6842a = zzvwVar;
    }

    @Override // com.google.android.gms.internal.ads.zzaom
    public final void run() {
        synchronized (this.f6843b.f9868a) {
            this.f6843b.f9875h = 1;
            zzakb.l("Failed loading new engine. Marking new engine destroyable.");
            this.f6842a.h();
        }
    }
}
