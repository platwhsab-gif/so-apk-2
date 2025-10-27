package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.R;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.k0;
import androidx.appcompat.widget.l0;
import androidx.core.view.v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
final class b extends h implements View.OnKeyListener, PopupWindow.OnDismissListener {
    private static final int H = R.layout.abc_cascading_menu_item_layout;
    private int A;
    private boolean C;
    private j.a D;
    ViewTreeObserver E;
    private PopupWindow.OnDismissListener F;
    boolean G;

    /* renamed from: h, reason: collision with root package name */
    private final Context f944h;

    /* renamed from: i, reason: collision with root package name */
    private final int f945i;

    /* renamed from: j, reason: collision with root package name */
    private final int f946j;

    /* renamed from: k, reason: collision with root package name */
    private final int f947k;

    /* renamed from: l, reason: collision with root package name */
    private final boolean f948l;

    /* renamed from: m, reason: collision with root package name */
    final Handler f949m;

    /* renamed from: u, reason: collision with root package name */
    private View f957u;

    /* renamed from: v, reason: collision with root package name */
    View f958v;

    /* renamed from: x, reason: collision with root package name */
    private boolean f960x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f961y;

    /* renamed from: z, reason: collision with root package name */
    private int f962z;

    /* renamed from: n, reason: collision with root package name */
    private final List<e> f950n = new ArrayList();

    /* renamed from: o, reason: collision with root package name */
    final List<d> f951o = new ArrayList();

    /* renamed from: p, reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f952p = new a();

    /* renamed from: q, reason: collision with root package name */
    private final View.OnAttachStateChangeListener f953q = new ViewOnAttachStateChangeListenerC0019b();

    /* renamed from: r, reason: collision with root package name */
    private final k0 f954r = new c();

    /* renamed from: s, reason: collision with root package name */
    private int f955s = 0;

    /* renamed from: t, reason: collision with root package name */
    private int f956t = 0;
    private boolean B = false;

