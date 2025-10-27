package com.bumptech.glide.load.engine.executor;

import android.os.Process;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Log;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes.dex */
public final class GlideExecutor implements ExecutorService {

    /* renamed from: h, reason: collision with root package name */
    private static final long f3584h = TimeUnit.SECONDS.toMillis(10);

    /* renamed from: i, reason: collision with root package name */
    private static volatile int f3585i;

    /* renamed from: g, reason: collision with root package name */
    private final ExecutorService f3586g;

    public static final class Builder {

        /* renamed from: a, reason: collision with root package name */
        private final boolean f3587a;

        /* renamed from: b, reason: collision with root package name */
        private int f3588b;

        /* renamed from: c, reason: collision with root package name */
        private int f3589c;

        /* renamed from: d, reason: collision with root package name */
        private UncaughtThrowableStrategy f3590d = UncaughtThrowableStrategy.f3596d;

        /* renamed from: e, reason: collision with root package name */
        private String f3591e;

        /* renamed from: f, reason: collision with root package name */
        private long f3592f;

        Builder(boolean z8) {
            this.f3587a = z8;
        }

        public GlideExecutor a() {
            if (TextUtils.isEmpty(this.f3591e)) {
                throw new IllegalArgumentException("Name must be non-null and non-empty, but given: " + this.f3591e);
            }
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(this.f3588b, this.f3589c, this.f3592f, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new a(this.f3591e, this.f3590d, this.f3587a));
            if (this.f3592f != 0) {
                threadPoolExecutor.allowCoreThreadTimeOut(true);
            }
            return new GlideExecutor(threadPoolExecutor);
        }

        public Builder b(String str) {
            this.f3591e = str;
            return this;
        }

        public Builder c(int i8) {
            this.f3588b = i8;
            this.f3589c = i8;
            return this;
        }
    }

    public interface UncaughtThrowableStrategy {

        /* renamed from: a, reason: collision with root package name */
        public static final UncaughtThrowableStrategy f3593a = new a();

        /* renamed from: b, reason: collision with root package name */
        public static final UncaughtThrowableStrategy f3594b;

        /* renamed from: c, reason: collision with root package name */
        public static final UncaughtThrowableStrategy f3595c;

        /* renamed from: d, reason: collision with root package name */
        public static final UncaughtThrowableStrategy f3596d;

        class a implements UncaughtThrowableStrategy {
            a() {
            }

            @Override // com.bumptech.glide.load.engine.executor.GlideExecutor.UncaughtThrowableStrategy
            public void a(Throwable th) {
            }
        }

        class b implements UncaughtThrowableStrategy {
            b() {
            }

            @Override // com.bumptech.glide.load.engine.executor.GlideExecutor.UncaughtThrowableStrategy
            public void a(Throwable th) {
                if (th == null || !Log.isLoggable("GlideExecutor", 6)) {
                    return;
                }
                Log.e("GlideExecutor", "Request threw uncaught throwable", th);
            }
        }

        class c implements UncaughtThrowableStrategy {
            c() {
            }

            @Override // com.bumptech.glide.load.engine.executor.GlideExecutor.UncaughtThrowableStrategy
            public void a(Throwable th) {
                if (th != null) {
                    throw new RuntimeException("Request threw uncaught throwable", th);
                }
            }
        }

        static {
            b bVar = new b();
            f3594b = bVar;
            f3595c = new c();
            f3596d = bVar;
        }

        void a(Throwable th);
    }

    private static final class a implements ThreadFactory {

        /* renamed from: a, reason: collision with root package name */
        private final String f3597a;

        /* renamed from: b, reason: collision with root package name */
        final UncaughtThrowableStrategy f3598b;

        /* renamed from: c, reason: collision with root package name */
        final boolean f3599c;

        /* renamed from: d, reason: collision with root package name */
        private int f3600d;

        /* renamed from: com.bumptech.glide.load.engine.executor.GlideExecutor$a$a, reason: collision with other inner class name */
        class C0060a extends Thread {
            C0060a(Runnable runnable, String str) {
                super(runnable, str);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() throws SecurityException, IllegalArgumentException {
                Process.setThreadPriority(9);
                if (a.this.f3599c) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    super.run();
                } catch (Throwable th) {
                    a.this.f3598b.a(th);
                }
            }
        }

        a(String str, UncaughtThrowableStrategy uncaughtThrowableStrategy, boolean z8) {
            this.f3597a = str;
            this.f3598b = uncaughtThrowableStrategy;
            this.f3599c = z8;
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            C0060a c0060a;
            c0060a = new C0060a(runnable, "glide-" + this.f3597a + "-thread-" + this.f3600d);
            this.f3600d = this.f3600d + 1;
            return c0060a;
        }
    }

    GlideExecutor(ExecutorService executorService) {
        this.f3586g = executorService;
    }

    public static int a() {
        if (f3585i == 0) {
            f3585i = Math.min(4, com.bumptech.glide.load.engine.executor.a.a());
        }
        return f3585i;
    }

    public static Builder b() {
        return new Builder(true).c(a() >= 4 ? 2 : 1).b("animation");
    }

    public static GlideExecutor c() {
        return b().a();
    }

    public static Builder d() {
        return new Builder(true).c(1).b("disk-cache");
    }

    public static GlideExecutor e() {
        return d().a();
    }

    public static Builder f() {
        return new Builder(false).c(a()).b("source");
    }

    public static GlideExecutor g() {
        return f().a();
    }

    public static GlideExecutor h() {
        return new GlideExecutor(new ThreadPoolExecutor(0, Integer.MAX_VALUE, f3584h, TimeUnit.MILLISECONDS, new SynchronousQueue(), new a("source-unlimited", UncaughtThrowableStrategy.f3596d, false)));
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j8, TimeUnit timeUnit) throws InterruptedException {
        return this.f3586g.awaitTermination(j8, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f3586g.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection) throws InterruptedException {
        return this.f3586g.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j8, TimeUnit timeUnit) throws InterruptedException {
        return this.f3586g.invokeAll(collection, j8, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection) throws ExecutionException, InterruptedException {
        return (T) this.f3586g.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection, long j8, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return (T) this.f3586g.invokeAny(collection, j8, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f3586g.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f3586g.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        this.f3586g.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        return this.f3586g.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable runnable) {
        return this.f3586g.submit(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Runnable runnable, T t8) {
        return this.f3586g.submit(runnable, t8);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Callable<T> callable) {
        return this.f3586g.submit(callable);
    }

    public String toString() {
        return this.f3586g.toString();
    }
}
