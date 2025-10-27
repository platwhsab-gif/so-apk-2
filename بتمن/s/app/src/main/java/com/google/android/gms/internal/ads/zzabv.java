package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Color;
import android.net.Uri;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public final class zzabv implements Callable<zzajh> {

    /* renamed from: o, reason: collision with root package name */
    @VisibleForTesting
    private static long f7504o = 10;

    /* renamed from: a, reason: collision with root package name */
    private final Context f7505a;

    /* renamed from: b, reason: collision with root package name */
    private final zzalt f7506b;

    /* renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.ads.internal.zzbc f7507c;

    /* renamed from: d, reason: collision with root package name */
    private final zzci f7508d;

    /* renamed from: e, reason: collision with root package name */
    private final zzacm f7509e;

    /* renamed from: g, reason: collision with root package name */
    private final zzaji f7511g;

    /* renamed from: h, reason: collision with root package name */
    private final zznx f7512h;

    /* renamed from: l, reason: collision with root package name */
    private JSONObject f7516l;

    /* renamed from: f, reason: collision with root package name */
    private final Object f7510f = new Object();

    /* renamed from: i, reason: collision with root package name */
    private boolean f7513i = false;

    /* renamed from: j, reason: collision with root package name */
    private int f7514j = -2;

    /* renamed from: k, reason: collision with root package name */
    private List<String> f7515k = null;

    /* renamed from: m, reason: collision with root package name */
    private String f7517m = null;

    /* renamed from: n, reason: collision with root package name */
    private String f7518n = null;

    public zzabv(Context context, com.google.android.gms.ads.internal.zzbc zzbcVar, zzalt zzaltVar, zzci zzciVar, zzaji zzajiVar, zznx zznxVar) {
        this.f7505a = context;
        this.f7507c = zzbcVar;
        this.f7506b = zzaltVar;
        this.f7511g = zzajiVar;
        this.f7508d = zzciVar;
        this.f7512h = zznxVar;
        this.f7509e = zzbcVar.f8();
    }

    private final zzajh b(zzpb zzpbVar, boolean z8) {
        int i8;
        synchronized (this.f7510f) {
            int i9 = this.f7514j;
            i8 = (zzpbVar == null && i9 == -2) ? 0 : i9;
        }
        zzpb zzpbVar2 = i8 != -2 ? null : zzpbVar;
        zzaji zzajiVar = this.f7511g;
        zzaef zzaefVar = zzajiVar.f7956a;
        zzjj zzjjVar = zzaefVar.f7587i;
        zzaej zzaejVar = zzajiVar.f7957b;
        return new zzajh(zzjjVar, null, zzaejVar.f7641k, i8, zzaejVar.f7643m, this.f7515k, zzaejVar.f7649s, zzaejVar.f7648r, zzaefVar.f7594o, false, null, null, null, null, null, 0L, zzajiVar.f7959d, zzaejVar.f7644n, zzajiVar.f7961f, zzajiVar.f7962g, zzaejVar.f7652v, this.f7516l, zzpbVar2, null, null, null, zzaejVar.M, zzaejVar.N, null, zzaejVar.Q, this.f7517m, zzajiVar.f7964i, zzaejVar.Y, zzajiVar.f7965j, z8, zzaejVar.f7634b0, zzaejVar.f7635c0, this.f7518n);
    }

    private final zzanz<zzon> d(JSONObject jSONObject, boolean z8, boolean z9) throws JSONException {
        String string = z8 ? jSONObject.getString("url") : jSONObject.optString("url");
        double dOptDouble = jSONObject.optDouble("scale", 1.0d);
        boolean zOptBoolean = jSONObject.optBoolean("is_transparent", true);
        if (!TextUtils.isEmpty(string)) {
            return z9 ? zzano.m(new zzon(null, Uri.parse(string), dOptDouble)) : this.f7506b.b(string, new q(this, z8, dOptDouble, zOptBoolean, string));
        }
        o(0, z8);
        return zzano.m(null);
    }

    private final void i(int i8) {
        synchronized (this.f7510f) {
            this.f7513i = true;
            this.f7514j = i8;
        }
    }

    private static zzaqw j(zzanz<zzaqw> zzanzVar) {
        try {
            return zzanzVar.get(((Integer) zzkb.g().c(zznk.Y2)).intValue(), TimeUnit.MILLISECONDS);
        } catch (InterruptedException e8) {
            zzane.e("", e8);
            Thread.currentThread().interrupt();
            return null;
        } catch (CancellationException e9) {
            e = e9;
            zzane.e("", e);
            return null;
        } catch (ExecutionException e10) {
            e = e10;
            zzane.e("", e);
            return null;
        } catch (TimeoutException e11) {
            e = e11;
            zzane.e("", e);
            return null;
        }
    }

    private static Integer k(JSONObject jSONObject, String str) {
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
            return Integer.valueOf(Color.rgb(jSONObject2.getInt("r"), jSONObject2.getInt("g"), jSONObject2.getInt("b")));
        } catch (JSONException unused) {
            return null;
        }
    }

    static zzaqw m(zzanz<zzaqw> zzanzVar) {
        try {
            return zzanzVar.get(((Integer) zzkb.g().c(zznk.X2)).intValue(), TimeUnit.SECONDS);
        } catch (InterruptedException e8) {
            zzane.e("InterruptedException occurred while waiting for video to load", e8);
            Thread.currentThread().interrupt();
            return null;
        } catch (CancellationException e9) {
            e = e9;
            zzane.e("Exception occurred while waiting for video to load", e);
            return null;
        } catch (ExecutionException e10) {
            e = e10;
            zzane.e("Exception occurred while waiting for video to load", e);
            return null;
        } catch (TimeoutException e11) {
            e = e11;
            zzane.e("Exception occurred while waiting for video to load", e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n(zzqs zzqsVar, String str) {
        try {
            zzrc zzrcVarB6 = this.f7507c.b6(zzqsVar.y());
            if (zzrcVarB6 != null) {
                zzrcVarB6.p0(zzqsVar, str);
            }
        } catch (RemoteException e8) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 40);
            sb.append("Failed to call onCustomClick for asset ");
            sb.append(str);
            sb.append(".");
            zzane.e(sb.toString(), e8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <V> List<V> q(List<zzanz<V>> list) throws ExecutionException, InterruptedException {
        ArrayList arrayList = new ArrayList();
        Iterator<zzanz<V>> it = list.iterator();
        while (it.hasNext()) {
            V v8 = it.next().get();
            if (v8 != null) {
                arrayList.add(v8);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0042 A[Catch: Exception -> 0x01bf, TimeoutException -> 0x01c3, JSONException -> 0x01c7, InterruptedException -> 0x01c9, ExecutionException -> 0x01cb, CancellationException -> 0x01cd, TryCatch #2 {InterruptedException -> 0x01c9, CancellationException -> 0x01cd, ExecutionException -> 0x01cb, TimeoutException -> 0x01c3, JSONException -> 0x01c7, Exception -> 0x01bf, blocks: (B:3:0x0004, B:5:0x0010, B:8:0x002e, B:10:0x0034, B:13:0x003c, B:16:0x0046, B:18:0x005e, B:20:0x006f, B:23:0x0079, B:31:0x00a3, B:33:0x00a9, B:35:0x00b7, B:38:0x00bd, B:40:0x00c1, B:42:0x00c9, B:58:0x0132, B:61:0x013a, B:71:0x0168, B:73:0x019e, B:75:0x01a2, B:76:0x01b1, B:70:0x0164, B:64:0x014a, B:65:0x0151, B:67:0x0157, B:43:0x00d3, B:45:0x00db, B:46:0x00e5, B:48:0x00ed, B:50:0x010a, B:51:0x0110, B:53:0x0120, B:55:0x012a, B:54:0x0125, B:56:0x012e, B:24:0x007f, B:27:0x0086, B:30:0x0093, B:15:0x0042), top: B:95:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005e A[Catch: Exception -> 0x01bf, TimeoutException -> 0x01c3, JSONException -> 0x01c7, InterruptedException -> 0x01c9, ExecutionException -> 0x01cb, CancellationException -> 0x01cd, TryCatch #2 {InterruptedException -> 0x01c9, CancellationException -> 0x01cd, ExecutionException -> 0x01cb, TimeoutException -> 0x01c3, JSONException -> 0x01c7, Exception -> 0x01bf, blocks: (B:3:0x0004, B:5:0x0010, B:8:0x002e, B:10:0x0034, B:13:0x003c, B:16:0x0046, B:18:0x005e, B:20:0x006f, B:23:0x0079, B:31:0x00a3, B:33:0x00a9, B:35:0x00b7, B:38:0x00bd, B:40:0x00c1, B:42:0x00c9, B:58:0x0132, B:61:0x013a, B:71:0x0168, B:73:0x019e, B:75:0x01a2, B:76:0x01b1, B:70:0x0164, B:64:0x014a, B:65:0x0151, B:67:0x0157, B:43:0x00d3, B:45:0x00db, B:46:0x00e5, B:48:0x00ed, B:50:0x010a, B:51:0x0110, B:53:0x0120, B:55:0x012a, B:54:0x0125, B:56:0x012e, B:24:0x007f, B:27:0x0086, B:30:0x0093, B:15:0x0042), top: B:95:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01d7  */
    @Override // java.util.concurrent.Callable
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.internal.ads.zzajh call() {
        /*
            Method dump skipped, instructions count: 479
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzabv.call():com.google.android.gms.internal.ads.zzajh");
    }

    private final boolean t() {
        boolean z8;
        synchronized (this.f7510f) {
            z8 = this.f7513i;
        }
        return z8;
    }

    public final zzanz<zzon> c(JSONObject jSONObject, String str, boolean z8, boolean z9) throws JSONException {
        JSONObject jSONObject2 = z8 ? jSONObject.getJSONObject(str) : jSONObject.optJSONObject(str);
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        return d(jSONObject2, z8, z9);
    }

    public final List<zzanz<zzon>> e(JSONObject jSONObject, String str, boolean z8, boolean z9, boolean z10) throws JSONException {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            o(0, false);
            return arrayList;
        }
        int length = z10 ? jSONArrayOptJSONArray.length() : 1;
        for (int i8 = 0; i8 < length; i8++) {
            JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i8);
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject();
            }
            arrayList.add(d(jSONObject2, false, z9));
        }
        return arrayList;
    }

    public final Future<zzon> f(JSONObject jSONObject, String str, boolean z8) throws JSONException {
        JSONObject jSONObject2 = jSONObject.getJSONObject(str);
        return d(jSONObject2, jSONObject2.optBoolean("require", true), z8);
    }

    final /* synthetic */ void h(final zzaoj zzaojVar, String str) {
        try {
            zzbv.g();
            final zzaqw zzaqwVarB = zzarc.b(this.f7505a, zzasi.d(), "native-omid", false, false, this.f7508d, this.f7511g.f7956a.f7596q, this.f7512h, null, this.f7507c.u0(), this.f7511g.f7964i);
            zzaqwVarB.y4().w(new zzasd(zzaojVar, zzaqwVarB) { // from class: com.google.android.gms.internal.ads.m

                /* renamed from: a, reason: collision with root package name */
                private final zzaoj f6883a;

                /* renamed from: b, reason: collision with root package name */
                private final zzaqw f6884b;

                {
                    this.f6883a = zzaojVar;
                    this.f6884b = zzaqwVarB;
                }

                @Override // com.google.android.gms.internal.ads.zzasd
                public final void a(boolean z8) {
                    this.f6883a.b(this.f6884b);
                }
            });
            zzaqwVarB.loadData(str, "text/html", "UTF-8");
        } catch (Exception e8) {
            zzaojVar.b(null);
            zzane.e("", e8);
        }
    }

    public final zzanz<zzaqw> l(JSONObject jSONObject, String str) throws JSONException {
        final JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
        if (jSONObjectOptJSONObject == null) {
            return zzano.m(null);
        }
        if (TextUtils.isEmpty(jSONObjectOptJSONObject.optString("vast_xml"))) {
            zzane.i("Required field 'vast_xml' is missing");
            return zzano.m(null);
        }
        final zzace zzaceVar = new zzace(this.f7505a, this.f7508d, this.f7511g, this.f7512h, this.f7507c);
        final zzaoj zzaojVar = new zzaoj();
        zzaoe.f8157a.execute(new Runnable(zzaceVar, jSONObjectOptJSONObject, zzaojVar) { // from class: com.google.android.gms.internal.ads.s

            /* renamed from: g, reason: collision with root package name */
            private final zzace f7086g;

            /* renamed from: h, reason: collision with root package name */
            private final JSONObject f7087h;

            /* renamed from: i, reason: collision with root package name */
            private final zzaoj f7088i;

            {
                this.f7086g = zzaceVar;
                this.f7087h = jSONObjectOptJSONObject;
                this.f7088i = zzaojVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f7086g.e(this.f7087h, this.f7088i);
            }
        });
        return zzaojVar;
    }

    public final void o(int i8, boolean z8) {
        if (z8) {
            i(i8);
        }
    }

    public final zzanz<zzoj> p(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("attribution");
        if (jSONObjectOptJSONObject == null) {
            return zzano.m(null);
        }
        String strOptString = jSONObjectOptJSONObject.optString("text");
        int iOptInt = jSONObjectOptJSONObject.optInt("text_size", -1);
        Integer numK = k(jSONObjectOptJSONObject, "text_color");
        Integer numK2 = k(jSONObjectOptJSONObject, "bg_color");
        int iOptInt2 = jSONObjectOptJSONObject.optInt("animation_ms", 1000);
        int iOptInt3 = jSONObjectOptJSONObject.optInt("presentation_ms", 4000);
        zzpl zzplVar = this.f7511g.f7956a.E;
        int i8 = (zzplVar == null || zzplVar.f9742g < 2) ? 1 : zzplVar.f9746k;
        boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("allow_pub_rendering");
        List<zzanz<zzon>> arrayList = new ArrayList<>();
        if (jSONObjectOptJSONObject.optJSONArray("images") != null) {
            arrayList = e(jSONObjectOptJSONObject, "images", false, false, true);
        } else {
            arrayList.add(c(jSONObjectOptJSONObject, "image", false, false));
        }
        zzaoj zzaojVar = new zzaoj();
        int size = arrayList.size();
        AtomicInteger atomicInteger = new AtomicInteger(0);
        Iterator<zzanz<zzon>> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().h(new r(atomicInteger, size, zzaojVar, arrayList), zzaki.f8050a);
            arrayList = arrayList;
        }
        return zzano.c(zzaojVar, new p(this, strOptString, numK2, numK, iOptInt, iOptInt3, iOptInt2, i8, zOptBoolean), zzaki.f8050a);
    }
}
