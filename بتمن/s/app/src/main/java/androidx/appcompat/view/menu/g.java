package androidx.appcompat.view.menu;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.R;
import androidx.appcompat.view.menu.k;
import androidx.core.view.b;

/* loaded from: classes.dex */
public final class g implements q.b {
    private View A;
    private androidx.core.view.b B;
    private MenuItem.OnActionExpandListener C;
    private ContextMenu.ContextMenuInfo E;

    /* renamed from: a, reason: collision with root package name */
    private final int f1020a;

    /* renamed from: b, reason: collision with root package name */
    private final int f1021b;

    /* renamed from: c, reason: collision with root package name */
    private final int f1022c;

    /* renamed from: d, reason: collision with root package name */
    private final int f1023d;

    /* renamed from: e, reason: collision with root package name */
    private CharSequence f1024e;

    /* renamed from: f, reason: collision with root package name */
    private CharSequence f1025f;

    /* renamed from: g, reason: collision with root package name */
    private Intent f1026g;

    /* renamed from: h, reason: collision with root package name */
    private char f1027h;

    /* renamed from: j, reason: collision with root package name */
    private char f1029j;

    /* renamed from: l, reason: collision with root package name */
    private Drawable f1031l;

    /* renamed from: n, reason: collision with root package name */
    e f1033n;

    /* renamed from: o, reason: collision with root package name */
    private m f1034o;

    /* renamed from: p, reason: collision with root package name */
    private Runnable f1035p;

    /* renamed from: q, reason: collision with root package name */
    private MenuItem.OnMenuItemClickListener f1036q;

    /* renamed from: r, reason: collision with root package name */
    private CharSequence f1037r;

    /* renamed from: s, reason: collision with root package name */
    private CharSequence f1038s;

    /* renamed from: z, reason: collision with root package name */
    private int f1045z;

    /* renamed from: i, reason: collision with root package name */
    private int f1028i = 4096;

    /* renamed from: k, reason: collision with root package name */
    private int f1030k = 4096;

    /* renamed from: m, reason: collision with root package name */
    private int f1032m = 0;

    /* renamed from: t, reason: collision with root package name */
    private ColorStateList f1039t = null;

    /* renamed from: u, reason: collision with root package name */
    private PorterDuff.Mode f1040u = null;

    /* renamed from: v, reason: collision with root package name */
    private boolean f1041v = false;

    /* renamed from: w, reason: collision with root package name */
    private boolean f1042w = false;

    /* renamed from: x, reason: collision with root package name */
    private boolean f1043x = false;

    /* renamed from: y, reason: collision with root package name */
    private int f1044y = 16;
    private boolean D = false;

    class a implements b.InterfaceC0028b {
        a() {
        }

        @Override // androidx.core.view.b.InterfaceC0028b
        public void onActionProviderVisibilityChanged(boolean z8) {
            g gVar = g.this;
            gVar.f1033n.J(gVar);
        }
    }

    g(e eVar, int i8, int i9, int i10, int i11, CharSequence charSequence, int i12) {
        this.f1045z = 0;
        this.f1033n = eVar;
        this.f1020a = i9;
        this.f1021b = i8;
        this.f1022c = i10;
        this.f1023d = i11;
        this.f1024e = charSequence;
        this.f1045z = i12;
    }

    private static void d(StringBuilder sb, int i8, int i9, String str) {
        if ((i8 & i9) == i9) {
            sb.append(str);
        }
    }

    private Drawable e(Drawable drawable) {
        if (drawable != null && this.f1043x && (this.f1041v || this.f1042w)) {
            drawable = p.a.p(drawable).mutate();
            if (this.f1041v) {
                p.a.n(drawable, this.f1039t);
            }
            if (this.f1042w) {
                p.a.o(drawable, this.f1040u);
            }
            this.f1043x = false;
        }
        return drawable;
    }

    boolean A() {
        return this.f1033n.H() && g() != 0;
    }

    public boolean B() {
        return (this.f1045z & 4) == 4;
    }

    @Override // q.b
    public q.b a(androidx.core.view.b bVar) {
        androidx.core.view.b bVar2 = this.B;
        if (bVar2 != null) {
            bVar2.h();
        }
        this.A = null;
        this.B = bVar;
        this.f1033n.K(true);
        androidx.core.view.b bVar3 = this.B;
        if (bVar3 != null) {
            bVar3.j(new a());
        }
        return this;
    }

    @Override // q.b
    public androidx.core.view.b b() {
        return this.B;
    }

    public void c() {
        this.f1033n.I(this);
    }

