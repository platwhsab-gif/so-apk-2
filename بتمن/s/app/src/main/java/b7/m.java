package b7;

import b7.p1;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public class m<T> extends u0<T> implements k<T>, kotlin.coroutines.jvm.internal.e {

    /* renamed from: m, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f3001m = AtomicIntegerFieldUpdater.newUpdater(m.class, "_decision");

    /* renamed from: n, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f3002n = AtomicReferenceFieldUpdater.newUpdater(m.class, Object.class, "_state");
    private volatile /* synthetic */ int _decision;
    private volatile /* synthetic */ Object _state;

    /* renamed from: j, reason: collision with root package name */
    private final n6.d<T> f3003j;

    /* renamed from: k, reason: collision with root package name */
    private final n6.g f3004k;

    /* renamed from: l, reason: collision with root package name */
    private y0 f3005l;

    /* JADX WARN: Multi-variable type inference failed */
    public m(n6.d<? super T> dVar, int i8) {
        super(i8);
        this.f3003j = dVar;
        if (q0.a()) {
            if (!(i8 != -1)) {
                throw new AssertionError();
            }
        }
        this.f3004k = dVar.getContext();
        this._decision = 0;
        this._state = d.f2976g;
    }

    private final boolean A() {
        return v0.c(this.f3027i) && ((kotlinx.coroutines.internal.f) this.f3003j).p();
    }

    private final i B(u6.l<? super Throwable, k6.r> lVar) {
        return lVar instanceof i ? (i) lVar : new m1(lVar);
    }

    private final void C(u6.l<? super Throwable, k6.r> lVar, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + lVar + ", already has " + obj).toString());
    }

    private final void F() {
        n6.d<T> dVar = this.f3003j;
        kotlinx.coroutines.internal.f fVar = dVar instanceof kotlinx.coroutines.internal.f ? (kotlinx.coroutines.internal.f) dVar : null;
        Throwable thS = fVar != null ? fVar.s(this) : null;
        if (thS == null) {
            return;
        }
        s();
        q(thS);
    }

    private final void H(Object obj, int i8, u6.l<? super Throwable, k6.r> lVar) {
        Object obj2;
        do {
            obj2 = this._state;
            if (!(obj2 instanceof c2)) {
                if (obj2 instanceof p) {
                    p pVar = (p) obj2;
                    if (pVar.c()) {
                        if (lVar == null) {
                            return;
                        }
                        p(lVar, pVar.f3061a);
                        return;
                    }
                }
                m(obj);
                throw new k6.d();
            }
        } while (!l.a(f3002n, this, obj2, J((c2) obj2, obj, i8, lVar, null)));
        t();
        u(i8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void I(m mVar, Object obj, int i8, u6.l lVar, int i9, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeImpl");
        }
        if ((i9 & 4) != 0) {
            lVar = null;
        }
        mVar.H(obj, i8, lVar);
    }

    private final Object J(c2 c2Var, Object obj, int i8, u6.l<? super Throwable, k6.r> lVar, Object obj2) {
        if (obj instanceof z) {
            if (q0.a()) {
                if (!(obj2 == null)) {
                    throw new AssertionError();
                }
            }
            if (!q0.a()) {
                return obj;
            }
            if (lVar == null) {
                return obj;
            }
            throw new AssertionError();
        }
        if (!v0.b(i8) && obj2 == null) {
            return obj;
        }
        if (lVar != null || (((c2Var instanceof i) && !(c2Var instanceof e)) || obj2 != null)) {
            return new y(obj, c2Var instanceof i ? (i) c2Var : null, lVar, obj2, null, 16, null);
        }
        return obj;
    }

    private final boolean K() {
        do {
            int i8 = this._decision;
            if (i8 != 0) {
                if (i8 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed".toString());
            }
        } while (!f3001m.compareAndSet(this, 0, 2));
        return true;
    }

    private final kotlinx.coroutines.internal.y L(Object obj, Object obj2, u6.l<? super Throwable, k6.r> lVar) {
        Object obj3;
        do {
            obj3 = this._state;
            if (!(obj3 instanceof c2)) {
                if (!(obj3 instanceof y) || obj2 == null) {
                    return null;
                }
                y yVar = (y) obj3;
                if (yVar.f3057d != obj2) {
                    return null;
                }
                if (!q0.a() || kotlin.jvm.internal.i.a(yVar.f3054a, obj)) {
                    return n.f3007a;
                }
                throw new AssertionError();
            }
        } while (!l.a(f3002n, this, obj3, J((c2) obj3, obj, this.f3027i, lVar, obj2)));
        t();
        return n.f3007a;
    }

    private final boolean M() {
        do {
            int i8 = this._decision;
            if (i8 != 0) {
                if (i8 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended".toString());
            }
        } while (!f3001m.compareAndSet(this, 0, 1));
        return true;
    }

    private final Void m(Object obj) {
        throw new IllegalStateException(kotlin.jvm.internal.i.k("Already resumed, but proposed with update ", obj).toString());
    }

    private final void o(u6.l<? super Throwable, k6.r> lVar, Throwable th) {
        try {
            lVar.invoke(th);
        } catch (Throwable th2) {
            i0.a(getContext(), new c0(kotlin.jvm.internal.i.k("Exception in invokeOnCancellation handler for ", this), th2));
        }
    }

    private final boolean r(Throwable th) {
        if (A()) {
            return ((kotlinx.coroutines.internal.f) this.f3003j).q(th);
        }
        return false;
    }

    private final void t() {
        if (A()) {
            return;
        }
        s();
    }

    private final void u(int i8) {
        if (K()) {
            return;
        }
        v0.a(this, i8);
    }

    private final String y() {
        Object objX = x();
        return objX instanceof c2 ? "Active" : objX instanceof p ? "Cancelled" : "Completed";
    }

    private final y0 z() {
        p1 p1Var = (p1) getContext().get(p1.f3013c);
        if (p1Var == null) {
            return null;
        }
        y0 y0VarD = p1.a.d(p1Var, true, false, new q(this), 2, null);
        this.f3005l = y0VarD;
        return y0VarD;
    }

    protected String D() {
        return "CancellableContinuation";
    }

    public final void E(Throwable th) {
        if (r(th)) {
            return;
        }
        q(th);
        t();
    }

    public final boolean G() {
        if (q0.a()) {
            if (!(this.f3027i == 2)) {
                throw new AssertionError();
            }
        }
        if (q0.a()) {
            if (!(this.f3005l != b2.f2974g)) {
                throw new AssertionError();
            }
        }
        Object obj = this._state;
        if (q0.a() && !(!(obj instanceof c2))) {
            throw new AssertionError();
        }
        if ((obj instanceof y) && ((y) obj).f3057d != null) {
            s();
            return false;
        }
        this._decision = 0;
        this._state = d.f2976g;
        return true;
    }

    @Override // b7.k
    public Object a(T t8, Object obj) {
        return L(t8, obj, null);
    }

    @Override // b7.u0
    public void b(Object obj, Throwable th) {
        while (true) {
            Object obj2 = this._state;
            if (obj2 instanceof c2) {
                throw new IllegalStateException("Not completed".toString());
            }
            if (obj2 instanceof z) {
                return;
            }
            if (obj2 instanceof y) {
                y yVar = (y) obj2;
                if (!(!yVar.c())) {
                    throw new IllegalStateException("Must be called at most once".toString());
                }
                if (l.a(f3002n, this, obj2, y.b(yVar, null, null, null, null, th, 15, null))) {
                    yVar.d(this, th);
                    return;
                }
            } else if (l.a(f3002n, this, obj2, new y(obj2, null, null, null, th, 14, null))) {
                return;
            }
        }
    }

    @Override // b7.k
    public void c(u6.l<? super Throwable, k6.r> lVar) {
        i iVarB = B(lVar);
        while (true) {
            Object obj = this._state;
            if (obj instanceof d) {
                if (l.a(f3002n, this, obj, iVarB)) {
                    return;
                }
            } else if (obj instanceof i) {
                C(lVar, obj);
            } else {
                boolean z8 = obj instanceof z;
                if (z8) {
                    z zVar = (z) obj;
                    if (!zVar.b()) {
                        C(lVar, obj);
                    }
                    if (obj instanceof p) {
                        if (!z8) {
                            zVar = null;
                        }
                        o(lVar, zVar != null ? zVar.f3061a : null);
                        return;
                    }
                    return;
                }
                if (obj instanceof y) {
                    y yVar = (y) obj;
                    if (yVar.f3055b != null) {
                        C(lVar, obj);
                    }
                    if (iVarB instanceof e) {
                        return;
                    }
                    if (yVar.c()) {
                        o(lVar, yVar.f3058e);
                        return;
                    } else {
                        if (l.a(f3002n, this, obj, y.b(yVar, null, iVarB, null, null, null, 29, null))) {
                            return;
                        }
                    }
                } else {
                    if (iVarB instanceof e) {
                        return;
                    }
                    if (l.a(f3002n, this, obj, new y(obj, iVarB, null, null, null, 28, null))) {
                        return;
                    }
                }
            }
        }
    }

    @Override // b7.u0
    public final n6.d<T> d() {
        return this.f3003j;
    }

    @Override // b7.u0
    public Throwable e(Object obj) {
        Throwable thE = super.e(obj);
        if (thE == null) {
            return null;
        }
        n6.d<T> dVarD = d();
        return (q0.d() && (dVarD instanceof kotlin.coroutines.jvm.internal.e)) ? kotlinx.coroutines.internal.x.j(thE, (kotlin.coroutines.jvm.internal.e) dVarD) : thE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // b7.u0
    public <T> T f(Object obj) {
        return obj instanceof y ? (T) ((y) obj).f3054a : obj;
    }

    @Override // b7.k
    public Object g(Throwable th) {
        return L(new z(th, false, 2, null), null, null);
    }

    @Override // kotlin.coroutines.jvm.internal.e
    public kotlin.coroutines.jvm.internal.e getCallerFrame() {
        n6.d<T> dVar = this.f3003j;
        if (dVar instanceof kotlin.coroutines.jvm.internal.e) {
            return (kotlin.coroutines.jvm.internal.e) dVar;
        }
        return null;
    }

    @Override // n6.d
    public n6.g getContext() {
        return this.f3004k;
    }

    @Override // kotlin.coroutines.jvm.internal.e
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // b7.k
    public void i(T t8, u6.l<? super Throwable, k6.r> lVar) {
        H(t8, this.f3027i, lVar);
    }

    @Override // b7.k
    public Object j(T t8, Object obj, u6.l<? super Throwable, k6.r> lVar) {
        return L(t8, obj, lVar);
    }

    @Override // b7.k
    public void k(Object obj) {
        if (q0.a()) {
            if (!(obj == n.f3007a)) {
                throw new AssertionError();
            }
        }
        u(this.f3027i);
    }

    @Override // b7.u0
    public Object l() {
        return x();
    }

    public final void n(i iVar, Throwable th) {
        try {
            iVar.a(th);
        } catch (Throwable th2) {
            i0.a(getContext(), new c0(kotlin.jvm.internal.i.k("Exception in invokeOnCancellation handler for ", this), th2));
        }
    }

    public final void p(u6.l<? super Throwable, k6.r> lVar, Throwable th) {
        try {
            lVar.invoke(th);
        } catch (Throwable th2) {
            i0.a(getContext(), new c0(kotlin.jvm.internal.i.k("Exception in resume onCancellation handler for ", this), th2));
        }
    }

    public boolean q(Throwable th) {
        Object obj;
        boolean z8;
        do {
            obj = this._state;
            if (!(obj instanceof c2)) {
                return false;
            }
            z8 = obj instanceof i;
        } while (!l.a(f3002n, this, obj, new p(this, th, z8)));
        i iVar = z8 ? (i) obj : null;
        if (iVar != null) {
            n(iVar, th);
        }
        t();
        u(this.f3027i);
        return true;
    }

    @Override // n6.d
    public void resumeWith(Object obj) {
        I(this, d0.b(obj, this), this.f3027i, null, 4, null);
    }

    public final void s() {
        y0 y0Var = this.f3005l;
        if (y0Var == null) {
            return;
        }
        y0Var.c();
        this.f3005l = b2.f2974g;
    }

    public String toString() {
        return D() + '(' + r0.c(this.f3003j) + "){" + y() + "}@" + r0.b(this);
    }

    public Throwable v(p1 p1Var) {
        return p1Var.h();
    }

    public final Object w() throws Throwable {
        p1 p1Var;
        boolean zA = A();
        if (M()) {
            if (this.f3005l == null) {
                z();
            }
            if (zA) {
                F();
            }
            return o6.d.d();
        }
        if (zA) {
            F();
        }
        Object objX = x();
        if (objX instanceof z) {
            Throwable th = ((z) objX).f3061a;
            if (q0.d()) {
                throw kotlinx.coroutines.internal.x.j(th, this);
            }
            throw th;
        }
        if (!v0.b(this.f3027i) || (p1Var = (p1) getContext().get(p1.f3013c)) == null || p1Var.b()) {
            return f(objX);
        }
        CancellationException cancellationExceptionH = p1Var.h();
        b(objX, cancellationExceptionH);
        if (q0.d()) {
            throw kotlinx.coroutines.internal.x.j(cancellationExceptionH, this);
        }
        throw cancellationExceptionH;
    }

    public final Object x() {
        return this._state;
    }
}
