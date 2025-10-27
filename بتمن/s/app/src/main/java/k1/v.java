package k1;

import k1.i0;
import p2.m0;
import v0.r1;

/* loaded from: classes.dex */
public final class v implements b0 {

    /* renamed from: a, reason: collision with root package name */
    private r1 f13904a;

    /* renamed from: b, reason: collision with root package name */
    private p2.i0 f13905b;

    /* renamed from: c, reason: collision with root package name */
    private a1.e0 f13906c;

    public v(String str) {
        this.f13904a = new r1.b().e0(str).E();
    }

    private void b() {
        p2.a.h(this.f13905b);
        m0.j(this.f13906c);
    }

    @Override // k1.b0
    public void a(p2.i0 i0Var, a1.n nVar, i0.d dVar) {
        this.f13905b = i0Var;
        dVar.a();
        a1.e0 e0VarD = nVar.d(dVar.c(), 5);
        this.f13906c = e0VarD;
        e0VarD.b(this.f13904a);
    }

    @Override // k1.b0
    public void c(p2.a0 a0Var) {
        b();
        long jD = this.f13905b.d();
        long jE = this.f13905b.e();
        if (jD == -9223372036854775807L || jE == -9223372036854775807L) {
            return;
        }
        r1 r1Var = this.f13904a;
        if (jE != r1Var.f17542v) {
            r1 r1VarE = r1Var.b().i0(jE).E();
            this.f13904a = r1VarE;
            this.f13906c.b(r1VarE);
        }
        int iA = a0Var.a();
        this.f13906c.d(a0Var, iA);
        this.f13906c.f(jD, 1, iA, 0, null);
    }
}
