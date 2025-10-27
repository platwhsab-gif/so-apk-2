package k1;

import java.io.IOException;
import p2.m0;

/* loaded from: classes.dex */
final class y {

    /* renamed from: c, reason: collision with root package name */
    private boolean f13923c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f13924d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f13925e;

    /* renamed from: a, reason: collision with root package name */
    private final p2.i0 f13921a = new p2.i0(0);

    /* renamed from: f, reason: collision with root package name */
    private long f13926f = -9223372036854775807L;

    /* renamed from: g, reason: collision with root package name */
    private long f13927g = -9223372036854775807L;

    /* renamed from: h, reason: collision with root package name */
    private long f13928h = -9223372036854775807L;

    /* renamed from: b, reason: collision with root package name */
    private final p2.a0 f13922b = new p2.a0();

    y() {
    }

    private static boolean a(byte[] bArr) {
        return (bArr[0] & 196) == 68 && (bArr[2] & 4) == 4 && (bArr[4] & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3;
    }

    private int b(a1.m mVar) {
        this.f13922b.L(m0.f15864f);
        this.f13923c = true;
        mVar.k();
        return 0;
    }

    private int f(byte[] bArr, int i8) {
        return (bArr[i8 + 3] & 255) | ((bArr[i8] & 255) << 24) | ((bArr[i8 + 1] & 255) << 16) | ((bArr[i8 + 2] & 255) << 8);
    }

    private int h(a1.m mVar, a1.a0 a0Var) throws IOException {
        int iMin = (int) Math.min(20000L, mVar.a());
        long j8 = 0;
        if (mVar.getPosition() != j8) {
            a0Var.f96a = j8;
            return 1;
        }
        this.f13922b.K(iMin);
        mVar.k();
        mVar.n(this.f13922b.d(), 0, iMin);
        this.f13926f = i(this.f13922b);
        this.f13924d = true;
        return 0;
    }

    private long i(p2.a0 a0Var) {
        int iF = a0Var.f();
        for (int iE = a0Var.e(); iE < iF - 3; iE++) {
            if (f(a0Var.d(), iE) == 442) {
                a0Var.O(iE + 4);
                long jL = l(a0Var);
                if (jL != -9223372036854775807L) {
                    return jL;
                }
            }
        }
        return -9223372036854775807L;
    }

    private int j(a1.m mVar, a1.a0 a0Var) throws IOException {
        long jA = mVar.a();
        int iMin = (int) Math.min(20000L, jA);
        long j8 = jA - iMin;
        if (mVar.getPosition() != j8) {
            a0Var.f96a = j8;
            return 1;
        }
        this.f13922b.K(iMin);
        mVar.k();
        mVar.n(this.f13922b.d(), 0, iMin);
        this.f13927g = k(this.f13922b);
        this.f13925e = true;
        return 0;
    }

    private long k(p2.a0 a0Var) {
        int iE = a0Var.e();
        for (int iF = a0Var.f() - 4; iF >= iE; iF--) {
            if (f(a0Var.d(), iF) == 442) {
                a0Var.O(iF + 4);
                long jL = l(a0Var);
                if (jL != -9223372036854775807L) {
                    return jL;
                }
            }
        }
        return -9223372036854775807L;
    }

    public static long l(p2.a0 a0Var) {
        int iE = a0Var.e();
        if (a0Var.a() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        a0Var.j(bArr, 0, 9);
        a0Var.O(iE);
        if (a(bArr)) {
            return m(bArr);
        }
        return -9223372036854775807L;
    }

    private static long m(byte[] bArr) {
        return (((bArr[0] & 56) >> 3) << 30) | ((bArr[0] & 3) << 28) | ((bArr[1] & 255) << 20) | (((bArr[2] & 248) >> 3) << 15) | ((bArr[2] & 3) << 13) | ((bArr[3] & 255) << 5) | ((bArr[4] & 248) >> 3);
    }

    public long c() {
        return this.f13928h;
    }

    public p2.i0 d() {
        return this.f13921a;
    }

    public boolean e() {
        return this.f13923c;
    }

    public int g(a1.m mVar, a1.a0 a0Var) throws IOException {
        if (!this.f13925e) {
            return j(mVar, a0Var);
        }
        if (this.f13927g == -9223372036854775807L) {
            return b(mVar);
        }
        if (!this.f13924d) {
            return h(mVar, a0Var);
        }
        long j8 = this.f13926f;
        if (j8 == -9223372036854775807L) {
            return b(mVar);
        }
        long jB = this.f13921a.b(this.f13927g) - this.f13921a.b(j8);
        this.f13928h = jB;
        if (jB < 0) {
            p2.r.i("PsDurationReader", "Invalid duration: " + this.f13928h + ". Using TIME_UNSET instead.");
            this.f13928h = -9223372036854775807L;
        }
        return b(mVar);
    }
}
