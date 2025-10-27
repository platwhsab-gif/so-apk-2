package com.bumptech.glide.load.model;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.util.Preconditions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import w.e;

/* loaded from: classes.dex */
class a<Model, Data> implements ModelLoader<Model, Data> {

    /* renamed from: a, reason: collision with root package name */
    private final List<ModelLoader<Model, Data>> f3821a;

    /* renamed from: b, reason: collision with root package name */
    private final e<List<Throwable>> f3822b;

    /* renamed from: com.bumptech.glide.load.model.a$a, reason: collision with other inner class name */
    static class C0064a<Data> implements DataFetcher<Data>, DataFetcher.DataCallback<Data> {

        /* renamed from: g, reason: collision with root package name */
        private final List<DataFetcher<Data>> f3823g;

        /* renamed from: h, reason: collision with root package name */
        private final e<List<Throwable>> f3824h;

        /* renamed from: i, reason: collision with root package name */
        private int f3825i;

        /* renamed from: j, reason: collision with root package name */
        private Priority f3826j;

        /* renamed from: k, reason: collision with root package name */
        private DataFetcher.DataCallback<? super Data> f3827k;

        /* renamed from: l, reason: collision with root package name */
        private List<Throwable> f3828l;

        /* renamed from: m, reason: collision with root package name */
        private boolean f3829m;

        C0064a(List<DataFetcher<Data>> list, e<List<Throwable>> eVar) {
            this.f3824h = eVar;
            Preconditions.c(list);
            this.f3823g = list;
            this.f3825i = 0;
        }

        private void g() {
            if (this.f3829m) {
                return;
            }
            if (this.f3825i < this.f3823g.size() - 1) {
                this.f3825i++;
                f(this.f3826j, this.f3827k);
            } else {
                Preconditions.d(this.f3828l);
                this.f3827k.c(new GlideException("Fetch failed", new ArrayList(this.f3828l)));
            }
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public Class<Data> a() {
            return this.f3823g.get(0).a();
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public void b() {
            List<Throwable> list = this.f3828l;
            if (list != null) {
                this.f3824h.a(list);
            }
            this.f3828l = null;
            Iterator<DataFetcher<Data>> it = this.f3823g.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }

        @Override // com.bumptech.glide.load.data.DataFetcher.DataCallback
        public void c(Exception exc) {
            ((List) Preconditions.d(this.f3828l)).add(exc);
            g();
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public void cancel() {
            this.f3829m = true;
            Iterator<DataFetcher<Data>> it = this.f3823g.iterator();
            while (it.hasNext()) {
                it.next().cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.DataFetcher.DataCallback
        public void d(Data data) {
            if (data != null) {
                this.f3827k.d(data);
            } else {
                g();
            }
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public DataSource e() {
            return this.f3823g.get(0).e();
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public void f(Priority priority, DataFetcher.DataCallback<? super Data> dataCallback) {
            this.f3826j = priority;
            this.f3827k = dataCallback;
            this.f3828l = this.f3824h.b();
            this.f3823g.get(this.f3825i).f(priority, this);
            if (this.f3829m) {
                cancel();
            }
        }
    }

    a(List<ModelLoader<Model, Data>> list, e<List<Throwable>> eVar) {
        this.f3821a = list;
        this.f3822b = eVar;
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    public boolean a(Model model) {
        Iterator<ModelLoader<Model, Data>> it = this.f3821a.iterator();
        while (it.hasNext()) {
            if (it.next().a(model)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    public ModelLoader.LoadData<Data> b(Model model, int i8, int i9, Options options) {
        ModelLoader.LoadData<Data> loadDataB;
        int size = this.f3821a.size();
        ArrayList arrayList = new ArrayList(size);
        Key key = null;
        for (int i10 = 0; i10 < size; i10++) {
            ModelLoader<Model, Data> modelLoader = this.f3821a.get(i10);
            if (modelLoader.a(model) && (loadDataB = modelLoader.b(model, i8, i9, options)) != null) {
                key = loadDataB.f3787a;
                arrayList.add(loadDataB.f3789c);
            }
        }
        if (arrayList.isEmpty() || key == null) {
            return null;
        }
        return new ModelLoader.LoadData<>(key, new C0064a(arrayList, this.f3822b));
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.f3821a.toArray()) + '}';
    }
}
