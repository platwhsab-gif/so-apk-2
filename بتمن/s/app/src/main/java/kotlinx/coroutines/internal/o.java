package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public class o<E> {

    /* renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f14104a = AtomicReferenceFieldUpdater.newUpdater(o.class, Object.class, "_cur");
    private volatile /* synthetic */ Object _cur;

    public o(boolean z8) {
        this._cur = new p(8, z8);
    }

    public final boolean a(E e8) {
        while (true) {
            p pVar = (p) this._cur;
            int iA = pVar.a(e8);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                b7.l.a(f14104a, this, pVar, pVar.i());
            } else if (iA == 2) {
                return false;
            }
        }
    }

    public final void b() {
        while (true) {
            p pVar = (p) this._cur;
            if (pVar.d()) {
                return;
            } else {
                b7.l.a(f14104a, this, pVar, pVar.i());
            }
        }
    }

    public final int c() {
        return ((p) this._cur).f();
    }

    public final E d() {
        while (true) {
            p pVar = (p) this._cur;
            E e8 = (E) pVar.j();
            if (e8 != p.f14108h) {
                return e8;
            }
            b7.l.a(f14104a, this, pVar, pVar.i());
        }
    }
}
