package com.bumptech.glide.load.resource.bitmap;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.engine.Initializable;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.util.Preconditions;

/* loaded from: classes.dex */
public final class LazyBitmapDrawableResource implements Resource<BitmapDrawable>, Initializable {

    /* renamed from: g, reason: collision with root package name */
    private final Resources f3939g;

    /* renamed from: h, reason: collision with root package name */
    private final Resource<Bitmap> f3940h;

    private LazyBitmapDrawableResource(Resources resources, Resource<Bitmap> resource) {
        this.f3939g = (Resources) Preconditions.d(resources);
        this.f3940h = (Resource) Preconditions.d(resource);
    }

    public static Resource<BitmapDrawable> f(Resources resources, Resource<Bitmap> resource) {
        if (resource == null) {
            return null;
        }
        return new LazyBitmapDrawableResource(resources, resource);
    }

    @Override // com.bumptech.glide.load.engine.Initializable
    public void a() {
        Resource<Bitmap> resource = this.f3940h;
        if (resource instanceof Initializable) {
            ((Initializable) resource).a();
        }
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public void b() {
        this.f3940h.b();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public int c() {
        return this.f3940h.c();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public Class<BitmapDrawable> d() {
        return BitmapDrawable.class;
    }

    @Override // com.bumptech.glide.load.engine.Resource
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public BitmapDrawable get() {
        return new BitmapDrawable(this.f3939g, this.f3940h.get());
    }
}
