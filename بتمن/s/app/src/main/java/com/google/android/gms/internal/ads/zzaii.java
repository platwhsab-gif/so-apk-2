package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.wrappers.Wrappers;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public final class zzaii implements zzait {

    /* renamed from: o, reason: collision with root package name */
    private static List<Future<Void>> f7889o = Collections.synchronizedList(new ArrayList());

    /* renamed from: p, reason: collision with root package name */
    private static ScheduledExecutorService f7890p = Executors.newSingleThreadScheduledExecutor();

    /* renamed from: a, reason: collision with root package name */
    private final zzbfm f7891a;

    /* renamed from: b, reason: collision with root package name */
    private final LinkedHashMap<String, zzbfu> f7892b;

    /* renamed from: e, reason: collision with root package name */
    private final Context f7895e;

    /* renamed from: f, reason: collision with root package name */
    private final zzaiv f7896f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f7897g;

    /* renamed from: h, reason: collision with root package name */
    private final zzaiq f7898h;

    /* renamed from: i, reason: collision with root package name */
    private final d2 f7899i;

    /* renamed from: c, reason: collision with root package name */
    private final List<String> f7893c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    private final List<String> f7894d = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    private final Object f7900j = new Object();

    /* renamed from: k, reason: collision with root package name */
    private HashSet<String> f7901k = new HashSet<>();

    /* renamed from: l, reason: collision with root package name */
    private boolean f7902l = false;

    /* renamed from: m, reason: collision with root package name */
    private boolean f7903m = false;

    /* renamed from: n, reason: collision with root package name */
    private boolean f7904n = false;

    public zzaii(Context context, zzang zzangVar, zzaiq zzaiqVar, String str, zzaiv zzaivVar) {
        Preconditions.l(zzaiqVar, "SafeBrowsing config is not present.");
        this.f7895e = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.f7892b = new LinkedHashMap<>();
        this.f7896f = zzaivVar;
        this.f7898h = zzaiqVar;
        Iterator<String> it = zzaiqVar.f7910k.iterator();
        while (it.hasNext()) {
            this.f7901k.add(it.next().toLowerCase(Locale.ENGLISH));
        }
        this.f7901k.remove("cookie".toLowerCase(Locale.ENGLISH));
        zzbfm zzbfmVar = new zzbfm();
        zzbfmVar.f8650c = 8;
        zzbfmVar.f8652e = str;
        zzbfmVar.f8653f = str;
        zzbfn zzbfnVar = new zzbfn();
        zzbfmVar.f8655h = zzbfnVar;
        zzbfnVar.f8668c = this.f7898h.f7906g;
        zzbfv zzbfvVar = new zzbfv();
        zzbfvVar.f8702c = zzangVar.f8152g;
        zzbfvVar.f8704e = Boolean.valueOf(Wrappers.a(this.f7895e).f());
        long jB = GoogleApiAvailabilityLight.h().b(this.f7895e);
        if (jB > 0) {
            zzbfvVar.f8703d = Long.valueOf(jB);
        }
        zzbfmVar.f8665r = zzbfvVar;
        this.f7891a = zzbfmVar;
        this.f7899i = new d2(this.f7895e, this.f7898h.f7913n, this);
    }

    private final zzbfu m(String str) {
        zzbfu zzbfuVar;
        synchronized (this.f7900j) {
            zzbfuVar = this.f7892b.get(str);
        }
        return zzbfuVar;
    }

    static final /* synthetic */ Void n(String str) {
        return null;
    }

    private final zzanz<Void> p() {
        zzanz<Void> zzanzVarC;
        boolean z8 = this.f7897g;
        if (!((z8 && this.f7898h.f7912m) || (this.f7904n && this.f7898h.f7911l) || (!z8 && this.f7898h.f7909j))) {
            return zzano.m(null);
        }
        synchronized (this.f7900j) {
            this.f7891a.f8656i = new zzbfu[this.f7892b.size()];
            this.f7892b.values().toArray(this.f7891a.f8656i);
            this.f7891a.f8666s = (String[]) this.f7893c.toArray(new String[0]);
            this.f7891a.f8667t = (String[]) this.f7894d.toArray(new String[0]);
            if (zzais.a()) {
                zzbfm zzbfmVar = this.f7891a;
                String str = zzbfmVar.f8652e;
                String str2 = zzbfmVar.f8657j;
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 53 + String.valueOf(str2).length());
                sb.append("Sending SB report\n  url: ");
                sb.append(str);
                sb.append("\n  clickUrl: ");
                sb.append(str2);
                sb.append("\n  resources: \n");
                StringBuilder sb2 = new StringBuilder(sb.toString());
                for (zzbfu zzbfuVar : this.f7891a.f8656i) {
                    sb2.append("    [");
                    sb2.append(zzbfuVar.f8701k.length);
                    sb2.append("] ");
                    sb2.append(zzbfuVar.f8694d);
                }
                zzais.b(sb2.toString());
            }
            zzanz<String> zzanzVarA = new zzalt(this.f7895e).a(1, this.f7898h.f7907h, null, zzbfi.g(this.f7891a));
            if (zzais.a()) {
                zzanzVarA.h(new c2(this), zzaki.f8050a);
            }
            zzanzVarC = zzano.c(zzanzVarA, z1.f7392a, zzaoe.f8158b);
        }
        return zzanzVarC;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0011  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0023 A[Catch: all -> 0x00c6, TryCatch #0 {, blocks: (B:7:0x0007, B:8:0x0009, B:11:0x0013, B:12:0x0021, B:14:0x0023, B:17:0x004d, B:18:0x005a, B:20:0x0060, B:21:0x0066, B:23:0x006c, B:25:0x0075, B:27:0x007b, B:29:0x0084, B:32:0x0093, B:34:0x00ac, B:35:0x00b2, B:36:0x00bf, B:37:0x00c4), top: B:44:0x0007, inners: #1 }] */
    @Override // com.google.android.gms.internal.ads.zzait
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(java.lang.String r7, java.util.Map<java.lang.String, java.lang.String> r8, int r9) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.f7900j
            monitor-enter(r0)
            r1 = 3
            if (r9 != r1) goto L9
            r2 = 1
            r6.f7904n = r2     // Catch: java.lang.Throwable -> Lc6
        L9:
            java.util.LinkedHashMap<java.lang.String, com.google.android.gms.internal.ads.zzbfu> r2 = r6.f7892b     // Catch: java.lang.Throwable -> Lc6
            boolean r2 = r2.containsKey(r7)     // Catch: java.lang.Throwable -> Lc6
            if (r2 == 0) goto L23
            if (r9 != r1) goto L21
            java.util.LinkedHashMap<java.lang.String, com.google.android.gms.internal.ads.zzbfu> r8 = r6.f7892b     // Catch: java.lang.Throwable -> Lc6
            java.lang.Object r7 = r8.get(r7)     // Catch: java.lang.Throwable -> Lc6
            com.google.android.gms.internal.ads.zzbfu r7 = (com.google.android.gms.internal.ads.zzbfu) r7     // Catch: java.lang.Throwable -> Lc6
            java.lang.Integer r8 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> Lc6
            r7.f8700j = r8     // Catch: java.lang.Throwable -> Lc6
        L21:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc6
            return
        L23:
            com.google.android.gms.internal.ads.zzbfu r1 = new com.google.android.gms.internal.ads.zzbfu     // Catch: java.lang.Throwable -> Lc6
            r1.<init>()     // Catch: java.lang.Throwable -> Lc6
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> Lc6
            r1.f8700j = r9     // Catch: java.lang.Throwable -> Lc6
            java.util.LinkedHashMap<java.lang.String, com.google.android.gms.internal.ads.zzbfu> r9 = r6.f7892b     // Catch: java.lang.Throwable -> Lc6
            int r9 = r9.size()     // Catch: java.lang.Throwable -> Lc6
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> Lc6
            r1.f8693c = r9     // Catch: java.lang.Throwable -> Lc6
            r1.f8694d = r7     // Catch: java.lang.Throwable -> Lc6
            com.google.android.gms.internal.ads.zzbfp r9 = new com.google.android.gms.internal.ads.zzbfp     // Catch: java.lang.Throwable -> Lc6
            r9.<init>()     // Catch: java.lang.Throwable -> Lc6
            r1.f8695e = r9     // Catch: java.lang.Throwable -> Lc6
            java.util.HashSet<java.lang.String> r9 = r6.f7901k     // Catch: java.lang.Throwable -> Lc6
            int r9 = r9.size()     // Catch: java.lang.Throwable -> Lc6
            if (r9 <= 0) goto Lbf
            if (r8 == 0) goto Lbf
            java.util.ArrayList r9 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Lc6
            r9.<init>()     // Catch: java.lang.Throwable -> Lc6
            java.util.Set r8 = r8.entrySet()     // Catch: java.lang.Throwable -> Lc6
            java.util.Iterator r8 = r8.iterator()     // Catch: java.lang.Throwable -> Lc6
        L5a:
            boolean r2 = r8.hasNext()     // Catch: java.lang.Throwable -> Lc6
            if (r2 == 0) goto Lb2
            java.lang.Object r2 = r8.next()     // Catch: java.lang.Throwable -> Lc6
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2     // Catch: java.lang.Throwable -> Lc6
            java.lang.Object r3 = r2.getKey()     // Catch: java.io.UnsupportedEncodingException -> Lac java.lang.Throwable -> Lc6
            if (r3 == 0) goto L73
            java.lang.Object r3 = r2.getKey()     // Catch: java.io.UnsupportedEncodingException -> Lac java.lang.Throwable -> Lc6
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.io.UnsupportedEncodingException -> Lac java.lang.Throwable -> Lc6
            goto L75
        L73:
            java.lang.String r3 = ""
        L75:
            java.lang.Object r4 = r2.getValue()     // Catch: java.io.UnsupportedEncodingException -> Lac java.lang.Throwable -> Lc6
            if (r4 == 0) goto L82
            java.lang.Object r2 = r2.getValue()     // Catch: java.io.UnsupportedEncodingException -> Lac java.lang.Throwable -> Lc6
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.io.UnsupportedEncodingException -> Lac java.lang.Throwable -> Lc6
            goto L84
        L82:
            java.lang.String r2 = ""
        L84:
            java.util.Locale r4 = java.util.Locale.ENGLISH     // Catch: java.io.UnsupportedEncodingException -> Lac java.lang.Throwable -> Lc6
            java.lang.String r4 = r3.toLowerCase(r4)     // Catch: java.io.UnsupportedEncodingException -> Lac java.lang.Throwable -> Lc6
            java.util.HashSet<java.lang.String> r5 = r6.f7901k     // Catch: java.io.UnsupportedEncodingException -> Lac java.lang.Throwable -> Lc6
            boolean r4 = r5.contains(r4)     // Catch: java.io.UnsupportedEncodingException -> Lac java.lang.Throwable -> Lc6
            if (r4 != 0) goto L93
            goto L5a
        L93:
            com.google.android.gms.internal.ads.zzbfo r4 = new com.google.android.gms.internal.ads.zzbfo     // Catch: java.io.UnsupportedEncodingException -> Lac java.lang.Throwable -> Lc6
            r4.<init>()     // Catch: java.io.UnsupportedEncodingException -> Lac java.lang.Throwable -> Lc6
            java.lang.String r5 = "UTF-8"
            byte[] r3 = r3.getBytes(r5)     // Catch: java.io.UnsupportedEncodingException -> Lac java.lang.Throwable -> Lc6
            r4.f8670c = r3     // Catch: java.io.UnsupportedEncodingException -> Lac java.lang.Throwable -> Lc6
            java.lang.String r3 = "UTF-8"
            byte[] r2 = r2.getBytes(r3)     // Catch: java.io.UnsupportedEncodingException -> Lac java.lang.Throwable -> Lc6
            r4.f8671d = r2     // Catch: java.io.UnsupportedEncodingException -> Lac java.lang.Throwable -> Lc6
            r9.add(r4)     // Catch: java.io.UnsupportedEncodingException -> Lac java.lang.Throwable -> Lc6
            goto L5a
        Lac:
            java.lang.String r2 = "Cannot convert string to bytes, skip header."
            com.google.android.gms.internal.ads.zzais.b(r2)     // Catch: java.lang.Throwable -> Lc6
            goto L5a
        Lb2:
            int r8 = r9.size()     // Catch: java.lang.Throwable -> Lc6
            com.google.android.gms.internal.ads.zzbfo[] r8 = new com.google.android.gms.internal.ads.zzbfo[r8]     // Catch: java.lang.Throwable -> Lc6
            r9.toArray(r8)     // Catch: java.lang.Throwable -> Lc6
            com.google.android.gms.internal.ads.zzbfp r9 = r1.f8695e     // Catch: java.lang.Throwable -> Lc6
            r9.f8673d = r8     // Catch: java.lang.Throwable -> Lc6
        Lbf:
            java.util.LinkedHashMap<java.lang.String, com.google.android.gms.internal.ads.zzbfu> r8 = r6.f7892b     // Catch: java.lang.Throwable -> Lc6
            r8.put(r7, r1)     // Catch: java.lang.Throwable -> Lc6
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc6
            return
        Lc6:
            r7 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc6
            goto Lca
        Lc9:
            throw r7
        Lca:
            goto Lc9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaii.a(java.lang.String, java.util.Map, int):void");
    }

    @Override // com.google.android.gms.internal.ads.zzait
    public final void b() {
        synchronized (this.f7900j) {
            zzanz<Map<String, String>> zzanzVarA = this.f7896f.a(this.f7895e, this.f7892b.keySet());
            zzanj zzanjVar = new zzanj(this) { // from class: com.google.android.gms.internal.ads.y1

                /* renamed from: a, reason: collision with root package name */
                private final zzaii f7367a;

                {
                    this.f7367a = this;
                }

                @Override // com.google.android.gms.internal.ads.zzanj
                public final zzanz b(Object obj) {
                    return this.f7367a.o((Map) obj);
                }
            };
            Executor executor = zzaoe.f8158b;
            zzanz zzanzVarB = zzano.b(zzanzVarA, zzanjVar, executor);
            zzanz zzanzVarA2 = zzano.a(zzanzVarB, 10L, TimeUnit.SECONDS, f7890p);
            zzano.g(zzanzVarB, new b2(this, zzanzVarA2), executor);
            f7889o.add(zzanzVarA2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzait
    public final void c() {
        this.f7902l = true;
    }

    @Override // com.google.android.gms.internal.ads.zzait
    public final boolean d() {
        return PlatformVersion.g() && this.f7898h.f7908i && !this.f7903m;
    }

    @Override // com.google.android.gms.internal.ads.zzait
    public final void e(String str) {
        synchronized (this.f7900j) {
            this.f7891a.f8657j = str;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzait
    public final String[] f(String[] strArr) {
        return (String[]) this.f7899i.a(strArr).toArray(new String[0]);
    }

    @Override // com.google.android.gms.internal.ads.zzait
    public final void g(View view) {
        if (this.f7898h.f7908i && !this.f7903m) {
            zzbv.f();
            Bitmap bitmapN0 = zzakk.n0(view);
            if (bitmapN0 == null) {
                zzais.b("Failed to capture the webview bitmap.");
            } else {
                this.f7903m = true;
                zzakk.V(new a2(this, bitmapN0));
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzait
    public final zzaiq h() {
        return this.f7898h;
    }

    final void k(String str) {
        synchronized (this.f7900j) {
            this.f7893c.add(str);
        }
    }

    final void l(String str) {
        synchronized (this.f7900j) {
            this.f7894d.add(str);
        }
    }

    final /* synthetic */ zzanz o(Map map) throws Exception {
        if (map != null) {
            try {
                for (String str : map.keySet()) {
                    JSONArray jSONArrayOptJSONArray = new JSONObject((String) map.get(str)).optJSONArray("matches");
                    if (jSONArrayOptJSONArray != null) {
                        synchronized (this.f7900j) {
                            int length = jSONArrayOptJSONArray.length();
                            zzbfu zzbfuVarM = m(str);
                            if (zzbfuVarM == null) {
                                String strValueOf = String.valueOf(str);
                                zzais.b(strValueOf.length() != 0 ? "Cannot find the corresponding resource object for ".concat(strValueOf) : new String("Cannot find the corresponding resource object for "));
                            } else {
                                zzbfuVarM.f8701k = new String[length];
                                for (int i8 = 0; i8 < length; i8++) {
                                    zzbfuVarM.f8701k[i8] = jSONArrayOptJSONArray.getJSONObject(i8).getString("threat_type");
                                }
                                this.f7897g = (length > 0) | this.f7897g;
                            }
                        }
                    }
                }
            } catch (JSONException e8) {
                if (((Boolean) zzkb.g().c(zznk.I3)).booleanValue()) {
                    zzane.c("Failed to get SafeBrowsing metadata", e8);
                }
                return zzano.l(new Exception("Safebrowsing report transmission failed."));
            }
        }
        if (this.f7897g) {
            synchronized (this.f7900j) {
                this.f7891a.f8650c = 9;
            }
        }
        return p();
    }
}
