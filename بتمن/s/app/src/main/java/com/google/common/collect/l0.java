package com.google.common.collect;

/* loaded from: classes.dex */
final class l0<E> extends s<E> {

    /* renamed from: n, reason: collision with root package name */
    private static final Object[] f10439n;

    /* renamed from: o, reason: collision with root package name */
    static final l0<Object> f10440o;

    /* renamed from: i, reason: collision with root package name */
    final transient Object[] f10441i;

    /* renamed from: j, reason: collision with root package name */
    private final transient int f10442j;

    /* renamed from: k, reason: collision with root package name */
    final transient Object[] f10443k;

    /* renamed from: l, reason: collision with root package name */
    private final transient int f10444l;

    /* renamed from: m, reason: collision with root package name */
    private final transient int f10445m;

    static {
        Object[] objArr = new Object[0];
        f10439n = objArr;
        f10440o = new l0<>(objArr, 0, objArr, 0, 0);
    }

    l0(Object[] objArr, int i8, Object[] objArr2, int i9, int i10) {
        this.f10441i = objArr;
        this.f10442j = i8;
        this.f10443k = objArr2;
        this.f10444l = i9;
        this.f10445m = i10;
    }

    @Override // com.google.common.collect.o
    int b(Object[] objArr, int i8) {
        System.arraycopy(this.f10441i, 0, objArr, i8, this.f10445m);
        return i8 + this.f10445m;
    }

    @Override // com.google.common.collect.o
    Object[] c() {
        return this.f10441i;
    }

    @Override // com.google.common.collect.o, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        Object[] objArr = this.f10443k;
        if (obj == null || objArr.length == 0) {
            return false;
        }
        int iB = n.b(obj);
        while (true) {
            int i8 = iB & this.f10444l;
            Object obj2 = objArr[i8];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            iB = i8 + 1;
        }
    }

    @Override // com.google.common.collect.o
    int d() {
        return this.f10445m;
    }

    @Override // com.google.common.collect.o
    int e() {
        return 0;
    }

    @Override // com.google.common.collect.o
    boolean g() {
        return false;
    }

    @Override // com.google.common.collect.s, java.util.Collection, java.util.Set
    public int hashCode() {
        return this.f10442j;
    }

    @Override // com.google.common.collect.s, com.google.common.collect.o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: i */
    public s0<E> iterator() {
        return a().iterator();
    }

    @Override // com.google.common.collect.s
    q<E> n() {
        return q.k(this.f10441i, this.f10445m);
    }

    @Override // com.google.common.collect.s
    boolean o() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f10445m;
    }
}