    /* renamed from: w, reason: collision with root package name */
    private int f959w = C();

    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!b.this.a() || b.this.f951o.size() <= 0 || b.this.f951o.get(0).f970a.w()) {
                return;
            }
            View view = b.this.f958v;
            if (view == null || !view.isShown()) {
                b.this.dismiss();
                return;
            }
            Iterator<d> it = b.this.f951o.iterator();
            while (it.hasNext()) {
                it.next().f970a.K();
            }
        }
    }

    /* renamed from: androidx.appcompat.view.menu.b$b, reason: collision with other inner class name */
    class ViewOnAttachStateChangeListenerC0019b implements View.OnAttachStateChangeListener {
        ViewOnAttachStateChangeListenerC0019b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = b.this.E;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    b.this.E = view.getViewTreeObserver();
                }
                b bVar = b.this;
                bVar.E.removeGlobalOnLayoutListener(bVar.f952p);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    class c implements k0 {

        class a implements Runnable {

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ d f966g;

            /* renamed from: h, reason: collision with root package name */
            final /* synthetic */ MenuItem f967h;

            /* renamed from: i, reason: collision with root package name */
            final /* synthetic */ e f968i;

            a(d dVar, MenuItem menuItem, e eVar) {
                this.f966g = dVar;
                this.f967h = menuItem;
                this.f968i = eVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                d dVar = this.f966g;
                if (dVar != null) {
                    b.this.G = true;
                    dVar.f971b.e(false);
                    b.this.G = false;
                }
                if (this.f967h.isEnabled() && this.f967h.hasSubMenu()) {
                    this.f968i.L(this.f967h, 4);
                }
            }
        }

        c() {
        }

        @Override // androidx.appcompat.widget.k0
        public void c(e eVar, MenuItem menuItem) {
            b.this.f949m.removeCallbacksAndMessages(null);
            int size = b.this.f951o.size();
            int i8 = 0;
            while (true) {
                if (i8 >= size) {
                    i8 = -1;
                    break;
                } else if (eVar == b.this.f951o.get(i8).f971b) {
                    break;
                } else {
                    i8++;
                }
            }
            if (i8 == -1) {
                return;
            }
            int i9 = i8 + 1;
            b.this.f949m.postAtTime(new a(i9 < b.this.f951o.size() ? b.this.f951o.get(i9) : null, menuItem, eVar), eVar, SystemClock.uptimeMillis() + 200);
        }

        @Override // androidx.appcompat.widget.k0
        public void f(e eVar, MenuItem menuItem) {
            b.this.f949m.removeCallbacksAndMessages(eVar);
        }
    }

    private static class d {

        /* renamed from: a, reason: collision with root package name */
        public final l0 f970a;

        /* renamed from: b, reason: collision with root package name */
        public final e f971b;

        /* renamed from: c, reason: collision with root package name */
        public final int f972c;

        public d(l0 l0Var, e eVar, int i8) {
            this.f970a = l0Var;
            this.f971b = eVar;
            this.f972c = i8;
        }

        public ListView a() {
            return this.f970a.i();
        }
    }

    public b(Context context, View view, int i8, int i9, boolean z8) {
        this.f944h = context;
        this.f957u = view;
        this.f946j = i8;
        this.f947k = i9;
        this.f948l = z8;
        Resources resources = context.getResources();
        this.f945i = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f949m = new Handler();
    }

    private MenuItem A(e eVar, e eVar2) {
        int size = eVar.size();
        for (int i8 = 0; i8 < size; i8++) {
            MenuItem item = eVar.getItem(i8);
            if (item.hasSubMenu() && eVar2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    private View B(d dVar, e eVar) {
        androidx.appcompat.view.menu.d dVar2;
        int headersCount;
        int firstVisiblePosition;
        MenuItem menuItemA = A(dVar.f971b, eVar);
        if (menuItemA == null) {
            return null;
        }
        ListView listViewA = dVar.a();
        ListAdapter adapter = listViewA.getAdapter();
        int i8 = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            headersCount = headerViewListAdapter.getHeadersCount();
            dVar2 = (androidx.appcompat.view.menu.d) headerViewListAdapter.getWrappedAdapter();
        } else {
            dVar2 = (androidx.appcompat.view.menu.d) adapter;
            headersCount = 0;
        }
        int count = dVar2.getCount();
        while (true) {
            if (i8 >= count) {
                i8 = -1;
                break;
            }
            if (menuItemA == dVar2.getItem(i8)) {
                break;
            }
            i8++;
        }
        if (i8 != -1 && (firstVisiblePosition = (i8 + headersCount) - listViewA.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < listViewA.getChildCount()) {
            return listViewA.getChildAt(firstVisiblePosition);
        }
        return null;
    }

    private int C() {
        return v.t(this.f957u) == 1 ? 0 : 1;
    }

    private int D(int i8) {
        List<d> list = this.f951o;
        ListView listViewA = list.get(list.size() - 1).a();
        int[] iArr = new int[2];
        listViewA.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.f958v.getWindowVisibleDisplayFrame(rect);
        return this.f959w == 1 ? (iArr[0] + listViewA.getWidth()) + i8 > rect.right ? 0 : 1 : iArr[0] - i8 < 0 ? 1 : 0;
    }

    private void E(e eVar) {
        d dVar;
        View viewB;
        int i8;
        int i9;
        int i10;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f944h);
        androidx.appcompat.view.menu.d dVar2 = new androidx.appcompat.view.menu.d(eVar, layoutInflaterFrom, this.f948l, H);
        if (!a() && this.B) {
            dVar2.d(true);
        } else if (a()) {
            dVar2.d(h.w(eVar));
        }
        int iN = h.n(dVar2, null, this.f944h, this.f945i);
        l0 l0VarY = y();
        l0VarY.o(dVar2);
        l0VarY.A(iN);
        l0VarY.B(this.f956t);
        if (this.f951o.size() > 0) {
            List<d> list = this.f951o;
            dVar = list.get(list.size() - 1);
            viewB = B(dVar, eVar);
        } else {
            dVar = null;
            viewB = null;
        }
        if (viewB != null) {
            l0VarY.Q(false);
            l0VarY.N(null);
            int iD = D(iN);
            boolean z8 = iD == 1;
            this.f959w = iD;
            if (Build.VERSION.SDK_INT >= 26) {
                l0VarY.y(viewB);
                i9 = 0;
                i8 = 0;
            } else {
                int[] iArr = new int[2];
                this.f957u.getLocationOnScreen(iArr);
                int[] iArr2 = new int[2];
                viewB.getLocationOnScreen(iArr2);
                if ((this.f956t & 7) == 5) {
                    iArr[0] = iArr[0] + this.f957u.getWidth();
                    iArr2[0] = iArr2[0] + viewB.getWidth();
                }
                i8 = iArr2[0] - iArr[0];
                i9 = iArr2[1] - iArr[1];
            }
            if ((this.f956t & 5) == 5) {
                if (!z8) {
                    iN = viewB.getWidth();
                    i10 = i8 - iN;
                }
                i10 = i8 + iN;
            } else {
                if (z8) {
                    iN = viewB.getWidth();
                    i10 = i8 + iN;
                }
                i10 = i8 - iN;
            }
            l0VarY.d(i10);
            l0VarY.H(true);
            l0VarY.k(i9);
        } else {
            if (this.f960x) {
                l0VarY.d(this.f962z);
            }
            if (this.f961y) {
                l0VarY.k(this.A);
            }
            l0VarY.C(m());
        }
        this.f951o.add(new d(l0VarY, eVar, this.f959w));
        l0VarY.K();
        ListView listViewI = l0VarY.i();
        listViewI.setOnKeyListener(this);
        if (dVar == null && this.C && eVar.x() != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) listViewI, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(eVar.x());
            listViewI.addHeaderView(frameLayout, null, false);
            l0VarY.K();
        }
    }

    private l0 y() {
        l0 l0Var = new l0(this.f944h, null, this.f946j, this.f947k);
        l0Var.P(this.f954r);
        l0Var.G(this);
        l0Var.F(this);
        l0Var.y(this.f957u);
        l0Var.B(this.f956t);
        l0Var.E(true);
        l0Var.D(2);
        return l0Var;
    }

    private int z(e eVar) {
        int size = this.f951o.size();
        for (int i8 = 0; i8 < size; i8++) {
            if (eVar == this.f951o.get(i8).f971b) {
                return i8;
            }
        }
        return -1;
    }

    @Override // h.e
    public void K() {
        if (a()) {
            return;
        }
        Iterator<e> it = this.f950n.iterator();
        while (it.hasNext()) {
            E(it.next());
        }
        this.f950n.clear();
        View view = this.f957u;
        this.f958v = view;
        if (view != null) {
            boolean z8 = this.E == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.E = viewTreeObserver;
            if (z8) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f952p);
            }
            this.f958v.addOnAttachStateChangeListener(this.f953q);
        }
    }

    @Override // h.e
    public boolean a() {
        return this.f951o.size() > 0 && this.f951o.get(0).f970a.a();
    }

    @Override // androidx.appcompat.view.menu.j
    public void b(e eVar, boolean z8) {
        int iZ = z(eVar);
        if (iZ < 0) {
            return;
        }
        int i8 = iZ + 1;
        if (i8 < this.f951o.size()) {
            this.f951o.get(i8).f971b.e(false);
        }
        d dVarRemove = this.f951o.remove(iZ);
        dVarRemove.f971b.O(this);
        if (this.G) {
            dVarRemove.f970a.O(null);
            dVarRemove.f970a.z(0);
        }
        dVarRemove.f970a.dismiss();
        int size = this.f951o.size();
        this.f959w = size > 0 ? this.f951o.get(size - 1).f972c : C();
        if (size != 0) {
            if (z8) {
                this.f951o.get(0).f971b.e(false);
                return;
            }
            return;
        }
        dismiss();
        j.a aVar = this.D;
        if (aVar != null) {
            aVar.b(eVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.E;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.E.removeGlobalOnLayoutListener(this.f952p);
            }
            this.E = null;
        }
        this.f958v.removeOnAttachStateChangeListener(this.f953q);
        this.F.onDismiss();
    }

    @Override // androidx.appcompat.view.menu.j
    public void c(boolean z8) {
        Iterator<d> it = this.f951o.iterator();
        while (it.hasNext()) {
            h.x(it.next().a().getAdapter()).notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean d() {
        return false;
    }

    @Override // h.e
    public void dismiss() {
        int size = this.f951o.size();
        if (size > 0) {
            d[] dVarArr = (d[]) this.f951o.toArray(new d[size]);
            for (int i8 = size - 1; i8 >= 0; i8--) {
                d dVar = dVarArr[i8];
                if (dVar.f970a.a()) {
                    dVar.f970a.dismiss();
                }
            }
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public void g(j.a aVar) {
        this.D = aVar;
    }

    @Override // h.e
    public ListView i() {
        if (this.f951o.isEmpty()) {
            return null;
        }
        return this.f951o.get(r0.size() - 1).a();
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean j(m mVar) {
        for (d dVar : this.f951o) {
            if (mVar == dVar.f971b) {
                dVar.a().requestFocus();
                return true;
            }
        }
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        k(mVar);
        j.a aVar = this.D;
        if (aVar != null) {
            aVar.c(mVar);
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.h
    public void k(e eVar) {
        eVar.c(this, this.f944h);
        if (a()) {
            E(eVar);
        } else {
            this.f950n.add(eVar);
        }
    }

    @Override // androidx.appcompat.view.menu.h
    protected boolean l() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.h
    public void o(View view) {
        if (this.f957u != view) {
            this.f957u = view;
            this.f956t = androidx.core.view.e.a(this.f955s, v.t(view));
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        d dVar;
        int size = this.f951o.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size) {
                dVar = null;
                break;
            }
            dVar = this.f951o.get(i8);
            if (!dVar.f970a.a()) {
                break;
            } else {
                i8++;
            }
        }
        if (dVar != null) {
            dVar.f971b.e(false);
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
        this.B = z8;
    }

    @Override // androidx.appcompat.view.menu.h
    public void r(int i8) {
        if (this.f955s != i8) {
            this.f955s = i8;
            this.f956t = androidx.core.view.e.a(i8, v.t(this.f957u));
        }
    }

    @Override // androidx.appcompat.view.menu.h
    public void s(int i8) {
        this.f960x = true;
        this.f962z = i8;
    }

    @Override // androidx.appcompat.view.menu.h
    public void t(PopupWindow.OnDismissListener onDismissListener) {
        this.F = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.h
    public void u(boolean z8) {
        this.C = z8;
    }

    @Override // androidx.appcompat.view.menu.h
    public void v(int i8) {
        this.f961y = true;
        this.A = i8;
    }
}
