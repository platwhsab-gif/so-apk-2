package h;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import m.g;

/* loaded from: classes.dex */
abstract class b {

    /* renamed from: a, reason: collision with root package name */
    final Context f11898a;

    /* renamed from: b, reason: collision with root package name */
    private g<q.b, MenuItem> f11899b;

    /* renamed from: c, reason: collision with root package name */
    private g<q.c, SubMenu> f11900c;

    b(Context context) {
        this.f11898a = context;
    }

    final MenuItem c(MenuItem menuItem) {
        if (!(menuItem instanceof q.b)) {
            return menuItem;
        }
        q.b bVar = (q.b) menuItem;
        if (this.f11899b == null) {
            this.f11899b = new g<>();
        }
        MenuItem menuItem2 = this.f11899b.get(menuItem);
        if (menuItem2 != null) {
            return menuItem2;
        }
        c cVar = new c(this.f11898a, bVar);
        this.f11899b.put(bVar, cVar);
        return cVar;
    }

    final SubMenu d(SubMenu subMenu) {
        if (!(subMenu instanceof q.c)) {
            return subMenu;
        }
        q.c cVar = (q.c) subMenu;
        if (this.f11900c == null) {
            this.f11900c = new g<>();
        }
        SubMenu subMenu2 = this.f11900c.get(cVar);
        if (subMenu2 != null) {
            return subMenu2;
        }
        f fVar = new f(this.f11898a, cVar);
        this.f11900c.put(cVar, fVar);
        return fVar;
    }

    final void e() {
        g<q.b, MenuItem> gVar = this.f11899b;
        if (gVar != null) {
            gVar.clear();
        }
        g<q.c, SubMenu> gVar2 = this.f11900c;
        if (gVar2 != null) {
            gVar2.clear();
        }
    }

    final void f(int i8) {
        if (this.f11899b == null) {
            return;
        }
        int i9 = 0;
        while (i9 < this.f11899b.size()) {
            if (this.f11899b.i(i9).getGroupId() == i8) {
                this.f11899b.k(i9);
                i9--;
            }
            i9++;
        }
    }

    final void g(int i8) {
        if (this.f11899b == null) {
            return;
        }
        for (int i9 = 0; i9 < this.f11899b.size(); i9++) {
            if (this.f11899b.i(i9).getItemId() == i8) {
                this.f11899b.k(i9);
                return;
            }
        }
    }
}
