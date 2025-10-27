package com.google.android.gms.internal.ads;

import java.util.HashMap;

/* loaded from: classes.dex */
public final class zzcy extends zzbh<Integer, Long> {

    /* renamed from: b, reason: collision with root package name */
    public Long f8869b;

    /* renamed from: c, reason: collision with root package name */
    public Long f8870c;

    public zzcy() {
    }

    public zzcy(String str) {
        a(str);
    }

    @Override // com.google.android.gms.internal.ads.zzbh
    protected final void a(String str) {
        HashMap mapB = zzbh.b(str);
        if (mapB != null) {
            this.f8869b = (Long) mapB.get(0);
            this.f8870c = (Long) mapB.get(1);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbh
    protected final HashMap<Integer, Long> c() {
        HashMap<Integer, Long> map = new HashMap<>();
        map.put(0, this.f8869b);
        map.put(1, this.f8870c);
        return map;
    }
}
