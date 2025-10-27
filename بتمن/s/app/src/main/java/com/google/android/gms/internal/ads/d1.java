package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class d1 implements zzaoo<zzwb> {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ c1 f6539a;

    d1(c1 c1Var) {
        this.f6539a = c1Var;
    }

    @Override // com.google.android.gms.internal.ads.zzaoo
    public final /* synthetic */ void a(zzwb zzwbVar) {
        try {
            zzwbVar.q("AFMA_getAdapterLessMediationAd", this.f6539a.f6508g);
        } catch (Exception e8) {
            zzane.d("Error requesting an ad url", e8);
            zzafa.f7681o.b(this.f6539a.f6509h);
        }
    }
}
