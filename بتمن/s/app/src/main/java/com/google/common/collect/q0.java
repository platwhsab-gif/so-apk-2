package com.google.common.collect;

/* loaded from: classes.dex */
final class q0<E> extends s<E> {

    /* renamed from: i, reason: collision with root package name */
    final transient E f10463i;

    q0(E e8) {
        this.f10463i = (E) s2.j.i(e8);
    }

    @Override // com.google.common.collect.s, com.google.common.collect.o
    public q<E> a() {
        return q.s(this.f10463i);
    }

    @Override // com.google.common.collect.o
    int b(Object[] objArr, int i8) {
        objArr[i8] = this.f10463i;
        return i8 + 1;
    }

    @Override // com.google.common.collect.o, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.f10463i.equals(obj);
    }

    @Override // com.google.common.collect.o
    boolean g() {
        return false;
    }

    @Override // com.google.common.collect.s, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f10463i.hashCode();
    }

    @Override // com.google.common.collect.s, com.google.common.collect.o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: i */
    public s0<E> iterator() {
        return u.p(this.f10463i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        String string = this.f10463i.toString();
        StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 2);
        sb.append('[');
        sb.append(string);
        sb.append(']');
        return sb.toString();
    }
}
