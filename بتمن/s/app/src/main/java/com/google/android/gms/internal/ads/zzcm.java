package com.google.android.gms.internal.ads;

import java.util.HashMap;

/* loaded from: classes.dex */
public final class zzcm extends zzbh<Integer, Long> {

    /* renamed from: b, reason: collision with root package name */
    public long f8864b;

    /* renamed from: c, reason: collision with root package name */
    public long f8865c;

    public zzcm() {
        this.f8864b = -1L;
        this.f8865c = -1L;
    }

    public zzcm(String str) {
        this();
        a(str);
    }

    @Override // com.google.android.gms.internal.ads.zzbh
    protected final void a(String str) {
        HashMap mapB = zzbh.b(str);
        if (mapB != null) {
            this.f8864b = ((Long) mapB.get(0)).longValue();
            this.f8865c = ((Long) mapB.get(1)).longValue();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbh
    protected final HashMap<Integer, Long> c() {
        HashMap<Integer, Long> map = new HashMap<>();
        map.put(0, Long.valueOf(this.f8864b));
        map.put(1, Long.valueOf(this.f8865c));
        return map;
    }
}
