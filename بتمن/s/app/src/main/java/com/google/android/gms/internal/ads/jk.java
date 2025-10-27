package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class jk implements zzaoo<zzuu> {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ zzvw f6793a;

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ zzvf f6794b;

    jk(zzvf zzvfVar, zzvw zzvwVar) {
        this.f6794b = zzvfVar;
        this.f6793a = zzvwVar;
    }

    @Override // com.google.android.gms.internal.ads.zzaoo
    public final /* synthetic */ void a(zzuu zzuuVar) {
        synchronized (this.f6794b.f9868a) {
            this.f6794b.f9875h = 0;
            if (this.f6794b.f9874g != null && this.f6793a != this.f6794b.f9874g) {
                zzakb.l("New JS engine is loaded, marking previous one as destroyable.");
                this.f6794b.f9874g.h();
            }
            this.f6794b.f9874g = this.f6793a;
        }
    }
}
