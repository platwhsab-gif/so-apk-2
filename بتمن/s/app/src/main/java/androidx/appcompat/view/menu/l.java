package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.R;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.l0;
import androidx.core.view.v;

/* loaded from: classes.dex */
final class l extends h implements PopupWindow.OnDismissListener, View.OnKeyListener {
    private static final int B = R.layout.abc_popup_menu_item_layout;
    private boolean A;

    /* renamed from: h, reason: collision with root package name */
    private final Context f1061h;

    /* renamed from: i, reason: collision with root package name */
    private final e f1062i;

    /* renamed from: j, reason: collision with root package name */
    private final d f1063j;

    /* renamed from: k, reason: collision with root package name */
    private final boolean f1064k;

    /* renamed from: l, reason: collision with root package name */
    private final int f1065l;

    /* renamed from: m, reason: collision with root package name */
    private final int f1066m;

    /* renamed from: n, reason: collision with root package name */
    private final int f1067n;

    /* renamed from: o, reason: collision with root package name */
    final l0 f1068o;

    /* renamed from: r, reason: collision with root package name */
    private PopupWindow.OnDismissListener f1071r;

    /* renamed from: s, reason: collision with root package name */
    private View f1072s;

    /* renamed from: t, reason: collision with root package name */
    View f1073t;

    /* renamed from: u, reason: collision with root package name */
    private j.a f1074u;

    /* renamed from: v, reason: collision with root package name */
    ViewTreeObserver f1075v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f1076w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f1077x;

    /* renamed from: y, reason: collision with root package name */
    private int f1078y;

    /* renamed from: p, reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f1069p = new a();

    /* renamed from: q, reason: collision with root package name */
    private final View.OnAttachStateChangeListener f1070q = new b();

    /* renamed from: z, reason: collision with root package name */
    private int f1079z = 0;

    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!l.this.a() || l.this.f1068o.w()) {
                return;
            }
            View view = l.this.f1073t;
            if (view == null || !view.isShown()) {
                l.this.dismiss();
            } else {
                l.this.f1068o.K();
            }
        }
    }

    class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = l.this.f1075v;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    l.this.f1075v = view.getViewTreeObserver();
                }
                l lVar = l.this;
                lVar.f1075v.removeGlobalOnLayoutListener(lVar.f1069p);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public l(Context context, e eVar, View view, int i8, int i9, boolean z8) {
        this.f1061h = context;
        this.f1062i = eVar;
        this.f1064k = z8;
        this.f1063j = new d(eVar, LayoutInflater.from(context), z8, B);
        this.f1066m = i8;
        this.f1067n = i9;
        Resources resources = context.getResources();
        this.f1065l = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f1072s = view;
        this.f1068o = new l0(context, null, i8, i9);
        eVar.c(this, context);
    }

    private boolean y() {
        View view;
        if (a()) {
            return true;
        }
        if (this.f1076w || (view = this.f1072s) == null) {
            return false;
        }
        this.f1073t = view;
        this.f1068o.F(this);
        this.f1068o.G(this);
        this.f1068o.E(true);
        View view2 = this.f1073t;
        boolean z8 = this.f1075v == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f1075v = viewTreeObserver;
        if (z8) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f1069p);
        }
        view2.addOnAttachStateChangeListener(this.f1070q);
        this.f1068o.y(view2);
        this.f1068o.B(this.f1079z);
        if (!this.f1077x) {
            this.f1078y = h.n(this.f1063j, null, this.f1061h, this.f1065l);
            this.f1077x = true;
        }
        this.f1068o.A(this.f1078y);
        this.f1068o.D(2);
        this.f1068o.C(m());
        this.f1068o.K();
        ListView listViewI = this.f1068o.i();
        listViewI.setOnKeyListener(this);
        if (this.A && this.f1062i.x() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f1061h).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) listViewI, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            if (textView != null) {
                textView.setText(this.f1062i.x());
            }
            frameLayout.setEnabled(false);
            listViewI.addHeaderView(frameLayout, null, false);
        }
        this.f1068o.o(this.f1063j);
        this.f1068o.K();
        return true;
    }

    @Override // h.e
    public void K() {
        if (!y()) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // h.e
    public boolean a() {
        return !this.f1076w && this.f1068o.a();
    }

    @Override // androidx.appcompat.view.menu.j
    public void b(e eVar, boolean z8) {
        if (eVar != this.f1062i) {
            return;
        }
        dismiss();
        j.a aVar = this.f1074u;
        if (aVar != null) {
            aVar.b(eVar, z8);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public void c(boolean z8) {
        this.f1077x = false;
        d dVar = this.f1063j;
        if (dVar != null) {
            dVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean d() {
        return false;
    }

    @Override // h.e
    public void dismiss() {
        if (a()) {
            this.f1068o.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public void g(j.a aVar) {
        this.f1074u = aVar;
    }

    @Override // h.e
    public ListView i() {
        return this.f1068o.i();
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean j(m mVar) {
        if (mVar.hasVisibleItems()) {
            i iVar = new i(this.f1061h, mVar, this.f1073t, this.f1064k, this.f1066m, this.f1067n);
            iVar.j(this.f1074u);
            iVar.g(h.w(mVar));
            iVar.i(this.f1071r);
            this.f1071r = null;
            this.f1062i.e(false);
            int iB = this.f1068o.b();
            int iN = this.f1068o.n();
            if ((Gravity.getAbsoluteGravity(this.f1079z, v.t(this.f1072s)) & 7) == 5) {
                iB += this.f1072s.getWidth();
            }
            if (iVar.n(iB, iN)) {
                j.a aVar = this.f1074u;
                if (aVar == null) {
                    return true;
                }
                aVar.c(mVar);
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.h
    public void k(e eVar) {
    }

    @Override // androidx.appcompat.view.menu.h
    public void o(View view) {
        this.f1072s = view;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f1076w = true;
        this.f1062i.close();
        ViewTreeObserver viewTreeObserver = this.f1075v;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f1075v = this.f1073t.getViewTreeObserver();
            }
            this.f1075v.removeGlobalOnLayoutListener(this.f1069p);
            this.f1075v = null;
        }
        this.f1073t.removeOnAttachStateChangeListener(this.f1070q);
        PopupWindow.OnDismissListener onDismissListener = this.f1071r;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i8, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i8 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // androidx.appcompat.view.menu.h
    public void q(boolean z8) {
        this.f1063j.d(z8);
    }

    @Override // androidx.appcompat.view.menu.h
    public void r(int i8) {
        this.f1079z = i8;
    }

    @Override // androidx.appcompat.view.menu.h
    public void s(int i8) {
        this.f1068o.d(i8);
    }

    @Override // androidx.appcompat.view.menu.h
    public void t(PopupWindow.OnDismissListener onDismissListener) {
        this.f1071r = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.h
    public void u(boolean z8) {
        this.A = z8;
    }

    @Override // androidx.appcompat.view.menu.h
    public void v(int i8) {
        this.f1068o.k(i8);
    }
}
