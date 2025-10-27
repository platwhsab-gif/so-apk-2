package com.google.android.gms.internal.ads;

import java.util.HashMap;

/* loaded from: classes.dex */
public final class zzbj extends zzbh<Integer, Object> {

    /* renamed from: b, reason: collision with root package name */
    public String f8712b;

    /* renamed from: c, reason: collision with root package name */
    public long f8713c;

    /* renamed from: d, reason: collision with root package name */
    public String f8714d;

    /* renamed from: e, reason: collision with root package name */
    public String f8715e;

    /* renamed from: f, reason: collision with root package name */
    public String f8716f;

    public zzbj() {
        this.f8712b = "E";
        this.f8713c = -1L;
        this.f8714d = "E";
        this.f8715e = "E";
        this.f8716f = "E";
    }

    public zzbj(String str) {
        this();
        a(str);
    }

    @Override // com.google.android.gms.internal.ads.zzbh
    protected final void a(String str) {
        HashMap mapB = zzbh.b(str);
        if (mapB != null) {
            this.f8712b = mapB.get(0) == null ? "E" : (String) mapB.get(0);
            this.f8713c = mapB.get(1) == null ? -1L : ((Long) mapB.get(1)).longValue();
            this.f8714d = mapB.get(2) == null ? "E" : (String) mapB.get(2);
            this.f8715e = mapB.get(3) == null ? "E" : (String) mapB.get(3);
            this.f8716f = mapB.get(4) != null ? (String) mapB.get(4) : "E";
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbh
    protected final HashMap<Integer, Object> c() {
        HashMap<Integer, Object> map = new HashMap<>();
        map.put(0, this.f8712b);
        map.put(4, this.f8716f);
        map.put(3, this.f8715e);
        map.put(2, this.f8714d);
        map.put(1, Long.valueOf(this.f8713c));
        return map;
    }
}
