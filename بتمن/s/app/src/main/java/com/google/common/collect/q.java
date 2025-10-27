package com.google.common.collect;

import com.google.common.collect.o;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public abstract class q<E> extends o<E> implements List<E>, RandomAccess {

    /* renamed from: h, reason: collision with root package name */
    private static final t0<Object> f10458h = new b(j0.f10418k, 0);

    public static final class a<E> extends o.a<E> {
        public a() {
            this(4);
        }

        a(int i8) {
            super(i8);
        }

        @Override // com.google.common.collect.o.b
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public a<E> a(E e8) {
            super.d(e8);
            return this;
        }

        public a<E> g(Iterable<? extends E> iterable) {
            super.b(iterable);
            return this;
        }

        public q<E> h() {
            this.f10451c = true;
            return q.k(this.f10449a, this.f10450b);
        }
    }

    static class b<E> extends com.google.common.collect.a<E> {

        /* renamed from: i, reason: collision with root package name */
        private final q<E> f10459i;

        b(q<E> qVar, int i8) {
            super(qVar.size(), i8);
            this.f10459i = qVar;
        }

        @Override // com.google.common.collect.a
        protected E a(int i8) {
            return this.f10459i.get(i8);
        }
    }

    class c extends q<E> {

        /* renamed from: i, reason: collision with root package name */
        final transient int f10460i;

        /* renamed from: j, reason: collision with root package name */
        final transient int f10461j;

        c(int i8, int i9) {
            this.f10460i = i8;
            this.f10461j = i9;
        }

        @Override // com.google.common.collect.o
        Object[] c() {
            return q.this.c();
        }

        @Override // com.google.common.collect.o
        int d() {
            return q.this.e() + this.f10460i + this.f10461j;
        }

        @Override // com.google.common.collect.o
        int e() {
            return q.this.e() + this.f10460i;
        }

        @Override // com.google.common.collect.o
        boolean g() {
            return true;
        }

        @Override // java.util.List
        public E get(int i8) {
            s2.j.g(i8, this.f10461j);
            return q.this.get(i8 + this.f10460i);
        }

        @Override // com.google.common.collect.q, com.google.common.collect.o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // com.google.common.collect.q, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // com.google.common.collect.q, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int i8) {
            return super.listIterator(i8);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f10461j;
        }

        @Override // com.google.common.collect.q, java.util.List
        /* renamed from: w, reason: merged with bridge method [inline-methods] */
        public q<E> subList(int i8, int i9) {
            s2.j.m(i8, i9, this.f10461j);
            q qVar = q.this;
            int i10 = this.f10460i;
            return qVar.subList(i8 + i10, i9 + i10);
        }
    }

    q() {
    }

    static <E> q<E> j(Object[] objArr) {
        return k(objArr, objArr.length);
    }

    static <E> q<E> k(Object[] objArr, int i8) {
        return i8 == 0 ? r() : new j0(objArr, i8);
    }

    public static <E> a<E> l() {
        return new a<>();
    }

    private static <E> q<E> m(Object... objArr) {
        return j(g0.b(objArr));
    }

    public static <E> q<E> n(Collection<? extends E> collection) {
        if (!(collection instanceof o)) {
            return m(collection.toArray());
        }
        q<E> qVarA = ((o) collection).a();
        return qVarA.g() ? j(qVarA.toArray()) : qVarA;
    }

    public static <E> q<E> o(E[] eArr) {
        return eArr.length == 0 ? r() : m((Object[]) eArr.clone());
    }

    public static <E> q<E> r() {
        return (q<E>) j0.f10418k;
    }

    public static <E> q<E> s(E e8) {
        return m(e8);
    }

    public static <E> q<E> t(E e8, E e9) {
        return m(e8, e9);
    }

    public static <E> q<E> v(E e8, E e9, E e10, E e11, E e12) {
        return m(e8, e9, e10, e11, e12);
    }

    @Override // com.google.common.collect.o
    @Deprecated
    public final q<E> a() {
        return this;
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int i8, E e8) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final boolean addAll(int i8, Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.o
    int b(Object[] objArr, int i8) {
        int size = size();
        for (int i9 = 0; i9 < size; i9++) {
            objArr[i8 + i9] = get(i9);
        }
        return i8 + size;
    }

    @Override // com.google.common.collect.o, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        return w.c(this, obj);
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        int size = size();
        int iHashCode = 1;
        for (int i8 = 0; i8 < size; i8++) {
            iHashCode = (((iHashCode * 31) + get(i8).hashCode()) ^ (-1)) ^ (-1);
        }
        return iHashCode;
    }

    @Override // com.google.common.collect.o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: i */
    public s0<E> iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return w.d(this, obj);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return w.f(this, obj);
    }

    @Override // java.util.List
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public t0<E> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public t0<E> listIterator(int i8) {
        s2.j.k(i8, size());
        return isEmpty() ? (t0<E>) f10458h : new b(this, i8);
    }

    @Override // java.util.List
    @Deprecated
    public final E remove(int i8) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final E set(int i8, E e8) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    /* renamed from: w */
    public q<E> subList(int i8, int i9) {
        s2.j.m(i8, i9, size());
        int i10 = i9 - i8;
        return i10 == size() ? this : i10 == 0 ? r() : x(i8, i9);
    }

    q<E> x(int i8, int i9) {
        return new c(i8, i9 - i8);
    }
}
