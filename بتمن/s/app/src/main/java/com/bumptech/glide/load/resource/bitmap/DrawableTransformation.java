package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public class DrawableTransformation implements Transformation<Drawable> {

    /* renamed from: b, reason: collision with root package name */
    private final Transformation<Bitmap> f3913b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f3914c;

    public DrawableTransformation(Transformation<Bitmap> transformation, boolean z8) {
        this.f3913b = transformation;
        this.f3914c = z8;
    }

    private Resource<Drawable> d(Context context, Resource<Bitmap> resource) {
        return LazyBitmapDrawableResource.f(context.getResources(), resource);
    }

    @Override // com.bumptech.glide.load.Key
    public void a(MessageDigest messageDigest) {
        this.f3913b.a(messageDigest);
    }

    @Override // com.bumptech.glide.load.Transformation
    public Resource<Drawable> b(Context context, Resource<Drawable> resource, int i8, int i9) {
        BitmapPool bitmapPoolF = Glide.c(context).f();
        Drawable drawable = resource.get();
        Resource<Bitmap> resourceA = a.a(bitmapPoolF, drawable, i8, i9);
        if (resourceA != null) {
            Resource<Bitmap> resourceB = this.f3913b.b(context, resourceA, i8, i9);
            if (!resourceB.equals(resourceA)) {
                return d(context, resourceB);
            }
            resourceB.b();
            return resource;
        }
        if (!this.f3914c) {
            return resource;
        }
        throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
    }

    public Transformation<BitmapDrawable> c() {
        return this;
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (obj instanceof DrawableTransformation) {
            return this.f3913b.equals(((DrawableTransformation) obj).f3913b);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return this.f3913b.hashCode();
    }
}
