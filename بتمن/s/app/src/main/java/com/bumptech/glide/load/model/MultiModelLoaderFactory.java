package com.bumptech.glide.load.model;

import com.bumptech.glide.Registry;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.util.Preconditions;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import w.e;

/* loaded from: classes.dex */
public class MultiModelLoaderFactory {

    /* renamed from: e, reason: collision with root package name */
    private static final c f3794e = new c();

    /* renamed from: f, reason: collision with root package name */
    private static final ModelLoader<Object, Object> f3795f = new a();

    /* renamed from: a, reason: collision with root package name */
    private final List<b<?, ?>> f3796a;

    /* renamed from: b, reason: collision with root package name */
    private final c f3797b;

    /* renamed from: c, reason: collision with root package name */
    private final Set<b<?, ?>> f3798c;

    /* renamed from: d, reason: collision with root package name */
    private final e<List<Throwable>> f3799d;

    private static class a implements ModelLoader<Object, Object> {
        a() {
        }

        @Override // com.bumptech.glide.load.model.ModelLoader
        public boolean a(Object obj) {
            return false;
        }

        @Override // com.bumptech.glide.load.model.ModelLoader
        public ModelLoader.LoadData<Object> b(Object obj, int i8, int i9, Options options) {
            return null;
        }
    }

    private static class b<Model, Data> {

        /* renamed from: a, reason: collision with root package name */
        private final Class<Model> f3800a;

        /* renamed from: b, reason: collision with root package name */
        final Class<Data> f3801b;

        /* renamed from: c, reason: collision with root package name */
        final ModelLoaderFactory<? extends Model, ? extends Data> f3802c;

        public b(Class<Model> cls, Class<Data> cls2, ModelLoaderFactory<? extends Model, ? extends Data> modelLoaderFactory) {
            this.f3800a = cls;
            this.f3801b = cls2;
            this.f3802c = modelLoaderFactory;
        }

        public boolean a(Class<?> cls) {
            return this.f3800a.isAssignableFrom(cls);
        }

        public boolean b(Class<?> cls, Class<?> cls2) {
            return a(cls) && this.f3801b.isAssignableFrom(cls2);
        }
    }

    static class c {
        c() {
        }

        public <Model, Data> com.bumptech.glide.load.model.a<Model, Data> a(List<ModelLoader<Model, Data>> list, e<List<Throwable>> eVar) {
            return new com.bumptech.glide.load.model.a<>(list, eVar);
        }
    }

    public MultiModelLoaderFactory(e<List<Throwable>> eVar) {
        this(eVar, f3794e);
    }

    MultiModelLoaderFactory(e<List<Throwable>> eVar, c cVar) {
        this.f3796a = new ArrayList();
        this.f3798c = new HashSet();
        this.f3799d = eVar;
        this.f3797b = cVar;
    }

    private <Model, Data> void a(Class<Model> cls, Class<Data> cls2, ModelLoaderFactory<? extends Model, ? extends Data> modelLoaderFactory, boolean z8) {
        b<?, ?> bVar = new b<>(cls, cls2, modelLoaderFactory);
        List<b<?, ?>> list = this.f3796a;
        list.add(z8 ? list.size() : 0, bVar);
    }

    private <Model, Data> ModelLoader<Model, Data> c(b<?, ?> bVar) {
        return (ModelLoader) Preconditions.d(bVar.f3802c.c(this));
    }

    private static <Model, Data> ModelLoader<Model, Data> f() {
        return (ModelLoader<Model, Data>) f3795f;
    }

    private <Model, Data> ModelLoaderFactory<Model, Data> h(b<?, ?> bVar) {
        return (ModelLoaderFactory<Model, Data>) bVar.f3802c;
    }

    synchronized <Model, Data> void b(Class<Model> cls, Class<Data> cls2, ModelLoaderFactory<? extends Model, ? extends Data> modelLoaderFactory) {
        a(cls, cls2, modelLoaderFactory, true);
    }

    public synchronized <Model, Data> ModelLoader<Model, Data> d(Class<Model> cls, Class<Data> cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z8 = false;
            for (b<?, ?> bVar : this.f3796a) {
                if (this.f3798c.contains(bVar)) {
                    z8 = true;
                } else if (bVar.b(cls, cls2)) {
                    this.f3798c.add(bVar);
                    arrayList.add(c(bVar));
                    this.f3798c.remove(bVar);
                }
            }
            if (arrayList.size() > 1) {
                return this.f3797b.a(arrayList, this.f3799d);
            }
            if (arrayList.size() == 1) {
                return (ModelLoader) arrayList.get(0);
            }
            if (!z8) {
                throw new Registry.NoModelLoaderAvailableException((Class<?>) cls, (Class<?>) cls2);
            }
            return f();
        } catch (Throwable th) {
            this.f3798c.clear();
            throw th;
        }
    }

    synchronized <Model> List<ModelLoader<Model, ?>> e(Class<Model> cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (b<?, ?> bVar : this.f3796a) {
                if (!this.f3798c.contains(bVar) && bVar.a(cls)) {
                    this.f3798c.add(bVar);
                    arrayList.add(c(bVar));
                    this.f3798c.remove(bVar);
                }
            }
        } catch (Throwable th) {
            this.f3798c.clear();
            throw th;
        }
        return arrayList;
    }

    synchronized List<Class<?>> g(Class<?> cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (b<?, ?> bVar : this.f3796a) {
            if (!arrayList.contains(bVar.f3801b) && bVar.a(cls)) {
                arrayList.add(bVar.f3801b);
            }
        }
        return arrayList;
    }

    synchronized <Model, Data> List<ModelLoaderFactory<? extends Model, ? extends Data>> i(Class<Model> cls, Class<Data> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<b<?, ?>> it = this.f3796a.iterator();
        while (it.hasNext()) {
            b<?, ?> next = it.next();
            if (next.b(cls, cls2)) {
                it.remove();
                arrayList.add(h(next));
            }
        }
        return arrayList;
    }

    synchronized <Model, Data> List<ModelLoaderFactory<? extends Model, ? extends Data>> j(Class<Model> cls, Class<Data> cls2, ModelLoaderFactory<? extends Model, ? extends Data> modelLoaderFactory) {
        List<ModelLoaderFactory<? extends Model, ? extends Data>> listI;
        listI = i(cls, cls2);
        b(cls, cls2, modelLoaderFactory);
        return listI;
    }
}
