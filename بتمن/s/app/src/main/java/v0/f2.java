package v0;

import u1.x;

/* loaded from: classes.dex */
final class f2 {

    /* renamed from: a, reason: collision with root package name */
    public final u1.u f17264a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f17265b;

    /* renamed from: c, reason: collision with root package name */
    public final u1.p0[] f17266c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f17267d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f17268e;

    /* renamed from: f, reason: collision with root package name */
    public g2 f17269f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f17270g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean[] f17271h;

    /* renamed from: i, reason: collision with root package name */
    private final f3[] f17272i;

    /* renamed from: j, reason: collision with root package name */
    private final n2.c0 f17273j;

    /* renamed from: k, reason: collision with root package name */
    private final l2 f17274k;

    /* renamed from: l, reason: collision with root package name */
    private f2 f17275l;

    /* renamed from: m, reason: collision with root package name */
    private u1.y0 f17276m;

    /* renamed from: n, reason: collision with root package name */
    private n2.d0 f17277n;

    /* renamed from: o, reason: collision with root package name */
    private long f17278o;

    public f2(f3[] f3VarArr, long j8, n2.c0 c0Var, o2.b bVar, l2 l2Var, g2 g2Var, n2.d0 d0Var) {
        this.f17272i = f3VarArr;
        this.f17278o = j8;
        this.f17273j = c0Var;
        this.f17274k = l2Var;
        x.b bVar2 = g2Var.f17281a;
        this.f17265b = bVar2.f17013a;
        this.f17269f = g2Var;
        this.f17276m = u1.y0.f17030j;
        this.f17277n = d0Var;
        this.f17266c = new u1.p0[f3VarArr.length];
        this.f17271h = new boolean[f3VarArr.length];
        this.f17264a = e(bVar2, l2Var, bVar, g2Var.f17282b, g2Var.f17284d);
    }

    private void c(u1.p0[] p0VarArr) {
        int i8 = 0;
        while (true) {
            f3[] f3VarArr = this.f17272i;
            if (i8 >= f3VarArr.length) {
                return;
            }
            if (f3VarArr[i8].h() == -2 && this.f17277n.c(i8)) {
                p0VarArr[i8] = new u1.n();
            }
            i8++;
        }
    }

    private static u1.u e(x.b bVar, l2 l2Var, o2.b bVar2, long j8, long j9) {
        u1.u uVarH = l2Var.h(bVar, bVar2, j8);
        return j9 != -9223372036854775807L ? new u1.d(uVarH, true, 0L, j9) : uVarH;
    }

    private void f() {
        if (!r()) {
            return;
        }
        int i8 = 0;
        while (true) {
            n2.d0 d0Var = this.f17277n;
            if (i8 >= d0Var.f14919a) {
                return;
            }
            boolean zC = d0Var.c(i8);
            n2.t tVar = this.f17277n.f14921c[i8];
            if (zC && tVar != null) {
                tVar.f();
            }
            i8++;
        }
    }

    private void g(u1.p0[] p0VarArr) {
        int i8 = 0;
        while (true) {
            f3[] f3VarArr = this.f17272i;
            if (i8 >= f3VarArr.length) {
                return;
            }
            if (f3VarArr[i8].h() == -2) {
                p0VarArr[i8] = null;
            }
            i8++;
        }
    }

    private void h() {
        if (!r()) {
            return;
        }
        int i8 = 0;
        while (true) {
            n2.d0 d0Var = this.f17277n;
            if (i8 >= d0Var.f14919a) {
                return;
            }
            boolean zC = d0Var.c(i8);
            n2.t tVar = this.f17277n.f14921c[i8];
            if (zC && tVar != null) {
                tVar.l();
            }
            i8++;
        }
    }

    private boolean r() {
        return this.f17275l == null;
    }

    private static void u(l2 l2Var, u1.u uVar) {
        try {
            if (uVar instanceof u1.d) {
                uVar = ((u1.d) uVar).f16737g;
            }
            l2Var.z(uVar);
        } catch (RuntimeException e8) {
            p2.r.d("MediaPeriodHolder", "Period release failed.", e8);
        }
    }