    @Override // q.b, android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.f1045z & 8) == 0) {
            return false;
        }
        if (this.A == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f1033n.f(this);
        }
        return false;
    }

    @Override // q.b, android.view.MenuItem
    public boolean expandActionView() {
        if (!j()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f1033n.k(this);
        }
        return false;
    }

    public int f() {
        return this.f1023d;
    }

    char g() {
        return this.f1033n.G() ? this.f1029j : this.f1027h;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // q.b, android.view.MenuItem
    public View getActionView() {
        View view = this.A;
        if (view != null) {
            return view;
        }
        androidx.core.view.b bVar = this.B;
        if (bVar == null) {
            return null;
        }
        View viewD = bVar.d(this);
        this.A = viewD;
        return viewD;
    }

    @Override // q.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f1030k;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f1029j;
    }

    @Override // q.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f1037r;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f1021b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Drawable drawable = this.f1031l;
        if (drawable != null) {
            return e(drawable);
        }
        if (this.f1032m == 0) {
            return null;
        }
        Drawable drawableD = e.a.d(this.f1033n.u(), this.f1032m);
        this.f1032m = 0;
        this.f1031l = drawableD;
        return e(drawableD);
    }

    @Override // q.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f1039t;
    }

    @Override // q.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f1040u;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f1026g;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public int getItemId() {
        return this.f1020a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.E;
    }

    @Override // q.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f1028i;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f1027h;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f1022c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.f1034o;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public CharSequence getTitle() {
        return this.f1024e;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f1025f;
        if (charSequence == null) {
            charSequence = this.f1024e;
        }
        return (Build.VERSION.SDK_INT >= 18 || charSequence == null || (charSequence instanceof String)) ? charSequence : charSequence.toString();
    }

    @Override // q.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f1038s;
    }

    String h() {
        int i8;
        char cG = g();
        if (cG == 0) {
            return "";
        }
        Resources resources = this.f1033n.u().getResources();
        StringBuilder sb = new StringBuilder();
        if (ViewConfiguration.get(this.f1033n.u()).hasPermanentMenuKey()) {
            sb.append(resources.getString(R.string.abc_prepend_shortcut_label));
        }
        int i9 = this.f1033n.G() ? this.f1030k : this.f1028i;
        d(sb, i9, 65536, resources.getString(R.string.abc_menu_meta_shortcut_label));
        d(sb, i9, 4096, resources.getString(R.string.abc_menu_ctrl_shortcut_label));
        d(sb, i9, 2, resources.getString(R.string.abc_menu_alt_shortcut_label));
        d(sb, i9, 1, resources.getString(R.string.abc_menu_shift_shortcut_label));
        d(sb, i9, 4, resources.getString(R.string.abc_menu_sym_shortcut_label));
        d(sb, i9, 8, resources.getString(R.string.abc_menu_function_shortcut_label));
        if (cG == '\b') {
            i8 = R.string.abc_menu_delete_shortcut_label;
        } else if (cG == '\n') {
            i8 = R.string.abc_menu_enter_shortcut_label;
        } else {
            if (cG != ' ') {
                sb.append(cG);
                return sb.toString();
            }
            i8 = R.string.abc_menu_space_shortcut_label;
        }
        sb.append(resources.getString(i8));
        return sb.toString();
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f1034o != null;
    }

    CharSequence i(k.a aVar) {
        return (aVar == null || !aVar.c()) ? getTitle() : getTitleCondensed();
    }

    @Override // q.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.D;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f1044y & 1) == 1;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f1044y & 2) == 2;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f1044y & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        androidx.core.view.b bVar = this.B;
        return (bVar == null || !bVar.g()) ? (this.f1044y & 8) == 0 : (this.f1044y & 8) == 0 && this.B.b();
    }

    public boolean j() {
        androidx.core.view.b bVar;
        if ((this.f1045z & 8) == 0) {
            return false;
        }
        if (this.A == null && (bVar = this.B) != null) {
            this.A = bVar.d(this);
        }
        return this.A != null;
    }

    public boolean k() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f1036q;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        e eVar = this.f1033n;
        if (eVar.h(eVar, this)) {
            return true;
        }
        Runnable runnable = this.f1035p;
        if (runnable != null) {
            runnable.run();
            return true;
        }
        if (this.f1026g != null) {
            try {
                this.f1033n.u().startActivity(this.f1026g);
                return true;
            } catch (ActivityNotFoundException e8) {
                Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e8);
            }
        }
        androidx.core.view.b bVar = this.B;
        return bVar != null && bVar.e();
    }

    public boolean l() {
        return (this.f1044y & 32) == 32;
    }

    public boolean m() {
        return (this.f1044y & 4) != 0;
    }

    public boolean n() {
        return (this.f1045z & 1) == 1;
    }

    public boolean o() {
        return (this.f1045z & 2) == 2;
    }

    @Override // q.b, android.view.MenuItem
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public q.b setActionView(int i8) {
        Context contextU = this.f1033n.u();
        setActionView(LayoutInflater.from(contextU).inflate(i8, (ViewGroup) new LinearLayout(contextU), false));
        return this;
    }

    @Override // q.b, android.view.MenuItem
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public q.b setActionView(View view) {
        int i8;
        this.A = view;
        this.B = null;
        if (view != null && view.getId() == -1 && (i8 = this.f1020a) > 0) {
            view.setId(i8);
        }
        this.f1033n.I(this);
        return this;
    }

    public void r(boolean z8) {
        this.D = z8;
        this.f1033n.K(false);
    }

    void s(boolean z8) {
        int i8 = this.f1044y;
        int i9 = (z8 ? 2 : 0) | (i8 & (-3));
        this.f1044y = i9;
        if (i8 != i9) {
            this.f1033n.K(false);
        }
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c8) {
        if (this.f1029j == c8) {
            return this;
        }
        this.f1029j = Character.toLowerCase(c8);
        this.f1033n.K(false);
        return this;
    }

    @Override // q.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c8, int i8) {
        if (this.f1029j == c8 && this.f1030k == i8) {
            return this;
        }
        this.f1029j = Character.toLowerCase(c8);
        this.f1030k = KeyEvent.normalizeMetaState(i8);
        this.f1033n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z8) {
        int i8 = this.f1044y;
        int i9 = (z8 ? 1 : 0) | (i8 & (-2));
        this.f1044y = i9;
        if (i8 != i9) {
            this.f1033n.K(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z8) {
        if ((this.f1044y & 4) != 0) {
            this.f1033n.T(this);
        } else {
            s(z8);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public q.b setContentDescription(CharSequence charSequence) {
        this.f1037r = charSequence;
        this.f1033n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z8) {
        this.f1044y = z8 ? this.f1044y | 16 : this.f1044y & (-17);
        this.f1033n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i8) {
        this.f1031l = null;
        this.f1032m = i8;
        this.f1043x = true;
        this.f1033n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f1032m = 0;
        this.f1031l = drawable;
        this.f1043x = true;
        this.f1033n.K(false);
        return this;
    }

    @Override // q.b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f1039t = colorStateList;
        this.f1041v = true;
        this.f1043x = true;
        this.f1033n.K(false);
        return this;
    }

    @Override // q.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f1040u = mode;
        this.f1042w = true;
        this.f1043x = true;
        this.f1033n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f1026g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c8) {
        if (this.f1027h == c8) {
            return this;
        }
        this.f1027h = c8;
        this.f1033n.K(false);
        return this;
    }

    @Override // q.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c8, int i8) {
        if (this.f1027h == c8 && this.f1028i == i8) {
            return this;
        }
        this.f1027h = c8;
        this.f1028i = KeyEvent.normalizeMetaState(i8);
        this.f1033n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.C = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f1036q = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c8, char c9) {
        this.f1027h = c8;
        this.f1029j = Character.toLowerCase(c9);
        this.f1033n.K(false);
        return this;
    }

    @Override // q.b, android.view.MenuItem
    public MenuItem setShortcut(char c8, char c9, int i8, int i9) {
        this.f1027h = c8;
        this.f1028i = KeyEvent.normalizeMetaState(i8);
        this.f1029j = Character.toLowerCase(c9);
        this.f1030k = KeyEvent.normalizeMetaState(i9);
        this.f1033n.K(false);
        return this;
    }

    @Override // q.b, android.view.MenuItem
    public void setShowAsAction(int i8) {
        int i9 = i8 & 3;
        if (i9 != 0 && i9 != 1 && i9 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f1045z = i8;
        this.f1033n.I(this);
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i8) {
        return setTitle(this.f1033n.u().getString(i8));
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f1024e = charSequence;
        this.f1033n.K(false);
        m mVar = this.f1034o;
        if (mVar != null) {
            mVar.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f1025f = charSequence;
        this.f1033n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public q.b setTooltipText(CharSequence charSequence) {
        this.f1038s = charSequence;
        this.f1033n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z8) {
        if (y(z8)) {
            this.f1033n.J(this);
        }
        return this;
    }

    public void t(boolean z8) {
        this.f1044y = (z8 ? 4 : 0) | (this.f1044y & (-5));
    }

    public String toString() {
        CharSequence charSequence = this.f1024e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public void u(boolean z8) {
        this.f1044y = z8 ? this.f1044y | 32 : this.f1044y & (-33);
    }

    void v(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.E = contextMenuInfo;
    }

    @Override // q.b, android.view.MenuItem
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public q.b setShowAsActionFlags(int i8) {
        setShowAsAction(i8);
        return this;
    }

    public void x(m mVar) {
        this.f1034o = mVar;
        mVar.setHeaderTitle(getTitle());
    }

    boolean y(boolean z8) {
        int i8 = this.f1044y;
        int i9 = (z8 ? 0 : 8) | (i8 & (-9));
        this.f1044y = i9;
        return i8 != i9;
    }

    public boolean z() {
        return this.f1033n.A();
    }
}
