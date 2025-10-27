package p2;

import v0.t2;

/* loaded from: classes.dex */
public final class e0 implements t {

    /* renamed from: g, reason: collision with root package name */
    private final d f15815g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f15816h;

    /* renamed from: i, reason: collision with root package name */
    private long f15817i;

    /* renamed from: j, reason: collision with root package name */
    private long f15818j;

    /* renamed from: k, reason: collision with root package name */
    private t2 f15819k = t2.f17660j;

    public e0(d dVar) {
        this.f15815g = dVar;
    }

    public void a(long j8) {
        this.f15817i = j8;
        if (this.f15816h) {
            this.f15818j = this.f15815g.a();
        }
    }

    @Override // p2.t
    public void b(t2 t2Var) {
        if (this.f15816h) {
            a(m());
        }
        this.f15819k = t2Var;
    }

    public void c() {
        if (this.f15816h) {
            return;
        }
        this.f15818j = this.f15815g.a();
        this.f15816h = true;
    }

    public void d() {
        if (this.f15816h) {
            a(m());
            this.f15816h = false;
        }
    }

    @Override // p2.t
    public t2 g() {
        return this.f15819k;
    }

    @Override // p2.t
    public long m() {
        long j8 = this.f15817i;
        if (!this.f15816h) {
            return j8;
        }
        long jA = this.f15815g.a() - this.f15818j;
        t2 t2Var = this.f15819k;
        return j8 + (t2Var.f17662g == 1.0f ? m0.B0(jA) : t2Var.b(jA));
    }
}
