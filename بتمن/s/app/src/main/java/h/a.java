package h;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* loaded from: classes.dex */
public class a implements q.b {

    /* renamed from: a, reason: collision with root package name */
    private final int f11878a;

    /* renamed from: b, reason: collision with root package name */
    private final int f11879b;

    /* renamed from: c, reason: collision with root package name */
    private final int f11880c;

    /* renamed from: d, reason: collision with root package name */
    private CharSequence f11881d;

    /* renamed from: e, reason: collision with root package name */
    private CharSequence f11882e;

    /* renamed from: f, reason: collision with root package name */
    private Intent f11883f;

    /* renamed from: g, reason: collision with root package name */
    private char f11884g;

    /* renamed from: i, reason: collision with root package name */
    private char f11886i;

    /* renamed from: k, reason: collision with root package name */
    private Drawable f11888k;

    /* renamed from: l, reason: collision with root package name */
    private Context f11889l;

    /* renamed from: m, reason: collision with root package name */
    private MenuItem.OnMenuItemClickListener f11890m;

    /* renamed from: n, reason: collision with root package name */
    private CharSequence f11891n;

    /* renamed from: o, reason: collision with root package name */
    private CharSequence f11892o;

    /* renamed from: h, reason: collision with root package name */
    private int f11885h = 4096;

    /* renamed from: j, reason: collision with root package name */
    private int f11887j = 4096;

    /* renamed from: p, reason: collision with root package name */
    private ColorStateList f11893p = null;

    /* renamed from: q, reason: collision with root package name */
    private PorterDuff.Mode f11894q = null;

    /* renamed from: r, reason: collision with root package name */
    private boolean f11895r = false;

    /* renamed from: s, reason: collision with root package name */
    private boolean f11896s = false;

    /* renamed from: t, reason: collision with root package name */
    private int f11897t = 16;

    public a(Context context, int i8, int i9, int i10, int i11, CharSequence charSequence) {
        this.f11889l = context;
        this.f11878a = i9;
        this.f11879b = i8;
        this.f11880c = i11;
        this.f11881d = charSequence;
    }

    private void c() {
        Drawable drawable = this.f11888k;
        if (drawable != null) {
            if (this.f11895r || this.f11896s) {
                Drawable drawableP = p.a.p(drawable);
                this.f11888k = drawableP;
                Drawable drawableMutate = drawableP.mutate();
                this.f11888k = drawableMutate;
                if (this.f11895r) {
                    p.a.n(drawableMutate, this.f11893p);
                }
                if (this.f11896s) {
                    p.a.o(this.f11888k, this.f11894q);
                }
            }
        }
    }

    @Override // q.b
    public q.b a(androidx.core.view.b bVar) {
        throw new UnsupportedOperationException();
    }

    @Override // q.b
    public androidx.core.view.b b() {
        return null;
    }

    @Override // q.b, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // q.b, android.view.MenuItem
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public q.b setActionView(int i8) {
        throw new UnsupportedOperationException();
    }

    @Override // q.b, android.view.MenuItem
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public q.b setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // q.b, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // q.b, android.view.MenuItem
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public q.b setShowAsActionFlags(int i8) {
        setShowAsAction(i8);
        return this;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // q.b, android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // q.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f11887j;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f11886i;
    }

    @Override // q.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f11891n;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f11879b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f11888k;
    }

    @Override // q.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f11893p;
    }

    @Override // q.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f11894q;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f11883f;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f11878a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // q.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f11885h;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f11884g;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f11880c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f11881d;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f11882e;
        return charSequence != null ? charSequence : this.f11881d;
    }

    @Override // q.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f11892o;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    @Override // q.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f11897t & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f11897t & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f11897t & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.f11897t & 8) == 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c8) {
        this.f11886i = Character.toLowerCase(c8);
        return this;
    }

    @Override // q.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c8, int i8) {
        this.f11886i = Character.toLowerCase(c8);
        this.f11887j = KeyEvent.normalizeMetaState(i8);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z8) {
        this.f11897t = (z8 ? 1 : 0) | (this.f11897t & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z8) {
        this.f11897t = (z8 ? 2 : 0) | (this.f11897t & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public q.b setContentDescription(CharSequence charSequence) {
        this.f11891n = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z8) {
        this.f11897t = (z8 ? 16 : 0) | (this.f11897t & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i8) {
        this.f11888k = androidx.core.content.a.e(this.f11889l, i8);
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f11888k = drawable;
        c();
        return this;
    }

    @Override // q.b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f11893p = colorStateList;
        this.f11895r = true;
        c();
        return this;
    }

    @Override // q.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f11894q = mode;
        this.f11896s = true;
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f11883f = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c8) {
        this.f11884g = c8;
        return this;
    }

    @Override // q.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c8, int i8) {
        this.f11884g = c8;
        this.f11885h = KeyEvent.normalizeMetaState(i8);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f11890m = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c8, char c9) {
        this.f11884g = c8;
        this.f11886i = Character.toLowerCase(c9);
        return this;
    }

    @Override // q.b, android.view.MenuItem
    public MenuItem setShortcut(char c8, char c9, int i8, int i9) {
        this.f11884g = c8;
        this.f11885h = KeyEvent.normalizeMetaState(i8);
        this.f11886i = Character.toLowerCase(c9);
        this.f11887j = KeyEvent.normalizeMetaState(i9);
        return this;
    }

    @Override // q.b, android.view.MenuItem
    public void setShowAsAction(int i8) {
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i8) {
        this.f11881d = this.f11889l.getResources().getString(i8);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f11881d = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f11882e = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public q.b setTooltipText(CharSequence charSequence) {
        this.f11892o = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z8) {
        this.f11897t = (this.f11897t & 8) | (z8 ? 0 : 8);
        return this;
    }
}
