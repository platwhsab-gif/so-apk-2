package com.google.android.gms.ads.internal.gmsg;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.zzadh;
import com.google.android.gms.internal.ads.zzajb;
import com.google.android.gms.internal.ads.zzami;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzapw;
import com.google.android.gms.internal.ads.zzaqc;
import com.google.android.gms.internal.ads.zzaqd;
import com.google.android.gms.internal.ads.zzaqw;
import com.google.android.gms.internal.ads.zzarr;
import com.google.android.gms.internal.ads.zzarz;
import com.google.android.gms.internal.ads.zzasa;
import com.google.android.gms.internal.ads.zzasb;
import com.google.android.gms.internal.ads.zzci;
import com.google.android.gms.internal.ads.zzcj;
import com.google.android.gms.internal.ads.zzue;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public final class zzf {

    /* renamed from: a, reason: collision with root package name */
    private static final zzv<Object> f5029a = new f();

    /* renamed from: b, reason: collision with root package name */
    public static final zzv<zzaqw> f5030b = a.f4994a;

    /* renamed from: c, reason: collision with root package name */
    public static final zzv<zzaqw> f5031c = b.f4995a;

    /* renamed from: d, reason: collision with root package name */
    public static final zzv<zzaqw> f5032d = c.f4996a;

    /* renamed from: e, reason: collision with root package name */
    public static final zzv<zzaqw> f5033e = new h();

    /* renamed from: f, reason: collision with root package name */
    public static final zzv<zzaqw> f5034f = new i();

    /* renamed from: g, reason: collision with root package name */
    public static final zzv<zzaqw> f5035g = d.f4997a;

    /* renamed from: h, reason: collision with root package name */
    public static final zzv<Object> f5036h = new j();

    /* renamed from: i, reason: collision with root package name */
    public static final zzv<zzaqw> f5037i = new k();

    /* renamed from: j, reason: collision with root package name */
    public static final zzv<zzaqw> f5038j = e.f4998a;

    /* renamed from: k, reason: collision with root package name */
    public static final zzv<zzaqw> f5039k = new l();

    /* renamed from: l, reason: collision with root package name */
    public static final zzv<zzaqw> f5040l = new m();

    /* renamed from: m, reason: collision with root package name */
    public static final zzv<zzapw> f5041m = new zzaqc();

    /* renamed from: n, reason: collision with root package name */
    public static final zzv<zzapw> f5042n = new zzaqd();

    /* renamed from: o, reason: collision with root package name */
    public static final zzv<zzaqw> f5043o = new zze();

    /* renamed from: p, reason: collision with root package name */
    public static final zzaf f5044p = new zzaf();

    /* renamed from: q, reason: collision with root package name */
    public static final zzv<zzaqw> f5045q = new n();

    /* renamed from: r, reason: collision with root package name */
    public static final zzv<zzaqw> f5046r = new o();

    /* renamed from: s, reason: collision with root package name */
    public static final zzv<zzaqw> f5047s = new g();

    static final /* synthetic */ void a(zzarr zzarrVar, Map map) {
        String str = (String) map.get("u");
        if (str == null) {
            zzane.i("URL missing from httpTrack GMSG.");
        } else {
            new zzami(zzarrVar.getContext(), ((zzasa) zzarrVar).Z().f8152g, str).i();
        }
    }

    static final /* synthetic */ void b(zzarz zzarzVar, Map map) {
        String str = (String) map.get("tx");
        String str2 = (String) map.get("ty");
        String str3 = (String) map.get("td");
        try {
            int i8 = Integer.parseInt(str);
            int i9 = Integer.parseInt(str2);
            int i10 = Integer.parseInt(str3);
            zzci zzciVarK0 = zzarzVar.k0();
            if (zzciVarK0 != null) {
                zzciVarK0.f().d(i8, i9, i10);
            }
        } catch (NumberFormatException unused) {
            zzane.i("Could not parse touch parameters from gmsg.");
        }
    }

    static final /* synthetic */ void c(zzue zzueVar, Map map) throws zzcj {
        String str = (String) map.get("u");
        if (str == null) {
            zzane.i("URL missing from click GMSG.");
            return;
        }
        Uri uriB = Uri.parse(str);
        try {
            zzci zzciVarK0 = ((zzarz) zzueVar).k0();
            if (zzciVarK0 != null && zzciVarK0.g(uriB)) {
                uriB = zzciVarK0.b(uriB, ((zzarr) zzueVar).getContext(), ((zzasb) zzueVar).getView(), ((zzarr) zzueVar).C());
            }
        } catch (zzcj unused) {
            zzane.i(str.length() != 0 ? "Unable to append parameter to URL: ".concat(str) : new String("Unable to append parameter to URL: "));
        }
        zzarr zzarrVar = (zzarr) zzueVar;
        new zzami(zzarrVar.getContext(), ((zzasa) zzueVar).Z().f8152g, zzajb.a(uriB, zzarrVar.getContext()).toString()).i();
    }

    static final /* synthetic */ void d(zzarr zzarrVar, Map map) {
        JSONException jSONException;
        String str;
        String strOptString;
        Intent uri;
        PackageManager packageManager = zzarrVar.getContext().getPackageManager();
        try {
            try {
                JSONArray jSONArray = new JSONObject((String) map.get("data")).getJSONArray("intents");
                JSONObject jSONObject = new JSONObject();
                for (int i8 = 0; i8 < jSONArray.length(); i8++) {
                    try {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i8);
                        strOptString = jSONObject2.optString("id");
                        String strOptString2 = jSONObject2.optString("u");
                        String strOptString3 = jSONObject2.optString("i");
                        String strOptString4 = jSONObject2.optString("m");
                        String strOptString5 = jSONObject2.optString("p");
                        String strOptString6 = jSONObject2.optString("c");
                        jSONObject2.optString("f");
                        jSONObject2.optString("e");
                        String strOptString7 = jSONObject2.optString("intent_url");
                        uri = null;
                        if (!TextUtils.isEmpty(strOptString7)) {
                            try {
                                uri = Intent.parseUri(strOptString7, 0);
                            } catch (URISyntaxException e8) {
                                String strValueOf = String.valueOf(strOptString7);
                                zzane.d(strValueOf.length() != 0 ? "Error parsing the url: ".concat(strValueOf) : new String("Error parsing the url: "), e8);
                            }
                        }
                        if (uri == null) {
                            uri = new Intent();
                            if (!TextUtils.isEmpty(strOptString2)) {
                                uri.setData(Uri.parse(strOptString2));
                            }
                            if (!TextUtils.isEmpty(strOptString3)) {
                                uri.setAction(strOptString3);
                            }
                            if (!TextUtils.isEmpty(strOptString4)) {
                                uri.setType(strOptString4);
                            }
                            if (!TextUtils.isEmpty(strOptString5)) {
                                uri.setPackage(strOptString5);
                            }
                            if (!TextUtils.isEmpty(strOptString6)) {
                                String[] strArrSplit = strOptString6.split("/", 2);
                                if (strArrSplit.length == 2) {
                                    uri.setComponent(new ComponentName(strArrSplit[0], strArrSplit[1]));
                                }
                            }
                        }
                    } catch (JSONException e9) {
                        jSONException = e9;
                        str = "Error parsing the intent data.";
                    }
                    try {
                        jSONObject.put(strOptString, packageManager.resolveActivity(uri, 65536) != null);
                    } catch (JSONException e10) {
                        jSONException = e10;
                        str = "Error constructing openable urls response.";
                        zzane.d(str, jSONException);
                    }
                }
                ((zzue) zzarrVar).P("openableIntents", jSONObject);
            } catch (JSONException unused) {
                ((zzue) zzarrVar).P("openableIntents", new JSONObject());
            }
        } catch (JSONException unused2) {
            ((zzue) zzarrVar).P("openableIntents", new JSONObject());
        }
    }

    static final /* synthetic */ void e(zzarr zzarrVar, Map map) {
        String str = (String) map.get("urls");
        if (TextUtils.isEmpty(str)) {
            zzane.i("URLs missing in canOpenURLs GMSG.");
            return;
        }
        String[] strArrSplit = str.split(",");
        HashMap map2 = new HashMap();
        PackageManager packageManager = zzarrVar.getContext().getPackageManager();
        for (String str2 : strArrSplit) {
            String[] strArrSplit2 = str2.split(";", 2);
            boolean z8 = true;
            if (packageManager.resolveActivity(new Intent(strArrSplit2.length > 1 ? strArrSplit2[1].trim() : "android.intent.action.VIEW", Uri.parse(strArrSplit2[0].trim())), 65536) == null) {
                z8 = false;
            }
            map2.put(str2, Boolean.valueOf(z8));
        }
        ((zzue) zzarrVar).d("openableURLs", map2);
    }
}
