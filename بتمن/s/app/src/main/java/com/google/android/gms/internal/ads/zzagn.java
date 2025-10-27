package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.zzbv;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public final class zzagn implements zzafr {

    /* renamed from: a, reason: collision with root package name */
    private zzwf<JSONObject, JSONObject> f7826a;

    /* renamed from: b, reason: collision with root package name */
    private zzwf<JSONObject, JSONObject> f7827b;

    public zzagn(Context context) {
        zzwn zzwnVarA = zzbv.t().a(context, zzang.r());
        zzwj<JSONObject> zzwjVar = zzwk.f9888b;
        this.f7826a = zzwnVarA.a("google.afma.request.getAdDictionary", zzwjVar, zzwjVar);
        this.f7827b = zzbv.t().a(context, zzang.r()).a("google.afma.sdkConstants.getSdkConstants", zzwjVar, zzwjVar);
    }

    @Override // com.google.android.gms.internal.ads.zzafr
    public final zzwf<JSONObject, JSONObject> a() {
        return this.f7827b;
    }

    @Override // com.google.android.gms.internal.ads.zzafr
    public final zzwf<JSONObject, JSONObject> b() {
        return this.f7826a;
    }
}
