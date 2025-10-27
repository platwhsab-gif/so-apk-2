package u1;

import u1.x;
import v0.r3;
import v0.z1;

/* loaded from: classes.dex */
public final class s extends g<Void> {

    /* renamed from: q, reason: collision with root package name */
    private final x f16962q;

    /* renamed from: r, reason: collision with root package name */
    private final boolean f16963r;

    /* renamed from: s, reason: collision with root package name */
    private final r3.d f16964s;

    /* renamed from: t, reason: collision with root package name */
    private final r3.b f16965t;

    /* renamed from: u, reason: collision with root package name */
    private a f16966u;

    /* renamed from: v, reason: collision with root package name */
    private r f16967v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f16968w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f16969x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f16970y;

    private static final class a extends o {

        /* renamed from: l, reason: collision with root package name */
        public static final Object f16971l = new Object();

        /* renamed from: j, reason: collision with root package name */
        private final Object f16972j;

        /* renamed from: k, reason: collision with root package name */
        private final Object f16973k;

        private a(r3 r3Var, Object obj, Object obj2) {
            super(r3Var);
            this.f16972j = obj;
            this.f16973k = obj2;
        }

        public static a A(r3 r3Var, Object obj, Object obj2) {
            return new a(r3Var, obj, obj2);
        }

        public static a z(z1 z1Var) {
            return new a(new b(z1Var), r3.d.f17607x, f16971l);
        }

        @Override // u1.o, v0.r3
        public int f(Object obj) {
            Object obj2;
            r3 r3Var = this.f16905i;
            if (f16971l.equals(obj) && (obj2 = this.f16973k) != null) {
                obj = obj2;
            }
            return r3Var.f(obj);
        }

        @Override // u1.o, v0.r3
        public r3.b k(int i8, r3.b bVar, boolean z8) {
            this.f16905i.k(i8, bVar, z8);
            if (p2.m0.c(bVar.f17597h, this.f16973k) && z8) {
                bVar.f17597h = f16971l;
            }
            return bVar;
        }

        @Override // u1.o, v0.r3
        public Object q(int i8) {
            Object objQ = this.f16905i.q(i8);
            return p2.m0.c(objQ, this.f16973k) ? f16971l : objQ;
        }

        @Override // u1.o, v0.r3
        public r3.d s(int i8, r3.d dVar, long j8) {
            this.f16905i.s(i8, dVar, j8);
            if (p2.m0.c(dVar.f17610g, this.f16972j)) {
                dVar.f17610g = r3.d.f17607x;
            }
            return dVar;
        }

        public a y(r3 r3Var) {
            return new a(r3Var, this.f16972j, this.f16973k);
        }
    }

    public static final class b extends r3 {

        /* renamed from: i, reason: collision with root package name */
        private final z1 f16974i;

        public b(z1 z1Var) {
            this.f16974i = z1Var;
        }

        @Override // v0.r3
        public int f(Object obj) {
            return obj == a.f16971l ? 0 : -1;
        }

        @Override // v0.r3
        public r3.b k(int i8, r3.b bVar, boolean z8) {
            bVar.w(z8 ? 0 : null, z8 ? a.f16971l : null, 0, -9223372036854775807L, 0L, v1.c.f17848m, true);
            return bVar;
        }

        @Override // v0.r3
        public int m() {
            return 1;
        }

        @Override // v0.r3
        public Object q(int i8) {
            return a.f16971l;
        }

        @Override // v0.r3
        public r3.d s(int i8, r3.d dVar, long j8) {
            dVar.j(r3.d.f17607x, this.f16974i, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, false, true, null, 0L, -9223372036854775807L, 0, 0, 0L);
            dVar.f17621r = true;
            return dVar;
        }

        @Override // v0.r3
        public int t() {
            return 1;
        }
    }

    public s(x xVar, boolean z8) {
        this.f16962q = xVar;
        this.f16963r = z8 && xVar.n();
        this.f16964s = new r3.d();
        this.f16965t = new r3.b();
        r3 r3VarO = xVar.o();
        if (r3VarO == null) {
            this.f16966u = a.z(xVar.g());
        } else {
            this.f16966u = a.A(r3VarO, null, null);
            this.f16970y = true;
        }
    }

    private Object Q(Object obj) {
        return (this.f16966u.f16973k == null || !this.f16966u.f16973k.equals(obj)) ? obj : a.f16971l;
    }

    private Object R(Object obj) {
        return (this.f16966u.f16973k == null || !obj.equals(a.f16971l)) ? obj : this.f16966u.f16973k;
    }

    private void V(long j8) {
        r rVar = this.f16967v;
        int iF = this.f16966u.f(rVar.f16950g.f17013a);
        if (iF == -1) {
            return;
        }
        long j9 = this.f16966u.j(iF, this.f16965t).f17599j;
        if (j9 != -9223372036854775807L && j8 >= j9) {
            j8 = Math.max(0L, j9 - 1);
        }
        rVar.w(j8);
    }

