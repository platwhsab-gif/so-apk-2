package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import com.bumptech.glide.load.engine.Initializable;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.Util;

/* loaded from: classes.dex */
public class BitmapResource implements Resource<Bitmap>, Initializable {

    /* renamed from: g, reason: collision with root package name */
    private final Bitmap f3878g;

    /* renamed from: h, reason: collision with root package name */
    private final BitmapPool f3879h;

    public BitmapResource(Bitmap bitmap, BitmapPool bitmapPool) {
        this.f3878g = (Bitmap) Preconditions.e(bitmap, "Bitmap must not be null");
        this.f3879h = (BitmapPool) Preconditions.e(bitmapPool, "BitmapPool must not be null");
    }

    public static BitmapResource f(Bitmap bitmap, BitmapPool bitmapPool) {
        if (bitmap == null) {
            return null;
        }
        return new BitmapResource(bitmap, bitmapPool);
    }

    @Override // com.bumptech.glide.load.engine.Initializable
    public void a() {
        this.f3878g.prepareToDraw();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public void b() {
        this.f3879h.c(this.f3878g);
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public int c() {
        return Util.h(this.f3878g);
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public Class<Bitmap> d() {
        return Bitmap.class;
    }

    @Override // com.bumptech.glide.load.engine.Resource
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public Bitmap get() {
        return this.f3878g;
    }
}
