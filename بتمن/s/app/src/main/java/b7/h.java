package b7;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final /* synthetic */ class h {
    public static final p1 a(m0 m0Var, n6.g gVar, o0 o0Var, u6.p<? super m0, ? super n6.d<? super k6.r>, ? extends Object> pVar) {
        n6.g gVarC = f0.c(m0Var, gVar);
        a y1Var = o0Var.isLazy() ? new y1(gVarC, pVar) : new e2(gVarC, true);
        y1Var.v0(o0Var, y1Var, pVar);
        return y1Var;
    }

    public static /* synthetic */ p1 b(m0 m0Var, n6.g gVar, o0 o0Var, u6.p pVar, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            gVar = n6.h.f15051g;
        }
        if ((i8 & 2) != 0) {
            o0Var = o0.DEFAULT;
        }
        return g.a(m0Var, gVar, o0Var, pVar);
    }
}
