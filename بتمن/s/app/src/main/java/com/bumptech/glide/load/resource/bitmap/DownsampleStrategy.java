package com.bumptech.glide.load.resource.bitmap;

import android.os.Build;
import com.bumptech.glide.load.Option;

/* loaded from: classes.dex */
public abstract class DownsampleStrategy {

    /* renamed from: a, reason: collision with root package name */
    public static final DownsampleStrategy f3890a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static final DownsampleStrategy f3891b = new b();

    /* renamed from: c, reason: collision with root package name */
    public static final DownsampleStrategy f3892c = new e();

    /* renamed from: d, reason: collision with root package name */
    public static final DownsampleStrategy f3893d = new c();

    /* renamed from: e, reason: collision with root package name */
    public static final DownsampleStrategy f3894e;

    /* renamed from: f, reason: collision with root package name */
    public static final DownsampleStrategy f3895f;

    /* renamed from: g, reason: collision with root package name */
    public static final DownsampleStrategy f3896g;

    /* renamed from: h, reason: collision with root package name */
    public static final Option<DownsampleStrategy> f3897h;

    /* renamed from: i, reason: collision with root package name */
    static final boolean f3898i;

    public enum SampleSizeRounding {
        MEMORY,
        QUALITY
    }

    private static class a extends DownsampleStrategy {
        a() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public SampleSizeRounding a(int i8, int i9, int i10, int i11) {
            return SampleSizeRounding.QUALITY;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public float b(int i8, int i9, int i10, int i11) {
            if (Math.min(i9 / i11, i8 / i10) == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(r1);
        }
    }

    private static class b extends DownsampleStrategy {
        b() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public SampleSizeRounding a(int i8, int i9, int i10, int i11) {
            return SampleSizeRounding.MEMORY;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public float b(int i8, int i9, int i10, int i11) {
            int iCeil = (int) Math.ceil(Math.max(i9 / i11, i8 / i10));
            return 1.0f / (r2 << (Math.max(1, Integer.highestOneBit(iCeil)) >= iCeil ? 0 : 1));
        }
    }

    private static class c extends DownsampleStrategy {
        c() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public SampleSizeRounding a(int i8, int i9, int i10, int i11) {
            return b(i8, i9, i10, i11) == 1.0f ? SampleSizeRounding.QUALITY : DownsampleStrategy.f3892c.a(i8, i9, i10, i11);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public float b(int i8, int i9, int i10, int i11) {
            return Math.min(1.0f, DownsampleStrategy.f3892c.b(i8, i9, i10, i11));
        }
    }

    private static class d extends DownsampleStrategy {
        d() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public SampleSizeRounding a(int i8, int i9, int i10, int i11) {
            return SampleSizeRounding.QUALITY;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public float b(int i8, int i9, int i10, int i11) {
            return Math.max(i10 / i8, i11 / i9);
        }
    }

    private static class e extends DownsampleStrategy {
        e() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public SampleSizeRounding a(int i8, int i9, int i10, int i11) {
            return DownsampleStrategy.f3898i ? SampleSizeRounding.QUALITY : SampleSizeRounding.MEMORY;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public float b(int i8, int i9, int i10, int i11) {
            if (DownsampleStrategy.f3898i) {
                return Math.min(i10 / i8, i11 / i9);
            }
            if (Math.max(i9 / i11, i8 / i10) == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(r2);
        }
    }

    private static class f extends DownsampleStrategy {
        f() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public SampleSizeRounding a(int i8, int i9, int i10, int i11) {
            return SampleSizeRounding.QUALITY;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public float b(int i8, int i9, int i10, int i11) {
            return 1.0f;
        }
    }

    static {
        d dVar = new d();
        f3894e = dVar;
        f3895f = new f();
        f3896g = dVar;
        f3897h = Option.f("com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy", dVar);
        f3898i = Build.VERSION.SDK_INT >= 19;
    }

    public abstract SampleSizeRounding a(int i8, int i9, int i10, int i11);

    public abstract float b(int i8, int i9, int i10, int i11);
}
