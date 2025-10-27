package com.google.android.gms.ads.internal;

import com.google.android.gms.internal.ads.zzanj;
import com.google.android.gms.internal.ads.zzano;
import com.google.android.gms.internal.ads.zzanz;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
final /* synthetic */ class c implements zzanj {

    /* renamed from: a, reason: collision with root package name */
    static final zzanj f4964a = new c();

    private c() {
    }

    @Override // com.google.android.gms.internal.ads.zzanj
    public final zzanz b(Object obj) throws JSONException {
        JSONObject jSONObject = (JSONObject) obj;
        if (jSONObject.optBoolean("isSuccessful", false)) {
            zzbv.j().z().G(jSONObject.getString("appSettingsJson"));
        }
        return zzano.m(null);
    }
}
