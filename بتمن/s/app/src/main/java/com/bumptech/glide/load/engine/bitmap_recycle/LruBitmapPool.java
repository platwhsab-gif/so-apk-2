package com.bumptech.glide.load.engine.bitmap_recycle;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public class LruBitmapPool implements BitmapPool {

    /* renamed from: k, reason: collision with root package name */
    private static final Bitmap.Config f3499k = Bitmap.Config.ARGB_8888;

    /* renamed from: a, reason: collision with root package name */
    private final e f3500a;

    /* renamed from: b, reason: collision with root package name */
    private final Set<Bitmap.Config> f3501b;

    /* renamed from: c, reason: collision with root package name */
    private final long f3502c;

    /* renamed from: d, reason: collision with root package name */
    private final a f3503d;

    /* renamed from: e, reason: collision with root package name */
    private long f3504e;

    /* renamed from: f, reason: collision with root package name */
    private long f3505f;

    /* renamed from: g, reason: collision with root package name */
    private int f3506g;

    /* renamed from: h, reason: collision with root package name */
    private int f3507h;

    /* renamed from: i, reason: collision with root package name */
    private int f3508i;

    /* renamed from: j, reason: collision with root package name */
    private int f3509j;

    private interface a {
        void a(Bitmap bitmap);

        void b(Bitmap bitmap);
    }

    private static final class b implements a {
        b() {
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruBitmapPool.a
        public void a(Bitmap bitmap) {
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruBitmapPool.a
        public void b(Bitmap bitmap) {
        }
    }

    public LruBitmapPool(long j8) {
        this(j8, l(), k());
    }

    LruBitmapPool(long j8, e eVar, Set<Bitmap.Config> set) {
        this.f3502c = j8;
        this.f3504e = j8;
        this.f3500a = eVar;
        this.f3501b = set;
        this.f3503d = new b();
    }

    @TargetApi(26)
    private static void f(Bitmap.Config config) {
        if (Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE) {
            throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
        }
    }

    private static Bitmap g(int i8, int i9, Bitmap.Config config) {
        if (config == null) {
            config = f3499k;
        }
        return Bitmap.createBitmap(i8, i9, config);
    }

    private void h() {
        if (Log.isLoggable("LruBitmapPool", 2)) {
            i();
        }
    }

    private void i() {
        Log.v("LruBitmapPool", "Hits=" + this.f3506g + ", misses=" + this.f3507h + ", puts=" + this.f3508i + ", evictions=" + this.f3509j + ", currentSize=" + this.f3505f + ", maxSize=" + this.f3504e + "\nStrategy=" + this.f3500a);
    }

    private void j() {
        q(this.f3504e);
    }

    @TargetApi(26)
    private static Set<Bitmap.Config> k() {
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 19) {
            hashSet.add(null);
        }
        if (i8 >= 26) {
            hashSet.remove(Bitmap.Config.HARDWARE);
        }
        return Collections.unmodifiableSet(hashSet);
    }

    private static e l() {
        return Build.VERSION.SDK_INT >= 19 ? new SizeConfigStrategy() : new com.bumptech.glide.load.engine.bitmap_recycle.b();
    }

    private synchronized Bitmap m(int i8, int i9, Bitmap.Config config) {
        Bitmap bitmapD;
        f(config);
        bitmapD = this.f3500a.d(i8, i9, config != null ? config : f3499k);
        if (bitmapD == null) {
            if (Log.isLoggable("LruBitmapPool", 3)) {
                Log.d("LruBitmapPool", "Missing bitmap=" + this.f3500a.b(i8, i9, config));
            }
            this.f3507h++;
        } else {
            this.f3506g++;
            this.f3505f -= this.f3500a.e(bitmapD);
            this.f3503d.a(bitmapD);
            p(bitmapD);
        }
        if (Log.isLoggable("LruBitmapPool", 2)) {
            Log.v("LruBitmapPool", "Get bitmap=" + this.f3500a.b(i8, i9, config));
        }
        h();
        return bitmapD;
    }

    @TargetApi(19)
    private static void o(Bitmap bitmap) {
        if (Build.VERSION.SDK_INT >= 19) {
            bitmap.setPremultiplied(true);
        }
    }

    private static void p(Bitmap bitmap) {
        bitmap.setHasAlpha(true);
        o(bitmap);
    }

    private synchronized void q(long j8) {
        while (this.f3505f > j8) {
            Bitmap bitmapA = this.f3500a.a();
            if (bitmapA == null) {
                if (Log.isLoggable("LruBitmapPool", 5)) {
                    Log.w("LruBitmapPool", "Size mismatch, resetting");
                    i();
                }
                this.f3505f = 0L;
                return;
            }
            this.f3503d.a(bitmapA);
            this.f3505f -= this.f3500a.e(bitmapA);
            this.f3509j++;
            if (Log.isLoggable("LruBitmapPool", 3)) {
                Log.d("LruBitmapPool", "Evicting bitmap=" + this.f3500a.f(bitmapA));
            }
            h();
            bitmapA.recycle();
        }
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool
    @SuppressLint({"InlinedApi"})
    public void a(int i8) {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "trimMemory, level=" + i8);
        }
        if (i8 >= 40 || (Build.VERSION.SDK_INT >= 23 && i8 >= 20)) {
            b();
        } else if (i8 >= 20 || i8 == 15) {
            q(n() / 2);
        }
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool
    public void b() {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "clearMemory");
        }
        q(0L);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool
    public synchronized void c(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            }
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
            if (bitmap.isMutable() && this.f3500a.e(bitmap) <= this.f3504e && this.f3501b.contains(bitmap.getConfig())) {
                int iE = this.f3500a.e(bitmap);
                this.f3500a.c(bitmap);
                this.f3503d.b(bitmap);
                this.f3508i++;
                this.f3505f += iE;
                if (Log.isLoggable("LruBitmapPool", 2)) {
                    Log.v("LruBitmapPool", "Put bitmap in pool=" + this.f3500a.f(bitmap));
                }
                h();
                j();
                return;
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                Log.v("LruBitmapPool", "Reject bitmap from pool, bitmap: " + this.f3500a.f(bitmap) + ", is mutable: " + bitmap.isMutable() + ", is allowed config: " + this.f3501b.contains(bitmap.getConfig()));
            }
            bitmap.recycle();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool
    public Bitmap d(int i8, int i9, Bitmap.Config config) {
        Bitmap bitmapM = m(i8, i9, config);
        if (bitmapM == null) {
            return g(i8, i9, config);
        }
        bitmapM.eraseColor(0);
        return bitmapM;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool
    public Bitmap e(int i8, int i9, Bitmap.Config config) {
        Bitmap bitmapM = m(i8, i9, config);
        return bitmapM == null ? g(i8, i9, config) : bitmapM;
    }

    public long n() {
        return this.f3504e;
    }
}
