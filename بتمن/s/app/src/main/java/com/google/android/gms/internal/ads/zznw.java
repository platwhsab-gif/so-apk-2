package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Map;

@zzadh
/* loaded from: classes.dex */
public final class zznw {

    /* renamed from: a, reason: collision with root package name */
    private final Map<String, zznv> f9617a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private final zznx f9618b;

    public zznw(zznx zznxVar) {
        this.f9618b = zznxVar;
    }

    public final void a(String str, zznv zznvVar) {
        this.f9617a.put(str, zznvVar);
    }

    public final void b(String str, String str2, long j8) {
        zznx zznxVar = this.f9618b;
        zznv zznvVar = this.f9617a.get(str2);
        String[] strArr = {str};
        if (zznxVar != null && zznvVar != null) {
            zznxVar.a(zznvVar, j8, strArr);
        }
        Map<String, zznv> map = this.f9617a;
        zznx zznxVar2 = this.f9618b;
        map.put(str, zznxVar2 == null ? null : zznxVar2.e(j8));
    }

    public final zznx c() {
        return this.f9618b;
    }
}
