package com.google.common.collect;

import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class t {
    public static <T> boolean a(Iterable<T> iterable, s2.k<? super T> kVar) {
        return u.b(iterable.iterator(), kVar);
    }

    public static <T> T b(Iterable<? extends T> iterable, T t8) {
        return (T) u.k(iterable.iterator(), t8);
    }

    public static <T> T c(Iterable<T> iterable) {
        if (!(iterable instanceof List)) {
            return (T) u.i(iterable.iterator());
        }
        List list = (List) iterable;
        if (list.isEmpty()) {
            throw new NoSuchElementException();
        }
        return (T) e(list);
    }

    public static <T> T d(Iterable<? extends T> iterable, T t8) {
        if (iterable instanceof Collection) {
            if (((Collection) iterable).isEmpty()) {
                return t8;
            }
            if (iterable instanceof List) {
                return (T) e(w.a(iterable));
            }
        }
        return (T) u.j(iterable.iterator(), t8);
    }

    private static <T> T e(List<T> list) {
        return list.get(list.size() - 1);
    }

    public static <T> boolean f(Iterable<T> iterable, s2.k<? super T> kVar) {
        return ((iterable instanceof RandomAccess) && (iterable instanceof List)) ? g((List) iterable, (s2.k) s2.j.i(kVar)) : u.o(iterable.iterator(), kVar);
    }

    private static <T> boolean g(List<T> list, s2.k<? super T> kVar) {
        int i8 = 0;
        int i9 = 0;
        while (i8 < list.size()) {
            T t8 = list.get(i8);
            if (!kVar.apply(t8)) {
                if (i8 > i9) {
                    try {
                        list.set(i9, t8);
                    } catch (IllegalArgumentException unused) {
                        h(list, kVar, i9, i8);
                        return true;
                    } catch (UnsupportedOperationException unused2) {
                        h(list, kVar, i9, i8);
                        return true;
                    }
                }
                i9++;
            }
            i8++;
        }
        list.subList(i9, list.size()).clear();
        return i8 != i9;
    }

    private static <T> void h(List<T> list, s2.k<? super T> kVar, int i8, int i9) {
        for (int size = list.size() - 1; size > i9; size--) {
            if (kVar.apply(list.get(size))) {
                list.remove(size);
            }
        }
        for (int i10 = i9 - 1; i10 >= i8; i10--) {
            list.remove(i10);
        }
    }
}
