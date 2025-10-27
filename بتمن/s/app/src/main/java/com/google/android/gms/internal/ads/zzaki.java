package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

@zzadh
/* loaded from: classes.dex */
public final class zzaki {

    /* renamed from: a, reason: collision with root package name */
    public static final zzaod f8050a;

    /* renamed from: b, reason: collision with root package name */
    private static final zzaod f8051b;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f8050a = zzaoe.a(new ThreadPoolExecutor(2, Integer.MAX_VALUE, 10L, timeUnit, new SynchronousQueue(), d("Default")));
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(5, 5, 10L, timeUnit, new LinkedBlockingQueue(), d("Loader"));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f8051b = zzaoe.a(threadPoolExecutor);
    }

    public static <T> zzanz<T> a(Callable<T> callable) {
        return f8050a.submit(callable);
    }

    public static zzanz<?> b(Runnable runnable) {
        return f8050a.submit(runnable);
    }

    public static zzanz<?> c(Runnable runnable) {
        return f8051b.submit(runnable);
    }

    private static ThreadFactory d(String str) {
        return new r2(str);
    }
}
