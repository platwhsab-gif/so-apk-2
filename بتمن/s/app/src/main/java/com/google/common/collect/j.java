package com.google.common.collect;

import java.io.Serializable;
import java.util.Comparator;

/* loaded from: classes.dex */
final class j<T> extends h0<T> implements Serializable {

    /* renamed from: g, reason: collision with root package name */
    final Comparator<T> f10417g;

    j(Comparator<T> comparator) {
        this.f10417g = (Comparator) s2.j.i(comparator);
    }

    @Override // com.google.common.collect.h0, java.util.Comparator
    public int compare(T t8, T t9) {
        return this.f10417g.compare(t8, t9);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j) {
            return this.f10417g.equals(((j) obj).f10417g);
        }
        return false;
    }

    public int hashCode() {
        return this.f10417g.hashCode();
    }

    public String toString() {
        return this.f10417g.toString();
    }
}
