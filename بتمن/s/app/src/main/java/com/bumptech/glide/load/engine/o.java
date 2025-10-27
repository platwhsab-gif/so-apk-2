package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.engine.DataFetcherGenerator;
import com.bumptech.glide.load.model.ModelLoader;
import java.io.File;
import java.util.List;

/* loaded from: classes.dex */
class o implements DataFetcherGenerator, DataFetcher.DataCallback<Object> {

    /* renamed from: g, reason: collision with root package name */
    private final DataFetcherGenerator.FetcherReadyCallback f3702g;

    /* renamed from: h, reason: collision with root package name */
    private final f<?> f3703h;

    /* renamed from: i, reason: collision with root package name */
    private int f3704i;

    /* renamed from: j, reason: collision with root package name */
    private int f3705j = -1;

    /* renamed from: k, reason: collision with root package name */
    private Key f3706k;

    /* renamed from: l, reason: collision with root package name */
    private List<ModelLoader<File, ?>> f3707l;

    /* renamed from: m, reason: collision with root package name */
    private int f3708m;

    /* renamed from: n, reason: collision with root package name */
    private volatile ModelLoader.LoadData<?> f3709n;

    /* renamed from: o, reason: collision with root package name */
    private File f3710o;

    /* renamed from: p, reason: collision with root package name */
    private p f3711p;

    o(f<?> fVar, DataFetcherGenerator.FetcherReadyCallback fetcherReadyCallback) {
        this.f3703h = fVar;
        this.f3702g = fetcherReadyCallback;
    }

    private boolean a() {
        return this.f3708m < this.f3707l.size();
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator
    public boolean b() {
        List<Key> listC = this.f3703h.c();
        boolean z8 = false;
        if (listC.isEmpty()) {
            return false;
        }
        List<Class<?>> listM = this.f3703h.m();
        if (listM.isEmpty()) {
            if (File.class.equals(this.f3703h.q())) {
                return false;
            }
            throw new IllegalStateException("Failed to find any load path from " + this.f3703h.i() + " to " + this.f3703h.q());
        }
        while (true) {
            if (this.f3707l != null && a()) {
                this.f3709n = null;
                while (!z8 && a()) {
                    List<ModelLoader<File, ?>> list = this.f3707l;
                    int i8 = this.f3708m;
                    this.f3708m = i8 + 1;
                    this.f3709n = list.get(i8).b(this.f3710o, this.f3703h.s(), this.f3703h.f(), this.f3703h.k());
                    if (this.f3709n != null && this.f3703h.t(this.f3709n.f3789c.a())) {
                        this.f3709n.f3789c.f(this.f3703h.l(), this);
                        z8 = true;
                    }
                }
                return z8;
            }
            int i9 = this.f3705j + 1;
            this.f3705j = i9;
            if (i9 >= listM.size()) {
                int i10 = this.f3704i + 1;
                this.f3704i = i10;
                if (i10 >= listC.size()) {
                    return false;
                }
                this.f3705j = 0;
            }
            Key key = listC.get(this.f3704i);
            Class<?> cls = listM.get(this.f3705j);
            this.f3711p = new p(this.f3703h.b(), key, this.f3703h.o(), this.f3703h.s(), this.f3703h.f(), this.f3703h.r(cls), cls, this.f3703h.k());
            File fileB = this.f3703h.d().b(this.f3711p);
            this.f3710o = fileB;
            if (fileB != null) {
                this.f3706k = key;
                this.f3707l = this.f3703h.j(fileB);
                this.f3708m = 0;
            }
        }
    }

    @Override // com.bumptech.glide.load.data.DataFetcher.DataCallback
    public void c(Exception exc) {
        this.f3702g.a(this.f3711p, exc, this.f3709n.f3789c, DataSource.RESOURCE_DISK_CACHE);
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator
    public void cancel() {
        ModelLoader.LoadData<?> loadData = this.f3709n;
        if (loadData != null) {
            loadData.f3789c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.DataFetcher.DataCallback
    public void d(Object obj) {
        this.f3702g.f(this.f3706k, obj, this.f3709n.f3789c, DataSource.RESOURCE_DISK_CACHE, this.f3711p);
    }
}
