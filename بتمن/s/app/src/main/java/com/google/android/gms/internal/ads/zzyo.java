package com.google.android.gms.internal.ads;

import android.location.Location;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.ads.formats.NativeAdOptions;
import com.google.android.gms.ads.mediation.NativeMediationAdRequest;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

@zzadh
/* loaded from: classes.dex */
public final class zzyo implements NativeMediationAdRequest {

    /* renamed from: a, reason: collision with root package name */
    private final Date f10021a;

    /* renamed from: b, reason: collision with root package name */
    private final int f10022b;

    /* renamed from: c, reason: collision with root package name */
    private final Set<String> f10023c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f10024d;

    /* renamed from: e, reason: collision with root package name */
    private final Location f10025e;

    /* renamed from: f, reason: collision with root package name */
    private final int f10026f;

    /* renamed from: g, reason: collision with root package name */
    private final zzpl f10027g;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f10029i;

    /* renamed from: h, reason: collision with root package name */
    private final List<String> f10028h = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    private final Map<String, Boolean> f10030j = new HashMap();

    public zzyo(Date date, int i8, Set<String> set, Location location, boolean z8, int i9, zzpl zzplVar, List<String> list, boolean z9) {
        Map<String, Boolean> map;
        String str;
        Boolean bool;
        this.f10021a = date;
        this.f10022b = i8;
        this.f10023c = set;
        this.f10025e = location;
        this.f10024d = z8;
        this.f10026f = i9;
        this.f10027g = zzplVar;
        this.f10029i = z9;
        if (list != null) {
            for (String str2 : list) {
                if (str2.startsWith("custom:")) {
                    String[] strArrSplit = str2.split(":", 3);
                    if (strArrSplit.length == 3) {
                        if ("true".equals(strArrSplit[2])) {
                            map = this.f10030j;
                            str = strArrSplit[1];
                            bool = Boolean.TRUE;
                        } else if ("false".equals(strArrSplit[2])) {
                            map = this.f10030j;
                            str = strArrSplit[1];
                            bool = Boolean.FALSE;
                        }
                        map.put(str, bool);
                    }
                } else {
                    this.f10028h.add(str2);
                }
            }
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public final int a() {
        return this.f10026f;
    }

    @Override // com.google.android.gms.ads.mediation.NativeMediationAdRequest
    public final boolean b() {
        List<String> list = this.f10028h;
        return list != null && list.contains("6");
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public final boolean c() {
        return this.f10029i;
    }

    @Override // com.google.android.gms.ads.mediation.NativeMediationAdRequest
    public final Map<String, Boolean> d() {
        return this.f10030j;
    }

    @Override // com.google.android.gms.ads.mediation.NativeMediationAdRequest
    public final boolean e() {
        List<String> list = this.f10028h;
        if (list != null) {
            return list.contains("2") || this.f10028h.contains("6");
        }
        return false;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public final Date f() {
        return this.f10021a;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public final boolean g() {
        return this.f10024d;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public final Set<String> h() {
        return this.f10023c;
    }

    @Override // com.google.android.gms.ads.mediation.NativeMediationAdRequest
    public final boolean i() {
        List<String> list = this.f10028h;
        return list != null && list.contains("3");
    }

    @Override // com.google.android.gms.ads.mediation.NativeMediationAdRequest
    public final NativeAdOptions j() {
        zzmu zzmuVar;
        if (this.f10027g == null) {
            return null;
        }
        NativeAdOptions.Builder builderD = new NativeAdOptions.Builder().e(this.f10027g.f9743h).c(this.f10027g.f9744i).d(this.f10027g.f9745j);
        zzpl zzplVar = this.f10027g;
        if (zzplVar.f9742g >= 2) {
            builderD.b(zzplVar.f9746k);
        }
        zzpl zzplVar2 = this.f10027g;
        if (zzplVar2.f9742g >= 3 && (zzmuVar = zzplVar2.f9747l) != null) {
            builderD.f(new VideoOptions(zzmuVar));
        }
        return builderD.a();
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public final Location k() {
        return this.f10025e;
    }

    @Override // com.google.android.gms.ads.mediation.NativeMediationAdRequest
    public final boolean l() {
        List<String> list = this.f10028h;
        if (list != null) {
            return list.contains("1") || this.f10028h.contains("6");
        }
        return false;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public final int m() {
        return this.f10022b;
    }
}
