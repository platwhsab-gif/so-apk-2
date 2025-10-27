package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class rk implements zzaoo<zzuu> {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ zzvw f7085a;

    rk(zzvw zzvwVar) {
        this.f7085a = zzvwVar;
    }

    @Override // com.google.android.gms.internal.ads.zzaoo
    public final /* synthetic */ void a(zzuu zzuuVar) {
        final zzuu zzuuVar2 = zzuuVar;
        zzaoe.f8157a.execute(new Runnable(this, zzuuVar2) { // from class: com.google.android.gms.internal.ads.sk

            /* renamed from: g, reason: collision with root package name */
            private final rk f7130g;

            /* renamed from: h, reason: collision with root package name */
            private final zzuu f7131h;

            {
                this.f7130g = this;
                this.f7131h = zzuuVar2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                rk rkVar = this.f7130g;
                zzuu zzuuVar3 = this.f7131h;
                rkVar.f7085a.f9880f.a(zzuuVar3);
                zzuuVar3.destroy();
            }
        });
    }
}
