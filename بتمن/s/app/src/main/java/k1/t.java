package k1;

import k1.i0;
import v0.r1;
import x0.e0;

/* loaded from: classes.dex */
public final class t implements m {

    /* renamed from: a, reason: collision with root package name */
    private final p2.a0 f13887a;

    /* renamed from: b, reason: collision with root package name */
    private final e0.a f13888b;

    /* renamed from: c, reason: collision with root package name */
    private final String f13889c;

    /* renamed from: d, reason: collision with root package name */
    private a1.e0 f13890d;

    /* renamed from: e, reason: collision with root package name */
    private String f13891e;

    /* renamed from: f, reason: collision with root package name */
    private int f13892f;

    /* renamed from: g, reason: collision with root package name */
    private int f13893g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f13894h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f13895i;

    /* renamed from: j, reason: collision with root package name */
    private long f13896j;

    /* renamed from: k, reason: collision with root package name */
    private int f13897k;

    /* renamed from: l, reason: collision with root package name */
    private long f13898l;

    public t() {
        this(null);
    }

    public t(String str) {
        this.f13892f = 0;
        p2.a0 a0Var = new p2.a0(4);
        this.f13887a = a0Var;
        a0Var.d()[0] = -1;
        this.f13888b = new e0.a();
        this.f13898l = -9223372036854775807L;
        this.f13889c = str;
    }

    private void a(p2.a0 a0Var) {
        byte[] bArrD = a0Var.d();
        int iF = a0Var.f();
        for (int iE = a0Var.e(); iE < iF; iE++) {
            boolean z8 = (bArrD[iE] & 255) == 255;
            boolean z9 = this.f13895i && (bArrD[iE] & 224) == 224;
            this.f13895i = z8;
            if (z9) {
                a0Var.O(iE + 1);
                this.f13895i = false;
                this.f13887a.d()[1] = bArrD[iE];
                this.f13893g = 2;
                this.f13892f = 1;
                return;
            }
        }
        a0Var.O(iF);
    }

    private void g(p2.a0 a0Var) {
        int iMin = Math.min(a0Var.a(), this.f13897k - this.f13893g);
        this.f13890d.d(a0Var, iMin);
        int i8 = this.f13893g + iMin;
        this.f13893g = i8;
        int i9 = this.f13897k;
        if (i8 < i9) {
            return;
        }
        long j8 = this.f13898l;
        if (j8 != -9223372036854775807L) {
            this.f13890d.f(j8, 1, i9, 0, null);
            this.f13898l += this.f13896j;
        }
        this.f13893g = 0;
        this.f13892f = 0;
    }

    private void h(p2.a0 a0Var) {
        int iMin = Math.min(a0Var.a(), 4 - this.f13893g);
        a0Var.j(this.f13887a.d(), this.f13893g, iMin);
        int i8 = this.f13893g + iMin;
        this.f13893g = i8;
        if (i8 < 4) {
            return;
        }
        this.f13887a.O(0);
        if (!this.f13888b.a(this.f13887a.m())) {
            this.f13893g = 0;
            this.f13892f = 1;
            return;
        }
        this.f13897k = this.f13888b.f18465c;
        if (!this.f13894h) {
            this.f13896j = (r8.f18469g * 1000000) / r8.f18466d;
            this.f13890d.b(new r1.b().S(this.f13891e).e0(this.f13888b.f18464b).W(4096).H(this.f13888b.f18467e).f0(this.f13888b.f18466d).V(this.f13889c).E());
            this.f13894h = true;
        }
        this.f13887a.O(0);
        this.f13890d.d(this.f13887a, 4);
        this.f13892f = 2;
    }

    @Override // k1.m
    public void b() {
        this.f13892f = 0;
        this.f13893g = 0;
        this.f13895i = false;
        this.f13898l = -9223372036854775807L;
    }

    @Override // k1.m
    public void c(p2.a0 a0Var) {
        p2.a.h(this.f13890d);
        while (a0Var.a() > 0) {
            int i8 = this.f13892f;
            if (i8 == 0) {
                a(a0Var);
            } else if (i8 == 1) {
                h(a0Var);
            } else {
                if (i8 != 2) {
                    throw new IllegalStateException();
                }
                g(a0Var);
            }
        }
    }

    @Override // k1.m
    public void d() {
    }

    @Override // k1.m
    public void e(a1.n nVar, i0.d dVar) {
        dVar.a();
        this.f13891e = dVar.b();
        this.f13890d = nVar.d(dVar.c(), 1);
    }

    @Override // k1.m
    public void f(long j8, int i8) {
        if (j8 != -9223372036854775807L) {
            this.f13898l = j8;
        }
    }
}
