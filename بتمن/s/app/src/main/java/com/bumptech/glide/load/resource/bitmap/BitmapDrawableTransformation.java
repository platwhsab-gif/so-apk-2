package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.Resource;
import java.security.MessageDigest;

@Deprecated
/* loaded from: classes.dex */
public class BitmapDrawableTransformation implements Transformation<BitmapDrawable> {

    /* renamed from: b, reason: collision with root package name */
    private final Transformation<Drawable> f3873b;

    /* JADX WARN: Multi-variable type inference failed */
    private static Resource<BitmapDrawable> c(Resource<Drawable> resource) {
        if (resource.get() instanceof BitmapDrawable) {
            return resource;
        }
        throw new IllegalArgumentException("Wrapped transformation unexpectedly returned a non BitmapDrawable resource: " + resource.get());
    }

    private static Resource<Drawable> d(Resource<BitmapDrawable> resource) {
        return resource;
    }

    @Override // com.bumptech.glide.load.Key
    public void a(MessageDigest messageDigest) {
        this.f3873b.a(messageDigest);
    }

    @Override // com.bumptech.glide.load.Transformation
    public Resource<BitmapDrawable> b(Context context, Resource<BitmapDrawable> resource, int i8, int i9) {
        return c(this.f3873b.b(context, d(resource), i8, i9));
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (obj instanceof BitmapDrawableTransformation) {
            return this.f3873b.equals(((BitmapDrawableTransformation) obj).f3873b);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return this.f3873b.hashCode();
    }
}
