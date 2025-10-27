package com.google.android.gms.internal.ads;

import org.json.JSONObject;

/* loaded from: classes.dex */
final class cf implements zzaoo<zzwb> {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ JSONObject f6527a;

    cf(zzff zzffVar, JSONObject jSONObject) {
        this.f6527a = jSONObject;
    }

    @Override // com.google.android.gms.internal.ads.zzaoo
    public final /* synthetic */ void a(zzwb zzwbVar) {
        zzwbVar.q("AFMA_updateActiveView", this.f6527a);
    }
}
