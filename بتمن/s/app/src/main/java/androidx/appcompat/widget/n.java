package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.appcompat.R;

/* loaded from: classes.dex */
public class n {

    /* renamed from: a, reason: collision with root package name */
    private final ImageView f1447a;

    /* renamed from: b, reason: collision with root package name */
    private u0 f1448b;

    /* renamed from: c, reason: collision with root package name */
    private u0 f1449c;

    /* renamed from: d, reason: collision with root package name */
    private u0 f1450d;

    public n(ImageView imageView) {
        this.f1447a = imageView;
    }

    private boolean a(Drawable drawable) {
        if (this.f1450d == null) {
            this.f1450d = new u0();
        }
        u0 u0Var = this.f1450d;
        u0Var.a();
        ColorStateList colorStateListA = androidx.core.widget.e.a(this.f1447a);
        if (colorStateListA != null) {
            u0Var.f1526d = true;
            u0Var.f1523a = colorStateListA;
        }
        PorterDuff.Mode modeB = androidx.core.widget.e.b(this.f1447a);
        if (modeB != null) {
            u0Var.f1525c = true;
            u0Var.f1524b = modeB;
        }
        if (!u0Var.f1526d && !u0Var.f1525c) {
            return false;
        }
        j.i(drawable, u0Var, this.f1447a.getDrawableState());
        return true;
    }

    private boolean j() {
        int i8 = Build.VERSION.SDK_INT;
        return i8 > 21 ? this.f1448b != null : i8 == 21;
    }

    void b() {
        Drawable drawable = this.f1447a.getDrawable();
        if (drawable != null) {
            e0.b(drawable);
        }
        if (drawable != null) {
            if (j() && a(drawable)) {
                return;
            }
            u0 u0Var = this.f1449c;
            if (u0Var != null) {
                j.i(drawable, u0Var, this.f1447a.getDrawableState());
                return;
            }
            u0 u0Var2 = this.f1448b;
            if (u0Var2 != null) {
                j.i(drawable, u0Var2, this.f1447a.getDrawableState());
            }
        }
    }

    ColorStateList c() {
        u0 u0Var = this.f1449c;
        if (u0Var != null) {
            return u0Var.f1523a;
        }
        return null;
    }

    PorterDuff.Mode d() {
        u0 u0Var = this.f1449c;
        if (u0Var != null) {
            return u0Var.f1524b;
        }
        return null;
    }

    boolean e() {
        return Build.VERSION.SDK_INT < 21 || !(this.f1447a.getBackground() instanceof RippleDrawable);
    }

    public void f(AttributeSet attributeSet, int i8) {
        int iM;
        Context context = this.f1447a.getContext();
        int[] iArr = R.styleable.AppCompatImageView;
        w0 w0VarU = w0.u(context, attributeSet, iArr, i8, 0);
        ImageView imageView = this.f1447a;
        androidx.core.view.v.R(imageView, imageView.getContext(), iArr, attributeSet, w0VarU.q(), i8, 0);
        try {
            Drawable drawable = this.f1447a.getDrawable();
            if (drawable == null && (iM = w0VarU.m(R.styleable.AppCompatImageView_srcCompat, -1)) != -1 && (drawable = e.a.d(this.f1447a.getContext(), iM)) != null) {
                this.f1447a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                e0.b(drawable);
            }
            int i9 = R.styleable.AppCompatImageView_tint;
            if (w0VarU.r(i9)) {
                androidx.core.widget.e.c(this.f1447a, w0VarU.c(i9));
            }
            int i10 = R.styleable.AppCompatImageView_tintMode;
            if (w0VarU.r(i10)) {
                androidx.core.widget.e.d(this.f1447a, e0.d(w0VarU.j(i10, -1), null));
            }
        } finally {
            w0VarU.v();
        }
    }

    public void g(int i8) {
        if (i8 != 0) {
            Drawable drawableD = e.a.d(this.f1447a.getContext(), i8);
            if (drawableD != null) {
                e0.b(drawableD);
            }
            this.f1447a.setImageDrawable(drawableD);
        } else {
            this.f1447a.setImageDrawable(null);
        }
        b();
    }

    void h(ColorStateList colorStateList) {
        if (this.f1449c == null) {
            this.f1449c = new u0();
        }
        u0 u0Var = this.f1449c;
        u0Var.f1523a = colorStateList;
        u0Var.f1526d = true;
        b();
    }

    void i(PorterDuff.Mode mode) {
        if (this.f1449c == null) {
            this.f1449c = new u0();
        }
        u0 u0Var = this.f1449c;
        u0Var.f1524b = mode;
        u0Var.f1525c = true;
        b();
    }
}
