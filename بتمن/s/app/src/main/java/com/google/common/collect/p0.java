package com.google.common.collect;

import com.google.common.collect.i;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;

/* loaded from: classes.dex */
public final class p0 {

    /* JADX INFO: Add missing generic type declarations: [E] */
    class a<E> extends e<E> {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ Set f10454g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ Set f10455h;

        /* renamed from: com.google.common.collect.p0$a$a, reason: collision with other inner class name */
        class C0081a extends com.google.common.collect.b<E> {

            /* renamed from: i, reason: collision with root package name */
            final Iterator<E> f10456i;

            C0081a() {
                this.f10456i = a.this.f10454g.iterator();
            }

            @Override // com.google.common.collect.b
            protected E a() {
                while (this.f10456i.hasNext()) {
                    E next = this.f10456i.next();
                    if (a.this.f10455h.contains(next)) {
                        return next;
                    }
                }
                return b();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Set set, Set set2) {
            super(null);
            this.f10454g = set;
            this.f10455h = set2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public s0<E> iterator() {
            return new C0081a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f10454g.contains(obj) && this.f10455h.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> collection) {
            return this.f10454g.containsAll(collection) && this.f10455h.containsAll(collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return Collections.disjoint(this.f10455h, this.f10454g);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            Iterator<E> it = this.f10454g.iterator();
            int i8 = 0;
            while (it.hasNext()) {
                if (this.f10455h.contains(it.next())) {
                    i8++;
                }
            }
            return i8;
        }
    }

    private static class b<E> extends i.a<E> implements Set<E> {
        b(Set<E> set, s2.k<? super E> kVar) {
            super(set, kVar);
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return p0.a(this, obj);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return p0.d(this);
        }
    }

    private static class c<E> extends b<E> implements SortedSet<E> {
        c(SortedSet<E> sortedSet, s2.k<? super E> kVar) {
            super(sortedSet, kVar);
        }

        @Override // java.util.SortedSet
        public Comparator<? super E> comparator() {
            return ((SortedSet) this.f10415g).comparator();
        }

        @Override // java.util.SortedSet
        public E first() {
            return (E) u.h(this.f10415g.iterator(), this.f10416h);
        }

        @Override // java.util.SortedSet
        public SortedSet<E> headSet(E e8) {
            return new c(((SortedSet) this.f10415g).headSet(e8), this.f10416h);
        }

        @Override // java.util.SortedSet
        public E last() {
            SortedSet sortedSetHeadSet = (SortedSet) this.f10415g;
            while (true) {
                E e8 = (Object) sortedSetHeadSet.last();
                if (this.f10416h.apply(e8)) {
                    return e8;
                }
                sortedSetHeadSet = sortedSetHeadSet.headSet(e8);
            }
        }

        @Override // java.util.SortedSet
        public SortedSet<E> subSet(E e8, E e9) {
            return new c(((SortedSet) this.f10415g).subSet(e8, e9), this.f10416h);
        }

        @Override // java.util.SortedSet
        public SortedSet<E> tailSet(E e8) {
            return new c(((SortedSet) this.f10415g).tailSet(e8), this.f10416h);
        }
    }

    static abstract class d<E> extends AbstractSet<E> {
        d() {
        }

        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> collection) {
            return p0.i(this, collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> collection) {
            return super.retainAll((Collection) s2.j.i(collection));
        }
    }

    public static abstract class e<E> extends AbstractSet<E> {
        private e() {
        }

        /* synthetic */ e(o0 o0Var) {
            this();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean add(E e8) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean addAll(Collection<? extends E> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean removeAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean retainAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }
    }

    static boolean a(Set<?> set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                }
                return false;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public static <E> Set<E> b(Set<E> set, s2.k<? super E> kVar) {
        if (set instanceof SortedSet) {
            return c((SortedSet) set, kVar);
        }
        if (!(set instanceof b)) {
            return new b((Set) s2.j.i(set), (s2.k) s2.j.i(kVar));
        }
        b bVar = (b) set;
        return new b((Set) bVar.f10415g, s2.l.b(bVar.f10416h, kVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <E> SortedSet<E> c(SortedSet<E> sortedSet, s2.k<? super E> kVar) {
        if (!(sortedSet instanceof b)) {
            return new c((SortedSet) s2.j.i(sortedSet), (s2.k) s2.j.i(kVar));
        }
        b bVar = (b) sortedSet;
        return new c((SortedSet) bVar.f10415g, s2.l.b(bVar.f10416h, kVar));
    }

    static int d(Set<?> set) {
        Iterator<?> it = set.iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object next = it.next();
            iHashCode = ((iHashCode + (next != null ? next.hashCode() : 0)) ^ (-1)) ^ (-1);
        }
        return iHashCode;
    }

    public static <E> e<E> e(Set<E> set, Set<?> set2) {
        s2.j.j(set, "set1");
        s2.j.j(set2, "set2");
        return new a(set, set2);
    }

    public static <E> HashSet<E> f() {
        return new HashSet<>();
    }

    public static <E> HashSet<E> g(int i8) {
        return new HashSet<>(y.a(i8));
    }

    public static <E> Set<E> h() {
        return Collections.newSetFromMap(y.e());
    }

    static boolean i(Set<?> set, Collection<?> collection) {
        s2.j.i(collection);
        if (collection instanceof d0) {
            collection = ((d0) collection).h();
        }
        return (!(collection instanceof Set) || collection.size() <= set.size()) ? j(set, collection.iterator()) : u.n(set.iterator(), collection);
    }

    static boolean j(Set<?> set, Iterator<?> it) {
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= set.remove(it.next());
        }
        return zRemove;
    }
}
