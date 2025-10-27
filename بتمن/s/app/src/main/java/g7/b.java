package g7;

import k6.l;
import k6.m;
import kotlin.coroutines.jvm.internal.h;
import kotlin.jvm.internal.n;
import kotlinx.coroutines.internal.c0;
import n6.d;
import n6.g;
import u6.l;
import u6.p;

/* loaded from: classes.dex */
public final class b {
    public static final <T> void a(l<? super d<? super T>, ? extends Object> lVar, d<? super T> dVar) {
        Object objA;
        d dVarA = h.a(dVar);
        try {
            g context = dVar.getContext();
            Object objC = c0.c(context, null);
            try {
            } finally {
                c0.a(context, objC);
            }
        } catch (Throwable th) {
            l.a aVar = k6.l.f14028g;
            objA = m.a(th);
        }
        if (lVar == null) {
            throw new NullPointerException("null cannot be cast to non-null type (kotlin.coroutines.Continuation<T>) -> kotlin.Any?");
        }
        objA = ((u6.l) n.a(lVar, 1)).invoke(dVarA);
        if (objA != o6.d.d()) {
            l.a aVar2 = k6.l.f14028g;
            dVarA.resumeWith(k6.l.a(objA));
        }
    }

    public static final <R, T> void b(p<? super R, ? super d<? super T>, ? extends Object> pVar, R r8, d<? super T> dVar) {
        Object objA;
        d dVarA = h.a(dVar);
        try {
            g context = dVar.getContext();
            Object objC = c0.c(context, null);
            try {
            } finally {
                c0.a(context, objC);
            }
        } catch (Throwable th) {
            l.a aVar = k6.l.f14028g;
            objA = m.a(th);
        }
        if (pVar == null) {
            throw new NullPointerException("null cannot be cast to non-null type (R, kotlin.coroutines.Continuation<T>) -> kotlin.Any?");
        }
        objA = ((p) n.a(pVar, 2)).invoke(r8, dVarA);
        if (objA != o6.d.d()) {
            l.a aVar2 = k6.l.f14028g;
            dVarA.resumeWith(k6.l.a(objA));
        }
    }
}
