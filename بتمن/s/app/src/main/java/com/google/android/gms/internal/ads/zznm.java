package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import com.google.android.gms.ads.internal.zzbv;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Future;

@zzadh
/* loaded from: classes.dex */
public final class zznm {

    /* renamed from: a, reason: collision with root package name */
    private String f9598a = (String) zzkb.g().c(zznk.f9491i0);

    /* renamed from: b, reason: collision with root package name */
    private Map<String, String> f9599b;

    /* renamed from: c, reason: collision with root package name */
    private Context f9600c;

    /* renamed from: d, reason: collision with root package name */
    private String f9601d;

    public zznm(Context context, String str) {
        this.f9600c = null;
        this.f9601d = null;
        this.f9600c = context;
        this.f9601d = str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f9599b = linkedHashMap;
        linkedHashMap.put("s", "gmob_sdk");
        this.f9599b.put("v", "3");
        this.f9599b.put("os", Build.VERSION.RELEASE);
        this.f9599b.put("sdk", Build.VERSION.SDK);
        Map<String, String> map = this.f9599b;
        zzbv.f();
        map.put("device", zzakk.j0());
        this.f9599b.put("app", context.getApplicationContext() != null ? context.getApplicationContext().getPackageName() : context.getPackageName());
        Map<String, String> map2 = this.f9599b;
        zzbv.f();
        map2.put("is_lite_sdk", zzakk.K(context) ? "1" : "0");
        Future<zzaga> futureB = zzbv.q().b(this.f9600c);
        try {
            futureB.get();
            this.f9599b.put("network_coarse", Integer.toString(futureB.get().f7779n));
            this.f9599b.put("network_fine", Integer.toString(futureB.get().f7780o));
        } catch (Exception e8) {
            zzbv.j().g(e8, "CsiConfiguration.CsiConfiguration");
        }
    }

    final Context a() {
        return this.f9600c;
    }

    final String b() {
        return this.f9601d;
    }

    final String c() {
        return this.f9598a;
    }

    final Map<String, String> d() {
        return this.f9599b;
    }
}
