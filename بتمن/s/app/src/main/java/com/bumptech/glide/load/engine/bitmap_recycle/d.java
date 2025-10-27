package com.bumptech.glide.load.engine.bitmap_recycle;

import com.bumptech.glide.load.engine.bitmap_recycle.f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
class d<K extends f, V> {

    /* renamed from: a, reason: collision with root package name */
    private final a<K, V> f3529a = new a<>();

    /* renamed from: b, reason: collision with root package name */
    private final Map<K, a<K, V>> f3530b = new HashMap();

    private static class a<K, V> {

        /* renamed from: a, reason: collision with root package name */
        final K f3531a;

        /* renamed from: b, reason: collision with root package name */
        private List<V> f3532b;

        /* renamed from: c, reason: collision with root package name */
        a<K, V> f3533c;

        /* renamed from: d, reason: collision with root package name */
        a<K, V> f3534d;

        a() {
            this(null);
        }

        a(K k8) {
            this.f3534d = this;
            this.f3533c = this;
            this.f3531a = k8;
        }

        public void a(V v8) {
            if (this.f3532b == null) {
                this.f3532b = new ArrayList();
            }
            this.f3532b.add(v8);
        }

        public V b() {
            int iC = c();
            if (iC > 0) {
                return this.f3532b.remove(iC - 1);
            }
            return null;
        }

        public int c() {
            List<V> list = this.f3532b;
            if (list != null) {
                return list.size();
            }
            return 0;
        }
    }

    d() {
    }

    private void b(a<K, V> aVar) {
        e(aVar);
        a<K, V> aVar2 = this.f3529a;
        aVar.f3534d = aVar2;
        aVar.f3533c = aVar2.f3533c;
        g(aVar);
    }

    private void c(a<K, V> aVar) {
        e(aVar);
        a<K, V> aVar2 = this.f3529a;
        aVar.f3534d = aVar2.f3534d;
        aVar.f3533c = aVar2;
        g(aVar);
    }

    private static <K, V> void e(a<K, V> aVar) {
        a<K, V> aVar2 = aVar.f3534d;
        aVar2.f3533c = aVar.f3533c;
        aVar.f3533c.f3534d = aVar2;
    }

    private static <K, V> void g(a<K, V> aVar) {
        aVar.f3533c.f3534d = aVar;
        aVar.f3534d.f3533c = aVar;
    }

    public V a(K k8) {
        a<K, V> aVar = this.f3530b.get(k8);
        if (aVar == null) {
            aVar = new a<>(k8);
            this.f3530b.put(k8, aVar);
        } else {
            k8.a();
        }
        b(aVar);
        return aVar.b();
    }

    public void d(K k8, V v8) {
        a<K, V> aVar = this.f3530b.get(k8);
        if (aVar == null) {
            aVar = new a<>(k8);
            c(aVar);
            this.f3530b.put(k8, aVar);
        } else {
            k8.a();
        }
        aVar.a(v8);
    }

    public V f() {
        a aVar = this.f3529a;
        while (true) {
            aVar = aVar.f3534d;
            if (aVar.equals(this.f3529a)) {
                return null;
            }
            V v8 = (V) aVar.b();
            if (v8 != null) {
                return v8;
            }
            e(aVar);
            this.f3530b.remove(aVar.f3531a);
            ((f) aVar.f3531a).a();
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GroupedLinkedMap( ");
        boolean z8 = false;
        for (a aVar = this.f3529a.f3533c; !aVar.equals(this.f3529a); aVar = aVar.f3533c) {
            z8 = true;
            sb.append('{');
            sb.append(aVar.f3531a);
            sb.append(':');
            sb.append(aVar.c());
            sb.append("}, ");
        }
        if (z8) {
            sb.delete(sb.length() - 2, sb.length());
        }
        sb.append(" )");
        return sb.toString();
    }
}
