package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
final class e0 implements com.google.android.gms.ads.internal.gmsg.zzv<zzaqw> {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ zzaqw f6580a;

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ zzaoj f6581b;

    /* renamed from: c, reason: collision with root package name */
    private final /* synthetic */ zzacq f6582c;

    e0(zzacq zzacqVar, zzaqw zzaqwVar, zzaoj zzaojVar) {
        this.f6582c = zzacqVar;
        this.f6580a = zzaqwVar;
        this.f6581b = zzaojVar;
    }

    @Override // com.google.android.gms.ads.internal.gmsg.zzv
    public final /* synthetic */ void zza(zzaqw zzaqwVar, Map map) {
        JSONObject jSONObject;
        boolean z8;
        try {
            String str = (String) map.get("success");
            String str2 = (String) map.get("failure");
            if (TextUtils.isEmpty(str2)) {
                jSONObject = new JSONObject(str);
                z8 = true;
            } else {
                jSONObject = new JSONObject(str2);
                z8 = false;
            }
            if (this.f6582c.f7545h.equals(jSONObject.optString("ads_id", ""))) {
                this.f6580a.O("/nativeAdPreProcess", this);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("success", z8);
                jSONObject2.put("json", jSONObject);
                this.f6581b.b(jSONObject2);
            }
        } catch (Throwable th) {
            zzane.d("Error while preprocessing json.", th);
            this.f6581b.c(th);
        }
    }
}
