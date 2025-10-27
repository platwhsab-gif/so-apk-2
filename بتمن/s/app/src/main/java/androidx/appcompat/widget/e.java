package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.R;

/* loaded from: classes.dex */
class e {

    /* renamed from: a, reason: collision with root package name */
    private final View f1326a;

    /* renamed from: d, reason: collision with root package name */
    private u0 f1329d;

    /* renamed from: e, reason: collision with root package name */
    private u0 f1330e;

    /* renamed from: f, reason: collision with root package name */
    private u0 f1331f;

    /* renamed from: c, reason: collision with root package name */
    private int f1328c = -1;

    /* renamed from: b, reason: collision with root package name */
    private final j f1327b = j.b();

    e(View view) {
        this.f1326a = view;
    }

    private boolean a(Drawable drawable) {
        if (this.f1331f == null) {
            this.f1331f = new u0();
        }
        u0 u0Var = this.f1331f;
        u0Var.a();
        ColorStateList colorStateListN = androidx.core.view.v.n(this.f1326a);
        if (colorStateListN != null) {
            u0Var.f1526d = true;
            u0Var.f1523a = colorStateListN;
        }
        PorterDuff.Mode modeO = androidx.core.view.v.o(this.f1326a);
        if (modeO != null) {
            u0Var.f1525c = true;
            u0Var.f1524b = modeO;
        }
        if (!u0Var.f1526d && !u0Var.f1525c) {
            return false;
        }
        j.i(drawable, u0Var, this.f1326a.getDrawableState());
        return true;
    }

    private boolean k() {
        int i8 = Build.VERSION.SDK_INT;
        return i8 > 21 ? this.f1329d != null : i8 == 21;
    }

    void b() {
        Drawable background = this.f1326a.getBackground();
        if (background != null) {
            if (k() && a(background)) {
                return;
            }
            u0 u0Var = this.f1330e;
            if (u0Var != null) {
                j.i(background, u0Var, this.f1326a.getDrawableState());
                return;
            }
            u0 u0Var2 = this.f1329d;
            if (u0Var2 != null) {
                j.i(background, u0Var2, this.f1326a.getDrawableState());
            }
        }
    }

    ColorStateList c() {
        u0 u0Var = this.f1330e;
        if (u0Var != null) {
            return u0Var.f1523a;
        }
        return null;
    }

    PorterDuff.Mode d() {
        u0 u0Var = this.f1330e;
        if (u0Var != null) {
            return u0Var.f1524b;
        }
        return null;
    }

    void e(AttributeSet attributeSet, int i8) {
        Context context = this.f1326a.getContext();
        int[] iArr = R.styleable.ViewBackgroundHelper;
        w0 w0VarU = w0.u(context, attributeSet, iArr, i8, 0);
        View view = this.f1326a;
        androidx.core.view.v.R(view, view.getContext(), iArr, attributeSet, w0VarU.q(), i8, 0);
        try {
            int i9 = R.styleable.ViewBackgroundHelper_android_background;
            if (w0VarU.r(i9)) {
                this.f1328c = w0VarU.m(i9, -1);
                ColorStateList colorStateListF = this.f1327b.f(this.f1326a.getContext(), this.f1328c);
                if (colorStateListF != null) {
                    h(colorStateListF);
                }
            }
            int i10 = R.styleable.ViewBackgroundHelper_backgroundTint;
            if (w0VarU.r(i10)) {
                androidx.core.view.v.V(this.f1326a, w0VarU.c(i10));
            }
            int i11 = R.styleable.ViewBackgroundHelper_backgroundTintMode;
            if (w0VarU.r(i11)) {
                androidx.core.view.v.W(this.f1326a, e0.d(w0VarU.j(i11, -1), null));
            }
        } finally {
            w0VarU.v();
        }
    }

    void f(Drawable drawable) {
        this.f1328c = -1;
        h(null);
        b();
    }

    void g(int i8) {
        this.f1328c = i8;
        j jVar = this.f1327b;
        h(jVar != null ? jVar.f(this.f1326a.getContext(), i8) : null);
        b();
    }

    void h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f1329d == null) {
                this.f1329d = new u0();
            }
            u0 u0Var = this.f1329d;
            u0Var.f1523a = colorStateList;
            u0Var.f1526d = true;
        } else {
            this.f1329d = null;
        }
        b();
    }

    void i(ColorStateList colorStateList) {
        if (this.f1330e == null) {
            this.f1330e = new u0();
        }
        u0 u0Var = this.f1330e;
        u0Var.f1523a = colorStateList;
        u0Var.f1526d = true;
        b();
    }

    void j(PorterDuff.Mode mode) {
        if (this.f1330e == null) {
            this.f1330e = new u0();
        }
        u0 u0Var = this.f1330e;
        u0Var.f1524b = mode;
        u0Var.f1525c = true;
        b();
    }
}
