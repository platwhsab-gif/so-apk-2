package com.bumptech.glide;

import android.content.Context;
import com.bumptech.glide.Glide;
import com.bumptech.glide.GlideExperiments;
import com.bumptech.glide.load.engine.Engine;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPoolAdapter;
import com.bumptech.glide.load.engine.bitmap_recycle.LruArrayPool;
import com.bumptech.glide.load.engine.bitmap_recycle.LruBitmapPool;
import com.bumptech.glide.load.engine.cache.DiskCache;
import com.bumptech.glide.load.engine.cache.InternalCacheDiskCacheFactory;
import com.bumptech.glide.load.engine.cache.LruResourceCache;
import com.bumptech.glide.load.engine.cache.MemoryCache;
import com.bumptech.glide.load.engine.cache.MemorySizeCalculator;
import com.bumptech.glide.load.engine.executor.GlideExecutor;
import com.bumptech.glide.manager.ConnectivityMonitorFactory;
import com.bumptech.glide.manager.DefaultConnectivityMonitorFactory;
import com.bumptech.glide.manager.RequestManagerRetriever;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class GlideBuilder {

    /* renamed from: c, reason: collision with root package name */
    private Engine f3203c;

    /* renamed from: d, reason: collision with root package name */
    private BitmapPool f3204d;

    /* renamed from: e, reason: collision with root package name */
    private ArrayPool f3205e;

    /* renamed from: f, reason: collision with root package name */
    private MemoryCache f3206f;

    /* renamed from: g, reason: collision with root package name */
    private GlideExecutor f3207g;

    /* renamed from: h, reason: collision with root package name */
    private GlideExecutor f3208h;

    /* renamed from: i, reason: collision with root package name */
    private DiskCache.Factory f3209i;

    /* renamed from: j, reason: collision with root package name */
    private MemorySizeCalculator f3210j;

    /* renamed from: k, reason: collision with root package name */
    private ConnectivityMonitorFactory f3211k;

    /* renamed from: n, reason: collision with root package name */
    private RequestManagerRetriever.RequestManagerFactory f3214n;

    /* renamed from: o, reason: collision with root package name */
    private GlideExecutor f3215o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f3216p;

    /* renamed from: q, reason: collision with root package name */
    private List<RequestListener<Object>> f3217q;

    /* renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, TransitionOptions<?, ?>> f3201a = new m.a();

    /* renamed from: b, reason: collision with root package name */
    private final GlideExperiments.a f3202b = new GlideExperiments.a();

    /* renamed from: l, reason: collision with root package name */
    private int f3212l = 4;

    /* renamed from: m, reason: collision with root package name */
    private Glide.RequestOptionsFactory f3213m = new a();

    public static final class LogRequestOrigins {
    }

    public static final class WaitForFramesAfterTrimMemory {
        private WaitForFramesAfterTrimMemory() {
        }
    }

    class a implements Glide.RequestOptionsFactory {
        a() {
        }

        @Override // com.bumptech.glide.Glide.RequestOptionsFactory
        public RequestOptions a() {
            return new RequestOptions();
        }
    }

    static final class b {
        b() {
        }
    }

    Glide a(Context context) {
        if (this.f3207g == null) {
            this.f3207g = GlideExecutor.g();
        }
        if (this.f3208h == null) {
            this.f3208h = GlideExecutor.e();
        }
        if (this.f3215o == null) {
            this.f3215o = GlideExecutor.c();
        }
        if (this.f3210j == null) {
            this.f3210j = new MemorySizeCalculator.Builder(context).a();
        }
        if (this.f3211k == null) {
            this.f3211k = new DefaultConnectivityMonitorFactory();
        }
        if (this.f3204d == null) {
            int iB = this.f3210j.b();
            if (iB > 0) {
                this.f3204d = new LruBitmapPool(iB);
            } else {
                this.f3204d = new BitmapPoolAdapter();
            }
        }
        if (this.f3205e == null) {
            this.f3205e = new LruArrayPool(this.f3210j.a());
        }
        if (this.f3206f == null) {
            this.f3206f = new LruResourceCache(this.f3210j.d());
        }
        if (this.f3209i == null) {
            this.f3209i = new InternalCacheDiskCacheFactory(context);
        }
        if (this.f3203c == null) {
            this.f3203c = new Engine(this.f3206f, this.f3209i, this.f3208h, this.f3207g, GlideExecutor.h(), this.f3215o, this.f3216p);
        }
        List<RequestListener<Object>> list = this.f3217q;
        this.f3217q = list == null ? Collections.emptyList() : Collections.unmodifiableList(list);
        GlideExperiments glideExperimentsB = this.f3202b.b();
        return new Glide(context, this.f3203c, this.f3206f, this.f3204d, this.f3205e, new RequestManagerRetriever(this.f3214n, glideExperimentsB), this.f3211k, this.f3212l, this.f3213m, this.f3201a, this.f3217q, glideExperimentsB);
    }

    void b(RequestManagerRetriever.RequestManagerFactory requestManagerFactory) {
        this.f3214n = requestManagerFactory;
    }
}
