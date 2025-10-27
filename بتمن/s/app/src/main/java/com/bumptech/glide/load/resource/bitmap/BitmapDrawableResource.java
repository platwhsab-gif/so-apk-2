package com.bumptech.glide.load.resource.bitmap;

import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.drawable.DrawableResource;
import com.bumptech.glide.util.Util;

/* loaded from: classes.dex */
public class BitmapDrawableResource extends DrawableResource<BitmapDrawable> {

    /* renamed from: h, reason: collision with root package name */
    private final BitmapPool f3872h;

    @Override // com.bumptech.glide.load.resource.drawable.DrawableResource, com.bumptech.glide.load.engine.Initializable
    public void a() {
        ((BitmapDrawable) this.f3983g).getBitmap().prepareToDraw();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public void b() {
        this.f3872h.c(((BitmapDrawable) this.f3983g).getBitmap());
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public int c() {
        return Util.h(((BitmapDrawable) this.f3983g).getBitmap());
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public Class<BitmapDrawable> d() {
        return BitmapDrawable.class;
    }
}
