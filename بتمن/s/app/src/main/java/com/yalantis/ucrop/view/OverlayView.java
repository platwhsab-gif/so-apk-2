package com.yalantis.ucrop.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.yalantis.ucrop.R;
import p4.d;
import s4.g;

/* loaded from: classes.dex */
public class OverlayView extends View {
    private float A;
    private float B;
    private int C;
    private int D;
    private int E;
    private int F;
    private d G;
    private boolean H;

    /* renamed from: g, reason: collision with root package name */
    private final RectF f11025g;

    /* renamed from: h, reason: collision with root package name */
    private final RectF f11026h;

    /* renamed from: i, reason: collision with root package name */
    protected int f11027i;

    /* renamed from: j, reason: collision with root package name */
    protected int f11028j;

    /* renamed from: k, reason: collision with root package name */
    protected float[] f11029k;

    /* renamed from: l, reason: collision with root package name */
    protected float[] f11030l;

    /* renamed from: m, reason: collision with root package name */
    private int f11031m;

    /* renamed from: n, reason: collision with root package name */
    private int f11032n;

    /* renamed from: o, reason: collision with root package name */
    private float f11033o;

    /* renamed from: p, reason: collision with root package name */
    private float[] f11034p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f11035q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f11036r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f11037s;

    /* renamed from: t, reason: collision with root package name */
    private int f11038t;

    /* renamed from: u, reason: collision with root package name */
    private Path f11039u;

    /* renamed from: v, reason: collision with root package name */
    private Paint f11040v;

    /* renamed from: w, reason: collision with root package name */
    private Paint f11041w;

    /* renamed from: x, reason: collision with root package name */
    private Paint f11042x;

    /* renamed from: y, reason: collision with root package name */
    private Paint f11043y;

    /* renamed from: z, reason: collision with root package name */
    private int f11044z;

    public OverlayView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public OverlayView(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f11025g = new RectF();
        this.f11026h = new RectF();
        this.f11034p = null;
        this.f11039u = new Path();
        this.f11040v = new Paint(1);
        this.f11041w = new Paint(1);
        this.f11042x = new Paint(1);
        this.f11043y = new Paint(1);
        this.f11044z = 0;
        this.A = -1.0f;
        this.B = -1.0f;
        this.C = -1;
        this.D = getResources().getDimensionPixelSize(R.dimen.ucrop_default_crop_rect_corner_touch_threshold);
        this.E = getResources().getDimensionPixelSize(R.dimen.ucrop_default_crop_rect_min_size);
        this.F = getResources().getDimensionPixelSize(R.dimen.ucrop_default_crop_rect_corner_touch_area_line_length);
        d();
    }

    private int c(float f8, float f9) {
        double d8 = this.D;
        int i8 = -1;
        for (int i9 = 0; i9 < 8; i9 += 2) {
            double dSqrt = Math.sqrt(Math.pow(f8 - this.f11029k[i9], 2.0d) + Math.pow(f9 - this.f11029k[i9 + 1], 2.0d));
            if (dSqrt < d8) {
                i8 = i9 / 2;
                d8 = dSqrt;
            }
        }
        if (this.f11044z == 1 && i8 < 0 && this.f11025g.contains(f8, f9)) {
            return 4;
        }
        return i8;
    }

    private void e(TypedArray typedArray) {
        int dimensionPixelSize = typedArray.getDimensionPixelSize(R.styleable.ucrop_UCropView_ucrop_frame_stroke_size, getResources().getDimensionPixelSize(R.dimen.ucrop_default_crop_frame_stoke_width));
        int color = typedArray.getColor(R.styleable.ucrop_UCropView_ucrop_frame_color, getResources().getColor(R.color.ucrop_color_default_crop_frame));
        this.f11042x.setStrokeWidth(dimensionPixelSize);
        this.f11042x.setColor(color);
        this.f11042x.setStyle(Paint.Style.STROKE);
        this.f11043y.setStrokeWidth(dimensionPixelSize * 3);
        this.f11043y.setColor(color);
        this.f11043y.setStyle(Paint.Style.STROKE);
    }

