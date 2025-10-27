package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.appcompat.R;
import java.lang.ref.WeakReference;
import n.h;

/* loaded from: classes.dex */
class y {

    /* renamed from: a, reason: collision with root package name */
    private final TextView f1562a;

    /* renamed from: b, reason: collision with root package name */
    private u0 f1563b;

    /* renamed from: c, reason: collision with root package name */
    private u0 f1564c;

    /* renamed from: d, reason: collision with root package name */
    private u0 f1565d;

    /* renamed from: e, reason: collision with root package name */
    private u0 f1566e;

    /* renamed from: f, reason: collision with root package name */
    private u0 f1567f;

    /* renamed from: g, reason: collision with root package name */
    private u0 f1568g;

    /* renamed from: h, reason: collision with root package name */
    private u0 f1569h;

    /* renamed from: i, reason: collision with root package name */
    private final a0 f1570i;

    /* renamed from: j, reason: collision with root package name */
    private int f1571j = 0;

    /* renamed from: k, reason: collision with root package name */
    private int f1572k = -1;

    /* renamed from: l, reason: collision with root package name */
    private Typeface f1573l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f1574m;

    class a extends h.d {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f1575a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f1576b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ WeakReference f1577c;

        a(int i8, int i9, WeakReference weakReference) {
            this.f1575a = i8;
            this.f1576b = i9;
            this.f1577c = weakReference;
        }

        @Override // n.h.d
        public void d(int i8) {
        }

        @Override // n.h.d
        public void e(Typeface typeface) {
            int i8;
            if (Build.VERSION.SDK_INT >= 28 && (i8 = this.f1575a) != -1) {
                typeface = Typeface.create(typeface, i8, (this.f1576b & 2) != 0);
            }
            y.this.n(this.f1577c, typeface);
        }
    }

    class b implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ TextView f1579g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ Typeface f1580h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f1581i;

