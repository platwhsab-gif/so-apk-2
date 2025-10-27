package com.google.android.gms.internal.ads;

import java.util.HashMap;

/* loaded from: classes.dex */
public final class zzcx extends zzbh<Integer, Object> {

    /* renamed from: b, reason: collision with root package name */
    public Long f8866b;

    /* renamed from: c, reason: collision with root package name */
    public Boolean f8867c;

    /* renamed from: d, reason: collision with root package name */
    public Boolean f8868d;

    public zzcx() {
    }

    public zzcx(String str) {
        a(str);
    }

    @Override // com.google.android.gms.internal.ads.zzbh
    protected final void a(String str) {
        HashMap mapB = zzbh.b(str);
        if (mapB != null) {
            this.f8866b = (Long) mapB.get(0);
            this.f8867c = (Boolean) mapB.get(1);
            this.f8868d = (Boolean) mapB.get(2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbh
    protected final HashMap<Integer, Object> c() {
        HashMap<Integer, Object> map = new HashMap<>();
        map.put(0, this.f8866b);
        map.put(1, this.f8867c);
        map.put(2, this.f8868d);
        return map;
    }
}
