package v0;

/* loaded from: classes.dex */
final class m implements p2.t {

    /* renamed from: g, reason: collision with root package name */
    private final p2.e0 f17413g;

    /* renamed from: h, reason: collision with root package name */
    private final a f17414h;

    /* renamed from: i, reason: collision with root package name */
    private d3 f17415i;

    /* renamed from: j, reason: collision with root package name */
    private p2.t f17416j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f17417k = true;

    /* renamed from: l, reason: collision with root package name */
    private boolean f17418l;

    public interface a {
        void o(t2 t2Var);
    }

    public m(a aVar, p2.d dVar) {
        this.f17414h = aVar;
        this.f17413g = new p2.e0(dVar);
    }

    private boolean e(boolean z8) {
        d3 d3Var = this.f17415i;
        return d3Var == null || d3Var.d() || (!this.f17415i.F() && (z8 || this.f17415i.j()));
    }

    private void j(boolean z8) {
        if (e(z8)) {
            this.f17417k = true;
            if (this.f17418l) {
                this.f17413g.c();
                return;
            }
            return;
        }
        p2.t tVar = (p2.t) p2.a.e(this.f17416j);
        long jM = tVar.m();
        if (this.f17417k) {
            if (jM < this.f17413g.m()) {
                this.f17413g.d();
                return;
            } else {
                this.f17417k = false;
                if (this.f17418l) {
                    this.f17413g.c();
                }
            }
        }
        this.f17413g.a(jM);
        t2 t2VarG = tVar.g();
        if (t2VarG.equals(this.f17413g.g())) {
            return;
        }
        this.f17413g.b(t2VarG);
        this.f17414h.o(t2VarG);
    }

    public void a(d3 d3Var) {
        if (d3Var == this.f17415i) {
            this.f17416j = null;
            this.f17415i = null;
            this.f17417k = true;
        }
    }

    @Override // p2.t
    public void b(t2 t2Var) {
        p2.t tVar = this.f17416j;
        if (tVar != null) {
            tVar.b(t2Var);
            t2Var = this.f17416j.g();
        }
        this.f17413g.b(t2Var);
    }

    public void c(d3 d3Var) throws r {
        p2.t tVar;
        p2.t tVarY = d3Var.y();
        if (tVarY == null || tVarY == (tVar = this.f17416j)) {
            return;
        }
        if (tVar != null) {
            throw r.i(new IllegalStateException("Multiple renderer media clocks enabled."));
        }
        this.f17416j = tVarY;
        this.f17415i = d3Var;
        tVarY.b(this.f17413g.g());
    }

    public void d(long j8) {
        this.f17413g.a(j8);
    }

    public void f() {
        this.f17418l = true;
        this.f17413g.c();
    }

    @Override // p2.t
    public t2 g() {
        p2.t tVar = this.f17416j;
        return tVar != null ? tVar.g() : this.f17413g.g();
    }

    public void h() {
        this.f17418l = false;
        this.f17413g.d();
    }

    public long i(boolean z8) {
        j(z8);
        return m();
    }

    @Override // p2.t
    public long m() {
        return this.f17417k ? this.f17413g.m() : ((p2.t) p2.a.e(this.f17416j)).m();
    }
}
