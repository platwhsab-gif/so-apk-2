package k1;

import java.util.List;
import k1.i0;
import v0.r1;

/* loaded from: classes.dex */
public final class d0 {

    /* renamed from: a, reason: collision with root package name */
    private final List<r1> f13607a;

    /* renamed from: b, reason: collision with root package name */
    private final a1.e0[] f13608b;

    public d0(List<r1> list) {
        this.f13607a = list;
        this.f13608b = new a1.e0[list.size()];
    }

    public void a(long j8, p2.a0 a0Var) {
        a1.c.a(j8, a0Var, this.f13608b);
    }

    public void b(a1.n nVar, i0.d dVar) {
        for (int i8 = 0; i8 < this.f13608b.length; i8++) {
            dVar.a();
            a1.e0 e0VarD = nVar.d(dVar.c(), 3);
            r1 r1Var = this.f13607a.get(i8);
            String str = r1Var.f17538r;
            p2.a.b("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption mime type provided: " + str);
            String strB = r1Var.f17527g;
            if (strB == null) {
                strB = dVar.b();
            }
            e0VarD.b(new r1.b().S(strB).e0(str).g0(r1Var.f17530j).V(r1Var.f17529i).F(r1Var.J).T(r1Var.f17540t).E());
            this.f13608b[i8] = e0VarD;
        }
    }
}
