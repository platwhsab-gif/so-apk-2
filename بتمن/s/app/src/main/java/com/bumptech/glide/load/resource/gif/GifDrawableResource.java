package com.bumptech.glide.load.resource.gif;

import com.bumptech.glide.load.resource.drawable.DrawableResource;

/* loaded from: classes.dex */
public class GifDrawableResource extends DrawableResource<GifDrawable> {
    public GifDrawableResource(GifDrawable gifDrawable) {
        super(gifDrawable);
    }

    @Override // com.bumptech.glide.load.resource.drawable.DrawableResource, com.bumptech.glide.load.engine.Initializable
    public void a() {
        ((GifDrawable) this.f3983g).e().prepareToDraw();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public void b() {
        ((GifDrawable) this.f3983g).stop();
        ((GifDrawable) this.f3983g).k();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public int c() {
        return ((GifDrawable) this.f3983g).i();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public Class<GifDrawable> d() {
        return GifDrawable.class;
    }
}
