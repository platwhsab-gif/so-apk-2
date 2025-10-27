package b7;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes.dex */
public final class h1 extends g1 {

    /* renamed from: i, reason: collision with root package name */
    private final Executor f2988i;

    public h1(Executor executor) {
        this.f2988i = executor;
        kotlinx.coroutines.internal.d.a(V());
    }

    private final void U(n6.g gVar, RejectedExecutionException rejectedExecutionException) {
        t1.c(gVar, f1.a("The task was rejected", rejectedExecutionException));
    }

    @Override // b7.g0
    public void M(n6.g gVar, Runnable runnable) {
        try {
            Executor executorV = V();
            c.a();
            executorV.execute(runnable);
        } catch (RejectedExecutionException e8) {
            c.a();
            U(gVar, e8);
            x0.b().M(gVar, runnable);
        }
    }

    public Executor V() {
        return this.f2988i;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Executor executorV = V();
        ExecutorService executorService = executorV instanceof ExecutorService ? (ExecutorService) executorV : null;
        if (executorService == null) {
            return;
        }
        executorService.shutdown();
    }

    public boolean equals(Object obj) {
        return (obj instanceof h1) && ((h1) obj).V() == V();
    }

    public int hashCode() {
        return System.identityHashCode(V());
    }

    @Override // b7.g0
    public String toString() {
        return V().toString();
    }
}
