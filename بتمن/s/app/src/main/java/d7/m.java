package d7;

import b7.q0;
import java.util.concurrent.locks.ReentrantLock;
import kotlinx.coroutines.internal.g0;
import kotlinx.coroutines.internal.y;

/* loaded from: classes.dex */
public class m<E> extends a<E> {

    /* renamed from: e, reason: collision with root package name */
    private final ReentrantLock f11222e;

    /* renamed from: f, reason: collision with root package name */
    private Object f11223f;

    public m(u6.l<? super E, k6.r> lVar) {
        super(lVar);
        this.f11222e = new ReentrantLock();
        this.f11223f = b.f11199a;
    }

    private final g0 x(Object obj) {
        u6.l<E, k6.r> lVar;
        Object obj2 = this.f11223f;
        g0 g0VarD = null;
        if (obj2 != b.f11199a && (lVar = this.f11206b) != null) {
            g0VarD = kotlinx.coroutines.internal.t.d(lVar, obj2, null, 2, null);
        }
        this.f11223f = obj;
        return g0VarD;
    }

    @Override // d7.c
    protected String c() {
        return "(value=" + this.f11223f + ')';
    }

    @Override // d7.c
    protected Object i(E e8) {
        q<E> qVarL;
        y yVarH;
        ReentrantLock reentrantLock = this.f11222e;
        reentrantLock.lock();
        try {
            j<?> jVarD = d();
            if (jVarD != null) {
                return jVarD;
            }
            if (this.f11223f == b.f11199a) {
                do {
                    qVarL = l();
                    if (qVarL != null) {
                        if (qVarL instanceof j) {
                            return qVarL;
                        }
                        yVarH = qVarL.h(e8, null);
                    }
                } while (yVarH == null);
                if (q0.a()) {
                    if (!(yVarH == b7.n.f3007a)) {
                        throw new AssertionError();
                    }
                }
                k6.r rVar = k6.r.f14034a;
                reentrantLock.unlock();
                qVarL.g(e8);
                return qVarL.a();
            }
            g0 g0VarX = x(e8);
            if (g0VarX == null) {
                return b.f11200b;
            }
            throw g0VarX;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // d7.a
    protected boolean q(o<? super E> oVar) {
        ReentrantLock reentrantLock = this.f11222e;
        reentrantLock.lock();
        try {
            return super.q(oVar);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // d7.a
    protected final boolean r() {
        return false;
    }

    @Override // d7.a
    protected final boolean s() {
        return this.f11223f == b.f11199a;
    }

    @Override // d7.a
    protected Object v() {
        ReentrantLock reentrantLock = this.f11222e;
        reentrantLock.lock();
        try {
            Object obj = this.f11223f;
            y yVar = b.f11199a;
            if (obj != yVar) {
                this.f11223f = yVar;
                k6.r rVar = k6.r.f14034a;
                return obj;
            }
            Object objD = d();
            if (objD == null) {
                objD = b.f11202d;
            }
            return objD;
        } finally {
            reentrantLock.unlock();
        }
    }
}
