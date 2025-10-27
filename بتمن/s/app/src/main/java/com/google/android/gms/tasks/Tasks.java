package com.google.android.gms.tasks;

import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes.dex */
public final class Tasks {
    private Tasks() {
    }

    public static <TResult> TResult a(Task<TResult> task) throws ExecutionException, InterruptedException {
        Preconditions.i();
        Preconditions.l(task, "Task must not be null");
        if (task.m()) {
            return (TResult) e(task);
        }
        a aVar = new a(null);
        f(task, aVar);
        aVar.b();
        return (TResult) e(task);
    }

    public static <TResult> TResult b(Task<TResult> task, long j8, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        Preconditions.i();
        Preconditions.l(task, "Task must not be null");
        Preconditions.l(timeUnit, "TimeUnit must not be null");
        if (task.m()) {
            return (TResult) e(task);
        }
        a aVar = new a(null);
        f(task, aVar);
        if (aVar.e(j8, timeUnit)) {
            return (TResult) e(task);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }

    public static <TResult> Task<TResult> c(Exception exc) {
        w wVar = new w();
        wVar.p(exc);
        return wVar;
    }

    public static <TResult> Task<TResult> d(TResult tresult) {
        w wVar = new w();
        wVar.q(tresult);
        return wVar;
    }

    private static <TResult> TResult e(Task<TResult> task) throws ExecutionException {
        if (task.n()) {
            return task.j();
        }
        if (task.l()) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(task.i());
    }

    private static <T> void f(Task<T> task, b<? super T> bVar) {
        Executor executor = TaskExecutors.f10315b;
        task.e(executor, bVar);
        task.d(executor, bVar);
        task.a(executor, bVar);
    }
}
