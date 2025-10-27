package d7;

/* loaded from: classes.dex */
public final class h {
    public static final <E> f<E> a(int i8, e eVar, u6.l<? super E, k6.r> lVar) {
        if (i8 == -2) {
            return new d(eVar == e.SUSPEND ? f.f11215a.a() : 1, eVar, lVar);
        }
        if (i8 != -1) {
            return i8 != 0 ? i8 != Integer.MAX_VALUE ? (i8 == 1 && eVar == e.DROP_OLDEST) ? new m(lVar) : new d(i8, eVar, lVar) : new n(lVar) : eVar == e.SUSPEND ? new r(lVar) : new d(1, eVar, lVar);
        }
        if ((eVar != e.SUSPEND ? 0 : 1) != 0) {
            return new m(lVar);
        }
        throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow".toString());
    }

    public static /* synthetic */ f b(int i8, e eVar, u6.l lVar, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i8 = 0;
        }
        if ((i9 & 2) != 0) {
            eVar = e.SUSPEND;
        }
        if ((i9 & 4) != 0) {
            lVar = null;
        }
        return a(i8, eVar, lVar);
    }
}
