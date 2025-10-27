package g;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.widget.ActionBarContextView;
import g.b;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class e extends b implements e.a {

    /* renamed from: i, reason: collision with root package name */
    private Context f11650i;

    /* renamed from: j, reason: collision with root package name */
    private ActionBarContextView f11651j;

    /* renamed from: k, reason: collision with root package name */
    private b.a f11652k;

    /* renamed from: l, reason: collision with root package name */
    private WeakReference<View> f11653l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f11654m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f11655n;

    /* renamed from: o, reason: collision with root package name */
    private androidx.appcompat.view.menu.e f11656o;

    public e(Context context, ActionBarContextView actionBarContextView, b.a aVar, boolean z8) {
        this.f11650i = context;
        this.f11651j = actionBarContextView;
        this.f11652k = aVar;
        androidx.appcompat.view.menu.e eVarS = new androidx.appcompat.view.menu.e(actionBarContextView.getContext()).S(1);
        this.f11656o = eVarS;
        eVarS.R(this);
        this.f11655n = z8;
    }

    @Override // androidx.appcompat.view.menu.e.a
    public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
        return this.f11652k.a(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.e.a
    public void b(androidx.appcompat.view.menu.e eVar) {
        k();
        this.f11651j.l();
    }

    @Override // g.b
    public void c() {
        if (this.f11654m) {
            return;
        }
        this.f11654m = true;
        this.f11651j.sendAccessibilityEvent(32);
        this.f11652k.b(this);
    }

    @Override // g.b
    public View d() {
        WeakReference<View> weakReference = this.f11653l;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // g.b
    public Menu e() {
        return this.f11656o;
    }

    @Override // g.b
    public MenuInflater f() {
        return new g(this.f11651j.getContext());
    }

    @Override // g.b
    public CharSequence g() {
        return this.f11651j.getSubtitle();
    }

    @Override // g.b
    public CharSequence i() {
        return this.f11651j.getTitle();
    }

    @Override // g.b
    public void k() {
        this.f11652k.c(this, this.f11656o);
    }

    @Override // g.b
    public boolean l() {
        return this.f11651j.j();
    }

    @Override // g.b
    public void m(View view) {
        this.f11651j.setCustomView(view);
        this.f11653l = view != null ? new WeakReference<>(view) : null;
    }

    @Override // g.b
    public void n(int i8) {
        o(this.f11650i.getString(i8));
    }

    @Override // g.b
    public void o(CharSequence charSequence) {
        this.f11651j.setSubtitle(charSequence);
    }

    @Override // g.b
    public void q(int i8) {
        r(this.f11650i.getString(i8));
    }

    @Override // g.b
    public void r(CharSequence charSequence) {
        this.f11651j.setTitle(charSequence);
    }

    @Override // g.b
    public void s(boolean z8) {
        super.s(z8);
        this.f11651j.setTitleOptional(z8);
    }
}
