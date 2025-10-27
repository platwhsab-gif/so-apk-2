package k1;

import a1.a;
import java.io.IOException;
import p2.m0;

/* loaded from: classes.dex */
final class x extends a1.a {

    private static final class b implements a.f {

        /* renamed from: a, reason: collision with root package name */
        private final p2.i0 f13919a;

        /* renamed from: b, reason: collision with root package name */
        private final p2.a0 f13920b;

        private b(p2.i0 i0Var) {
            this.f13919a = i0Var;
            this.f13920b = new p2.a0();
        }

        private a.e c(p2.a0 a0Var, long j8, long j9) {
            int iE = -1;
            long j10 = -9223372036854775807L;
            int iE2 = -1;
            while (a0Var.a() >= 4) {
                if (x.k(a0Var.d(), a0Var.e()) != 442) {
                    a0Var.P(1);
                } else {
                    a0Var.P(4);
                    long jL = y.l(a0Var);
                    if (jL != -9223372036854775807L) {
                        long jB = this.f13919a.b(jL);
                        if (jB > j8) {
                            return j10 == -9223372036854775807L ? a.e.d(jB, j9) : a.e.e(j9 + iE2);
                        }
                        if (100000 + jB > j8) {
                            return a.e.e(j9 + a0Var.e());
                        }
                        iE2 = a0Var.e();
                        j10 = jB;
                    }
                    d(a0Var);
                    iE = a0Var.e();
                }
            }
            return j10 != -9223372036854775807L ? a.e.f(j10, j9 + iE) : a.e.f92d;
        }

        private static void d(p2.a0 a0Var) {
            int iK;
            int iF = a0Var.f();
            if (a0Var.a() < 10) {
                a0Var.O(iF);
                return;
            }
            a0Var.P(9);
            int iC = a0Var.C() & 7;
            if (a0Var.a() < iC) {
                a0Var.O(iF);
                return;
            }
            a0Var.P(iC);
            if (a0Var.a() < 4) {
                a0Var.O(iF);
                return;
            }
            if (x.k(a0Var.d(), a0Var.e()) == 443) {
                a0Var.P(4);
                int I = a0Var.I();
                if (a0Var.a() < I) {
                    a0Var.O(iF);
                    return;
                }
                a0Var.P(I);
            }
            while (a0Var.a() >= 4 && (iK = x.k(a0Var.d(), a0Var.e())) != 442 && iK != 441 && (iK >>> 8) == 1) {
                a0Var.P(4);
                if (a0Var.a() < 2) {
                    a0Var.O(iF);
                    return;
                }
                a0Var.O(Math.min(a0Var.f(), a0Var.e() + a0Var.I()));
            }
        }

        @Override // a1.a.f
        public a.e a(a1.m mVar, long j8) throws IOException {
            long position = mVar.getPosition();
            int iMin = (int) Math.min(20000L, mVar.a() - position);
            this.f13920b.K(iMin);
            mVar.n(this.f13920b.d(), 0, iMin);
            return c(this.f13920b, j8, position);
        }

        @Override // a1.a.f
        public void b() {
            this.f13920b.L(m0.f15864f);
        }
    }

    public x(p2.i0 i0Var, long j8, long j9) {
        super(new a.b(), new b(i0Var), j8, 0L, j8 + 1, 0L, j9, 188L, 1000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int k(byte[] bArr, int i8) {
        return (bArr[i8 + 3] & 255) | ((bArr[i8] & 255) << 24) | ((bArr[i8 + 1] & 255) << 16) | ((bArr[i8 + 2] & 255) << 8);
    }
}
