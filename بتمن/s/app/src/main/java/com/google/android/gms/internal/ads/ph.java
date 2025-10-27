package com.google.android.gms.internal.ads;

import java.util.Map;

/* loaded from: classes.dex */
final class ph implements com.google.android.gms.ads.internal.gmsg.zzv<Object> {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ zzacm f7020a;

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ mh f7021b;

    ph(mh mhVar, zzacm zzacmVar) {
        this.f7021b = mhVar;
        this.f7020a = zzacmVar;
    }

    @Override // com.google.android.gms.ads.internal.gmsg.zzv
    public final void zza(Object obj, Map<String, String> map) {
        zzaqw zzaqwVar = (zzaqw) this.f7021b.f6915a.get();
        if (zzaqwVar == null) {
            this.f7020a.O("/showOverlay", this);
        } else {
            zzaqwVar.getView().setVisibility(0);
        }
    }
}