    private void f(TypedArray typedArray) {
        int dimensionPixelSize = typedArray.getDimensionPixelSize(R.styleable.ucrop_UCropView_ucrop_grid_stroke_size, getResources().getDimensionPixelSize(R.dimen.ucrop_default_crop_grid_stoke_width));
        int color = typedArray.getColor(R.styleable.ucrop_UCropView_ucrop_grid_color, getResources().getColor(R.color.ucrop_color_default_crop_grid));
        this.f11041w.setStrokeWidth(dimensionPixelSize);
        this.f11041w.setColor(color);
        this.f11031m = typedArray.getInt(R.styleable.ucrop_UCropView_ucrop_grid_row_count, 2);
        this.f11032n = typedArray.getInt(R.styleable.ucrop_UCropView_ucrop_grid_column_count, 2);
    }

    private void i(float f8, float f9) {
        this.f11026h.set(this.f11025g);
        int i8 = this.C;
        if (i8 == 0) {
            RectF rectF = this.f11026h;
            RectF rectF2 = this.f11025g;
            rectF.set(f8, f9, rectF2.right, rectF2.bottom);
        } else if (i8 == 1) {
            RectF rectF3 = this.f11026h;
            RectF rectF4 = this.f11025g;
            rectF3.set(rectF4.left, f9, f8, rectF4.bottom);
        } else if (i8 == 2) {
            RectF rectF5 = this.f11026h;
            RectF rectF6 = this.f11025g;
            rectF5.set(rectF6.left, rectF6.top, f8, f9);
        } else if (i8 == 3) {
            RectF rectF7 = this.f11026h;
            RectF rectF8 = this.f11025g;
            rectF7.set(f8, rectF8.top, rectF8.right, f9);
        } else if (i8 == 4) {
            this.f11026h.offset(f8 - this.A, f9 - this.B);
            if (this.f11026h.left <= getLeft() || this.f11026h.top <= getTop() || this.f11026h.right >= getRight() || this.f11026h.bottom >= getBottom()) {
                return;
            }
            this.f11025g.set(this.f11026h);
            j();
            postInvalidate();
            return;
        }
        boolean z8 = this.f11026h.height() >= ((float) this.E);
        boolean z9 = this.f11026h.width() >= ((float) this.E);
        RectF rectF9 = this.f11025g;
        rectF9.set(z9 ? this.f11026h.left : rectF9.left, z8 ? this.f11026h.top : rectF9.top, z9 ? this.f11026h.right : rectF9.right, z8 ? this.f11026h.bottom : rectF9.bottom);
        if (z8 || z9) {
            j();
            postInvalidate();
        }
    }

    private void j() {
        this.f11029k = g.b(this.f11025g);
        this.f11030l = g.a(this.f11025g);
        this.f11034p = null;
        this.f11039u.reset();
        this.f11039u.addCircle(this.f11025g.centerX(), this.f11025g.centerY(), Math.min(this.f11025g.width(), this.f11025g.height()) / 2.0f, Path.Direction.CW);
    }

