package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import org.json.JSONException;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public final class zzagf extends zzagh {

    /* renamed from: a, reason: collision with root package name */
    private final Object f7819a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private final Context f7820b;

    /* renamed from: c, reason: collision with root package name */
    private SharedPreferences f7821c;

    /* renamed from: d, reason: collision with root package name */
    private final zzwf<JSONObject, JSONObject> f7822d;

    public zzagf(Context context, zzwf<JSONObject, JSONObject> zzwfVar) {
        this.f7820b = context.getApplicationContext();
        this.f7822d = zzwfVar;
    }

    @Override // com.google.android.gms.internal.ads.zzagh
    public final zzanz<Void> a() {
        synchronized (this.f7819a) {
            if (this.f7821c == null) {
                this.f7821c = this.f7820b.getSharedPreferences("google_ads_flags_meta", 0);
            }
        }
        if (zzbv.m().b() - this.f7821c.getLong("js_last_update", 0L) < ((Long) zzkb.g().c(zznk.L2)).longValue()) {
            return zzano.m(null);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("js", zzang.r().f8152g);
            jSONObject.put("mf", zzkb.g().c(zznk.M2));
            jSONObject.put("cl", "193400285");
            jSONObject.put("rapid_rc", "dev");
            jSONObject.put("rapid_rollup", "HEAD");
            jSONObject.put("dynamite_version", ModuleDescriptor.MODULE_VERSION);
            return zzano.c(this.f7822d.a(jSONObject), new zzank(this) { // from class: com.google.android.gms.internal.ads.p1

                /* renamed from: a, reason: collision with root package name */
                private final zzagf f6984a;

                {
                    this.f6984a = this;
                }

                @Override // com.google.android.gms.internal.ads.zzank
                public final Object apply(Object obj) {
                    return this.f6984a.b((JSONObject) obj);
                }
            }, zzaoe.f8158b);
        } catch (JSONException e8) {
            zzane.d("Unable to populate SDK Core Constants parameters.", e8);
            return zzano.m(null);
        }
    }

    final /* synthetic */ Void b(JSONObject jSONObject) {
        zznk.b(this.f7820b, 1, jSONObject);
        this.f7821c.edit().putLong("js_last_update", zzbv.m().b()).apply();
        return null;
    }
}
