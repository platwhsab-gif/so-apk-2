package com.google.common.collect;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class o<E> extends AbstractCollection<E> implements Serializable {

    /* renamed from: g, reason: collision with root package name */
    private static final Object[] f10448g = new Object[0];

    static abstract class a<E> extends b<E> {

        /* renamed from: a, reason: collision with root package name */
        Object[] f10449a;

        /* renamed from: b, reason: collision with root package name */
        int f10450b;

        /* renamed from: c, reason: collision with root package name */
        boolean f10451c;

        a(int i8) {
            h.b(i8, "initialCapacity");
            this.f10449a = new Object[i8];
            this.f10450b = 0;
        }

        private void e(int i8) {
            Object[] objArr = this.f10449a;
            if (objArr.length < i8) {
                this.f10449a = Arrays.copyOf(objArr, b.c(objArr.length, i8));
            } else if (!this.f10451c) {
                return;
            } else {
                this.f10449a = (Object[]) objArr.clone();
            }
            this.f10451c = false;
        }

        @Override // com.google.common.collect.o.b
        public b<E> b(Iterable<? extends E> iterable) {
            if (iterable instanceof Collection) {
                Collection collection = (Collection) iterable;
                e(this.f10450b + collection.size());
                if (collection instanceof o) {
                    this.f10450b = ((o) collection).b(this.f10449a, this.f10450b);
                    return this;
                }
            }
            super.b(iterable);
            return this;
        }

        public a<E> d(E e8) {
            s2.j.i(e8);
            e(this.f10450b + 1);
            Object[] objArr = this.f10449a;
            int i8 = this.f10450b;
            this.f10450b = i8 + 1;
            objArr[i8] = e8;
            return this;
        }
    }

    public static abstract class b<E> {
        b() {
        }

        static int c(int i8, int i9) {
            if (i9 < 0) {
                throw new AssertionError("cannot store more than MAX_VALUE elements");
            }
            int iHighestOneBit = i8 + (i8 >> 1) + 1;
            if (iHighestOneBit < i9) {
                iHighestOneBit = Integer.highestOneBit(i9 - 1) << 1;
            }
            if (iHighestOneBit < 0) {
                return Integer.MAX_VALUE;
            }
            return iHighestOneBit;
        }

        public abstract b<E> a(E e8);

        public b<E> b(Iterable<? extends E> iterable) {
            Iterator<? extends E> it = iterable.iterator();
            while (it.hasNext()) {
                a(it.next());
            }
            return this;
        }
    }

    o() {
    }

    public q<E> a() {
        return isEmpty() ? q.r() : q.j(toArray());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean add(E e8) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean addAll(Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    int b(Object[] objArr, int i8) {
        s0<E> it = iterator();
        while (it.hasNext()) {
            objArr[i8] = it.next();
            i8++;
        }
        return i8;
    }

    Object[] c() {
        return null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public abstract boolean contains(Object obj);

    int d() {
        throw new UnsupportedOperationException();
    }

    int e() {
        throw new UnsupportedOperationException();
    }

    abstract boolean g();

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: i */
    public abstract s0<E> iterator();

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return toArray(f10448g);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        s2.j.i(tArr);
        int size = size();
        if (tArr.length < size) {
            Object[] objArrC = c();
            if (objArrC != null) {
                return (T[]) i0.a(objArrC, e(), d(), tArr);
            }
            tArr = (T[]) g0.d(tArr, size);
        } else if (tArr.length > size) {
            tArr[size] = null;
        }
        b(tArr, 0);
        return tArr;
    }
}
