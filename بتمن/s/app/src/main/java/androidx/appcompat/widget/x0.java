package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.Toolbar;

/* loaded from: classes.dex */
public class x0 implements d0 {

    /* renamed from: a, reason: collision with root package name */
    Toolbar f1540a;

    /* renamed from: b, reason: collision with root package name */
    private int f1541b;

    /* renamed from: c, reason: collision with root package name */
    private View f1542c;

    /* renamed from: d, reason: collision with root package name */
    private View f1543d;

    /* renamed from: e, reason: collision with root package name */
    private Drawable f1544e;

    /* renamed from: f, reason: collision with root package name */
    private Drawable f1545f;

    /* renamed from: g, reason: collision with root package name */
    private Drawable f1546g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f1547h;

    /* renamed from: i, reason: collision with root package name */
    CharSequence f1548i;

    /* renamed from: j, reason: collision with root package name */
    private CharSequence f1549j;

    /* renamed from: k, reason: collision with root package name */
    private CharSequence f1550k;

    /* renamed from: l, reason: collision with root package name */
    Window.Callback f1551l;

    /* renamed from: m, reason: collision with root package name */
    boolean f1552m;

    /* renamed from: n, reason: collision with root package name */
    private c f1553n;

    /* renamed from: o, reason: collision with root package name */
    private int f1554o;

    /* renamed from: p, reason: collision with root package name */
    private int f1555p;

    /* renamed from: q, reason: collision with root package name */
    private Drawable f1556q;

    class a implements View.OnClickListener {

        /* renamed from: g, reason: collision with root package name */
        final h.a f1557g;

        a() {
            this.f1557g = new h.a(x0.this.f1540a.getContext(), 0, R.id.home, 0, 0, x0.this.f1548i);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            x0 x0Var = x0.this;
            Window.Callback callback = x0Var.f1551l;
            if (callback == null || !x0Var.f1552m) {
                return;
            }
            callback.onMenuItemSelected(0, this.f1557g);
        }
    }

    class b extends androidx.core.view.c0 {

        /* renamed from: a, reason: collision with root package name */
        private boolean f1559a = false;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f1560b;

        b(int i8) {
            this.f1560b = i8;
        }

        @Override // androidx.core.view.c0, androidx.core.view.b0
        public void a(View view) {
            this.f1559a = true;
        }

        @Override // androidx.core.view.b0
        public void b(View view) {
            if (this.f1559a) {
                return;
            }
            x0.this.f1540a.setVisibility(this.f1560b);
        }

        @Override // androidx.core.view.c0, androidx.core.view.b0
        public void c(View view) {
            x0.this.f1540a.setVisibility(0);
        }
    }

    public x0(Toolbar toolbar, boolean z8) {
        this(toolbar, z8, androidx.appcompat.R.string.abc_action_bar_up_description, androidx.appcompat.R.drawable.abc_ic_ab_back_material);
    }

    public x0(Toolbar toolbar, boolean z8, int i8, int i9) {
        Drawable drawable;
        this.f1554o = 0;
        this.f1555p = 0;
        this.f1540a = toolbar;
        this.f1548i = toolbar.getTitle();
        this.f1549j = toolbar.getSubtitle();
        this.f1547h = this.f1548i != null;
        this.f1546g = toolbar.getNavigationIcon();
        w0 w0VarU = w0.u(toolbar.getContext(), null, androidx.appcompat.R.styleable.ActionBar, androidx.appcompat.R.attr.actionBarStyle, 0);
        this.f1556q = w0VarU.f(androidx.appcompat.R.styleable.ActionBar_homeAsUpIndicator);
        if (z8) {
            CharSequence charSequenceO = w0VarU.o(androidx.appcompat.R.styleable.ActionBar_title);
            if (!TextUtils.isEmpty(charSequenceO)) {
                F(charSequenceO);
            }
            CharSequence charSequenceO2 = w0VarU.o(androidx.appcompat.R.styleable.ActionBar_subtitle);
            if (!TextUtils.isEmpty(charSequenceO2)) {
                E(charSequenceO2);
            }
            Drawable drawableF = w0VarU.f(androidx.appcompat.R.styleable.ActionBar_logo);
            if (drawableF != null) {
                A(drawableF);
            }
            Drawable drawableF2 = w0VarU.f(androidx.appcompat.R.styleable.ActionBar_icon);
            if (drawableF2 != null) {
                setIcon(drawableF2);
            }
            if (this.f1546g == null && (drawable = this.f1556q) != null) {
                D(drawable);
            }
            k(w0VarU.j(androidx.appcompat.R.styleable.ActionBar_displayOptions, 0));
            int iM = w0VarU.m(androidx.appcompat.R.styleable.ActionBar_customNavigationLayout, 0);
            if (iM != 0) {
                y(LayoutInflater.from(this.f1540a.getContext()).inflate(iM, (ViewGroup) this.f1540a, false));
                k(this.f1541b | 16);
            }
            int iL = w0VarU.l(androidx.appcompat.R.styleable.ActionBar_height, 0);
            if (iL > 0) {
                ViewGroup.LayoutParams layoutParams = this.f1540a.getLayoutParams();
                layoutParams.height = iL;
                this.f1540a.setLayoutParams(layoutParams);
            }
            int iD = w0VarU.d(androidx.appcompat.R.styleable.ActionBar_contentInsetStart, -1);
            int iD2 = w0VarU.d(androidx.appcompat.R.styleable.ActionBar_contentInsetEnd, -1);
            if (iD >= 0 || iD2 >= 0) {
                this.f1540a.H(Math.max(iD, 0), Math.max(iD2, 0));
            }
            int iM2 = w0VarU.m(androidx.appcompat.R.styleable.ActionBar_titleTextStyle, 0);
            if (iM2 != 0) {
                Toolbar toolbar2 = this.f1540a;
                toolbar2.L(toolbar2.getContext(), iM2);
            }
            int iM3 = w0VarU.m(androidx.appcompat.R.styleable.ActionBar_subtitleTextStyle, 0);
            if (iM3 != 0) {
                Toolbar toolbar3 = this.f1540a;
                toolbar3.K(toolbar3.getContext(), iM3);
            }
            int iM4 = w0VarU.m(androidx.appcompat.R.styleable.ActionBar_popupTheme, 0);
            if (iM4 != 0) {
                this.f1540a.setPopupTheme(iM4);
            }
        } else {
            this.f1541b = x();
        }
        w0VarU.v();
        z(i8);
        this.f1550k = this.f1540a.getNavigationContentDescription();
        this.f1540a.setNavigationOnClickListener(new a());
    }

