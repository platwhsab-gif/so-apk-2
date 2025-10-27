package kotlinx.coroutines.internal;

import b7.a1;
import b7.g2;
import b7.i2;
import b7.p1;
import b7.q0;
import java.util.concurrent.CancellationException;
import k6.l;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    private static final y f14084a = new y("UNDEFINED");

    /* renamed from: b, reason: collision with root package name */
    public static final y f14085b = new y("REUSABLE_CLAIMED");

    /* JADX WARN: Finally extract failed */
    public static final <T> void b(n6.d<? super T> dVar, Object obj, u6.l<? super Throwable, k6.r> lVar) {
        boolean z8;
        if (!(dVar instanceof f)) {
            dVar.resumeWith(obj);
            return;
        }
        f fVar = (f) dVar;
        Object objC = b7.d0.c(obj, lVar);
        if (fVar.f14076j.N(fVar.getContext())) {
            fVar.f14078l = objC;
            fVar.f3027i = 1;
            fVar.f14076j.M(fVar.getContext(), fVar);
            return;
        }
        q0.a();
        a1 a1VarA = g2.f2985a.a();
        if (a1VarA.a0()) {
            fVar.f14078l = objC;
            fVar.f3027i = 1;
            a1VarA.W(fVar);
            return;
        }
        a1VarA.Y(true);
        try {
            p1 p1Var = (p1) fVar.getContext().get(p1.f3013c);
            if (p1Var == null || p1Var.b()) {
                z8 = false;
            } else {
                CancellationException cancellationExceptionH = p1Var.h();
                fVar.b(objC, cancellationExceptionH);
                l.a aVar = k6.l.f14028g;
                fVar.resumeWith(k6.l.a(k6.m.a(cancellationExceptionH)));
                z8 = true;
            }
            if (!z8) {
                n6.d<T> dVar2 = fVar.f14077k;
                Object obj2 = fVar.f14079m;
                n6.g context = dVar2.getContext();
                Object objC2 = c0.c(context, obj2);
                i2<?> i2VarE = objC2 != c0.f14065a ? b7.f0.e(dVar2, context, objC2) : null;
                try {
                    fVar.f14077k.resumeWith(obj);
                    k6.r rVar = k6.r.f14034a;
                    if (i2VarE == null || i2VarE.x0()) {
                        c0.a(context, objC2);
                    }
                } catch (Throwable th) {
                    if (i2VarE == null || i2VarE.x0()) {
                        c0.a(context, objC2);
                    }
                    throw th;
                }
            }
            while (a1VarA.c0()) {
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public static /* synthetic */ void c(n6.d dVar, Object obj, u6.l lVar, int i8, Object obj2) {
        if ((i8 & 2) != 0) {
            lVar = null;
        }
        b(dVar, obj, lVar);
    }
}