        b(TextView textView, Typeface typeface, int i8) {
            this.f1579g = textView;
            this.f1580h = typeface;
            this.f1581i = i8;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f1579g.setTypeface(this.f1580h, this.f1581i);
        }
    }

    y(TextView textView) {
        this.f1562a = textView;
        this.f1570i = new a0(textView);
    }

    private void B(int i8, float f8) {
        this.f1570i.y(i8, f8);
    }

    private void C(Context context, w0 w0Var) {
        String strN;
        Typeface typefaceCreate;
        Typeface typeface;
        this.f1571j = w0Var.j(R.styleable.TextAppearance_android_textStyle, this.f1571j);
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 28) {
            int iJ = w0Var.j(R.styleable.TextAppearance_android_textFontWeight, -1);
            this.f1572k = iJ;
            if (iJ != -1) {
                this.f1571j = (this.f1571j & 2) | 0;
            }
        }
        int i9 = R.styleable.TextAppearance_android_fontFamily;
        if (!w0Var.r(i9) && !w0Var.r(R.styleable.TextAppearance_fontFamily)) {
            int i10 = R.styleable.TextAppearance_android_typeface;
            if (w0Var.r(i10)) {
                this.f1574m = false;
                int iJ2 = w0Var.j(i10, 1);
                if (iJ2 == 1) {
                    typeface = Typeface.SANS_SERIF;
                } else if (iJ2 == 2) {
                    typeface = Typeface.SERIF;
                } else if (iJ2 != 3) {
                    return;
                } else {
                    typeface = Typeface.MONOSPACE;
                }
                this.f1573l = typeface;
                return;
            }
            return;
        }
        this.f1573l = null;
        int i11 = R.styleable.TextAppearance_fontFamily;
        if (w0Var.r(i11)) {
            i9 = i11;
        }
        int i12 = this.f1572k;
        int i13 = this.f1571j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceI = w0Var.i(i9, this.f1571j, new a(i12, i13, new WeakReference(this.f1562a)));
                if (typefaceI != null) {
                    if (i8 >= 28 && this.f1572k != -1) {
                        typefaceI = Typeface.create(Typeface.create(typefaceI, 0), this.f1572k, (this.f1571j & 2) != 0);
                    }
                    this.f1573l = typefaceI;
                }
                this.f1574m = this.f1573l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f1573l != null || (strN = w0Var.n(i9)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f1572k == -1) {
            typefaceCreate = Typeface.create(strN, this.f1571j);
        } else {
            typefaceCreate = Typeface.create(Typeface.create(strN, 0), this.f1572k, (this.f1571j & 2) != 0);
        }
        this.f1573l = typefaceCreate;
    }

    private void a(Drawable drawable, u0 u0Var) {
        if (drawable == null || u0Var == null) {
            return;
        }
        j.i(drawable, u0Var, this.f1562a.getDrawableState());
    }

    private static u0 d(Context context, j jVar, int i8) {
        ColorStateList colorStateListF = jVar.f(context, i8);
        if (colorStateListF == null) {
            return null;
        }
        u0 u0Var = new u0();
        u0Var.f1526d = true;
        u0Var.f1523a = colorStateListF;
        return u0Var;
    }

    private void y(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 17 && (drawable5 != null || drawable6 != null)) {
            Drawable[] compoundDrawablesRelative = this.f1562a.getCompoundDrawablesRelative();
            TextView textView = this.f1562a;
            if (drawable5 == null) {
                drawable5 = compoundDrawablesRelative[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative[1];
            }
            if (drawable6 == null) {
                drawable6 = compoundDrawablesRelative[2];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
            return;
        }
        if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
            return;
        }
        if (i8 >= 17) {
            Drawable[] compoundDrawablesRelative2 = this.f1562a.getCompoundDrawablesRelative();
            if (compoundDrawablesRelative2[0] != null || compoundDrawablesRelative2[2] != null) {
                TextView textView2 = this.f1562a;
                Drawable drawable7 = compoundDrawablesRelative2[0];
                if (drawable2 == null) {
                    drawable2 = compoundDrawablesRelative2[1];
                }
                Drawable drawable8 = compoundDrawablesRelative2[2];
                if (drawable4 == null) {
                    drawable4 = compoundDrawablesRelative2[3];
                }
                textView2.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable7, drawable2, drawable8, drawable4);
                return;
            }
        }
        Drawable[] compoundDrawables = this.f1562a.getCompoundDrawables();
        TextView textView3 = this.f1562a;
        if (drawable == null) {
            drawable = compoundDrawables[0];
        }
        if (drawable2 == null) {
            drawable2 = compoundDrawables[1];
        }
        if (drawable3 == null) {
            drawable3 = compoundDrawables[2];
        }
        if (drawable4 == null) {
            drawable4 = compoundDrawables[3];
        }
        textView3.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    private void z() {
        u0 u0Var = this.f1569h;
        this.f1563b = u0Var;
        this.f1564c = u0Var;
        this.f1565d = u0Var;
        this.f1566e = u0Var;
        this.f1567f = u0Var;
        this.f1568g = u0Var;
    }

    void A(int i8, float f8) {
        if (androidx.core.widget.b.f1924b || l()) {
            return;
        }
        B(i8, f8);
    }

    void b() {
        if (this.f1563b != null || this.f1564c != null || this.f1565d != null || this.f1566e != null) {
            Drawable[] compoundDrawables = this.f1562a.getCompoundDrawables();
            a(compoundDrawables[0], this.f1563b);
            a(compoundDrawables[1], this.f1564c);
            a(compoundDrawables[2], this.f1565d);
            a(compoundDrawables[3], this.f1566e);
        }
        if (Build.VERSION.SDK_INT >= 17) {
            if (this.f1567f == null && this.f1568g == null) {
                return;
            }
            Drawable[] compoundDrawablesRelative = this.f1562a.getCompoundDrawablesRelative();
            a(compoundDrawablesRelative[0], this.f1567f);
            a(compoundDrawablesRelative[2], this.f1568g);
        }
    }

    void c() {
        this.f1570i.b();
    }

    int e() {
        return this.f1570i.j();
    }

    int f() {
        return this.f1570i.k();
    }

    int g() {
        return this.f1570i.l();
    }

    int[] h() {
        return this.f1570i.m();
    }

    int i() {
        return this.f1570i.n();
    }

    ColorStateList j() {
        u0 u0Var = this.f1569h;
        if (u0Var != null) {
            return u0Var.f1523a;
        }
        return null;
    }

    PorterDuff.Mode k() {
        u0 u0Var = this.f1569h;
        if (u0Var != null) {
            return u0Var.f1524b;
        }
        return null;
    }

    boolean l() {
        return this.f1570i.s();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01a6  */
    @android.annotation.SuppressLint({"NewApi"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m(android.util.AttributeSet r24, int r25) {
        /*
            Method dump skipped, instructions count: 794
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.y.m(android.util.AttributeSet, int):void");
    }

    void n(WeakReference<TextView> weakReference, Typeface typeface) {
        if (this.f1574m) {
            this.f1573l = typeface;
            TextView textView = weakReference.get();
            if (textView != null) {
                if (androidx.core.view.v.D(textView)) {
                    textView.post(new b(textView, typeface, this.f1571j));
                } else {
                    textView.setTypeface(typeface, this.f1571j);
                }
            }
        }
    }

    void o(boolean z8, int i8, int i9, int i10, int i11) {
        if (androidx.core.widget.b.f1924b) {
            return;
        }
        c();
    }

    void p() {
        b();
    }

    void q(Context context, int i8) {
        String strN;
        ColorStateList colorStateListC;
        ColorStateList colorStateListC2;
        ColorStateList colorStateListC3;
        w0 w0VarS = w0.s(context, i8, R.styleable.TextAppearance);
        int i9 = R.styleable.TextAppearance_textAllCaps;
        if (w0VarS.r(i9)) {
            s(w0VarS.a(i9, false));
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 23) {
            int i11 = R.styleable.TextAppearance_android_textColor;
            if (w0VarS.r(i11) && (colorStateListC3 = w0VarS.c(i11)) != null) {
                this.f1562a.setTextColor(colorStateListC3);
            }
            int i12 = R.styleable.TextAppearance_android_textColorLink;
            if (w0VarS.r(i12) && (colorStateListC2 = w0VarS.c(i12)) != null) {
                this.f1562a.setLinkTextColor(colorStateListC2);
            }
            int i13 = R.styleable.TextAppearance_android_textColorHint;
            if (w0VarS.r(i13) && (colorStateListC = w0VarS.c(i13)) != null) {
                this.f1562a.setHintTextColor(colorStateListC);
            }
        }
        int i14 = R.styleable.TextAppearance_android_textSize;
        if (w0VarS.r(i14) && w0VarS.e(i14, -1) == 0) {
            this.f1562a.setTextSize(0, 0.0f);
        }
        C(context, w0VarS);
        if (i10 >= 26) {
            int i15 = R.styleable.TextAppearance_fontVariationSettings;
            if (w0VarS.r(i15) && (strN = w0VarS.n(i15)) != null) {
                this.f1562a.setFontVariationSettings(strN);
            }
        }
        w0VarS.v();
        Typeface typeface = this.f1573l;
        if (typeface != null) {
            this.f1562a.setTypeface(typeface, this.f1571j);
        }
    }

    void r(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 30 || inputConnection == null) {
            return;
        }
        y.a.f(editorInfo, textView.getText());
    }

    void s(boolean z8) {
        this.f1562a.setAllCaps(z8);
    }

    void t(int i8, int i9, int i10, int i11) throws IllegalArgumentException {
        this.f1570i.u(i8, i9, i10, i11);
    }

    void u(int[] iArr, int i8) throws IllegalArgumentException {
        this.f1570i.v(iArr, i8);
    }

    void v(int i8) {
        this.f1570i.w(i8);
    }

    void w(ColorStateList colorStateList) {
        if (this.f1569h == null) {
            this.f1569h = new u0();
        }
        u0 u0Var = this.f1569h;
        u0Var.f1523a = colorStateList;
        u0Var.f1526d = colorStateList != null;
        z();
    }

    void x(PorterDuff.Mode mode) {
        if (this.f1569h == null) {
            this.f1569h = new u0();
        }
        u0 u0Var = this.f1569h;
        u0Var.f1524b = mode;
        u0Var.f1525c = mode != null;
        z();
    }
}
