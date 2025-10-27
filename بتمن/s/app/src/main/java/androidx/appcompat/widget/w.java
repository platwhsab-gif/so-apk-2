package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import androidx.appcompat.R;

/* loaded from: classes.dex */
class w extends r {

    /* renamed from: d, reason: collision with root package name */
    private final SeekBar f1529d;

    /* renamed from: e, reason: collision with root package name */
    private Drawable f1530e;

    /* renamed from: f, reason: collision with root package name */
    private ColorStateList f1531f;

    /* renamed from: g, reason: collision with root package name */
    private PorterDuff.Mode f1532g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f1533h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f1534i;

    w(SeekBar seekBar) {
        super(seekBar);
        this.f1531f = null;
        this.f1532g = null;
        this.f1533h = false;
        this.f1534i = false;
        this.f1529d = seekBar;
    }

    private void f() {
        Drawable drawable = this.f1530e;
        if (drawable != null) {
            if (this.f1533h || this.f1534i) {
                Drawable drawableP = p.a.p(drawable.mutate());
                this.f1530e = drawableP;
                if (this.f1533h) {
                    p.a.n(drawableP, this.f1531f);
                }
                if (this.f1534i) {
                    p.a.o(this.f1530e, this.f1532g);
                }
                if (this.f1530e.isStateful()) {
                    this.f1530e.setState(this.f1529d.getDrawableState());
                }
            }
        }
    }

    @Override // androidx.appcompat.widget.r
    void c(AttributeSet attributeSet, int i8) throws SecurityException {
        super.c(attributeSet, i8);
        Context context = this.f1529d.getContext();
        int[] iArr = R.styleable.AppCompatSeekBar;
        w0 w0VarU = w0.u(context, attributeSet, iArr, i8, 0);
        SeekBar seekBar = this.f1529d;
        androidx.core.view.v.R(seekBar, seekBar.getContext(), iArr, attributeSet, w0VarU.q(), i8, 0);
        Drawable drawableG = w0VarU.g(R.styleable.AppCompatSeekBar_android_thumb);
        if (drawableG != null) {
            this.f1529d.setThumb(drawableG);
        }
        j(w0VarU.f(R.styleable.AppCompatSeekBar_tickMark));
        int i9 = R.styleable.AppCompatSeekBar_tickMarkTintMode;
        if (w0VarU.r(i9)) {
            this.f1532g = e0.d(w0VarU.j(i9, -1), this.f1532g);
            this.f1534i = true;
        }
        int i10 = R.styleable.AppCompatSeekBar_tickMarkTint;
        if (w0VarU.r(i10)) {
            this.f1531f = w0VarU.c(i10);
            this.f1533h = true;
        }
        w0VarU.v();
        f();
    }

    void g(Canvas canvas) {
        if (this.f1530e != null) {
            int max = this.f1529d.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f1530e.getIntrinsicWidth();
                int intrinsicHeight = this.f1530e.getIntrinsicHeight();
                int i8 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i9 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f1530e.setBounds(-i8, -i9, i8, i9);
                float width = ((this.f1529d.getWidth() - this.f1529d.getPaddingLeft()) - this.f1529d.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(this.f1529d.getPaddingLeft(), this.f1529d.getHeight() / 2);
                for (int i10 = 0; i10 <= max; i10++) {
                    this.f1530e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }

    void h() {
        Drawable drawable = this.f1530e;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f1529d.getDrawableState())) {
            this.f1529d.invalidateDrawable(drawable);
        }
    }

    void i() {
        Drawable drawable = this.f1530e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    void j(Drawable drawable) throws SecurityException {
        Drawable drawable2 = this.f1530e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f1530e = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f1529d);
            p.a.l(drawable, androidx.core.view.v.t(this.f1529d));
            if (drawable.isStateful()) {
                drawable.setState(this.f1529d.getDrawableState());
            }
            f();
        }
        this.f1529d.invalidate();
    }
}
