package com.google.android.gms.ads.internal;

import android.os.Bundle;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.internal.ads.zzang;
import com.google.android.gms.internal.ads.zzjj;
import com.google.android.gms.internal.ads.zzkb;
import com.google.android.gms.internal.ads.zznk;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes.dex */
final class e0 {

    /* renamed from: a, reason: collision with root package name */
    private final String f4972a;

    /* renamed from: b, reason: collision with root package name */
    private final Map<String, String> f4973b = new TreeMap();

    /* renamed from: c, reason: collision with root package name */
    private String f4974c;

    /* renamed from: d, reason: collision with root package name */
    private String f4975d;

    public e0(String str) {
        this.f4972a = str;
    }

    public final String a() {
        return this.f4974c;
    }

    public final void b(zzjj zzjjVar, zzang zzangVar) {
        this.f4974c = zzjjVar.f9288p.f9420g;
        Bundle bundle = zzjjVar.f9291s;
        Bundle bundle2 = bundle != null ? bundle.getBundle(AdMobAdapter.class.getName()) : null;
        if (bundle2 == null) {
            return;
        }
        String str = (String) zzkb.g().c(zznk.A3);
        for (String str2 : bundle2.keySet()) {
            if (str.equals(str2)) {
                this.f4975d = bundle2.getString(str2);
            } else if (str2.startsWith("csa_")) {
                this.f4973b.put(str2.substring(4), bundle2.getString(str2));
            }
        }
        this.f4973b.put("SDKVersion", zzangVar.f8152g);
    }

    public final String c() {
        return this.f4975d;
    }

    public final String d() {
        return this.f4972a;
    }

    public final Map<String, String> e() {
        return this.f4973b;
    }
}
