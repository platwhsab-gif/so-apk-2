package com.google.android.gms.internal.ads;

import org.json.JSONObject;

/* loaded from: classes.dex */
final class h0 implements zzanl<zzaqw> {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ String f6672a;

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ JSONObject f6673b;

    h0(zzacq zzacqVar, String str, JSONObject jSONObject) {
        this.f6672a = str;
        this.f6673b = jSONObject;
    }

    @Override // com.google.android.gms.internal.ads.zzanl
    public final void a(Throwable th) {
    }

    @Override // com.google.android.gms.internal.ads.zzanl
    public final /* synthetic */ void b(zzaqw zzaqwVar) {
        zzaqwVar.P(this.f6672a, this.f6673b);
    }
}
