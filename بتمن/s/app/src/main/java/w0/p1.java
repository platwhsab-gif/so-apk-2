package w0;

import android.os.Looper;
import android.util.SparseArray;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.common.collect.r;
import java.io.IOException;
import java.util.List;
import p2.q;
import u1.x;
import v0.e2;
import v0.q2;
import v0.r3;
import v0.t2;
import v0.u2;
import v0.w3;
import v0.z1;
import w0.c;

/* loaded from: classes.dex */
public class p1 implements w0.a {

    /* renamed from: g, reason: collision with root package name */
    private final p2.d f18121g;

    /* renamed from: h, reason: collision with root package name */
    private final r3.b f18122h;

    /* renamed from: i, reason: collision with root package name */
    private final r3.d f18123i;

    /* renamed from: j, reason: collision with root package name */
    private final a f18124j;

    /* renamed from: k, reason: collision with root package name */
    private final SparseArray<c.a> f18125k;

    /* renamed from: l, reason: collision with root package name */
    private p2.q<c> f18126l;

    /* renamed from: m, reason: collision with root package name */
    private u2 f18127m;

    /* renamed from: n, reason: collision with root package name */
    private p2.n f18128n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f18129o;

    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final r3.b f18130a;

        /* renamed from: b, reason: collision with root package name */
        private com.google.common.collect.q<x.b> f18131b = com.google.common.collect.q.r();

        /* renamed from: c, reason: collision with root package name */
        private com.google.common.collect.r<x.b, r3> f18132c = com.google.common.collect.r.j();

        /* renamed from: d, reason: collision with root package name */
        private x.b f18133d;

        /* renamed from: e, reason: collision with root package name */
        private x.b f18134e;

        /* renamed from: f, reason: collision with root package name */
        private x.b f18135f;

        public a(r3.b bVar) {
            this.f18130a = bVar;
        }

        private void b(r.a<x.b, r3> aVar, x.b bVar, r3 r3Var) {
            if (bVar == null) {
                return;
            }
            if (r3Var.f(bVar.f17013a) == -1 && (r3Var = this.f18132c.get(bVar)) == null) {
                return;
            }
            aVar.d(bVar, r3Var);
        }

        private static x.b c(u2 u2Var, com.google.common.collect.q<x.b> qVar, x.b bVar, r3.b bVar2) {
            r3 r3VarA = u2Var.A();
            int iK = u2Var.k();
            Object objQ = r3VarA.u() ? null : r3VarA.q(iK);
            int iG = (u2Var.g() || r3VarA.u()) ? -1 : r3VarA.j(iK, bVar2).g(p2.m0.B0(u2Var.getCurrentPosition()) - bVar2.q());
            for (int i8 = 0; i8 < qVar.size(); i8++) {
                x.b bVar3 = qVar.get(i8);
                if (i(bVar3, objQ, u2Var.g(), u2Var.w(), u2Var.m(), iG)) {
                    return bVar3;
                }
            }
            if (qVar.isEmpty() && bVar != null) {
                if (i(bVar, objQ, u2Var.g(), u2Var.w(), u2Var.m(), iG)) {
                    return bVar;
                }
            }
            return null;
        }

