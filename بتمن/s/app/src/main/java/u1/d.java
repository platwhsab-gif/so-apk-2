package u1;

import java.io.IOException;
import u1.e;
import u1.u;
import v0.i3;
import v0.r1;
import v0.s1;

/* loaded from: classes.dex */
public final class d implements u, u.a {

    /* renamed from: g, reason: collision with root package name */
    public final u f16737g;

    /* renamed from: h, reason: collision with root package name */
    private u.a f16738h;

    /* renamed from: i, reason: collision with root package name */
    private a[] f16739i = new a[0];

    /* renamed from: j, reason: collision with root package name */
    private long f16740j;

    /* renamed from: k, reason: collision with root package name */
    long f16741k;

    /* renamed from: l, reason: collision with root package name */
    long f16742l;

    /* renamed from: m, reason: collision with root package name */
    private e.b f16743m;

    private final class a implements p0 {

        /* renamed from: g, reason: collision with root package name */
        public final p0 f16744g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f16745h;

        public a(p0 p0Var) {
            this.f16744g = p0Var;
        }

        @Override // u1.p0
        public boolean F() {
            return !d.this.m() && this.f16744g.F();
        }

        public void a() {
            this.f16745h = false;
        }

        @Override // u1.p0
        public void b() throws IOException {
            this.f16744g.b();
        }

        @Override // u1.p0
        public int d(long j8) {
            if (d.this.m()) {
                return -3;
            }
            return this.f16744g.d(j8);
        }

        @Override // u1.p0
        public int j(s1 s1Var, y0.g gVar, int i8) {
            if (d.this.m()) {
                return -3;
            }
            if (this.f16745h) {
                gVar.t(4);
                return -4;
            }
            int iJ = this.f16744g.j(s1Var, gVar, i8);
            if (iJ == -5) {
                r1 r1Var = (r1) p2.a.e(s1Var.f17629b);
                int i9 = r1Var.H;
                if (i9 != 0 || r1Var.I != 0) {
                    d dVar = d.this;
                    if (dVar.f16741k != 0) {
                        i9 = 0;
                    }
                    s1Var.f17629b = r1Var.b().N(i9).O(dVar.f16742l == Long.MIN_VALUE ? r1Var.I : 0).E();
                }
                return -5;
            }
            d dVar2 = d.this;
            long j8 = dVar2.f16742l;
            if (j8 == Long.MIN_VALUE || ((iJ != -4 || gVar.f18990k < j8) && !(iJ == -3 && dVar2.e() == Long.MIN_VALUE && !gVar.f18989j))) {
                return iJ;
            }
            gVar.k();
            gVar.t(4);
            this.f16745h = true;
            return -4;
        }
    }

    public d(u uVar, boolean z8, long j8, long j9) {
        this.f16737g = uVar;
        this.f16740j = z8 ? j8 : -9223372036854775807L;
        this.f16741k = j8;
        this.f16742l = j9;
    }

    private i3 d(long j8, i3 i3Var) {
        long jR = p2.m0.r(i3Var.f17318a, 0L, j8 - this.f16741k);
        long j9 = i3Var.f17319b;
        long j10 = this.f16742l;
        long jR2 = p2.m0.r(j9, 0L, j10 == Long.MIN_VALUE ? Long.MAX_VALUE : j10 - j8);
        return (jR == i3Var.f17318a && jR2 == i3Var.f17319b) ? i3Var : new i3(jR, jR2);
    }

