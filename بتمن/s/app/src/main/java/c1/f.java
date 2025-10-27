package c1;

import com.google.common.collect.q;
import com.google.common.collect.s0;
import p2.a0;

/* loaded from: classes.dex */
final class f implements a {

    /* renamed from: a, reason: collision with root package name */
    public final q<a> f3107a;

    /* renamed from: b, reason: collision with root package name */
    private final int f3108b;

    private f(int i8, q<a> qVar) {
        this.f3108b = i8;
        this.f3107a = qVar;
    }

    private static a a(int i8, int i9, a0 a0Var) {
        switch (i8) {
            case 1718776947:
                return g.d(i9, a0Var);
            case 1751742049:
                return c.b(a0Var);
            case 1752331379:
                return d.c(a0Var);
            case 1852994675:
                return h.a(a0Var);
            default:
                return null;
        }
    }

    public static f c(int i8, a0 a0Var) {
        q.a aVar = new q.a();
        int iF = a0Var.f();
        int iB = -2;
        while (a0Var.a() > 8) {
            int iP = a0Var.p();
            int iE = a0Var.e() + a0Var.p();
            a0Var.N(iE);
            a aVarC = iP == 1414744396 ? c(a0Var.p(), a0Var) : a(iP, iB, a0Var);
            if (aVarC != null) {
                if (aVarC.x() == 1752331379) {
                    iB = ((d) aVarC).b();
                }
                aVar.a(aVarC);
            }
            a0Var.O(iE);
            a0Var.N(iF);
        }
        return new f(i8, aVar.h());
    }

    public <T extends a> T b(Class<T> cls) {
        s0<a> it = this.f3107a.iterator();
        while (it.hasNext()) {
            T t8 = (T) it.next();
            if (t8.getClass() == cls) {
                return t8;
            }
        }
        return null;
    }

    @Override // c1.a
    public int x() {
        return this.f3108b;
    }
}
