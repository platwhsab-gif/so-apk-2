package i;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class a extends c {

    /* renamed from: c, reason: collision with root package name */
    private static volatile a f12042c;

    /* renamed from: d, reason: collision with root package name */
    private static final Executor f12043d = new ExecutorC0126a();

    /* renamed from: e, reason: collision with root package name */
    private static final Executor f12044e = new b();

    /* renamed from: a, reason: collision with root package name */
    private c f12045a;

    /* renamed from: b, reason: collision with root package name */
    private c f12046b;

    /* renamed from: i.a$a, reason: collision with other inner class name */
    static class ExecutorC0126a implements Executor {
        ExecutorC0126a() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            a.f().d(runnable);
        }
    }

    static class b implements Executor {
        b() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            a.f().a(runnable);
        }
    }

    private a() {
        i.b bVar = new i.b();
        this.f12046b = bVar;
        this.f12045a = bVar;
    }

    public static Executor e() {
        return f12044e;
    }

    public static a f() {
        if (f12042c != null) {
            return f12042c;
        }
        synchronized (a.class) {
            if (f12042c == null) {
                f12042c = new a();
            }
        }
        return f12042c;
    }

    @Override // i.c
    public void a(Runnable runnable) {
        this.f12045a.a(runnable);
    }

    @Override // i.c
    public boolean c() {
        return this.f12045a.c();
    }

    @Override // i.c
    public void d(Runnable runnable) {
        this.f12045a.d(runnable);
    }
}
