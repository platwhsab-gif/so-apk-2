package com.bumptech.glide.request;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.CenterInside;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.load.resource.bitmap.DrawableTransformation;
import com.bumptech.glide.load.resource.bitmap.FitCenter;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.load.resource.gif.GifDrawableTransformation;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.signature.EmptySignature;
import com.bumptech.glide.util.CachedHashCodeArrayMap;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.Util;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class BaseRequestOptions<T extends BaseRequestOptions<T>> implements Cloneable {
    private Resources.Theme A;
    private boolean B;
    private boolean C;
    private boolean D;
    private boolean F;

    /* renamed from: g, reason: collision with root package name */
    private int f4104g;

    /* renamed from: k, reason: collision with root package name */
    private Drawable f4108k;

    /* renamed from: l, reason: collision with root package name */
    private int f4109l;

    /* renamed from: m, reason: collision with root package name */
    private Drawable f4110m;

    /* renamed from: n, reason: collision with root package name */
    private int f4111n;

    /* renamed from: s, reason: collision with root package name */
    private boolean f4116s;

    /* renamed from: u, reason: collision with root package name */
    private Drawable f4118u;

    /* renamed from: v, reason: collision with root package name */
    private int f4119v;

    /* renamed from: z, reason: collision with root package name */
    private boolean f4123z;

    /* renamed from: h, reason: collision with root package name */
    private float f4105h = 1.0f;

    /* renamed from: i, reason: collision with root package name */
    private DiskCacheStrategy f4106i = DiskCacheStrategy.f3437e;

    /* renamed from: j, reason: collision with root package name */
    private Priority f4107j = Priority.NORMAL;

    /* renamed from: o, reason: collision with root package name */
    private boolean f4112o = true;

    /* renamed from: p, reason: collision with root package name */
    private int f4113p = -1;

    /* renamed from: q, reason: collision with root package name */
    private int f4114q = -1;

    /* renamed from: r, reason: collision with root package name */
    private Key f4115r = EmptySignature.c();

    /* renamed from: t, reason: collision with root package name */
    private boolean f4117t = true;

    /* renamed from: w, reason: collision with root package name */
    private Options f4120w = new Options();

    /* renamed from: x, reason: collision with root package name */
    private Map<Class<?>, Transformation<?>> f4121x = new CachedHashCodeArrayMap();

    /* renamed from: y, reason: collision with root package name */
    private Class<?> f4122y = Object.class;
    private boolean E = true;

    private boolean M(int i8) {
        return N(this.f4104g, i8);
    }

    private static boolean N(int i8, int i9) {
        return (i8 & i9) != 0;
    }

    private T X(DownsampleStrategy downsampleStrategy, Transformation<Bitmap> transformation) {
        return (T) c0(downsampleStrategy, transformation, false);
    }

    private T c0(DownsampleStrategy downsampleStrategy, Transformation<Bitmap> transformation, boolean z8) {
        T t8 = z8 ? (T) l0(downsampleStrategy, transformation) : (T) Y(downsampleStrategy, transformation);
        t8.E = true;
        return t8;
    }

    private T d0() {
        return this;
    }

    public final Class<?> A() {
        return this.f4122y;
    }

    public final Key B() {
        return this.f4115r;
    }

    public final float C() {
        return this.f4105h;
    }

    public final Resources.Theme D() {
        return this.A;
    }

    public final Map<Class<?>, Transformation<?>> E() {
        return this.f4121x;
    }

    public final boolean F() {
        return this.F;
    }

    public final boolean G() {
        return this.C;
    }

    protected final boolean H() {
        return this.B;
    }

    public final boolean I() {
        return this.f4112o;
    }

    public final boolean J() {
        return M(8);
    }

    boolean K() {
        return this.E;
    }

    public final boolean O() {
        return this.f4117t;
    }

    public final boolean P() {
        return this.f4116s;
    }

    public final boolean Q() {
        return M(2048);
    }

    public final boolean R() {
        return Util.u(this.f4114q, this.f4113p);
    }

    public T S() {
        this.f4123z = true;
        return (T) d0();
    }

    public T T() {
        return (T) Y(DownsampleStrategy.f3894e, new CenterCrop());
    }

    public T V() {
        return (T) X(DownsampleStrategy.f3893d, new CenterInside());
    }

    public T W() {
        return (T) X(DownsampleStrategy.f3892c, new FitCenter());
    }

    final T Y(DownsampleStrategy downsampleStrategy, Transformation<Bitmap> transformation) {
        if (this.B) {
            return (T) f().Y(downsampleStrategy, transformation);
        }
        i(downsampleStrategy);
        return (T) k0(transformation, false);
    }

    public T Z(int i8, int i9) {
        if (this.B) {
            return (T) f().Z(i8, i9);
        }
        this.f4114q = i8;
        this.f4113p = i9;
        this.f4104g |= 512;
        return (T) e0();
    }

    public T a0(Drawable drawable) {
        if (this.B) {
            return (T) f().a0(drawable);
        }
        this.f4110m = drawable;
        int i8 = this.f4104g | 64;
        this.f4104g = i8;
        this.f4111n = 0;
        this.f4104g = i8 & (-129);
        return (T) e0();
    }

    public T b0(Priority priority) {
        if (this.B) {
            return (T) f().b0(priority);
        }
        this.f4107j = (Priority) Preconditions.d(priority);
        this.f4104g |= 8;
        return (T) e0();
    }

    public T c(BaseRequestOptions<?> baseRequestOptions) {
        if (this.B) {
            return (T) f().c(baseRequestOptions);
        }
        if (N(baseRequestOptions.f4104g, 2)) {
            this.f4105h = baseRequestOptions.f4105h;
        }
        if (N(baseRequestOptions.f4104g, 262144)) {
            this.C = baseRequestOptions.C;
        }
        if (N(baseRequestOptions.f4104g, 1048576)) {
            this.F = baseRequestOptions.F;
        }
        if (N(baseRequestOptions.f4104g, 4)) {
            this.f4106i = baseRequestOptions.f4106i;
        }
        if (N(baseRequestOptions.f4104g, 8)) {
            this.f4107j = baseRequestOptions.f4107j;
        }
        if (N(baseRequestOptions.f4104g, 16)) {
            this.f4108k = baseRequestOptions.f4108k;
            this.f4109l = 0;
            this.f4104g &= -33;
        }
        if (N(baseRequestOptions.f4104g, 32)) {
            this.f4109l = baseRequestOptions.f4109l;
            this.f4108k = null;
            this.f4104g &= -17;
        }
        if (N(baseRequestOptions.f4104g, 64)) {
            this.f4110m = baseRequestOptions.f4110m;
            this.f4111n = 0;
            this.f4104g &= -129;
        }
        if (N(baseRequestOptions.f4104g, 128)) {
            this.f4111n = baseRequestOptions.f4111n;
            this.f4110m = null;
            this.f4104g &= -65;
        }
        if (N(baseRequestOptions.f4104g, 256)) {
            this.f4112o = baseRequestOptions.f4112o;
        }
        if (N(baseRequestOptions.f4104g, 512)) {
            this.f4114q = baseRequestOptions.f4114q;
            this.f4113p = baseRequestOptions.f4113p;
        }
        if (N(baseRequestOptions.f4104g, 1024)) {
            this.f4115r = baseRequestOptions.f4115r;
        }
        if (N(baseRequestOptions.f4104g, 4096)) {
            this.f4122y = baseRequestOptions.f4122y;
        }
        if (N(baseRequestOptions.f4104g, 8192)) {
            this.f4118u = baseRequestOptions.f4118u;
            this.f4119v = 0;
            this.f4104g &= -16385;
        }
        if (N(baseRequestOptions.f4104g, 16384)) {
            this.f4119v = baseRequestOptions.f4119v;
            this.f4118u = null;
            this.f4104g &= -8193;
        }
        if (N(baseRequestOptions.f4104g, 32768)) {
            this.A = baseRequestOptions.A;
        }
        if (N(baseRequestOptions.f4104g, 65536)) {
            this.f4117t = baseRequestOptions.f4117t;
        }
        if (N(baseRequestOptions.f4104g, 131072)) {
            this.f4116s = baseRequestOptions.f4116s;
        }
        if (N(baseRequestOptions.f4104g, 2048)) {
            this.f4121x.putAll(baseRequestOptions.f4121x);
            this.E = baseRequestOptions.E;
        }
        if (N(baseRequestOptions.f4104g, 524288)) {
            this.D = baseRequestOptions.D;
        }
        if (!this.f4117t) {
            this.f4121x.clear();
            int i8 = this.f4104g & (-2049);
            this.f4104g = i8;
            this.f4116s = false;
            this.f4104g = i8 & (-131073);
            this.E = true;
        }
        this.f4104g |= baseRequestOptions.f4104g;
        this.f4120w.d(baseRequestOptions.f4120w);
        return (T) e0();
    }

    public T d() {
        if (this.f4123z && !this.B) {
            throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
        }
        this.B = true;
        return (T) S();
    }

    protected final T e0() {
        if (this.f4123z) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
        return (T) d0();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BaseRequestOptions)) {
            return false;
        }
        BaseRequestOptions baseRequestOptions = (BaseRequestOptions) obj;
        return Float.compare(baseRequestOptions.f4105h, this.f4105h) == 0 && this.f4109l == baseRequestOptions.f4109l && Util.d(this.f4108k, baseRequestOptions.f4108k) && this.f4111n == baseRequestOptions.f4111n && Util.d(this.f4110m, baseRequestOptions.f4110m) && this.f4119v == baseRequestOptions.f4119v && Util.d(this.f4118u, baseRequestOptions.f4118u) && this.f4112o == baseRequestOptions.f4112o && this.f4113p == baseRequestOptions.f4113p && this.f4114q == baseRequestOptions.f4114q && this.f4116s == baseRequestOptions.f4116s && this.f4117t == baseRequestOptions.f4117t && this.C == baseRequestOptions.C && this.D == baseRequestOptions.D && this.f4106i.equals(baseRequestOptions.f4106i) && this.f4107j == baseRequestOptions.f4107j && this.f4120w.equals(baseRequestOptions.f4120w) && this.f4121x.equals(baseRequestOptions.f4121x) && this.f4122y.equals(baseRequestOptions.f4122y) && Util.d(this.f4115r, baseRequestOptions.f4115r) && Util.d(this.A, baseRequestOptions.A);
    }

    @Override // 
    public T f() {
        try {
            T t8 = (T) super.clone();
            Options options = new Options();
            t8.f4120w = options;
            options.d(this.f4120w);
            CachedHashCodeArrayMap cachedHashCodeArrayMap = new CachedHashCodeArrayMap();
            t8.f4121x = cachedHashCodeArrayMap;
            cachedHashCodeArrayMap.putAll(this.f4121x);
            t8.f4123z = false;
            t8.B = false;
            return t8;
        } catch (CloneNotSupportedException e8) {
            throw new RuntimeException(e8);
        }
    }

    public <Y> T f0(Option<Y> option, Y y8) {
        if (this.B) {
            return (T) f().f0(option, y8);
        }
        Preconditions.d(option);
        Preconditions.d(y8);
        this.f4120w.e(option, y8);
        return (T) e0();
    }

    public T g(Class<?> cls) {
        if (this.B) {
            return (T) f().g(cls);
        }
        this.f4122y = (Class) Preconditions.d(cls);
        this.f4104g |= 4096;
        return (T) e0();
    }

    public T g0(Key key) {
        if (this.B) {
            return (T) f().g0(key);
        }
        this.f4115r = (Key) Preconditions.d(key);
        this.f4104g |= 1024;
        return (T) e0();
    }

    public T h(DiskCacheStrategy diskCacheStrategy) {
        if (this.B) {
            return (T) f().h(diskCacheStrategy);
        }
        this.f4106i = (DiskCacheStrategy) Preconditions.d(diskCacheStrategy);
        this.f4104g |= 4;
        return (T) e0();
    }

    public T h0(float f8) {
        if (this.B) {
            return (T) f().h0(f8);
        }
        if (f8 < 0.0f || f8 > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.f4105h = f8;
        this.f4104g |= 2;
        return (T) e0();
    }

    public int hashCode() {
        return Util.p(this.A, Util.p(this.f4115r, Util.p(this.f4122y, Util.p(this.f4121x, Util.p(this.f4120w, Util.p(this.f4107j, Util.p(this.f4106i, Util.q(this.D, Util.q(this.C, Util.q(this.f4117t, Util.q(this.f4116s, Util.o(this.f4114q, Util.o(this.f4113p, Util.q(this.f4112o, Util.p(this.f4118u, Util.o(this.f4119v, Util.p(this.f4110m, Util.o(this.f4111n, Util.p(this.f4108k, Util.o(this.f4109l, Util.l(this.f4105h)))))))))))))))))))));
    }

    public T i(DownsampleStrategy downsampleStrategy) {
        return (T) f0(DownsampleStrategy.f3897h, Preconditions.d(downsampleStrategy));
    }

    public T i0(boolean z8) {
        if (this.B) {
            return (T) f().i0(true);
        }
        this.f4112o = !z8;
        this.f4104g |= 256;
        return (T) e0();
    }

    public final DiskCacheStrategy j() {
        return this.f4106i;
    }

    public T j0(Transformation<Bitmap> transformation) {
        return (T) k0(transformation, true);
    }

    public final int k() {
        return this.f4109l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    T k0(Transformation<Bitmap> transformation, boolean z8) {
        if (this.B) {
            return (T) f().k0(transformation, z8);
        }
        DrawableTransformation drawableTransformation = new DrawableTransformation(transformation, z8);
        m0(Bitmap.class, transformation, z8);
        m0(Drawable.class, drawableTransformation, z8);
        m0(BitmapDrawable.class, drawableTransformation.c(), z8);
        m0(GifDrawable.class, new GifDrawableTransformation(transformation), z8);
        return (T) e0();
    }

    final T l0(DownsampleStrategy downsampleStrategy, Transformation<Bitmap> transformation) {
        if (this.B) {
            return (T) f().l0(downsampleStrategy, transformation);
        }
        i(downsampleStrategy);
        return (T) j0(transformation);
    }

    public final Drawable m() {
        return this.f4108k;
    }

    <Y> T m0(Class<Y> cls, Transformation<Y> transformation, boolean z8) {
        if (this.B) {
            return (T) f().m0(cls, transformation, z8);
        }
        Preconditions.d(cls);
        Preconditions.d(transformation);
        this.f4121x.put(cls, transformation);
        int i8 = this.f4104g | 2048;
        this.f4104g = i8;
        this.f4117t = true;
        int i9 = i8 | 65536;
        this.f4104g = i9;
        this.E = false;
        if (z8) {
            this.f4104g = i9 | 131072;
            this.f4116s = true;
        }
        return (T) e0();
    }

    public final Drawable n() {
        return this.f4118u;
    }

    public T n0(boolean z8) {
        if (this.B) {
            return (T) f().n0(z8);
        }
        this.F = z8;
        this.f4104g |= 1048576;
        return (T) e0();
    }

    public final int p() {
        return this.f4119v;
    }

    public final boolean q() {
        return this.D;
    }

    public final Options s() {
        return this.f4120w;
    }

    public final int u() {
        return this.f4113p;
    }

    public final int v() {
        return this.f4114q;
    }

    public final Drawable w() {
        return this.f4110m;
    }

    public final int x() {
        return this.f4111n;
    }

    public final Priority z() {
        return this.f4107j;
    }
}
