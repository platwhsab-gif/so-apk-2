package com.google.android.gms.ads.internal.gmsg;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.ads.zzadh;
import com.google.android.gms.internal.ads.zzaki;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzang;
import com.google.android.gms.internal.ads.zzue;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Keep
@KeepName
@zzadh
/* loaded from: classes.dex */
public class HttpClient implements zzv<zzue> {
    private final Context mContext;
    private final zzang zzyf;

    @VisibleForTesting
    @zzadh
    static class a {

        /* renamed from: a, reason: collision with root package name */
        private final String f4981a;

        /* renamed from: b, reason: collision with root package name */
        private final String f4982b;

        public a(String str, String str2) {
            this.f4981a = str;
            this.f4982b = str2;
        }

        public final String a() {
            return this.f4981a;
        }

        public final String b() {
            return this.f4982b;
        }
    }

    @VisibleForTesting
    @zzadh
    static class b {

        /* renamed from: a, reason: collision with root package name */
        private final String f4983a;

        /* renamed from: b, reason: collision with root package name */
        private final URL f4984b;

        /* renamed from: c, reason: collision with root package name */
        private final ArrayList<a> f4985c;

        /* renamed from: d, reason: collision with root package name */
        private final String f4986d;

        b(String str, URL url, ArrayList<a> arrayList, String str2) {
            this.f4983a = str;
            this.f4984b = url;
            this.f4985c = arrayList;
            this.f4986d = str2;
        }

        public final String a() {
            return this.f4983a;
        }

        public final URL b() {
            return this.f4984b;
        }

        public final ArrayList<a> c() {
            return this.f4985c;
        }

        public final String d() {
            return this.f4986d;
        }
    }

    @VisibleForTesting
    @zzadh
    class c {

        /* renamed from: a, reason: collision with root package name */
        private final d f4987a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean f4988b;

        /* renamed from: c, reason: collision with root package name */
        private final String f4989c;

        public c(HttpClient httpClient, boolean z8, d dVar, String str) {
            this.f4988b = z8;
            this.f4987a = dVar;
            this.f4989c = str;
        }

        public final String a() {
            return this.f4989c;
        }

        public final boolean b() {
            return this.f4988b;
        }

        public final d c() {
            return this.f4987a;
        }
    }

    @VisibleForTesting
    @zzadh
    static class d {

        /* renamed from: a, reason: collision with root package name */
        private final String f4990a;

        /* renamed from: b, reason: collision with root package name */
        private final int f4991b;

        /* renamed from: c, reason: collision with root package name */
        private final List<a> f4992c;

        /* renamed from: d, reason: collision with root package name */
        private final String f4993d;

        d(String str, int i8, List<a> list, String str2) {
            this.f4990a = str;
            this.f4991b = i8;
            this.f4992c = list;
            this.f4993d = str2;
        }

        public final String a() {
            return this.f4993d;
        }

        public final int b() {
            return this.f4991b;
        }

        public final String c() {
            return this.f4990a;
        }

        public final Iterable<a> d() {
            return this.f4992c;
        }
    }

