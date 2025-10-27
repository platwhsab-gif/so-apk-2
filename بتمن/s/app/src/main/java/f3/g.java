package f3;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* loaded from: classes.dex */
public final class g<K, V> extends AbstractMap<K, V> implements Serializable {

    /* renamed from: n, reason: collision with root package name */
    private static final Comparator<Comparable> f11588n = new a();

    /* renamed from: g, reason: collision with root package name */
    Comparator<? super K> f11589g;

    /* renamed from: h, reason: collision with root package name */
    e<K, V> f11590h;

    /* renamed from: i, reason: collision with root package name */
    int f11591i;

    /* renamed from: j, reason: collision with root package name */
    int f11592j;

    /* renamed from: k, reason: collision with root package name */
    final e<K, V> f11593k;

    /* renamed from: l, reason: collision with root package name */
    private g<K, V>.b f11594l;

    /* renamed from: m, reason: collision with root package name */
    private g<K, V>.c f11595m;

    class a implements Comparator<Comparable> {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    class b extends AbstractSet<Map.Entry<K, V>> {

        class a extends g<K, V>.d<Map.Entry<K, V>> {
            a() {
                super();
            }

            @Override // java.util.Iterator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> next() {
                return a();
            }
        }

        b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            g.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && g.this.c((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            e<K, V> eVarC;
            if (!(obj instanceof Map.Entry) || (eVarC = g.this.c((Map.Entry) obj)) == null) {
                return false;
            }
            g.this.f(eVarC, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return g.this.f11591i;
        }
    }

    final class c extends AbstractSet<K> {

        class a extends g<K, V>.d<K> {
            a() {
                super();
            }

            @Override // java.util.Iterator
            public K next() {
                return a().f11609l;
            }
        }

        c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            g.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return g.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return g.this.g(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return g.this.f11591i;
        }
    }

    private abstract class d<T> implements Iterator<T> {

        /* renamed from: g, reason: collision with root package name */
        e<K, V> f11600g;

        /* renamed from: h, reason: collision with root package name */
        e<K, V> f11601h = null;

        /* renamed from: i, reason: collision with root package name */
        int f11602i;

        d() {
            this.f11600g = g.this.f11593k.f11607j;
            this.f11602i = g.this.f11592j;
        }

        final e<K, V> a() {
            e<K, V> eVar = this.f11600g;
            g gVar = g.this;
            if (eVar == gVar.f11593k) {
                throw new NoSuchElementException();
            }
            if (gVar.f11592j != this.f11602i) {
                throw new ConcurrentModificationException();
            }
            this.f11600g = eVar.f11607j;
            this.f11601h = eVar;
            return eVar;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f11600g != g.this.f11593k;
        }

        @Override // java.util.Iterator
        public final void remove() {
            e<K, V> eVar = this.f11601h;
            if (eVar == null) {
                throw new IllegalStateException();
            }
            g.this.f(eVar, true);
            this.f11601h = null;
            this.f11602i = g.this.f11592j;
        }
    }

    static final class e<K, V> implements Map.Entry<K, V> {

        /* renamed from: g, reason: collision with root package name */
        e<K, V> f11604g;

        /* renamed from: h, reason: collision with root package name */
        e<K, V> f11605h;

        /* renamed from: i, reason: collision with root package name */
        e<K, V> f11606i;

        /* renamed from: j, reason: collision with root package name */
        e<K, V> f11607j;

        /* renamed from: k, reason: collision with root package name */
        e<K, V> f11608k;

        /* renamed from: l, reason: collision with root package name */
        final K f11609l;

        /* renamed from: m, reason: collision with root package name */
        V f11610m;

        /* renamed from: n, reason: collision with root package name */
        int f11611n;

        e() {
            this.f11609l = null;
            this.f11608k = this;
            this.f11607j = this;
        }

        e(e<K, V> eVar, K k8, e<K, V> eVar2, e<K, V> eVar3) {
            this.f11604g = eVar;
            this.f11609l = k8;
            this.f11611n = 1;
            this.f11607j = eVar2;
            this.f11608k = eVar3;
            eVar3.f11607j = this;
            eVar2.f11608k = this;
        }

        public e<K, V> a() {
            e<K, V> eVar = this;
            for (e<K, V> eVar2 = this.f11605h; eVar2 != null; eVar2 = eVar2.f11605h) {
                eVar = eVar2;
            }
            return eVar;
        }

        public e<K, V> b() {
            e<K, V> eVar = this;
            for (e<K, V> eVar2 = this.f11606i; eVar2 != null; eVar2 = eVar2.f11606i) {
                eVar = eVar2;
            }
            return eVar;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            K k8 = this.f11609l;
            if (k8 == null) {
                if (entry.getKey() != null) {
                    return false;
                }
            } else if (!k8.equals(entry.getKey())) {
                return false;
            }
            V v8 = this.f11610m;
            Object value = entry.getValue();
            if (v8 == null) {
                if (value != null) {
                    return false;
                }
            } else if (!v8.equals(value)) {
                return false;
            }
            return true;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f11609l;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f11610m;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k8 = this.f11609l;
            int iHashCode = k8 == null ? 0 : k8.hashCode();
            V v8 = this.f11610m;
            return iHashCode ^ (v8 != null ? v8.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v8) {
            V v9 = this.f11610m;
            this.f11610m = v8;
            return v9;
        }

        public String toString() {
            return this.f11609l + "=" + this.f11610m;
        }
    }

    public g() {
        this(f11588n);
    }

    public g(Comparator<? super K> comparator) {
        this.f11591i = 0;
        this.f11592j = 0;
        this.f11593k = new e<>();
        this.f11589g = comparator == null ? f11588n : comparator;
    }

    private boolean a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    private void e(e<K, V> eVar, boolean z8) {
        while (eVar != null) {
            e<K, V> eVar2 = eVar.f11605h;
            e<K, V> eVar3 = eVar.f11606i;
            int i8 = eVar2 != null ? eVar2.f11611n : 0;
            int i9 = eVar3 != null ? eVar3.f11611n : 0;
            int i10 = i8 - i9;
            if (i10 == -2) {
                e<K, V> eVar4 = eVar3.f11605h;
                e<K, V> eVar5 = eVar3.f11606i;
                int i11 = (eVar4 != null ? eVar4.f11611n : 0) - (eVar5 != null ? eVar5.f11611n : 0);
                if (i11 != -1 && (i11 != 0 || z8)) {
                    j(eVar3);
                }
                i(eVar);
                if (z8) {
                    return;
                }
            } else if (i10 == 2) {
                e<K, V> eVar6 = eVar2.f11605h;
                e<K, V> eVar7 = eVar2.f11606i;
                int i12 = (eVar6 != null ? eVar6.f11611n : 0) - (eVar7 != null ? eVar7.f11611n : 0);
                if (i12 != 1 && (i12 != 0 || z8)) {
                    i(eVar2);
                }
                j(eVar);
                if (z8) {
                    return;
                }
            } else if (i10 == 0) {
                eVar.f11611n = i8 + 1;
                if (z8) {
                    return;
                }
            } else {
                eVar.f11611n = Math.max(i8, i9) + 1;
                if (!z8) {
                    return;
                }
            }
            eVar = eVar.f11604g;
        }
    }

    private void h(e<K, V> eVar, e<K, V> eVar2) {
        e<K, V> eVar3 = eVar.f11604g;
        eVar.f11604g = null;
        if (eVar2 != null) {
            eVar2.f11604g = eVar3;
        }
        if (eVar3 == null) {
            this.f11590h = eVar2;
        } else if (eVar3.f11605h == eVar) {
            eVar3.f11605h = eVar2;
        } else {
            eVar3.f11606i = eVar2;
        }
    }

    private void i(e<K, V> eVar) {
        e<K, V> eVar2 = eVar.f11605h;
        e<K, V> eVar3 = eVar.f11606i;
        e<K, V> eVar4 = eVar3.f11605h;
        e<K, V> eVar5 = eVar3.f11606i;
        eVar.f11606i = eVar4;
        if (eVar4 != null) {
            eVar4.f11604g = eVar;
        }
        h(eVar, eVar3);
        eVar3.f11605h = eVar;
        eVar.f11604g = eVar3;
        int iMax = Math.max(eVar2 != null ? eVar2.f11611n : 0, eVar4 != null ? eVar4.f11611n : 0) + 1;
        eVar.f11611n = iMax;
        eVar3.f11611n = Math.max(iMax, eVar5 != null ? eVar5.f11611n : 0) + 1;
    }

    private void j(e<K, V> eVar) {
        e<K, V> eVar2 = eVar.f11605h;
        e<K, V> eVar3 = eVar.f11606i;
        e<K, V> eVar4 = eVar2.f11605h;
        e<K, V> eVar5 = eVar2.f11606i;
        eVar.f11605h = eVar5;
        if (eVar5 != null) {
            eVar5.f11604g = eVar;
        }
        h(eVar, eVar2);
        eVar2.f11606i = eVar;
        eVar.f11604g = eVar2;
        int iMax = Math.max(eVar3 != null ? eVar3.f11611n : 0, eVar5 != null ? eVar5.f11611n : 0) + 1;
        eVar.f11611n = iMax;
        eVar2.f11611n = Math.max(iMax, eVar4 != null ? eVar4.f11611n : 0) + 1;
    }

    e<K, V> b(K k8, boolean z8) {
        int iCompareTo;
        e<K, V> eVar;
        Comparator<? super K> comparator = this.f11589g;
        e<K, V> eVar2 = this.f11590h;
        if (eVar2 != null) {
            Comparable comparable = comparator == f11588n ? (Comparable) k8 : null;
            while (true) {
                K k9 = eVar2.f11609l;
                iCompareTo = comparable != null ? comparable.compareTo(k9) : comparator.compare(k8, k9);
                if (iCompareTo == 0) {
                    return eVar2;
                }
                e<K, V> eVar3 = iCompareTo < 0 ? eVar2.f11605h : eVar2.f11606i;
                if (eVar3 == null) {
                    break;
                }
                eVar2 = eVar3;
            }
        } else {
            iCompareTo = 0;
        }
        if (!z8) {
            return null;
        }
        e<K, V> eVar4 = this.f11593k;
        if (eVar2 != null) {
            eVar = new e<>(eVar2, k8, eVar4, eVar4.f11608k);
            if (iCompareTo < 0) {
                eVar2.f11605h = eVar;
            } else {
                eVar2.f11606i = eVar;
            }
            e(eVar2, true);
        } else {
            if (comparator == f11588n && !(k8 instanceof Comparable)) {
                throw new ClassCastException(k8.getClass().getName() + " is not Comparable");
            }
            eVar = new e<>(eVar2, k8, eVar4, eVar4.f11608k);
            this.f11590h = eVar;
        }
        this.f11591i++;
        this.f11592j++;
        return eVar;
    }

    e<K, V> c(Map.Entry<?, ?> entry) {
        e<K, V> eVarD = d(entry.getKey());
        if (eVarD != null && a(eVarD.f11610m, entry.getValue())) {
            return eVarD;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.f11590h = null;
        this.f11591i = 0;
        this.f11592j++;
        e<K, V> eVar = this.f11593k;
        eVar.f11608k = eVar;
        eVar.f11607j = eVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return d(obj) != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    e<K, V> d(Object obj) {
        if (obj == 0) {
            return null;
        }
        try {
            return b(obj, false);
        } catch (ClassCastException unused) {
            return null;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        g<K, V>.b bVar = this.f11594l;
        if (bVar != null) {
            return bVar;
        }
        g<K, V>.b bVar2 = new b();
        this.f11594l = bVar2;
        return bVar2;
    }

    void f(e<K, V> eVar, boolean z8) {
        int i8;
        if (z8) {
            e<K, V> eVar2 = eVar.f11608k;
            eVar2.f11607j = eVar.f11607j;
            eVar.f11607j.f11608k = eVar2;
        }
        e<K, V> eVar3 = eVar.f11605h;
        e<K, V> eVar4 = eVar.f11606i;
        e<K, V> eVar5 = eVar.f11604g;
        int i9 = 0;
        if (eVar3 == null || eVar4 == null) {
            if (eVar3 != null) {
                h(eVar, eVar3);
                eVar.f11605h = null;
            } else if (eVar4 != null) {
                h(eVar, eVar4);
                eVar.f11606i = null;
            } else {
                h(eVar, null);
            }
            e(eVar5, false);
            this.f11591i--;
            this.f11592j++;
            return;
        }
        e<K, V> eVarB = eVar3.f11611n > eVar4.f11611n ? eVar3.b() : eVar4.a();
        f(eVarB, false);
        e<K, V> eVar6 = eVar.f11605h;
        if (eVar6 != null) {
            i8 = eVar6.f11611n;
            eVarB.f11605h = eVar6;
            eVar6.f11604g = eVarB;
            eVar.f11605h = null;
        } else {
            i8 = 0;
        }
        e<K, V> eVar7 = eVar.f11606i;
        if (eVar7 != null) {
            i9 = eVar7.f11611n;
            eVarB.f11606i = eVar7;
            eVar7.f11604g = eVarB;
            eVar.f11606i = null;
        }
        eVarB.f11611n = Math.max(i8, i9) + 1;
        h(eVar, eVarB);
    }

    e<K, V> g(Object obj) {
        e<K, V> eVarD = d(obj);
        if (eVarD != null) {
            f(eVarD, true);
        }
        return eVarD;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        e<K, V> eVarD = d(obj);
        if (eVarD != null) {
            return eVarD.f11610m;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        g<K, V>.c cVar = this.f11595m;
        if (cVar != null) {
            return cVar;
        }
        g<K, V>.c cVar2 = new c();
        this.f11595m = cVar2;
        return cVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k8, V v8) {
        if (k8 == null) {
            throw new NullPointerException("key == null");
        }
        e<K, V> eVarB = b(k8, true);
        V v9 = eVarB.f11610m;
        eVarB.f11610m = v8;
        return v9;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        e<K, V> eVarG = g(obj);
        if (eVarG != null) {
            return eVarG.f11610m;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f11591i;
    }
}
