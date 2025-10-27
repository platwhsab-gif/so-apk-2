package com.google.common.collect;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
abstract class f<K, V> implements z<K, V> {

    /* renamed from: g, reason: collision with root package name */
    private transient Set<K> f10409g;

    /* renamed from: h, reason: collision with root package name */
    private transient Collection<V> f10410h;

    /* renamed from: i, reason: collision with root package name */
    private transient Map<K, Collection<V>> f10411i;

    class a extends AbstractCollection<V> {
        a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            f.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return f.this.b(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return f.this.g();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return f.this.size();
        }
    }

    f() {
    }

    @Override // com.google.common.collect.z
    public Map<K, Collection<V>> a() {
        Map<K, Collection<V>> map = this.f10411i;
        if (map != null) {
            return map;
        }
        Map<K, Collection<V>> mapC = c();
        this.f10411i = mapC;
        return mapC;
    }

    public boolean b(Object obj) {
        Iterator<Collection<V>> it = a().values().iterator();
        while (it.hasNext()) {
            if (it.next().contains(obj)) {
                return true;
            }
        }
        return false;
    }

    abstract Map<K, Collection<V>> c();

    abstract Set<K> d();

    abstract Collection<V> e();

    public boolean equals(Object obj) {
        return c0.a(this, obj);
    }

    public Set<K> f() {
        Set<K> set = this.f10409g;
        if (set != null) {
            return set;
        }
        Set<K> setD = d();
        this.f10409g = setD;
        return setD;
    }

    abstract Iterator<V> g();

    public int hashCode() {
        return a().hashCode();
    }

    public String toString() {
        return a().toString();
    }

    @Override // com.google.common.collect.z
    public Collection<V> values() {
        Collection<V> collection = this.f10410h;
        if (collection != null) {
            return collection;
        }
        Collection<V> collectionE = e();
        this.f10410h = collectionE;
        return collectionE;
    }
}
