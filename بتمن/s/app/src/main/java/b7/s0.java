package b7;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* loaded from: classes.dex */
public final class s0 extends b1 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* renamed from: m, reason: collision with root package name */
    public static final s0 f3022m;

    /* renamed from: n, reason: collision with root package name */
    private static final long f3023n;

    static {
        Long l8;
        s0 s0Var = new s0();
        f3022m = s0Var;
        a1.Z(s0Var, false, 1, null);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l8 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l8 = 1000L;
        }
        f3023n = timeUnit.toNanos(l8.longValue());
    }

    private s0() {
    }

    private final synchronized void u0() {
        if (w0()) {
            debugStatus = 3;
            p0();
            notifyAll();
        }
    }

    private final synchronized Thread v0() {
        Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
            _thread = thread;
            thread.setDaemon(true);
            thread.start();
        }
        return thread;
    }

    private final boolean w0() {
        int i8 = debugStatus;
        return i8 == 2 || i8 == 3;
    }

    private final synchronized boolean x0() {
        if (w0()) {
            return false;
        }
        debugStatus = 1;
        notifyAll();
        return true;
    }

    @Override // b7.c1
    protected Thread d0() {
        Thread thread = _thread;
        return thread == null ? v0() : thread;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zM0;
        g2.f2985a.c(this);
        c.a();
        try {
            if (!x0()) {
                if (zM0) {
                    return;
                } else {
                    return;
                }
            }
            long j8 = Long.MAX_VALUE;
            while (true) {
                Thread.interrupted();
                long jN0 = n0();
                if (jN0 == Long.MAX_VALUE) {
                    c.a();
                    long jNanoTime = System.nanoTime();
                    if (j8 == Long.MAX_VALUE) {
                        j8 = f3023n + jNanoTime;
                    }
                    long j9 = j8 - jNanoTime;
                    if (j9 <= 0) {
                        _thread = null;
                        u0();
                        c.a();
                        if (m0()) {
                            return;
                        }
                        d0();
                        return;
                    }
                    jN0 = x6.f.d(jN0, j9);
                } else {
                    j8 = Long.MAX_VALUE;
                }
                if (jN0 > 0) {
                    if (w0()) {
                        _thread = null;
                        u0();
                        c.a();
                        if (m0()) {
                            return;
                        }
                        d0();
                        return;
                    }
                    c.a();
                    LockSupport.parkNanos(this, jN0);
                }
            }
        } finally {
            _thread = null;
            u0();
            c.a();
            if (!m0()) {
                d0();
            }
        }
    }
}
