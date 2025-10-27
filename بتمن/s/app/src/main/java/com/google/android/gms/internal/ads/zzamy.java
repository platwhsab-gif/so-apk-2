package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.util.JsonWriter;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import java.io.IOException;
import java.io.StringWriter;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

@zzadh
/* loaded from: classes.dex */
public final class zzamy {

    /* renamed from: c, reason: collision with root package name */
    private static boolean f8146c = false;

    /* renamed from: d, reason: collision with root package name */
    private static boolean f8147d = false;

    /* renamed from: a, reason: collision with root package name */
    private final List<String> f8150a;

    /* renamed from: b, reason: collision with root package name */
    private static Object f8145b = new Object();

    /* renamed from: e, reason: collision with root package name */
    private static Clock f8148e = DefaultClock.d();

    /* renamed from: f, reason: collision with root package name */
    private static final Set<String> f8149f = new HashSet(Arrays.asList(new String[0]));

    public zzamy() {
        this(null);
    }

    public zzamy(String str) {
        List<String> listAsList;
        if (a()) {
            String string = UUID.randomUUID().toString();
            if (str == null) {
                String[] strArr = new String[1];
                String strValueOf = String.valueOf(string);
                strArr[0] = strValueOf.length() != 0 ? "network_request_".concat(strValueOf) : new String("network_request_");
                listAsList = Arrays.asList(strArr);
            } else {
                String[] strArr2 = new String[2];
                strArr2[0] = str.length() != 0 ? "ad_request_".concat(str) : new String("ad_request_");
                String strValueOf2 = String.valueOf(string);
                strArr2[1] = strValueOf2.length() != 0 ? "network_request_".concat(strValueOf2) : new String("network_request_");
                listAsList = Arrays.asList(strArr2);
            }
        } else {
            listAsList = new ArrayList<>();
        }
        this.f8150a = listAsList;
    }

    public static boolean a() {
        boolean z8;
        synchronized (f8145b) {
            z8 = f8146c && f8147d;
        }
        return z8;
    }

    static final /* synthetic */ void b(int i8, Map map, JsonWriter jsonWriter) throws IOException {
        jsonWriter.name("params").beginObject();
        jsonWriter.name("firstline").beginObject();
        jsonWriter.name("code").value(i8);
        jsonWriter.endObject();
        c(jsonWriter, map);
        jsonWriter.endObject();
    }

