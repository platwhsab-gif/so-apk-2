package com.bumptech.glide.load.resource.gif;

import android.graphics.Bitmap;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;

/* loaded from: classes.dex */
public final class GifBitmapProvider implements GifDecoder.BitmapProvider {

    /* renamed from: a, reason: collision with root package name */
    private final BitmapPool f3993a;

    /* renamed from: b, reason: collision with root package name */
    private final ArrayPool f3994b;

    public GifBitmapProvider(BitmapPool bitmapPool, ArrayPool arrayPool) {
        this.f3993a = bitmapPool;
        this.f3994b = arrayPool;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.BitmapProvider
    public Bitmap a(int i8, int i9, Bitmap.Config config) {
        return this.f3993a.e(i8, i9, config);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.BitmapProvider
    public int[] b(int i8) {
        ArrayPool arrayPool = this.f3994b;
        return arrayPool == null ? new int[i8] : (int[]) arrayPool.e(i8, int[].class);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.BitmapProvider
    public void c(Bitmap bitmap) {
        this.f3993a.c(bitmap);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.BitmapProvider
    public void d(byte[] bArr) {
        ArrayPool arrayPool = this.f3994b;
        if (arrayPool == null) {
            return;
        }
        arrayPool.d(bArr);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.BitmapProvider
    public byte[] e(int i8) {
        ArrayPool arrayPool = this.f3994b;
        return arrayPool == null ? new byte[i8] : (byte[]) arrayPool.e(i8, byte[].class);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.BitmapProvider
    public void f(int[] iArr) {
        ArrayPool arrayPool = this.f3994b;
        if (arrayPool == null) {
            return;
        }
        arrayPool.d(iArr);
    }
}
