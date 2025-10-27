package b7;

import k6.l;

/* loaded from: classes.dex */
public final class v0 {
    public static final <T> void a(u0<? super T> u0Var, int i8) {
        if (q0.a()) {
            if (!(i8 != -1)) {
                throw new AssertionError();
            }
        }
        n6.d<? super T> dVarD = u0Var.d();
        boolean z8 = i8 == 4;
        if (z8 || !(dVarD instanceof kotlinx.coroutines.internal.f) || b(i8) != b(u0Var.f3027i)) {
            d(u0Var, dVarD, z8);
            return;
        }
        g0 g0Var = ((kotlinx.coroutines.internal.f) dVarD).f14076j;
        n6.g context = dVarD.getContext();
        if (g0Var.N(context)) {
            g0Var.M(context, u0Var);
        } else {
            e(u0Var);
        }
    }

    public static final boolean b(int i8) {
        return i8 == 1 || i8 == 2;
    }

    public static final boolean c(int i8) {
        return i8 == 2;
    }

    public static final <T> void d(u0<? super T> u0Var, n6.d<? super T> dVar, boolean z8) {
        Object objF;
        Object objL = u0Var.l();
        Throwable thE = u0Var.e(objL);
        if (thE != null) {
            l.a aVar = k6.l.f14028g;
            objF = k6.m.a(thE);
        } else {
            l.a aVar2 = k6.l.f14028g;
            objF = u0Var.f(objL);
        }
        Object objA = k6.l.a(objF);
        if (!z8) {
            dVar.resumeWith(objA);
            return;
        }
        kotlinx.coroutines.internal.f fVar = (kotlinx.coroutines.internal.f) dVar;
        n6.d<T> dVar2 = fVar.f14077k;
        Object obj = fVar.f14079m;
        n6.g context = dVar2.getContext();
        Object objC = kotlinx.coroutines.internal.c0.c(context, obj);
        i2<?> i2VarE = objC != kotlinx.coroutines.internal.c0.f14065a ? f0.e(dVar2, context, objC) : null;
        try {
            fVar.f14077k.resumeWith(objA);
            k6.r rVar = k6.r.f14034a;
        } finally {
            if (i2VarE == null || i2VarE.x0()) {
                kotlinx.coroutines.internal.c0.a(context, objC);
            }
        }
    }

    private static final void e(u0<?> u0Var) {
        a1 a1VarA = g2.f2985a.a();
        if (a1VarA.a0()) {
            a1VarA.W(u0Var);
            return;
        }
        a1VarA.Y(true);
        try {
            d(u0Var, u0Var.d(), true);
            do {
            } while (a1VarA.c0());
        } finally {
            try {
            } finally {
            }
        }
    }
}
