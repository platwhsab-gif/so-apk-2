package com.google.common.collect;

import java.io.Serializable;

/* loaded from: classes.dex */
final class e0 extends h0<Comparable<?>> implements Serializable {

    /* renamed from: g, reason: collision with root package name */
    static final e0 f10408g = new e0();

    private e0() {
    }

    @Override // com.google.common.collect.h0
    public <S extends Comparable<?>> h0<S> d() {
        return m0.f10446g;
    }

    @Override // com.google.common.collect.h0, java.util.Comparator
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public int compare(Comparable<?> comparable, Comparable<?> comparable2) {
        s2.j.i(comparable);
        s2.j.i(comparable2);
        return comparable.compareTo(comparable2);
    }

    public String toString() {
        return "Ordering.natural()";
    }
}
