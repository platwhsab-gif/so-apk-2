package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.zzbv;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public final class zzwx {

    /* renamed from: a, reason: collision with root package name */
    public final String f9897a;

    /* renamed from: b, reason: collision with root package name */
    public final String f9898b;

    /* renamed from: c, reason: collision with root package name */
    public final List<String> f9899c;

    /* renamed from: d, reason: collision with root package name */
    public final String f9900d;

    /* renamed from: e, reason: collision with root package name */
    public final String f9901e;

    /* renamed from: f, reason: collision with root package name */
    public final List<String> f9902f;

    /* renamed from: g, reason: collision with root package name */
    public final List<String> f9903g;

    /* renamed from: h, reason: collision with root package name */
    public final List<String> f9904h;

    /* renamed from: i, reason: collision with root package name */
    public final List<String> f9905i;

    /* renamed from: j, reason: collision with root package name */
    public final List<String> f9906j;

    /* renamed from: k, reason: collision with root package name */
    public final String f9907k;

    /* renamed from: l, reason: collision with root package name */
    public final List<String> f9908l;

    /* renamed from: m, reason: collision with root package name */
    public final List<String> f9909m;

    /* renamed from: n, reason: collision with root package name */
    public final List<String> f9910n;

    /* renamed from: o, reason: collision with root package name */
    public final String f9911o;

    /* renamed from: p, reason: collision with root package name */
    public final String f9912p;

    /* renamed from: q, reason: collision with root package name */
    public final String f9913q;

    /* renamed from: r, reason: collision with root package name */
    public final List<String> f9914r;

    /* renamed from: s, reason: collision with root package name */
    public final String f9915s;

    /* renamed from: t, reason: collision with root package name */
    private final String f9916t;

    /* renamed from: u, reason: collision with root package name */
    public final long f9917u;

    public zzwx(String str, String str2, List<String> list, String str3, String str4, List<String> list2, List<String> list3, List<String> list4, List<String> list5, String str5, String str6, List<String> list6, List<String> list7, List<String> list8, String str7, String str8, String str9, List<String> list9, String str10, List<String> list10, String str11, long j8) {
        this.f9897a = str;
        this.f9898b = null;
        this.f9899c = list;
        this.f9900d = null;
        this.f9901e = null;
        this.f9902f = list2;
        this.f9903g = list3;
        this.f9904h = list4;
        this.f9905i = list5;
        this.f9907k = str5;
        this.f9908l = list6;
        this.f9909m = list7;
        this.f9910n = list8;
        this.f9911o = null;
        this.f9912p = null;
        this.f9913q = null;
        this.f9914r = null;
        this.f9915s = null;
        this.f9906j = list10;
        this.f9916t = null;
        this.f9917u = -1L;
    }

    public zzwx(JSONObject jSONObject) throws JSONException {
        List<String> listB;
        this.f9898b = jSONObject.optString("id");
        JSONArray jSONArray = jSONObject.getJSONArray("adapters");
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i8 = 0; i8 < jSONArray.length(); i8++) {
            arrayList.add(jSONArray.getString(i8));
        }
        this.f9899c = Collections.unmodifiableList(arrayList);
        this.f9900d = jSONObject.optString("allocation_id", null);
        zzbv.y();
        this.f9902f = zzxg.b(jSONObject, "clickurl");
        zzbv.y();
        this.f9903g = zzxg.b(jSONObject, "imp_urls");
        zzbv.y();
        this.f9904h = zzxg.b(jSONObject, "downloaded_imp_urls");
        zzbv.y();
        this.f9906j = zzxg.b(jSONObject, "fill_urls");
        zzbv.y();
        this.f9908l = zzxg.b(jSONObject, "video_start_urls");
        zzbv.y();
        List<String> listB2 = zzxg.b(jSONObject, "video_complete_urls");
        this.f9910n = listB2;
        zzbv.y();
        this.f9909m = ((Boolean) zzkb.g().c(zznk.V0)).booleanValue() ? zzxg.b(jSONObject, "video_reward_urls") : listB2;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ad");
        if (jSONObjectOptJSONObject != null) {
            zzbv.y();
            listB = zzxg.b(jSONObjectOptJSONObject, "manual_impression_urls");
        } else {
            listB = null;
        }
        this.f9905i = listB;
        this.f9897a = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.toString() : null;
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("data");
        this.f9907k = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.toString() : null;
        this.f9901e = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("class_name") : null;
        this.f9911o = jSONObject.optString("html_template", null);
        this.f9912p = jSONObject.optString("ad_base_url", null);
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("assets");
        this.f9913q = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.toString() : null;
        zzbv.y();
        this.f9914r = zzxg.b(jSONObject, "template_ids");
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("ad_loader_options");
        this.f9915s = jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.toString() : null;
        this.f9916t = jSONObject.optString("response_type", null);
        this.f9917u = jSONObject.optLong("ad_network_timeout_millis", -1L);
    }

    public final boolean a() {
        return "banner".equalsIgnoreCase(this.f9916t);
    }

    public final boolean b() {
        return "native".equalsIgnoreCase(this.f9916t);
    }
}
