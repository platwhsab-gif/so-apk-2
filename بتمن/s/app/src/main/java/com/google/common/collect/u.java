package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class u {

    /* JADX INFO: Add missing generic type declarations: [T] */
    class a<T> extends com.google.common.collect.b<T> {

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ Iterator f10474i;

        /* renamed from: j, reason: collision with root package name */
        final /* synthetic */ s2.k f10475j;

        a(Iterator it, s2.k kVar) {
            this.f10474i = it;
            this.f10475j = kVar;
        }

        @Override // com.google.common.collect.b
        protected T a() {
            while (this.f10474i.hasNext()) {
                T t8 = (T) this.f10474i.next();
                if (this.f10475j.apply(t8)) {
                    return t8;
                }
            }
            return b();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class b<T> extends s0<T> {

        /* renamed from: g, reason: collision with root package name */
        boolean f10476g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ Object f10477h;

        b(Object obj) {
            this.f10477h = obj;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.f10476g;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.f10476g) {
                throw new NoSuchElementException();
            }
            this.f10476g = true;
            return (T) this.f10477h;
        }
    }

    private enum c implements Iterator<Object> {
        INSTANCE;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            h.c(false);
        }
    }

    public static <T> boolean a(Collection<T> collection, Iterator<? extends T> it) {
        s2.j.i(collection);
        s2.j.i(it);
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= collection.add(it.next());
        }
        return zAdd;
    }

    public static <T> boolean b(Iterator<T> it, s2.k<? super T> kVar) {
        return l(it, kVar) != -1;
    }

    static void c(Iterator<?> it) {
        s2.j.i(it);
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
    }

    public static boolean d(Iterator<?> it, Object obj) {
        if (obj == null) {
            while (it.hasNext()) {
                if (it.next() == null) {
                    return true;
                }
            }
            return false;
        }
        while (it.hasNext()) {
            if (obj.equals(it.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean e(Iterator<?> it, Iterator<?> it2) {
        while (it.hasNext()) {
            if (!it2.hasNext() || !s2.i.a(it.next(), it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }

    static <T> Iterator<T> f() {
        return c.INSTANCE;
    }

    public static <T> s0<T> g(Iterator<T> it, s2.k<? super T> kVar) {
        s2.j.i(it);
        s2.j.i(kVar);
        return new a(it, kVar);
    }

    public static <T> T h(Iterator<T> it, s2.k<? super T> kVar) {
        s2.j.i(it);
        s2.j.i(kVar);
        while (it.hasNext()) {
            T next = it.next();
            if (kVar.apply(next)) {
                return next;
            }
        }
        throw new NoSuchElementException();
    }

    public static <T> T i(Iterator<T> it) {
        T next;
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    public static <T> T j(Iterator<? extends T> it, T t8) {
        return it.hasNext() ? (T) i(it) : t8;
    }

    public static <T> T k(Iterator<? extends T> it, T t8) {
        return it.hasNext() ? it.next() : t8;
    }

    public static <T> int l(Iterator<T> it, s2.k<? super T> kVar) {
        s2.j.j(kVar, "predicate");
        int i8 = 0;
        while (it.hasNext()) {
            if (kVar.apply(it.next())) {
                return i8;
            }
            i8++;
        }
        return -1;
    }

    static <T> T m(Iterator<T> it) {
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        it.remove();
        return next;
    }

    public static boolean n(Iterator<?> it, Collection<?> collection) {
        s2.j.i(collection);
        boolean z8 = false;
        while (it.hasNext()) {
            if (collection.contains(it.next())) {
                it.remove();
                z8 = true;
            }
        }
        return z8;
    }

    public static <T> boolean o(Iterator<T> it, s2.k<? super T> kVar) {
        s2.j.i(kVar);
        boolean z8 = false;
        while (it.hasNext()) {
            if (kVar.apply(it.next())) {
                it.remove();
                z8 = true;
            }
        }
        return z8;
    }

    public static <T> s0<T> p(T t8) {
        return new b(t8);
    }
}
