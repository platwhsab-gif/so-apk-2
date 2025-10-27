package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public final class zzacp implements zzacd<zzos> {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f7537a;

    public zzacp(boolean z8) {
        this.f7537a = z8;
    }

    @Override // com.google.android.gms.internal.ads.zzacd
    public final /* synthetic */ zzpb a(zzabv zzabvVar, JSONObject jSONObject) throws ExecutionException, JSONException, InterruptedException {
        m.g gVar = new m.g();
        m.g gVar2 = new m.g();
        zzanz<zzoj> zzanzVarP = zzabvVar.p(jSONObject);
        zzanz<zzaqw> zzanzVarL = zzabvVar.l(jSONObject, "video");
        JSONArray jSONArray = jSONObject.getJSONArray("custom_assets");
        for (int i8 = 0; i8 < jSONArray.length(); i8++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i8);
            String string = jSONObject2.getString("type");
            if ("string".equals(string)) {
                gVar2.put(jSONObject2.getString("name"), jSONObject2.getString("string_value"));
            } else if ("image".equals(string)) {
                gVar.put(jSONObject2.getString("name"), zzabvVar.f(jSONObject2, "image_value", this.f7537a));
            } else {
                String strValueOf = String.valueOf(string);
                zzane.i(strValueOf.length() != 0 ? "Unknown custom asset type: ".concat(strValueOf) : new String("Unknown custom asset type: "));
            }
        }
        zzaqw zzaqwVarM = zzabv.m(zzanzVarL);
        String string2 = jSONObject.getString("custom_template_id");
        m.g gVar3 = new m.g();
        for (int i9 = 0; i9 < gVar.size(); i9++) {
            gVar3.put(gVar.i(i9), ((Future) gVar.m(i9)).get());
        }
        return new zzos(string2, gVar3, gVar2, zzanzVarP.get(), zzaqwVarM != null ? zzaqwVarM.r0() : null, zzaqwVarM != null ? zzaqwVarM.getView() : null);
    }
}
