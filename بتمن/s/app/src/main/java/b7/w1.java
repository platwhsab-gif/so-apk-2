package b7;

import b7.p1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.internal.n;
import n6.g;

/* loaded from: classes.dex */
public class w1 implements p1, t, d2 {

    /* renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f3034g = AtomicReferenceFieldUpdater.newUpdater(w1.class, Object.class, "_state");
    private volatile /* synthetic */ Object _parentHandle;
    private volatile /* synthetic */ Object _state;

    private static final class a extends v1 {

        /* renamed from: k, reason: collision with root package name */
        private final w1 f3035k;

        /* renamed from: l, reason: collision with root package name */
        private final b f3036l;

        /* renamed from: m, reason: collision with root package name */
        private final s f3037m;

        /* renamed from: n, reason: collision with root package name */
        private final Object f3038n;

        public a(w1 w1Var, b bVar, s sVar, Object obj) {
            this.f3035k = w1Var;
            this.f3036l = bVar;
            this.f3037m = sVar;
            this.f3038n = obj;
        }

        @Override // u6.l
        public /* bridge */ /* synthetic */ k6.r invoke(Throwable th) {
            y(th);
            return k6.r.f14034a;
        }

        @Override // b7.b0
        public void y(Throwable th) {
            this.f3035k.A(this.f3036l, this.f3037m, this.f3038n);
        }
    }

    private static final class b implements k1 {
        private volatile /* synthetic */ Object _exceptionsHolder = null;
        private volatile /* synthetic */ int _isCompleting;
        private volatile /* synthetic */ Object _rootCause;

        /* renamed from: g, reason: collision with root package name */
        private final a2 f3039g;

        public b(a2 a2Var, boolean z8, Throwable th) {
            this.f3039g = a2Var;
            this._isCompleting = z8 ? 1 : 0;
            this._rootCause = th;
        }

        private final ArrayList<Throwable> c() {
            return new ArrayList<>(4);
        }

        private final Object d() {
            return this._exceptionsHolder;
        }

        private final void l(Object obj) {
            this._exceptionsHolder = obj;
        }

        public final void a(Throwable th) {
            Throwable thF = f();
            if (thF == null) {
                m(th);
                return;
            }
            if (th == thF) {
                return;
            }
            Object objD = d();
            if (objD == null) {
                l(th);
                return;
            }
            if (!(objD instanceof Throwable)) {
                if (!(objD instanceof ArrayList)) {
                    throw new IllegalStateException(kotlin.jvm.internal.i.k("State is ", objD).toString());
                }
                ((ArrayList) objD).add(th);
            } else {
                if (th == objD) {
                    return;
                }
                ArrayList<Throwable> arrayListC = c();
                arrayListC.add(objD);
                arrayListC.add(th);
                k6.r rVar = k6.r.f14034a;
                l(arrayListC);
            }
        }

        @Override // b7.k1
        public boolean b() {
            return f() == null;
        }

        @Override // b7.k1
        public a2 e() {
            return this.f3039g;
        }

        public final Throwable f() {
            return (Throwable) this._rootCause;
        }

        public final boolean g() {
            return f() != null;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
        public final boolean h() {
            return this._isCompleting;
        }

        public final boolean i() {
            return d() == x1.f3051e;
        }

        public final List<Throwable> j(Throwable th) {
            ArrayList<Throwable> arrayListC;
            Object objD = d();
            if (objD == null) {
                arrayListC = c();
            } else if (objD instanceof Throwable) {
                ArrayList<Throwable> arrayListC2 = c();
                arrayListC2.add(objD);
                arrayListC = arrayListC2;
            } else {
                if (!(objD instanceof ArrayList)) {
                    throw new IllegalStateException(kotlin.jvm.internal.i.k("State is ", objD).toString());
                }
                arrayListC = (ArrayList) objD;
            }
            Throwable thF = f();
            if (thF != null) {
                arrayListC.add(0, thF);
            }
            if (th != null && !kotlin.jvm.internal.i.a(th, thF)) {
                arrayListC.add(th);
            }
            l(x1.f3051e);
            return arrayListC;
        }

        public final void k(boolean z8) {
            this._isCompleting = z8 ? 1 : 0;
        }

        public final void m(Throwable th) {
            this._rootCause = th;
        }

        public String toString() {
            return "Finishing[cancelling=" + g() + ", completing=" + h() + ", rootCause=" + f() + ", exceptions=" + d() + ", list=" + e() + ']';
        }
    }

