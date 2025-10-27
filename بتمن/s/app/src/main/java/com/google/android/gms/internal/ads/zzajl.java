package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.google.android.gms.ads.internal.zzbv;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public final class zzajl {

    /* renamed from: a, reason: collision with root package name */
    private final long f7978a;

    /* renamed from: b, reason: collision with root package name */
    private final List<String> f7979b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    private final List<String> f7980c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    private final Map<String, zzwy> f7981d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    private String f7982e;

    /* renamed from: f, reason: collision with root package name */
    private String f7983f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f7984g;

    public zzajl(String str, long j8) {
        JSONObject jSONObjectOptJSONObject;
        this.f7984g = false;
        this.f7983f = str;
        this.f7978a = j8;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt("status", -1) != 1) {
                this.f7984g = false;
                zzane.i("App settings could not be fetched successfully.");
                return;
            }
            this.f7984g = true;
            this.f7982e = jSONObject.optString("app_id");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ad_unit_id_settings");
            if (jSONArrayOptJSONArray != null) {
                for (int i8 = 0; i8 < jSONArrayOptJSONArray.length(); i8++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i8);
                    String strOptString = jSONObject2.optString("format");
                    String strOptString2 = jSONObject2.optString("ad_unit_id");
                    if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                        if ("interstitial".equalsIgnoreCase(strOptString)) {
                            this.f7980c.add(strOptString2);
                        } else if ("rewarded".equalsIgnoreCase(strOptString) && (jSONObjectOptJSONObject = jSONObject2.optJSONObject("mediation_config")) != null) {
                            this.f7981d.put(strOptString2, new zzwy(jSONObjectOptJSONObject));
                        }
                    }
                }
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("persistable_banner_ad_unit_ids");
            if (jSONArrayOptJSONArray2 != null) {
                for (int i9 = 0; i9 < jSONArrayOptJSONArray2.length(); i9++) {
                    this.f7979b.add(jSONArrayOptJSONArray2.optString(i9));
                }
            }
        } catch (JSONException e8) {
            zzane.e("Exception occurred while processing app setting json", e8);
            zzbv.j().g(e8, "AppSettings.parseAppSettingsJson");
        }
    }

    public final long a() {
        return this.f7978a;
    }

    public final boolean b() {
        return this.f7984g;
    }

    public final String c() {
        return this.f7983f;
    }

    public final String d() {
        return this.f7982e;
    }

    public final Map<String, zzwy> e() {
        return this.f7981d;
    }
}
