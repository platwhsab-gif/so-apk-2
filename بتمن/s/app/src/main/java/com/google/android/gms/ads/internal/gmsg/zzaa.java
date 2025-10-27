package com.google.android.gms.ads.internal.gmsg;

import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.ads.zzadh;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzaoj;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Future;
import org.json.JSONException;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public final class zzaa implements zzv<Object> {

    /* renamed from: a, reason: collision with root package name */
    @VisibleForTesting
    private final HashMap<String, zzaoj<JSONObject>> f5005a = new HashMap<>();

    public final Future<JSONObject> a(String str) {
        zzaoj<JSONObject> zzaojVar = new zzaoj<>();
        this.f5005a.put(str, zzaojVar);
        return zzaojVar;
    }

    public final void b(String str) {
        zzaoj<JSONObject> zzaojVar = this.f5005a.get(str);
        if (zzaojVar == null) {
            zzane.a("Could not find the ad request for the corresponding ad response.");
            return;
        }
        if (!zzaojVar.isDone()) {
            zzaojVar.cancel(true);
        }
        this.f5005a.remove(str);
    }

    @Override // com.google.android.gms.ads.internal.gmsg.zzv
    public final void zza(Object obj, Map<String, String> map) {
        String str = map.get("request_id");
        String str2 = map.get("fetched_ad");
        zzane.f("Received ad from the cache.");
        zzaoj<JSONObject> zzaojVar = this.f5005a.get(str);
        try {
            if (zzaojVar == null) {
                zzane.a("Could not find the ad request for the corresponding ad response.");
            } else {
                zzaojVar.b(new JSONObject(str2));
            }
        } catch (JSONException e8) {
            zzane.d("Failed constructing JSON object from value passed from javascript", e8);
            zzaojVar.b(null);
        } finally {
            this.f5005a.remove(str);
        }
    }
}
