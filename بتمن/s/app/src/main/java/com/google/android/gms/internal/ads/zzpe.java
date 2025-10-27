package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.Map;

/* loaded from: classes.dex */
public final class zzpe implements com.google.android.gms.ads.internal.gmsg.zzv<Object> {

    /* renamed from: a, reason: collision with root package name */
    private final WeakReference<zzpa> f9740a;

    /* renamed from: b, reason: collision with root package name */
    private final String f9741b;

    public zzpe(zzpa zzpaVar, String str) {
        this.f9740a = new WeakReference<>(zzpaVar);
        this.f9741b = str;
    }

    @Override // com.google.android.gms.ads.internal.gmsg.zzv
    public final void zza(Object obj, Map<String, String> map) {
        zzpa zzpaVar;
        String str = map.get("ads_id");
        String str2 = map.get("eventName");
        if (TextUtils.isEmpty(str) || !this.f9741b.equals(str)) {
            return;
        }
        try {
            Integer.parseInt(map.get("eventType"));
        } catch (Exception e8) {
            zzane.d("Parse Scion log event type error", e8);
        }
        if ("_ai".equals(str2)) {
            zzpa zzpaVar2 = this.f9740a.get();
            if (zzpaVar2 != null) {
                zzpaVar2.V3();
                return;
            }
            return;
        }
        if (!"_ac".equals(str2) || (zzpaVar = this.f9740a.get()) == null) {
            return;
        }
        zzpaVar.s1();
    }
}
