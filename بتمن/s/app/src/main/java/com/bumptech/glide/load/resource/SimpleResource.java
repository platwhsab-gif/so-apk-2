package com.bumptech.glide.load.resource;

import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.util.Preconditions;

/* loaded from: classes.dex */
public class SimpleResource<T> implements Resource<T> {

    /* renamed from: g, reason: collision with root package name */
    protected final T f3866g;

    public SimpleResource(T t8) {
        this.f3866g = (T) Preconditions.d(t8);
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public void b() {
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public final int c() {
        return 1;
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public Class<T> d() {
        return (Class<T>) this.f3866g.getClass();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public final T get() {
        return this.f3866g;
    }
}
