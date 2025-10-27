package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.zzbv;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public final class zzwy {

    /* renamed from: a, reason: collision with root package name */
    public final List<zzwx> f9918a;

    /* renamed from: b, reason: collision with root package name */
    public final long f9919b;

    /* renamed from: c, reason: collision with root package name */
    public final List<String> f9920c;

    /* renamed from: d, reason: collision with root package name */
    public final List<String> f9921d;

    /* renamed from: e, reason: collision with root package name */
    public final List<String> f9922e;

    /* renamed from: f, reason: collision with root package name */
    public final List<String> f9923f;

    /* renamed from: g, reason: collision with root package name */
    public final List<String> f9924g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f9925h;

    /* renamed from: i, reason: collision with root package name */
    public final String f9926i;

    /* renamed from: j, reason: collision with root package name */
    public final long f9927j;

    /* renamed from: k, reason: collision with root package name */
    public final String f9928k;

    /* renamed from: l, reason: collision with root package name */
    public final int f9929l;

    /* renamed from: m, reason: collision with root package name */
    public final int f9930m;

    /* renamed from: n, reason: collision with root package name */
    public final long f9931n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f9932o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f9933p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f9934q;

    /* renamed from: r, reason: collision with root package name */
    public int f9935r;

    /* renamed from: s, reason: collision with root package name */
    public int f9936s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f9937t;

    public zzwy(String str) throws JSONException {
        this(new JSONObject(str));
    }

    public zzwy(List<zzwx> list, long j8, List<String> list2, List<String> list3, List<String> list4, List<String> list5, List<String> list6, boolean z8, String str, long j9, int i8, int i9, String str2, int i10, int i11, long j10, boolean z9) {
        this.f9918a = list;
        this.f9919b = j8;
        this.f9920c = list2;
        this.f9921d = list3;
        this.f9922e = list4;
        this.f9923f = list5;
        this.f9924g = list6;
        this.f9925h = z8;
        this.f9926i = str;
        this.f9927j = -1L;
        this.f9935r = 0;
        this.f9936s = 1;
        this.f9928k = null;
        this.f9929l = 0;
        this.f9930m = -1;
        this.f9931n = -1L;
        this.f9932o = false;
        this.f9933p = false;
        this.f9934q = false;
        this.f9937t = false;
    }

    public zzwy(JSONObject jSONObject) throws JSONException {
        if (zzane.b(2)) {
            String strValueOf = String.valueOf(jSONObject.toString(2));
            zzakb.l(strValueOf.length() != 0 ? "Mediation Response JSON: ".concat(strValueOf) : new String("Mediation Response JSON: "));
        }
        JSONArray jSONArray = jSONObject.getJSONArray("ad_networks");
        ArrayList arrayList = new ArrayList(jSONArray.length());
        int i8 = -1;
        for (int i9 = 0; i9 < jSONArray.length(); i9++) {
            zzwx zzwxVar = new zzwx(jSONArray.getJSONObject(i9));
            boolean z8 = true;
            if (zzwxVar.a()) {
                this.f9937t = true;
            }
            arrayList.add(zzwxVar);
            if (i8 < 0) {
                Iterator<String> it = zzwxVar.f9899c.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (it.next().equals("com.google.ads.mediation.admob.AdMobAdapter")) {
                            break;
                        }
                    } else {
                        z8 = false;
                        break;
                    }
                }
                if (z8) {
                    i8 = i9;
                }
            }
        }
        this.f9935r = i8;
        this.f9936s = jSONArray.length();
        this.f9918a = Collections.unmodifiableList(arrayList);
        this.f9926i = jSONObject.optString("qdata");
        this.f9930m = jSONObject.optInt("fs_model_type", -1);
        this.f9931n = jSONObject.optLong("timeout_ms", -1L);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("settings");
        if (jSONObjectOptJSONObject == null) {
            this.f9919b = -1L;
            this.f9920c = null;
            this.f9921d = null;
            this.f9922e = null;
            this.f9923f = null;
            this.f9924g = null;
            this.f9927j = -1L;
            this.f9928k = null;
            this.f9929l = 0;
            this.f9932o = false;
            this.f9925h = false;
            this.f9933p = false;
            this.f9934q = false;
            return;
        }
        this.f9919b = jSONObjectOptJSONObject.optLong("ad_network_timeout_millis", -1L);
        zzbv.y();
        this.f9920c = zzxg.b(jSONObjectOptJSONObject, "click_urls");
        zzbv.y();
        this.f9921d = zzxg.b(jSONObjectOptJSONObject, "imp_urls");
        zzbv.y();
        this.f9922e = zzxg.b(jSONObjectOptJSONObject, "downloaded_imp_urls");
        zzbv.y();
        this.f9923f = zzxg.b(jSONObjectOptJSONObject, "nofill_urls");
        zzbv.y();
        this.f9924g = zzxg.b(jSONObjectOptJSONObject, "remote_ping_urls");
        this.f9925h = jSONObjectOptJSONObject.optBoolean("render_in_browser", false);
        long jOptLong = jSONObjectOptJSONObject.optLong("refresh", -1L);
        this.f9927j = jOptLong > 0 ? 1000 * jOptLong : -1L;
        zzaig zzaigVarR = zzaig.r(jSONObjectOptJSONObject.optJSONArray("rewards"));
        if (zzaigVarR == null) {
            this.f9928k = null;
            this.f9929l = 0;
        } else {
            this.f9928k = zzaigVarR.f7887g;
            this.f9929l = zzaigVarR.f7888h;
        }
        this.f9932o = jSONObjectOptJSONObject.optBoolean("use_displayed_impression", false);
        this.f9933p = jSONObjectOptJSONObject.optBoolean("allow_pub_rendered_attribution", false);
        this.f9934q = jSONObjectOptJSONObject.optBoolean("allow_pub_owned_ad_view", false);
    }
}
