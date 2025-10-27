package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.util.Util;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public class Rotate extends BitmapTransformation {

    /* renamed from: c, reason: collision with root package name */
    private static final byte[] f3950c = "com.bumptech.glide.load.resource.bitmap.Rotate".getBytes(Key.f3377a);

    /* renamed from: b, reason: collision with root package name */
    private final int f3951b;

    @Override // com.bumptech.glide.load.Key
    public void a(MessageDigest messageDigest) {
        messageDigest.update(f3950c);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f3951b).array());
    }

    @Override // com.bumptech.glide.load.resource.bitmap.BitmapTransformation
    protected Bitmap c(BitmapPool bitmapPool, Bitmap bitmap, int i8, int i9) {
        return TransformationUtils.n(bitmap, this.f3951b);
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        return (obj instanceof Rotate) && this.f3951b == ((Rotate) obj).f3951b;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return Util.o(-950519196, Util.n(this.f3951b));
    }
}
