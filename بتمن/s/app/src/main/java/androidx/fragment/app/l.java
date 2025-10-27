package androidx.fragment.app;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
class l {

    /* renamed from: a, reason: collision with root package name */
    private final CopyOnWriteArrayList<a> f2193a = new CopyOnWriteArrayList<>();

    /* renamed from: b, reason: collision with root package name */
    private final FragmentManager f2194b;

    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        final FragmentManager.l f2195a;

        /* renamed from: b, reason: collision with root package name */
        final boolean f2196b;
    }

    l(FragmentManager fragmentManager) {
        this.f2194b = fragmentManager;
    }

    void a(Fragment fragment, Bundle bundle, boolean z8) {
        Fragment fragmentW0 = this.f2194b.w0();
        if (fragmentW0 != null) {
            fragmentW0.G().v0().a(fragment, bundle, true);
        }
        Iterator<a> it = this.f2193a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z8 || next.f2196b) {
                FragmentManager.l lVar = next.f2195a;
                throw null;
            }
        }
    }

    void b(Fragment fragment, boolean z8) {
        this.f2194b.t0().h();
        Fragment fragmentW0 = this.f2194b.w0();
        if (fragmentW0 != null) {
            fragmentW0.G().v0().b(fragment, true);
        }
        Iterator<a> it = this.f2193a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z8 || next.f2196b) {
                FragmentManager.l lVar = next.f2195a;
                throw null;
            }
        }
    }

    void c(Fragment fragment, Bundle bundle, boolean z8) {
        Fragment fragmentW0 = this.f2194b.w0();
        if (fragmentW0 != null) {
            fragmentW0.G().v0().c(fragment, bundle, true);
        }
        Iterator<a> it = this.f2193a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z8 || next.f2196b) {
                FragmentManager.l lVar = next.f2195a;
                throw null;
            }
        }
    }

    void d(Fragment fragment, boolean z8) {
        Fragment fragmentW0 = this.f2194b.w0();
        if (fragmentW0 != null) {
            fragmentW0.G().v0().d(fragment, true);
        }
        Iterator<a> it = this.f2193a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z8 || next.f2196b) {
                FragmentManager.l lVar = next.f2195a;
                throw null;
            }
        }
    }

    void e(Fragment fragment, boolean z8) {
        Fragment fragmentW0 = this.f2194b.w0();
        if (fragmentW0 != null) {
            fragmentW0.G().v0().e(fragment, true);
        }
        Iterator<a> it = this.f2193a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z8 || next.f2196b) {
                FragmentManager.l lVar = next.f2195a;
                throw null;
            }
        }
    }

    void f(Fragment fragment, boolean z8) {
        Fragment fragmentW0 = this.f2194b.w0();
        if (fragmentW0 != null) {
            fragmentW0.G().v0().f(fragment, true);
        }
        Iterator<a> it = this.f2193a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z8 || next.f2196b) {
                FragmentManager.l lVar = next.f2195a;
                throw null;
            }
        }
    }

    void g(Fragment fragment, boolean z8) {
        this.f2194b.t0().h();
        Fragment fragmentW0 = this.f2194b.w0();
        if (fragmentW0 != null) {
            fragmentW0.G().v0().g(fragment, true);
        }
        Iterator<a> it = this.f2193a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z8 || next.f2196b) {
                FragmentManager.l lVar = next.f2195a;
                throw null;
            }
        }
    }

    void h(Fragment fragment, Bundle bundle, boolean z8) {
        Fragment fragmentW0 = this.f2194b.w0();
        if (fragmentW0 != null) {
            fragmentW0.G().v0().h(fragment, bundle, true);
        }
        Iterator<a> it = this.f2193a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z8 || next.f2196b) {
                FragmentManager.l lVar = next.f2195a;
                throw null;
            }
        }
    }

    void i(Fragment fragment, boolean z8) {
        Fragment fragmentW0 = this.f2194b.w0();
        if (fragmentW0 != null) {
            fragmentW0.G().v0().i(fragment, true);
        }
        Iterator<a> it = this.f2193a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z8 || next.f2196b) {
                FragmentManager.l lVar = next.f2195a;
                throw null;
            }
        }
    }

    void j(Fragment fragment, Bundle bundle, boolean z8) {
        Fragment fragmentW0 = this.f2194b.w0();
        if (fragmentW0 != null) {
            fragmentW0.G().v0().j(fragment, bundle, true);
        }
        Iterator<a> it = this.f2193a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z8 || next.f2196b) {
                FragmentManager.l lVar = next.f2195a;
                throw null;
            }
        }
    }

    void k(Fragment fragment, boolean z8) {
        Fragment fragmentW0 = this.f2194b.w0();
        if (fragmentW0 != null) {
            fragmentW0.G().v0().k(fragment, true);
        }
        Iterator<a> it = this.f2193a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z8 || next.f2196b) {
                FragmentManager.l lVar = next.f2195a;
                throw null;
            }
        }
    }

    void l(Fragment fragment, boolean z8) {
        Fragment fragmentW0 = this.f2194b.w0();
        if (fragmentW0 != null) {
            fragmentW0.G().v0().l(fragment, true);
        }
        Iterator<a> it = this.f2193a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z8 || next.f2196b) {
                FragmentManager.l lVar = next.f2195a;
                throw null;
            }
        }
    }

    void m(Fragment fragment, View view, Bundle bundle, boolean z8) {
        Fragment fragmentW0 = this.f2194b.w0();
        if (fragmentW0 != null) {
            fragmentW0.G().v0().m(fragment, view, bundle, true);
        }
        Iterator<a> it = this.f2193a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z8 || next.f2196b) {
                FragmentManager.l lVar = next.f2195a;
                throw null;
            }
        }
    }

    void n(Fragment fragment, boolean z8) {
        Fragment fragmentW0 = this.f2194b.w0();
        if (fragmentW0 != null) {
            fragmentW0.G().v0().n(fragment, true);
        }
        Iterator<a> it = this.f2193a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z8 || next.f2196b) {
                FragmentManager.l lVar = next.f2195a;
                throw null;
            }
        }
    }
}
