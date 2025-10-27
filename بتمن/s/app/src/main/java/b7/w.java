package b7;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class w extends g1 {

    /* renamed from: i, reason: collision with root package name */
    public static final w f3030i = new w();

    /* renamed from: j, reason: collision with root package name */
    private static final int f3031j;

    /* renamed from: k, reason: collision with root package name */
    private static boolean f3032k;
    private static volatile Executor pool;

    static {
        String property;
        int iIntValue;
        try {
            property = System.getProperty("kotlinx.coroutines.default.parallelism");
        } catch (Throwable unused) {
            property = null;
        }
        if (property == null) {
            iIntValue = -1;
        } else {
            Integer numF = a7.l.f(property);
            if (numF == null || numF.intValue() < 1) {
                throw new IllegalStateException(kotlin.jvm.internal.i.k("Expected positive number in kotlinx.coroutines.default.parallelism, but has ", property).toString());
            }
            iIntValue = numF.intValue();
        }
        f3031j = iIntValue;
    }

    private w() {
    }

    private final ExecutorService W() {
        final AtomicInteger atomicInteger = new AtomicInteger();
        return Executors.newFixedThreadPool(a0(), new ThreadFactory() { // from class: b7.v
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return w.X(atomicInteger, runnable);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread X(AtomicInteger atomicInteger, Runnable runnable) {
        Thread thread = new Thread(runnable, kotlin.jvm.internal.i.k("CommonPool-worker-", Integer.valueOf(atomicInteger.incrementAndGet())));
        thread.setDaemon(true);
        return thread;
    }

    private final ExecutorService Y() {
        Class<?> cls;
        Object objInvoke;
        if (System.getSecurityManager() != null) {
            return W();
        }
        ExecutorService executorService = null;
        try {
            cls = Class.forName("java.util.concurrent.ForkJoinPool");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls == null) {
            return W();
        }
        if (!f3032k && f3031j < 0) {
            try {
                objInvoke = cls.getMethod("commonPool", new Class[0]).invoke(null, new Object[0]);
            } catch (Throwable unused2) {
            }
            ExecutorService executorService2 = objInvoke instanceof ExecutorService ? (ExecutorService) objInvoke : null;
            if (executorService2 != null) {
                if (!f3030i.b0(cls, executorService2)) {
                    executorService2 = null;
                }
                if (executorService2 != null) {
                    return executorService2;
                }
            }
        }
        try {
            Object objNewInstance = cls.getConstructor(Integer.TYPE).newInstance(Integer.valueOf(f3030i.a0()));
            if (objNewInstance instanceof ExecutorService) {
                executorService = (ExecutorService) objNewInstance;
            }
        } catch (Throwable unused3) {
        }
        return executorService == null ? W() : executorService;
    }

    private final synchronized Executor Z() {
        Executor executorY;
        executorY = pool;
        if (executorY == null) {
            executorY = Y();
            pool = executorY;
        }
        return executorY;
    }

    private final int a0() {
        Integer numValueOf = Integer.valueOf(f3031j);
        if (!(numValueOf.intValue() > 0)) {
            numValueOf = null;
        }
        return numValueOf == null ? x6.f.a(Runtime.getRuntime().availableProcessors() - 1, 1) : numValueOf.intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c0() {
    }

    @Override // b7.g0
    public void M(n6.g gVar, Runnable runnable) {
        try {
            Executor executorZ = pool;
            if (executorZ == null) {
                executorZ = Z();
            }
            c.a();
            executorZ.execute(runnable);
        } catch (RejectedExecutionException unused) {
            c.a();
            s0.f3022m.j0(runnable);
        }
    }

    public final boolean b0(Class<?> cls, ExecutorService executorService) {
        executorService.submit(new Runnable() { // from class: b7.u
            @Override // java.lang.Runnable
            public final void run() {
                w.c0();
            }
        });
        Integer num = null;
        try {
            Object objInvoke = cls.getMethod("getPoolSize", new Class[0]).invoke(executorService, new Object[0]);
            if (objInvoke instanceof Integer) {
                num = (Integer) objInvoke;
            }
        } catch (Throwable unused) {
        }
        return num != null && num.intValue() >= 1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Close cannot be invoked on CommonPool".toString());
    }

    @Override // b7.g0
    public String toString() {
        return "CommonPool";
    }
}
