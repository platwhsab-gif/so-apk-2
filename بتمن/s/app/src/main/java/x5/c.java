package x5;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static ScheduledExecutorService f18744a;

    /* renamed from: b, reason: collision with root package name */
    private static Handler f18745b;

    public static ExecutorService a() {
        if (f18744a == null) {
            d();
        }
        return f18744a;
    }

    public static void b(Runnable runnable) {
        if (f18745b == null) {
            f();
        }
        f18745b.post(runnable);
    }

    public static void c(Runnable runnable, long j8) {
        if (f18744a == null) {
            d();
        }
        f18744a.schedule(runnable, j8, TimeUnit.MILLISECONDS);
    }

    private static synchronized void d() {
        if (f18744a == null) {
            f18744a = Executors.newSingleThreadScheduledExecutor();
        }
    }

    public static void e(Runnable runnable) {
        if (f18744a == null) {
            d();
        }
        f18744a.submit(runnable);
    }

    private static synchronized void f() {
        if (f18745b == null) {
            f18745b = new Handler(Looper.getMainLooper());
        }
    }
}