    protected void a(Canvas canvas) {
        if (this.f11036r) {
            if (this.f11034p == null && !this.f11025g.isEmpty()) {
                this.f11034p = new float[(this.f11031m * 4) + (this.f11032n * 4)];
                int i8 = 0;
                for (int i9 = 0; i9 < this.f11031m; i9++) {
                    float[] fArr = this.f11034p;
                    int i10 = i8 + 1;
                    RectF rectF = this.f11025g;
                    fArr[i8] = rectF.left;
                    int i11 = i10 + 1;
                    float f8 = i9 + 1.0f;
                    float fHeight = rectF.height() * (f8 / (this.f11031m + 1));
                    RectF rectF2 = this.f11025g;
                    fArr[i10] = fHeight + rectF2.top;
                    float[] fArr2 = this.f11034p;
                    int i12 = i11 + 1;
                    fArr2[i11] = rectF2.right;
                    i8 = i12 + 1;
                    fArr2[i12] = (rectF2.height() * (f8 / (this.f11031m + 1))) + this.f11025g.top;
                }
                for (int i13 = 0; i13 < this.f11032n; i13++) {
                    float[] fArr3 = this.f11034p;
                    int i14 = i8 + 1;
                    float f9 = i13 + 1.0f;
                    float fWidth = this.f11025g.width() * (f9 / (this.f11032n + 1));
                    RectF rectF3 = this.f11025g;
                    fArr3[i8] = fWidth + rectF3.left;
                    float[] fArr4 = this.f11034p;
                    int i15 = i14 + 1;
                    fArr4[i14] = rectF3.top;
                    int i16 = i15 + 1;
                    float fWidth2 = rectF3.width() * (f9 / (this.f11032n + 1));
                    RectF rectF4 = this.f11025g;
                    fArr4[i15] = fWidth2 + rectF4.left;
                    i8 = i16 + 1;
                    this.f11034p[i16] = rectF4.bottom;
                }
            }
            float[] fArr5 = this.f11034p;
            if (fArr5 != null) {
                canvas.drawLines(fArr5, this.f11041w);
            }
        }
        if (this.f11035q) {
            canvas.drawRect(this.f11025g, this.f11042x);
        }
        if (this.f11044z != 0) {
            canvas.save();
            this.f11026h.set(this.f11025g);
            this.f11026h.inset(this.F, -r1);
            canvas.clipRect(this.f11026h, Region.Op.DIFFERENCE);
            this.f11026h.set(this.f11025g);
            this.f11026h.inset(-r1, this.F);
            canvas.clipRect(this.f11026h, Region.Op.DIFFERENCE);
            canvas.drawRect(this.f11025g, this.f11043y);
            canvas.restore();
        }
    }

    protected void b(Canvas canvas) {
        canvas.save();
        if (this.f11037s) {
            canvas.clipPath(this.f11039u, Region.Op.DIFFERENCE);
        } else {
            canvas.clipRect(this.f11025g, Region.Op.DIFFERENCE);
        }
        canvas.drawColor(this.f11038t);
        canvas.restore();
        if (this.f11037s) {
            canvas.drawCircle(this.f11025g.centerX(), this.f11025g.centerY(), Math.min(this.f11025g.width(), this.f11025g.height()) / 2.0f, this.f11040v);
        }
    }

    protected void d() {
        if (Build.VERSION.SDK_INT < 18) {
            setLayerType(1, null);
        }
    }

    protected void g(TypedArray typedArray) {
        this.f11037s = typedArray.getBoolean(R.styleable.ucrop_UCropView_ucrop_circle_dimmed_layer, false);
        int color = typedArray.getColor(R.styleable.ucrop_UCropView_ucrop_dimmed_color, getResources().getColor(R.color.ucrop_color_default_dimmed));
        this.f11038t = color;
        this.f11040v.setColor(color);
        this.f11040v.setStyle(Paint.Style.STROKE);
        this.f11040v.setStrokeWidth(1.0f);
        e(typedArray);
        this.f11035q = typedArray.getBoolean(R.styleable.ucrop_UCropView_ucrop_show_frame, true);
        f(typedArray);
        this.f11036r = typedArray.getBoolean(R.styleable.ucrop_UCropView_ucrop_show_grid, true);
    }

    public RectF getCropViewRect() {
        return this.f11025g;
    }

    public int getFreestyleCropMode() {
        return this.f11044z;
    }

    public d getOverlayViewChangeListener() {
        return this.G;
    }

