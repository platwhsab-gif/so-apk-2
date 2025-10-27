package b7;

import k6.l;

/* loaded from: classes.dex */
public final class r0 {
    public static final String a(Object obj) {
        return obj.getClass().getSimpleName();
    }

    public static final String b(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final String c(n6.d<?> dVar) {
        Object objA;
        if (dVar instanceof kotlinx.coroutines.internal.f) {
            return dVar.toString();
        }
        try {
            l.a aVar = k6.l.f14028g;
            objA = k6.l.a(dVar + '@' + b(dVar));
        } catch (Throwable th) {
            l.a aVar2 = k6.l.f14028g;
            objA = k6.l.a(k6.m.a(th));
        }
        if (k6.l.b(objA) != null) {
            objA = ((Object) dVar.getClass().getName()) + '@' + b(dVar);
        }
        return (String) objA;
    }
}
