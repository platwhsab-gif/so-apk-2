package x2;

import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
final class n {

    /* renamed from: a, reason: collision with root package name */
    private final a<?> f18714a;

    /* renamed from: b, reason: collision with root package name */
    private final Set<n> f18715b = new HashSet();

    /* renamed from: c, reason: collision with root package name */
    private final Set<n> f18716c = new HashSet();

    n(a<?> aVar) {
        this.f18714a = aVar;
    }

    final Set<n> a() {
        return this.f18715b;
    }

    final void b(n nVar) {
        this.f18715b.add(nVar);
    }

    final a<?> c() {
        return this.f18714a;
    }

    final void d(n nVar) {
        this.f18716c.add(nVar);
    }

    final void e(n nVar) {
        this.f18716c.remove(nVar);
    }

    final boolean f() {
        return this.f18716c.isEmpty();
    }

    final boolean g() {
        return this.f18715b.isEmpty();
    }
}
