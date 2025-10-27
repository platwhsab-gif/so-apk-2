package g;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import g.b;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class f extends ActionMode {

    /* renamed from: a, reason: collision with root package name */
    final Context f11657a;

    /* renamed from: b, reason: collision with root package name */
    final b f11658b;

    public static class a implements b.a {

        /* renamed from: a, reason: collision with root package name */
        final ActionMode.Callback f11659a;

        /* renamed from: b, reason: collision with root package name */
        final Context f11660b;

        /* renamed from: c, reason: collision with root package name */
        final ArrayList<f> f11661c = new ArrayList<>();

        /* renamed from: d, reason: collision with root package name */
        final m.g<Menu, Menu> f11662d = new m.g<>();

        public a(Context context, ActionMode.Callback callback) {
            this.f11660b = context;
            this.f11659a = callback;
        }

        private Menu f(Menu menu) {
            Menu menu2 = this.f11662d.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            h.d dVar = new h.d(this.f11660b, (q.a) menu);
            this.f11662d.put(menu, dVar);
            return dVar;
        }

        @Override // g.b.a
        public boolean a(b bVar, MenuItem menuItem) {
            return this.f11659a.onActionItemClicked(e(bVar), new h.c(this.f11660b, (q.b) menuItem));
        }

        @Override // g.b.a
        public void b(b bVar) {
            this.f11659a.onDestroyActionMode(e(bVar));
        }

        @Override // g.b.a
        public boolean c(b bVar, Menu menu) {
            return this.f11659a.onPrepareActionMode(e(bVar), f(menu));
        }

        @Override // g.b.a
        public boolean d(b bVar, Menu menu) {
            return this.f11659a.onCreateActionMode(e(bVar), f(menu));
        }

        public ActionMode e(b bVar) {
            int size = this.f11661c.size();
            for (int i8 = 0; i8 < size; i8++) {
                f fVar = this.f11661c.get(i8);
                if (fVar != null && fVar.f11658b == bVar) {
                    return fVar;
                }
            }
            f fVar2 = new f(this.f11660b, bVar);
            this.f11661c.add(fVar2);
            return fVar2;
        }
    }

    public f(Context context, b bVar) {
        this.f11657a = context;
        this.f11658b = bVar;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f11658b.c();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f11658b.d();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new h.d(this.f11657a, (q.a) this.f11658b.e());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f11658b.f();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f11658b.g();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f11658b.h();
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f11658b.i();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f11658b.j();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f11658b.k();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f11658b.l();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f11658b.m(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i8) {
        this.f11658b.n(i8);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f11658b.o(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f11658b.p(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i8) {
        this.f11658b.q(i8);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f11658b.r(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z8) {
        this.f11658b.s(z8);
    }
}
