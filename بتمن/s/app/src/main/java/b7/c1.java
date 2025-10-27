package b7;

import b7.b1;
import java.util.concurrent.locks.LockSupport;

/* loaded from: classes.dex */
public abstract class c1 extends a1 {
    protected abstract Thread d0();

    protected final void e0(long j8, b1.a aVar) {
        if (q0.a()) {
            if (!(this != s0.f3022m)) {
                throw new AssertionError();
            }
        }
        s0.f3022m.q0(j8, aVar);
    }

    protected final void f0() {
        Thread threadD0 = d0();
        if (Thread.currentThread() != threadD0) {
            c.a();
            LockSupport.unpark(threadD0);
        }
    }
}
