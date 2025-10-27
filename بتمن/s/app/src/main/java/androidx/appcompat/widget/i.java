package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.appcompat.R;

/* loaded from: classes.dex */
class i {

    /* renamed from: a, reason: collision with root package name */
    private final CompoundButton f1370a;

    /* renamed from: b, reason: collision with root package name */
    private ColorStateList f1371b = null;

    /* renamed from: c, reason: collision with root package name */
    private PorterDuff.Mode f1372c = null;

    /* renamed from: d, reason: collision with root package name */
    private boolean f1373d = false;

    /* renamed from: e, reason: collision with root package name */
    private boolean f1374e = false;

    /* renamed from: f, reason: collision with root package name */
    private boolean f1375f;

    i(CompoundButton compoundButton) {
        this.f1370a = compoundButton;
    }

    void a() {
        Drawable drawableA = androidx.core.widget.c.a(this.f1370a);
        if (drawableA != null) {
            if (this.f1373d || this.f1374e) {
                Drawable drawableMutate = p.a.p(drawableA).mutate();
                if (this.f1373d) {
                    p.a.n(drawableMutate, this.f1371b);
                }
                if (this.f1374e) {
                    p.a.o(drawableMutate, this.f1372c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f1370a.getDrawableState());
                }
                this.f1370a.setButtonDrawable(drawableMutate);
            }
        }
    }

    int b(int i8) {
        Drawable drawableA;
        return (Build.VERSION.SDK_INT >= 17 || (drawableA = androidx.core.widget.c.a(this.f1370a)) == null) ? i8 : i8 + drawableA.getIntrinsicWidth();
    }

    ColorStateList c() {
        return this.f1371b;
    }

    PorterDuff.Mode d() {
        return this.f1372c;
    }

    void e(AttributeSet attributeSet, int i8) {
        boolean z8;
        int iM;
        int iM2;
        Context context = this.f1370a.getContext();
        int[] iArr = R.styleable.CompoundButton;
        w0 w0VarU = w0.u(context, attributeSet, iArr, i8, 0);
        CompoundButton compoundButton = this.f1370a;
        androidx.core.view.v.R(compoundButton, compoundButton.getContext(), iArr, attributeSet, w0VarU.q(), i8, 0);
        try {
            int i9 = R.styleable.CompoundButton_buttonCompat;
            if (!w0VarU.r(i9) || (iM2 = w0VarU.m(i9, 0)) == 0) {
                z8 = false;
            } else {
                try {
                    CompoundButton compoundButton2 = this.f1370a;
                    compoundButton2.setButtonDrawable(e.a.d(compoundButton2.getContext(), iM2));
                    z8 = true;
                } catch (Resources.NotFoundException unused) {
                }
            }
            if (!z8) {
                int i10 = R.styleable.CompoundButton_android_button;
                if (w0VarU.r(i10) && (iM = w0VarU.m(i10, 0)) != 0) {
                    CompoundButton compoundButton3 = this.f1370a;
                    compoundButton3.setButtonDrawable(e.a.d(compoundButton3.getContext(), iM));
                }
            }
            int i11 = R.styleable.CompoundButton_buttonTint;
            if (w0VarU.r(i11)) {
                androidx.core.widget.c.b(this.f1370a, w0VarU.c(i11));
            }
            int i12 = R.styleable.CompoundButton_buttonTintMode;
            if (w0VarU.r(i12)) {
                androidx.core.widget.c.c(this.f1370a, e0.d(w0VarU.j(i12, -1), null));
            }
        } finally {
            w0VarU.v();
        }
    }

    void f() {
        if (this.f1375f) {
            this.f1375f = false;
        } else {
            this.f1375f = true;
            a();
        }
    }

    void g(ColorStateList colorStateList) {
        this.f1371b = colorStateList;
        this.f1373d = true;
        a();
    }

    void h(PorterDuff.Mode mode) {
        this.f1372c = mode;
        this.f1374e = true;
        a();
    }
}
