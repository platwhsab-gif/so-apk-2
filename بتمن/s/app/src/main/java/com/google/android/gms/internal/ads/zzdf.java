package com.google.android.gms.internal.ads;

import java.util.HashMap;

/* loaded from: classes.dex */
public final class zzdf extends zzbh<Integer, Long> {

    /* renamed from: b, reason: collision with root package name */
    public Long f8898b;

    /* renamed from: c, reason: collision with root package name */
    public Long f8899c;

    /* renamed from: d, reason: collision with root package name */
    public Long f8900d;

    /* renamed from: e, reason: collision with root package name */
    public Long f8901e;

    /* renamed from: f, reason: collision with root package name */
    public Long f8902f;

    /* renamed from: g, reason: collision with root package name */
    public Long f8903g;

    /* renamed from: h, reason: collision with root package name */
    public Long f8904h;

    /* renamed from: i, reason: collision with root package name */
    public Long f8905i;

    /* renamed from: j, reason: collision with root package name */
    public Long f8906j;

    /* renamed from: k, reason: collision with root package name */
    public Long f8907k;

    /* renamed from: l, reason: collision with root package name */
    public Long f8908l;

    public zzdf() {
    }

    public zzdf(String str) {
        a(str);
    }

    @Override // com.google.android.gms.internal.ads.zzbh
    protected final void a(String str) {
        HashMap mapB = zzbh.b(str);
        if (mapB != null) {
            this.f8898b = (Long) mapB.get(0);
            this.f8899c = (Long) mapB.get(1);
            this.f8900d = (Long) mapB.get(2);
            this.f8901e = (Long) mapB.get(3);
            this.f8902f = (Long) mapB.get(4);
            this.f8903g = (Long) mapB.get(5);
            this.f8904h = (Long) mapB.get(6);
            this.f8905i = (Long) mapB.get(7);
            this.f8906j = (Long) mapB.get(8);
            this.f8907k = (Long) mapB.get(9);
            this.f8908l = (Long) mapB.get(10);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbh
    protected final HashMap<Integer, Long> c() {
        HashMap<Integer, Long> map = new HashMap<>();
        map.put(0, this.f8898b);
        map.put(1, this.f8899c);
        map.put(2, this.f8900d);
        map.put(3, this.f8901e);
        map.put(4, this.f8902f);
        map.put(5, this.f8903g);
        map.put(6, this.f8904h);
        map.put(7, this.f8905i);
        map.put(8, this.f8906j);
        map.put(9, this.f8907k);
        map.put(10, this.f8908l);
        return map;
    }
}
