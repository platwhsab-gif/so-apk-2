package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.ads.internal.gmsg.HttpClient;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.common.util.VisibleForTesting;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public final class zzafa extends zzajx {

    /* renamed from: j, reason: collision with root package name */
    @VisibleForTesting
    private static final long f7676j = TimeUnit.SECONDS.toMillis(10);

    /* renamed from: k, reason: collision with root package name */
    private static final Object f7677k = new Object();

    /* renamed from: l, reason: collision with root package name */
    @VisibleForTesting
    private static boolean f7678l = false;

    /* renamed from: m, reason: collision with root package name */
    private static zzvf f7679m = null;

    /* renamed from: n, reason: collision with root package name */
    private static HttpClient f7680n = null;

    /* renamed from: o, reason: collision with root package name */
    private static com.google.android.gms.ads.internal.gmsg.zzaa f7681o = null;

    /* renamed from: p, reason: collision with root package name */
    private static com.google.android.gms.ads.internal.gmsg.zzv<Object> f7682p = null;

    /* renamed from: d, reason: collision with root package name */
    private final zzadj f7683d;

    /* renamed from: e, reason: collision with root package name */
    private final zzaeg f7684e;

    /* renamed from: f, reason: collision with root package name */
    private final Object f7685f;

    /* renamed from: g, reason: collision with root package name */
    private final Context f7686g;

    /* renamed from: h, reason: collision with root package name */
    private zzvs f7687h;

    /* renamed from: i, reason: collision with root package name */
    private zzhx f7688i;

    public zzafa(Context context, zzaeg zzaegVar, zzadj zzadjVar, zzhx zzhxVar) {
        super(true);
        this.f7685f = new Object();
        this.f7683d = zzadjVar;
        this.f7686g = context;
        this.f7684e = zzaegVar;
        this.f7688i = zzhxVar;
        synchronized (f7677k) {
            if (!f7678l) {
                f7681o = new com.google.android.gms.ads.internal.gmsg.zzaa();
                f7680n = new HttpClient(context.getApplicationContext(), zzaegVar.f7615j);
                f7682p = new zzafi();
                f7679m = new zzvf(context.getApplicationContext(), zzaegVar.f7615j, (String) zzkb.g().c(zznk.f9448b), new zzafh(), new zzafg());
                f7678l = true;
            }
        }
    }

    private final JSONObject l(zzaef zzaefVar, String str) {
        zzaga zzagaVar;
        AdvertisingIdClient.Info infoB;
        Bundle bundle = zzaefVar.f7587i.f9281i.getBundle("sdk_less_server_data");
        if (bundle == null) {
            return null;
        }
        try {
            zzagaVar = zzbv.q().b(this.f7686g).get();
        } catch (Exception e8) {
            zzane.e("Error grabbing device info: ", e8);
            zzagaVar = null;
        }
        Context context = this.f7686g;
        zzafl zzaflVar = new zzafl();
        zzaflVar.f7699j = zzaefVar;
        zzaflVar.f7700k = zzagaVar;
        JSONObject jSONObjectC = zzafs.c(context, zzaflVar);
        if (jSONObjectC == null) {
            return null;
        }
        try {
            infoB = AdvertisingIdClient.b(this.f7686g);
        } catch (GooglePlayServicesNotAvailableException | GooglePlayServicesRepairableException | IOException | IllegalStateException e9) {
            zzane.e("Cannot get advertising id info", e9);
            infoB = null;
        }
        HashMap map = new HashMap();
        map.put("request_id", str);
        map.put("request_param", jSONObjectC);
        map.put("data", bundle);
        if (infoB != null) {
            map.put("adid", infoB.a());
            map.put("lat", Integer.valueOf(infoB.b() ? 1 : 0));
        }
        try {
            return zzbv.f().g0(map);
        } catch (JSONException unused) {
            return null;
        }
    }

    protected static void n(zzuu zzuuVar) {
        zzuuVar.T("/loadAd", f7681o);
        zzuuVar.T("/fetchHttpRequest", f7680n);
        zzuuVar.T("/invalidRequest", f7682p);
    }

    private final zzaej o(zzaef zzaefVar) {
        zzbv.f();
        String strI0 = zzakk.i0();
        JSONObject jSONObjectL = l(zzaefVar, strI0);
        if (jSONObjectL == null) {
            return new zzaej(0);
        }
        long jA = zzbv.m().a();
        Future<JSONObject> futureA = f7681o.a(strI0);
        zzamu.f8138a.post(new c1(this, jSONObjectL, strI0));
        try {
            JSONObject jSONObject = futureA.get(f7676j - (zzbv.m().a() - jA), TimeUnit.MILLISECONDS);
            if (jSONObject == null) {
                return new zzaej(-1);
            }
            zzaej zzaejVarA = zzafs.a(this.f7686g, zzaefVar, jSONObject.toString());
            return (zzaejVarA.f7642l == -3 || !TextUtils.isEmpty(zzaejVarA.f7640j)) ? zzaejVarA : new zzaej(3);
        } catch (InterruptedException | CancellationException unused) {
            return new zzaej(-1);
        } catch (ExecutionException unused2) {
            return new zzaej(0);
        } catch (TimeoutException unused3) {
            return new zzaej(2);
        }
    }

    protected static void p(zzuu zzuuVar) {
        zzuuVar.O("/loadAd", f7681o);
        zzuuVar.O("/fetchHttpRequest", f7680n);
        zzuuVar.O("/invalidRequest", f7682p);
    }

    @Override // com.google.android.gms.internal.ads.zzajx
    public final void f() {
        synchronized (this.f7685f) {
            zzamu.f8138a.post(new f1(this));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzajx
    public final void h() {
        zzane.f("SdkLessAdLoaderBackgroundTask started.");
        String strI = zzbv.C().i(this.f7686g);
        zzaef zzaefVar = new zzaef(this.f7684e, -1L, zzbv.C().C(this.f7686g), zzbv.C().h(this.f7686g), strI);
        zzbv.C().r(this.f7686g, strI);
        zzaej zzaejVarO = o(zzaefVar);
        zzamu.f8138a.post(new b1(this, new zzaji(zzaefVar, zzaejVarO, null, null, zzaejVarO.f7642l, zzbv.m().a(), zzaejVarO.f7651u, null, this.f7688i)));
    }
}
