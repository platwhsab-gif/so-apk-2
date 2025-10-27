package u1;

import android.os.Looper;
import o2.l;
import u1.f0;
import u1.j0;
import u1.k0;
import u1.x;
import v0.r3;
import v0.z1;
import w0.u1;

/* loaded from: classes.dex */
public final class k0 extends u1.a implements j0.b {

    /* renamed from: n, reason: collision with root package name */
    private final z1 f16861n;

    /* renamed from: o, reason: collision with root package name */
    private final z1.h f16862o;

    /* renamed from: p, reason: collision with root package name */
    private final l.a f16863p;

    /* renamed from: q, reason: collision with root package name */
    private final f0.a f16864q;

    /* renamed from: r, reason: collision with root package name */
    private final com.google.android.exoplayer2.drm.l f16865r;

    /* renamed from: s, reason: collision with root package name */
    private final o2.h0 f16866s;

    /* renamed from: t, reason: collision with root package name */
    private final int f16867t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f16868u;

    /* renamed from: v, reason: collision with root package name */
    private long f16869v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f16870w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f16871x;

    /* renamed from: y, reason: collision with root package name */
    private o2.q0 f16872y;

    class a extends o {
        a(k0 k0Var, r3 r3Var) {
            super(r3Var);
        }

        @Override // u1.o, v0.r3
        public r3.b k(int i8, r3.b bVar, boolean z8) {
            super.k(i8, bVar, z8);
            bVar.f17601l = true;
            return bVar;
        }

        @Override // u1.o, v0.r3
        public r3.d s(int i8, r3.d dVar, long j8) {
            super.s(i8, dVar, j8);
            dVar.f17621r = true;
            return dVar;
        }
    }

    public static final class b implements x.a {

        /* renamed from: a, reason: collision with root package name */
        private final l.a f16873a;

        /* renamed from: b, reason: collision with root package name */
        private f0.a f16874b;

        /* renamed from: c, reason: collision with root package name */
        private z0.o f16875c;

        /* renamed from: d, reason: collision with root package name */
        private o2.h0 f16876d;

        /* renamed from: e, reason: collision with root package name */
        private int f16877e;

        /* renamed from: f, reason: collision with root package name */
        private String f16878f;

        /* renamed from: g, reason: collision with root package name */
        private Object f16879g;

        public b(l.a aVar) {
            this(aVar, new a1.i());
        }

        public b(l.a aVar, final a1.r rVar) {
            this(aVar, new f0.a() { // from class: u1.l0
                @Override // u1.f0.a
                public final f0 a(u1 u1Var) {
                    return k0.b.c(rVar, u1Var);
                }
            });
        }

        public b(l.a aVar, f0.a aVar2) {
            this(aVar, aVar2, new com.google.android.exoplayer2.drm.i(), new o2.y(), 1048576);
        }

        public b(l.a aVar, f0.a aVar2, z0.o oVar, o2.h0 h0Var, int i8) {
            this.f16873a = aVar;
            this.f16874b = aVar2;
            this.f16875c = oVar;
            this.f16876d = h0Var;
            this.f16877e = i8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ f0 c(a1.r rVar, u1 u1Var) {
            return new c(rVar);
        }

        public k0 b(z1 z1Var) {
            z1.c cVarB;
            z1.c cVarE;
            p2.a.e(z1Var.f17744h);
            z1.h hVar = z1Var.f17744h;
            boolean z8 = hVar.f17816i == null && this.f16879g != null;
            boolean z9 = hVar.f17813f == null && this.f16878f != null;
            if (!z8 || !z9) {
                if (z8) {
                    cVarE = z1Var.b().e(this.f16879g);
                    z1Var = cVarE.a();
                    z1 z1Var2 = z1Var;
                    return new k0(z1Var2, this.f16873a, this.f16874b, this.f16875c.a(z1Var2), this.f16876d, this.f16877e, null);
                }
                if (z9) {
                    cVarB = z1Var.b();
                }
                z1 z1Var22 = z1Var;
                return new k0(z1Var22, this.f16873a, this.f16874b, this.f16875c.a(z1Var22), this.f16876d, this.f16877e, null);
            }
            cVarB = z1Var.b().e(this.f16879g);
            cVarE = cVarB.b(this.f16878f);
            z1Var = cVarE.a();
            z1 z1Var222 = z1Var;
            return new k0(z1Var222, this.f16873a, this.f16874b, this.f16875c.a(z1Var222), this.f16876d, this.f16877e, null);
        }
    }

    private k0(z1 z1Var, l.a aVar, f0.a aVar2, com.google.android.exoplayer2.drm.l lVar, o2.h0 h0Var, int i8) {
        this.f16862o = (z1.h) p2.a.e(z1Var.f17744h);
        this.f16861n = z1Var;
        this.f16863p = aVar;
        this.f16864q = aVar2;
        this.f16865r = lVar;
        this.f16866s = h0Var;
        this.f16867t = i8;
        this.f16868u = true;
        this.f16869v = -9223372036854775807L;
    }

    /* synthetic */ k0(z1 z1Var, l.a aVar, f0.a aVar2, com.google.android.exoplayer2.drm.l lVar, o2.h0 h0Var, int i8, a aVar3) {
        this(z1Var, aVar, aVar2, lVar, h0Var, i8);
    }

    private void F() {
        r3 t0Var = new t0(this.f16869v, this.f16870w, false, this.f16871x, null, this.f16861n);
        if (this.f16868u) {
            t0Var = new a(this, t0Var);
        }
        D(t0Var);
    }

    @Override // u1.a
    protected void C(o2.q0 q0Var) {
        this.f16872y = q0Var;
        this.f16865r.D();
        this.f16865r.e((Looper) p2.a.e(Looper.myLooper()), A());
        F();
    }

    @Override // u1.a
    protected void E() {
        this.f16865r.a();
    }

    @Override // u1.j0.b
    public void e(long j8, boolean z8, boolean z9) {
        if (j8 == -9223372036854775807L) {
            j8 = this.f16869v;
        }
        if (!this.f16868u && this.f16869v == j8 && this.f16870w == z8 && this.f16871x == z9) {
            return;
        }
        this.f16869v = j8;
        this.f16870w = z8;
        this.f16871x = z9;
        this.f16868u = false;
        F();
    }

    @Override // u1.x
    public z1 g() {
        return this.f16861n;
    }

    @Override // u1.x
    public void j(u uVar) {
        ((j0) uVar).c0();
    }

    @Override // u1.x
    public void l() {
    }

    @Override // u1.x
    public u p(x.b bVar, o2.b bVar2, long j8) {
        o2.l lVarA = this.f16863p.a();
        o2.q0 q0Var = this.f16872y;
        if (q0Var != null) {
            lVarA.c(q0Var);
        }
        return new j0(this.f16862o.f17808a, lVarA, this.f16864q.a(A()), this.f16865r, u(bVar), this.f16866s, w(bVar), this, bVar2, this.f16862o.f17813f, this.f16867t);
    }
}