    private static void c(JsonWriter jsonWriter, Map<String, ?> map) throws IOException {
        if (map == null) {
            return;
        }
        jsonWriter.name("headers").beginArray();
        Iterator<Map.Entry<String, ?>> it = map.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<String, ?> next = it.next();
            String key = next.getKey();
            if (!f8149f.contains(key)) {
                if (!(next.getValue() instanceof List)) {
                    if (!(next.getValue() instanceof String)) {
                        zzane.a("Connection headers should be either Map<String, String> or Map<String, List<String>>");
                        break;
                    }
                    jsonWriter.beginObject();
                    jsonWriter.name("name").value(key);
                    jsonWriter.name("value").value((String) next.getValue());
                    jsonWriter.endObject();
                } else {
                    for (String str : (List) next.getValue()) {
                        jsonWriter.beginObject();
                        jsonWriter.name("name").value(key);
                        jsonWriter.name("value").value(str);
                        jsonWriter.endObject();
                    }
                }
            }
        }
        jsonWriter.endArray();
    }

    static final /* synthetic */ void d(String str, JsonWriter jsonWriter) throws IOException {
        jsonWriter.name("params").beginObject();
        if (str != null) {
            jsonWriter.name("error_description").value(str);
        }
        jsonWriter.endObject();
    }

    private final void e(String str, b4 b4Var) {
        StringWriter stringWriter = new StringWriter();
        JsonWriter jsonWriter = new JsonWriter(stringWriter);
        try {
            jsonWriter.beginObject();
            jsonWriter.name("timestamp").value(f8148e.b());
            jsonWriter.name("event").value(str);
            jsonWriter.name("components").beginArray();
            Iterator<String> it = this.f8150a.iterator();
            while (it.hasNext()) {
                jsonWriter.value(it.next());
            }
            jsonWriter.endArray();
            b4Var.a(jsonWriter);
            jsonWriter.endObject();
            jsonWriter.flush();
            jsonWriter.close();
        } catch (IOException e8) {
            zzane.d("unable to log", e8);
        }
        r(stringWriter.toString());
    }

    static final /* synthetic */ void g(String str, String str2, Map map, byte[] bArr, JsonWriter jsonWriter) throws IOException {
        jsonWriter.name("params").beginObject();
        jsonWriter.name("firstline").beginObject();
        jsonWriter.name("uri").value(str);
        jsonWriter.name("verb").value(str2);
        jsonWriter.endObject();
        c(jsonWriter, map);
        if (bArr != null) {
            jsonWriter.name("body").value(Base64Utils.a(bArr));
        }
        jsonWriter.endObject();
    }

    static final /* synthetic */ void k(byte[] bArr, JsonWriter jsonWriter) throws IOException {
        String str;
        jsonWriter.name("params").beginObject();
        int length = bArr.length;
        String strA = Base64Utils.a(bArr);
        if (length >= 10000) {
            strA = zzamu.v(strA);
            str = strA != null ? "bodydigest" : "body";
            jsonWriter.name("bodylength").value(length);
            jsonWriter.endObject();
        }
        jsonWriter.name(str).value(strA);
        jsonWriter.name("bodylength").value(length);
        jsonWriter.endObject();
    }

    public static void l(boolean z8) {
        synchronized (f8145b) {
            f8146c = true;
            f8147d = z8;
        }
    }

    private final void m(final String str, final String str2, final Map<String, ?> map, final byte[] bArr) {
        e("onNetworkRequest", new b4(str, str2, map, bArr) { // from class: com.google.android.gms.internal.ads.w3

            /* renamed from: a, reason: collision with root package name */
            private final String f7274a;

            /* renamed from: b, reason: collision with root package name */
            private final String f7275b;

            /* renamed from: c, reason: collision with root package name */
            private final Map f7276c;

            /* renamed from: d, reason: collision with root package name */
            private final byte[] f7277d;

            {
                this.f7274a = str;
                this.f7275b = str2;
                this.f7276c = map;
                this.f7277d = bArr;
            }

            @Override // com.google.android.gms.internal.ads.b4
            public final void a(JsonWriter jsonWriter) throws IOException {
                zzamy.g(this.f7274a, this.f7275b, this.f7276c, this.f7277d, jsonWriter);
            }
        });
    }

    private final void n(final Map<String, ?> map, final int i8) {
        e("onNetworkResponse", new b4(i8, map) { // from class: com.google.android.gms.internal.ads.y3

            /* renamed from: a, reason: collision with root package name */
            private final int f7370a;

            /* renamed from: b, reason: collision with root package name */
            private final Map f7371b;

            {
                this.f7370a = i8;
                this.f7371b = map;
            }

            @Override // com.google.android.gms.internal.ads.b4
            public final void a(JsonWriter jsonWriter) throws IOException {
                zzamy.b(this.f7370a, this.f7371b, jsonWriter);
            }
        });
    }

    public static boolean o(Context context) {
        if (Build.VERSION.SDK_INT < 17) {
            return false;
        }
        if (!((Boolean) zzkb.g().c(zznk.M1)).booleanValue()) {
            return false;
        }
        try {
            return Settings.Global.getInt(context.getContentResolver(), "development_settings_enabled", 0) != 0;
        } catch (Exception e8) {
            zzane.e("Fail to determine debug setting.", e8);
            return false;
        }
    }

    private final void q(final String str) {
        e("onNetworkRequestError", new b4(str) { // from class: com.google.android.gms.internal.ads.a4

            /* renamed from: a, reason: collision with root package name */
            private final String f6448a;

            {
                this.f6448a = str;
            }

            @Override // com.google.android.gms.internal.ads.b4
            public final void a(JsonWriter jsonWriter) throws IOException {
                zzamy.d(this.f6448a, jsonWriter);
            }
        });
    }

    private static synchronized void r(String str) {
        zzane.h("GMA Debug BEGIN");
        int i8 = 0;
        while (i8 < str.length()) {
            int i9 = i8 + 4000;
            String strValueOf = String.valueOf(str.substring(i8, Math.min(i9, str.length())));
            zzane.h(strValueOf.length() != 0 ? "GMA Debug CONTENT ".concat(strValueOf) : new String("GMA Debug CONTENT "));
            i8 = i9;
        }
        zzane.h("GMA Debug FINISH");
    }

    public static void t() {
        synchronized (f8145b) {
            f8146c = false;
            f8147d = false;
            zzane.i("Ad debug logging enablement is out of date.");
        }
    }

    public static boolean u() {
        boolean z8;
        synchronized (f8145b) {
            z8 = f8146c;
        }
        return z8;
    }

    public final void f(String str, String str2, Map<String, ?> map, byte[] bArr) {
        if (a()) {
            m(str, str2, map, bArr);
        }
    }

    public final void h(HttpURLConnection httpURLConnection, int i8) {
        if (a()) {
            String responseMessage = null;
            n(httpURLConnection.getHeaderFields() == null ? null : new HashMap(httpURLConnection.getHeaderFields()), i8);
            if (i8 < 200 || i8 >= 300) {
                try {
                    responseMessage = httpURLConnection.getResponseMessage();
                } catch (IOException e8) {
                    String strValueOf = String.valueOf(e8.getMessage());
                    zzane.i(strValueOf.length() != 0 ? "Can not get error message from error HttpURLConnection\n".concat(strValueOf) : new String("Can not get error message from error HttpURLConnection\n"));
                }
                q(responseMessage);
            }
        }
    }

    public final void i(HttpURLConnection httpURLConnection, byte[] bArr) {
        if (a()) {
            m(new String(httpURLConnection.getURL().toString()), new String(httpURLConnection.getRequestMethod()), httpURLConnection.getRequestProperties() == null ? null : new HashMap(httpURLConnection.getRequestProperties()), bArr);
        }
    }

    public final void j(Map<String, ?> map, int i8) {
        if (a()) {
            n(map, i8);
            if (i8 < 200 || i8 >= 300) {
                q(null);
            }
        }
    }

    public final void p(String str) {
        if (a() && str != null) {
            s(str.getBytes());
        }
    }

    public final void s(final byte[] bArr) {
        e("onNetworkResponseBody", new b4(bArr) { // from class: com.google.android.gms.internal.ads.z3

            /* renamed from: a, reason: collision with root package name */
            private final byte[] f7393a;

            {
                this.f7393a = bArr;
            }

            @Override // com.google.android.gms.internal.ads.b4
            public final void a(JsonWriter jsonWriter) throws IOException {
                zzamy.k(this.f7393a, jsonWriter);
            }
        });
    }
}
