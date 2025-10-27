package a1;

import a1.b0;
import java.io.IOException;
import p2.m0;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    protected final C0003a f73a;

    /* renamed from: b, reason: collision with root package name */
    protected final f f74b;

    /* renamed from: c, reason: collision with root package name */
    protected c f75c;

    /* renamed from: d, reason: collision with root package name */
    private final int f76d;

    /* renamed from: a1.a$a, reason: collision with other inner class name */
    public static class C0003a implements b0 {

        /* renamed from: a, reason: collision with root package name */
        private final d f77a;

        /* renamed from: b, reason: collision with root package name */
        private final long f78b;

        /* renamed from: c, reason: collision with root package name */
        private final long f79c;

        /* renamed from: d, reason: collision with root package name */
        private final long f80d;

        /* renamed from: e, reason: collision with root package name */
        private final long f81e;

        /* renamed from: f, reason: collision with root package name */
        private final long f82f;

        /* renamed from: g, reason: collision with root package name */
        private final long f83g;

        public C0003a(d dVar, long j8, long j9, long j10, long j11, long j12, long j13) {
            this.f77a = dVar;
            this.f78b = j8;
            this.f79c = j9;
            this.f80d = j10;
            this.f81e = j11;
            this.f82f = j12;
            this.f83g = j13;
        }

        @Override // a1.b0
        public boolean g() {
            return true;
        }

        @Override // a1.b0
        public b0.a i(long j8) {
            return new b0.a(new c0(j8, c.h(this.f77a.a(j8), this.f79c, this.f80d, this.f81e, this.f82f, this.f83g)));
        }

        @Override // a1.b0
        public long j() {
            return this.f78b;
        }

        public long k(long j8) {
            return this.f77a.a(j8);
        }
    }

    public static final class b implements d {
        @Override // a1.a.d
        public long a(long j8) {
            return j8;
        }
    }

    protected static class c {

        /* renamed from: a, reason: collision with root package name */
        private final long f84a;

        /* renamed from: b, reason: collision with root package name */
        private final long f85b;

        /* renamed from: c, reason: collision with root package name */
        private final long f86c;

        /* renamed from: d, reason: collision with root package name */
        private long f87d;

        /* renamed from: e, reason: collision with root package name */
        private long f88e;

        /* renamed from: f, reason: collision with root package name */
        private long f89f;

        /* renamed from: g, reason: collision with root package name */
        private long f90g;

        /* renamed from: h, reason: collision with root package name */
        private long f91h;

        protected c(long j8, long j9, long j10, long j11, long j12, long j13, long j14) {
            this.f84a = j8;
            this.f85b = j9;
            this.f87d = j10;
            this.f88e = j11;
            this.f89f = j12;
            this.f90g = j13;
            this.f86c = j14;
            this.f91h = h(j9, j10, j11, j12, j13, j14);
        }

        protected static long h(long j8, long j9, long j10, long j11, long j12, long j13) {
            if (j11 + 1 >= j12 || j9 + 1 >= j10) {
                return j11;
            }
            long j14 = (long) ((j8 - j9) * ((j12 - j11) / (j10 - j9)));
            return m0.r(((j14 + j11) - j13) - (j14 / 20), j11, j12 - 1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long i() {
            return this.f90g;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long j() {
            return this.f89f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long k() {
            return this.f91h;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long l() {
            return this.f84a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long m() {
            return this.f85b;
        }

        private void n() {
            this.f91h = h(this.f85b, this.f87d, this.f88e, this.f89f, this.f90g, this.f86c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void o(long j8, long j9) {
            this.f88e = j8;
            this.f90g = j9;
            n();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void p(long j8, long j9) {
            this.f87d = j8;
            this.f89f = j9;
            n();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public interface d {
        long a(long j8);
    }

    public static final class e {

        /* renamed from: d, reason: collision with root package name */
        public static final e f92d = new e(-3, -9223372036854775807L, -1);

        /* renamed from: a, reason: collision with root package name */
        private final int f93a;

        /* renamed from: b, reason: collision with root package name */
        private final long f94b;

        /* renamed from: c, reason: collision with root package name */
        private final long f95c;

        private e(int i8, long j8, long j9) {
            this.f93a = i8;
            this.f94b = j8;
            this.f95c = j9;
        }

        public static e d(long j8, long j9) {
            return new e(-1, j8, j9);
        }

        public static e e(long j8) {
            return new e(0, -9223372036854775807L, j8);
        }

        public static e f(long j8, long j9) {
            return new e(-2, j8, j9);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public interface f {
        e a(m mVar, long j8) throws IOException;

        void b();
    }

    protected a(d dVar, f fVar, long j8, long j9, long j10, long j11, long j12, long j13, int i8) {
        this.f74b = fVar;
        this.f76d = i8;
        this.f73a = new C0003a(dVar, j8, j9, j10, j11, j12, j13);
    }

    protected c a(long j8) {
        return new c(j8, this.f73a.k(j8), this.f73a.f79c, this.f73a.f80d, this.f73a.f81e, this.f73a.f82f, this.f73a.f83g);
    }

    public final b0 b() {
        return this.f73a;
    }

    public int c(m mVar, a0 a0Var) throws IOException {
        while (true) {
            c cVar = (c) p2.a.h(this.f75c);
            long j8 = cVar.j();
            long jI = cVar.i();
            long jK = cVar.k();
            if (jI - j8 <= this.f76d) {
                e(false, j8);
                return g(mVar, j8, a0Var);
            }
            if (!i(mVar, jK)) {
                return g(mVar, jK, a0Var);
            }
            mVar.k();
            e eVarA = this.f74b.a(mVar, cVar.m());
            int i8 = eVarA.f93a;
            if (i8 == -3) {
                e(false, jK);
                return g(mVar, jK, a0Var);
            }
            if (i8 == -2) {
                cVar.p(eVarA.f94b, eVarA.f95c);
            } else {
                if (i8 != -1) {
                    if (i8 != 0) {
                        throw new IllegalStateException("Invalid case");
                    }
                    i(mVar, eVarA.f95c);
                    e(true, eVarA.f95c);
                    return g(mVar, eVarA.f95c, a0Var);
                }
                cVar.o(eVarA.f94b, eVarA.f95c);
            }
        }
    }

    public final boolean d() {
        return this.f75c != null;
    }

    protected final void e(boolean z8, long j8) {
        this.f75c = null;
        this.f74b.b();
        f(z8, j8);
    }

    protected void f(boolean z8, long j8) {
    }

    protected final int g(m mVar, long j8, a0 a0Var) {
        if (j8 == mVar.getPosition()) {
            return 0;
        }
        a0Var.f96a = j8;
        return 1;
    }

    public final void h(long j8) {
        c cVar = this.f75c;
        if (cVar == null || cVar.l() != j8) {
            this.f75c = a(j8);
        }
    }

    protected final boolean i(m mVar, long j8) throws IOException {
        long position = j8 - mVar.getPosition();
        if (position < 0 || position > 262144) {
            return false;
        }
        mVar.l((int) position);
        return true;
    }
}