    public void A() {
        u1.u uVar = this.f17264a;
        if (uVar instanceof u1.d) {
            long j8 = this.f17269f.f17284d;
            if (j8 == -9223372036854775807L) {
                j8 = Long.MIN_VALUE;
            }
            ((u1.d) uVar).w(0L, j8);
        }
    }

    public long a(n2.d0 d0Var, long j8, boolean z8) {
        return b(d0Var, j8, z8, new boolean[this.f17272i.length]);
    }

    public long b(n2.d0 d0Var, long j8, boolean z8, boolean[] zArr) {
        int i8 = 0;
        while (true) {
            boolean z9 = true;
            if (i8 >= d0Var.f14919a) {
                break;
            }
            boolean[] zArr2 = this.f17271h;
            if (z8 || !d0Var.b(this.f17277n, i8)) {
                z9 = false;
            }
            zArr2[i8] = z9;
            i8++;
        }
        g(this.f17266c);
        f();
        this.f17277n = d0Var;
        h();
        long jU = this.f17264a.u(d0Var.f14921c, this.f17271h, this.f17266c, zArr, j8);
        c(this.f17266c);
        this.f17268e = false;
        int i9 = 0;
        while (true) {
            u1.p0[] p0VarArr = this.f17266c;
            if (i9 >= p0VarArr.length) {
                return jU;
            }
            if (p0VarArr[i9] != null) {
                p2.a.f(d0Var.c(i9));
                if (this.f17272i[i9].h() != -2) {
                    this.f17268e = true;
                }
            } else {
                p2.a.f(d0Var.f14921c[i9] == null);
            }
            i9++;
        }
    }

    public void d(long j8) {
        p2.a.f(r());
        this.f17264a.c(y(j8));
    }

    public long i() {
        if (!this.f17267d) {
            return this.f17269f.f17282b;
        }
        long jE = this.f17268e ? this.f17264a.e() : Long.MIN_VALUE;
        return jE == Long.MIN_VALUE ? this.f17269f.f17285e : jE;
    }

    public f2 j() {
        return this.f17275l;
    }

    public long k() {
        if (this.f17267d) {
            return this.f17264a.a();
        }
        return 0L;
    }

    public long l() {
        return this.f17278o;
    }

    public long m() {
        return this.f17269f.f17282b + this.f17278o;
    }

    public u1.y0 n() {
        return this.f17276m;
    }

    public n2.d0 o() {
        return this.f17277n;
    }

    public void p(float f8, r3 r3Var) throws r {
        this.f17267d = true;
        this.f17276m = this.f17264a.q();
        n2.d0 d0VarV = v(f8, r3Var);
        g2 g2Var = this.f17269f;
        long jMax = g2Var.f17282b;
        long j8 = g2Var.f17285e;
        if (j8 != -9223372036854775807L && jMax >= j8) {
            jMax = Math.max(0L, j8 - 1);
        }
        long jA = a(d0VarV, jMax, false);
        long j9 = this.f17278o;
        g2 g2Var2 = this.f17269f;
        this.f17278o = j9 + (g2Var2.f17282b - jA);
        this.f17269f = g2Var2.b(jA);
    }

    public boolean q() {
        return this.f17267d && (!this.f17268e || this.f17264a.e() == Long.MIN_VALUE);
    }

    public void s(long j8) {
        p2.a.f(r());
        if (this.f17267d) {
            this.f17264a.g(y(j8));
        }
    }

    public void t() {
        f();
        u(this.f17274k, this.f17264a);
    }

    public n2.d0 v(float f8, r3 r3Var) throws r {
        n2.d0 d0VarG = this.f17273j.g(this.f17272i, n(), this.f17269f.f17281a, r3Var);
        for (n2.t tVar : d0VarG.f14921c) {
            if (tVar != null) {
                tVar.r(f8);
            }
        }
        return d0VarG;
    }

    public void w(f2 f2Var) {
        if (f2Var == this.f17275l) {
            return;
        }
        f();
        this.f17275l = f2Var;
        h();
    }

    public void x(long j8) {
        this.f17278o = j8;
    }

    public long y(long j8) {
        return j8 - l();
    }

    public long z(long j8) {
        return j8 + l();
    }
}
