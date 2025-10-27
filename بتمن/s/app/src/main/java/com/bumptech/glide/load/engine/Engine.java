package com.bumptech.glide.load.engine;

import android.util.Log;
import com.bumptech.glide.GlideContext;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.cache.DiskCache;
import com.bumptech.glide.load.engine.cache.DiskCacheAdapter;
import com.bumptech.glide.load.engine.cache.MemoryCache;
import com.bumptech.glide.load.engine.executor.GlideExecutor;
import com.bumptech.glide.load.engine.g;
import com.bumptech.glide.load.engine.l;
import com.bumptech.glide.request.ResourceCallback;
import com.bumptech.glide.util.LogTime;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.pool.FactoryPools;
import java.util.Map;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class Engine implements i, MemoryCache.ResourceRemovedListener, l.a {

    /* renamed from: i, reason: collision with root package name */
    private static final boolean f3438i = Log.isLoggable("Engine", 2);

    /* renamed from: a, reason: collision with root package name */
    private final m f3439a;

    /* renamed from: b, reason: collision with root package name */
    private final k f3440b;

    /* renamed from: c, reason: collision with root package name */
    private final MemoryCache f3441c;

    /* renamed from: d, reason: collision with root package name */
    private final b f3442d;

    /* renamed from: e, reason: collision with root package name */
    private final q f3443e;

    /* renamed from: f, reason: collision with root package name */
    private final c f3444f;

    /* renamed from: g, reason: collision with root package name */
    private final a f3445g;

    /* renamed from: h, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.a f3446h;

    public class LoadStatus {

        /* renamed from: a, reason: collision with root package name */
        private final h<?> f3447a;

        /* renamed from: b, reason: collision with root package name */
        private final ResourceCallback f3448b;

        LoadStatus(ResourceCallback resourceCallback, h<?> hVar) {
            this.f3448b = resourceCallback;
            this.f3447a = hVar;
        }

        public void a() {
            synchronized (Engine.this) {
                this.f3447a.r(this.f3448b);
            }
        }
    }

    static class a {

        /* renamed from: a, reason: collision with root package name */
        final g.e f3450a;

        /* renamed from: b, reason: collision with root package name */
        final w.e<g<?>> f3451b = FactoryPools.d(150, new C0055a());

        /* renamed from: c, reason: collision with root package name */
        private int f3452c;

        /* renamed from: com.bumptech.glide.load.engine.Engine$a$a, reason: collision with other inner class name */
        class C0055a implements FactoryPools.Factory<g<?>> {
            C0055a() {
            }

            @Override // com.bumptech.glide.util.pool.FactoryPools.Factory
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public g<?> a() {
                a aVar = a.this;
                return new g<>(aVar.f3450a, aVar.f3451b);
            }
        }

        a(g.e eVar) {
            this.f3450a = eVar;
        }

        <R> g<R> a(GlideContext glideContext, Object obj, j jVar, Key key, int i8, int i9, Class<?> cls, Class<R> cls2, Priority priority, DiskCacheStrategy diskCacheStrategy, Map<Class<?>, Transformation<?>> map, boolean z8, boolean z9, boolean z10, Options options, g.b<R> bVar) {
            g gVar = (g) Preconditions.d(this.f3451b.b());
            int i10 = this.f3452c;
            this.f3452c = i10 + 1;
            return gVar.t(glideContext, obj, jVar, key, i8, i9, cls, cls2, priority, diskCacheStrategy, map, z8, z9, z10, options, bVar, i10);
        }
    }

    static class b {

        /* renamed from: a, reason: collision with root package name */
        final GlideExecutor f3454a;

        /* renamed from: b, reason: collision with root package name */
        final GlideExecutor f3455b;

        /* renamed from: c, reason: collision with root package name */
        final GlideExecutor f3456c;

        /* renamed from: d, reason: collision with root package name */
        final GlideExecutor f3457d;

        /* renamed from: e, reason: collision with root package name */
        final i f3458e;

        /* renamed from: f, reason: collision with root package name */
        final l.a f3459f;

        /* renamed from: g, reason: collision with root package name */
        final w.e<h<?>> f3460g = FactoryPools.d(150, new a());

        class a implements FactoryPools.Factory<h<?>> {
            a() {
            }

            @Override // com.bumptech.glide.util.pool.FactoryPools.Factory
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public h<?> a() {
                b bVar = b.this;
                return new h<>(bVar.f3454a, bVar.f3455b, bVar.f3456c, bVar.f3457d, bVar.f3458e, bVar.f3459f, bVar.f3460g);
            }
        }

        b(GlideExecutor glideExecutor, GlideExecutor glideExecutor2, GlideExecutor glideExecutor3, GlideExecutor glideExecutor4, i iVar, l.a aVar) {
            this.f3454a = glideExecutor;
            this.f3455b = glideExecutor2;
            this.f3456c = glideExecutor3;
            this.f3457d = glideExecutor4;
            this.f3458e = iVar;
            this.f3459f = aVar;
        }

        <R> h<R> a(Key key, boolean z8, boolean z9, boolean z10, boolean z11) {
            return ((h) Preconditions.d(this.f3460g.b())).l(key, z8, z9, z10, z11);
        }
    }

    private static class c implements g.e {

        /* renamed from: a, reason: collision with root package name */
        private final DiskCache.Factory f3462a;

        /* renamed from: b, reason: collision with root package name */
        private volatile DiskCache f3463b;

        c(DiskCache.Factory factory) {
            this.f3462a = factory;
        }

        @Override // com.bumptech.glide.load.engine.g.e
        public DiskCache a() {
            if (this.f3463b == null) {
                synchronized (this) {
                    if (this.f3463b == null) {
                        this.f3463b = this.f3462a.a();
                    }
                    if (this.f3463b == null) {
                        this.f3463b = new DiskCacheAdapter();
                    }
                }
            }
            return this.f3463b;
        }
    }

    Engine(MemoryCache memoryCache, DiskCache.Factory factory, GlideExecutor glideExecutor, GlideExecutor glideExecutor2, GlideExecutor glideExecutor3, GlideExecutor glideExecutor4, m mVar, k kVar, com.bumptech.glide.load.engine.a aVar, b bVar, a aVar2, q qVar, boolean z8) {
        this.f3441c = memoryCache;
        c cVar = new c(factory);
        this.f3444f = cVar;
        com.bumptech.glide.load.engine.a aVar3 = aVar == null ? new com.bumptech.glide.load.engine.a(z8) : aVar;
        this.f3446h = aVar3;
        aVar3.f(this);
        this.f3440b = kVar == null ? new k() : kVar;
        this.f3439a = mVar == null ? new m() : mVar;
        this.f3442d = bVar == null ? new b(glideExecutor, glideExecutor2, glideExecutor3, glideExecutor4, this, this) : bVar;
        this.f3445g = aVar2 == null ? new a(cVar) : aVar2;
        this.f3443e = qVar == null ? new q() : qVar;
        memoryCache.e(this);
    }

    public Engine(MemoryCache memoryCache, DiskCache.Factory factory, GlideExecutor glideExecutor, GlideExecutor glideExecutor2, GlideExecutor glideExecutor3, GlideExecutor glideExecutor4, boolean z8) {
        this(memoryCache, factory, glideExecutor, glideExecutor2, glideExecutor3, glideExecutor4, null, null, null, null, null, null, z8);
    }

    private l<?> e(Key key) {
        Resource<?> resourceD = this.f3441c.d(key);
        if (resourceD == null) {
            return null;
        }
        return resourceD instanceof l ? (l) resourceD : new l<>(resourceD, true, true, key, this);
    }

    private l<?> g(Key key) {
        l<?> lVarE = this.f3446h.e(key);
        if (lVarE != null) {
            lVarE.a();
        }
        return lVarE;
    }

    private l<?> h(Key key) {
        l<?> lVarE = e(key);
        if (lVarE != null) {
            lVarE.a();
            this.f3446h.a(key, lVarE);
        }
        return lVarE;
    }

    private l<?> i(j jVar, boolean z8, long j8) {
        if (!z8) {
            return null;
        }
        l<?> lVarG = g(jVar);
        if (lVarG != null) {
            if (f3438i) {
                j("Loaded resource from active resources", j8, jVar);
            }
            return lVarG;
        }
        l<?> lVarH = h(jVar);
        if (lVarH == null) {
            return null;
        }
        if (f3438i) {
            j("Loaded resource from cache", j8, jVar);
        }
        return lVarH;
    }

    private static void j(String str, long j8, Key key) {
        Log.v("Engine", str + " in " + LogTime.a(j8) + "ms, key: " + key);
    }

    private <R> LoadStatus l(GlideContext glideContext, Object obj, Key key, int i8, int i9, Class<?> cls, Class<R> cls2, Priority priority, DiskCacheStrategy diskCacheStrategy, Map<Class<?>, Transformation<?>> map, boolean z8, boolean z9, Options options, boolean z10, boolean z11, boolean z12, boolean z13, ResourceCallback resourceCallback, Executor executor, j jVar, long j8) {
        h<?> hVarA = this.f3439a.a(jVar, z13);
        if (hVarA != null) {
            hVarA.b(resourceCallback, executor);
            if (f3438i) {
                j("Added to existing load", j8, jVar);
            }
            return new LoadStatus(resourceCallback, hVarA);
        }
        h<R> hVarA2 = this.f3442d.a(jVar, z10, z11, z12, z13);
        g<R> gVarA = this.f3445g.a(glideContext, obj, jVar, key, i8, i9, cls, cls2, priority, diskCacheStrategy, map, z8, z9, z13, options, hVarA2);
        this.f3439a.c(jVar, hVarA2);
        hVarA2.b(resourceCallback, executor);
        hVarA2.s(gVarA);
        if (f3438i) {
            j("Started new load", j8, jVar);
        }
        return new LoadStatus(resourceCallback, hVarA2);
    }

    @Override // com.bumptech.glide.load.engine.cache.MemoryCache.ResourceRemovedListener
    public void a(Resource<?> resource) {
        this.f3443e.a(resource, true);
    }

    @Override // com.bumptech.glide.load.engine.i
    public synchronized void b(h<?> hVar, Key key, l<?> lVar) {
        if (lVar != null) {
            if (lVar.f()) {
                this.f3446h.a(key, lVar);
            }
            this.f3439a.d(key, hVar);
        } else {
            this.f3439a.d(key, hVar);
        }
    }

    @Override // com.bumptech.glide.load.engine.i
    public synchronized void c(h<?> hVar, Key key) {
        this.f3439a.d(key, hVar);
    }

    @Override // com.bumptech.glide.load.engine.l.a
    public void d(Key key, l<?> lVar) {
        this.f3446h.d(key);
        if (lVar.f()) {
            this.f3441c.c(key, lVar);
        } else {
            this.f3443e.a(lVar, false);
        }
    }

    public <R> LoadStatus f(GlideContext glideContext, Object obj, Key key, int i8, int i9, Class<?> cls, Class<R> cls2, Priority priority, DiskCacheStrategy diskCacheStrategy, Map<Class<?>, Transformation<?>> map, boolean z8, boolean z9, Options options, boolean z10, boolean z11, boolean z12, boolean z13, ResourceCallback resourceCallback, Executor executor) {
        long jB = f3438i ? LogTime.b() : 0L;
        j jVarA = this.f3440b.a(obj, key, i8, i9, map, cls, cls2, options);
        synchronized (this) {
            l<?> lVarI = i(jVarA, z10, jB);
            if (lVarI == null) {
                return l(glideContext, obj, key, i8, i9, cls, cls2, priority, diskCacheStrategy, map, z8, z9, options, z10, z11, z12, z13, resourceCallback, executor, jVarA, jB);
            }
            resourceCallback.c(lVarI, DataSource.MEMORY_CACHE, false);
            return null;
        }
    }

    public void k(Resource<?> resource) {
        if (!(resource instanceof l)) {
            throw new IllegalArgumentException("Cannot release anything but an EngineResource");
        }
        ((l) resource).g();
    }
}
