package com.google.common.collect;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
abstract class c<K, V> extends d<K, V> implements v<K, V> {
    protected c(Map<K, Collection<V>> map) {
        super(map);
    }

    @Override // com.google.common.collect.f, com.google.common.collect.z
    public Map<K, Collection<V>> a() {
        return super.a();
    }

    @Override // com.google.common.collect.f
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.d, com.google.common.collect.z
    public boolean put(K k8, V v8) {
        return super.put(k8, v8);
    }

    @Override // com.google.common.collect.d
    <E> Collection<E> u(Collection<E> collection) {
        return Collections.unmodifiableList((List) collection);
    }

    @Override // com.google.common.collect.d
    Collection<V> v(K k8, Collection<V> collection) {
        return w(k8, (List) collection, null);
    }
}
