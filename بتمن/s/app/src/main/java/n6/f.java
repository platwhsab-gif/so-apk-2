package n6;

import k6.l;
import k6.r;
import kotlin.jvm.internal.i;
import u6.l;
import u6.p;

/* loaded from: classes.dex */
public final class f {
    public static final <T> void a(l<? super d<? super T>, ? extends Object> lVar, d<? super T> completion) {
        i.e(lVar, "<this>");
        i.e(completion, "completion");
        d dVarC = o6.c.c(o6.c.a(lVar, completion));
        l.a aVar = k6.l.f14028g;
        dVarC.resumeWith(k6.l.a(r.f14034a));
    }

    public static final <R, T> void b(p<? super R, ? super d<? super T>, ? extends Object> pVar, R r8, d<? super T> completion) {
        i.e(pVar, "<this>");
        i.e(completion, "completion");
        d dVarC = o6.c.c(o6.c.b(pVar, r8, completion));
        l.a aVar = k6.l.f14028g;
        dVarC.resumeWith(k6.l.a(r.f14034a));
    }
}
