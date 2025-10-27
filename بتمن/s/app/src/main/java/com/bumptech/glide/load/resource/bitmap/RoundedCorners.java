package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.util.Util;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public final class RoundedCorners extends BitmapTransformation {

    /* renamed from: c, reason: collision with root package name */
    private static final byte[] f3952c = "com.bumptech.glide.load.resource.bitmap.RoundedCorners".getBytes(Key.f3377a);

    /* renamed from: b, reason: collision with root package name */
    private final int f3953b;

    @Override // com.bumptech.glide.load.Key
    public void a(MessageDigest messageDigest) {
        messageDigest.update(f3952c);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f3953b).array());
    }

    @Override // com.bumptech.glide.load.resource.bitmap.BitmapTransformation
    protected Bitmap c(BitmapPool bitmapPool, Bitmap bitmap, int i8, int i9) {
        return TransformationUtils.q(bitmapPool, bitmap, this.f3953b);
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        return (obj instanceof RoundedCorners) && this.f3953b == ((RoundedCorners) obj).f3953b;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return Util.o(-569625254, Util.n(this.f3953b));
    }
}
