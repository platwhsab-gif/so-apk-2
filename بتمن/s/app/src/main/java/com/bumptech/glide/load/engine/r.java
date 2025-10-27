package com.bumptech.glide.load.engine;

import android.util.Log;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.engine.DataFetcherGenerator;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.util.LogTime;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
class r implements DataFetcherGenerator, DataFetcherGenerator.FetcherReadyCallback {

    /* renamed from: g, reason: collision with root package name */
    private final f<?> f3728g;

    /* renamed from: h, reason: collision with root package name */
    private final DataFetcherGenerator.FetcherReadyCallback f3729h;

    /* renamed from: i, reason: collision with root package name */
    private int f3730i;

    /* renamed from: j, reason: collision with root package name */
    private c f3731j;

    /* renamed from: k, reason: collision with root package name */
    private Object f3732k;

    /* renamed from: l, reason: collision with root package name */
    private volatile ModelLoader.LoadData<?> f3733l;

    /* renamed from: m, reason: collision with root package name */
    private d f3734m;

    class a implements DataFetcher.DataCallback<Object> {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ ModelLoader.LoadData f3735g;

        a(ModelLoader.LoadData loadData) {
            this.f3735g = loadData;
        }

        @Override // com.bumptech.glide.load.data.DataFetcher.DataCallback
        public void c(Exception exc) {
            if (r.this.g(this.f3735g)) {
                r.this.i(this.f3735g, exc);
            }
        }

        @Override // com.bumptech.glide.load.data.DataFetcher.DataCallback
        public void d(Object obj) {
            if (r.this.g(this.f3735g)) {
                r.this.h(this.f3735g, obj);
            }
        }
    }

    r(f<?> fVar, DataFetcherGenerator.FetcherReadyCallback fetcherReadyCallback) {
        this.f3728g = fVar;
        this.f3729h = fetcherReadyCallback;
    }

    private void d(Object obj) {
        long jB = LogTime.b();
        try {
            Encoder<X> encoderP = this.f3728g.p(obj);
            e eVar = new e(encoderP, obj, this.f3728g.k());
            this.f3734m = new d(this.f3733l.f3787a, this.f3728g.o());
            this.f3728g.d().a(this.f3734m, eVar);
            if (Log.isLoggable("SourceGenerator", 2)) {
                Log.v("SourceGenerator", "Finished encoding source to cache, key: " + this.f3734m + ", data: " + obj + ", encoder: " + encoderP + ", duration: " + LogTime.a(jB));
            }
            this.f3733l.f3789c.b();
            this.f3731j = new c(Collections.singletonList(this.f3733l.f3787a), this.f3728g, this);
        } catch (Throwable th) {
            this.f3733l.f3789c.b();
            throw th;
        }
    }

    private boolean e() {
        return this.f3730i < this.f3728g.g().size();
    }

    private void j(ModelLoader.LoadData<?> loadData) {
        this.f3733l.f3789c.f(this.f3728g.l(), new a(loadData));
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator.FetcherReadyCallback
    public void a(Key key, Exception exc, DataFetcher<?> dataFetcher, DataSource dataSource) {
        this.f3729h.a(key, exc, dataFetcher, this.f3733l.f3789c.e());
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator
    public boolean b() {
        Object obj = this.f3732k;
        if (obj != null) {
            this.f3732k = null;
            d(obj);
        }
        c cVar = this.f3731j;
        if (cVar != null && cVar.b()) {
            return true;
        }
        this.f3731j = null;
        this.f3733l = null;
        boolean z8 = false;
        while (!z8 && e()) {
            List<ModelLoader.LoadData<?>> listG = this.f3728g.g();
            int i8 = this.f3730i;
            this.f3730i = i8 + 1;
            this.f3733l = listG.get(i8);
            if (this.f3733l != null && (this.f3728g.e().c(this.f3733l.f3789c.e()) || this.f3728g.t(this.f3733l.f3789c.a()))) {
                j(this.f3733l);
                z8 = true;
            }
        }
        return z8;
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator.FetcherReadyCallback
    public void c() {
        throw new UnsupportedOperationException();
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator
    public void cancel() {
        ModelLoader.LoadData<?> loadData = this.f3733l;
        if (loadData != null) {
            loadData.f3789c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator.FetcherReadyCallback
    public void f(Key key, Object obj, DataFetcher<?> dataFetcher, DataSource dataSource, Key key2) {
        this.f3729h.f(key, obj, dataFetcher, this.f3733l.f3789c.e(), key);
    }

    boolean g(ModelLoader.LoadData<?> loadData) {
        ModelLoader.LoadData<?> loadData2 = this.f3733l;
        return loadData2 != null && loadData2 == loadData;
    }

    void h(ModelLoader.LoadData<?> loadData, Object obj) {
        DiskCacheStrategy diskCacheStrategyE = this.f3728g.e();
        if (obj != null && diskCacheStrategyE.c(loadData.f3789c.e())) {
            this.f3732k = obj;
            this.f3729h.c();
        } else {
            DataFetcherGenerator.FetcherReadyCallback fetcherReadyCallback = this.f3729h;
            Key key = loadData.f3787a;
            DataFetcher<?> dataFetcher = loadData.f3789c;
            fetcherReadyCallback.f(key, obj, dataFetcher, dataFetcher.e(), this.f3734m);
        }
    }

    void i(ModelLoader.LoadData<?> loadData, Exception exc) {
        DataFetcherGenerator.FetcherReadyCallback fetcherReadyCallback = this.f3729h;
        d dVar = this.f3734m;
        DataFetcher<?> dataFetcher = loadData.f3789c;
        fetcherReadyCallback.a(dVar, exc, dataFetcher, dataFetcher.e());
    }
}
