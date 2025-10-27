package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.appcompat.app.a;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.d0;
import androidx.appcompat.widget.p0;
import androidx.core.view.a0;
import androidx.core.view.b0;
import androidx.core.view.c0;
import androidx.core.view.v;
import g.b;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class l extends androidx.appcompat.app.a implements ActionBarOverlayLayout.d {
    private static final Interpolator E = new AccelerateInterpolator();
    private static final Interpolator F = new DecelerateInterpolator();
    boolean A;

    /* renamed from: a, reason: collision with root package name */
    Context f868a;

    /* renamed from: b, reason: collision with root package name */
    private Context f869b;

    /* renamed from: c, reason: collision with root package name */
    private Activity f870c;

    /* renamed from: d, reason: collision with root package name */
    ActionBarOverlayLayout f871d;

    /* renamed from: e, reason: collision with root package name */
    ActionBarContainer f872e;

    /* renamed from: f, reason: collision with root package name */
    d0 f873f;

    /* renamed from: g, reason: collision with root package name */
    ActionBarContextView f874g;

    /* renamed from: h, reason: collision with root package name */
    View f875h;

    /* renamed from: i, reason: collision with root package name */
    p0 f876i;

    /* renamed from: l, reason: collision with root package name */
    private boolean f879l;

    /* renamed from: m, reason: collision with root package name */
    d f880m;

    /* renamed from: n, reason: collision with root package name */
    g.b f881n;

    /* renamed from: o, reason: collision with root package name */
    b.a f882o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f883p;

    /* renamed from: r, reason: collision with root package name */
    private boolean f885r;

    /* renamed from: u, reason: collision with root package name */
    boolean f888u;

    /* renamed from: v, reason: collision with root package name */
    boolean f889v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f890w;

    /* renamed from: y, reason: collision with root package name */
    g.h f892y;

    /* renamed from: z, reason: collision with root package name */
    private boolean f893z;

    /* renamed from: j, reason: collision with root package name */
    private ArrayList<Object> f877j = new ArrayList<>();

    /* renamed from: k, reason: collision with root package name */
    private int f878k = -1;

    /* renamed from: q, reason: collision with root package name */
    private ArrayList<a.b> f884q = new ArrayList<>();

    /* renamed from: s, reason: collision with root package name */
    private int f886s = 0;

    /* renamed from: t, reason: collision with root package name */
    boolean f887t = true;

    /* renamed from: x, reason: collision with root package name */
    private boolean f891x = true;
    final b0 B = new a();
    final b0 C = new b();
    final androidx.core.view.d0 D = new c();

    class a extends c0 {
        a() {
        }

        @Override // androidx.core.view.b0
        public void b(View view) {
            View view2;
            l lVar = l.this;
            if (lVar.f887t && (view2 = lVar.f875h) != null) {
                view2.setTranslationY(0.0f);
                l.this.f872e.setTranslationY(0.0f);
            }
            l.this.f872e.setVisibility(8);
            l.this.f872e.setTransitioning(false);
            l lVar2 = l.this;
            lVar2.f892y = null;
            lVar2.x();
            ActionBarOverlayLayout actionBarOverlayLayout = l.this.f871d;
            if (actionBarOverlayLayout != null) {
                v.Q(actionBarOverlayLayout);
            }
        }
    }

    class b extends c0 {
        b() {
        }

        @Override // androidx.core.view.b0
        public void b(View view) {
            l lVar = l.this;
            lVar.f892y = null;
            lVar.f872e.requestLayout();
        }
    }

    class c implements androidx.core.view.d0 {
        c() {
        }

        @Override // androidx.core.view.d0
        public void a(View view) {
            ((View) l.this.f872e.getParent()).invalidate();
        }
    }

    public class d extends g.b implements e.a {

        /* renamed from: i, reason: collision with root package name */
        private final Context f897i;

        /* renamed from: j, reason: collision with root package name */
        private final androidx.appcompat.view.menu.e f898j;

        /* renamed from: k, reason: collision with root package name */
        private b.a f899k;

        /* renamed from: l, reason: collision with root package name */
        private WeakReference<View> f900l;

        public d(Context context, b.a aVar) {
            this.f897i = context;
            this.f899k = aVar;
            androidx.appcompat.view.menu.e eVarS = new androidx.appcompat.view.menu.e(context).S(1);
            this.f898j = eVarS;
            eVarS.R(this);
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
            b.a aVar = this.f899k;
            if (aVar != null) {
                return aVar.a(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void b(androidx.appcompat.view.menu.e eVar) {
            if (this.f899k == null) {
                return;
            }
            k();
            l.this.f874g.l();
        }

        @Override // g.b
        public void c() {
            l lVar = l.this;
            if (lVar.f880m != this) {
                return;
            }
            if (l.w(lVar.f888u, lVar.f889v, false)) {
                this.f899k.b(this);
            } else {
                l lVar2 = l.this;
                lVar2.f881n = this;
                lVar2.f882o = this.f899k;
            }
            this.f899k = null;
            l.this.v(false);
            l.this.f874g.g();
            l.this.f873f.r().sendAccessibilityEvent(32);
            l lVar3 = l.this;
            lVar3.f871d.setHideOnContentScrollEnabled(lVar3.A);
            l.this.f880m = null;
        }

        @Override // g.b
        public View d() {
            WeakReference<View> weakReference = this.f900l;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // g.b
        public Menu e() {
            return this.f898j;
        }

        @Override // g.b
        public MenuInflater f() {
            return new g.g(this.f897i);
        }

        @Override // g.b
        public CharSequence g() {
            return l.this.f874g.getSubtitle();
        }

        @Override // g.b
        public CharSequence i() {
            return l.this.f874g.getTitle();
        }

        @Override // g.b
        public void k() {
            if (l.this.f880m != this) {
                return;
            }
            this.f898j.d0();
            try {
                this.f899k.c(this, this.f898j);
            } finally {
                this.f898j.c0();
            }
        }

        @Override // g.b
        public boolean l() {
            return l.this.f874g.j();
        }

        @Override // g.b
        public void m(View view) {
            l.this.f874g.setCustomView(view);
            this.f900l = new WeakReference<>(view);
        }

        @Override // g.b
        public void n(int i8) {
            o(l.this.f868a.getResources().getString(i8));
        }

        @Override // g.b
        public void o(CharSequence charSequence) {
            l.this.f874g.setSubtitle(charSequence);
        }

        @Override // g.b
        public void q(int i8) {
            r(l.this.f868a.getResources().getString(i8));
        }

        @Override // g.b
        public void r(CharSequence charSequence) {
            l.this.f874g.setTitle(charSequence);
        }

        @Override // g.b
        public void s(boolean z8) {
            super.s(z8);
            l.this.f874g.setTitleOptional(z8);
        }

        public boolean t() {
            this.f898j.d0();
            try {
                return this.f899k.d(this, this.f898j);
            } finally {
                this.f898j.c0();
            }
        }
    }

    public l(Activity activity, boolean z8) {
        this.f870c = activity;
        View decorView = activity.getWindow().getDecorView();
        D(decorView);
        if (z8) {
            return;
        }
        this.f875h = decorView.findViewById(R.id.content);
    }

    public l(Dialog dialog) {
        D(dialog.getWindow().getDecorView());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private d0 A(View view) {
        if (view instanceof d0) {
            return (d0) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Can't make a decor toolbar out of ");
        sb.append(view != 0 ? view.getClass().getSimpleName() : "null");
        throw new IllegalStateException(sb.toString());
    }

    private void C() {
        if (this.f890w) {
            this.f890w = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f871d;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            M(false);
        }
    }

    private void D(View view) {
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(androidx.appcompat.R.id.decor_content_parent);
        this.f871d = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f873f = A(view.findViewById(androidx.appcompat.R.id.action_bar));
        this.f874g = (ActionBarContextView) view.findViewById(androidx.appcompat.R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(androidx.appcompat.R.id.action_bar_container);
        this.f872e = actionBarContainer;
        d0 d0Var = this.f873f;
        if (d0Var == null || this.f874g == null || actionBarContainer == null) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.f868a = d0Var.getContext();
        boolean z8 = (this.f873f.t() & 4) != 0;
        if (z8) {
            this.f879l = true;
        }
        g.a aVarB = g.a.b(this.f868a);
        J(aVarB.a() || z8);
        H(aVarB.g());
        TypedArray typedArrayObtainStyledAttributes = this.f868a.obtainStyledAttributes(null, androidx.appcompat.R.styleable.ActionBar, androidx.appcompat.R.attr.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(androidx.appcompat.R.styleable.ActionBar_hideOnContentScroll, false)) {
            I(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(androidx.appcompat.R.styleable.ActionBar_elevation, 0);
        if (dimensionPixelSize != 0) {
            G(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void H(boolean z8) {
        this.f885r = z8;
        if (z8) {
            this.f872e.setTabContainer(null);
            this.f873f.i(this.f876i);
        } else {
            this.f873f.i(null);
            this.f872e.setTabContainer(this.f876i);
        }
        boolean z9 = B() == 2;
        p0 p0Var = this.f876i;
        if (p0Var != null) {
            if (z9) {
                p0Var.setVisibility(0);
                ActionBarOverlayLayout actionBarOverlayLayout = this.f871d;
                if (actionBarOverlayLayout != null) {
                    v.Q(actionBarOverlayLayout);
                }
            } else {
                p0Var.setVisibility(8);
            }
        }
        this.f873f.w(!this.f885r && z9);
        this.f871d.setHasNonEmbeddedTabs(!this.f885r && z9);
    }

    private boolean K() {
        return v.E(this.f872e);
    }

    private void L() {
        if (this.f890w) {
            return;
        }
        this.f890w = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.f871d;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setShowingForActionMode(true);
        }
        M(false);
    }

    private void M(boolean z8) {
        if (w(this.f888u, this.f889v, this.f890w)) {
            if (this.f891x) {
                return;
            }
            this.f891x = true;
            z(z8);
            return;
        }
        if (this.f891x) {
            this.f891x = false;
            y(z8);
        }
    }

    static boolean w(boolean z8, boolean z9, boolean z10) {
        if (z10) {
            return true;
        }
        return (z8 || z9) ? false : true;
    }

    public int B() {
        return this.f873f.n();
    }

    public void E(boolean z8) {
        F(z8 ? 4 : 0, 4);
    }

    public void F(int i8, int i9) {
        int iT = this.f873f.t();
        if ((i9 & 4) != 0) {
            this.f879l = true;
        }
        this.f873f.k((i8 & i9) | ((i9 ^ (-1)) & iT));
    }

    public void G(float f8) {
        v.Y(this.f872e, f8);
    }

    public void I(boolean z8) {
        if (z8 && !this.f871d.w()) {
            throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
        }
        this.A = z8;
        this.f871d.setHideOnContentScrollEnabled(z8);
    }

    public void J(boolean z8) {
        this.f873f.s(z8);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void a() {
        if (this.f889v) {
            this.f889v = false;
            M(true);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void b() {
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void c(boolean z8) {
        this.f887t = z8;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void d() {
        if (this.f889v) {
            return;
        }
        this.f889v = true;
        M(true);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void e() {
        g.h hVar = this.f892y;
        if (hVar != null) {
            hVar.a();
            this.f892y = null;
        }
    }

    @Override // androidx.appcompat.app.a
    public boolean g() {
        d0 d0Var = this.f873f;
        if (d0Var == null || !d0Var.j()) {
            return false;
        }
        this.f873f.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.a
    public void h(boolean z8) {
        if (z8 == this.f883p) {
            return;
        }
        this.f883p = z8;
        int size = this.f884q.size();
        for (int i8 = 0; i8 < size; i8++) {
            this.f884q.get(i8).a(z8);
        }
    }

    @Override // androidx.appcompat.app.a
    public int i() {
        return this.f873f.t();
    }

    @Override // androidx.appcompat.app.a
    public Context j() {
        if (this.f869b == null) {
            TypedValue typedValue = new TypedValue();
            this.f868a.getTheme().resolveAttribute(androidx.appcompat.R.attr.actionBarWidgetTheme, typedValue, true);
            int i8 = typedValue.resourceId;
            if (i8 != 0) {
                this.f869b = new ContextThemeWrapper(this.f868a, i8);
            } else {
                this.f869b = this.f868a;
            }
        }
        return this.f869b;
    }

    @Override // androidx.appcompat.app.a
    public void l(Configuration configuration) {
        H(g.a.b(this.f868a).g());
    }

    @Override // androidx.appcompat.app.a
    public boolean n(int i8, KeyEvent keyEvent) {
        Menu menuE;
        d dVar = this.f880m;
        if (dVar == null || (menuE = dVar.e()) == null) {
            return false;
        }
        menuE.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuE.performShortcut(i8, keyEvent, 0);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void onWindowVisibilityChanged(int i8) {
        this.f886s = i8;
    }

    @Override // androidx.appcompat.app.a
    public void q(boolean z8) {
        if (this.f879l) {
            return;
        }
        E(z8);
    }

    @Override // androidx.appcompat.app.a
    public void r(boolean z8) {
        F(z8 ? 8 : 0, 8);
    }

    @Override // androidx.appcompat.app.a
    public void s(boolean z8) {
        g.h hVar;
        this.f893z = z8;
        if (z8 || (hVar = this.f892y) == null) {
            return;
        }
        hVar.a();
    }

    @Override // androidx.appcompat.app.a
    public void t(CharSequence charSequence) {
        this.f873f.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.a
    public g.b u(b.a aVar) {
        d dVar = this.f880m;
        if (dVar != null) {
            dVar.c();
        }
        this.f871d.setHideOnContentScrollEnabled(false);
        this.f874g.k();
        d dVar2 = new d(this.f874g.getContext(), aVar);
        if (!dVar2.t()) {
            return null;
        }
        this.f880m = dVar2;
        dVar2.k();
        this.f874g.h(dVar2);
        v(true);
        this.f874g.sendAccessibilityEvent(32);
        return dVar2;
    }

    public void v(boolean z8) {
        a0 a0VarO;
        a0 a0VarF;
        if (z8) {
            L();
        } else {
            C();
        }
        if (!K()) {
            if (z8) {
                this.f873f.q(4);
                this.f874g.setVisibility(0);
                return;
            } else {
                this.f873f.q(0);
                this.f874g.setVisibility(8);
                return;
            }
        }
        if (z8) {
            a0VarF = this.f873f.o(4, 100L);
            a0VarO = this.f874g.f(0, 200L);
        } else {
            a0VarO = this.f873f.o(0, 200L);
            a0VarF = this.f874g.f(8, 100L);
        }
        g.h hVar = new g.h();
        hVar.d(a0VarF, a0VarO);
        hVar.h();
    }

    void x() {
        b.a aVar = this.f882o;
        if (aVar != null) {
            aVar.b(this.f881n);
            this.f881n = null;
            this.f882o = null;
        }
    }

    public void y(boolean z8) {
        View view;
        g.h hVar = this.f892y;
        if (hVar != null) {
            hVar.a();
        }
        if (this.f886s != 0 || (!this.f893z && !z8)) {
            this.B.b(null);
            return;
        }
        this.f872e.setAlpha(1.0f);
        this.f872e.setTransitioning(true);
        g.h hVar2 = new g.h();
        float f8 = -this.f872e.getHeight();
        if (z8) {
            this.f872e.getLocationInWindow(new int[]{0, 0});
            f8 -= r5[1];
        }
        a0 a0VarK = v.c(this.f872e).k(f8);
        a0VarK.i(this.D);
        hVar2.c(a0VarK);
        if (this.f887t && (view = this.f875h) != null) {
            hVar2.c(v.c(view).k(f8));
        }
        hVar2.f(E);
        hVar2.e(250L);
        hVar2.g(this.B);
        this.f892y = hVar2;
        hVar2.h();
    }

    public void z(boolean z8) {
        View view;
        View view2;
        g.h hVar = this.f892y;
        if (hVar != null) {
            hVar.a();
        }
        this.f872e.setVisibility(0);
        if (this.f886s == 0 && (this.f893z || z8)) {
            this.f872e.setTranslationY(0.0f);
            float f8 = -this.f872e.getHeight();
            if (z8) {
                this.f872e.getLocationInWindow(new int[]{0, 0});
                f8 -= r5[1];
            }
            this.f872e.setTranslationY(f8);
            g.h hVar2 = new g.h();
            a0 a0VarK = v.c(this.f872e).k(0.0f);
            a0VarK.i(this.D);
            hVar2.c(a0VarK);
            if (this.f887t && (view2 = this.f875h) != null) {
                view2.setTranslationY(f8);
                hVar2.c(v.c(this.f875h).k(0.0f));
            }
            hVar2.f(F);
            hVar2.e(250L);
            hVar2.g(this.C);
            this.f892y = hVar2;
            hVar2.h();
        } else {
            this.f872e.setAlpha(1.0f);
            this.f872e.setTranslationY(0.0f);
            if (this.f887t && (view = this.f875h) != null) {
                view.setTranslationY(0.0f);
            }
            this.C.b(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f871d;
        if (actionBarOverlayLayout != null) {
            v.Q(actionBarOverlayLayout);
        }
    }
}