    public HttpClient(Context context, zzang zzangVar) {
        this.mContext = context;
        this.zzyf = zzangVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final com.google.android.gms.ads.internal.gmsg.HttpClient.c zza(com.google.android.gms.ads.internal.gmsg.HttpClient.b r13) throws java.lang.Throwable {
        /*
            r12 = this;
            r0 = 0
            r1 = 0
            java.net.URL r2 = r13.b()     // Catch: java.lang.Throwable -> Le9 java.lang.Exception -> Leb
            java.net.URLConnection r2 = r2.openConnection()     // Catch: java.lang.Throwable -> Le9 java.lang.Exception -> Leb
            java.net.HttpURLConnection r2 = (java.net.HttpURLConnection) r2     // Catch: java.lang.Throwable -> Le9 java.lang.Exception -> Leb
            com.google.android.gms.internal.ads.zzakk r3 = com.google.android.gms.ads.internal.zzbv.f()     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            android.content.Context r4 = r12.mContext     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            com.google.android.gms.internal.ads.zzang r5 = r12.zzyf     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            java.lang.String r5 = r5.f8152g     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            r3.o(r4, r5, r0, r2)     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            java.util.ArrayList r3 = r13.c()     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            int r4 = r3.size()     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            r5 = 0
        L22:
            if (r5 >= r4) goto L38
            java.lang.Object r6 = r3.get(r5)     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            int r5 = r5 + 1
            com.google.android.gms.ads.internal.gmsg.HttpClient$a r6 = (com.google.android.gms.ads.internal.gmsg.HttpClient.a) r6     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            java.lang.String r7 = r6.a()     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            java.lang.String r6 = r6.b()     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            r2.addRequestProperty(r7, r6)     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            goto L22
        L38:
            java.lang.String r3 = r13.d()     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            boolean r3 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            r4 = 1
            if (r3 != 0) goto L62
            r2.setDoOutput(r4)     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            java.lang.String r3 = r13.d()     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            byte[] r3 = r3.getBytes()     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            int r5 = r3.length     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            r2.setFixedLengthStreamingMode(r5)     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            java.io.BufferedOutputStream r5 = new java.io.BufferedOutputStream     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            java.io.OutputStream r6 = r2.getOutputStream()     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            r5.<init>(r6)     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            r5.write(r3)     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            r5.close()     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            goto L63
        L62:
            r3 = r1
        L63:
            com.google.android.gms.internal.ads.zzamy r5 = new com.google.android.gms.internal.ads.zzamy     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            r5.<init>()     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            r5.i(r2, r3)     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            r3.<init>()     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            java.util.Map r6 = r2.getHeaderFields()     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            if (r6 == 0) goto Lb3
            java.util.Map r6 = r2.getHeaderFields()     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            java.util.Set r6 = r6.entrySet()     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            java.util.Iterator r6 = r6.iterator()     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
        L82:
            boolean r7 = r6.hasNext()     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            if (r7 == 0) goto Lb3
            java.lang.Object r7 = r6.next()     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            java.lang.Object r8 = r7.getValue()     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            java.util.List r8 = (java.util.List) r8     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            java.util.Iterator r8 = r8.iterator()     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
        L98:
            boolean r9 = r8.hasNext()     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            if (r9 == 0) goto L82
            java.lang.Object r9 = r8.next()     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            java.lang.String r9 = (java.lang.String) r9     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            com.google.android.gms.ads.internal.gmsg.HttpClient$a r10 = new com.google.android.gms.ads.internal.gmsg.HttpClient$a     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            java.lang.Object r11 = r7.getKey()     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            java.lang.String r11 = (java.lang.String) r11     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            r10.<init>(r11, r9)     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            r3.add(r10)     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            goto L98
        Lb3:
            com.google.android.gms.ads.internal.gmsg.HttpClient$d r6 = new com.google.android.gms.ads.internal.gmsg.HttpClient$d     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            java.lang.String r13 = r13.a()     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            int r7 = r2.getResponseCode()     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            com.google.android.gms.ads.internal.zzbv.f()     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            java.io.InputStreamReader r8 = new java.io.InputStreamReader     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            java.io.InputStream r9 = r2.getInputStream()     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            r8.<init>(r9)     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            java.lang.String r8 = com.google.android.gms.internal.ads.zzakk.g(r8)     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            r6.<init>(r13, r7, r3, r8)     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            int r13 = r6.b()     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            r5.h(r2, r13)     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            java.lang.String r13 = r6.a()     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            r5.p(r13)     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            com.google.android.gms.ads.internal.gmsg.HttpClient$c r13 = new com.google.android.gms.ads.internal.gmsg.HttpClient$c     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            r13.<init>(r12, r4, r6, r1)     // Catch: java.lang.Exception -> Le7 java.lang.Throwable -> Lfc
            r2.disconnect()
            return r13
        Le7:
            r13 = move-exception
            goto Led
        Le9:
            r13 = move-exception
            goto Lfe
        Leb:
            r13 = move-exception
            r2 = r1
        Led:
            com.google.android.gms.ads.internal.gmsg.HttpClient$c r3 = new com.google.android.gms.ads.internal.gmsg.HttpClient$c     // Catch: java.lang.Throwable -> Lfc
            java.lang.String r13 = r13.toString()     // Catch: java.lang.Throwable -> Lfc
            r3.<init>(r12, r0, r1, r13)     // Catch: java.lang.Throwable -> Lfc
            if (r2 == 0) goto Lfb
            r2.disconnect()
        Lfb:
            return r3
        Lfc:
            r13 = move-exception
            r1 = r2
        Lfe:
            if (r1 == 0) goto L103
            r1.disconnect()
        L103:
            goto L105
        L104:
            throw r13
        L105:
            goto L104
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.internal.gmsg.HttpClient.zza(com.google.android.gms.ads.internal.gmsg.HttpClient$b):com.google.android.gms.ads.internal.gmsg.HttpClient$c");
    }

    private static JSONObject zza(d dVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("http_request_id", dVar.c());
            if (dVar.a() != null) {
                jSONObject.put("body", dVar.a());
            }
            JSONArray jSONArray = new JSONArray();
            for (a aVar : dVar.d()) {
                jSONArray.put(new JSONObject().put("key", aVar.a()).put("value", aVar.b()));
            }
            jSONObject.put("headers", jSONArray);
            jSONObject.put("response_code", dVar.b());
        } catch (JSONException e8) {
            zzane.d("Error constructing JSON for http response.", e8);
        }
        return jSONObject;
    }

    private static b zzc(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("http_request_id");
        String strOptString2 = jSONObject.optString("url");
        URL url = null;
        String strOptString3 = jSONObject.optString("post_body", null);
        try {
            url = new URL(strOptString2);
        } catch (MalformedURLException e8) {
            zzane.d("Error constructing http request.", e8);
        }
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("headers");
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
        }
        for (int i8 = 0; i8 < jSONArrayOptJSONArray.length(); i8++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i8);
            if (jSONObjectOptJSONObject != null) {
                arrayList.add(new a(jSONObjectOptJSONObject.optString("key"), jSONObjectOptJSONObject.optString("value")));
            }
        }
        return new b(strOptString, url, arrayList, strOptString3);
    }

    @Keep
    @KeepName
    public JSONObject send(JSONObject jSONObject) throws Throwable {
        JSONObject jSONObject2 = new JSONObject();
        String strOptString = "";
        try {
            strOptString = jSONObject.optString("http_request_id");
            c cVarZza = zza(zzc(jSONObject));
            if (cVarZza.b()) {
                jSONObject2.put("response", zza(cVarZza.c()));
                jSONObject2.put("success", true);
            } else {
                jSONObject2.put("response", new JSONObject().put("http_request_id", strOptString));
                jSONObject2.put("success", false);
                jSONObject2.put("reason", cVarZza.a());
            }
        } catch (Exception e8) {
            zzane.d("Error executing http request.", e8);
            try {
                jSONObject2.put("response", new JSONObject().put("http_request_id", strOptString));
                jSONObject2.put("success", false);
                jSONObject2.put("reason", e8.toString());
            } catch (JSONException e9) {
                zzane.d("Error executing http request.", e9);
            }
        }
        return jSONObject2;
    }

    @Override // com.google.android.gms.ads.internal.gmsg.zzv
    public final /* synthetic */ void zza(zzue zzueVar, Map map) {
        zzaki.b(new p(this, map, zzueVar));
    }
}