    @Override // u1.g, u1.a
    public void C(o2.q0 q0Var) {
        super.C(q0Var);
        if (this.f16963r) {
            return;
        }
        this.f16968w = true;
        N(null, this.f16962q);
    }

    @Override // u1.g, u1.a
    public void E() {
        this.f16969x = false;
        this.f16968w = false;
        super.E();
    }

    @Override // u1.x
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public r p(x.b bVar, o2.b bVar2, long j8) {
        r rVar = new r(bVar, bVar2, j8);
        rVar.y(this.f16962q);
        if (this.f16969x) {
            rVar.d(bVar.c(R(bVar.f17013a)));
        } else {
            this.f16967v = rVar;
            if (!this.f16968w) {
                this.f16968w = true;
                N(null, this.f16962q);
            }
        }
        return rVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // u1.g
    /* renamed from: S, reason: merged with bridge method [inline-methods] */
    public x.b I(Void r12, x.b bVar) {
        return bVar.c(Q(bVar.f17013a));
    }

    public r3 T() {
        return this.f16966u;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    @Override // u1.g
    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void L(java.lang.Void r13, u1.x r14, v0.r3 r15) {
        /*
            r12 = this;
            boolean r13 = r12.f16969x
            if (r13 == 0) goto L19
            u1.s$a r13 = r12.f16966u
            u1.s$a r13 = r13.y(r15)
            r12.f16966u = r13
            u1.r r13 = r12.f16967v
            if (r13 == 0) goto Lae
            long r13 = r13.m()
            r12.V(r13)
            goto Lae
        L19:
            boolean r13 = r15.u()
            if (r13 == 0) goto L36
            boolean r13 = r12.f16970y
            if (r13 == 0) goto L2a
            u1.s$a r13 = r12.f16966u
            u1.s$a r13 = r13.y(r15)
            goto L32
        L2a:
            java.lang.Object r13 = v0.r3.d.f17607x
            java.lang.Object r14 = u1.s.a.f16971l
            u1.s$a r13 = u1.s.a.A(r15, r13, r14)
        L32:
            r12.f16966u = r13
            goto Lae
        L36:
            v0.r3$d r13 = r12.f16964s
            r14 = 0
            r15.r(r14, r13)
            v0.r3$d r13 = r12.f16964s
            long r0 = r13.e()
            v0.r3$d r13 = r12.f16964s
            java.lang.Object r13 = r13.f17610g
            u1.r r2 = r12.f16967v
            if (r2 == 0) goto L74
            long r2 = r2.o()
            u1.s$a r4 = r12.f16966u
            u1.r r5 = r12.f16967v
            u1.x$b r5 = r5.f16950g
            java.lang.Object r5 = r5.f17013a
            v0.r3$b r6 = r12.f16965t
            r4.l(r5, r6)
            v0.r3$b r4 = r12.f16965t
            long r4 = r4.q()
            long r4 = r4 + r2
            u1.s$a r2 = r12.f16966u
            v0.r3$d r3 = r12.f16964s
            v0.r3$d r14 = r2.r(r14, r3)
            long r2 = r14.e()
            int r14 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r14 == 0) goto L74
            r10 = r4
            goto L75
        L74:
            r10 = r0
        L75:
            v0.r3$d r7 = r12.f16964s
            v0.r3$b r8 = r12.f16965t
            r9 = 0
            r6 = r15
            android.util.Pair r14 = r6.n(r7, r8, r9, r10)
            java.lang.Object r0 = r14.first
            java.lang.Object r14 = r14.second
            java.lang.Long r14 = (java.lang.Long) r14
            long r1 = r14.longValue()
            boolean r14 = r12.f16970y
            if (r14 == 0) goto L94
            u1.s$a r13 = r12.f16966u
            u1.s$a r13 = r13.y(r15)
            goto L98
        L94:
            u1.s$a r13 = u1.s.a.A(r15, r13, r0)
        L98:
            r12.f16966u = r13
            u1.r r13 = r12.f16967v
            if (r13 == 0) goto Lae
            r12.V(r1)
            u1.x$b r13 = r13.f16950g
            java.lang.Object r14 = r13.f17013a
            java.lang.Object r14 = r12.R(r14)
            u1.x$b r13 = r13.c(r14)
            goto Laf
        Lae:
            r13 = 0
        Laf:
            r14 = 1
            r12.f16970y = r14
            r12.f16969x = r14
            u1.s$a r14 = r12.f16966u
            r12.D(r14)
            if (r13 == 0) goto Lc6
            u1.r r14 = r12.f16967v
            java.lang.Object r14 = p2.a.e(r14)
            u1.r r14 = (u1.r) r14
            r14.d(r13)
        Lc6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: u1.s.L(java.lang.Void, u1.x, v0.r3):void");
    }

    @Override // u1.x
    public z1 g() {
        return this.f16962q.g();
    }

    @Override // u1.x
    public void j(u uVar) {
        ((r) uVar).x();
        if (uVar == this.f16967v) {
            this.f16967v = null;
        }
    }

    @Override // u1.g, u1.x
    public void l() {
    }
}
