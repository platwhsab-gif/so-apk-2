package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.a;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.d0;
import androidx.appcompat.widget.x0;
import androidx.core.view.v;
import java.util.ArrayList;

/* loaded from: classes.dex */
class i extends androidx.appcompat.app.a {

    /* renamed from: a, reason: collision with root package name */
    d0 f840a;

    /* renamed from: b, reason: collision with root package name */
    boolean f841b;

    /* renamed from: c, reason: collision with root package name */
    Window.Callback f842c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f843d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f844e;

    /* renamed from: f, reason: collision with root package name */
    private ArrayList<a.b> f845f = new ArrayList<>();

    /* renamed from: g, reason: collision with root package name */
    private final Runnable f846g = new a();

    /* renamed from: h, reason: collision with root package name */
    private final Toolbar.f f847h;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.x();
        }
    }

    class b implements Toolbar.f {
        b() {
        }

        @Override // androidx.appcompat.widget.Toolbar.f
        public boolean onMenuItemClick(MenuItem menuItem) {
            return i.this.f842c.onMenuItemSelected(0, menuItem);
        }
    }

    private final class c implements j.a {

        /* renamed from: g, reason: collision with root package name */
        private boolean f850g;

        c() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void b(androidx.appcompat.view.menu.e eVar, boolean z8) {
            if (this.f850g) {
                return;
            }
            this.f850g = true;
            i.this.f840a.h();
            Window.Callback callback = i.this.f842c;
            if (callback != null) {
                callback.onPanelClosed(108, eVar);
            }
            this.f850g = false;
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean c(androidx.appcompat.view.menu.e eVar) {
            Window.Callback callback = i.this.f842c;
            if (callback == null) {
                return false;
            }
            callback.onMenuOpened(108, eVar);
            return true;
        }
    }

    private final class d implements e.a {
        d() {
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void b(androidx.appcompat.view.menu.e eVar) {
            i iVar = i.this;
            if (iVar.f842c != null) {
                if (iVar.f840a.b()) {
                    i.this.f842c.onPanelClosed(108, eVar);
                } else if (i.this.f842c.onPreparePanel(0, null, eVar)) {
                    i.this.f842c.onMenuOpened(108, eVar);
                }
            }
        }
    }

    private class e extends g.i {
        public e(Window.Callback callback) {
            super(callback);
        }

        @Override // g.i, android.view.Window.Callback
        public View onCreatePanelView(int i8) {
            return i8 == 0 ? new View(i.this.f840a.getContext()) : super.onCreatePanelView(i8);
        }

        @Override // g.i, android.view.Window.Callback
        public boolean onPreparePanel(int i8, View view, Menu menu) {
            boolean zOnPreparePanel = super.onPreparePanel(i8, view, menu);
            if (zOnPreparePanel) {
                i iVar = i.this;
                if (!iVar.f841b) {
                    iVar.f840a.c();
                    i.this.f841b = true;
                }
            }
            return zOnPreparePanel;
        }
    }

    i(Toolbar toolbar, CharSequence charSequence, Window.Callback callback) {
        b bVar = new b();
        this.f847h = bVar;
        this.f840a = new x0(toolbar, false);
        e eVar = new e(callback);
        this.f842c = eVar;
        this.f840a.setWindowCallback(eVar);
        toolbar.setOnMenuItemClickListener(bVar);
        this.f840a.setWindowTitle(charSequence);
    }

    private Menu v() {
        if (!this.f843d) {
            this.f840a.p(new c(), new d());
            this.f843d = true;
        }
        return this.f840a.l();
    }

    @Override // androidx.appcompat.app.a
    public boolean f() {
        return this.f840a.f();
    }

    @Override // androidx.appcompat.app.a
    public boolean g() {
        if (!this.f840a.j()) {
            return false;
        }
        this.f840a.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.a
    public void h(boolean z8) {
        if (z8 == this.f844e) {
            return;
        }
        this.f844e = z8;
        int size = this.f845f.size();
        for (int i8 = 0; i8 < size; i8++) {
            this.f845f.get(i8).a(z8);
        }
    }

    @Override // androidx.appcompat.app.a
    public int i() {
        return this.f840a.t();
    }

    @Override // androidx.appcompat.app.a
    public Context j() {
        return this.f840a.getContext();
    }

    @Override // androidx.appcompat.app.a
    public boolean k() {
        this.f840a.r().removeCallbacks(this.f846g);
        v.O(this.f840a.r(), this.f846g);
        return true;
    }

    @Override // androidx.appcompat.app.a
    public void l(Configuration configuration) {
        super.l(configuration);
    }

    @Override // androidx.appcompat.app.a
    void m() {
        this.f840a.r().removeCallbacks(this.f846g);
    }

    @Override // androidx.appcompat.app.a
    public boolean n(int i8, KeyEvent keyEvent) {
        Menu menuV = v();
        if (menuV == null) {
            return false;
        }
        menuV.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuV.performShortcut(i8, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.a
    public boolean o(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            p();
        }
        return true;
    }

    @Override // androidx.appcompat.app.a
    public boolean p() {
        return this.f840a.g();
    }

    @Override // androidx.appcompat.app.a
    public void q(boolean z8) {
    }

    @Override // androidx.appcompat.app.a
    public void r(boolean z8) {
        y(z8 ? 8 : 0, 8);
    }

    @Override // androidx.appcompat.app.a
    public void s(boolean z8) {
    }

    @Override // androidx.appcompat.app.a
    public void t(CharSequence charSequence) {
        this.f840a.setWindowTitle(charSequence);
    }

    public Window.Callback w() {
        return this.f842c;
    }

    void x() {
        Menu menuV = v();
        androidx.appcompat.view.menu.e eVar = menuV instanceof androidx.appcompat.view.menu.e ? (androidx.appcompat.view.menu.e) menuV : null;
        if (eVar != null) {
            eVar.d0();
        }
        try {
            menuV.clear();
            if (!this.f842c.onCreatePanelMenu(0, menuV) || !this.f842c.onPreparePanel(0, null, menuV)) {
                menuV.clear();
            }
        } finally {
            if (eVar != null) {
                eVar.c0();
            }
        }
    }

    public void y(int i8, int i9) {
        this.f840a.k((i8 & i9) | ((i9 ^ (-1)) & this.f840a.t()));
    }
}
