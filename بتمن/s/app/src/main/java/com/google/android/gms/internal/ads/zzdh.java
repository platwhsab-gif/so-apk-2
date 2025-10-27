package com.google.android.gms.internal.ads;

import java.util.HashMap;

/* loaded from: classes.dex */
public final class zzdh extends zzbh<Integer, Long> {

    /* renamed from: b, reason: collision with root package name */
    public Long f8910b;

    /* renamed from: c, reason: collision with root package name */
    public Long f8911c;

    /* renamed from: d, reason: collision with root package name */
    public Long f8912d;

    public zzdh() {
    }

    public zzdh(String str) {
        a(str);
    }

    @Override // com.google.android.gms.internal.ads.zzbh
    protected final void a(String str) {
        HashMap mapB = zzbh.b(str);
        if (mapB != null) {
            this.f8910b = (Long) mapB.get(0);
            this.f8911c = (Long) mapB.get(1);
            this.f8912d = (Long) mapB.get(2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbh
    protected final HashMap<Integer, Long> c() {
        HashMap<Integer, Long> map = new HashMap<>();
        map.put(0, this.f8910b);
        map.put(1, this.f8911c);
        map.put(2, this.f8912d);
        return map;
    }
}
