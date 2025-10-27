package com.google.common.collect;

/* loaded from: classes.dex */
class j0<E> extends q<E> {

    /* renamed from: k, reason: collision with root package name */
    static final q<Object> f10418k = new j0(new Object[0], 0);

    /* renamed from: i, reason: collision with root package name */
    final transient Object[] f10419i;

    /* renamed from: j, reason: collision with root package name */
    private final transient int f10420j;

    j0(Object[] objArr, int i8) {
        this.f10419i = objArr;
        this.f10420j = i8;
    }

    @Override // com.google.common.collect.q, com.google.common.collect.o
    int b(Object[] objArr, int i8) {
        System.arraycopy(this.f10419i, 0, objArr, i8, this.f10420j);
        return i8 + this.f10420j;
    }

    @Override // com.google.common.collect.o
    Object[] c() {
        return this.f10419i;
    }

    @Override // com.google.common.collect.o
    int d() {
        return this.f10420j;
    }

    @Override // com.google.common.collect.o
    int e() {
        return 0;
    }

    @Override // com.google.common.collect.o
    boolean g() {
        return false;
    }

    @Override // java.util.List
    public E get(int i8) {
        s2.j.g(i8, this.f10420j);
        E e8 = (E) this.f10419i[i8];
        e8.getClass();
        return e8;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f10420j;
    }
}
