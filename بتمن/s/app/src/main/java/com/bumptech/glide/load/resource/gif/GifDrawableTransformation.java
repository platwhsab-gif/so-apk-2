package com.bumptech.glide.load.resource.gif;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.resource.bitmap.BitmapResource;
import com.bumptech.glide.util.Preconditions;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public class GifDrawableTransformation implements Transformation<GifDrawable> {

    /* renamed from: b, reason: collision with root package name */
    private final Transformation<Bitmap> f4007b;

    public GifDrawableTransformation(Transformation<Bitmap> transformation) {
        this.f4007b = (Transformation) Preconditions.d(transformation);
    }

    @Override // com.bumptech.glide.load.Key
    public void a(MessageDigest messageDigest) {
        this.f4007b.a(messageDigest);
    }

    @Override // com.bumptech.glide.load.Transformation
    public Resource<GifDrawable> b(Context context, Resource<GifDrawable> resource, int i8, int i9) {
        GifDrawable gifDrawable = resource.get();
        Resource<Bitmap> bitmapResource = new BitmapResource(gifDrawable.e(), Glide.c(context).f());
        Resource<Bitmap> resourceB = this.f4007b.b(context, bitmapResource, i8, i9);
        if (!bitmapResource.equals(resourceB)) {
            bitmapResource.b();
        }
        gifDrawable.m(this.f4007b, resourceB.get());
        return resource;
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (obj instanceof GifDrawableTransformation) {
            return this.f4007b.equals(((GifDrawableTransformation) obj).f4007b);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return this.f4007b.hashCode();
    }
}
