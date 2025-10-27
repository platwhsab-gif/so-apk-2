package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.R;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.widget.ActionMenuView;
import androidx.core.view.b;
import java.util.ArrayList;

/* loaded from: classes.dex */
class c extends androidx.appcompat.view.menu.a implements b.a {
    private boolean A;
    private boolean B;
    private int C;
    private final SparseBooleanArray D;
    e E;
    a F;
    RunnableC0021c G;
    private b H;
    final f I;
    int J;

    /* renamed from: q, reason: collision with root package name */
    d f1303q;

    /* renamed from: r, reason: collision with root package name */
    private Drawable f1304r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f1305s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f1306t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f1307u;

    /* renamed from: v, reason: collision with root package name */
    private int f1308v;

    /* renamed from: w, reason: collision with root package name */
    private int f1309w;

    /* renamed from: x, reason: collision with root package name */
    private int f1310x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f1311y;

    /* renamed from: z, reason: collision with root package name */
    private boolean f1312z;

    private class a extends androidx.appcompat.view.menu.i {
        public a(Context context, androidx.appcompat.view.menu.m mVar, View view) {
            super(context, mVar, view, false, R.attr.actionOverflowMenuStyle);
            if (!((androidx.appcompat.view.menu.g) mVar.getItem()).l()) {
                View view2 = c.this.f1303q;
                f(view2 == null ? (View) ((androidx.appcompat.view.menu.a) c.this).f942o : view2);
            }
            j(c.this.I);
        }

        @Override // androidx.appcompat.view.menu.i
        protected void e() {
            c cVar = c.this;
            cVar.F = null;
            cVar.J = 0;
            super.e();
        }
    }

    private class b extends ActionMenuItemView.b {
        b() {
        }

        @Override // androidx.appcompat.view.menu.ActionMenuItemView.b
        public h.e a() {
            a aVar = c.this.F;
            if (aVar != null) {
                return aVar.c();
            }
            return null;
        }
    }

    /* renamed from: androidx.appcompat.widget.c$c, reason: collision with other inner class name */
    private class RunnableC0021c implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        private e f1315g;

