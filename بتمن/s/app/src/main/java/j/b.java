package j;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class b<K, V> implements Iterable<Map.Entry<K, V>> {

    /* renamed from: g, reason: collision with root package name */
    c<K, V> f13400g;

    /* renamed from: h, reason: collision with root package name */
    private c<K, V> f13401h;

    /* renamed from: i, reason: collision with root package name */
    private WeakHashMap<f<K, V>, Boolean> f13402i = new WeakHashMap<>();

    /* renamed from: j, reason: collision with root package name */
    private int f13403j = 0;

    static class a<K, V> extends e<K, V> {
        a(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // j.b.e
        c<K, V> b(c<K, V> cVar) {
            return cVar.f13407j;
        }

        @Override // j.b.e
        c<K, V> c(c<K, V> cVar) {
            return cVar.f13406i;
        }
    }

    /* renamed from: j.b$b, reason: collision with other inner class name */
    private static class C0158b<K, V> extends e<K, V> {
        C0158b(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // j.b.e
        c<K, V> b(c<K, V> cVar) {
            return cVar.f13406i;
        }

        @Override // j.b.e
        c<K, V> c(c<K, V> cVar) {
            return cVar.f13407j;
        }
    }

    static class c<K, V> implements Map.Entry<K, V> {

        /* renamed from: g, reason: collision with root package name */
        final K f13404g;

        /* renamed from: h, reason: collision with root package name */
        final V f13405h;

        /* renamed from: i, reason: collision with root package name */
        c<K, V> f13406i;

        /* renamed from: j, reason: collision with root package name */
        c<K, V> f13407j;

        c(K k8, V v8) {
            this.f13404g = k8;
            this.f13405h = v8;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f13404g.equals(cVar.f13404g) && this.f13405h.equals(cVar.f13405h);
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f13404g;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f13405h;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f13404g.hashCode() ^ this.f13405h.hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v8) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f13404g + "=" + this.f13405h;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public class d implements Iterator<Map.Entry<K, V>>, f<K, V> {

        /* renamed from: g, reason: collision with root package name */
        private c<K, V> f13408g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f13409h = true;

        d() {
        }

        @Override // j.b.f
        public void a(c<K, V> cVar) {
            c<K, V> cVar2 = this.f13408g;
            if (cVar == cVar2) {
                c<K, V> cVar3 = cVar2.f13407j;
                this.f13408g = cVar3;
                this.f13409h = cVar3 == null;
            }
        }

        @Override // java.util.Iterator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            c<K, V> cVar;
            if (this.f13409h) {
                this.f13409h = false;
                cVar = b.this.f13400g;
            } else {
                c<K, V> cVar2 = this.f13408g;
                cVar = cVar2 != null ? cVar2.f13406i : null;
            }
            this.f13408g = cVar;
            return this.f13408g;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f13409h) {
                return b.this.f13400g != null;
            }
            c<K, V> cVar = this.f13408g;
            return (cVar == null || cVar.f13406i == null) ? false : true;
        }
    }

    private static abstract class e<K, V> implements Iterator<Map.Entry<K, V>>, f<K, V> {

        /* renamed from: g, reason: collision with root package name */
        c<K, V> f13411g;

        /* renamed from: h, reason: collision with root package name */
        c<K, V> f13412h;

        e(c<K, V> cVar, c<K, V> cVar2) {
            this.f13411g = cVar2;
            this.f13412h = cVar;
        }

        private c<K, V> e() {
            c<K, V> cVar = this.f13412h;
            c<K, V> cVar2 = this.f13411g;
            if (cVar == cVar2 || cVar2 == null) {
                return null;
            }
            return c(cVar);
        }

        @Override // j.b.f
        public void a(c<K, V> cVar) {
            if (this.f13411g == cVar && cVar == this.f13412h) {
                this.f13412h = null;
                this.f13411g = null;
            }
            c<K, V> cVar2 = this.f13411g;
            if (cVar2 == cVar) {
                this.f13411g = b(cVar2);
            }
            if (this.f13412h == cVar) {
                this.f13412h = e();
            }
        }

        abstract c<K, V> b(c<K, V> cVar);

        abstract c<K, V> c(c<K, V> cVar);

        @Override // java.util.Iterator
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            c<K, V> cVar = this.f13412h;
            this.f13412h = e();
            return cVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f13412h != null;
        }
    }

    interface f<K, V> {
        void a(c<K, V> cVar);
    }

    public Map.Entry<K, V> a() {
        return this.f13400g;
    }

    protected c<K, V> b(K k8) {
        c<K, V> cVar = this.f13400g;
        while (cVar != null && !cVar.f13404g.equals(k8)) {
            cVar = cVar.f13406i;
        }
        return cVar;
    }

    public b<K, V>.d c() {
        b<K, V>.d dVar = new d();
        this.f13402i.put(dVar, Boolean.FALSE);
        return dVar;
    }

    public Map.Entry<K, V> d() {
        return this.f13401h;
    }

    public Iterator<Map.Entry<K, V>> descendingIterator() {
        C0158b c0158b = new C0158b(this.f13401h, this.f13400g);
        this.f13402i.put(c0158b, Boolean.FALSE);
        return c0158b;
    }

    protected c<K, V> e(K k8, V v8) {
        c<K, V> cVar = new c<>(k8, v8);
        this.f13403j++;
        c<K, V> cVar2 = this.f13401h;
        if (cVar2 == null) {
            this.f13400g = cVar;
        } else {
            cVar2.f13406i = cVar;
            cVar.f13407j = cVar2;
        }
        this.f13401h = cVar;
        return cVar;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (size() != bVar.size()) {
            return false;
        }
        Iterator<Map.Entry<K, V>> it = iterator();
        Iterator<Map.Entry<K, V>> it2 = bVar.iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry<K, V> next = it.next();
            Map.Entry<K, V> next2 = it2.next();
            if ((next == null && next2 != null) || (next != null && !next.equals(next2))) {
                return false;
            }
        }
        return (it.hasNext() || it2.hasNext()) ? false : true;
    }

    public V g(K k8, V v8) {
        c<K, V> cVarB = b(k8);
        if (cVarB != null) {
            return cVarB.f13405h;
        }
        e(k8, v8);
        return null;
    }

    public int hashCode() {
        Iterator<Map.Entry<K, V>> it = iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            iHashCode += it.next().hashCode();
        }
        return iHashCode;
    }

    public V i(K k8) {
        c<K, V> cVarB = b(k8);
        if (cVarB == null) {
            return null;
        }
        this.f13403j--;
        if (!this.f13402i.isEmpty()) {
            Iterator<f<K, V>> it = this.f13402i.keySet().iterator();
            while (it.hasNext()) {
                it.next().a(cVarB);
            }
        }
        c<K, V> cVar = cVarB.f13407j;
        c<K, V> cVar2 = cVarB.f13406i;
        if (cVar != null) {
            cVar.f13406i = cVar2;
        } else {
            this.f13400g = cVar2;
        }
        c<K, V> cVar3 = cVarB.f13406i;
        if (cVar3 != null) {
            cVar3.f13407j = cVar;
        } else {
            this.f13401h = cVar;
        }
        cVarB.f13406i = null;
        cVarB.f13407j = null;
        return cVarB.f13405h;
    }

    @Override // java.lang.Iterable
    public Iterator<Map.Entry<K, V>> iterator() {
        a aVar = new a(this.f13400g, this.f13401h);
        this.f13402i.put(aVar, Boolean.FALSE);
        return aVar;
    }

    public int size() {
        return this.f13403j;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Iterator<Map.Entry<K, V>> it = iterator();
        while (it.hasNext()) {
            sb.append(it.next().toString());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
