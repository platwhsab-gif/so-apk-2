package com.google.gson.internal.bind;

import com.google.gson.f;
import com.google.gson.v;
import com.google.gson.w;
import f3.h;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class CollectionTypeAdapterFactory implements w {

    /* renamed from: g, reason: collision with root package name */
    private final f3.c f10645g;

    private static final class a<E> extends v<Collection<E>> {

        /* renamed from: a, reason: collision with root package name */
        private final v<E> f10646a;

        /* renamed from: b, reason: collision with root package name */
        private final h<? extends Collection<E>> f10647b;

        public a(f fVar, Type type, v<E> vVar, h<? extends Collection<E>> hVar) {
            this.f10646a = new c(fVar, vVar, type);
            this.f10647b = hVar;
        }

        @Override // com.google.gson.v
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Collection<E> b(j3.a aVar) throws IOException {
            if (aVar.a0() == j3.b.NULL) {
                aVar.W();
                return null;
            }
            Collection<E> collectionA = this.f10647b.a();
            aVar.a();
            while (aVar.u()) {
                collectionA.add(this.f10646a.b(aVar));
            }
            aVar.l();
            return collectionA;
        }

        @Override // com.google.gson.v
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j3.c cVar, Collection<E> collection) throws IOException {
            if (collection == null) {
                cVar.F();
                return;
            }
            cVar.e();
            Iterator<E> it = collection.iterator();
            while (it.hasNext()) {
                this.f10646a.d(cVar, it.next());
            }
            cVar.l();
        }
    }

    public CollectionTypeAdapterFactory(f3.c cVar) {
        this.f10645g = cVar;
    }

    @Override // com.google.gson.w
    public <T> v<T> c(f fVar, i3.a<T> aVar) {
        Type typeE = aVar.e();
        Class<? super T> clsC = aVar.c();
        if (!Collection.class.isAssignableFrom(clsC)) {
            return null;
        }
        Type typeH = f3.b.h(typeE, clsC);
        return new a(fVar, typeH, fVar.k(i3.a.b(typeH)), this.f10645g.a(aVar));
    }
}
