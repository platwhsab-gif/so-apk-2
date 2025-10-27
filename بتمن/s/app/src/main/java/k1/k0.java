package k1;

import java.util.List;
import k1.i0;
import v0.r1;

/* loaded from: classes.dex */
final class k0 {

    /* renamed from: a, reason: collision with root package name */
    private final List<r1> f13728a;

    /* renamed from: b, reason: collision with root package name */
    private final a1.e0[] f13729b;

    public k0(List<r1> list) {
        this.f13728a = list;
        this.f13729b = new a1.e0[list.size()];
    }

    public void a(long j8, p2.a0 a0Var) {
        if (a0Var.a() < 9) {
            return;
        }
        int iM = a0Var.m();
        int iM2 = a0Var.m();
        int iC = a0Var.C();
        if (iM == 434 && iM2 == 1195456820 && iC == 3) {
            a1.c.b(j8, a0Var, this.f13729b);
        }
    }

    public void b(a1.n nVar, i0.d dVar) {
        for (int i8 = 0; i8 < this.f13729b.length; i8++) {
            dVar.a();
            a1.e0 e0VarD = nVar.d(dVar.c(), 3);
            r1 r1Var = this.f13728a.get(i8);
            String str = r1Var.f17538r;
            p2.a.b("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption mime type provided: " + str);
            e0VarD.b(new r1.b().S(dVar.b()).e0(str).g0(r1Var.f17530j).V(r1Var.f17529i).F(r1Var.J).T(r1Var.f17540t).E());
            this.f13729b[i8] = e0VarD;
        }
    }
}
