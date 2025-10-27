package kotlinx.coroutines.internal;

import b7.p1;

/* loaded from: classes.dex */
public class w<T> extends b7.a<T> implements kotlin.coroutines.jvm.internal.e {

    /* renamed from: i, reason: collision with root package name */
    public final n6.d<T> f14124i;

    @Override // b7.w1
    protected final boolean T() {
        return true;
    }

    @Override // kotlin.coroutines.jvm.internal.e
    public final kotlin.coroutines.jvm.internal.e getCallerFrame() {
        n6.d<T> dVar = this.f14124i;
        if (dVar instanceof kotlin.coroutines.jvm.internal.e) {
            return (kotlin.coroutines.jvm.internal.e) dVar;
        }
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.e
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // b7.w1
    protected void p(Object obj) {
        g.c(o6.c.c(this.f14124i), b7.d0.a(obj, this.f14124i), null, 2, null);
    }

    @Override // b7.a
    protected void s0(Object obj) {
        n6.d<T> dVar = this.f14124i;
        dVar.resumeWith(b7.d0.a(obj, dVar));
    }

    public final p1 w0() {
        b7.r rVarN = N();
        if (rVarN == null) {
            return null;
        }
        return rVarN.getParent();
    }
}
