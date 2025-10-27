package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public final class zzafz {

    /* renamed from: a, reason: collision with root package name */
    private final List<String> f7755a;

    /* renamed from: b, reason: collision with root package name */
    private final String f7756b;

    /* renamed from: c, reason: collision with root package name */
    private final String f7757c;

    /* renamed from: d, reason: collision with root package name */
    private final String f7758d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f7759e;

    /* renamed from: f, reason: collision with root package name */
    private final String f7760f;

    /* renamed from: g, reason: collision with root package name */
    private final String f7761g;

    /* renamed from: h, reason: collision with root package name */
    private String f7762h;

    /* renamed from: i, reason: collision with root package name */
    private final int f7763i;

    /* renamed from: j, reason: collision with root package name */
    private final boolean f7764j;

    /* renamed from: k, reason: collision with root package name */
    private final JSONObject f7765k;

    public zzafz(int i8, Map<String, String> map) {
        this.f7762h = map.get("url");
        this.f7756b = map.get("base_uri");
        this.f7757c = map.get("post_parameters");
        this.f7759e = d(map.get("drt_include"));
        this.f7760f = map.get("request_id");
        this.f7758d = map.get("type");
        this.f7755a = f(map.get("errors"));
        this.f7763i = i8;
        this.f7761g = map.get("fetched_ad");
        this.f7764j = d(map.get("render_test_ad_label"));
        this.f7765k = new JSONObject();
    }

    public zzafz(JSONObject jSONObject) {
        this.f7762h = jSONObject.optString("url");
        this.f7756b = jSONObject.optString("base_uri");
        this.f7757c = jSONObject.optString("post_parameters");
        this.f7759e = d(jSONObject.optString("drt_include"));
        this.f7760f = jSONObject.optString("request_id");
        this.f7758d = jSONObject.optString("type");
        this.f7755a = f(jSONObject.optString("errors"));
        this.f7763i = jSONObject.optInt("valid", 0) == 1 ? -2 : 1;
        this.f7761g = jSONObject.optString("fetched_ad");
        this.f7764j = jSONObject.optBoolean("render_test_ad_label");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("preprocessor_flags");
        this.f7765k = jSONObjectOptJSONObject == null ? new JSONObject() : jSONObjectOptJSONObject;
    }

    private static boolean d(String str) {
        if (str != null) {
            return str.equals("1") || str.equals("true");
        }
        return false;
    }

    private static List<String> f(String str) {
        if (str == null) {
            return null;
        }
        return Arrays.asList(str.split(","));
    }

    public final int a() {
        return this.f7763i;
    }

    public final String b() {
        return this.f7758d;
    }

    public final String c() {
        return this.f7762h;
    }

    public final void e(String str) {
        this.f7762h = str;
    }

    public final List<String> g() {
        return this.f7755a;
    }

    public final String h() {
        return this.f7756b;
    }

    public final String i() {
        return this.f7757c;
    }

    public final boolean j() {
        return this.f7759e;
    }

    public final String k() {
        return this.f7760f;
    }

    public final String l() {
        return this.f7761g;
    }

    public final boolean m() {
        return this.f7764j;
    }
}