    public static final class c extends n.a {

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.internal.n f3040d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ w1 f3041e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ Object f3042f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(kotlinx.coroutines.internal.n nVar, w1 w1Var, Object obj) {
            super(nVar);
            this.f3040d = nVar;
            this.f3041e = w1Var;
            this.f3042f = obj;
        }

        @Override // kotlinx.coroutines.internal.c
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Object g(kotlinx.coroutines.internal.n nVar) {
            if (this.f3041e.O() == this.f3042f) {
                return null;
            }
            return kotlinx.coroutines.internal.m.a();
        }
    }

    public w1(boolean z8) {
        this._state = z8 ? x1.f3053g : x1.f3052f;
        this._parentHandle = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A(b bVar, s sVar, Object obj) {
        if (q0.a()) {
            if (!(O() == bVar)) {
                throw new AssertionError();
            }
        }
        s sVarY = Y(sVar);
        if (sVarY == null || !r0(bVar, sVarY, obj)) {
            p(D(bVar, obj));
        }
    }

    private final Throwable B(Object obj) {
        if (obj == null ? true : obj instanceof Throwable) {
            Throwable th = (Throwable) obj;
            return th == null ? new q1(w(), null, this) : th;
        }
        if (obj != null) {
            return ((d2) obj).F();
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
    }

    private final Object D(b bVar, Object obj) throws Throwable {
        boolean zG;
        Throwable thH;
        boolean z8 = true;
        if (q0.a()) {
            if (!(O() == bVar)) {
                throw new AssertionError();
            }
        }
        if (q0.a() && !(!bVar.i())) {
            throw new AssertionError();
        }
        if (q0.a() && !bVar.h()) {
            throw new AssertionError();
        }
        z zVar = obj instanceof z ? (z) obj : null;
        Throwable th = zVar == null ? null : zVar.f3061a;
        synchronized (bVar) {
            zG = bVar.g();
            List<Throwable> listJ = bVar.j(th);
            thH = H(bVar, listJ);
            if (thH != null) {
                o(thH, listJ);
            }
        }
        if (thH != null && thH != th) {
            obj = new z(thH, false, 2, null);
        }
        if (thH != null) {
            if (!v(thH) && !P(thH)) {
                z8 = false;
            }
            if (z8) {
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
                }
                ((z) obj).b();
            }
        }
        if (!zG) {
            b0(thH);
        }
        c0(obj);
        boolean zA = l.a(f3034g, this, bVar, x1.g(obj));
        if (q0.a() && !zA) {
            throw new AssertionError();
        }
        z(bVar, obj);
        return obj;
    }

    private final s E(k1 k1Var) {
        s sVar = k1Var instanceof s ? (s) k1Var : null;
        if (sVar != null) {
            return sVar;
        }
        a2 a2VarE = k1Var.e();
        if (a2VarE == null) {
            return null;
        }
        return Y(a2VarE);
    }

    private final Throwable G(Object obj) {
        z zVar = obj instanceof z ? (z) obj : null;
        if (zVar == null) {
            return null;
        }
        return zVar.f3061a;
    }

    private final Throwable H(b bVar, List<? extends Throwable> list) {
        Object obj = null;
        if (list.isEmpty()) {
            if (bVar.g()) {
                return new q1(w(), null, this);
            }
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (!(((Throwable) next) instanceof CancellationException)) {
                obj = next;
                break;
            }
        }
        Throwable th = (Throwable) obj;
        return th != null ? th : list.get(0);
    }

    private final a2 M(k1 k1Var) {
        a2 a2VarE = k1Var.e();
        if (a2VarE != null) {
            return a2VarE;
        }
        if (k1Var instanceof z0) {
            return new a2();
        }
        if (!(k1Var instanceof v1)) {
            throw new IllegalStateException(kotlin.jvm.internal.i.k("State should have list: ", k1Var).toString());
        }
        f0((v1) k1Var);
        return null;
    }

    private final Object U(Object obj) throws Throwable {
        Throwable thB = null;
        while (true) {
            Object objO = O();
            if (objO instanceof b) {
                synchronized (objO) {
                    if (((b) objO).i()) {
                        return x1.f3050d;
                    }
                    boolean zG = ((b) objO).g();
                    if (obj != null || !zG) {
                        if (thB == null) {
                            thB = B(obj);
                        }
                        ((b) objO).a(thB);
                    }
                    Throwable thF = zG ^ true ? ((b) objO).f() : null;
                    if (thF != null) {
                        Z(((b) objO).e(), thF);
                    }
                    return x1.f3047a;
                }
            }
            if (!(objO instanceof k1)) {
                return x1.f3050d;
            }
            if (thB == null) {
                thB = B(obj);
            }
            k1 k1Var = (k1) objO;
            if (!k1Var.b()) {
                Object objP0 = p0(objO, new z(thB, false, 2, null));
                if (objP0 == x1.f3047a) {
                    throw new IllegalStateException(kotlin.jvm.internal.i.k("Cannot happen in ", objO).toString());
                }
                if (objP0 != x1.f3049c) {
                    return objP0;
                }
            } else if (o0(k1Var, thB)) {
                return x1.f3047a;
            }
        }
    }

    private final v1 W(u6.l<? super Throwable, k6.r> lVar, boolean z8) {
        if (z8) {
            o1Var = lVar instanceof r1 ? (r1) lVar : null;
            if (o1Var == null) {
                o1Var = new n1(lVar);
            }
        } else {
            v1 v1Var = lVar instanceof v1 ? (v1) lVar : null;
            if (v1Var != null) {
                if (q0.a() && !(!(v1Var instanceof r1))) {
                    throw new AssertionError();
                }
                o1Var = v1Var;
            }
            if (o1Var == null) {
                o1Var = new o1(lVar);
            }
        }
        o1Var.A(this);
        return o1Var;
    }

    private final s Y(kotlinx.coroutines.internal.n nVar) {
        while (nVar.t()) {
            nVar = nVar.q();
        }
        while (true) {
            nVar = nVar.p();
            if (!nVar.t()) {
                if (nVar instanceof s) {
                    return (s) nVar;
                }
                if (nVar instanceof a2) {
                    return null;
                }
            }
        }
    }

    private final void Z(a2 a2Var, Throwable th) throws Throwable {
        c0 c0Var;
        b0(th);
        c0 c0Var2 = null;
        for (kotlinx.coroutines.internal.n nVarP = (kotlinx.coroutines.internal.n) a2Var.o(); !kotlin.jvm.internal.i.a(nVarP, a2Var); nVarP = nVarP.p()) {
            if (nVarP instanceof r1) {
                v1 v1Var = (v1) nVarP;
                try {
                    v1Var.y(th);
                } catch (Throwable th2) {
                    if (c0Var2 == null) {
                        c0Var = null;
                    } else {
                        k6.b.a(c0Var2, th2);
                        c0Var = c0Var2;
                    }
                    if (c0Var == null) {
                        c0Var2 = new c0("Exception in completion handler " + v1Var + " for " + this, th2);
                    }
                }
            }
        }
        if (c0Var2 != null) {
            Q(c0Var2);
        }
        v(th);
    }

    private final void a0(a2 a2Var, Throwable th) throws Throwable {
        c0 c0Var;
        c0 c0Var2 = null;
        for (kotlinx.coroutines.internal.n nVarP = (kotlinx.coroutines.internal.n) a2Var.o(); !kotlin.jvm.internal.i.a(nVarP, a2Var); nVarP = nVarP.p()) {
            if (nVarP instanceof v1) {
                v1 v1Var = (v1) nVarP;
                try {
                    v1Var.y(th);
                } catch (Throwable th2) {
                    if (c0Var2 == null) {
                        c0Var = null;
                    } else {
                        k6.b.a(c0Var2, th2);
                        c0Var = c0Var2;
                    }
                    if (c0Var == null) {
                        c0Var2 = new c0("Exception in completion handler " + v1Var + " for " + this, th2);
                    }
                }
            }
        }
        if (c0Var2 == null) {
            return;
        }
        Q(c0Var2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [b7.j1] */
    private final void e0(z0 z0Var) {
        a2 a2Var = new a2();
        if (!z0Var.b()) {
            a2Var = new j1(a2Var);
        }
        l.a(f3034g, this, z0Var, a2Var);
    }

    private final void f0(v1 v1Var) {
        v1Var.k(new a2());
        l.a(f3034g, this, v1Var, v1Var.p());
    }

    private final int i0(Object obj) {
        if (obj instanceof z0) {
            if (((z0) obj).b()) {
                return 0;
            }
            if (!l.a(f3034g, this, obj, x1.f3053g)) {
                return -1;
            }
            d0();
            return 1;
        }
        if (!(obj instanceof j1)) {
            return 0;
        }
        if (!l.a(f3034g, this, obj, ((j1) obj).e())) {
            return -1;
        }
        d0();
        return 1;
    }

    private final String j0(Object obj) {
        if (!(obj instanceof b)) {
            return obj instanceof k1 ? ((k1) obj).b() ? "Active" : "New" : obj instanceof z ? "Cancelled" : "Completed";
        }
        b bVar = (b) obj;
        return bVar.g() ? "Cancelling" : bVar.h() ? "Completing" : "Active";
    }

    public static /* synthetic */ CancellationException l0(w1 w1Var, Throwable th, String str, int i8, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
        }
        if ((i8 & 1) != 0) {
            str = null;
        }
        return w1Var.k0(th, str);
    }

    private final boolean n(Object obj, a2 a2Var, v1 v1Var) {
        int iX;
        c cVar = new c(v1Var, this, obj);
        do {
            iX = a2Var.q().x(v1Var, a2Var, cVar);
            if (iX == 1) {
                return true;
            }
        } while (iX != 2);
        return false;
    }

    private final boolean n0(k1 k1Var, Object obj) throws Throwable {
        if (q0.a()) {
            if (!((k1Var instanceof z0) || (k1Var instanceof v1))) {
                throw new AssertionError();
            }
        }
        if (q0.a() && !(!(obj instanceof z))) {
            throw new AssertionError();
        }
        if (!l.a(f3034g, this, k1Var, x1.g(obj))) {
            return false;
        }
        b0(null);
        c0(obj);
        z(k1Var, obj);
        return true;
    }

    private final void o(Throwable th, List<? extends Throwable> list) {
        if (list.size() <= 1) {
            return;
        }
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(list.size()));
        Throwable thN = !q0.d() ? th : kotlinx.coroutines.internal.x.n(th);
        for (Throwable thN2 : list) {
            if (q0.d()) {
                thN2 = kotlinx.coroutines.internal.x.n(thN2);
            }
            if (thN2 != th && thN2 != thN && !(thN2 instanceof CancellationException) && setNewSetFromMap.add(thN2)) {
                k6.b.a(th, thN2);
            }
        }
    }

    private final boolean o0(k1 k1Var, Throwable th) throws Throwable {
        if (q0.a() && !(!(k1Var instanceof b))) {
            throw new AssertionError();
        }
        if (q0.a() && !k1Var.b()) {
            throw new AssertionError();
        }
        a2 a2VarM = M(k1Var);
        if (a2VarM == null) {
            return false;
        }
        if (!l.a(f3034g, this, k1Var, new b(a2VarM, false, th))) {
            return false;
        }
        Z(a2VarM, th);
        return true;
    }

    private final Object p0(Object obj, Object obj2) {
        return !(obj instanceof k1) ? x1.f3047a : ((!(obj instanceof z0) && !(obj instanceof v1)) || (obj instanceof s) || (obj2 instanceof z)) ? q0((k1) obj, obj2) : n0((k1) obj, obj2) ? obj2 : x1.f3049c;
    }

    private final Object q0(k1 k1Var, Object obj) throws Throwable {
        a2 a2VarM = M(k1Var);
        if (a2VarM == null) {
            return x1.f3049c;
        }
        b bVar = k1Var instanceof b ? (b) k1Var : null;
        if (bVar == null) {
            bVar = new b(a2VarM, false, null);
        }
        synchronized (bVar) {
            if (bVar.h()) {
                return x1.f3047a;
            }
            bVar.k(true);
            if (bVar != k1Var && !l.a(f3034g, this, k1Var, bVar)) {
                return x1.f3049c;
            }
            if (q0.a() && !(!bVar.i())) {
                throw new AssertionError();
            }
            boolean zG = bVar.g();
            z zVar = obj instanceof z ? (z) obj : null;
            if (zVar != null) {
                bVar.a(zVar.f3061a);
            }
            Throwable thF = true ^ zG ? bVar.f() : null;
            k6.r rVar = k6.r.f14034a;
            if (thF != null) {
                Z(a2VarM, thF);
            }
            s sVarE = E(k1Var);
            return (sVarE == null || !r0(bVar, sVarE, obj)) ? D(bVar, obj) : x1.f3048b;
        }
    }

    private final boolean r0(b bVar, s sVar, Object obj) {
        while (p1.a.d(sVar.f3021k, false, false, new a(this, bVar, sVar, obj), 1, null) == b2.f2974g) {
            sVar = Y(sVar);
            if (sVar == null) {
                return false;
            }
        }
        return true;
    }

    private final Object s(Object obj) {
        Object objP0;
        do {
            Object objO = O();
            if (!(objO instanceof k1) || ((objO instanceof b) && ((b) objO).h())) {
                return x1.f3047a;
            }
            objP0 = p0(objO, new z(B(obj), false, 2, null));
        } while (objP0 == x1.f3049c);
        return objP0;
    }

    private final boolean v(Throwable th) {
        if (T()) {
            return true;
        }
        boolean z8 = th instanceof CancellationException;
        r rVarN = N();
        return (rVarN == null || rVarN == b2.f2974g) ? z8 : rVarN.f(th) || z8;
    }

    private final void z(k1 k1Var, Object obj) throws Throwable {
        r rVarN = N();
        if (rVarN != null) {
            rVarN.c();
            h0(b2.f2974g);
        }
        z zVar = obj instanceof z ? (z) obj : null;
        Throwable th = zVar != null ? zVar.f3061a : null;
        if (!(k1Var instanceof v1)) {
            a2 a2VarE = k1Var.e();
            if (a2VarE == null) {
                return;
            }
            a0(a2VarE, th);
            return;
        }
        try {
            ((v1) k1Var).y(th);
        } catch (Throwable th2) {
            Q(new c0("Exception in completion handler " + k1Var + " for " + this, th2));
        }
    }

    @Override // b7.t
    public final void C(d2 d2Var) throws Throwable {
        q(d2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Throwable] */
    @Override // b7.d2
    public CancellationException F() {
        CancellationException cancellationExceptionF;
        Object objO = O();
        if (objO instanceof b) {
            cancellationExceptionF = ((b) objO).f();
        } else if (objO instanceof z) {
            cancellationExceptionF = ((z) objO).f3061a;
        } else {
            if (objO instanceof k1) {
                throw new IllegalStateException(kotlin.jvm.internal.i.k("Cannot be cancelling child in this state: ", objO).toString());
            }
            cancellationExceptionF = null;
        }
        CancellationException cancellationException = cancellationExceptionF instanceof CancellationException ? cancellationExceptionF : null;
        return cancellationException == null ? new q1(kotlin.jvm.internal.i.k("Parent job is ", j0(objO)), cancellationExceptionF, this) : cancellationException;
    }

    public boolean I() {
        return true;
    }

    public boolean J() {
        return false;
    }

    @Override // b7.p1
    public void L(CancellationException cancellationException) throws Throwable {
        if (cancellationException == null) {
            cancellationException = new q1(w(), null, this);
        }
        r(cancellationException);
    }

    public final r N() {
        return (r) this._parentHandle;
    }

    public final Object O() {
        while (true) {
            Object obj = this._state;
            if (!(obj instanceof kotlinx.coroutines.internal.u)) {
                return obj;
            }
            ((kotlinx.coroutines.internal.u) obj).c(this);
        }
    }

    protected boolean P(Throwable th) {
        return false;
    }

    public void Q(Throwable th) throws Throwable {
        throw th;
    }

    protected final void R(p1 p1Var) {
        if (q0.a()) {
            if (!(N() == null)) {
                throw new AssertionError();
            }
        }
        if (p1Var == null) {
            h0(b2.f2974g);
            return;
        }
        p1Var.start();
        r rVarF = p1Var.f(this);
        h0(rVarF);
        if (S()) {
            rVarF.c();
            h0(b2.f2974g);
        }
    }

    public final boolean S() {
        return !(O() instanceof k1);
    }

    protected boolean T() {
        return false;
    }

    public final Object V(Object obj) {
        Object objP0;
        do {
            objP0 = p0(O(), obj);
            if (objP0 == x1.f3047a) {
                throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + obj, G(obj));
            }
        } while (objP0 == x1.f3049c);
        return objP0;
    }

    public String X() {
        return r0.a(this);
    }

    @Override // b7.p1
    public boolean b() {
        Object objO = O();
        return (objO instanceof k1) && ((k1) objO).b();
    }

    protected void b0(Throwable th) {
    }

    protected void c0(Object obj) {
    }

    protected void d0() {
    }

    @Override // b7.p1
    public final y0 e(boolean z8, boolean z9, u6.l<? super Throwable, k6.r> lVar) {
        v1 v1VarW = W(lVar, z8);
        while (true) {
            Object objO = O();
            if (objO instanceof z0) {
                z0 z0Var = (z0) objO;
                if (!z0Var.b()) {
                    e0(z0Var);
                } else if (l.a(f3034g, this, objO, v1VarW)) {
                    return v1VarW;
                }
            } else {
                if (!(objO instanceof k1)) {
                    if (z9) {
                        z zVar = objO instanceof z ? (z) objO : null;
                        lVar.invoke(zVar != null ? zVar.f3061a : null);
                    }
                    return b2.f2974g;
                }
                a2 a2VarE = ((k1) objO).e();
                if (a2VarE != null) {
                    y0 y0Var = b2.f2974g;
                    if (z8 && (objO instanceof b)) {
                        synchronized (objO) {
                            thF = ((b) objO).f();
                            if (thF == null || ((lVar instanceof s) && !((b) objO).h())) {
                                if (n(objO, a2VarE, v1VarW)) {
                                    if (thF == null) {
                                        return v1VarW;
                                    }
                                    y0Var = v1VarW;
                                }
                            }
                            k6.r rVar = k6.r.f14034a;
                        }
                    }
                    if (thF != null) {
                        if (z9) {
                            lVar.invoke(thF);
                        }
                        return y0Var;
                    }
                    if (n(objO, a2VarE, v1VarW)) {
                        return v1VarW;
                    }
                } else {
                    if (objO == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    }
                    f0((v1) objO);
                }
            }
        }
    }

    @Override // b7.p1
    public final r f(t tVar) {
        return (r) p1.a.d(this, true, false, new s(tVar), 2, null);
    }

    @Override // n6.g
    public <R> R fold(R r8, u6.p<? super R, ? super g.b, ? extends R> pVar) {
        return (R) p1.a.b(this, r8, pVar);
    }

    public final void g0(v1 v1Var) {
        Object objO;
        do {
            objO = O();
            if (!(objO instanceof v1)) {
                if (!(objO instanceof k1) || ((k1) objO).e() == null) {
                    return;
                }
                v1Var.u();
                return;
            }
            if (objO != v1Var) {
                return;
            }
        } while (!l.a(f3034g, this, objO, x1.f3053g));
    }

    @Override // n6.g.b, n6.g
    public <E extends g.b> E get(g.c<E> cVar) {
        return (E) p1.a.c(this, cVar);
    }

    @Override // n6.g.b
    public final g.c<?> getKey() {
        return p1.f3013c;
    }

    @Override // b7.p1
    public final CancellationException h() {
        Object objO = O();
        if (!(objO instanceof b)) {
            if (objO instanceof k1) {
                throw new IllegalStateException(kotlin.jvm.internal.i.k("Job is still new or active: ", this).toString());
            }
            return objO instanceof z ? l0(this, ((z) objO).f3061a, null, 1, null) : new q1(kotlin.jvm.internal.i.k(r0.a(this), " has completed normally"), null, this);
        }
        Throwable thF = ((b) objO).f();
        if (thF != null) {
            return k0(thF, kotlin.jvm.internal.i.k(r0.a(this), " is cancelling"));
        }
        throw new IllegalStateException(kotlin.jvm.internal.i.k("Job is still new or active: ", this).toString());
    }

    public final void h0(r rVar) {
        this._parentHandle = rVar;
    }

    protected final CancellationException k0(Throwable th, String str) {
        CancellationException q1Var = th instanceof CancellationException ? (CancellationException) th : null;
        if (q1Var == null) {
            if (str == null) {
                str = w();
            }
            q1Var = new q1(str, th, this);
        }
        return q1Var;
    }

    public final String m0() {
        return X() + '{' + j0(O()) + '}';
    }

    @Override // n6.g
    public n6.g minusKey(g.c<?> cVar) {
        return p1.a.e(this, cVar);
    }

    protected void p(Object obj) {
    }

    @Override // n6.g
    public n6.g plus(n6.g gVar) {
        return p1.a.f(this, gVar);
    }

    public final boolean q(Object obj) throws Throwable {
        Object objU = x1.f3047a;
        if (J() && (objU = s(obj)) == x1.f3048b) {
            return true;
        }
        if (objU == x1.f3047a) {
            objU = U(obj);
        }
        if (objU == x1.f3047a || objU == x1.f3048b) {
            return true;
        }
        if (objU == x1.f3050d) {
            return false;
        }
        p(objU);
        return true;
    }

    public void r(Throwable th) throws Throwable {
        q(th);
    }

    @Override // b7.p1
    public final boolean start() {
        int iI0;
        do {
            iI0 = i0(O());
            if (iI0 == 0) {
                return false;
            }
        } while (iI0 != 1);
        return true;
    }

    public String toString() {
        return m0() + '@' + r0.b(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String w() {
        return "Job was cancelled";
    }

    public boolean x(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return q(th) && I();
    }
}
