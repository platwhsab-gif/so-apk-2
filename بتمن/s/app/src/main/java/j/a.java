package j;

import j.b;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class a<K, V> extends b<K, V> {

    /* renamed from: k, reason: collision with root package name */
    private HashMap<K, b.c<K, V>> f13399k = new HashMap<>();

    @Override // j.b
    protected b.c<K, V> b(K k8) {
        return this.f13399k.get(k8);
    }

    public boolean contains(K k8) {
        return this.f13399k.containsKey(k8);
    }

    @Override // j.b
    public V g(K k8, V v8) {
        b.c<K, V> cVarB = b(k8);
        if (cVarB != null) {
            return cVarB.f13405h;
        }
        this.f13399k.put(k8, e(k8, v8));
        return null;
    }

    @Override // j.b
    public V i(K k8) {
        V v8 = (V) super.i(k8);
        this.f13399k.remove(k8);
        return v8;
    }

    public Map.Entry<K, V> j(K k8) {
        if (contains(k8)) {
            return this.f13399k.get(k8).f13407j;
        }
        return null;
    }
}