    private static boolean v(long j8, n2.t[] tVarArr) {
        if (j8 != 0) {
            for (n2.t tVar : tVarArr) {
                if (tVar != null) {
                    r1 r1VarP = tVar.p();
                    if (!p2.v.a(r1VarP.f17538r, r1VarP.f17535o)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // u1.u, u1.q0
    public long a() {
        long jA = this.f16737g.a();
        if (jA != Long.MIN_VALUE) {
            long j8 = this.f16742l;
            if (j8 == Long.MIN_VALUE || jA < j8) {
                return jA;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // u1.u, u1.q0
    public boolean c(long j8) {
        return this.f16737g.c(j8);
    }

    @Override // u1.u, u1.q0
    public long e() {
        long jE = this.f16737g.e();
        if (jE != Long.MIN_VALUE) {
            long j8 = this.f16742l;
            if (j8 == Long.MIN_VALUE || jE < j8) {
                return jE;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // u1.u
    public long f(long j8, i3 i3Var) {
        long j9 = this.f16741k;
        if (j8 == j9) {
            return j9;
        }
        return this.f16737g.f(j8, d(j8, i3Var));
    }

    @Override // u1.u, u1.q0
    public void g(long j8) {
        this.f16737g.g(j8);
    }

    @Override // u1.u
    public void i(u.a aVar, long j8) {
        this.f16738h = aVar;
        this.f16737g.i(this, j8);
    }

    @Override // u1.u.a
    public void j(u uVar) {
        if (this.f16743m != null) {
            return;
        }
        ((u.a) p2.a.e(this.f16738h)).j(this);
    }

    @Override // u1.u
    public void k() throws IOException {
        e.b bVar = this.f16743m;
        if (bVar != null) {
            throw bVar;
        }
        this.f16737g.k();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    @Override // u1.u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long l(long r7) {
        /*
            r6 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r6.f16740j = r0
            u1.d$a[] r0 = r6.f16739i
            int r1 = r0.length
            r2 = 0
            r3 = 0
        Lc:
            if (r3 >= r1) goto L18
            r4 = r0[r3]
            if (r4 == 0) goto L15
            r4.a()
        L15:
            int r3 = r3 + 1
            goto Lc
        L18:
            u1.u r0 = r6.f16737g
            long r0 = r0.l(r7)
            int r3 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r3 == 0) goto L34
            long r7 = r6.f16741k
            int r3 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r3 < 0) goto L35
            long r7 = r6.f16742l
            r3 = -9223372036854775808
            int r5 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r5 == 0) goto L34
            int r3 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r3 > 0) goto L35
        L34:
            r2 = 1
        L35:
            p2.a.f(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: u1.d.l(long):long");
    }

    boolean m() {
        return this.f16740j != -9223372036854775807L;
    }

    @Override // u1.u, u1.q0
    public boolean n() {
        return this.f16737g.n();
    }

    @Override // u1.q0.a
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public void h(u uVar) {
        ((u.a) p2.a.e(this.f16738h)).h(this);
    }

    @Override // u1.u
    public long p() {
        if (m()) {
            long j8 = this.f16740j;
            this.f16740j = -9223372036854775807L;
            long jP = p();
            return jP != -9223372036854775807L ? jP : j8;
        }
        long jP2 = this.f16737g.p();
        if (jP2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        boolean z8 = true;
        p2.a.f(jP2 >= this.f16741k);
        long j9 = this.f16742l;
        if (j9 != Long.MIN_VALUE && jP2 > j9) {
            z8 = false;
        }
        p2.a.f(z8);
        return jP2;
    }

    @Override // u1.u
    public y0 q() {
        return this.f16737g.q();
    }

    @Override // u1.u
    public void s(long j8, boolean z8) {
        this.f16737g.s(j8, z8);
    }

    public void t(e.b bVar) {
        this.f16743m = bVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0067  */
    @Override // u1.u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long u(n2.t[] r13, boolean[] r14, u1.p0[] r15, boolean[] r16, long r17) {
        /*
            r12 = this;
            r0 = r12
            r1 = r15
            int r2 = r1.length
            u1.d$a[] r2 = new u1.d.a[r2]
            r0.f16739i = r2
            int r2 = r1.length
            u1.p0[] r9 = new u1.p0[r2]
            r10 = 0
            r2 = 0
        Lc:
            int r3 = r1.length
            r11 = 0
            if (r2 >= r3) goto L25
            u1.d$a[] r3 = r0.f16739i
            r4 = r1[r2]
            u1.d$a r4 = (u1.d.a) r4
            r3[r2] = r4
            r4 = r3[r2]
            if (r4 == 0) goto L20
            r3 = r3[r2]
            u1.p0 r11 = r3.f16744g
        L20:
            r9[r2] = r11
            int r2 = r2 + 1
            goto Lc
        L25:
            u1.u r2 = r0.f16737g
            r3 = r13
            r4 = r14
            r5 = r9
            r6 = r16
            r7 = r17
            long r2 = r2.u(r3, r4, r5, r6, r7)
            boolean r4 = r12.m()
            if (r4 == 0) goto L47
            long r4 = r0.f16741k
            int r6 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            if (r6 != 0) goto L47
            r6 = r13
            boolean r4 = v(r4, r13)
            if (r4 == 0) goto L47
            r4 = r2
            goto L4c
        L47:
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L4c:
            r0.f16740j = r4
            int r4 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r4 == 0) goto L67
            long r4 = r0.f16741k
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 < 0) goto L65
            long r4 = r0.f16742l
            r6 = -9223372036854775808
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 == 0) goto L67
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 > 0) goto L65
            goto L67
        L65:
            r4 = 0
            goto L68
        L67:
            r4 = 1
        L68:
            p2.a.f(r4)
        L6b:
            int r4 = r1.length
            if (r10 >= r4) goto L97
            r4 = r9[r10]
            if (r4 != 0) goto L77
            u1.d$a[] r4 = r0.f16739i
            r4[r10] = r11
            goto L8e
        L77:
            u1.d$a[] r4 = r0.f16739i
            r5 = r4[r10]
            if (r5 == 0) goto L85
            r5 = r4[r10]
            u1.p0 r5 = r5.f16744g
            r6 = r9[r10]
            if (r5 == r6) goto L8e
        L85:
            u1.d$a r5 = new u1.d$a
            r6 = r9[r10]
            r5.<init>(r6)
            r4[r10] = r5
        L8e:
            u1.d$a[] r4 = r0.f16739i
            r4 = r4[r10]
            r1[r10] = r4
            int r10 = r10 + 1
            goto L6b
        L97:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: u1.d.u(n2.t[], boolean[], u1.p0[], boolean[], long):long");
    }

    public void w(long j8, long j9) {
        this.f16741k = j8;
        this.f16742l = j9;
    }
}
