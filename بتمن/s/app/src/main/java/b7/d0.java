package b7;

import k6.l;

/* loaded from: classes.dex */
public final class d0 {
    public static final <T> Object a(Object obj, n6.d<? super T> dVar) {
        if (obj instanceof z) {
            l.a aVar = k6.l.f14028g;
            Throwable thJ = ((z) obj).f3061a;
            if (q0.d() && (dVar instanceof kotlin.coroutines.jvm.internal.e)) {
                thJ = kotlinx.coroutines.internal.x.j(thJ, (kotlin.coroutines.jvm.internal.e) dVar);
            }
            obj = k6.m.a(thJ);
        } else {
            l.a aVar2 = k6.l.f14028g;
        }
        return k6.l.a(obj);
    }

    public static final <T> Object b(Object obj, k<?> kVar) {
        Throwable thB = k6.l.b(obj);
        if (thB != null) {
            if (q0.d() && (kVar instanceof kotlin.coroutines.jvm.internal.e)) {
                thB = kotlinx.coroutines.internal.x.j(thB, (kotlin.coroutines.jvm.internal.e) kVar);
            }
            obj = new z(thB, false, 2, null);
        }
        return obj;
    }

    public static final <T> Object c(Object obj, u6.l<? super Throwable, k6.r> lVar) {
        Throwable thB = k6.l.b(obj);
        return thB == null ? lVar != null ? new a0(obj, lVar) : obj : new z(thB, false, 2, null);
    }

    public static /* synthetic */ Object d(Object obj, u6.l lVar, int i8, Object obj2) {
        if ((i8 & 1) != 0) {
            lVar = null;
        }
        return c(obj, lVar);
    }
}
