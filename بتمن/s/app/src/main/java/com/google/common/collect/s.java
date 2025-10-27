package com.google.common.collect;

import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import java.util.SortedSet;

/* loaded from: classes.dex */
public abstract class s<E> extends o<E> implements Set<E> {

    /* renamed from: h, reason: collision with root package name */
    private transient q<E> f10473h;

    s() {
    }

    static int j(int i8) {
        int iMax = Math.max(i8, 2);
        if (iMax >= 751619276) {
            s2.j.e(iMax < 1073741824, "collection too large");
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (true) {
            double d8 = iHighestOneBit;
            Double.isNaN(d8);
            if (d8 * 0.7d >= iMax) {
                return iHighestOneBit;
            }
            iHighestOneBit <<= 1;
        }
    }

    private static <E> s<E> k(int i8, Object... objArr) {
        if (i8 == 0) {
            return p();
        }
        if (i8 == 1) {
            Object obj = objArr[0];
            obj.getClass();
            return q(obj);
        }
        int iJ = j(i8);
        Object[] objArr2 = new Object[iJ];
        int i9 = iJ - 1;
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < i8; i12++) {
            Object objA = g0.a(objArr[i12], i12);
            int iHashCode = objA.hashCode();
            int iA = n.a(iHashCode);
            while (true) {
                int i13 = iA & i9;
                Object obj2 = objArr2[i13];
                if (obj2 == null) {
                    objArr[i11] = objA;
                    objArr2[i13] = objA;
                    i10 += iHashCode;
                    i11++;
                    break;
                }
                if (obj2.equals(objA)) {
                    break;
                }
                iA++;
            }
        }
        Arrays.fill(objArr, i11, i8, (Object) null);
        if (i11 == 1) {
            Object obj3 = objArr[0];
            obj3.getClass();
            return new q0(obj3);
        }
        if (j(i11) < iJ / 2) {
            return k(i11, objArr);
        }
        if (t(i11, objArr.length)) {
            objArr = Arrays.copyOf(objArr, i11);
        }
        return new l0(objArr, i10, objArr2, i9, i11);
    }

    public static <E> s<E> l(Collection<? extends E> collection) {
        if ((collection instanceof s) && !(collection instanceof SortedSet)) {
            s<E> sVar = (s) collection;
            if (!sVar.g()) {
                return sVar;
            }
        }
        Object[] array = collection.toArray();
        return k(array.length, array);
    }

    public static <E> s<E> m(E[] eArr) {
        int length = eArr.length;
        return length != 0 ? length != 1 ? k(eArr.length, (Object[]) eArr.clone()) : q(eArr[0]) : p();
    }

    public static <E> s<E> p() {
        return l0.f10440o;
    }

    public static <E> s<E> q(E e8) {
        return new q0(e8);
    }

    public static <E> s<E> r(E e8, E e9) {
        return k(2, e8, e9);
    }

    public static <E> s<E> s(E e8, E e9, E e10) {
        return k(3, e8, e9, e10);
    }

    private static boolean t(int i8, int i9) {
        return i8 < (i9 >> 1) + (i9 >> 2);
    }

    @Override // com.google.common.collect.o
    public q<E> a() {
        q<E> qVar = this.f10473h;
        if (qVar != null) {
            return qVar;
        }
        q<E> qVarN = n();
        this.f10473h = qVarN;
        return qVarN;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof s) && o() && ((s) obj).o() && hashCode() != obj.hashCode()) {
            return false;
        }
        return p0.a(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return p0.d(this);
    }

    @Override // com.google.common.collect.o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public abstract s0<E> iterator();

    q<E> n() {
        return q.j(toArray());
    }

    boolean o() {
        return false;
    }
}
