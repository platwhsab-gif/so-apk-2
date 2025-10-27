package com.bumptech.glide.load.model;

import com.bumptech.glide.Registry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import w.e;

/* loaded from: classes.dex */
public class ModelLoaderRegistry {

    /* renamed from: a, reason: collision with root package name */
    private final MultiModelLoaderFactory f3790a;

    /* renamed from: b, reason: collision with root package name */
    private final a f3791b;

    private static class a {

        /* renamed from: a, reason: collision with root package name */
        private final Map<Class<?>, C0063a<?>> f3792a = new HashMap();

        /* renamed from: com.bumptech.glide.load.model.ModelLoaderRegistry$a$a, reason: collision with other inner class name */
        private static class C0063a<Model> {

            /* renamed from: a, reason: collision with root package name */
            final List<ModelLoader<Model, ?>> f3793a;

            public C0063a(List<ModelLoader<Model, ?>> list) {
                this.f3793a = list;
            }
        }

        a() {
        }

        public void a() {
            this.f3792a.clear();
        }

        public <Model> List<ModelLoader<Model, ?>> b(Class<Model> cls) {
            C0063a<?> c0063a = this.f3792a.get(cls);
            if (c0063a == null) {
                return null;
            }
            return (List<ModelLoader<Model, ?>>) c0063a.f3793a;
        }

        public <Model> void c(Class<Model> cls, List<ModelLoader<Model, ?>> list) {
            if (this.f3792a.put(cls, new C0063a<>(list)) == null) {
                return;
            }
            throw new IllegalStateException("Already cached loaders for model: " + cls);
        }
    }

    private ModelLoaderRegistry(MultiModelLoaderFactory multiModelLoaderFactory) {
        this.f3791b = new a();
        this.f3790a = multiModelLoaderFactory;
    }

    public ModelLoaderRegistry(e<List<Throwable>> eVar) {
        this(new MultiModelLoaderFactory(eVar));
    }

    private static <A> Class<A> b(A a9) {
        return (Class<A>) a9.getClass();
    }

    private synchronized <A> List<ModelLoader<A, ?>> e(Class<A> cls) {
        List<ModelLoader<A, ?>> listB;
        listB = this.f3791b.b(cls);
        if (listB == null) {
            listB = Collections.unmodifiableList(this.f3790a.e(cls));
            this.f3791b.c(cls, listB);
        }
        return listB;
    }

    private <Model, Data> void g(List<ModelLoaderFactory<? extends Model, ? extends Data>> list) {
        Iterator<ModelLoaderFactory<? extends Model, ? extends Data>> it = list.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    public synchronized <Model, Data> void a(Class<Model> cls, Class<Data> cls2, ModelLoaderFactory<? extends Model, ? extends Data> modelLoaderFactory) {
        this.f3790a.b(cls, cls2, modelLoaderFactory);
        this.f3791b.a();
    }

    public synchronized List<Class<?>> c(Class<?> cls) {
        return this.f3790a.g(cls);
    }

    public <A> List<ModelLoader<A, ?>> d(A a9) {
        List<ModelLoader<A, ?>> listE = e(b(a9));
        if (listE.isEmpty()) {
            throw new Registry.NoModelLoaderAvailableException(a9);
        }
        int size = listE.size();
        List<ModelLoader<A, ?>> listEmptyList = Collections.emptyList();
        boolean z8 = true;
        for (int i8 = 0; i8 < size; i8++) {
            ModelLoader<A, ?> modelLoader = listE.get(i8);
            if (modelLoader.a(a9)) {
                if (z8) {
                    listEmptyList = new ArrayList<>(size - i8);
                    z8 = false;
                }
                listEmptyList.add(modelLoader);
            }
        }
        if (listEmptyList.isEmpty()) {
            throw new Registry.NoModelLoaderAvailableException(a9, listE);
        }
        return listEmptyList;
    }

    public synchronized <Model, Data> void f(Class<Model> cls, Class<Data> cls2, ModelLoaderFactory<? extends Model, ? extends Data> modelLoaderFactory) {
        g(this.f3790a.j(cls, cls2, modelLoaderFactory));
        this.f3791b.a();
    }
}
