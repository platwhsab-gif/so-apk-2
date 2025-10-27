package m;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public class a<K, V> extends g<K, V> implements Map<K, V> {

    /* renamed from: n, reason: collision with root package name */
    f<K, V> f14426n;

    /* renamed from: m.a$a, reason: collision with other inner class name */
    class C0173a extends f<K, V> {
        C0173a() {
        }

        @Override // m.f
        protected void a() {
            a.this.clear();
        }

        @Override // m.f
        protected Object b(int i8, int i9) {
            return a.this.f14475h[(i8 << 1) + i9];
        }

        @Override // m.f
        protected Map<K, V> c() {
            return a.this;
        }

        @Override // m.f
        protected int d() {
            return a.this.f14476i;
        }

        @Override // m.f
        protected int e(Object obj) {
            return a.this.f(obj);
        }

        @Override // m.f
        protected int f(Object obj) {
            return a.this.h(obj);
        }

        @Override // m.f
        protected void g(K k8, V v8) {
            a.this.put(k8, v8);
        }

        @Override // m.f
        protected void h(int i8) {
            a.this.k(i8);
        }

        @Override // m.f
        protected V i(int i8, V v8) {
            return a.this.l(i8, v8);
        }
    }

    public a() {
    }

    public a(int i8) {
        super(i8);
    }

    public a(g gVar) {
        super(gVar);
    }

    private f<K, V> n() {
        if (this.f14426n == null) {
            this.f14426n = new C0173a();
        }
        return this.f14426n;
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return n().l();
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        return n().m();
    }

    public boolean o(Collection<?> collection) {
        return f.p(this, collection);
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        c(this.f14476i + map.size());
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public Collection<V> values() {
        return n().n();
    }
}
