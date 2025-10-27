package k1;

import a1.a;
import java.io.IOException;
import p2.m0;

/* loaded from: classes.dex */
final class e0 extends a1.a {

    private static final class a implements a.f {

        /* renamed from: a, reason: collision with root package name */
        private final p2.i0 f13613a;

        /* renamed from: b, reason: collision with root package name */
        private final p2.a0 f13614b = new p2.a0();

        /* renamed from: c, reason: collision with root package name */
        private final int f13615c;

        /* renamed from: d, reason: collision with root package name */
        private final int f13616d;

        public a(int i8, p2.i0 i0Var, int i9) {
            this.f13615c = i8;
            this.f13613a = i0Var;
            this.f13616d = i9;
        }

        private a.e c(p2.a0 a0Var, long j8, long j9) {
            int iA;
            int iA2;
            int iF = a0Var.f();
            long j10 = -1;
            long j11 = -1;
            long j12 = -9223372036854775807L;
            while (a0Var.a() >= 188 && (iA2 = (iA = j0.a(a0Var.d(), a0Var.e(), iF)) + 188) <= iF) {
                long jC = j0.c(a0Var, iA, this.f13615c);
                if (jC != -9223372036854775807L) {
                    long jB = this.f13613a.b(jC);
                    if (jB > j8) {
                        return j12 == -9223372036854775807L ? a.e.d(jB, j9) : a.e.e(j9 + j11);
                    }
                    if (100000 + jB > j8) {
                        return a.e.e(j9 + iA);
                    }
                    j11 = iA;
                    j12 = jB;
                }
                a0Var.O(iA2);
                j10 = iA2;
            }
            return j12 != -9223372036854775807L ? a.e.f(j12, j9 + j10) : a.e.f92d;
        }

        @Override // a1.a.f
        public a.e a(a1.m mVar, long j8) throws IOException {
            long position = mVar.getPosition();
            int iMin = (int) Math.min(this.f13616d, mVar.a() - position);
            this.f13614b.K(iMin);
            mVar.n(this.f13614b.d(), 0, iMin);
            return c(this.f13614b, j8, position);
        }

        @Override // a1.a.f
        public void b() {
            this.f13614b.L(m0.f15864f);
        }
    }

    public e0(p2.i0 i0Var, long j8, long j9, int i8, int i9) {
        super(new a.b(), new a(i8, i0Var, i9), j8, 0L, j8 + 1, 0L, j9, 188L, 940);
    }
}
