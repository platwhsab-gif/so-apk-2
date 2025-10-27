package d7;

import b7.q0;
import java.util.concurrent.locks.ReentrantLock;
import kotlinx.coroutines.internal.y;

/* loaded from: classes.dex */
public class d<E> extends d7.a<E> {

    /* renamed from: e, reason: collision with root package name */
    private final int f11209e;

    /* renamed from: f, reason: collision with root package name */
    private final e f11210f;

    /* renamed from: g, reason: collision with root package name */
    private final ReentrantLock f11211g;

    /* renamed from: h, reason: collision with root package name */
    private Object[] f11212h;

    /* renamed from: i, reason: collision with root package name */
    private int f11213i;
    private volatile /* synthetic */ int size;

    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f11214a;

        static {
            int[] iArr = new int[e.values().length];
            iArr[e.SUSPEND.ordinal()] = 1;
            iArr[e.DROP_LATEST.ordinal()] = 2;
            iArr[e.DROP_OLDEST.ordinal()] = 3;
            f11214a = iArr;
        }
    }

    public d(int i8, e eVar, u6.l<? super E, k6.r> lVar) {
        super(lVar);
        this.f11209e = i8;
        this.f11210f = eVar;
        if (!(i8 >= 1)) {
            throw new IllegalArgumentException(("ArrayChannel capacity must be at least 1, but " + i8 + " was specified").toString());
        }
        this.f11211g = new ReentrantLock();
        Object[] objArr = new Object[Math.min(i8, 8)];
        l6.d.e(objArr, b.f11199a, 0, 0, 6, null);
        k6.r rVar = k6.r.f14034a;
        this.f11212h = objArr;
        this.size = 0;
    }

    private final void x(int i8, E e8) {
        if (i8 < this.f11209e) {
            y(i8);
            Object[] objArr = this.f11212h;
            objArr[(this.f11213i + i8) % objArr.length] = e8;
            return;
        }
        if (q0.a()) {
            if (!(this.f11210f == e.DROP_OLDEST)) {
                throw new AssertionError();
            }
        }
        Object[] objArr2 = this.f11212h;
        int i9 = this.f11213i;
        objArr2[i9 % objArr2.length] = null;
        objArr2[(i8 + i9) % objArr2.length] = e8;
        this.f11213i = (i9 + 1) % objArr2.length;
    }

    private final void y(int i8) {
        Object[] objArr = this.f11212h;
        if (i8 >= objArr.length) {
            int iMin = Math.min(objArr.length * 2, this.f11209e);
            Object[] objArr2 = new Object[iMin];
            if (i8 > 0) {
                int i9 = 0;
                while (true) {
                    int i10 = i9 + 1;
                    Object[] objArr3 = this.f11212h;
                    objArr2[i9] = objArr3[(this.f11213i + i9) % objArr3.length];
                    if (i10 >= i8) {
                        break;
                    } else {
                        i9 = i10;
                    }
                }
            }
            l6.d.d(objArr2, b.f11199a, i8, iMin);
            this.f11212h = objArr2;
            this.f11213i = 0;
        }
    }

    private final y z(int i8) {
        if (i8 < this.f11209e) {
            this.size = i8 + 1;
            return null;
        }
        int i9 = a.f11214a[this.f11210f.ordinal()];
        if (i9 == 1) {
            return b.f11201c;
        }
        if (i9 == 2) {
            return b.f11200b;
        }
        if (i9 == 3) {
            return null;
        }
        throw new k6.j();
    }

    @Override // d7.c
    protected String c() {
        return "(buffer:capacity=" + this.f11209e + ",size=" + this.size + ')';
    }

    @Override // d7.c
    protected Object i(E e8) {
        q<E> qVarL;
        y yVarH;
        ReentrantLock reentrantLock = this.f11211g;
        reentrantLock.lock();
        try {
            int i8 = this.size;
            j<?> jVarD = d();
            if (jVarD != null) {
                return jVarD;
            }
            y yVarZ = z(i8);
            if (yVarZ != null) {
                return yVarZ;
            }
            if (i8 == 0) {
                do {
                    qVarL = l();
                    if (qVarL != null) {
                        if (qVarL instanceof j) {
                            this.size = i8;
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
                this.size = i8;
                k6.r rVar = k6.r.f14034a;
                reentrantLock.unlock();
                qVarL.g(e8);
                return qVarL.a();
            }
            x(i8, e8);
            return b.f11200b;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // d7.a
    protected boolean q(o<? super E> oVar) {
        ReentrantLock reentrantLock = this.f11211g;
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
        return this.size == 0;
    }

    @Override // d7.a
    protected Object v() {
        ReentrantLock reentrantLock = this.f11211g;
        reentrantLock.lock();
        try {
            int i8 = this.size;
            if (i8 == 0) {
                Object objD = d();
                if (objD == null) {
                    objD = b.f11202d;
                }
                return objD;
            }
            Object[] objArr = this.f11212h;
            int i9 = this.f11213i;
            Object obj = objArr[i9];
            s sVar = null;
            objArr[i9] = null;
            this.size = i8 - 1;
            Object objZ = b.f11202d;
            if (i8 == this.f11209e) {
                s sVar2 = null;
                while (true) {
                    s sVarM = m();
                    if (sVarM == null) {
                        sVar = sVar2;
                        break;
                    }
                    y yVarA = sVarM.A(null);
                    if (yVarA != null) {
                        if (q0.a()) {
                            if (!(yVarA == b7.n.f3007a)) {
                                throw new AssertionError();
                            }
                        }
                        objZ = sVarM.z();
                        sVar = sVarM;
                        z = true;
                    } else {
                        sVarM.B();
                        sVar2 = sVarM;
                    }
                }
            }
            if (objZ != b.f11202d && !(objZ instanceof j)) {
                this.size = i8;
                Object[] objArr2 = this.f11212h;
                objArr2[(this.f11213i + i8) % objArr2.length] = objZ;
            }
            this.f11213i = (this.f11213i + 1) % this.f11212h.length;
            k6.r rVar = k6.r.f14034a;
            if (z) {
                kotlin.jvm.internal.i.c(sVar);
                sVar.y();
            }
            return obj;
        } finally {
            reentrantLock.unlock();
        }
    }
}