        private static boolean i(x.b bVar, Object obj, boolean z8, int i8, int i9, int i10) {
            if (bVar.f17013a.equals(obj)) {
                return (z8 && bVar.f17014b == i8 && bVar.f17015c == i9) || (!z8 && bVar.f17014b == -1 && bVar.f17017e == i10);
            }
            return false;
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x0056  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private void m(v0.r3 r4) {
            /*
                r3 = this;
                com.google.common.collect.r$a r0 = com.google.common.collect.r.a()
                com.google.common.collect.q<u1.x$b> r1 = r3.f18131b
                boolean r1 = r1.isEmpty()
                if (r1 == 0) goto L35
                u1.x$b r1 = r3.f18134e
                r3.b(r0, r1, r4)
                u1.x$b r1 = r3.f18135f
                u1.x$b r2 = r3.f18134e
                boolean r1 = s2.i.a(r1, r2)
                if (r1 != 0) goto L20
                u1.x$b r1 = r3.f18135f
                r3.b(r0, r1, r4)
            L20:
                u1.x$b r1 = r3.f18133d
                u1.x$b r2 = r3.f18134e
                boolean r1 = s2.i.a(r1, r2)
                if (r1 != 0) goto L5b
                u1.x$b r1 = r3.f18133d
                u1.x$b r2 = r3.f18135f
                boolean r1 = s2.i.a(r1, r2)
                if (r1 != 0) goto L5b
                goto L56
            L35:
                r1 = 0
            L36:
                com.google.common.collect.q<u1.x$b> r2 = r3.f18131b
                int r2 = r2.size()
                if (r1 >= r2) goto L4c
                com.google.common.collect.q<u1.x$b> r2 = r3.f18131b
                java.lang.Object r2 = r2.get(r1)
                u1.x$b r2 = (u1.x.b) r2
                r3.b(r0, r2, r4)
                int r1 = r1 + 1
                goto L36
            L4c:
                com.google.common.collect.q<u1.x$b> r1 = r3.f18131b
                u1.x$b r2 = r3.f18133d
                boolean r1 = r1.contains(r2)
                if (r1 != 0) goto L5b
            L56:
                u1.x$b r1 = r3.f18133d
                r3.b(r0, r1, r4)
            L5b:
                com.google.common.collect.r r4 = r0.b()
                r3.f18132c = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: w0.p1.a.m(v0.r3):void");
        }

        public x.b d() {
            return this.f18133d;
        }

        public x.b e() {
            if (this.f18131b.isEmpty()) {
                return null;
            }
            return (x.b) com.google.common.collect.t.c(this.f18131b);
        }

        public r3 f(x.b bVar) {
            return this.f18132c.get(bVar);
        }

        public x.b g() {
            return this.f18134e;
        }

        public x.b h() {
            return this.f18135f;
        }

        public void j(u2 u2Var) {
            this.f18133d = c(u2Var, this.f18131b, this.f18134e, this.f18130a);
        }

        public void k(List<x.b> list, x.b bVar, u2 u2Var) {
            this.f18131b = com.google.common.collect.q.n(list);
            if (!list.isEmpty()) {
                this.f18134e = list.get(0);
                this.f18135f = (x.b) p2.a.e(bVar);
            }
            if (this.f18133d == null) {
                this.f18133d = c(u2Var, this.f18131b, this.f18134e, this.f18130a);
            }
            m(u2Var.A());
        }

        public void l(u2 u2Var) {
            this.f18133d = c(u2Var, this.f18131b, this.f18134e, this.f18130a);
            m(u2Var.A());
        }
    }

    public p1(p2.d dVar) {
        this.f18121g = (p2.d) p2.a.e(dVar);
        this.f18126l = new p2.q<>(p2.m0.Q(), dVar, new q.b() { // from class: w0.k1
            @Override // p2.q.b
            public final void a(Object obj, p2.l lVar) {
                p1.L1((c) obj, lVar);
            }
        });
        r3.b bVar = new r3.b();
        this.f18122h = bVar;
        this.f18123i = new r3.d();
        this.f18124j = new a(bVar);
        this.f18125k = new SparseArray<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void B2(c.a aVar, int i8, u2.e eVar, u2.e eVar2, c cVar) {
        cVar.l0(aVar, i8);
        cVar.T(aVar, eVar, eVar2, i8);
    }

    private c.a E1(x.b bVar) {
        p2.a.e(this.f18127m);
        r3 r3VarF = bVar == null ? null : this.f18124j.f(bVar);
        if (bVar != null && r3VarF != null) {
            return F1(r3VarF, r3VarF.l(bVar.f17013a, this.f18122h).f17598i, bVar);
        }
        int iX = this.f18127m.x();
        r3 r3VarA = this.f18127m.A();
        if (!(iX < r3VarA.t())) {
            r3VarA = r3.f17593g;
        }
        return F1(r3VarA, iX, null);
    }

    private c.a G1() {
        return E1(this.f18124j.e());
    }

    private c.a H1(int i8, x.b bVar) {
        p2.a.e(this.f18127m);
        if (bVar != null) {
            return this.f18124j.f(bVar) != null ? E1(bVar) : F1(r3.f17593g, i8, bVar);
        }
        r3 r3VarA = this.f18127m.A();
        if (!(i8 < r3VarA.t())) {
            r3VarA = r3.f17593g;
        }
        return F1(r3VarA, i8, null);
    }

    private c.a I1() {
        return E1(this.f18124j.g());
    }

    private c.a J1() {
        return E1(this.f18124j.h());
    }

    private c.a K1(q2 q2Var) {
        u1.v vVar;
        return (!(q2Var instanceof v0.r) || (vVar = ((v0.r) q2Var).f17524o) == null) ? D1() : E1(new x.b(vVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void L1(c cVar, p2.l lVar) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void M2(c.a aVar, String str, long j8, long j9, c cVar) {
        cVar.s(aVar, str, j8);
        cVar.w0(aVar, str, j9, j8);
        cVar.p0(aVar, 2, str, j8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void O2(c.a aVar, y0.e eVar, c cVar) {
        cVar.b0(aVar, eVar);
        cVar.G(aVar, 2, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void P1(c.a aVar, String str, long j8, long j9, c cVar) {
        cVar.c(aVar, str, j8);
        cVar.W(aVar, str, j9, j8);
        cVar.p0(aVar, 1, str, j8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void P2(c.a aVar, y0.e eVar, c cVar) {
        cVar.Q(aVar, eVar);
        cVar.S(aVar, 2, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void R1(c.a aVar, y0.e eVar, c cVar) {
        cVar.n0(aVar, eVar);
        cVar.G(aVar, 1, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void R2(c.a aVar, v0.r1 r1Var, y0.i iVar, c cVar) {
        cVar.u0(aVar, r1Var);
        cVar.p(aVar, r1Var, iVar);
        cVar.e0(aVar, 2, r1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void S1(c.a aVar, y0.e eVar, c cVar) {
        cVar.B(aVar, eVar);
        cVar.S(aVar, 1, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void S2(c.a aVar, q2.y yVar, c cVar) {
        cVar.y0(aVar, yVar);
        cVar.O(aVar, yVar.f16104g, yVar.f16105h, yVar.f16106i, yVar.f16107j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void T1(c.a aVar, v0.r1 r1Var, y0.i iVar, c cVar) {
        cVar.Y(aVar, r1Var);
        cVar.t(aVar, r1Var, iVar);
        cVar.e0(aVar, 1, r1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V2(u2 u2Var, c cVar, p2.l lVar) {
        cVar.k0(u2Var, new c.b(lVar, this.f18125k));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W2() {
        final c.a aVarD1 = D1();
        X2(aVarD1, 1028, new q.a() { // from class: w0.z
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((c) obj).P(aVarD1);
            }
        });
        this.f18126l.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h2(c.a aVar, int i8, c cVar) {
        cVar.c0(aVar);
        cVar.Z(aVar, i8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void l2(c.a aVar, boolean z8, c cVar) {
        cVar.r0(aVar, z8);
        cVar.v0(aVar, z8);
    }

    @Override // v0.u2.d
    public void A(boolean z8) {
    }

    @Override // v0.u2.d
    public final void A0(final int i8) {
        final c.a aVarD1 = D1();
        X2(aVarD1, 8, new q.a() { // from class: w0.o1
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((c) obj).A(aVarD1, i8);
            }
        });
    }

    @Override // v0.u2.d
    public void B(int i8) {
    }

    @Override // w0.a
    public final void C(List<x.b> list, x.b bVar) {
        this.f18124j.k(list, bVar, (u2) p2.a.e(this.f18127m));
    }

    @Override // v0.u2.d
    public final void D(final boolean z8) {
        final c.a aVarD1 = D1();
        X2(aVarD1, 3, new q.a() { // from class: w0.f1
            @Override // p2.q.a
            public final void invoke(Object obj) {
                p1.l2(aVarD1, z8, (c) obj);
            }
        });
    }

    protected final c.a D1() {
        return E1(this.f18124j.d());
    }

    @Override // v0.u2.d
    public final void E() {
        final c.a aVarD1 = D1();
        X2(aVarD1, -1, new q.a() { // from class: w0.v0
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((c) obj).g(aVarD1);
            }
        });
    }

    @Override // u1.e0
    public final void F(int i8, x.b bVar, final u1.q qVar, final u1.t tVar) {
        final c.a aVarH1 = H1(i8, bVar);
        X2(aVarH1, 1001, new q.a() { // from class: w0.f0
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((c) obj).V(aVarH1, qVar, tVar);
            }
        });
    }

    protected final c.a F1(r3 r3Var, int i8, x.b bVar) {
        long jP;
        x.b bVar2 = r3Var.u() ? null : bVar;
        long jA = this.f18121g.a();
        boolean z8 = r3Var.equals(this.f18127m.A()) && i8 == this.f18127m.x();
        long jD = 0;
        if (bVar2 != null && bVar2.b()) {
            if (z8 && this.f18127m.w() == bVar2.f17014b && this.f18127m.m() == bVar2.f17015c) {
                jD = this.f18127m.getCurrentPosition();
            }
        } else {
            if (z8) {
                jP = this.f18127m.p();
                return new c.a(jA, r3Var, i8, bVar2, jP, this.f18127m.A(), this.f18127m.x(), this.f18124j.d(), this.f18127m.getCurrentPosition(), this.f18127m.h());
            }
            if (!r3Var.u()) {
                jD = r3Var.r(i8, this.f18123i).d();
            }
        }
        jP = jD;
        return new c.a(jA, r3Var, i8, bVar2, jP, this.f18127m.A(), this.f18127m.x(), this.f18124j.d(), this.f18127m.getCurrentPosition(), this.f18127m.h());
    }

    @Override // u1.e0
    public final void G(int i8, x.b bVar, final u1.q qVar, final u1.t tVar) {
        final c.a aVarH1 = H1(i8, bVar);
        X2(aVarH1, 1002, new q.a() { // from class: w0.g0
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((c) obj).i0(aVarH1, qVar, tVar);
            }
        });
    }

    @Override // v0.u2.d
    public final void H(final float f8) {
        final c.a aVarJ1 = J1();
        X2(aVarJ1, 22, new q.a() { // from class: w0.n1
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((c) obj).H(aVarJ1, f8);
            }
        });
    }

    @Override // v0.u2.d
    public final void I(final int i8) {
        final c.a aVarD1 = D1();
        X2(aVarD1, 4, new q.a() { // from class: w0.f
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((c) obj).J(aVarD1, i8);
            }
        });
    }

    @Override // v0.u2.d
    public final void J(final x0.e eVar) {
        final c.a aVarJ1 = J1();
        X2(aVarJ1, 20, new q.a() { // from class: w0.x0
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((c) obj).M(aVarJ1, eVar);
            }
        });
    }

    @Override // o2.f.a
    public final void K(final int i8, final long j8, final long j9) {
        final c.a aVarG1 = G1();
        X2(aVarG1, 1006, new q.a() { // from class: w0.k
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((c) obj).o(aVarG1, i8, j8, j9);
            }
        });
    }

    @Override // w0.a
    public final void L() {
        if (this.f18129o) {
            return;
        }
        final c.a aVarD1 = D1();
        this.f18129o = true;
        X2(aVarD1, -1, new q.a() { // from class: w0.m1
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((c) obj).N(aVarD1);
            }
        });
    }

    @Override // v0.u2.d
    public final void M(final boolean z8) {
        final c.a aVarD1 = D1();
        X2(aVarD1, 9, new q.a() { // from class: w0.d1
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((c) obj).I(aVarD1, z8);
            }
        });
    }

    @Override // v0.u2.d
    public void N(final w3 w3Var) {
        final c.a aVarD1 = D1();
        X2(aVarD1, 2, new q.a() { // from class: w0.w0
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((c) obj).b(aVarD1, w3Var);
            }
        });
    }

    @Override // u1.e0
    public final void O(int i8, x.b bVar, final u1.t tVar) {
        final c.a aVarH1 = H1(i8, bVar);
        X2(aVarH1, 1004, new q.a() { // from class: w0.j0
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((c) obj).m0(aVarH1, tVar);
            }
        });
    }

    @Override // v0.u2.d
    public void P(final int i8, final boolean z8) {
        final c.a aVarD1 = D1();
        X2(aVarD1, 30, new q.a() { // from class: w0.n
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((c) obj).z0(aVarD1, i8, z8);
            }
        });
    }

    @Override // v0.u2.d
    public final void Q(final boolean z8, final int i8) {
        final c.a aVarD1 = D1();
        X2(aVarD1, -1, new q.a() { // from class: w0.i1
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((c) obj).k(aVarD1, z8, i8);
            }
        });
    }

    @Override // com.google.android.exoplayer2.drm.k
    public final void R(int i8, x.b bVar) {
        final c.a aVarH1 = H1(i8, bVar);
        X2(aVarH1, 1026, new q.a() { // from class: w0.g1
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((c) obj).R(aVarH1);
            }
        });
    }

    @Override // u1.e0
    public final void S(int i8, x.b bVar, final u1.q qVar, final u1.t tVar) {
        final c.a aVarH1 = H1(i8, bVar);
        X2(aVarH1, 1000, new q.a() { // from class: w0.h0
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((c) obj).t0(aVarH1, qVar, tVar);
            }
        });
    }

    @Override // v0.u2.d
    public void T(final v0.p pVar) {
        final c.a aVarD1 = D1();
        X2(aVarD1, 29, new q.a() { // from class: w0.m0
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((c) obj).w(aVarD1, pVar);
            }
        });
    }

    @Override // w0.a
    public void U(c cVar) {
        p2.a.e(cVar);
        this.f18126l.c(cVar);
    }

    @Override // w0.a
    public void V(final u2 u2Var, Looper looper) {
        p2.a.f(this.f18127m == null || this.f18124j.f18131b.isEmpty());
        this.f18127m = (u2) p2.a.e(u2Var);
        this.f18128n = this.f18121g.c(looper, null);
        this.f18126l = this.f18126l.e(looper, new q.b() { // from class: w0.j1
            @Override // p2.q.b
            public final void a(Object obj, p2.l lVar) {
                this.f18080a.V2(u2Var, (c) obj, lVar);
            }
        });
    }

    @Override // com.google.android.exoplayer2.drm.k
    public final void W(int i8, x.b bVar) {
        final c.a aVarH1 = H1(i8, bVar);
        X2(aVarH1, 1023, new q.a() { // from class: w0.k0
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((c) obj).X(aVarH1);
            }
        });
    }

    @Override // v0.u2.d
    public final void X(final q2 q2Var) {
        final c.a aVarK1 = K1(q2Var);
        X2(aVarK1, 10, new q.a() { // from class: w0.r0
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((c) obj).E(aVarK1, q2Var);
            }
        });
    }

    protected final void X2(c.a aVar, int i8, q.a<c> aVar2) {
        this.f18125k.put(i8, aVar);
        this.f18126l.k(i8, aVar2);
    }

    @Override // v0.u2.d
    public void Y(u2 u2Var, u2.c cVar) {
    }

    @Override // v0.u2.d
    public void Z() {
    }

    @Override // w0.a
    public void a() {
        ((p2.n) p2.a.h(this.f18128n)).c(new Runnable() { // from class: w0.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f18032g.W2();
            }
        });
    }

    @Override // u1.e0
    public final void a0(int i8, x.b bVar, final u1.q qVar, final u1.t tVar, final IOException iOException, final boolean z8) {
        final c.a aVarH1 = H1(i8, bVar);
        X2(aVarH1, 1003, new q.a() { // from class: w0.i0
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((c) obj).m(aVarH1, qVar, tVar, iOException, z8);
            }
        });
    }

    @Override // v0.u2.d
    public final void b(final boolean z8) {
        final c.a aVarJ1 = J1();
        X2(aVarJ1, 23, new q.a() { // from class: w0.e1
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((c) obj).d(aVarJ1, z8);
            }
        });
    }

    @Override // v0.u2.d
    public final void b0(r3 r3Var, final int i8) {
        this.f18124j.l((u2) p2.a.e(this.f18127m));
        final c.a aVarD1 = D1();
        X2(aVarD1, 0, new q.a() { // from class: w0.h
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((c) obj).q0(aVarD1, i8);
            }
        });
    }

    @Override // w0.a
    public final void c(final Exception exc) {
        final c.a aVarJ1 = J1();
        X2(aVarJ1, 1014, new q.a() { // from class: w0.v
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((c) obj).e(aVarJ1, exc);
            }
        });
    }

    @Override // v0.u2.d
    public final void c0(final boolean z8, final int i8) {
        final c.a aVarD1 = D1();
        X2(aVarD1, 5, new q.a() { // from class: w0.h1
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((c) obj).f0(aVarD1, z8, i8);
            }
        });
    }

    @Override // w0.a
    public final void d(final String str) {
        final c.a aVarJ1 = J1();
        X2(aVarJ1, 1019, new q.a() { // from class: w0.y
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((c) obj).z(aVarJ1, str);
            }
        });
    }

    @Override // v0.u2.d
    public final void d0(final u2.e eVar, final u2.e eVar2, final int i8) {
        if (i8 == 1) {
            this.f18129o = false;
        }
        this.f18124j.j((u2) p2.a.e(this.f18127m));
        final c.a aVarD1 = D1();
        X2(aVarD1, 11, new q.a() { // from class: w0.m
            @Override // p2.q.a
            public final void invoke(Object obj) {
                p1.B2(aVarD1, i8, eVar, eVar2, (c) obj);
            }
        });
    }

    @Override // w0.a
    public final void e(final String str, final long j8, final long j9) {
        final c.a aVarJ1 = J1();
        X2(aVarJ1, 1016, new q.a() { // from class: w0.c0
            @Override // p2.q.a
            public final void invoke(Object obj) {
                p1.M2(aVarJ1, str, j9, j8, (c) obj);
            }
        });
    }

    @Override // v0.u2.d
    public final void e0(final int i8, final int i9) {
        final c.a aVarJ1 = J1();
        X2(aVarJ1, 24, new q.a() { // from class: w0.i
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((c) obj).C(aVarJ1, i8, i9);
            }
        });
    }

    @Override // w0.a
    public final void f(final y0.e eVar) {
        final c.a aVarI1 = I1();
        X2(aVarI1, 1013, new q.a() { // from class: w0.z0
            @Override // p2.q.a
            public final void invoke(Object obj) {
                p1.R1(aVarI1, eVar, (c) obj);
            }
        });
    }

    @Override // v0.u2.d
    public void f0(final q2 q2Var) {
        final c.a aVarK1 = K1(q2Var);
        X2(aVarK1, 10, new q.a() { // from class: w0.s0
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((c) obj).f(aVarK1, q2Var);
            }
        });
    }

    @Override // w0.a
    public final void g(final y0.e eVar) {
        final c.a aVarJ1 = J1();
        X2(aVarJ1, 1007, new q.a() { // from class: w0.a1
            @Override // p2.q.a
            public final void invoke(Object obj) {
                p1.S1(aVarJ1, eVar, (c) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.drm.k
    public final void g0(int i8, x.b bVar) {
        final c.a aVarH1 = H1(i8, bVar);
        X2(aVarH1, 1025, new q.a() { // from class: w0.l1
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((c) obj).o0(aVarH1);
            }
        });
    }

    @Override // v0.u2.d
    public final void h(final q2.y yVar) {
        final c.a aVarJ1 = J1();
        X2(aVarJ1, 25, new q.a() { // from class: w0.e0
            @Override // p2.q.a
            public final void invoke(Object obj) {
                p1.S2(aVarJ1, yVar, (c) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.drm.k
    public final void h0(int i8, x.b bVar) {
        final c.a aVarH1 = H1(i8, bVar);
        X2(aVarH1, 1027, new q.a() { // from class: w0.o
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((c) obj).j0(aVarH1);
            }
        });
    }

    @Override // w0.a
    public final void i(final String str) {
        final c.a aVarJ1 = J1();
        X2(aVarJ1, 1012, new q.a() { // from class: w0.a0
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((c) obj).j(aVarJ1, str);
            }
        });
    }

    @Override // com.google.android.exoplayer2.drm.k
    public /* synthetic */ void i0(int i8, x.b bVar) {
        z0.e.a(this, i8, bVar);
    }

    @Override // w0.a
    public final void j(final String str, final long j8, final long j9) {
        final c.a aVarJ1 = J1();
        X2(aVarJ1, 1008, new q.a() { // from class: w0.b0
            @Override // p2.q.a
            public final void invoke(Object obj) {
                p1.P1(aVarJ1, str, j9, j8, (c) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.drm.k
    public final void j0(int i8, x.b bVar, final int i9) {
        final c.a aVarH1 = H1(i8, bVar);
        X2(aVarH1, 1022, new q.a() { // from class: w0.e
            @Override // p2.q.a
            public final void invoke(Object obj) {
                p1.h2(aVarH1, i9, (c) obj);
            }
        });
    }

    @Override // v0.u2.d, n1.e
    public final void k(final Metadata metadata) {
        final c.a aVarD1 = D1();
        X2(aVarD1, 28, new q.a() { // from class: w0.r
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((c) obj).F(aVarD1, metadata);
            }
        });
    }

    @Override // u1.e0
    public final void k0(int i8, x.b bVar, final u1.t tVar) {
        final c.a aVarH1 = H1(i8, bVar);
        X2(aVarH1, 1005, new q.a() { // from class: w0.l0
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((c) obj).v(aVarH1, tVar);
            }
        });
    }

    @Override // w0.a
    public final void l(final y0.e eVar) {
        final c.a aVarI1 = I1();
        X2(aVarI1, 1020, new q.a() { // from class: w0.y0
            @Override // p2.q.a
            public final void invoke(Object obj) {
                p1.O2(aVarI1, eVar, (c) obj);
            }
        });
    }

    @Override // v0.u2.d
    public void l0(final e2 e2Var) {
        final c.a aVarD1 = D1();
        X2(aVarD1, 14, new q.a() { // from class: w0.q0
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((c) obj).l(aVarD1, e2Var);
            }
        });
    }

    @Override // v0.u2.d
    public void m(final d2.e eVar) {
        final c.a aVarD1 = D1();
        X2(aVarD1, 27, new q.a() { // from class: w0.s
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((c) obj).r(aVarD1, eVar);
            }
        });
    }

    @Override // v0.u2.d
    public final void m0(final z1 z1Var, final int i8) {
        final c.a aVarD1 = D1();
        X2(aVarD1, 1, new q.a() { // from class: w0.p0
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((c) obj).L(aVarD1, z1Var, i8);
            }
        });
    }

    @Override // w0.a
    public final void n(final int i8, final long j8) {
        final c.a aVarI1 = I1();
        X2(aVarI1, 1018, new q.a() { // from class: w0.j
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((c) obj).d0(aVarI1, i8, j8);
            }
        });
    }

    @Override // v0.u2.d
    public void n0(final u2.b bVar) {
        final c.a aVarD1 = D1();
        X2(aVarD1, 13, new q.a() { // from class: w0.u0
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((c) obj).g0(aVarD1, bVar);
            }
        });
    }

