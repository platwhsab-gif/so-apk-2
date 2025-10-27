package b7;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: classes.dex */
public final class t0<T> extends kotlinx.coroutines.internal.w<T> {

    /* renamed from: j, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f3025j = AtomicIntegerFieldUpdater.newUpdater(t0.class, "_decision");
    private volatile /* synthetic */ int _decision;

    private final boolean x0() {
        do {
            int i8 = this._decision;
            if (i8 != 0) {
                if (i8 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed".toString());
            }
        } while (!f3025j.compareAndSet(this, 0, 2));
        return true;
    }

    @Override // kotlinx.coroutines.internal.w, b7.w1
    protected void p(Object obj) {
        s0(obj);
    }

    @Override // kotlinx.coroutines.internal.w, b7.a
    protected void s0(Object obj) {
        if (x0()) {
            return;
        }
        kotlinx.coroutines.internal.g.c(o6.c.c(this.f14124i), d0.a(obj, this.f14124i), null, 2, null);
    }
}
