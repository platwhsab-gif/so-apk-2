package com.google.android.gms.internal.ads;

import java.util.Map;

/* loaded from: classes.dex */
final class qh implements com.google.android.gms.ads.internal.gmsg.zzv<Object> {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ zzacm f7052a;

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ mh f7053b;

    qh(mh mhVar, zzacm zzacmVar) {
        this.f7053b = mhVar;
        this.f7052a = zzacmVar;
    }

    @Override // com.google.android.gms.ads.internal.gmsg.zzv
    public final void zza(Object obj, Map<String, String> map) {
        zzaqw zzaqwVar = (zzaqw) this.f7053b.f6915a.get();
        if (zzaqwVar == null) {
            this.f7052a.O("/hideOverlay", this);
        } else {
            zzaqwVar.getView().setVisibility(8);
        }
    }
}
