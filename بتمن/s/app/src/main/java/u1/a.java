package u1;

import android.os.Handler;
import android.os.Looper;
import com.google.android.exoplayer2.drm.k;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import u1.e0;
import u1.x;
import v0.r3;
import w0.u1;

/* loaded from: classes.dex */
public abstract class a implements x {

    /* renamed from: g, reason: collision with root package name */
    private final ArrayList<x.c> f16714g = new ArrayList<>(1);

    /* renamed from: h, reason: collision with root package name */
    private final HashSet<x.c> f16715h = new HashSet<>(1);

    /* renamed from: i, reason: collision with root package name */
    private final e0.a f16716i = new e0.a();

    /* renamed from: j, reason: collision with root package name */
    private final k.a f16717j = new k.a();

    /* renamed from: k, reason: collision with root package name */
    private Looper f16718k;

    /* renamed from: l, reason: collision with root package name */
    private r3 f16719l;

    /* renamed from: m, reason: collision with root package name */
    private u1 f16720m;

    protected final u1 A() {
        return (u1) p2.a.h(this.f16720m);
    }

    protected final boolean B() {
        return !this.f16715h.isEmpty();
    }

    protected abstract void C(o2.q0 q0Var);

    protected final void D(r3 r3Var) {
        this.f16719l = r3Var;
        Iterator<x.c> it = this.f16714g.iterator();
        while (it.hasNext()) {
            it.next().a(this, r3Var);
        }
    }

    protected abstract void E();

    @Override // u1.x
    public final void a(x.c cVar) {
        p2.a.e(this.f16718k);
        boolean zIsEmpty = this.f16715h.isEmpty();
        this.f16715h.add(cVar);
        if (zIsEmpty) {
            z();
        }
    }

    @Override // u1.x
    public final void b(e0 e0Var) {
        this.f16716i.C(e0Var);
    }

    @Override // u1.x
    public final void c(x.c cVar, o2.q0 q0Var, u1 u1Var) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.f16718k;
        p2.a.a(looper == null || looper == looperMyLooper);
        this.f16720m = u1Var;
        r3 r3Var = this.f16719l;
        this.f16714g.add(cVar);
        if (this.f16718k == null) {
            this.f16718k = looperMyLooper;
            this.f16715h.add(cVar);
            C(q0Var);
        } else if (r3Var != null) {
            a(cVar);
            cVar.a(this, r3Var);
        }
    }

    @Override // u1.x
    public final void d(x.c cVar) {
        boolean z8 = !this.f16715h.isEmpty();
        this.f16715h.remove(cVar);
        if (z8 && this.f16715h.isEmpty()) {
            y();
        }
    }

    @Override // u1.x
    public final void f(x.c cVar) {
        this.f16714g.remove(cVar);
        if (!this.f16714g.isEmpty()) {
            d(cVar);
            return;
        }
        this.f16718k = null;
        this.f16719l = null;
        this.f16720m = null;
        this.f16715h.clear();
        E();
    }

    @Override // u1.x
    public final void h(Handler handler, e0 e0Var) {
        p2.a.e(handler);
        p2.a.e(e0Var);
        this.f16716i.g(handler, e0Var);
    }

    @Override // u1.x
    public final void i(Handler handler, com.google.android.exoplayer2.drm.k kVar) {
        p2.a.e(handler);
        p2.a.e(kVar);
        this.f16717j.g(handler, kVar);
    }

    @Override // u1.x
    public final void k(com.google.android.exoplayer2.drm.k kVar) {
        this.f16717j.t(kVar);
    }

    @Override // u1.x
    public /* synthetic */ boolean n() {
        return w.b(this);
    }

    @Override // u1.x
    public /* synthetic */ r3 o() {
        return w.a(this);
    }

    protected final k.a s(int i8, x.b bVar) {
        return this.f16717j.u(i8, bVar);
    }

    protected final k.a u(x.b bVar) {
        return this.f16717j.u(0, bVar);
    }

    protected final e0.a v(int i8, x.b bVar, long j8) {
        return this.f16716i.F(i8, bVar, j8);
    }

    protected final e0.a w(x.b bVar) {
        return this.f16716i.F(0, bVar, 0L);
    }

    protected final e0.a x(x.b bVar, long j8) {
        p2.a.e(bVar);
        return this.f16716i.F(0, bVar, j8);
    }

    protected void y() {
    }

    protected void z() {
    }
}
