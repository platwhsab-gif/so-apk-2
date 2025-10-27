package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.ads.mediation.AdUrlAdapter;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.formats.NativeAdOptions;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.ads.mediation.MediationAdapter;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public final class zzxb implements zzxf {

    /* renamed from: a, reason: collision with root package name */
    private final String f9945a;

    /* renamed from: b, reason: collision with root package name */
    private final zzxn f9946b;

    /* renamed from: c, reason: collision with root package name */
    private final long f9947c;

    /* renamed from: d, reason: collision with root package name */
    private final zzwy f9948d;

    /* renamed from: e, reason: collision with root package name */
    private final zzwx f9949e;

    /* renamed from: f, reason: collision with root package name */
    private zzjj f9950f;

    /* renamed from: g, reason: collision with root package name */
    private final zzjn f9951g;

    /* renamed from: h, reason: collision with root package name */
    private final Context f9952h;

    /* renamed from: j, reason: collision with root package name */
    private final zzang f9954j;

    /* renamed from: k, reason: collision with root package name */
    private final boolean f9955k;

    /* renamed from: l, reason: collision with root package name */
    private final zzpl f9956l;

    /* renamed from: m, reason: collision with root package name */
    private final List<String> f9957m;

    /* renamed from: n, reason: collision with root package name */
    private final List<String> f9958n;

    /* renamed from: o, reason: collision with root package name */
    private final List<String> f9959o;

    /* renamed from: p, reason: collision with root package name */
    private final boolean f9960p;

    /* renamed from: q, reason: collision with root package name */
    private final boolean f9961q;

    /* renamed from: r, reason: collision with root package name */
    private zzxq f9962r;

    /* renamed from: t, reason: collision with root package name */
    private zzxw f9964t;

    /* renamed from: i, reason: collision with root package name */
    private final Object f9953i = new Object();

    /* renamed from: s, reason: collision with root package name */
    private int f9963s = -2;

    public zzxb(Context context, String str, zzxn zzxnVar, zzwy zzwyVar, zzwx zzwxVar, zzjj zzjjVar, zzjn zzjnVar, zzang zzangVar, boolean z8, boolean z9, zzpl zzplVar, List<String> list, List<String> list2, List<String> list3, boolean z10) {
        String str2 = str;
        this.f9952h = context;
        this.f9946b = zzxnVar;
        this.f9949e = zzwxVar;
        this.f9945a = "com.google.ads.mediation.customevent.CustomEventAdapter".equals(str) ? r() : str2;
        this.f9948d = zzwyVar;
        long j8 = zzwxVar.f9917u;
        if (j8 != -1) {
            this.f9947c = j8;
        } else {
            long j9 = zzwyVar.f9919b;
            this.f9947c = j9 == -1 ? 10000L : j9;
        }
        this.f9950f = zzjjVar;
        this.f9951g = zzjnVar;
        this.f9954j = zzangVar;
        this.f9955k = z8;
        this.f9960p = z9;
        this.f9956l = zzplVar;
        this.f9957m = list;
        this.f9958n = list2;
        this.f9959o = list3;
        this.f9961q = z10;
    }

    @VisibleForTesting
    private static zzxq e(MediationAdapter mediationAdapter) {
        return new zzyk(mediationAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h(zzxa zzxaVar) {
        String strL = l(this.f9949e.f9907k);
        try {
            if (this.f9954j.f8154i < 4100000) {
                if (this.f9951g.f9318j) {
                    this.f9962r.L2(ObjectWrapper.Z(this.f9952h), this.f9950f, strL, zzxaVar);
                    return;
                } else {
                    this.f9962r.v4(ObjectWrapper.Z(this.f9952h), this.f9951g, this.f9950f, strL, zzxaVar);
                    return;
                }
            }
            if (!this.f9955k && !this.f9949e.b()) {
                if (this.f9951g.f9318j) {
                    this.f9962r.F5(ObjectWrapper.Z(this.f9952h), this.f9950f, strL, this.f9949e.f9897a, zzxaVar);
                    return;
                }
                if (!this.f9960p) {
                    this.f9962r.u6(ObjectWrapper.Z(this.f9952h), this.f9951g, this.f9950f, strL, this.f9949e.f9897a, zzxaVar);
                    return;
                } else if (this.f9949e.f9911o != null) {
                    this.f9962r.U5(ObjectWrapper.Z(this.f9952h), this.f9950f, strL, this.f9949e.f9897a, zzxaVar, new zzpl(m(this.f9949e.f9915s)), this.f9949e.f9914r);
                    return;
                } else {
                    this.f9962r.u6(ObjectWrapper.Z(this.f9952h), this.f9951g, this.f9950f, strL, this.f9949e.f9897a, zzxaVar);
                    return;
                }
            }
            ArrayList arrayList = new ArrayList(this.f9957m);
            List<String> list = this.f9958n;
            if (list != null) {
                for (String str : list) {
                    String str2 = ":false";
                    List<String> list2 = this.f9959o;
                    if (list2 != null && list2.contains(str)) {
                        str2 = ":true";
                    }
                    StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 7 + str2.length());
                    sb.append("custom:");
                    sb.append(str);
                    sb.append(str2);
                    arrayList.add(sb.toString());
                }
            }
            this.f9962r.U5(ObjectWrapper.Z(this.f9952h), this.f9950f, strL, this.f9949e.f9897a, zzxaVar, this.f9956l, arrayList);
        } catch (RemoteException e8) {
            zzane.e("Could not request ad from mediation adapter.", e8);
            b(5);
        }
    }

    private final String l(String str) {
        if (str != null && u() && !w(2)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                jSONObject.remove("cpm_floor_cents");
                return jSONObject.toString();
            } catch (JSONException unused) {
                zzane.i("Could not remove field. Returning the original value");
            }
        }
        return str;
    }

    private static NativeAdOptions m(String str) {
        NativeAdOptions.Builder builder = new NativeAdOptions.Builder();
        if (str == null) {
            return builder.a();
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int i8 = 0;
            builder.d(jSONObject.optBoolean("multiple_images", false));
            builder.e(jSONObject.optBoolean("only_urls", false));
            String strOptString = jSONObject.optString("native_image_orientation", "any");
            if ("landscape".equals(strOptString)) {
                i8 = 2;
            } else if ("portrait".equals(strOptString)) {
                i8 = 1;
            } else if (!"any".equals(strOptString)) {
                i8 = -1;
            }
            builder.c(i8);
        } catch (JSONException e8) {
            zzane.e("Exception occurred when creating native ad options", e8);
        }
        return builder.a();
    }

    private final String r() {
        try {
            if (!TextUtils.isEmpty(this.f9949e.f9901e)) {
                return this.f9946b.K3(this.f9949e.f9901e) ? "com.google.android.gms.ads.mediation.customevent.CustomEventAdapter" : "com.google.ads.mediation.customevent.CustomEventAdapter";
            }
        } catch (RemoteException unused) {
            zzane.i("Fail to determine the custom event's version, assuming the old one.");
        }
        return "com.google.ads.mediation.customevent.CustomEventAdapter";
    }

    private final zzxw s() {
        zzxw zzxwVar;
        if (this.f9963s != 0 || !u()) {
            return null;
        }
        try {
            if (w(4) && (zzxwVar = this.f9964t) != null && zzxwVar.Z5() != 0) {
                return this.f9964t;
            }
        } catch (RemoteException unused) {
            zzane.i("Could not get cpm value from MediationResponseMetadata");
        }
        return new bl(v());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzxq t() {
        String strValueOf = String.valueOf(this.f9945a);
        zzane.h(strValueOf.length() != 0 ? "Instantiating mediation adapter: ".concat(strValueOf) : new String("Instantiating mediation adapter: "));
        if (!this.f9955k && !this.f9949e.b()) {
            if (((Boolean) zzkb.g().c(zznk.f9493i2)).booleanValue() && "com.google.ads.mediation.admob.AdMobAdapter".equals(this.f9945a)) {
                return e(new AdMobAdapter());
            }
            if (((Boolean) zzkb.g().c(zznk.f9499j2)).booleanValue() && "com.google.ads.mediation.AdUrlAdapter".equals(this.f9945a)) {
                return e(new AdUrlAdapter());
            }
            if ("com.google.ads.mediation.admob.AdMobCustomTabsAdapter".equals(this.f9945a)) {
                return new zzyk(new zzzv());
            }
        }
        try {
            return this.f9946b.R2(this.f9945a);
        } catch (RemoteException e8) {
            String strValueOf2 = String.valueOf(this.f9945a);
            zzane.c(strValueOf2.length() != 0 ? "Could not instantiate mediation adapter: ".concat(strValueOf2) : new String("Could not instantiate mediation adapter: "), e8);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean u() {
        return this.f9948d.f9930m != -1;
    }

    private final int v() {
        if (this.f9949e.f9907k == null) {
            return 0;
        }
        try {
            JSONObject jSONObject = new JSONObject(this.f9949e.f9907k);
            if ("com.google.ads.mediation.admob.AdMobAdapter".equals(this.f9945a)) {
                return jSONObject.optInt("cpm_cents", 0);
            }
            int iOptInt = w(2) ? jSONObject.optInt("cpm_floor_cents", 0) : 0;
            return iOptInt == 0 ? jSONObject.optInt("penalized_average_cpm_cents", 0) : iOptInt;
        } catch (JSONException unused) {
            zzane.i("Could not convert to json. Returning 0");
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean w(int i8) {
        try {
            Bundle bundleS3 = this.f9955k ? this.f9962r.S3() : this.f9951g.f9318j ? this.f9962r.getInterstitialAdapterInfo() : this.f9962r.zzmq();
            return bundleS3 != null && (bundleS3.getInt("capabilities", 0) & i8) == i8;
        } catch (RemoteException unused) {
            zzane.i("Could not get adapter info. Returning false");
            return false;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxf
    public final void a(int i8, zzxw zzxwVar) {
        synchronized (this.f9953i) {
            this.f9963s = 0;
            this.f9964t = zzxwVar;
            this.f9953i.notify();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxf
    public final void b(int i8) {
        synchronized (this.f9953i) {
            this.f9963s = i8;
            this.f9953i.notify();
        }
    }

    public final void c() {
        zzxq zzxqVar;
        synchronized (this.f9953i) {
            try {
                zzxqVar = this.f9962r;
            } catch (RemoteException e8) {
                zzane.e("Could not destroy mediation adapter.", e8);
            }
            if (zzxqVar != null) {
                zzxqVar.destroy();
                this.f9963s = -1;
                this.f9953i.notify();
            } else {
                this.f9963s = -1;
                this.f9953i.notify();
            }
        }
    }

    public final zzxe d(long j8, long j9) {
        zzxe zzxeVar;
        synchronized (this.f9953i) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            zzxa zzxaVar = new zzxa();
            zzakk.f8052h.post(new al(this, zzxaVar));
            long j10 = this.f9947c;
            while (this.f9963s == -2) {
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                long j11 = j10 - (jElapsedRealtime2 - jElapsedRealtime);
                long j12 = j9 - (jElapsedRealtime2 - j8);
                if (j11 <= 0 || j12 <= 0) {
                    zzane.h("Timed out waiting for adapter.");
                    this.f9963s = 3;
                } else {
                    try {
                        this.f9953i.wait(Math.min(j11, j12));
                    } catch (InterruptedException unused) {
                        this.f9963s = 5;
                    }
                }
            }
            zzxeVar = new zzxe(this.f9949e, this.f9962r, this.f9945a, zzxaVar, this.f9963s, s(), zzbv.m().a() - jElapsedRealtime);
        }
        return zzxeVar;
    }
}
