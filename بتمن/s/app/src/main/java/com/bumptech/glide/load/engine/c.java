package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.engine.DataFetcherGenerator;
import com.bumptech.glide.load.model.ModelLoader;
import java.io.File;
import java.util.List;

/* loaded from: classes.dex */
class c implements DataFetcherGenerator, DataFetcher.DataCallback<Object> {

    /* renamed from: g, reason: collision with root package name */
    private final List<Key> f3535g;

    /* renamed from: h, reason: collision with root package name */
    private final f<?> f3536h;

    /* renamed from: i, reason: collision with root package name */
    private final DataFetcherGenerator.FetcherReadyCallback f3537i;

    /* renamed from: j, reason: collision with root package name */
    private int f3538j;

    /* renamed from: k, reason: collision with root package name */
    private Key f3539k;

    /* renamed from: l, reason: collision with root package name */
    private List<ModelLoader<File, ?>> f3540l;

    /* renamed from: m, reason: collision with root package name */
    private int f3541m;

    /* renamed from: n, reason: collision with root package name */
    private volatile ModelLoader.LoadData<?> f3542n;

    /* renamed from: o, reason: collision with root package name */
    private File f3543o;

    c(f<?> fVar, DataFetcherGenerator.FetcherReadyCallback fetcherReadyCallback) {
        this(fVar.c(), fVar, fetcherReadyCallback);
    }

    c(List<Key> list, f<?> fVar, DataFetcherGenerator.FetcherReadyCallback fetcherReadyCallback) {
        this.f3538j = -1;
        this.f3535g = list;
        this.f3536h = fVar;
        this.f3537i = fetcherReadyCallback;
    }

    private boolean a() {
        return this.f3541m < this.f3540l.size();
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator
    public boolean b() {
        while (true) {
            boolean z8 = false;
            if (this.f3540l != null && a()) {
                this.f3542n = null;
                while (!z8 && a()) {
                    List<ModelLoader<File, ?>> list = this.f3540l;
                    int i8 = this.f3541m;
                    this.f3541m = i8 + 1;
                    this.f3542n = list.get(i8).b(this.f3543o, this.f3536h.s(), this.f3536h.f(), this.f3536h.k());
                    if (this.f3542n != null && this.f3536h.t(this.f3542n.f3789c.a())) {
                        this.f3542n.f3789c.f(this.f3536h.l(), this);
                        z8 = true;
                    }
                }
                return z8;
            }
            int i9 = this.f3538j + 1;
            this.f3538j = i9;
            if (i9 >= this.f3535g.size()) {
                return false;
            }
            Key key = this.f3535g.get(this.f3538j);
            File fileB = this.f3536h.d().b(new d(key, this.f3536h.o()));
            this.f3543o = fileB;
            if (fileB != null) {
                this.f3539k = key;
                this.f3540l = this.f3536h.j(fileB);
                this.f3541m = 0;
            }
        }
    }

    @Override // com.bumptech.glide.load.data.DataFetcher.DataCallback
    public void c(Exception exc) {
        this.f3537i.a(this.f3539k, exc, this.f3542n.f3789c, DataSource.DATA_DISK_CACHE);
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator
    public void cancel() {
        ModelLoader.LoadData<?> loadData = this.f3542n;
        if (loadData != null) {
            loadData.f3789c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.DataFetcher.DataCallback
    public void d(Object obj) {
        this.f3537i.f(this.f3539k, obj, this.f3542n.f3789c, DataSource.DATA_DISK_CACHE, this.f3539k);
    }
}
