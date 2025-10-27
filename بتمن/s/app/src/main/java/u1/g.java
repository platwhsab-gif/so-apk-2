package u1;

import android.os.Handler;
import com.google.android.exoplayer2.drm.k;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import u1.e0;
import u1.x;
import v0.r3;

/* loaded from: classes.dex */
public abstract class g<T> extends u1.a {

    /* renamed from: n, reason: collision with root package name */
    private final HashMap<T, b<T>> f16774n = new HashMap<>();

    /* renamed from: o, reason: collision with root package name */
    private Handler f16775o;

    /* renamed from: p, reason: collision with root package name */
    private o2.q0 f16776p;

    private final class a implements e0, com.google.android.exoplayer2.drm.k {

        /* renamed from: g, reason: collision with root package name */
        private final T f16777g;

        /* renamed from: h, reason: collision with root package name */
        private e0.a f16778h;

        /* renamed from: i, reason: collision with root package name */
        private k.a f16779i;

        public a(T t8) {
            this.f16778h = g.this.w(null);
            this.f16779i = g.this.u(null);
            this.f16777g = t8;
        }

        private boolean b(int i8, x.b bVar) {
            x.b bVarI;
            if (bVar != null) {
                bVarI = g.this.I(this.f16777g, bVar);
                if (bVarI == null) {
                    return false;
                }
            } else {
                bVarI = null;
            }
            int iK = g.this.K(this.f16777g, i8);
            e0.a aVar = this.f16778h;
            if (aVar.f16766a != iK || !p2.m0.c(aVar.f16767b, bVarI)) {
                this.f16778h = g.this.v(iK, bVarI, 0L);
            }
            k.a aVar2 = this.f16779i;
            if (aVar2.f4521a == iK && p2.m0.c(aVar2.f4522b, bVarI)) {
                return true;
            }
            this.f16779i = g.this.s(iK, bVarI);
            return true;
        }

        private t h(t tVar) {
            long J = g.this.J(this.f16777g, tVar.f16993f);
            long J2 = g.this.J(this.f16777g, tVar.f16994g);
            return (J == tVar.f16993f && J2 == tVar.f16994g) ? tVar : new t(tVar.f16988a, tVar.f16989b, tVar.f16990c, tVar.f16991d, tVar.f16992e, J, J2);
        }

        @Override // u1.e0
        public void F(int i8, x.b bVar, q qVar, t tVar) {
            if (b(i8, bVar)) {
                this.f16778h.v(qVar, h(tVar));
            }
        }

        @Override // u1.e0
        public void G(int i8, x.b bVar, q qVar, t tVar) {
            if (b(i8, bVar)) {
                this.f16778h.s(qVar, h(tVar));
            }
        }

        @Override // u1.e0
        public void O(int i8, x.b bVar, t tVar) {
            if (b(i8, bVar)) {
                this.f16778h.j(h(tVar));
            }
        }

        @Override // com.google.android.exoplayer2.drm.k
        public void R(int i8, x.b bVar) {
            if (b(i8, bVar)) {
                this.f16779i.i();
            }
        }

        @Override // u1.e0
        public void S(int i8, x.b bVar, q qVar, t tVar) {
            if (b(i8, bVar)) {
                this.f16778h.B(qVar, h(tVar));
            }
        }

        @Override // com.google.android.exoplayer2.drm.k
        public void W(int i8, x.b bVar) {
            if (b(i8, bVar)) {
                this.f16779i.h();
            }
        }

        @Override // u1.e0
        public void a0(int i8, x.b bVar, q qVar, t tVar, IOException iOException, boolean z8) {
            if (b(i8, bVar)) {
                this.f16778h.y(qVar, h(tVar), iOException, z8);
            }
        }

        @Override // com.google.android.exoplayer2.drm.k
        public void g0(int i8, x.b bVar) {
            if (b(i8, bVar)) {
                this.f16779i.j();
            }
        }

        @Override // com.google.android.exoplayer2.drm.k
        public void h0(int i8, x.b bVar) {
            if (b(i8, bVar)) {
                this.f16779i.m();
            }
        }

