package v0;

import java.io.IOException;

/* loaded from: classes.dex */
public abstract class f implements d3, f3 {

    /* renamed from: g, reason: collision with root package name */
    private final int f17249g;

    /* renamed from: i, reason: collision with root package name */
    private g3 f17251i;

    /* renamed from: j, reason: collision with root package name */
    private int f17252j;

    /* renamed from: k, reason: collision with root package name */
    private w0.u1 f17253k;

    /* renamed from: l, reason: collision with root package name */
    private int f17254l;

    /* renamed from: m, reason: collision with root package name */
    private u1.p0 f17255m;

    /* renamed from: n, reason: collision with root package name */
    private r1[] f17256n;

    /* renamed from: o, reason: collision with root package name */
    private long f17257o;

    /* renamed from: p, reason: collision with root package name */
    private long f17258p;

    /* renamed from: r, reason: collision with root package name */
    private boolean f17260r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f17261s;

    /* renamed from: h, reason: collision with root package name */
    private final s1 f17250h = new s1();

    /* renamed from: q, reason: collision with root package name */
    private long f17259q = Long.MIN_VALUE;

    public f(int i8) {
        this.f17249g = i8;
    }

    private void Q(long j8, boolean z8) throws r {
        this.f17260r = false;
        this.f17258p = j8;
        this.f17259q = j8;
        K(j8, z8);
    }

    protected final r A(Throwable th, r1 r1Var, boolean z8, int i8) {
        int i9;
        if (r1Var == null || this.f17261s) {
            i9 = 4;
        } else {
            this.f17261s = true;
            try {
                int iF = e3.f(a(r1Var));
                this.f17261s = false;
                i9 = iF;
            } catch (r unused) {
                this.f17261s = false;
            } catch (Throwable th2) {
                this.f17261s = false;
                throw th2;
            }
        }
        return r.g(th, e(), D(), r1Var, i9, z8, i8);
    }

    protected final g3 B() {
        return (g3) p2.a.e(this.f17251i);
    }

    protected final s1 C() {
        this.f17250h.a();
        return this.f17250h;
    }

    protected final int D() {
        return this.f17252j;
    }

    protected final w0.u1 E() {
        return (w0.u1) p2.a.e(this.f17253k);
    }

    protected final r1[] G() {
        return (r1[]) p2.a.e(this.f17256n);
    }

    protected final boolean H() {
        return j() ? this.f17260r : ((u1.p0) p2.a.e(this.f17255m)).F();
    }

    protected abstract void I();

    protected void J(boolean z8, boolean z9) throws r {
    }

    protected abstract void K(long j8, boolean z8) throws r;

    protected void L() {
    }

    protected void M() throws r {
    }

    protected void N() {
    }

    protected abstract void O(r1[] r1VarArr, long j8, long j9) throws r;

    protected final int P(s1 s1Var, y0.g gVar, int i8) {
        int iJ = ((u1.p0) p2.a.e(this.f17255m)).j(s1Var, gVar, i8);
        if (iJ == -4) {
            if (gVar.q()) {
                this.f17259q = Long.MIN_VALUE;
                return this.f17260r ? -4 : -3;
            }
            long j8 = gVar.f18990k + this.f17257o;
            gVar.f18990k = j8;
            this.f17259q = Math.max(this.f17259q, j8);
        } else if (iJ == -5) {
            r1 r1Var = (r1) p2.a.e(s1Var.f17629b);
            if (r1Var.f17542v != Long.MAX_VALUE) {
                s1Var.f17629b = r1Var.b().i0(r1Var.f17542v + this.f17257o).E();
            }
        }
        return iJ;
    }

    protected int R(long j8) {
        return ((u1.p0) p2.a.e(this.f17255m)).d(j8 - this.f17257o);
    }

    @Override // v0.d3
    public final void c() {
        p2.a.f(this.f17254l == 0);
        this.f17250h.a();
        L();
    }

    @Override // v0.d3
    public final void f() {
        p2.a.f(this.f17254l == 1);
        this.f17250h.a();
        this.f17254l = 0;
        this.f17255m = null;
        this.f17256n = null;
        this.f17260r = false;
        I();
    }

    @Override // v0.d3
    public final int getState() {
        return this.f17254l;
    }

    @Override // v0.d3, v0.f3
    public final int h() {
        return this.f17249g;
    }

    @Override // v0.d3
    public final void i(g3 g3Var, r1[] r1VarArr, u1.p0 p0Var, long j8, boolean z8, boolean z9, long j9, long j10) throws r {
        p2.a.f(this.f17254l == 0);
        this.f17251i = g3Var;
        this.f17254l = 1;
        J(z8, z9);
        o(r1VarArr, p0Var, j9, j10);
        Q(j8, z8);
    }

    @Override // v0.d3
    public final boolean j() {
        return this.f17259q == Long.MIN_VALUE;
    }

    @Override // v0.d3
    public final void k() {
        this.f17260r = true;
    }

    @Override // v0.d3
    public final f3 l() {
        return this;
    }

    @Override // v0.d3
    public /* synthetic */ void n(float f8, float f9) throws r {
        c3.a(this, f8, f9);
    }

    @Override // v0.d3
    public final void o(r1[] r1VarArr, u1.p0 p0Var, long j8, long j9) throws r {
        p2.a.f(!this.f17260r);
        this.f17255m = p0Var;
        if (this.f17259q == Long.MIN_VALUE) {
            this.f17259q = j8;
        }
        this.f17256n = r1VarArr;
        this.f17257o = j9;
        O(r1VarArr, j8, j9);
    }

    public int p() throws r {
        return 0;
    }

    @Override // v0.y2.b
    public void r(int i8, Object obj) throws r {
    }

    @Override // v0.d3
    public final u1.p0 s() {
        return this.f17255m;
    }

    @Override // v0.d3
    public final void start() throws r {
        p2.a.f(this.f17254l == 1);
        this.f17254l = 2;
        M();
    }

    @Override // v0.d3
    public final void stop() {
        p2.a.f(this.f17254l == 2);
        this.f17254l = 1;
        N();
    }

    @Override // v0.d3
    public final void t() throws IOException {
        ((u1.p0) p2.a.e(this.f17255m)).b();
    }

    @Override // v0.d3
    public final void u(int i8, w0.u1 u1Var) {
        this.f17252j = i8;
        this.f17253k = u1Var;
    }

    @Override // v0.d3
    public final long v() {
        return this.f17259q;
    }

    @Override // v0.d3
    public final void w(long j8) throws r {
        Q(j8, false);
    }

    @Override // v0.d3
    public final boolean x() {
        return this.f17260r;
    }

    @Override // v0.d3
    public p2.t y() {
        return null;
    }

    protected final r z(Throwable th, r1 r1Var, int i8) {
        return A(th, r1Var, false, i8);
    }
}
