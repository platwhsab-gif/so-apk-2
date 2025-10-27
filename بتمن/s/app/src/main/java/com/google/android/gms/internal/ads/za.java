package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
final class za<K> implements Iterator<Map.Entry<K, Object>> {

    /* renamed from: g, reason: collision with root package name */
    private Iterator<Map.Entry<K, Object>> f7402g;

    public za(Iterator<Map.Entry<K, Object>> it) {
        this.f7402g = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f7402g.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        Map.Entry<K, Object> next = this.f7402g.next();
        return next.getValue() instanceof zzbbx ? new ya(next) : next;
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f7402g.remove();
    }
}