        @Override // com.google.android.exoplayer2.drm.k
        public /* synthetic */ void i0(int i8, x.b bVar) {
            z0.e.a(this, i8, bVar);
        }

        @Override // com.google.android.exoplayer2.drm.k
        public void j0(int i8, x.b bVar, int i9) {
            if (b(i8, bVar)) {
                this.f16779i.k(i9);
            }
        }

        @Override // u1.e0
        public void k0(int i8, x.b bVar, t tVar) {
            if (b(i8, bVar)) {
                this.f16778h.E(h(tVar));
            }
        }

        @Override // com.google.android.exoplayer2.drm.k
        public void p0(int i8, x.b bVar, Exception exc) {
            if (b(i8, bVar)) {
                this.f16779i.l(exc);
            }
        }
    }

    private static final class b<T> {

        /* renamed from: a, reason: collision with root package name */
        public final x f16781a;

        /* renamed from: b, reason: collision with root package name */
        public final x.c f16782b;

        /* renamed from: c, reason: collision with root package name */
        public final g<T>.a f16783c;

        public b(x xVar, x.c cVar, g<T>.a aVar) {
            this.f16781a = xVar;
            this.f16782b = cVar;
            this.f16783c = aVar;
        }
    }

    protected g() {
    }

    @Override // u1.a
    protected void C(o2.q0 q0Var) {
        this.f16776p = q0Var;
        this.f16775o = p2.m0.w();
    }

    @Override // u1.a
    protected void E() {
        for (b<T> bVar : this.f16774n.values()) {
            bVar.f16781a.f(bVar.f16782b);
            bVar.f16781a.b(bVar.f16783c);
            bVar.f16781a.k(bVar.f16783c);
        }
        this.f16774n.clear();
    }

    protected final void G(T t8) {
        b bVar = (b) p2.a.e(this.f16774n.get(t8));
        bVar.f16781a.d(bVar.f16782b);
    }

    protected final void H(T t8) {
        b bVar = (b) p2.a.e(this.f16774n.get(t8));
        bVar.f16781a.a(bVar.f16782b);
    }

    protected x.b I(T t8, x.b bVar) {
        return bVar;
    }

    protected long J(T t8, long j8) {
        return j8;
    }

    protected int K(T t8, int i8) {
        return i8;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: M, reason: merged with bridge method [inline-methods] */
    public abstract void L(T t8, x xVar, r3 r3Var);

    protected final void N(final T t8, x xVar) {
        p2.a.a(!this.f16774n.containsKey(t8));
        x.c cVar = new x.c() { // from class: u1.f
            @Override // u1.x.c
            public final void a(x xVar2, r3 r3Var) {
                this.f16772a.L(t8, xVar2, r3Var);
            }
        };
        a aVar = new a(t8);
        this.f16774n.put(t8, new b<>(xVar, cVar, aVar));
        xVar.h((Handler) p2.a.e(this.f16775o), aVar);
        xVar.i((Handler) p2.a.e(this.f16775o), aVar);
        xVar.c(cVar, this.f16776p, A());
        if (B()) {
            return;
        }
        xVar.d(cVar);
    }

    protected final void O(T t8) {
        b bVar = (b) p2.a.e(this.f16774n.remove(t8));
        bVar.f16781a.f(bVar.f16782b);
        bVar.f16781a.b(bVar.f16783c);
        bVar.f16781a.k(bVar.f16783c);
    }

    @Override // u1.x
    public void l() throws IOException {
        Iterator<b<T>> it = this.f16774n.values().iterator();
        while (it.hasNext()) {
            it.next().f16781a.l();
        }
    }

    @Override // u1.a
    protected void y() {
        for (b<T> bVar : this.f16774n.values()) {
            bVar.f16781a.d(bVar.f16782b);
        }
    }

    @Override // u1.a
    protected void z() {
        for (b<T> bVar : this.f16774n.values()) {
            bVar.f16781a.a(bVar.f16782b);
        }
    }
}