        public RunnableC0021c(e eVar) {
            this.f1315g = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((androidx.appcompat.view.menu.a) c.this).f936i != null) {
                ((androidx.appcompat.view.menu.a) c.this).f936i.d();
            }
            View view = (View) ((androidx.appcompat.view.menu.a) c.this).f942o;
            if (view != null && view.getWindowToken() != null && this.f1315g.m()) {
                c.this.E = this.f1315g;
            }
            c.this.G = null;
        }
    }

    private class d extends o implements ActionMenuView.a {

        class a extends h0 {

            /* renamed from: p, reason: collision with root package name */
            final /* synthetic */ c f1318p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(View view, c cVar) {
                super(view);
                this.f1318p = cVar;
            }

            @Override // androidx.appcompat.widget.h0
            public h.e b() {
                e eVar = c.this.E;
                if (eVar == null) {
                    return null;
                }
                return eVar.c();
            }

            @Override // androidx.appcompat.widget.h0
            public boolean c() {
                c.this.K();
                return true;
            }

            @Override // androidx.appcompat.widget.h0
            public boolean d() {
                c cVar = c.this;
                if (cVar.G != null) {
                    return false;
                }
                cVar.B();
                return true;
            }
        }

        public d(Context context) {
            super(context, null, R.attr.actionOverflowButtonStyle);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            y0.a(this, getContentDescription());
            setOnTouchListener(new a(this, c.this));
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean a() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean b() {
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            c.this.K();
            return true;
        }

        @Override // android.widget.ImageView
        protected boolean setFrame(int i8, int i9, int i10, int i11) {
            boolean frame = super.setFrame(i8, i9, i10, i11);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (drawable != null && background != null) {
                int width = getWidth();
                int height = getHeight();
                int iMax = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                p.a.k(background, paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
            }
            return frame;
        }
    }

    private class e extends androidx.appcompat.view.menu.i {
        public e(Context context, androidx.appcompat.view.menu.e eVar, View view, boolean z8) {
            super(context, eVar, view, z8, R.attr.actionOverflowMenuStyle);
            h(8388613);
            j(c.this.I);
        }

        @Override // androidx.appcompat.view.menu.i
        protected void e() {
            if (((androidx.appcompat.view.menu.a) c.this).f936i != null) {
                ((androidx.appcompat.view.menu.a) c.this).f936i.close();
            }
            c.this.E = null;
            super.e();
        }
    }

    private class f implements j.a {
        f() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void b(androidx.appcompat.view.menu.e eVar, boolean z8) {
            if (eVar instanceof androidx.appcompat.view.menu.m) {
                eVar.D().e(false);
            }
            j.a aVarM = c.this.m();
            if (aVarM != null) {
                aVarM.b(eVar, z8);
            }
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean c(androidx.appcompat.view.menu.e eVar) {
            if (eVar == ((androidx.appcompat.view.menu.a) c.this).f936i) {
                return false;
            }
            c.this.J = ((androidx.appcompat.view.menu.m) eVar).getItem().getItemId();
            j.a aVarM = c.this.m();
            if (aVarM != null) {
                return aVarM.c(eVar);
            }
            return false;
        }
    }

    public c(Context context) {
        super(context, R.layout.abc_action_menu_layout, R.layout.abc_action_menu_item_layout);
        this.D = new SparseBooleanArray();
        this.I = new f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private View z(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.f942o;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = viewGroup.getChildAt(i8);
            if ((childAt instanceof k.a) && ((k.a) childAt).getItemData() == menuItem) {
                return childAt;
            }
        }
        return null;
    }

    public Drawable A() {
        d dVar = this.f1303q;
        if (dVar != null) {
            return dVar.getDrawable();
        }
        if (this.f1305s) {
            return this.f1304r;
        }
        return null;
    }

    public boolean B() {
        Object obj;
        RunnableC0021c runnableC0021c = this.G;
        if (runnableC0021c != null && (obj = this.f942o) != null) {
            ((View) obj).removeCallbacks(runnableC0021c);
            this.G = null;
            return true;
        }
        e eVar = this.E;
        if (eVar == null) {
            return false;
        }
        eVar.b();
        return true;
    }

    public boolean C() {
        a aVar = this.F;
        if (aVar == null) {
            return false;
        }
        aVar.b();
        return true;
    }

    public boolean D() {
        return this.G != null || E();
    }

    public boolean E() {
        e eVar = this.E;
        return eVar != null && eVar.d();
    }

    public void F(Configuration configuration) {
        if (!this.f1311y) {
            this.f1310x = g.a.b(this.f935h).d();
        }
        androidx.appcompat.view.menu.e eVar = this.f936i;
        if (eVar != null) {
            eVar.K(true);
        }
    }

    public void G(boolean z8) {
        this.B = z8;
    }

    public void H(ActionMenuView actionMenuView) {
        this.f942o = actionMenuView;
        actionMenuView.b(this.f936i);
    }

    public void I(Drawable drawable) {
        d dVar = this.f1303q;
        if (dVar != null) {
            dVar.setImageDrawable(drawable);
        } else {
            this.f1305s = true;
            this.f1304r = drawable;
        }
    }

    public void J(boolean z8) {
        this.f1306t = z8;
        this.f1307u = true;
    }

    public boolean K() {
        androidx.appcompat.view.menu.e eVar;
        if (!this.f1306t || E() || (eVar = this.f936i) == null || this.f942o == null || this.G != null || eVar.z().isEmpty()) {
            return false;
        }
        RunnableC0021c runnableC0021c = new RunnableC0021c(new e(this.f935h, this.f936i, this.f1303q, true));
        this.G = runnableC0021c;
        ((View) this.f942o).post(runnableC0021c);
        return true;
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public void b(androidx.appcompat.view.menu.e eVar, boolean z8) {
        y();
        super.b(eVar, z8);
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public void c(boolean z8) {
        super.c(z8);
        ((View) this.f942o).requestLayout();
        androidx.appcompat.view.menu.e eVar = this.f936i;
        boolean z9 = false;
        if (eVar != null) {
            ArrayList<androidx.appcompat.view.menu.g> arrayListS = eVar.s();
            int size = arrayListS.size();
            for (int i8 = 0; i8 < size; i8++) {
                androidx.core.view.b bVarB = arrayListS.get(i8).b();
                if (bVarB != null) {
                    bVarB.i(this);
                }
            }
        }
        androidx.appcompat.view.menu.e eVar2 = this.f936i;
        ArrayList<androidx.appcompat.view.menu.g> arrayListZ = eVar2 != null ? eVar2.z() : null;
        if (this.f1306t && arrayListZ != null) {
            int size2 = arrayListZ.size();
            if (size2 == 1) {
                z9 = !arrayListZ.get(0).isActionViewExpanded();
            } else if (size2 > 0) {
                z9 = true;
            }
        }
        d dVar = this.f1303q;
        if (z9) {
            if (dVar == null) {
                this.f1303q = new d(this.f934g);
            }
            ViewGroup viewGroup = (ViewGroup) this.f1303q.getParent();
            if (viewGroup != this.f942o) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.f1303q);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f942o;
                actionMenuView.addView(this.f1303q, actionMenuView.D());
            }
        } else if (dVar != null) {
            Object parent = dVar.getParent();
            Object obj = this.f942o;
            if (parent == obj) {
                ((ViewGroup) obj).removeView(this.f1303q);
            }
        }
        ((ActionMenuView) this.f942o).setOverflowReserved(this.f1306t);
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean d() {
        ArrayList<androidx.appcompat.view.menu.g> arrayListE;
        int size;
        int i8;
        int iJ;
        int i9;
        c cVar = this;
        androidx.appcompat.view.menu.e eVar = cVar.f936i;
        View view = null;
        int i10 = 0;
        if (eVar != null) {
            arrayListE = eVar.E();
            size = arrayListE.size();
        } else {
            arrayListE = null;
            size = 0;
        }
        int i11 = cVar.f1310x;
        int i12 = cVar.f1309w;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) cVar.f942o;
        boolean z8 = false;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < size; i15++) {
            androidx.appcompat.view.menu.g gVar = arrayListE.get(i15);
            if (gVar.o()) {
                i13++;
            } else if (gVar.n()) {
                i14++;
            } else {
                z8 = true;
            }
            if (cVar.B && gVar.isActionViewExpanded()) {
                i11 = 0;
            }
        }
        if (cVar.f1306t && (z8 || i14 + i13 > i11)) {
            i11--;
        }
        int i16 = i11 - i13;
        SparseBooleanArray sparseBooleanArray = cVar.D;
        sparseBooleanArray.clear();
        if (cVar.f1312z) {
            int i17 = cVar.C;
            iJ = i12 / i17;
            i8 = i17 + ((i12 % i17) / iJ);
        } else {
            i8 = 0;
            iJ = 0;
        }
        int i18 = 0;
        int i19 = 0;
        while (i18 < size) {
            androidx.appcompat.view.menu.g gVar2 = arrayListE.get(i18);
            if (gVar2.o()) {
                View viewN = cVar.n(gVar2, view, viewGroup);
                if (cVar.f1312z) {
                    iJ -= ActionMenuView.J(viewN, i8, iJ, iMakeMeasureSpec, i10);
                } else {
                    viewN.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                }
                int measuredWidth = viewN.getMeasuredWidth();
                i12 -= measuredWidth;
                if (i19 == 0) {
                    i19 = measuredWidth;
                }
                int groupId = gVar2.getGroupId();
                if (groupId != 0) {
                    sparseBooleanArray.put(groupId, true);
                }
                gVar2.u(true);
                i9 = size;
            } else if (gVar2.n()) {
                int groupId2 = gVar2.getGroupId();
                boolean z9 = sparseBooleanArray.get(groupId2);
                boolean z10 = (i16 > 0 || z9) && i12 > 0 && (!cVar.f1312z || iJ > 0);
                boolean z11 = z10;
                i9 = size;
                if (z10) {
                    View viewN2 = cVar.n(gVar2, null, viewGroup);
                    if (cVar.f1312z) {
                        int iJ2 = ActionMenuView.J(viewN2, i8, iJ, iMakeMeasureSpec, 0);
                        iJ -= iJ2;
                        if (iJ2 == 0) {
                            z11 = false;
                        }
                    } else {
                        viewN2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    }
                    boolean z12 = z11;
                    int measuredWidth2 = viewN2.getMeasuredWidth();
                    i12 -= measuredWidth2;
                    if (i19 == 0) {
                        i19 = measuredWidth2;
                    }
                    z10 = z12 & (!cVar.f1312z ? i12 + i19 <= 0 : i12 < 0);
                }
                if (z10 && groupId2 != 0) {
                    sparseBooleanArray.put(groupId2, true);
                } else if (z9) {
                    sparseBooleanArray.put(groupId2, false);
                    for (int i20 = 0; i20 < i18; i20++) {
                        androidx.appcompat.view.menu.g gVar3 = arrayListE.get(i20);
                        if (gVar3.getGroupId() == groupId2) {
                            if (gVar3.l()) {
                                i16++;
                            }
                            gVar3.u(false);
                        }
                    }
                }
                if (z10) {
                    i16--;
                }
                gVar2.u(z10);
            } else {
                i9 = size;
                gVar2.u(false);
                i18++;
                view = null;
                cVar = this;
                size = i9;
                i10 = 0;
            }
            i18++;
            view = null;
            cVar = this;
            size = i9;
            i10 = 0;
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public void h(Context context, androidx.appcompat.view.menu.e eVar) {
        super.h(context, eVar);
        Resources resources = context.getResources();
        g.a aVarB = g.a.b(context);
        if (!this.f1307u) {
            this.f1306t = aVarB.h();
        }
        if (!this.A) {
            this.f1308v = aVarB.c();
        }
        if (!this.f1311y) {
            this.f1310x = aVarB.d();
        }
        int measuredWidth = this.f1308v;
        if (this.f1306t) {
            if (this.f1303q == null) {
                d dVar = new d(this.f934g);
                this.f1303q = dVar;
                if (this.f1305s) {
                    dVar.setImageDrawable(this.f1304r);
                    this.f1304r = null;
                    this.f1305s = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f1303q.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.f1303q.getMeasuredWidth();
        } else {
            this.f1303q = null;
        }
        this.f1309w = measuredWidth;
        this.C = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    @Override // androidx.appcompat.view.menu.a
    public void i(androidx.appcompat.view.menu.g gVar, k.a aVar) {
        aVar.d(gVar, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) aVar;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.f942o);
        if (this.H == null) {
            this.H = new b();
        }
        actionMenuItemView.setPopupCallback(this.H);
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public boolean j(androidx.appcompat.view.menu.m mVar) {
        boolean z8 = false;
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        androidx.appcompat.view.menu.m mVar2 = mVar;
        while (mVar2.e0() != this.f936i) {
            mVar2 = (androidx.appcompat.view.menu.m) mVar2.e0();
        }
        View viewZ = z(mVar2.getItem());
        if (viewZ == null) {
            return false;
        }
        this.J = mVar.getItem().getItemId();
        int size = mVar.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size) {
                break;
            }
            MenuItem item = mVar.getItem(i8);
            if (item.isVisible() && item.getIcon() != null) {
                z8 = true;
                break;
            }
            i8++;
        }
        a aVar = new a(this.f935h, mVar, viewZ);
        this.F = aVar;
        aVar.g(z8);
        this.F.k();
        super.j(mVar);
        return true;
    }

    @Override // androidx.appcompat.view.menu.a
    public boolean l(ViewGroup viewGroup, int i8) {
        if (viewGroup.getChildAt(i8) == this.f1303q) {
            return false;
        }
        return super.l(viewGroup, i8);
    }

    @Override // androidx.appcompat.view.menu.a
    public View n(androidx.appcompat.view.menu.g gVar, View view, ViewGroup viewGroup) {
        View actionView = gVar.getActionView();
        if (actionView == null || gVar.j()) {
            actionView = super.n(gVar, view, viewGroup);
        }
        actionView.setVisibility(gVar.isActionViewExpanded() ? 8 : 0);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.generateLayoutParams(layoutParams));
        }
        return actionView;
    }

    @Override // androidx.appcompat.view.menu.a
    public androidx.appcompat.view.menu.k o(ViewGroup viewGroup) {
        androidx.appcompat.view.menu.k kVar = this.f942o;
        androidx.appcompat.view.menu.k kVarO = super.o(viewGroup);
        if (kVar != kVarO) {
            ((ActionMenuView) kVarO).setPresenter(this);
        }
        return kVarO;
    }

    @Override // androidx.appcompat.view.menu.a
    public boolean q(int i8, androidx.appcompat.view.menu.g gVar) {
        return gVar.l();
    }

    public boolean y() {
        return B() | C();
    }
}
