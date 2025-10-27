package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.Key;
import com.bumptech.glide.util.Preconditions;

/* loaded from: classes.dex */
class l<Z> implements Resource<Z> {

    /* renamed from: g, reason: collision with root package name */
    private final boolean f3688g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f3689h;

    /* renamed from: i, reason: collision with root package name */
    private final Resource<Z> f3690i;

    /* renamed from: j, reason: collision with root package name */
    private final a f3691j;

    /* renamed from: k, reason: collision with root package name */
    private final Key f3692k;

    /* renamed from: l, reason: collision with root package name */
    private int f3693l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f3694m;

    interface a {
        void d(Key key, l<?> lVar);
    }

    l(Resource<Z> resource, boolean z8, boolean z9, Key key, a aVar) {
        this.f3690i = (Resource) Preconditions.d(resource);
        this.f3688g = z8;
        this.f3689h = z9;
        this.f3692k = key;
        this.f3691j = (a) Preconditions.d(aVar);
    }

    synchronized void a() {
        if (this.f3694m) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.f3693l++;
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public synchronized void b() {
        if (this.f3693l > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.f3694m) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.f3694m = true;
        if (this.f3689h) {
            this.f3690i.b();
        }
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public int c() {
        return this.f3690i.c();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public Class<Z> d() {
        return this.f3690i.d();
    }

    Resource<Z> e() {
        return this.f3690i;
    }

    boolean f() {
        return this.f3688g;
    }

    void g() {
        boolean z8;
        synchronized (this) {
            int i8 = this.f3693l;
            if (i8 <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z8 = true;
            int i9 = i8 - 1;
            this.f3693l = i9;
            if (i9 != 0) {
                z8 = false;
            }
        }
        if (z8) {
            this.f3691j.d(this.f3692k, this);
        }
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public Z get() {
        return this.f3690i.get();
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f3688g + ", listener=" + this.f3691j + ", key=" + this.f3692k + ", acquired=" + this.f3693l + ", isRecycled=" + this.f3694m + ", resource=" + this.f3690i + '}';
    }
}
