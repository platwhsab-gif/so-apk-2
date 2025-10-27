package g7;

import k6.l;
import k6.m;
import k6.r;
import kotlinx.coroutines.internal.g;
import n6.d;
import o6.c;
import u6.p;

/* loaded from: classes.dex */
public final class a {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(d<?> dVar, Throwable th) throws Throwable {
        l.a aVar = l.f14028g;
        dVar.resumeWith(l.a(m.a(th)));
        throw th;
    }

    public static final void c(d<? super r> dVar, d<?> dVar2) throws Throwable {
        try {
            d dVarC = c.c(dVar);
            l.a aVar = l.f14028g;
            g.c(dVarC, l.a(r.f14034a), null, 2, null);
        } catch (Throwable th) {
            b(dVar2, th);
        }
    }

    public static final <T> void d(u6.l<? super d<? super T>, ? extends Object> lVar, d<? super T> dVar) throws Throwable {
        try {
            d dVarC = c.c(c.a(lVar, dVar));
            l.a aVar = l.f14028g;
            g.c(dVarC, l.a(r.f14034a), null, 2, null);
        } catch (Throwable th) {
            b(dVar, th);
        }
    }

    public static final <R, T> void e(p<? super R, ? super d<? super T>, ? extends Object> pVar, R r8, d<? super T> dVar, u6.l<? super Throwable, r> lVar) throws Throwable {
        try {
            d dVarC = c.c(c.b(pVar, r8, dVar));
            l.a aVar = l.f14028g;
            g.b(dVarC, l.a(r.f14034a), lVar);
        } catch (Throwable th) {
            b(dVar, th);
        }
    }

    public static /* synthetic */ void f(p pVar, Object obj, d dVar, u6.l lVar, int i8, Object obj2) throws Throwable {
        if ((i8 & 4) != 0) {
            lVar = null;
        }
        e(pVar, obj, dVar, lVar);
    }
}
