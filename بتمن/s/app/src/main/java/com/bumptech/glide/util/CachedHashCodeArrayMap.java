package com.bumptech.glide.util;

import m.a;
import m.g;

/* loaded from: classes.dex */
public final class CachedHashCodeArrayMap<K, V> extends a<K, V> {

    /* renamed from: o, reason: collision with root package name */
    private int f4251o;

    @Override // m.g, java.util.Map
    public void clear() {
        this.f4251o = 0;
        super.clear();
    }

    @Override // m.g, java.util.Map
    public int hashCode() {
        if (this.f4251o == 0) {
            this.f4251o = super.hashCode();
        }
        return this.f4251o;
    }

    @Override // m.g
    public void j(g<? extends K, ? extends V> gVar) {
        this.f4251o = 0;
        super.j(gVar);
    }

    @Override // m.g
    public V k(int i8) {
        this.f4251o = 0;
        return (V) super.k(i8);
    }

    @Override // m.g
    public V l(int i8, V v8) {
        this.f4251o = 0;
        return (V) super.l(i8, v8);
    }

    @Override // m.g, java.util.Map
    public V put(K k8, V v8) {
        this.f4251o = 0;
        return (V) super.put(k8, v8);
    }
}
