package com.yalantis.ucrop.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.util.AttributeSet;
import com.yalantis.ucrop.R;
import com.yalantis.ucrop.view.b;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import p4.c;
import s4.g;

/* loaded from: classes.dex */
public class a extends com.yalantis.ucrop.view.b {
    private final Matrix A;
    private float B;
    private float C;
    private c D;
    private Runnable E;
    private Runnable F;
    private float G;
    private float H;
    private int I;
    private int J;
    private long K;

    /* renamed from: z, reason: collision with root package name */
    private final RectF f11049z;

    /* renamed from: com.yalantis.ucrop.view.a$a, reason: collision with other inner class name */
    private static class RunnableC0096a implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        private final WeakReference<a> f11050g;

        /* renamed from: h, reason: collision with root package name */
        private final long f11051h;

        /* renamed from: i, reason: collision with root package name */
        private final long f11052i = System.currentTimeMillis();

        /* renamed from: j, reason: collision with root package name */
        private final float f11053j;

        /* renamed from: k, reason: collision with root package name */
        private final float f11054k;

        /* renamed from: l, reason: collision with root package name */
        private final float f11055l;

        /* renamed from: m, reason: collision with root package name */
        private final float f11056m;

        /* renamed from: n, reason: collision with root package name */
        private final float f11057n;

        /* renamed from: o, reason: collision with root package name */
        private final float f11058o;

        /* renamed from: p, reason: collision with root package name */
        private final boolean f11059p;

