package u;

import android.os.Handler;
import android.os.Process;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes.dex */
class g {

    private static class a implements ThreadFactory {

        /* renamed from: a, reason: collision with root package name */
        private String f16702a;

        /* renamed from: b, reason: collision with root package name */
        private int f16703b;

        /* renamed from: u.g$a$a, reason: collision with other inner class name */
        private static class C0205a extends Thread {

            /* renamed from: g, reason: collision with root package name */
            private final int f16704g;

            C0205a(Runnable runnable, String str, int i8) {
                super(runnable, str);
                this.f16704g = i8;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() throws SecurityException, IllegalArgumentException {
                Process.setThreadPriority(this.f16704g);
                super.run();
            }
        }

        a(String str, int i8) {
            this.f16702a = str;
            this.f16703b = i8;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new C0205a(runnable, this.f16702a, this.f16703b);
        }
    }

    private static class b<T> implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        private Callable<T> f16705g;

        /* renamed from: h, reason: collision with root package name */
        private w.a<T> f16706h;

        /* renamed from: i, reason: collision with root package name */
        private Handler f16707i;

        class a implements Runnable {

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ w.a f16708g;

            /* renamed from: h, reason: collision with root package name */
            final /* synthetic */ Object f16709h;

            a(w.a aVar, Object obj) {
                this.f16708g = aVar;
                this.f16709h = obj;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                this.f16708g.accept(this.f16709h);
            }
        }

        b(Handler handler, Callable<T> callable, w.a<T> aVar) {
            this.f16705g = callable;
            this.f16706h = aVar;
            this.f16707i = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            T tCall;
            try {
                tCall = this.f16705g.call();
            } catch (Exception unused) {
                tCall = null;
            }
            this.f16707i.post(new a(this.f16706h, tCall));
        }
    }

    static ThreadPoolExecutor a(String str, int i8, int i9) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, i9, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new a(str, i8));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    static <T> void b(Executor executor, Callable<T> callable, w.a<T> aVar) {
        executor.execute(new b(u.b.a(), callable, aVar));
    }

    static <T> T c(ExecutorService executorService, Callable<T> callable, int i8) throws InterruptedException {
        try {
            return executorService.submit(callable).get(i8, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e8) {
            throw e8;
        } catch (ExecutionException e9) {
            throw new RuntimeException(e9);
        } catch (TimeoutException unused) {
            throw new InterruptedException("timeout");
        }
    }
}
