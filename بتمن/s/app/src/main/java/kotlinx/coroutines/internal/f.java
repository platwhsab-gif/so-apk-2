package kotlinx.coroutines.internal;

import b7.a1;
import b7.g2;
import b7.q0;
import b7.r0;
import b7.u0;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public final class f<T> extends u0<T> implements kotlin.coroutines.jvm.internal.e, n6.d<T> {

    /* renamed from: n, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f14075n = AtomicReferenceFieldUpdater.newUpdater(f.class, Object.class, "_reusableCancellableContinuation");
    private volatile /* synthetic */ Object _reusableCancellableContinuation;

    /* renamed from: j, reason: collision with root package name */
    public final b7.g0 f14076j;

    /* renamed from: k, reason: collision with root package name */
    public final n6.d<T> f14077k;

    /* renamed from: l, reason: collision with root package name */
    public Object f14078l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f14079m;

    /* JADX WARN: Multi-variable type inference failed */
    public f(b7.g0 g0Var, n6.d<? super T> dVar) {
        super(-1);
        this.f14076j = g0Var;
        this.f14077k = dVar;
        this.f14078l = g.f14084a;
        this.f14079m = c0.b(getContext());
        this._reusableCancellableContinuation = null;
    }

    private final b7.m<?> o() {
        Object obj = this._reusableCancellableContinuation;
        if (obj instanceof b7.m) {
            return (b7.m) obj;
        }
        return null;
    }

    @Override // b7.u0
    public void b(Object obj, Throwable th) {
        if (obj instanceof b7.a0) {
            ((b7.a0) obj).f2964b.invoke(th);
        }
    }

    @Override // b7.u0
    public n6.d<T> d() {
        return this;
    }

    @Override // kotlin.coroutines.jvm.internal.e
    public kotlin.coroutines.jvm.internal.e getCallerFrame() {
        n6.d<T> dVar = this.f14077k;
        if (dVar instanceof kotlin.coroutines.jvm.internal.e) {
            return (kotlin.coroutines.jvm.internal.e) dVar;
        }
        return null;
    }

    @Override // n6.d
    public n6.g getContext() {
        return this.f14077k.getContext();
    }

    @Override // kotlin.coroutines.jvm.internal.e
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // b7.u0
    public Object l() {
        Object obj = this.f14078l;
        if (q0.a()) {
            if (!(obj != g.f14084a)) {
                throw new AssertionError();
            }
        }
        this.f14078l = g.f14084a;
        return obj;
    }

    public final void m() {
        while (this._reusableCancellableContinuation == g.f14085b) {
        }
    }

    public final b7.m<T> n() {
        while (true) {
            Object obj = this._reusableCancellableContinuation;
            if (obj == null) {
                this._reusableCancellableContinuation = g.f14085b;
                return null;
            }
            if (obj instanceof b7.m) {
                if (b7.l.a(f14075n, this, obj, g.f14085b)) {
                    return (b7.m) obj;
                }
            } else if (obj != g.f14085b && !(obj instanceof Throwable)) {
                throw new IllegalStateException(kotlin.jvm.internal.i.k("Inconsistent state ", obj).toString());
            }
        }
    }

    public final boolean p() {
        return this._reusableCancellableContinuation != null;
    }

    public final boolean q(Throwable th) {
        while (true) {
            Object obj = this._reusableCancellableContinuation;
            y yVar = g.f14085b;
            if (kotlin.jvm.internal.i.a(obj, yVar)) {
                if (b7.l.a(f14075n, this, yVar, th)) {
                    return true;
                }
            } else {
                if (obj instanceof Throwable) {
                    return true;
                }
                if (b7.l.a(f14075n, this, obj, null)) {
                    return false;
                }
            }
        }
    }

    public final void r() {
        m();
        b7.m<?> mVarO = o();
        if (mVarO == null) {
            return;
        }
        mVarO.s();
    }

    @Override // n6.d
    public void resumeWith(Object obj) {
        n6.g context = this.f14077k.getContext();
        Object objD = b7.d0.d(obj, null, 1, null);
        if (this.f14076j.N(context)) {
            this.f14078l = objD;
            this.f3027i = 0;
            this.f14076j.M(context, this);
            return;
        }
        q0.a();
        a1 a1VarA = g2.f2985a.a();
        if (a1VarA.a0()) {
            this.f14078l = objD;
            this.f3027i = 0;
            a1VarA.W(this);
            return;
        }
        a1VarA.Y(true);
        try {
            n6.g context2 = getContext();
            Object objC = c0.c(context2, this.f14079m);
            try {
                this.f14077k.resumeWith(obj);
                k6.r rVar = k6.r.f14034a;
                while (a1VarA.c0()) {
                }
            } finally {
                c0.a(context2, objC);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public final Throwable s(b7.k<?> kVar) {
        y yVar;
        do {
            Object obj = this._reusableCancellableContinuation;
            yVar = g.f14085b;
            if (obj != yVar) {
                if (!(obj instanceof Throwable)) {
                    throw new IllegalStateException(kotlin.jvm.internal.i.k("Inconsistent state ", obj).toString());
                }
                if (b7.l.a(f14075n, this, obj, null)) {
                    return (Throwable) obj;
                }
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
        } while (!b7.l.a(f14075n, this, yVar, kVar));
        return null;
    }

    public String toString() {
        return "DispatchedContinuation[" + this.f14076j + ", " + r0.c(this.f14077k) + ']';
    }
}
