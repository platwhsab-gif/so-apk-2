package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.util.Util;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public final class GranularRoundedCorners extends BitmapTransformation {

    /* renamed from: f, reason: collision with root package name */
    private static final byte[] f3916f = "com.bumptech.glide.load.resource.bitmap.GranularRoundedCorners".getBytes(Key.f3377a);

    /* renamed from: b, reason: collision with root package name */
    private final float f3917b;

    /* renamed from: c, reason: collision with root package name */
    private final float f3918c;

    /* renamed from: d, reason: collision with root package name */
    private final float f3919d;

    /* renamed from: e, reason: collision with root package name */
    private final float f3920e;

    @Override // com.bumptech.glide.load.Key
    public void a(MessageDigest messageDigest) {
        messageDigest.update(f3916f);
        messageDigest.update(ByteBuffer.allocate(16).putFloat(this.f3917b).putFloat(this.f3918c).putFloat(this.f3919d).putFloat(this.f3920e).array());
    }

    @Override // com.bumptech.glide.load.resource.bitmap.BitmapTransformation
    protected Bitmap c(BitmapPool bitmapPool, Bitmap bitmap, int i8, int i9) {
        return TransformationUtils.p(bitmapPool, bitmap, this.f3917b, this.f3918c, this.f3919d, this.f3920e);
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (!(obj instanceof GranularRoundedCorners)) {
            return false;
        }
        GranularRoundedCorners granularRoundedCorners = (GranularRoundedCorners) obj;
        return this.f3917b == granularRoundedCorners.f3917b && this.f3918c == granularRoundedCorners.f3918c && this.f3919d == granularRoundedCorners.f3919d && this.f3920e == granularRoundedCorners.f3920e;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return Util.m(this.f3920e, Util.m(this.f3919d, Util.m(this.f3918c, Util.o(-2013597734, Util.l(this.f3917b)))));
    }
}
