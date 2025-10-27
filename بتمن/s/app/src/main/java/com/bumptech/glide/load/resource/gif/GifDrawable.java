package com.bumptech.glide.load.resource.gif;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import androidx.vectordrawable.graphics.drawable.b;
import com.bumptech.glide.Glide;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.resource.gif.GifFrameLoader;
import com.bumptech.glide.util.Preconditions;
import java.nio.ByteBuffer;
import java.util.List;

/* loaded from: classes.dex */
public class GifDrawable extends Drawable implements GifFrameLoader.FrameCallback, Animatable {

    /* renamed from: g, reason: collision with root package name */
    private final a f3995g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f3996h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f3997i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f3998j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f3999k;

    /* renamed from: l, reason: collision with root package name */
    private int f4000l;

    /* renamed from: m, reason: collision with root package name */
    private int f4001m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f4002n;

    /* renamed from: o, reason: collision with root package name */
    private Paint f4003o;

    /* renamed from: p, reason: collision with root package name */
    private Rect f4004p;

    /* renamed from: q, reason: collision with root package name */
    private List<b> f4005q;

    static final class a extends Drawable.ConstantState {

        /* renamed from: a, reason: collision with root package name */
        final GifFrameLoader f4006a;

        a(GifFrameLoader gifFrameLoader) {
            this.f4006a = gifFrameLoader;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new GifDrawable(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return newDrawable();
        }
    }

    public GifDrawable(Context context, GifDecoder gifDecoder, Transformation<Bitmap> transformation, int i8, int i9, Bitmap bitmap) {
        this(new a(new GifFrameLoader(Glide.c(context), gifDecoder, i8, i9, transformation, bitmap)));
    }

    GifDrawable(a aVar) {
        this.f3999k = true;
        this.f4001m = -1;
        this.f3995g = (a) Preconditions.d(aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Drawable.Callback b() {
        Drawable.Callback callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        return callback;
    }

    private Rect d() {
        if (this.f4004p == null) {
            this.f4004p = new Rect();
        }
        return this.f4004p;
    }

    private Paint h() {
        if (this.f4003o == null) {
            this.f4003o = new Paint(2);
        }
        return this.f4003o;
    }

    private void j() {
        List<b> list = this.f4005q;
        if (list != null) {
            int size = list.size();
            for (int i8 = 0; i8 < size; i8++) {
                this.f4005q.get(i8).a(this);
            }
        }
    }

    private void l() {
        this.f4000l = 0;
    }

    private void n() {
        Preconditions.a(!this.f3998j, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.f3995g.f4006a.f() != 1) {
            if (this.f3996h) {
                return;
            }
            this.f3996h = true;
            this.f3995g.f4006a.r(this);
        }
        invalidateSelf();
    }

    private void o() {
        this.f3996h = false;
        this.f3995g.f4006a.s(this);
    }

    @Override // com.bumptech.glide.load.resource.gif.GifFrameLoader.FrameCallback
    public void a() {
        if (b() == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        if (g() == f() - 1) {
            this.f4000l++;
        }
        int i8 = this.f4001m;
        if (i8 == -1 || this.f4000l < i8) {
            return;
        }
        j();
        stop();
    }

    public ByteBuffer c() {
        return this.f3995g.f4006a.b();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f3998j) {
            return;
        }
        if (this.f4002n) {
            Gravity.apply(119, getIntrinsicWidth(), getIntrinsicHeight(), getBounds(), d());
            this.f4002n = false;
        }
        canvas.drawBitmap(this.f3995g.f4006a.c(), (Rect) null, d(), h());
    }

    public Bitmap e() {
        return this.f3995g.f4006a.e();
    }

    public int f() {
        return this.f3995g.f4006a.f();
    }

    public int g() {
        return this.f3995g.f4006a.d();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f3995g;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f3995g.f4006a.h();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f3995g.f4006a.k();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    public int i() {
        return this.f3995g.f4006a.j();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f3996h;
    }

    public void k() {
        this.f3998j = true;
        this.f3995g.f4006a.a();
    }

    public void m(Transformation<Bitmap> transformation, Bitmap bitmap) {
        this.f3995g.f4006a.o(transformation, bitmap);
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f4002n = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i8) {
        h().setAlpha(i8);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        h().setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z8, boolean z9) {
        Preconditions.a(!this.f3998j, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.f3999k = z8;
        if (!z8) {
            o();
        } else if (this.f3997i) {
            n();
        }
        return super.setVisible(z8, z9);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f3997i = true;
        l();
        if (this.f3999k) {
            n();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f3997i = false;
        o();
    }
}