    public void h() {
        int i8 = this.f11027i;
        float f8 = this.f11033o;
        int i9 = (int) (i8 / f8);
        int i10 = this.f11028j;
        if (i9 > i10) {
            int i11 = (i8 - ((int) (i10 * f8))) / 2;
            this.f11025g.set(getPaddingLeft() + i11, getPaddingTop(), getPaddingLeft() + r1 + i11, getPaddingTop() + this.f11028j);
        } else {
            int i12 = (i10 - i9) / 2;
            this.f11025g.set(getPaddingLeft(), getPaddingTop() + i12, getPaddingLeft() + this.f11027i, getPaddingTop() + i9 + i12);
        }
        d dVar = this.G;
        if (dVar != null) {
            dVar.a(this.f11025g);
        }
        j();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        b(canvas);
        a(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        super.onLayout(z8, i8, i9, i10, i11);
        if (z8) {
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int width = getWidth() - getPaddingRight();
            int height = getHeight() - getPaddingBottom();
            this.f11027i = width - paddingLeft;
            this.f11028j = height - paddingTop;
            if (this.H) {
                this.H = false;
                setTargetAspectRatio(this.f11033o);
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f11025g.isEmpty() && this.f11044z != 0) {
            float x8 = motionEvent.getX();
            float y8 = motionEvent.getY();
            if ((motionEvent.getAction() & 255) == 0) {
                int iC = c(x8, y8);
                this.C = iC;
                boolean z8 = iC != -1;
                if (!z8) {
                    this.A = -1.0f;
                    this.B = -1.0f;
                } else if (this.A < 0.0f) {
                    this.A = x8;
                    this.B = y8;
                }
                return z8;
            }
            if ((motionEvent.getAction() & 255) == 2 && motionEvent.getPointerCount() == 1 && this.C != -1) {
                float fMin = Math.min(Math.max(x8, getPaddingLeft()), getWidth() - getPaddingRight());
                float fMin2 = Math.min(Math.max(y8, getPaddingTop()), getHeight() - getPaddingBottom());
                i(fMin, fMin2);
                this.A = fMin;
                this.B = fMin2;
                return true;
            }
            if ((motionEvent.getAction() & 255) == 1) {
                this.A = -1.0f;
                this.B = -1.0f;
                this.C = -1;
                d dVar = this.G;
                if (dVar != null) {
                    dVar.a(this.f11025g);
                }
            }
        }
        return false;
    }

    public void setCircleDimmedLayer(boolean z8) {
        this.f11037s = z8;
    }

    public void setCropFrameColor(int i8) {
        this.f11042x.setColor(i8);
    }

    public void setCropFrameStrokeWidth(int i8) {
        this.f11042x.setStrokeWidth(i8);
    }

    public void setCropGridColor(int i8) {
        this.f11041w.setColor(i8);
    }

    public void setCropGridColumnCount(int i8) {
        this.f11032n = i8;
        this.f11034p = null;
    }

    public void setCropGridRowCount(int i8) {
        this.f11031m = i8;
        this.f11034p = null;
    }

    public void setCropGridStrokeWidth(int i8) {
        this.f11041w.setStrokeWidth(i8);
    }

    public void setDimmedColor(int i8) {
        this.f11038t = i8;
    }

    @Deprecated
    public void setFreestyleCropEnabled(boolean z8) {
        this.f11044z = z8 ? 1 : 0;
    }

    public void setFreestyleCropMode(int i8) {
        this.f11044z = i8;
        postInvalidate();
    }

    public void setOverlayViewChangeListener(d dVar) {
        this.G = dVar;
    }

    public void setShowCropFrame(boolean z8) {
        this.f11035q = z8;
    }

    public void setShowCropGrid(boolean z8) {
        this.f11036r = z8;
    }

    public void setTargetAspectRatio(float f8) {
        this.f11033o = f8;
        if (this.f11027i <= 0) {
            this.H = true;
        } else {
            h();
            postInvalidate();
        }
    }
}
