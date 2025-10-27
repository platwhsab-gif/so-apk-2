package h1;

import a1.b0;
import a1.c0;
import p2.a0;
import p2.m0;
import p2.r;
import x0.e0;

/* loaded from: classes.dex */
final class h implements g {

    /* renamed from: a, reason: collision with root package name */
    private final long[] f11945a;

    /* renamed from: b, reason: collision with root package name */
    private final long[] f11946b;

    /* renamed from: c, reason: collision with root package name */
    private final long f11947c;

    /* renamed from: d, reason: collision with root package name */
    private final long f11948d;

    private h(long[] jArr, long[] jArr2, long j8, long j9) {
        this.f11945a = jArr;
        this.f11946b = jArr2;
        this.f11947c = j8;
        this.f11948d = j9;
    }

    public static h a(long j8, long j9, e0.a aVar, a0 a0Var) {
        int iC;
        a0Var.P(10);
        int iM = a0Var.m();
        if (iM <= 0) {
            return null;
        }
        int i8 = aVar.f18466d;
        long jN0 = m0.N0(iM, 1000000 * (i8 >= 32000 ? 1152 : 576), i8);
        int I = a0Var.I();
        int I2 = a0Var.I();
        int I3 = a0Var.I();
        a0Var.P(2);
        long j10 = j9 + aVar.f18465c;
        long[] jArr = new long[I];
        long[] jArr2 = new long[I];
        int i9 = 0;
        long j11 = j9;
        while (i9 < I) {
            int i10 = I2;
            long j12 = j10;
            jArr[i9] = (i9 * jN0) / I;
            jArr2[i9] = Math.max(j11, j12);
            if (I3 == 1) {
                iC = a0Var.C();
            } else if (I3 == 2) {
                iC = a0Var.I();
            } else if (I3 == 3) {
                iC = a0Var.F();
            } else {
                if (I3 != 4) {
                    return null;
                }
                iC = a0Var.G();
            }
            j11 += iC * i10;
            i9++;
            jArr = jArr;
            I2 = i10;
            j10 = j12;
        }
        long[] jArr3 = jArr;
        if (j8 != -1 && j8 != j11) {
            r.i("VbriSeeker", "VBRI data size mismatch: " + j8 + ", " + j11);
        }
        return new h(jArr3, jArr2, jN0, j11);
    }

    @Override // h1.g
    public long b(long j8) {
        return this.f11945a[m0.i(this.f11946b, j8, true, true)];
    }

    @Override // h1.g
    public long e() {
        return this.f11948d;
    }

    @Override // a1.b0
    public boolean g() {
        return true;
    }

    @Override // a1.b0
    public b0.a i(long j8) {
        int i8 = m0.i(this.f11945a, j8, true, true);
        c0 c0Var = new c0(this.f11945a[i8], this.f11946b[i8]);
        if (c0Var.f102a >= j8 || i8 == this.f11945a.length - 1) {
            return new b0.a(c0Var);
        }
        int i9 = i8 + 1;
        return new b0.a(c0Var, new c0(this.f11945a[i9], this.f11946b[i9]));
    }

    @Override // a1.b0
    public long j() {
        return this.f11947c;
    }
}
