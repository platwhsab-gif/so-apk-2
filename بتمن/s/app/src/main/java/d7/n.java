package d7;

import kotlinx.coroutines.internal.y;

/* loaded from: classes.dex */
public class n<E> extends a<E> {
    public n(u6.l<? super E, k6.r> lVar) {
        super(lVar);
    }

    @Override // d7.c
    protected Object i(E e8) {
        q<?> qVarK;
        do {
            Object objI = super.i(e8);
            y yVar = b.f11200b;
            if (objI == yVar) {
                return yVar;
            }
            if (objI != b.f11201c) {
                if (objI instanceof j) {
                    return objI;
                }
                throw new IllegalStateException(kotlin.jvm.internal.i.k("Invalid offerInternal result ", objI).toString());
            }
            qVarK = k(e8);
            if (qVarK == null) {
                return yVar;
            }
        } while (!(qVarK instanceof j));
        return qVarK;
    }

    @Override // d7.a
    protected final boolean r() {
        return true;
    }

    @Override // d7.a
    protected final boolean s() {
        return true;
    }
}
