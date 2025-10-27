package k1;

import java.io.IOException;
import p2.m0;

/* loaded from: classes.dex */
final class f0 {

    /* renamed from: a, reason: collision with root package name */
    private final int f13630a;

    /* renamed from: d, reason: collision with root package name */
    private boolean f13633d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f13634e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f13635f;

    /* renamed from: b, reason: collision with root package name */
    private final p2.i0 f13631b = new p2.i0(0);

    /* renamed from: g, reason: collision with root package name */
    private long f13636g = -9223372036854775807L;

    /* renamed from: h, reason: collision with root package name */
    private long f13637h = -9223372036854775807L;

    /* renamed from: i, reason: collision with root package name */
    private long f13638i = -9223372036854775807L;

    /* renamed from: c, reason: collision with root package name */
    private final p2.a0 f13632c = new p2.a0();

    f0(int i8) {
        this.f13630a = i8;
    }

    private int a(a1.m mVar) {
        this.f13632c.L(m0.f15864f);
        this.f13633d = true;
        mVar.k();
        return 0;
    }

    private int f(a1.m mVar, a1.a0 a0Var, int i8) throws IOException {
        int iMin = (int) Math.min(this.f13630a, mVar.a());
        long j8 = 0;
        if (mVar.getPosition() != j8) {
            a0Var.f96a = j8;
            return 1;
        }
        this.f13632c.K(iMin);
        mVar.k();
        mVar.n(this.f13632c.d(), 0, iMin);
        this.f13636g = g(this.f13632c, i8);
        this.f13634e = true;
        return 0;
    }

    private long g(p2.a0 a0Var, int i8) {
        int iF = a0Var.f();
        for (int iE = a0Var.e(); iE < iF; iE++) {
            if (a0Var.d()[iE] == 71) {
                long jC = j0.c(a0Var, iE, i8);
                if (jC != -9223372036854775807L) {
                    return jC;
                }
            }
        }
        return -9223372036854775807L;
    }

    private int h(a1.m mVar, a1.a0 a0Var, int i8) throws IOException {
        long jA = mVar.a();
        int iMin = (int) Math.min(this.f13630a, jA);
        long j8 = jA - iMin;
        if (mVar.getPosition() != j8) {
            a0Var.f96a = j8;
            return 1;
        }
        this.f13632c.K(iMin);
        mVar.k();
        mVar.n(this.f13632c.d(), 0, iMin);
        this.f13637h = i(this.f13632c, i8);
        this.f13635f = true;
        return 0;
    }

    private long i(p2.a0 a0Var, int i8) {
        int iE = a0Var.e();
        int iF = a0Var.f();
        for (int i9 = iF - 188; i9 >= iE; i9--) {
            if (j0.b(a0Var.d(), iE, iF, i9)) {
                long jC = j0.c(a0Var, i9, i8);
                if (jC != -9223372036854775807L) {
                    return jC;
                }
            }
        }
        return -9223372036854775807L;
    }

    public long b() {
        return this.f13638i;
    }

    public p2.i0 c() {
        return this.f13631b;
    }

    public boolean d() {
        return this.f13633d;
    }

    public int e(a1.m mVar, a1.a0 a0Var, int i8) throws IOException {
        if (i8 <= 0) {
            return a(mVar);
        }
        if (!this.f13635f) {
            return h(mVar, a0Var, i8);
        }
        if (this.f13637h == -9223372036854775807L) {
            return a(mVar);
        }
        if (!this.f13634e) {
            return f(mVar, a0Var, i8);
        }
        long j8 = this.f13636g;
        if (j8 == -9223372036854775807L) {
            return a(mVar);
        }
        long jB = this.f13631b.b(this.f13637h) - this.f13631b.b(j8);
        this.f13638i = jB;
        if (jB < 0) {
            p2.r.i("TsDurationReader", "Invalid duration: " + this.f13638i + ". Using TIME_UNSET instead.");
            this.f13638i = -9223372036854775807L;
        }
        return a(mVar);
    }
}
