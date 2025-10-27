package j1;

import a1.a0;
import a1.b0;
import a1.e0;
import a1.m;
import a1.n;
import java.io.IOException;
import p2.m0;
import v0.r1;

/* loaded from: classes.dex */
abstract class i {

    /* renamed from: b, reason: collision with root package name */
    private e0 f13457b;

    /* renamed from: c, reason: collision with root package name */
    private n f13458c;

    /* renamed from: d, reason: collision with root package name */
    private g f13459d;

    /* renamed from: e, reason: collision with root package name */
    private long f13460e;

    /* renamed from: f, reason: collision with root package name */
    private long f13461f;

    /* renamed from: g, reason: collision with root package name */
    private long f13462g;

    /* renamed from: h, reason: collision with root package name */
    private int f13463h;

    /* renamed from: i, reason: collision with root package name */
    private int f13464i;

    /* renamed from: k, reason: collision with root package name */
    private long f13466k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f13467l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f13468m;

    /* renamed from: a, reason: collision with root package name */
    private final e f13456a = new e();

    /* renamed from: j, reason: collision with root package name */
    private b f13465j = new b();

    static class b {

        /* renamed from: a, reason: collision with root package name */
        r1 f13469a;

        /* renamed from: b, reason: collision with root package name */
        g f13470b;

        b() {
        }
    }

    private static final class c implements g {
        private c() {
        }

        @Override // j1.g
        public b0 a() {
            return new b0.b(-9223372036854775807L);
        }

        @Override // j1.g
        public long b(m mVar) {
            return -1L;
        }

        @Override // j1.g
        public void c(long j8) {
        }
    }

    private void a() {
        p2.a.h(this.f13457b);
        m0.j(this.f13458c);
    }

    private boolean h(m mVar) throws IOException {
        while (this.f13456a.d(mVar)) {
            this.f13466k = mVar.getPosition() - this.f13461f;
            if (!i(this.f13456a.c(), this.f13461f, this.f13465j)) {
                return true;
            }
            this.f13461f = mVar.getPosition();
        }
        this.f13463h = 3;
        return false;
    }

    private int j(m mVar) throws IOException {
        if (!h(mVar)) {
            return -1;
        }
        r1 r1Var = this.f13465j.f13469a;
        this.f13464i = r1Var.F;
        if (!this.f13468m) {
            this.f13457b.b(r1Var);
            this.f13468m = true;
        }
        g cVar = this.f13465j.f13470b;
        if (cVar != null) {
            this.f13459d = cVar;
        } else if (mVar.a() == -1) {
            cVar = new c();
            this.f13459d = cVar;
        } else {
            f fVarB = this.f13456a.b();
            this.f13459d = new j1.a(this, this.f13461f, mVar.a(), fVarB.f13449h + fVarB.f13450i, fVarB.f13444c, (fVarB.f13443b & 4) != 0);
        }
        this.f13463h = 2;
        this.f13456a.f();
        return 0;
    }

    private int k(m mVar, a0 a0Var) throws IOException {
        long jB = this.f13459d.b(mVar);
        if (jB >= 0) {
            a0Var.f96a = jB;
            return 1;
        }
        if (jB < -1) {
            e(-(jB + 2));
        }
        if (!this.f13467l) {
            this.f13458c.j((b0) p2.a.h(this.f13459d.a()));
            this.f13467l = true;
        }
        if (this.f13466k <= 0 && !this.f13456a.d(mVar)) {
            this.f13463h = 3;
            return -1;
        }
        this.f13466k = 0L;
        p2.a0 a0VarC = this.f13456a.c();
        long jF = f(a0VarC);
        if (jF >= 0) {
            long j8 = this.f13462g;
            if (j8 + jF >= this.f13460e) {
                long jB2 = b(j8);
                this.f13457b.d(a0VarC, a0VarC.f());
                this.f13457b.f(jB2, 1, a0VarC.f(), 0, null);
                this.f13460e = -1L;
            }
        }
        this.f13462g += jF;
        return 0;
    }

    protected long b(long j8) {
        return (j8 * 1000000) / this.f13464i;
    }

    protected long c(long j8) {
        return (this.f13464i * j8) / 1000000;
    }

    void d(n nVar, e0 e0Var) {
        this.f13458c = nVar;
        this.f13457b = e0Var;
        l(true);
    }

    protected void e(long j8) {
        this.f13462g = j8;
    }

    protected abstract long f(p2.a0 a0Var);

    final int g(m mVar, a0 a0Var) throws IOException {
        a();
        int i8 = this.f13463h;
        if (i8 == 0) {
            return j(mVar);
        }
        if (i8 == 1) {
            mVar.l((int) this.f13461f);
            this.f13463h = 2;
            return 0;
        }
        if (i8 == 2) {
            m0.j(this.f13459d);
            return k(mVar, a0Var);
        }
        if (i8 == 3) {
            return -1;
        }
        throw new IllegalStateException();
    }

    protected abstract boolean i(p2.a0 a0Var, long j8, b bVar) throws IOException;

    protected void l(boolean z8) {
        int i8;
        if (z8) {
            this.f13465j = new b();
            this.f13461f = 0L;
            i8 = 0;
        } else {
            i8 = 1;
        }
        this.f13463h = i8;
        this.f13460e = -1L;
        this.f13462g = 0L;
    }

    final void m(long j8, long j9) {
        this.f13456a.e();
        if (j8 == 0) {
            l(!this.f13467l);
        } else if (this.f13463h != 0) {
            this.f13460e = c(j9);
            ((g) m0.j(this.f13459d)).c(this.f13460e);
            this.f13463h = 2;
        }
    }
}