    private void G(CharSequence charSequence) {
        this.f1548i = charSequence;
        if ((this.f1541b & 8) != 0) {
            this.f1540a.setTitle(charSequence);
        }
    }

    private void H() {
        if ((this.f1541b & 4) != 0) {
            if (TextUtils.isEmpty(this.f1550k)) {
                this.f1540a.setNavigationContentDescription(this.f1555p);
            } else {
                this.f1540a.setNavigationContentDescription(this.f1550k);
            }
        }
    }

    private void I() {
        Toolbar toolbar;
        Drawable drawable;
        if ((this.f1541b & 4) != 0) {
            toolbar = this.f1540a;
            drawable = this.f1546g;
            if (drawable == null) {
                drawable = this.f1556q;
            }
        } else {
            toolbar = this.f1540a;
            drawable = null;
        }
        toolbar.setNavigationIcon(drawable);
    }

    private void J() {
        Drawable drawable;
        int i8 = this.f1541b;
        if ((i8 & 2) == 0) {
            drawable = null;
        } else if ((i8 & 1) == 0 || (drawable = this.f1545f) == null) {
            drawable = this.f1544e;
        }
        this.f1540a.setLogo(drawable);
    }

    private int x() {
        if (this.f1540a.getNavigationIcon() == null) {
            return 11;
        }
        this.f1556q = this.f1540a.getNavigationIcon();
        return 15;
    }

    public void A(Drawable drawable) {
        this.f1545f = drawable;
        J();
    }

    public void B(int i8) {
        C(i8 == 0 ? null : getContext().getString(i8));
    }

    public void C(CharSequence charSequence) {
        this.f1550k = charSequence;
        H();
    }

    public void D(Drawable drawable) {
        this.f1546g = drawable;
        I();
    }

    public void E(CharSequence charSequence) {
        this.f1549j = charSequence;
        if ((this.f1541b & 8) != 0) {
            this.f1540a.setSubtitle(charSequence);
        }
    }

    public void F(CharSequence charSequence) {
        this.f1547h = true;
        G(charSequence);
    }

    @Override // androidx.appcompat.widget.d0
    public void a(Menu menu, j.a aVar) {
        if (this.f1553n == null) {
            c cVar = new c(this.f1540a.getContext());
            this.f1553n = cVar;
            cVar.p(androidx.appcompat.R.id.action_menu_presenter);
        }
        this.f1553n.g(aVar);
        this.f1540a.I((androidx.appcompat.view.menu.e) menu, this.f1553n);
    }

    @Override // androidx.appcompat.widget.d0
    public boolean b() {
        return this.f1540a.A();
    }

    @Override // androidx.appcompat.widget.d0
    public void c() {
        this.f1552m = true;
    }

    @Override // androidx.appcompat.widget.d0
    public void collapseActionView() {
        this.f1540a.e();
    }

    @Override // androidx.appcompat.widget.d0
    public boolean d() {
        return this.f1540a.d();
    }

    @Override // androidx.appcompat.widget.d0
    public boolean e() {
        return this.f1540a.z();
    }

    @Override // androidx.appcompat.widget.d0
    public boolean f() {
        return this.f1540a.w();
    }

    @Override // androidx.appcompat.widget.d0
    public boolean g() {
        return this.f1540a.O();
    }

