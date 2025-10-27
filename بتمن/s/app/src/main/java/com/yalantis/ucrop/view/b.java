package com.yalantis.ucrop.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.ImageView;
import androidx.appcompat.widget.o;
import s4.d;
import s4.g;

/* loaded from: classes.dex */
public class b extends o {

    /* renamed from: i, reason: collision with root package name */
    protected final float[] f11067i;

    /* renamed from: j, reason: collision with root package name */
    protected final float[] f11068j;

    /* renamed from: k, reason: collision with root package name */
    private final float[] f11069k;

    /* renamed from: l, reason: collision with root package name */
    protected Matrix f11070l;

    /* renamed from: m, reason: collision with root package name */
    protected int f11071m;

    /* renamed from: n, reason: collision with root package name */
    protected int f11072n;

    /* renamed from: o, reason: collision with root package name */
    protected InterfaceC0097b f11073o;

    /* renamed from: p, reason: collision with root package name */
    private float[] f11074p;

    /* renamed from: q, reason: collision with root package name */
    private float[] f11075q;

    /* renamed from: r, reason: collision with root package name */
    protected boolean f11076r;

    /* renamed from: s, reason: collision with root package name */
    protected boolean f11077s;

    /* renamed from: t, reason: collision with root package name */
    private int f11078t;

    /* renamed from: u, reason: collision with root package name */
    private String f11079u;

    /* renamed from: v, reason: collision with root package name */
    private String f11080v;

    /* renamed from: w, reason: collision with root package name */
    private Uri f11081w;

    /* renamed from: x, reason: collision with root package name */
    private Uri f11082x;

    /* renamed from: y, reason: collision with root package name */
    private q4.b f11083y;

    class a implements p4.b {
        a() {
        }

        @Override // p4.b
        public void a(Exception exc) {
            Log.e("TransformImageView", "onFailure: setImageUri", exc);
            InterfaceC0097b interfaceC0097b = b.this.f11073o;
            if (interfaceC0097b != null) {
                interfaceC0097b.c(exc);
            }
        }

        @Override // p4.b
        public void b(Bitmap bitmap, q4.b bVar, Uri uri, Uri uri2) {
            b.this.f11081w = uri;
            b.this.f11082x = uri2;
            b.this.f11079u = uri.getPath();
            b.this.f11080v = uri2 != null ? uri2.getPath() : null;
            b.this.f11083y = bVar;
            b bVar2 = b.this;
            bVar2.f11076r = true;
            bVar2.setImageBitmap(bitmap);
        }
    }

    /* renamed from: com.yalantis.ucrop.view.b$b, reason: collision with other inner class name */
    public interface InterfaceC0097b {
        void a(float f8);

        void b();

        void c(Exception exc);

        void d(float f8);
    }

    public b(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public b(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f11067i = new float[8];
        this.f11068j = new float[2];
        this.f11069k = new float[9];
        this.f11070l = new Matrix();
        this.f11076r = false;
        this.f11077s = false;
        this.f11078t = 0;
        k();
    }

    private void q() {
        this.f11070l.mapPoints(this.f11067i, this.f11074p);
        this.f11070l.mapPoints(this.f11068j, this.f11075q);
    }

    public float getCurrentAngle() {
        return h(this.f11070l);
    }

    public float getCurrentScale() {
        return i(this.f11070l);
    }

    public q4.b getExifInfo() {
        return this.f11083y;
    }

    public String getImageInputPath() {
        return this.f11079u;
    }

    public Uri getImageInputUri() {
        return this.f11081w;
    }

    public String getImageOutputPath() {
        return this.f11080v;
    }

    public Uri getImageOutputUri() {
        return this.f11082x;
    }

    public int getMaxBitmapSize() {
        if (this.f11078t <= 0) {
            this.f11078t = s4.a.b(getContext());
        }
        return this.f11078t;
    }

    public Bitmap getViewBitmap() {
        if (getDrawable() == null || !(getDrawable() instanceof d)) {
            return null;
        }
        return ((d) getDrawable()).a();
    }

    public float h(Matrix matrix) {
        return (float) (-(Math.atan2(j(matrix, 1), j(matrix, 0)) * 57.29577951308232d));
    }

    public float i(Matrix matrix) {
        return (float) Math.sqrt(Math.pow(j(matrix, 0), 2.0d) + Math.pow(j(matrix, 3), 2.0d));
    }

    protected float j(Matrix matrix, int i8) {
        matrix.getValues(this.f11069k);
        return this.f11069k[i8];
    }

    protected void k() {
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    protected void l() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        Log.d("TransformImageView", String.format("Image size: [%d:%d]", Integer.valueOf((int) intrinsicWidth), Integer.valueOf((int) intrinsicHeight)));
        RectF rectF = new RectF(0.0f, 0.0f, intrinsicWidth, intrinsicHeight);
        this.f11074p = g.b(rectF);
        this.f11075q = g.a(rectF);
        this.f11077s = true;
        InterfaceC0097b interfaceC0097b = this.f11073o;
        if (interfaceC0097b != null) {
            interfaceC0097b.b();
        }
    }

    public void m(float f8, float f9, float f10) {
        if (f8 != 0.0f) {
            this.f11070l.postRotate(f8, f9, f10);
            setImageMatrix(this.f11070l);
            InterfaceC0097b interfaceC0097b = this.f11073o;
            if (interfaceC0097b != null) {
                interfaceC0097b.a(h(this.f11070l));
            }
        }
    }

    public void n(float f8, float f9, float f10) {
        if (f8 != 0.0f) {
            this.f11070l.postScale(f8, f8, f9, f10);
            setImageMatrix(this.f11070l);
            InterfaceC0097b interfaceC0097b = this.f11073o;
            if (interfaceC0097b != null) {
                interfaceC0097b.d(i(this.f11070l));
            }
        }
    }

    public void o(float f8, float f9) {
        if (f8 == 0.0f && f9 == 0.0f) {
            return;
        }
        this.f11070l.postTranslate(f8, f9);
        setImageMatrix(this.f11070l);
    }

    @Override // android.view.View
    protected void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        super.onLayout(z8, i8, i9, i10, i11);
        if (z8 || (this.f11076r && !this.f11077s)) {
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int width = getWidth() - getPaddingRight();
            int height = getHeight() - getPaddingBottom();
            this.f11071m = width - paddingLeft;
            this.f11072n = height - paddingTop;
            l();
        }
    }

    public void p(Uri uri, Uri uri2) throws Exception {
        int maxBitmapSize = getMaxBitmapSize();
        s4.a.d(getContext(), uri, uri2, maxBitmapSize, maxBitmapSize, new a());
    }

    @Override // androidx.appcompat.widget.o, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        setImageDrawable(new d(bitmap));
    }

    @Override // android.widget.ImageView
    public void setImageMatrix(Matrix matrix) {
        super.setImageMatrix(matrix);
        this.f11070l.set(matrix);
        q();
    }

    public void setMaxBitmapSize(int i8) {
        this.f11078t = i8;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType == ImageView.ScaleType.MATRIX) {
            super.setScaleType(scaleType);
        } else {
            Log.w("TransformImageView", "Invalid ScaleType. Only ScaleType.MATRIX can be used");
        }
    }

    public void setTransformImageListener(InterfaceC0097b interfaceC0097b) {
        this.f11073o = interfaceC0097b;
    }
}
