package com.evernote.android.job;

import android.os.Build;
import java.util.EnumMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private static final EnumMap<c, Boolean> f4303a;

    /* renamed from: b, reason: collision with root package name */
    private static final o0.d f4304b = new o0.d("JobConfig");

    /* renamed from: c, reason: collision with root package name */
    private static final ExecutorService f4305c;

    /* renamed from: d, reason: collision with root package name */
    private static volatile boolean f4306d;

    /* renamed from: e, reason: collision with root package name */
    private static volatile boolean f4307e;

    /* renamed from: f, reason: collision with root package name */
    private static volatile long f4308f;

    /* renamed from: g, reason: collision with root package name */
    private static volatile boolean f4309g;

    /* renamed from: h, reason: collision with root package name */
    private static volatile int f4310h;

    /* renamed from: i, reason: collision with root package name */
    private static volatile boolean f4311i;

    /* renamed from: j, reason: collision with root package name */
    private static volatile o0.b f4312j;

    /* renamed from: k, reason: collision with root package name */
    private static volatile ExecutorService f4313k;

    /* renamed from: l, reason: collision with root package name */
    private static volatile boolean f4314l;

    static class a implements ThreadFactory {

        /* renamed from: a, reason: collision with root package name */
        private final AtomicInteger f4315a = new AtomicInteger();

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "AndroidJob-" + this.f4315a.incrementAndGet());
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            if (thread.getPriority() != 5) {
                thread.setPriority(5);
            }
            return thread;
        }
    }

    static {
        ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool(new a());
        f4305c = executorServiceNewCachedThreadPool;
        f4307e = false;
        f4308f = 3000L;
        f4309g = false;
        f4310h = 0;
        f4311i = false;
        f4312j = o0.b.f15134a;
        f4313k = executorServiceNewCachedThreadPool;
        f4314l = false;
        f4303a = new EnumMap<>(c.class);
        for (c cVar : c.values()) {
            f4303a.put((EnumMap<c, Boolean>) cVar, (c) Boolean.TRUE);
        }
    }

    public static o0.b a() {
        return f4312j;
    }

    public static ExecutorService b() {
        return f4313k;
    }

    public static int c() {
        return f4310h;
    }

    public static long d() {
        return f4308f;
    }

    public static boolean e() {
        return f4306d && Build.VERSION.SDK_INT < 24;
    }

    public static boolean f(c cVar) {
        return f4303a.get(cVar).booleanValue();
    }

    public static boolean g() {
        return f4314l;
    }

    public static boolean h() {
        return f4307e;
    }

    public static boolean i() {
        return f4311i;
    }

    static boolean j() {
        return f4309g;
    }

    public static void k(c cVar, boolean z8) {
        f4303a.put((EnumMap<c, Boolean>) cVar, (c) Boolean.valueOf(z8));
        f4304b.l("setApiEnabled - %s, %b", cVar, Boolean.valueOf(z8));
    }

    public static void l(boolean z8) {
        f4307e = z8;
    }

    public static void m(boolean z8) {
        o0.d.j(z8);
    }
}
