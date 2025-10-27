package com.google.common.collect;

import java.io.Serializable;

/* loaded from: classes.dex */
final class n0<T> extends h0<T> implements Serializable {

    /* renamed from: g, reason: collision with root package name */
    final h0<? super T> f10447g;

    n0(h0<? super T> h0Var) {
        this.f10447g = (h0) s2.j.i(h0Var);
    }

    @Override // com.google.common.collect.h0, java.util.Comparator
    public int compare(T t8, T t9) {
        return this.f10447g.compare(t9, t8);
    }

    @Override // com.google.common.collect.h0
    public <S extends T> h0<S> d() {
        return this.f10447g;
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n0) {
            return this.f10447g.equals(((n0) obj).f10447g);
        }
        return false;
    }

    public int hashCode() {
        return -this.f10447g.hashCode();
    }

    public String toString() {
        String strValueOf = String.valueOf(this.f10447g);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 10);
        sb.append(strValueOf);
        sb.append(".reverse()");
        return sb.toString();
    }
}
