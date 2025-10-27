package com.google.android.gms.internal.ads;

import java.util.Map;

/* loaded from: classes.dex */
final class ya<K> implements Map.Entry<K, Object> {

    /* renamed from: g, reason: collision with root package name */
    private Map.Entry<K, zzbbx> f7378g;

    private ya(Map.Entry<K, zzbbx> entry) {
        this.f7378g = entry;
    }

    public final zzbbx a() {
        return this.f7378g.getValue();
    }

    @Override // java.util.Map.Entry
    public final K getKey() {
        return this.f7378g.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.f7378g.getValue() == null) {
            return null;
        }
        return zzbbx.e();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj instanceof zzbcu) {
            return this.f7378g.getValue().d((zzbcu) obj);
        }
        throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
    }
}
