package com.google.android.gms.internal.ads;

import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
final class rh implements com.google.android.gms.ads.internal.gmsg.zzv<Object> {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ zzacm f7083a;

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ mh f7084b;

    rh(mh mhVar, zzacm zzacmVar) {
        this.f7084b = mhVar;
        this.f7083a = zzacmVar;
    }

    @Override // com.google.android.gms.ads.internal.gmsg.zzv
    public final void zza(Object obj, Map<String, String> map) {
        JSONObject jSONObject = new JSONObject();
        try {
            for (String str : map.keySet()) {
                jSONObject.put(str, map.get(str));
            }
            jSONObject.put("id", this.f7084b.f6916b);
            this.f7083a.P("sendMessageToNativeJs", jSONObject);
        } catch (JSONException e8) {
            zzane.d("Unable to dispatch sendMessageToNativeJs event", e8);
        }
    }
}
