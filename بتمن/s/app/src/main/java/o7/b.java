package o7;

import java.io.IOException;
import java.net.ProtocolException;
import okhttp3.b0;
import okhttp3.c0;
import okhttp3.t;
import okhttp3.z;
import v7.l;
import v7.r;

/* loaded from: classes.dex */
public final class b implements t {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f15417a;

    static final class a extends v7.g {

        /* renamed from: h, reason: collision with root package name */
        long f15418h;

        a(r rVar) {
            super(rVar);
        }

        @Override // v7.g, v7.r
        public void B(v7.c cVar, long j8) throws IOException {
            super.B(cVar, j8);
            this.f15418h += j8;
        }
    }

    public b(boolean z8) {
        this.f15417a = z8;
    }

    @Override // okhttp3.t
    public b0 a(t.a aVar) throws IOException {
        b0.a aVarU;
        c0 c0VarC;
        g gVar = (g) aVar;
        c cVarI = gVar.i();
        n7.g gVarK = gVar.k();
        n7.c cVar = (n7.c) gVar.e();
        z zVarA = gVar.a();
        long jCurrentTimeMillis = System.currentTimeMillis();
        gVar.h().o(gVar.g());
        cVarI.b(zVarA);
        gVar.h().n(gVar.g(), zVarA);
        b0.a aVarD = null;
        if (f.b(zVarA.f()) && zVarA.a() != null) {
            if ("100-continue".equalsIgnoreCase(zVarA.c("Expect"))) {
                cVarI.e();
                gVar.h().s(gVar.g());
                aVarD = cVarI.d(true);
            }
            if (aVarD == null) {
                gVar.h().m(gVar.g());
                a aVar2 = new a(cVarI.f(zVarA, zVarA.a().a()));
                v7.d dVarA = l.a(aVar2);
                zVarA.a().f(dVarA);
                dVarA.close();
                gVar.h().l(gVar.g(), aVar2.f15418h);
            } else if (!cVar.o()) {
                gVarK.j();
            }
        }
        cVarI.a();
        if (aVarD == null) {
            gVar.h().s(gVar.g());
            aVarD = cVarI.d(false);
        }
        b0 b0VarC = aVarD.p(zVarA).h(gVarK.d().l()).q(jCurrentTimeMillis).o(System.currentTimeMillis()).c();
        int iE = b0VarC.e();
        if (iE == 100) {
            b0VarC = cVarI.d(false).p(zVarA).h(gVarK.d().l()).q(jCurrentTimeMillis).o(System.currentTimeMillis()).c();
            iE = b0VarC.e();
        }
        gVar.h().r(gVar.g(), b0VarC);
        if (this.f15417a && iE == 101) {
            aVarU = b0VarC.u();
            c0VarC = l7.c.f14407c;
        } else {
            aVarU = b0VarC.u();
            c0VarC = cVarI.c(b0VarC);
        }
        b0 b0VarC2 = aVarU.b(c0VarC).c();
        if ("close".equalsIgnoreCase(b0VarC2.F().c("Connection")) || "close".equalsIgnoreCase(b0VarC2.h("Connection"))) {
            gVarK.j();
        }
        if ((iE != 204 && iE != 205) || b0VarC2.a().f() <= 0) {
            return b0VarC2;
        }
        throw new ProtocolException("HTTP " + iE + " had non-zero Content-Length: " + b0VarC2.a().f());
    }
}
