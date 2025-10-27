package com.google.gson.internal.bind;

import com.google.gson.f;
import com.google.gson.l;
import com.google.gson.q;
import com.google.gson.t;
import com.google.gson.v;
import com.google.gson.w;
import f3.e;
import f3.h;
import f3.k;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes.dex */
public final class MapTypeAdapterFactory implements w {

    /* renamed from: g, reason: collision with root package name */
    private final f3.c f10651g;

    /* renamed from: h, reason: collision with root package name */
    final boolean f10652h;

    private final class a<K, V> extends v<Map<K, V>> {

        /* renamed from: a, reason: collision with root package name */
        private final v<K> f10653a;

        /* renamed from: b, reason: collision with root package name */
        private final v<V> f10654b;

        /* renamed from: c, reason: collision with root package name */
        private final h<? extends Map<K, V>> f10655c;

        public a(f fVar, Type type, v<K> vVar, Type type2, v<V> vVar2, h<? extends Map<K, V>> hVar) {
            this.f10653a = new c(fVar, vVar, type);
            this.f10654b = new c(fVar, vVar2, type2);
            this.f10655c = hVar;
        }

        private String e(l lVar) {
            if (!lVar.j()) {
                if (lVar.g()) {
                    return "null";
                }
                throw new AssertionError();
            }
            q qVarC = lVar.c();
            if (qVarC.r()) {
                return String.valueOf(qVarC.o());
            }
            if (qVarC.p()) {
                return Boolean.toString(qVarC.k());
            }
            if (qVarC.s()) {
                return qVarC.d();
            }
            throw new AssertionError();
        }

        @Override // com.google.gson.v
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public Map<K, V> b(j3.a aVar) throws IOException {
            j3.b bVarA0 = aVar.a0();
            if (bVarA0 == j3.b.NULL) {
                aVar.W();
                return null;
            }
            Map<K, V> mapA = this.f10655c.a();
            if (bVarA0 == j3.b.BEGIN_ARRAY) {
                aVar.a();
                while (aVar.u()) {
                    aVar.a();
                    K kB = this.f10653a.b(aVar);
                    if (mapA.put(kB, this.f10654b.b(aVar)) != null) {
                        throw new t("duplicate key: " + kB);
                    }
                    aVar.l();
                }
                aVar.l();
            } else {
                aVar.b();
                while (aVar.u()) {
                    e.f11586a.a(aVar);
                    K kB2 = this.f10653a.b(aVar);
                    if (mapA.put(kB2, this.f10654b.b(aVar)) != null) {
                        throw new t("duplicate key: " + kB2);
                    }
                }
                aVar.o();
            }
            return mapA;
        }

        @Override // com.google.gson.v
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public void d(j3.c cVar, Map<K, V> map) throws IOException {
            if (map == null) {
                cVar.F();
                return;
            }
            if (!MapTypeAdapterFactory.this.f10652h) {
                cVar.f();
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    cVar.y(String.valueOf(entry.getKey()));
                    this.f10654b.d(cVar, entry.getValue());
                }
                cVar.o();
                return;
            }
            ArrayList arrayList = new ArrayList(map.size());
            ArrayList arrayList2 = new ArrayList(map.size());
            int i8 = 0;
            boolean z8 = false;
            for (Map.Entry<K, V> entry2 : map.entrySet()) {
                l lVarC = this.f10653a.c(entry2.getKey());
                arrayList.add(lVarC);
                arrayList2.add(entry2.getValue());
                z8 |= lVarC.e() || lVarC.i();
            }
            if (!z8) {
                cVar.f();
                int size = arrayList.size();
                while (i8 < size) {
                    cVar.y(e((l) arrayList.get(i8)));
                    this.f10654b.d(cVar, arrayList2.get(i8));
                    i8++;
                }
                cVar.o();
                return;
            }
            cVar.e();
            int size2 = arrayList.size();
            while (i8 < size2) {
                cVar.e();
                k.b((l) arrayList.get(i8), cVar);
                this.f10654b.d(cVar, arrayList2.get(i8));
                cVar.l();
                i8++;
            }
            cVar.l();
        }
    }

    public MapTypeAdapterFactory(f3.c cVar, boolean z8) {
        this.f10651g = cVar;
        this.f10652h = z8;
    }

    private v<?> a(f fVar, Type type) {
        return (type == Boolean.TYPE || type == Boolean.class) ? TypeAdapters.f10699f : fVar.k(i3.a.b(type));
    }

    @Override // com.google.gson.w
    public <T> v<T> c(f fVar, i3.a<T> aVar) throws SecurityException {
        Type typeE = aVar.e();
        if (!Map.class.isAssignableFrom(aVar.c())) {
            return null;
        }
        Type[] typeArrJ = f3.b.j(typeE, f3.b.k(typeE));
        return new a(fVar, typeArrJ[0], a(fVar, typeArrJ[0]), typeArrJ[1], fVar.k(i3.a.b(typeArrJ[1])), this.f10651g.a(aVar));
    }
}
