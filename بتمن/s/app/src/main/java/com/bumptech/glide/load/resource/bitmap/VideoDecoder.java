package com.bumptech.glide.load.resource.bitmap;

import android.annotation.TargetApi;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public class VideoDecoder<T> implements ResourceDecoder<T, Bitmap> {

    /* renamed from: d, reason: collision with root package name */
    public static final Option<Long> f3969d = Option.a("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new a());

    /* renamed from: e, reason: collision with root package name */
    public static final Option<Integer> f3970e = Option.a("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new b());

    /* renamed from: f, reason: collision with root package name */
    private static final e f3971f = new e();

    /* renamed from: a, reason: collision with root package name */
    private final f<T> f3972a;

    /* renamed from: b, reason: collision with root package name */
    private final BitmapPool f3973b;

    /* renamed from: c, reason: collision with root package name */
    private final e f3974c;

    class a implements Option.CacheKeyUpdater<Long> {

        /* renamed from: a, reason: collision with root package name */
        private final ByteBuffer f3975a = ByteBuffer.allocate(8);

        a() {
        }

        @Override // com.bumptech.glide.load.Option.CacheKeyUpdater
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(byte[] bArr, Long l8, MessageDigest messageDigest) {
            messageDigest.update(bArr);
            synchronized (this.f3975a) {
                this.f3975a.position(0);
                messageDigest.update(this.f3975a.putLong(l8.longValue()).array());
            }
        }
    }

    class b implements Option.CacheKeyUpdater<Integer> {

        /* renamed from: a, reason: collision with root package name */
        private final ByteBuffer f3976a = ByteBuffer.allocate(4);

        b() {
        }

        @Override // com.bumptech.glide.load.Option.CacheKeyUpdater
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(byte[] bArr, Integer num, MessageDigest messageDigest) {
            if (num == null) {
                return;
            }
            messageDigest.update(bArr);
            synchronized (this.f3976a) {
                this.f3976a.position(0);
                messageDigest.update(this.f3976a.putInt(num.intValue()).array());
            }
        }
    }

    private static final class c implements f<AssetFileDescriptor> {
        private c() {
        }

        /* synthetic */ c(a aVar) {
            this();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.VideoDecoder.f
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(MediaMetadataRetriever mediaMetadataRetriever, AssetFileDescriptor assetFileDescriptor) throws IllegalArgumentException {
            mediaMetadataRetriever.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
        }
    }

    static final class d implements f<ByteBuffer> {

        class a extends MediaDataSource {

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ ByteBuffer f3977g;

            a(ByteBuffer byteBuffer) {
                this.f3977g = byteBuffer;
            }

            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }

            @Override // android.media.MediaDataSource
            public long getSize() {
                return this.f3977g.limit();
            }

            @Override // android.media.MediaDataSource
            public int readAt(long j8, byte[] bArr, int i8, int i9) {
                if (j8 >= this.f3977g.limit()) {
                    return -1;
                }
                this.f3977g.position((int) j8);
                int iMin = Math.min(i9, this.f3977g.remaining());
                this.f3977g.get(bArr, i8, iMin);
                return iMin;
            }
        }

        d() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.VideoDecoder.f
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(MediaMetadataRetriever mediaMetadataRetriever, ByteBuffer byteBuffer) throws IllegalArgumentException {
            mediaMetadataRetriever.setDataSource(new a(byteBuffer));
        }
    }

    static class e {
        e() {
        }

        public MediaMetadataRetriever a() {
            return new MediaMetadataRetriever();
        }
    }

    interface f<T> {
        void a(MediaMetadataRetriever mediaMetadataRetriever, T t8);
    }

    static final class g implements f<ParcelFileDescriptor> {
        g() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.VideoDecoder.f
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(MediaMetadataRetriever mediaMetadataRetriever, ParcelFileDescriptor parcelFileDescriptor) throws IllegalArgumentException {
            mediaMetadataRetriever.setDataSource(parcelFileDescriptor.getFileDescriptor());
        }
    }

    private static final class h extends RuntimeException {
        h() {
            super("MediaMetadataRetriever failed to retrieve a frame without throwing, check the adb logs for .*MetadataRetriever.* prior to this exception for details");
        }
    }

    VideoDecoder(BitmapPool bitmapPool, f<T> fVar) {
        this(bitmapPool, fVar, f3971f);
    }

    VideoDecoder(BitmapPool bitmapPool, f<T> fVar, e eVar) {
        this.f3973b = bitmapPool;
        this.f3972a = fVar;
        this.f3974c = eVar;
    }

    public static ResourceDecoder<AssetFileDescriptor, Bitmap> c(BitmapPool bitmapPool) {
        return new VideoDecoder(bitmapPool, new c(null));
    }

    public static ResourceDecoder<ByteBuffer, Bitmap> d(BitmapPool bitmapPool) {
        return new VideoDecoder(bitmapPool, new d());
    }

    private static Bitmap e(MediaMetadataRetriever mediaMetadataRetriever, long j8, int i8, int i9, int i10, DownsampleStrategy downsampleStrategy) {
        Bitmap bitmapG = (Build.VERSION.SDK_INT < 27 || i9 == Integer.MIN_VALUE || i10 == Integer.MIN_VALUE || downsampleStrategy == DownsampleStrategy.f3895f) ? null : g(mediaMetadataRetriever, j8, i8, i9, i10, downsampleStrategy);
        if (bitmapG == null) {
            bitmapG = f(mediaMetadataRetriever, j8, i8);
        }
        if (bitmapG != null) {
            return bitmapG;
        }
        throw new h();
    }

    private static Bitmap f(MediaMetadataRetriever mediaMetadataRetriever, long j8, int i8) {
        return mediaMetadataRetriever.getFrameAtTime(j8, i8);
    }

    @TargetApi(27)
    private static Bitmap g(MediaMetadataRetriever mediaMetadataRetriever, long j8, int i8, int i9, int i10, DownsampleStrategy downsampleStrategy) {
        try {
            int i11 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
            int i12 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
            int i13 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
            if (i13 == 90 || i13 == 270) {
                i12 = i11;
                i11 = i12;
            }
            float fB = downsampleStrategy.b(i11, i12, i9, i10);
            return mediaMetadataRetriever.getScaledFrameAtTime(j8, i8, Math.round(i11 * fB), Math.round(fB * i12));
        } catch (Throwable th) {
            if (!Log.isLoggable("VideoDecoder", 3)) {
                return null;
            }
            Log.d("VideoDecoder", "Exception trying to decode a scaled frame on oreo+, falling back to a fullsize frame", th);
            return null;
        }
    }

    public static ResourceDecoder<ParcelFileDescriptor, Bitmap> h(BitmapPool bitmapPool) {
        return new VideoDecoder(bitmapPool, new g());
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    public boolean a(T t8, Options options) {
        return true;
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    public Resource<Bitmap> b(T t8, int i8, int i9, Options options) throws IOException {
        long jLongValue = ((Long) options.c(f3969d)).longValue();
        if (jLongValue < 0 && jLongValue != -1) {
            throw new IllegalArgumentException("Requested frame must be non-negative, or DEFAULT_FRAME, given: " + jLongValue);
        }
        Integer num = (Integer) options.c(f3970e);
        if (num == null) {
            num = 2;
        }
        DownsampleStrategy downsampleStrategy = (DownsampleStrategy) options.c(DownsampleStrategy.f3897h);
        if (downsampleStrategy == null) {
            downsampleStrategy = DownsampleStrategy.f3896g;
        }
        DownsampleStrategy downsampleStrategy2 = downsampleStrategy;
        MediaMetadataRetriever mediaMetadataRetrieverA = this.f3974c.a();
        try {
            this.f3972a.a(mediaMetadataRetrieverA, t8);
            Bitmap bitmapE = e(mediaMetadataRetrieverA, jLongValue, num.intValue(), i8, i9, downsampleStrategy2);
            mediaMetadataRetrieverA.release();
            return BitmapResource.f(bitmapE, this.f3973b);
        } catch (Throwable th) {
            mediaMetadataRetrieverA.release();
            throw th;
        }
    }
}
