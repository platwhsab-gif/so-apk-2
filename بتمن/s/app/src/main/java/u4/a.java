package u4;

import io.flutter.embedding.engine.FlutterJNI;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import y4.d;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: e, reason: collision with root package name */
    private static a f17078e;

    /* renamed from: f, reason: collision with root package name */
    private static boolean f17079f;

    /* renamed from: a, reason: collision with root package name */
    private d f17080a;

    /* renamed from: b, reason: collision with root package name */
    private x4.a f17081b;

    /* renamed from: c, reason: collision with root package name */
    private FlutterJNI.c f17082c;

    /* renamed from: d, reason: collision with root package name */
    private ExecutorService f17083d;

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private d f17084a;

        /* renamed from: b, reason: collision with root package name */
        private x4.a f17085b;

        /* renamed from: c, reason: collision with root package name */
        private FlutterJNI.c f17086c;

        /* renamed from: d, reason: collision with root package name */
        private ExecutorService f17087d;

        /* renamed from: u4.a$b$a, reason: collision with other inner class name */
        private class ThreadFactoryC0209a implements ThreadFactory {

            /* renamed from: a, reason: collision with root package name */
            private int f17088a;

            private ThreadFactoryC0209a() {
                this.f17088a = 0;
            }

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable);
                StringBuilder sb = new StringBuilder();
                sb.append("flutter-worker-");
                int i8 = this.f17088a;
                this.f17088a = i8 + 1;
                sb.append(i8);
                thread.setName(sb.toString());
                return thread;
            }
        }

        private void b() {
            if (this.f17086c == null) {
                this.f17086c = new FlutterJNI.c();
            }
            if (this.f17087d == null) {
                this.f17087d = Executors.newCachedThreadPool(new ThreadFactoryC0209a());
            }
            if (this.f17084a == null) {
                this.f17084a = new d(this.f17086c.a(), this.f17087d);
            }
        }

        public a a() {
            b();
            return new a(this.f17084a, this.f17085b, this.f17086c, this.f17087d);
        }
    }

    private a(d dVar, x4.a aVar, FlutterJNI.c cVar, ExecutorService executorService) {
        this.f17080a = dVar;
        this.f17081b = aVar;
        this.f17082c = cVar;
        this.f17083d = executorService;
    }

    public static a e() {
        f17079f = true;
        if (f17078e == null) {
            f17078e = new b().a();
        }
        return f17078e;
    }

    public x4.a a() {
        return this.f17081b;
    }

    public ExecutorService b() {
        return this.f17083d;
    }

    public d c() {
        return this.f17080a;
    }

    public FlutterJNI.c d() {
        return this.f17082c;
    }
}