        public RunnableC0096a(a aVar, long j8, float f8, float f9, float f10, float f11, float f12, float f13, boolean z8) {
            this.f11050g = new WeakReference<>(aVar);
            this.f11051h = j8;
            this.f11053j = f8;
            this.f11054k = f9;
            this.f11055l = f10;
            this.f11056m = f11;
            this.f11057n = f12;
            this.f11058o = f13;
            this.f11059p = z8;
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = this.f11050g.get();
            if (aVar == null) {
                return;
            }
            float fMin = Math.min(this.f11051h, System.currentTimeMillis() - this.f11052i);
            float fB = s4.b.b(fMin, 0.0f, this.f11055l, this.f11051h);
            float fB2 = s4.b.b(fMin, 0.0f, this.f11056m, this.f11051h);
            float fA = s4.b.a(fMin, 0.0f, this.f11058o, this.f11051h);
            if (fMin < this.f11051h) {
                float[] fArr = aVar.f11068j;
                aVar.o(fB - (fArr[0] - this.f11053j), fB2 - (fArr[1] - this.f11054k));
                if (!this.f11059p) {
                    aVar.F(this.f11057n + fA, aVar.f11049z.centerX(), aVar.f11049z.centerY());
                }
                if (aVar.x()) {
                    return;
                }
                aVar.post(this);
            }
        }
    }

    private static class b implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        private final WeakReference<a> f11060g;

        /* renamed from: h, reason: collision with root package name */
        private final long f11061h;

        /* renamed from: i, reason: collision with root package name */
        private final long f11062i = System.currentTimeMillis();

        /* renamed from: j, reason: collision with root package name */
        private final float f11063j;

        /* renamed from: k, reason: collision with root package name */
        private final float f11064k;

        /* renamed from: l, reason: collision with root package name */
        private final float f11065l;

        /* renamed from: m, reason: collision with root package name */
        private final float f11066m;

        public b(a aVar, long j8, float f8, float f9, float f10, float f11) {
            this.f11060g = new WeakReference<>(aVar);
            this.f11061h = j8;
            this.f11063j = f8;
            this.f11064k = f9;
            this.f11065l = f10;
            this.f11066m = f11;
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = this.f11060g.get();
            if (aVar == null) {
                return;
            }
            float fMin = Math.min(this.f11061h, System.currentTimeMillis() - this.f11062i);
            float fA = s4.b.a(fMin, 0.0f, this.f11064k, this.f11061h);
            if (fMin >= this.f11061h) {
                aVar.B();
            } else {
                aVar.F(this.f11063j + fA, this.f11065l, this.f11066m);
                aVar.post(this);
            }
        }
    }

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public a(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f11049z = new RectF();
        this.A = new Matrix();
        this.C = 10.0f;
        this.F = null;
        this.I = 0;
        this.J = 0;
        this.K = 500L;
    }

    private void C(float f8, float f9) {
        float fWidth = this.f11049z.width();
        float fHeight = this.f11049z.height();
        float fMax = Math.max(this.f11049z.width() / f8, this.f11049z.height() / f9);
        RectF rectF = this.f11049z;
        float f10 = ((fWidth - (f8 * fMax)) / 2.0f) + rectF.left;
        float f11 = ((fHeight - (f9 * fMax)) / 2.0f) + rectF.top;
        this.f11070l.reset();
        this.f11070l.postScale(fMax, fMax);
        this.f11070l.postTranslate(f10, f11);
        setImageMatrix(this.f11070l);
    }

    private float[] s() {
        this.A.reset();
        this.A.setRotate(-getCurrentAngle());
        float[] fArr = this.f11067i;
        float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
        float[] fArrB = g.b(this.f11049z);
        this.A.mapPoints(fArrCopyOf);
        this.A.mapPoints(fArrB);
        RectF rectFD = g.d(fArrCopyOf);
        RectF rectFD2 = g.d(fArrB);
        float f8 = rectFD.left - rectFD2.left;
        float f9 = rectFD.top - rectFD2.top;
        float f10 = rectFD.right - rectFD2.right;
        float f11 = rectFD.bottom - rectFD2.bottom;
        float[] fArr2 = new float[4];
        if (f8 <= 0.0f) {
            f8 = 0.0f;
        }
        fArr2[0] = f8;
        if (f9 <= 0.0f) {
            f9 = 0.0f;
        }
        fArr2[1] = f9;
        if (f10 >= 0.0f) {
            f10 = 0.0f;
        }
        fArr2[2] = f10;
        if (f11 >= 0.0f) {
            f11 = 0.0f;
        }
        fArr2[3] = f11;
        this.A.reset();
        this.A.setRotate(getCurrentAngle());
        this.A.mapPoints(fArr2);
        return fArr2;
    }

    private void t() {
        if (getDrawable() == null) {
            return;
        }
        u(r0.getIntrinsicWidth(), r0.getIntrinsicHeight());
    }

    private void u(float f8, float f9) {
        float fMin = Math.min(Math.min(this.f11049z.width() / f8, this.f11049z.width() / f9), Math.min(this.f11049z.height() / f9, this.f11049z.height() / f8));
        this.H = fMin;
        this.G = fMin * this.C;
    }

    protected void A(TypedArray typedArray) {
        float fAbs = Math.abs(typedArray.getFloat(R.styleable.ucrop_UCropView_ucrop_aspect_ratio_x, 0.0f));
        float fAbs2 = Math.abs(typedArray.getFloat(R.styleable.ucrop_UCropView_ucrop_aspect_ratio_y, 0.0f));
        if (fAbs == 0.0f || fAbs2 == 0.0f) {
            this.B = 0.0f;
        } else {
            this.B = fAbs / fAbs2;
        }
    }

    public void B() {
        setImageToWrapCropBounds(true);
    }

    protected void D(float f8, float f9, float f10, long j8) {
        if (f8 > getMaxScale()) {
            f8 = getMaxScale();
        }
        float currentScale = getCurrentScale();
        b bVar = new b(this, j8, currentScale, f8 - currentScale, f9, f10);
        this.F = bVar;
        post(bVar);
    }

    public void E(float f8) {
        F(f8, this.f11049z.centerX(), this.f11049z.centerY());
    }

    public void F(float f8, float f9, float f10) {
        if (f8 <= getMaxScale()) {
            n(f8 / getCurrentScale(), f9, f10);
        }
    }

    public void G(float f8) {
        H(f8, this.f11049z.centerX(), this.f11049z.centerY());
    }

    public void H(float f8, float f9, float f10) {
        if (f8 >= getMinScale()) {
            n(f8 / getCurrentScale(), f9, f10);
        }
    }

    public c getCropBoundsChangeListener() {
        return this.D;
    }

    public float getMaxScale() {
        return this.G;
    }

    public float getMinScale() {
        return this.H;
    }

    public float getTargetAspectRatio() {
        return this.B;
    }

    @Override // com.yalantis.ucrop.view.b
    protected void l() {
        super.l();
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        if (this.B == 0.0f) {
            this.B = intrinsicWidth / intrinsicHeight;
        }
        int i8 = this.f11071m;
        float f8 = this.B;
        int i9 = (int) (i8 / f8);
        int i10 = this.f11072n;
        if (i9 > i10) {
            this.f11049z.set((i8 - ((int) (i10 * f8))) / 2, 0.0f, r4 + r2, i10);
        } else {
            this.f11049z.set(0.0f, (i10 - i9) / 2, i8, i9 + r6);
        }
        u(intrinsicWidth, intrinsicHeight);
        C(intrinsicWidth, intrinsicHeight);
        c cVar = this.D;
        if (cVar != null) {
            cVar.a(this.B);
        }
        b.InterfaceC0097b interfaceC0097b = this.f11073o;
        if (interfaceC0097b != null) {
            interfaceC0097b.d(getCurrentScale());
            this.f11073o.a(getCurrentAngle());
        }
    }

    @Override // com.yalantis.ucrop.view.b
    public void n(float f8, float f9, float f10) {
        if ((f8 <= 1.0f || getCurrentScale() * f8 > getMaxScale()) && (f8 >= 1.0f || getCurrentScale() * f8 < getMinScale())) {
            return;
        }
        super.n(f8, f9, f10);
    }

    public void setCropBoundsChangeListener(c cVar) {
        this.D = cVar;
    }

    public void setCropRect(RectF rectF) {
        this.B = rectF.width() / rectF.height();
        this.f11049z.set(rectF.left - getPaddingLeft(), rectF.top - getPaddingTop(), rectF.right - getPaddingRight(), rectF.bottom - getPaddingBottom());
        t();
        B();
    }

    public void setImageToWrapCropBounds(boolean z8) {
        float f8;
        float fMax;
        float f9;
        if (!this.f11077s || x()) {
            return;
        }
        float[] fArr = this.f11068j;
        float f10 = fArr[0];
        float f11 = fArr[1];
        float currentScale = getCurrentScale();
        float fCenterX = this.f11049z.centerX() - f10;
        float fCenterY = this.f11049z.centerY() - f11;
        this.A.reset();
        this.A.setTranslate(fCenterX, fCenterY);
        float[] fArr2 = this.f11067i;
        float[] fArrCopyOf = Arrays.copyOf(fArr2, fArr2.length);
        this.A.mapPoints(fArrCopyOf);
        boolean zY = y(fArrCopyOf);
        if (zY) {
            float[] fArrS = s();
            float f12 = -(fArrS[0] + fArrS[2]);
            f9 = -(fArrS[1] + fArrS[3]);
            f8 = f12;
            fMax = 0.0f;
        } else {
            RectF rectF = new RectF(this.f11049z);
            this.A.reset();
            this.A.setRotate(getCurrentAngle());
            this.A.mapRect(rectF);
            float[] fArrC = g.c(this.f11067i);
            f8 = fCenterX;
            fMax = (Math.max(rectF.width() / fArrC[0], rectF.height() / fArrC[1]) * currentScale) - currentScale;
            f9 = fCenterY;
        }
        if (z8) {
            RunnableC0096a runnableC0096a = new RunnableC0096a(this, this.K, f10, f11, f8, f9, currentScale, fMax, zY);
            this.E = runnableC0096a;
            post(runnableC0096a);
        } else {
            o(f8, f9);
            if (zY) {
                return;
            }
            F(currentScale + fMax, this.f11049z.centerX(), this.f11049z.centerY());
        }
    }

    public void setImageToWrapCropBoundsAnimDuration(long j8) {
        if (j8 <= 0) {
            throw new IllegalArgumentException("Animation duration cannot be negative value.");
        }
        this.K = j8;
    }

    public void setMaxResultImageSizeX(int i8) {
        this.I = i8;
    }

    public void setMaxResultImageSizeY(int i8) {
        this.J = i8;
    }

    public void setMaxScaleMultiplier(float f8) {
        this.C = f8;
    }

    public void setTargetAspectRatio(float f8) {
        if (getDrawable() == null) {
            this.B = f8;
            return;
        }
        if (f8 == 0.0f) {
            f8 = r0.getIntrinsicWidth() / r0.getIntrinsicHeight();
        }
        this.B = f8;
        c cVar = this.D;
        if (cVar != null) {
            cVar.a(this.B);
        }
    }

    public void v() {
        removeCallbacks(this.E);
        removeCallbacks(this.F);
    }

    public void w(Bitmap.CompressFormat compressFormat, int i8, p4.a aVar) {
        v();
        setImageToWrapCropBounds(false);
        q4.c cVar = new q4.c(this.f11049z, g.d(this.f11067i), getCurrentScale(), getCurrentAngle());
        q4.a aVar2 = new q4.a(this.I, this.J, compressFormat, i8, getImageInputPath(), getImageOutputPath(), getExifInfo());
        aVar2.j(getImageInputUri());
        aVar2.k(getImageOutputUri());
        new r4.a(getContext(), getViewBitmap(), cVar, aVar2, aVar).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    protected boolean x() {
        return y(this.f11067i);
    }

    protected boolean y(float[] fArr) {
        this.A.reset();
        this.A.setRotate(-getCurrentAngle());
        float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
        this.A.mapPoints(fArrCopyOf);
        float[] fArrB = g.b(this.f11049z);
        this.A.mapPoints(fArrB);
        return g.d(fArrCopyOf).contains(g.d(fArrB));
    }

    public void z(float f8) {
        m(f8, this.f11049z.centerX(), this.f11049z.centerY());
    }
}
