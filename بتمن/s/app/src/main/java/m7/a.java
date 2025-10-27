package m7;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import m7.c;
import o7.f;
import o7.h;
import okhttp3.b0;
import okhttp3.r;
import okhttp3.t;
import okhttp3.x;
import okhttp3.z;
import v7.e;
import v7.l;
import v7.r;
import v7.s;

/* loaded from: classes.dex */
public final class a implements t {

    /* renamed from: a, reason: collision with root package name */
    final d f14693a;

    /* renamed from: m7.a$a, reason: collision with other inner class name */
    class C0177a implements s {

        /* renamed from: g, reason: collision with root package name */
        boolean f14694g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ e f14695h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ b f14696i;

        /* renamed from: j, reason: collision with root package name */
        final /* synthetic */ v7.d f14697j;

        C0177a(e eVar, b bVar, v7.d dVar) {
            this.f14695h = eVar;
            this.f14696i = bVar;
            this.f14697j = dVar;
        }

        @Override // v7.s, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f14694g && !l7.c.o(this, 100, TimeUnit.MILLISECONDS)) {
                this.f14694g = true;
                this.f14696i.a();
            }
            this.f14695h.close();
        }

        @Override // v7.s
        public v7.t d() {
            return this.f14695h.d();
        }

        @Override // v7.s
        public long p(v7.c cVar, long j8) throws IOException {
            try {
                long jP = this.f14695h.p(cVar, j8);
                if (jP != -1) {
                    cVar.C(this.f14697j.c(), cVar.d0() - jP, jP);
                    this.f14697j.q();
                    return jP;
                }
                if (!this.f14694g) {
                    this.f14694g = true;
                    this.f14697j.close();
                }
                return -1L;
            } catch (IOException e8) {
                if (!this.f14694g) {
                    this.f14694g = true;
                    this.f14696i.a();
                }
                throw e8;
            }
        }
    }

    public a(d dVar) {
        this.f14693a = dVar;
    }

    private b0 b(b bVar, b0 b0Var) throws IOException {
        r rVarB;
        if (bVar == null || (rVarB = bVar.b()) == null) {
            return b0Var;
        }
        return b0Var.u().b(new h(b0Var.h("Content-Type"), b0Var.a().f(), l.b(new C0177a(b0Var.a().r(), bVar, l.a(rVarB))))).c();
    }

    private static okhttp3.r c(okhttp3.r rVar, okhttp3.r rVar2) {
        r.a aVar = new r.a();
        int iH = rVar.h();
        for (int i8 = 0; i8 < iH; i8++) {
            String strE = rVar.e(i8);
            String strI = rVar.i(i8);
            if ((!"Warning".equalsIgnoreCase(strE) || !strI.startsWith("1")) && (d(strE) || !e(strE) || rVar2.c(strE) == null)) {
                l7.a.f14403a.b(aVar, strE, strI);
            }
        }
        int iH2 = rVar2.h();
        for (int i9 = 0; i9 < iH2; i9++) {
            String strE2 = rVar2.e(i9);
            if (!d(strE2) && e(strE2)) {
                l7.a.f14403a.b(aVar, strE2, rVar2.i(i9));
            }
        }
        return aVar.e();
    }

    static boolean d(String str) {
        return "Content-Length".equalsIgnoreCase(str) || "Content-Encoding".equalsIgnoreCase(str) || "Content-Type".equalsIgnoreCase(str);
    }

    static boolean e(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }

    private static b0 f(b0 b0Var) {
        return (b0Var == null || b0Var.a() == null) ? b0Var : b0Var.u().b(null).c();
    }

    @Override // okhttp3.t
    public b0 a(t.a aVar) throws IOException {
        d dVar = this.f14693a;
        b0 b0VarD = dVar != null ? dVar.d(aVar.a()) : null;
        c cVarC = new c.a(System.currentTimeMillis(), aVar.a(), b0VarD).c();
        z zVar = cVarC.f14699a;
        b0 b0Var = cVarC.f14700b;
        d dVar2 = this.f14693a;
        if (dVar2 != null) {
            dVar2.f(cVarC);
        }
        if (b0VarD != null && b0Var == null) {
            l7.c.f(b0VarD.a());
        }
        if (zVar == null && b0Var == null) {
            return new b0.a().p(aVar.a()).n(x.HTTP_1_1).g(504).k("Unsatisfiable Request (only-if-cached)").b(l7.c.f14407c).q(-1L).o(System.currentTimeMillis()).c();
        }
        if (zVar == null) {
            return b0Var.u().d(f(b0Var)).c();
        }
        try {
            b0 b0VarD2 = aVar.d(zVar);
            if (b0VarD2 == null && b0VarD != null) {
            }
            if (b0Var != null) {
                if (b0VarD2.e() == 304) {
                    b0 b0VarC = b0Var.u().j(c(b0Var.o(), b0VarD2.o())).q(b0VarD2.K()).o(b0VarD2.C()).d(f(b0Var)).l(f(b0VarD2)).c();
                    b0VarD2.a().close();
                    this.f14693a.a();
                    this.f14693a.e(b0Var, b0VarC);
                    return b0VarC;
                }
                l7.c.f(b0Var.a());
            }
            b0 b0VarC2 = b0VarD2.u().d(f(b0Var)).l(f(b0VarD2)).c();
            if (this.f14693a != null) {
                if (o7.e.c(b0VarC2) && c.a(b0VarC2, zVar)) {
                    return b(this.f14693a.c(b0VarC2), b0VarC2);
                }
                if (f.a(zVar.f())) {
                    try {
                        this.f14693a.b(zVar);
                    } catch (IOException unused) {
                    }
                }
            }
            return b0VarC2;
        } finally {
            if (b0VarD != null) {
                l7.c.f(b0VarD.a());
            }
        }
    }
}
