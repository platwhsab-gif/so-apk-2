package com.google.common.collect;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class c0 {

    private static class a<K, V> extends c<K, V> {

        /* renamed from: l, reason: collision with root package name */
        transient s2.o<? extends List<V>> f10375l;

        a(Map<K, Collection<V>> map, s2.o<? extends List<V>> oVar) {
            super(map);
            this.f10375l = (s2.o) s2.j.i(oVar);
        }

        @Override // com.google.common.collect.f
        Map<K, Collection<V>> c() {
            return q();
        }

        @Override // com.google.common.collect.f
        Set<K> d() {
            return r();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.d
        /* renamed from: x, reason: merged with bridge method [inline-methods] */
        public List<V> o() {
            return this.f10375l.get();
        }
    }

    static boolean a(z<?, ?> zVar, Object obj) {
        if (obj == zVar) {
            return true;
        }
        if (obj instanceof z) {
            return zVar.a().equals(((z) obj).a());
        }
        return false;
    }

    public static <K, V> v<K, V> b(Map<K, Collection<V>> map, s2.o<? extends List<V>> oVar) {
        return new a(map, oVar);
    }
}
