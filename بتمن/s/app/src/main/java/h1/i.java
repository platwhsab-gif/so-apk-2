package h1;

import a1.b0;
import a1.c0;
import p2.a0;
import p2.m0;
import p2.r;
import x0.e0;

/* loaded from: classes.dex */
final class i implements g {

    /* renamed from: a, reason: collision with root package name */
    private final long f11949a;

    /* renamed from: b, reason: collision with root package name */
    private final int f11950b;

    /* renamed from: c, reason: collision with root package name */
    private final long f11951c;

    /* renamed from: d, reason: collision with root package name */
    private final long f11952d;

    /* renamed from: e, reason: collision with root package name */
    private final long f11953e;

    /* renamed from: f, reason: collision with root package name */
    private final long[] f11954f;

    private i(long j8, int i8, long j9) {
        this(j8, i8, j9, -1L, null);
    }

    private i(long j8, int i8, long j9, long j10, long[] jArr) {
        this.f11949a = j8;
        this.f11950b = i8;
        this.f11951c = j9;
        this.f11954f = jArr;
        this.f11952d = j10;
        this.f11953e = j10 != -1 ? j8 + j10 : -1L;
    }

    public static i a(long j8, long j9, e0.a aVar, a0 a0Var) {
        int iG;
        int i8 = aVar.f18469g;
        int i9 = aVar.f18466d;
        int iM = a0Var.m();
        if ((iM & 1) != 1 || (iG = a0Var.G()) == 0) {
            return null;
        }
        long jN0 = m0.N0(iG, i8 * 1000000, i9);
        if ((iM & 6) != 6) {
            return new i(j9, aVar.f18465c, jN0);
        }
        long jE = a0Var.E();
        long[] jArr = new long[100];
        for (int i10 = 0; i10 < 100; i10++) {
            jArr[i10] = a0Var.C();
        }
        if (j8 != -1) {
            long j10 = j9 + jE;
            if (j8 != j10) {
                r.i("XingSeeker", "XING data size mismatch: " + j8 + ", " + j10);
            }
        }
        return new i(j9, aVar.f18465c, jN0, jE, jArr);
    }

    private long c(int i8) {
        return (this.f11951c * i8) / 100;
    }

    @Override // h1.g
    public long b(long j8) {
        double d8;
        long j9 = j8 - this.f11949a;
        if (!g() || j9 <= this.f11950b) {
            return 0L;
        }
        long[] jArr = (long[]) p2.a.h(this.f11954f);
        double d9 = j9;
        Double.isNaN(d9);
        double d10 = this.f11952d;
        Double.isNaN(d10);
        double d11 = (d9 * 256.0d) / d10;
        int i8 = m0.i(jArr, (long) d11, true, true);
        long jC = c(i8);
        long j10 = jArr[i8];
        int i9 = i8 + 1;
        long jC2 = c(i9);
        long j11 = i8 == 99 ? 256L : jArr[i9];
        if (j10 == j11) {
            d8 = 0.0d;
        } else {
            double d12 = j10;
            Double.isNaN(d12);
            double d13 = j11 - j10;
            Double.isNaN(d13);
            d8 = (d11 - d12) / d13;
        }
        double d14 = jC2 - jC;
        Double.isNaN(d14);
        return jC + Math.round(d8 * d14);
    }

    @Override // h1.g
    public long e() {
        return this.f11953e;
    }

    @Override // a1.b0
    public boolean g() {
        return this.f11954f != null;
    }

    @Override // a1.b0
    public b0.a i(long j8) {
        if (!g()) {
            return new b0.a(new c0(0L, this.f11949a + this.f11950b));
        }
        long jR = m0.r(j8, 0L, this.f11951c);
        double d8 = jR;
        Double.isNaN(d8);
        double d9 = this.f11951c;
        Double.isNaN(d9);
        double d10 = (d8 * 100.0d) / d9;
        double d11 = 0.0d;
        if (d10 > 0.0d) {
            if (d10 >= 100.0d) {
                d11 = 256.0d;
            } else {
                int i8 = (int) d10;
                double d12 = ((long[]) p2.a.h(this.f11954f))[i8];
                double d13 = i8 == 99 ? 256.0d : r3[i8 + 1];
                double d14 = i8;
                Double.isNaN(d14);
                Double.isNaN(d12);
                Double.isNaN(d12);
                d11 = d12 + ((d10 - d14) * (d13 - d12));
            }
        }
        double d15 = this.f11952d;
        Double.isNaN(d15);
        return new b0.a(new c0(jR, this.f11949a + m0.r(Math.round((d11 / 256.0d) * d15), this.f11950b, this.f11952d - 1)));
    }

    @Override // a1.b0
    public long j() {
        return this.f11951c;
    }
}
