package com.bumptech.glide.load.resource.gif;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.gifdecoder.GifHeader;
import com.bumptech.glide.gifdecoder.GifHeaderParser;
import com.bumptech.glide.gifdecoder.StandardGifDecoder;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ImageHeaderParserUtils;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.UnitTransformation;
import com.bumptech.glide.util.LogTime;
import com.bumptech.glide.util.Util;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;

/* loaded from: classes.dex */
public class ByteBufferGifDecoder implements ResourceDecoder<ByteBuffer, GifDrawable> {

    /* renamed from: f, reason: collision with root package name */
    private static final a f3985f = new a();

    /* renamed from: g, reason: collision with root package name */
    private static final b f3986g = new b();

    /* renamed from: a, reason: collision with root package name */
    private final Context f3987a;

    /* renamed from: b, reason: collision with root package name */
    private final List<ImageHeaderParser> f3988b;

    /* renamed from: c, reason: collision with root package name */
    private final b f3989c;

    /* renamed from: d, reason: collision with root package name */
    private final a f3990d;

    /* renamed from: e, reason: collision with root package name */
    private final GifBitmapProvider f3991e;

    static class a {
        a() {
        }

        GifDecoder a(GifDecoder.BitmapProvider bitmapProvider, GifHeader gifHeader, ByteBuffer byteBuffer, int i8) {
            return new StandardGifDecoder(bitmapProvider, gifHeader, byteBuffer, i8);
        }
    }

    static class b {

        /* renamed from: a, reason: collision with root package name */
        private final Queue<GifHeaderParser> f3992a = Util.f(0);

        b() {
        }

        synchronized GifHeaderParser a(ByteBuffer byteBuffer) {
            GifHeaderParser gifHeaderParserPoll;
            gifHeaderParserPoll = this.f3992a.poll();
            if (gifHeaderParserPoll == null) {
                gifHeaderParserPoll = new GifHeaderParser();
            }
            return gifHeaderParserPoll.p(byteBuffer);
        }

        synchronized void b(GifHeaderParser gifHeaderParser) {
            gifHeaderParser.a();
            this.f3992a.offer(gifHeaderParser);
        }
    }

    public ByteBufferGifDecoder(Context context, List<ImageHeaderParser> list, BitmapPool bitmapPool, ArrayPool arrayPool) {
        this(context, list, bitmapPool, arrayPool, f3986g, f3985f);
    }

    ByteBufferGifDecoder(Context context, List<ImageHeaderParser> list, BitmapPool bitmapPool, ArrayPool arrayPool, b bVar, a aVar) {
        this.f3987a = context.getApplicationContext();
        this.f3988b = list;
        this.f3990d = aVar;
        this.f3991e = new GifBitmapProvider(bitmapPool, arrayPool);
        this.f3989c = bVar;
    }

    private GifDrawableResource c(ByteBuffer byteBuffer, int i8, int i9, GifHeaderParser gifHeaderParser, Options options) {
        long jB = LogTime.b();
        try {
            GifHeader gifHeaderC = gifHeaderParser.c();
            if (gifHeaderC.b() > 0 && gifHeaderC.c() == 0) {
                Bitmap.Config config = options.c(GifOptions.f4033a) == DecodeFormat.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                GifDecoder gifDecoderA = this.f3990d.a(this.f3991e, gifHeaderC, byteBuffer, e(gifHeaderC, i8, i9));
                gifDecoderA.e(config);
                gifDecoderA.b();
                Bitmap bitmapA = gifDecoderA.a();
                if (bitmapA == null) {
                    return null;
                }
                GifDrawableResource gifDrawableResource = new GifDrawableResource(new GifDrawable(this.f3987a, gifDecoderA, UnitTransformation.c(), i8, i9, bitmapA));
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    Log.v("BufferGifDecoder", "Decoded GIF from stream in " + LogTime.a(jB));
                }
                return gifDrawableResource;
            }
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + LogTime.a(jB));
            }
            return null;
        } finally {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + LogTime.a(jB));
            }
        }
    }

    private static int e(GifHeader gifHeader, int i8, int i9) {
        int iMin = Math.min(gifHeader.a() / i9, gifHeader.d() / i8);
        int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
        if (Log.isLoggable("BufferGifDecoder", 2) && iMax > 1) {
            Log.v("BufferGifDecoder", "Downsampling GIF, sampleSize: " + iMax + ", target dimens: [" + i8 + "x" + i9 + "], actual dimens: [" + gifHeader.d() + "x" + gifHeader.a() + "]");
        }
        return iMax;
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public GifDrawableResource b(ByteBuffer byteBuffer, int i8, int i9, Options options) {
        GifHeaderParser gifHeaderParserA = this.f3989c.a(byteBuffer);
        try {
            return c(byteBuffer, i8, i9, gifHeaderParserA, options);
        } finally {
            this.f3989c.b(gifHeaderParserA);
        }
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean a(ByteBuffer byteBuffer, Options options) throws IOException {
        return !((Boolean) options.c(GifOptions.f4034b)).booleanValue() && ImageHeaderParserUtils.f(this.f3988b, byteBuffer) == ImageHeaderParser.ImageType.GIF;
    }
}
