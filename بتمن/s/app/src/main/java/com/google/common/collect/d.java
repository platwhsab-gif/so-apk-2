package com.google.common.collect;

import com.google.common.collect.f;
import com.google.common.collect.y;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* loaded from: classes.dex */
abstract class d<K, V> extends com.google.common.collect.f<K, V> implements Serializable {

    /* renamed from: j, reason: collision with root package name */
    private transient Map<K, Collection<V>> f10376j;

    /* renamed from: k, reason: collision with root package name */
    private transient int f10377k;

    class a extends d<K, V>.c<V> {
        a(d dVar) {
            super();
        }

        @Override // com.google.common.collect.d.c
        V a(K k8, V v8) {
            return v8;
        }
    }

    private class b extends y.f<K, Collection<V>> {

        /* renamed from: i, reason: collision with root package name */
        final transient Map<K, Collection<V>> f10378i;

        class a extends y.c<K, Collection<V>> {
            a() {
            }

            @Override // com.google.common.collect.y.c
            Map<K, Collection<V>> a() {
                return b.this;
            }

            @Override // com.google.common.collect.y.c, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                return com.google.common.collect.i.c(b.this.f10378i.entrySet(), obj);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, Collection<V>>> iterator() {
                return b.this.new C0078b();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!contains(obj)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                d.this.t(entry.getKey());
                return true;
            }
        }

        /* renamed from: com.google.common.collect.d$b$b, reason: collision with other inner class name */
        class C0078b implements Iterator<Map.Entry<K, Collection<V>>> {

            /* renamed from: g, reason: collision with root package name */
            final Iterator<Map.Entry<K, Collection<V>>> f10381g;

            /* renamed from: h, reason: collision with root package name */
            Collection<V> f10382h;

            C0078b() {
                this.f10381g = b.this.f10378i.entrySet().iterator();
            }

            @Override // java.util.Iterator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, Collection<V>> next() {
                Map.Entry<K, Collection<V>> next = this.f10381g.next();
                this.f10382h = next.getValue();
                return b.this.e(next);
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f10381g.hasNext();
            }

