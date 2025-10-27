package com.bumptech.glide.load.engine;

import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.pool.FactoryPools;
import com.bumptech.glide.util.pool.StateVerifier;

/* loaded from: classes.dex */
final class n<Z> implements Resource<Z>, FactoryPools.Poolable {

    /* renamed from: k, reason: collision with root package name */
    private static final w.e<n<?>> f3697k = FactoryPools.d(20, new a());

    /* renamed from: g, reason: collision with root package name */
    private final StateVerifier f3698g = StateVerifier.a();

    /* renamed from: h, reason: collision with root package name */
    private Resource<Z> f3699h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f3700i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f3701j;

    class a implements FactoryPools.Factory<n<?>> {
        a() {
        }

        @Override // com.bumptech.glide.util.pool.FactoryPools.Factory
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public n<?> a() {
            return new n<>();
        }
    }

    n() {
    }

    private void a(Resource<Z> resource) {
        this.f3701j = false;
        this.f3700i = true;
        this.f3699h = resource;
    }

    static <Z> n<Z> e(Resource<Z> resource) {
        n<Z> nVar = (n) Preconditions.d(f3697k.b());
        nVar.a(resource);
        return nVar;
    }

    private void f() {
        this.f3699h = null;
        f3697k.a(this);
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public synchronized void b() {
        this.f3698g.c();
        this.f3701j = true;
        if (!this.f3700i) {
            this.f3699h.b();
            f();
        }
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public int c() {
        return this.f3699h.c();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public Class<Z> d() {
        return this.f3699h.d();
    }

    synchronized void g() {
        this.f3698g.c();
        if (!this.f3700i) {
            throw new IllegalStateException("Already unlocked");
        }
        this.f3700i = false;
        if (this.f3701j) {
            b();
        }
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public Z get() {
        return this.f3699h.get();
    }

    @Override // com.bumptech.glide.util.pool.FactoryPools.Poolable
    public StateVerifier h() {
        return this.f3698g;
    }
}