    @Override // androidx.appcompat.widget.d0
    public Context getContext() {
        return this.f1540a.getContext();
    }

    @Override // androidx.appcompat.widget.d0
    public CharSequence getTitle() {
        return this.f1540a.getTitle();
    }

    @Override // androidx.appcompat.widget.d0
    public void h() {
        this.f1540a.f();
    }

    @Override // androidx.appcompat.widget.d0
    public void i(p0 p0Var) {
        View view = this.f1542c;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.f1540a;
            if (parent == toolbar) {
                toolbar.removeView(this.f1542c);
            }
        }
        this.f1542c = p0Var;
        if (p0Var == null || this.f1554o != 2) {
            return;
        }
        this.f1540a.addView(p0Var, 0);
        Toolbar.e eVar = (Toolbar.e) this.f1542c.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) eVar).width = -2;
        ((ViewGroup.MarginLayoutParams) eVar).height = -2;
        eVar.f740a = 8388691;
        p0Var.setAllowCollapse(true);
    }

    @Override // androidx.appcompat.widget.d0
    public boolean j() {
        return this.f1540a.v();
    }

    @Override // androidx.appcompat.widget.d0
    public void k(int i8) {
        View view;
        CharSequence charSequence;
        Toolbar toolbar;
        int i9 = this.f1541b ^ i8;
        this.f1541b = i8;
        if (i9 != 0) {
            if ((i9 & 4) != 0) {
                if ((i8 & 4) != 0) {
                    H();
                }
                I();
            }
            if ((i9 & 3) != 0) {
                J();
            }
            if ((i9 & 8) != 0) {
                if ((i8 & 8) != 0) {
                    this.f1540a.setTitle(this.f1548i);
                    toolbar = this.f1540a;
                    charSequence = this.f1549j;
                } else {
                    charSequence = null;
                    this.f1540a.setTitle((CharSequence) null);
                    toolbar = this.f1540a;
                }
                toolbar.setSubtitle(charSequence);
            }
            if ((i9 & 16) == 0 || (view = this.f1543d) == null) {
                return;
            }
            if ((i8 & 16) != 0) {
                this.f1540a.addView(view);
            } else {
                this.f1540a.removeView(view);
            }
        }
    }

    @Override // androidx.appcompat.widget.d0
    public Menu l() {
        return this.f1540a.getMenu();
    }

    @Override // androidx.appcompat.widget.d0
    public void m(int i8) {
        A(i8 != 0 ? e.a.d(getContext(), i8) : null);
    }

    @Override // androidx.appcompat.widget.d0
    public int n() {
        return this.f1554o;
    }

    @Override // androidx.appcompat.widget.d0
    public androidx.core.view.a0 o(int i8, long j8) {
        return androidx.core.view.v.c(this.f1540a).a(i8 == 0 ? 1.0f : 0.0f).d(j8).f(new b(i8));
    }

    @Override // androidx.appcompat.widget.d0
    public void p(j.a aVar, e.a aVar2) {
        this.f1540a.J(aVar, aVar2);
    }

    @Override // androidx.appcompat.widget.d0
    public void q(int i8) {
        this.f1540a.setVisibility(i8);
    }

    @Override // androidx.appcompat.widget.d0
    public ViewGroup r() {
        return this.f1540a;
    }

    @Override // androidx.appcompat.widget.d0
    public void s(boolean z8) {
    }

    @Override // androidx.appcompat.widget.d0
    public void setIcon(int i8) {
        setIcon(i8 != 0 ? e.a.d(getContext(), i8) : null);
    }

    @Override // androidx.appcompat.widget.d0
    public void setIcon(Drawable drawable) {
        this.f1544e = drawable;
        J();
    }

    @Override // androidx.appcompat.widget.d0
    public void setWindowCallback(Window.Callback callback) {
        this.f1551l = callback;
    }

    @Override // androidx.appcompat.widget.d0
    public void setWindowTitle(CharSequence charSequence) {
        if (this.f1547h) {
            return;
        }
        G(charSequence);
    }

    @Override // androidx.appcompat.widget.d0
    public int t() {
        return this.f1541b;
    }

    @Override // androidx.appcompat.widget.d0
    public void u() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.d0
    public void v() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.d0
    public void w(boolean z8) {
        this.f1540a.setCollapsible(z8);
    }

    public void y(View view) {
        View view2 = this.f1543d;
        if (view2 != null && (this.f1541b & 16) != 0) {
            this.f1540a.removeView(view2);
        }
        this.f1543d = view;
        if (view == null || (this.f1541b & 16) == 0) {
            return;
        }
        this.f1540a.addView(view);
    }

    public void z(int i8) {
        if (i8 == this.f1555p) {
            return;
        }
        this.f1555p = i8;
        if (TextUtils.isEmpty(this.f1540a.getNavigationContentDescription())) {
            B(this.f1555p);
        }
    }
}