            @Override // java.util.Iterator
            public void remove() {
                s2.j.o(this.f10382h != null, "no calls to next() since the last call to remove()");
                this.f10381g.remove();
                d.m(d.this, this.f10382h.size());
                this.f10382h.clear();
                this.f10382h = null;
            }
        }

        b(Map<K, Collection<V>> map) {
            this.f10378i = map;
        }

        @Override // com.google.common.collect.y.f
        protected Set<Map.Entry<K, Collection<V>>> a() {
            return new a();
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Collection<V> get(Object obj) {
            Collection<V> collection = (Collection) y.g(this.f10378i, obj);
            if (collection == null) {
                return null;
            }
            return d.this.v(obj, collection);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            if (this.f10378i == d.this.f10376j) {
                d.this.clear();
            } else {
                u.c(new C0078b());
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return y.f(this.f10378i, obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Collection<V> remove(Object obj) {
            Collection<V> collectionRemove = this.f10378i.remove(obj);
            if (collectionRemove == null) {
                return null;
            }
            Collection<V> collectionO = d.this.o();
            collectionO.addAll(collectionRemove);
            d.m(d.this, collectionRemove.size());
            collectionRemove.clear();
            return collectionO;
        }

        Map.Entry<K, Collection<V>> e(Map.Entry<K, Collection<V>> entry) {
            K key = entry.getKey();
            return y.d(key, d.this.v(key, entry.getValue()));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean equals(Object obj) {
            return this == obj || this.f10378i.equals(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int hashCode() {
            return this.f10378i.hashCode();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<K> keySet() {
            return d.this.f();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f10378i.size();
        }

        @Override // java.util.AbstractMap
        public String toString() {
            return this.f10378i.toString();
        }
    }

    private abstract class c<T> implements Iterator<T> {

        /* renamed from: g, reason: collision with root package name */
        final Iterator<Map.Entry<K, Collection<V>>> f10384g;

        /* renamed from: h, reason: collision with root package name */
        K f10385h = null;

        /* renamed from: i, reason: collision with root package name */
        Collection<V> f10386i = null;

        /* renamed from: j, reason: collision with root package name */
        Iterator<V> f10387j = u.f();

        c() {
            this.f10384g = d.this.f10376j.entrySet().iterator();
        }

        abstract T a(K k8, V v8);

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f10384g.hasNext() || this.f10387j.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            if (!this.f10387j.hasNext()) {
                Map.Entry<K, Collection<V>> next = this.f10384g.next();
                this.f10385h = next.getKey();
                Collection<V> value = next.getValue();
                this.f10386i = value;
                this.f10387j = value.iterator();
            }
            return a(f0.a(this.f10385h), this.f10387j.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f10387j.remove();
            Collection<V> collection = this.f10386i;
            collection.getClass();
            if (collection.isEmpty()) {
                this.f10384g.remove();
            }
            d.k(d.this);
        }
    }

    /* renamed from: com.google.common.collect.d$d, reason: collision with other inner class name */
    private class C0079d extends y.d<K, Collection<V>> {

        /* renamed from: com.google.common.collect.d$d$a */
        class a implements Iterator<K> {

            /* renamed from: g, reason: collision with root package name */
            Map.Entry<K, Collection<V>> f10390g;

            /* renamed from: h, reason: collision with root package name */
            final /* synthetic */ Iterator f10391h;

            a(Iterator it) {
                this.f10391h = it;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f10391h.hasNext();
            }

            @Override // java.util.Iterator
            public K next() {
                Map.Entry<K, Collection<V>> entry = (Map.Entry) this.f10391h.next();
                this.f10390g = entry;
                return entry.getKey();
            }

            @Override // java.util.Iterator
            public void remove() {
                s2.j.o(this.f10390g != null, "no calls to next() since the last call to remove()");
                Collection<V> value = this.f10390g.getValue();
                this.f10391h.remove();
                d.m(d.this, value.size());
                value.clear();
                this.f10390g = null;
            }
        }

        C0079d(Map<K, Collection<V>> map) {
            super(map);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            u.c(iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> collection) {
            return a().keySet().containsAll(collection);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return this == obj || a().keySet().equals(obj);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return a().keySet().hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new a(a().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int size;
            Collection<V> collectionRemove = a().remove(obj);
            if (collectionRemove != null) {
                size = collectionRemove.size();
                collectionRemove.clear();
                d.m(d.this, size);
            } else {
                size = 0;
            }
            return size > 0;
        }
    }

    class e extends d<K, V>.h implements NavigableMap<K, Collection<V>> {
        e(NavigableMap<K, Collection<V>> navigableMap) {
            super(navigableMap);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> ceilingEntry(K k8) {
            Map.Entry<K, Collection<V>> entryCeilingEntry = h().ceilingEntry(k8);
            if (entryCeilingEntry == null) {
                return null;
            }
            return e(entryCeilingEntry);
        }

        @Override // java.util.NavigableMap
        public K ceilingKey(K k8) {
            return h().ceilingKey(k8);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> descendingKeySet() {
            return descendingMap().navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> descendingMap() {
            return new e(h().descendingMap());
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> firstEntry() {
            Map.Entry<K, Collection<V>> entryFirstEntry = h().firstEntry();
            if (entryFirstEntry == null) {
                return null;
            }
            return e(entryFirstEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> floorEntry(K k8) {
            Map.Entry<K, Collection<V>> entryFloorEntry = h().floorEntry(k8);
            if (entryFloorEntry == null) {
                return null;
            }
            return e(entryFloorEntry);
        }

        @Override // java.util.NavigableMap
        public K floorKey(K k8) {
            return h().floorKey(k8);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> headMap(K k8, boolean z8) {
            return new e(h().headMap(k8, z8));
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> higherEntry(K k8) {
            Map.Entry<K, Collection<V>> entryHigherEntry = h().higherEntry(k8);
            if (entryHigherEntry == null) {
                return null;
            }
            return e(entryHigherEntry);
        }

        @Override // java.util.NavigableMap
        public K higherKey(K k8) {
            return h().higherKey(k8);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.d.h
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public NavigableSet<K> f() {
            return new f(h());
        }

        @Override // com.google.common.collect.d.h, java.util.SortedMap, java.util.NavigableMap
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> headMap(K k8) {
            return headMap(k8, false);
        }

        @Override // com.google.common.collect.d.h, com.google.common.collect.d.b, java.util.AbstractMap, java.util.Map
        /* renamed from: k, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public NavigableSet<K> keySet() {
            return (NavigableSet) super.keySet();
        }

        Map.Entry<K, Collection<V>> l(Iterator<Map.Entry<K, Collection<V>>> it) {
            if (!it.hasNext()) {
                return null;
            }
            Map.Entry<K, Collection<V>> next = it.next();
            Collection<V> collectionO = d.this.o();
            collectionO.addAll(next.getValue());
            it.remove();
            return y.d(next.getKey(), d.this.u(collectionO));
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> lastEntry() {
            Map.Entry<K, Collection<V>> entryLastEntry = h().lastEntry();
            if (entryLastEntry == null) {
                return null;
            }
            return e(entryLastEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> lowerEntry(K k8) {
            Map.Entry<K, Collection<V>> entryLowerEntry = h().lowerEntry(k8);
            if (entryLowerEntry == null) {
                return null;
            }
            return e(entryLowerEntry);
        }

        @Override // java.util.NavigableMap
        public K lowerKey(K k8) {
            return h().lowerKey(k8);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.d.h
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> h() {
            return (NavigableMap) super.h();
        }

        @Override // com.google.common.collect.d.h, java.util.SortedMap, java.util.NavigableMap
        /* renamed from: n, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> subMap(K k8, K k9) {
            return subMap(k8, true, k9, false);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> navigableKeySet() {
            return g();
        }

        @Override // com.google.common.collect.d.h, java.util.SortedMap, java.util.NavigableMap
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> tailMap(K k8) {
            return tailMap(k8, true);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> pollFirstEntry() {
            return l(entrySet().iterator());
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> pollLastEntry() {
            return l(descendingMap().entrySet().iterator());
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> subMap(K k8, boolean z8, K k9, boolean z9) {
            return new e(h().subMap(k8, z8, k9, z9));
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> tailMap(K k8, boolean z8) {
            return new e(h().tailMap(k8, z8));
        }
    }

    class f extends d<K, V>.i implements NavigableSet<K> {
        f(NavigableMap<K, Collection<V>> navigableMap) {
            super(navigableMap);
        }

        @Override // com.google.common.collect.d.i, java.util.SortedSet, java.util.NavigableSet
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public NavigableSet<K> headSet(K k8) {
            return headSet(k8, false);
        }

        @Override // java.util.NavigableSet
        public K ceiling(K k8) {
            return b().ceilingKey(k8);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.d.i
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> b() {
            return (NavigableMap) super.b();
        }

        @Override // java.util.NavigableSet
        public Iterator<K> descendingIterator() {
            return descendingSet().iterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> descendingSet() {
            return new f(b().descendingMap());
        }

        @Override // com.google.common.collect.d.i, java.util.SortedSet, java.util.NavigableSet
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public NavigableSet<K> subSet(K k8, K k9) {
            return subSet(k8, true, k9, false);
        }

        @Override // java.util.NavigableSet
        public K floor(K k8) {
            return b().floorKey(k8);
        }

        @Override // com.google.common.collect.d.i, java.util.SortedSet, java.util.NavigableSet
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public NavigableSet<K> tailSet(K k8) {
            return tailSet(k8, true);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> headSet(K k8, boolean z8) {
            return new f(b().headMap(k8, z8));
        }

        @Override // java.util.NavigableSet
        public K higher(K k8) {
            return b().higherKey(k8);
        }

        @Override // java.util.NavigableSet
        public K lower(K k8) {
            return b().lowerKey(k8);
        }

        @Override // java.util.NavigableSet
        public K pollFirst() {
            return (K) u.m(iterator());
        }

        @Override // java.util.NavigableSet
        public K pollLast() {
            return (K) u.m(descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> subSet(K k8, boolean z8, K k9, boolean z9) {
            return new f(b().subMap(k8, z8, k9, z9));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> tailSet(K k8, boolean z8) {
            return new f(b().tailMap(k8, z8));
        }
    }

    private class g extends d<K, V>.k implements RandomAccess {
        g(d dVar, K k8, List<V> list, d<K, V>.j jVar) {
            super(k8, list, jVar);
        }
    }

    private class h extends d<K, V>.b implements SortedMap<K, Collection<V>> {

        /* renamed from: k, reason: collision with root package name */
        SortedSet<K> f10395k;

        h(SortedMap<K, Collection<V>> sortedMap) {
            super(sortedMap);
        }

        @Override // java.util.SortedMap
        public Comparator<? super K> comparator() {
            return h().comparator();
        }

        SortedSet<K> f() {
            return new i(h());
        }

        @Override // java.util.SortedMap
        public K firstKey() {
            return h().firstKey();
        }

        @Override // com.google.common.collect.d.b, java.util.AbstractMap, java.util.Map
        /* renamed from: g */
        public SortedSet<K> keySet() {
            SortedSet<K> sortedSet = this.f10395k;
            if (sortedSet != null) {
                return sortedSet;
            }
            SortedSet<K> sortedSetF = f();
            this.f10395k = sortedSetF;
            return sortedSetF;
        }

        SortedMap<K, Collection<V>> h() {
            return (SortedMap) this.f10378i;
        }

        public SortedMap<K, Collection<V>> headMap(K k8) {
            return new h(h().headMap(k8));
        }

        @Override // java.util.SortedMap
        public K lastKey() {
            return h().lastKey();
        }

        public SortedMap<K, Collection<V>> subMap(K k8, K k9) {
            return new h(h().subMap(k8, k9));
        }

        public SortedMap<K, Collection<V>> tailMap(K k8) {
            return new h(h().tailMap(k8));
        }
    }

    private class i extends d<K, V>.C0079d implements SortedSet<K> {
        i(SortedMap<K, Collection<V>> sortedMap) {
            super(sortedMap);
        }

        SortedMap<K, Collection<V>> b() {
            return (SortedMap) super.a();
        }

        @Override // java.util.SortedSet
        public Comparator<? super K> comparator() {
            return b().comparator();
        }

        @Override // java.util.SortedSet
        public K first() {
            return b().firstKey();
        }

        public SortedSet<K> headSet(K k8) {
            return new i(b().headMap(k8));
        }

        @Override // java.util.SortedSet
        public K last() {
            return b().lastKey();
        }

        public SortedSet<K> subSet(K k8, K k9) {
            return new i(b().subMap(k8, k9));
        }

        public SortedSet<K> tailSet(K k8) {
            return new i(b().tailMap(k8));
        }
    }

    class j extends AbstractCollection<V> {

        /* renamed from: g, reason: collision with root package name */
        final K f10398g;

        /* renamed from: h, reason: collision with root package name */
        Collection<V> f10399h;

        /* renamed from: i, reason: collision with root package name */
        final d<K, V>.j f10400i;

        /* renamed from: j, reason: collision with root package name */
        final Collection<V> f10401j;

        class a implements Iterator<V> {

            /* renamed from: g, reason: collision with root package name */
            final Iterator<V> f10403g;

            /* renamed from: h, reason: collision with root package name */
            final Collection<V> f10404h;

            a() {
                Collection<V> collection = j.this.f10399h;
                this.f10404h = collection;
                this.f10403g = d.s(collection);
            }

            a(Iterator<V> it) {
                this.f10404h = j.this.f10399h;
                this.f10403g = it;
            }

            Iterator<V> a() {
                b();
                return this.f10403g;
            }

            void b() {
                j.this.e();
                if (j.this.f10399h != this.f10404h) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                b();
                return this.f10403g.hasNext();
            }

            @Override // java.util.Iterator
            public V next() {
                b();
                return this.f10403g.next();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.f10403g.remove();
                d.k(d.this);
                j.this.g();
            }
        }

        j(K k8, Collection<V> collection, d<K, V>.j jVar) {
            this.f10398g = k8;
            this.f10399h = collection;
            this.f10400i = jVar;
            this.f10401j = jVar == null ? null : jVar.c();
        }

        void a() {
            d<K, V>.j jVar = this.f10400i;
            if (jVar != null) {
                jVar.a();
            } else {
                d.this.f10376j.put(this.f10398g, this.f10399h);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(V v8) {
            e();
            boolean zIsEmpty = this.f10399h.isEmpty();
            boolean zAdd = this.f10399h.add(v8);
            if (zAdd) {
                d.j(d.this);
                if (zIsEmpty) {
                    a();
                }
            }
            return zAdd;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean addAll(Collection<? extends V> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zAddAll = this.f10399h.addAll(collection);
            if (zAddAll) {
                d.l(d.this, this.f10399h.size() - size);
                if (size == 0) {
                    a();
                }
            }
            return zAddAll;
        }

        d<K, V>.j b() {
            return this.f10400i;
        }

        Collection<V> c() {
            return this.f10399h;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            int size = size();
            if (size == 0) {
                return;
            }
            this.f10399h.clear();
            d.m(d.this, size);
            g();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            e();
            return this.f10399h.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            e();
            return this.f10399h.containsAll(collection);
        }

        K d() {
            return this.f10398g;
        }

        void e() {
            Collection<V> collection;
            d<K, V>.j jVar = this.f10400i;
            if (jVar != null) {
                jVar.e();
                if (this.f10400i.c() != this.f10401j) {
                    throw new ConcurrentModificationException();
                }
            } else {
                if (!this.f10399h.isEmpty() || (collection = (Collection) d.this.f10376j.get(this.f10398g)) == null) {
                    return;
                }
                this.f10399h = collection;
            }
        }

        @Override // java.util.Collection
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            e();
            return this.f10399h.equals(obj);
        }

        void g() {
            d<K, V>.j jVar = this.f10400i;
            if (jVar != null) {
                jVar.g();
            } else if (this.f10399h.isEmpty()) {
                d.this.f10376j.remove(this.f10398g);
            }
        }

        @Override // java.util.Collection
        public int hashCode() {
            e();
            return this.f10399h.hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            e();
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            e();
            boolean zRemove = this.f10399h.remove(obj);
            if (zRemove) {
                d.k(d.this);
                g();
            }
            return zRemove;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zRemoveAll = this.f10399h.removeAll(collection);
            if (zRemoveAll) {
                d.l(d.this, this.f10399h.size() - size);
                g();
            }
            return zRemoveAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            s2.j.i(collection);
            int size = size();
            boolean zRetainAll = this.f10399h.retainAll(collection);
            if (zRetainAll) {
                d.l(d.this, this.f10399h.size() - size);
                g();
            }
            return zRetainAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            e();
            return this.f10399h.size();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            e();
            return this.f10399h.toString();
        }
    }

    class k extends d<K, V>.j implements List<V> {

        private class a extends d<K, V>.j.a implements ListIterator<V> {
            a() {
                super();
            }

            public a(int i8) {
                super(k.this.i().listIterator(i8));
            }

            private ListIterator<V> c() {
                return (ListIterator) a();
            }

            @Override // java.util.ListIterator
            public void add(V v8) {
                boolean zIsEmpty = k.this.isEmpty();
                c().add(v8);
                d.j(d.this);
                if (zIsEmpty) {
                    k.this.a();
                }
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return c().hasPrevious();
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return c().nextIndex();
            }

            @Override // java.util.ListIterator
            public V previous() {
                return c().previous();
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return c().previousIndex();
            }

            @Override // java.util.ListIterator
            public void set(V v8) {
                c().set(v8);
            }
        }

        k(K k8, List<V> list, d<K, V>.j jVar) {
            super(k8, list, jVar);
        }

        @Override // java.util.List
        public void add(int i8, V v8) {
            e();
            boolean zIsEmpty = c().isEmpty();
            i().add(i8, v8);
            d.j(d.this);
            if (zIsEmpty) {
                a();
            }
        }

        @Override // java.util.List
        public boolean addAll(int i8, Collection<? extends V> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zAddAll = i().addAll(i8, collection);
            if (zAddAll) {
                d.l(d.this, c().size() - size);
                if (size == 0) {
                    a();
                }
            }
            return zAddAll;
        }

        @Override // java.util.List
        public V get(int i8) {
            e();
            return i().get(i8);
        }

        List<V> i() {
            return (List) c();
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            e();
            return i().indexOf(obj);
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            e();
            return i().lastIndexOf(obj);
        }

        @Override // java.util.List
        public ListIterator<V> listIterator() {
            e();
            return new a();
        }

        @Override // java.util.List
        public ListIterator<V> listIterator(int i8) {
            e();
            return new a(i8);
        }

        @Override // java.util.List
        public V remove(int i8) {
            e();
            V vRemove = i().remove(i8);
            d.k(d.this);
            g();
            return vRemove;
        }

        @Override // java.util.List
        public V set(int i8, V v8) {
            e();
            return i().set(i8, v8);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.List
        public List<V> subList(int i8, int i9) {
            e();
            return d.this.w(d(), i().subList(i8, i9), b() == null ? this : b());
        }
    }

    protected d(Map<K, Collection<V>> map) {
        s2.j.d(map.isEmpty());
        this.f10376j = map;
    }

    static /* synthetic */ int j(d dVar) {
        int i8 = dVar.f10377k;
        dVar.f10377k = i8 + 1;
        return i8;
    }

    static /* synthetic */ int k(d dVar) {
        int i8 = dVar.f10377k;
        dVar.f10377k = i8 - 1;
        return i8;
    }

    static /* synthetic */ int l(d dVar, int i8) {
        int i9 = dVar.f10377k + i8;
        dVar.f10377k = i9;
        return i9;
    }

    static /* synthetic */ int m(d dVar, int i8) {
        int i9 = dVar.f10377k - i8;
        dVar.f10377k = i9;
        return i9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> Iterator<E> s(Collection<E> collection) {
        return collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t(Object obj) {
        Collection collection = (Collection) y.h(this.f10376j, obj);
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            this.f10377k -= size;
        }
    }

    @Override // com.google.common.collect.z
    public void clear() {
        Iterator<Collection<V>> it = this.f10376j.values().iterator();
        while (it.hasNext()) {
            it.next().clear();
        }
        this.f10376j.clear();
        this.f10377k = 0;
    }

    @Override // com.google.common.collect.f
    Collection<V> e() {
        return new f.a();
    }

    @Override // com.google.common.collect.f
    Iterator<V> g() {
        return new a(this);
    }

    abstract Collection<V> o();

    Collection<V> p(K k8) {
        return o();
    }

    @Override // com.google.common.collect.z
    public boolean put(K k8, V v8) {
        Collection<V> collection = this.f10376j.get(k8);
        if (collection != null) {
            if (!collection.add(v8)) {
                return false;
            }
            this.f10377k++;
            return true;
        }
        Collection<V> collectionP = p(k8);
        if (!collectionP.add(v8)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.f10377k++;
        this.f10376j.put(k8, collectionP);
        return true;
    }

    final Map<K, Collection<V>> q() {
        Map<K, Collection<V>> map = this.f10376j;
        return map instanceof NavigableMap ? new e((NavigableMap) this.f10376j) : map instanceof SortedMap ? new h((SortedMap) this.f10376j) : new b(this.f10376j);
    }

    final Set<K> r() {
        Map<K, Collection<V>> map = this.f10376j;
        return map instanceof NavigableMap ? new f((NavigableMap) this.f10376j) : map instanceof SortedMap ? new i((SortedMap) this.f10376j) : new C0079d(this.f10376j);
    }

    @Override // com.google.common.collect.z
    public int size() {
        return this.f10377k;
    }

    abstract <E> Collection<E> u(Collection<E> collection);

    abstract Collection<V> v(K k8, Collection<V> collection);

    @Override // com.google.common.collect.f, com.google.common.collect.z
    public Collection<V> values() {
        return super.values();
    }

    final List<V> w(K k8, List<V> list, d<K, V>.j jVar) {
        return list instanceof RandomAccess ? new g(this, k8, list, jVar) : new k(k8, list, jVar);
    }
}
