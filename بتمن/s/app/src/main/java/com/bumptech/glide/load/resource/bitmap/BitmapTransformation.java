package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.util.Util;

/* loaded from: classes.dex */
public abstract class BitmapTransformation implements Transformation<Bitmap> {
    @Override // com.bumptech.glide.load.Transformation
    public final Resource<Bitmap> b(Context context, Resource<Bitmap> resource, int i8, int i9) {
        if (!Util.u(i8, i9)) {
            throw new IllegalArgumentException("Cannot apply transformation on width: " + i8 + " or height: " + i9 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
        }
        BitmapPool bitmapPoolF = Glide.c(context).f();
        Bitmap bitmap = resource.get();
        if (i8 == Integer.MIN_VALUE) {
            i8 = bitmap.getWidth();
        }
        if (i9 == Integer.MIN_VALUE) {
            i9 = bitmap.getHeight();
        }
        Bitmap bitmapC = c(bitmapPoolF, bitmap, i8, i9);
        return bitmap.equals(bitmapC) ? resource : BitmapResource.f(bitmapC, bitmapPoolF);
    }

    protected abstract Bitmap c(BitmapPool bitmapPool, Bitmap bitmap, int i8, int i9);
}