    @Override // v0.u2.d
    public final void o(final t2 t2Var) {
        final c.a aVarD1 = D1();
        X2(aVarD1, 12, new q.a() { // from class: w0.t0
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((c) obj).n(aVarD1, t2Var);
            }
        });
    }

    @Override // v0.u2.d
    public void o0(final boolean z8) {
        final c.a aVarD1 = D1();
        X2(aVarD1, 7, new q.a() { // from class: w0.c1
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((c) obj).q(aVarD1, z8);
            }
        });
    }

    @Override // w0.a
    public final void p(final Object obj, final long j8) {
        final c.a aVarJ1 = J1();
        X2(aVarJ1, 26, new q.a() { // from class: w0.x
            @Override // p2.q.a
            public final void invoke(Object obj2) {
                ((c) obj2).a(aVarJ1, obj, j8);
            }
        });
    }

    @Override // com.google.android.exoplayer2.drm.k
    public final void p0(int i8, x.b bVar, final Exception exc) {
        final c.a aVarH1 = H1(i8, bVar);
        X2(aVarH1, 1024, new q.a() { // from class: w0.w
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((c) obj).U(aVarH1, exc);
            }
        });
    }

    @Override // v0.u2.d
    public void q(final List<d2.b> list) {
        final c.a aVarD1 = D1();
        X2(aVarD1, 27, new q.a() { // from class: w0.d0
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((c) obj).h(aVarD1, list);
            }
        });
    }

    @Override // w0.a
    public final void r(final v0.r1 r1Var, final y0.i iVar) {
        final c.a aVarJ1 = J1();
        X2(aVarJ1, 1017, new q.a() { // from class: w0.n0
            @Override // p2.q.a
            public final void invoke(Object obj) {
                p1.R2(aVarJ1, r1Var, iVar, (c) obj);
            }
        });
    }

    @Override // w0.a
    public final void s(final long j8) {
        final c.a aVarJ1 = J1();
        X2(aVarJ1, 1010, new q.a() { // from class: w0.p
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((c) obj).K(aVarJ1, j8);
            }
        });
    }

    @Override // w0.a
    public final void t(final v0.r1 r1Var, final y0.i iVar) {
        final c.a aVarJ1 = J1();
        X2(aVarJ1, 1009, new q.a() { // from class: w0.o0
            @Override // p2.q.a
            public final void invoke(Object obj) {
                p1.T1(aVarJ1, r1Var, iVar, (c) obj);
            }
        });
    }

    @Override // w0.a
    public final void u(final Exception exc) {
        final c.a aVarJ1 = J1();
        X2(aVarJ1, 1029, new q.a() { // from class: w0.t
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((c) obj).x0(aVarJ1, exc);
            }
        });
    }

    @Override // w0.a
    public final void v(final Exception exc) {
        final c.a aVarJ1 = J1();
        X2(aVarJ1, 1030, new q.a() { // from class: w0.u
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((c) obj).i(aVarJ1, exc);
            }
        });
    }

    @Override // w0.a
    public final void w(final y0.e eVar) {
        final c.a aVarJ1 = J1();
        X2(aVarJ1, 1015, new q.a() { // from class: w0.b1
            @Override // p2.q.a
            public final void invoke(Object obj) {
                p1.P2(aVarJ1, eVar, (c) obj);
            }
        });
    }

    @Override // w0.a
    public final void x(final int i8, final long j8, final long j9) {
        final c.a aVarJ1 = J1();
        X2(aVarJ1, 1011, new q.a() { // from class: w0.l
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((c) obj).h0(aVarJ1, i8, j8, j9);
            }
        });
    }

    @Override // w0.a
    public final void y(final long j8, final int i8) {
        final c.a aVarI1 = I1();
        X2(aVarI1, 1021, new q.a() { // from class: w0.q
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((c) obj).u(aVarI1, j8, i8);
            }
        });
    }

    @Override // v0.u2.d
    public final void z(final int i8) {
        final c.a aVarD1 = D1();
        X2(aVarD1, 6, new q.a() { // from class: w0.g
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((c) obj).y(aVarD1, i8);
            }
        });
    }
}
