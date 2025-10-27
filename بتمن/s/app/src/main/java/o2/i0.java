package o2;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public final class i0 implements j0 {

    /* renamed from: d, reason: collision with root package name */
    public static final c f15188d = h(false, -9223372036854775807L);

    /* renamed from: e, reason: collision with root package name */
    public static final c f15189e = h(true, -9223372036854775807L);

    /* renamed from: f, reason: collision with root package name */
    public static final c f15190f;

    /* renamed from: g, reason: collision with root package name */
    public static final c f15191g;

    /* renamed from: a, reason: collision with root package name */
    private final ExecutorService f15192a;

    /* renamed from: b, reason: collision with root package name */
    private d<? extends e> f15193b;

    /* renamed from: c, reason: collision with root package name */
    private IOException f15194c;

    public interface b<T extends e> {
        void m(T t8, long j8, long j9);

        void r(T t8, long j8, long j9, boolean z8);

        c t(T t8, long j8, long j9, IOException iOException, int i8);
    }

    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        private final int f15195a;

        /* renamed from: b, reason: collision with root package name */
        private final long f15196b;

        private c(int i8, long j8) {
            this.f15195a = i8;
            this.f15196b = j8;
        }

        public boolean c() {
            int i8 = this.f15195a;
            return i8 == 0 || i8 == 1;
        }
    }

    @SuppressLint({"HandlerLeak"})
    private final class d<T extends e> extends Handler implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        public final int f15197g;

        /* renamed from: h, reason: collision with root package name */
        private final T f15198h;

        /* renamed from: i, reason: collision with root package name */
        private final long f15199i;

        /* renamed from: j, reason: collision with root package name */
        private b<T> f15200j;

        /* renamed from: k, reason: collision with root package name */
        private IOException f15201k;

        /* renamed from: l, reason: collision with root package name */
        private int f15202l;

        /* renamed from: m, reason: collision with root package name */
        private Thread f15203m;

        /* renamed from: n, reason: collision with root package name */
        private boolean f15204n;

        /* renamed from: o, reason: collision with root package name */
        private volatile boolean f15205o;

        public d(Looper looper, T t8, b<T> bVar, int i8, long j8) {
            super(looper);
            this.f15198h = t8;
            this.f15200j = bVar;
            this.f15197g = i8;
            this.f15199i = j8;
        }

        private void b() {
            this.f15201k = null;
            i0.this.f15192a.execute((Runnable) p2.a.e(i0.this.f15193b));
        }

        private void c() {
            i0.this.f15193b = null;
        }

        private long d() {
            return Math.min((this.f15202l - 1) * 1000, 5000);
        }

        public void a(boolean z8) {
            this.f15205o = z8;
            this.f15201k = null;
            if (hasMessages(0)) {
                this.f15204n = true;
                removeMessages(0);
                if (!z8) {
                    sendEmptyMessage(1);
                }
            } else {
                synchronized (this) {
                    this.f15204n = true;
                    this.f15198h.c();
                    Thread thread = this.f15203m;
                    if (thread != null) {
                        thread.interrupt();
                    }
                }
            }
            if (z8) {
                c();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                ((b) p2.a.e(this.f15200j)).r(this.f15198h, jElapsedRealtime, jElapsedRealtime - this.f15199i, true);
                this.f15200j = null;
            }
        }

        public void e(int i8) throws IOException {
            IOException iOException = this.f15201k;
            if (iOException != null && this.f15202l > i8) {
                throw iOException;
            }
        }

        public void f(long j8) {
            p2.a.f(i0.this.f15193b == null);
            i0.this.f15193b = this;
            if (j8 > 0) {
                sendEmptyMessageDelayed(0, j8);
            } else {
                b();
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (this.f15205o) {
                return;
            }
            int i8 = message.what;
            if (i8 == 0) {
                b();
                return;
            }
            if (i8 == 3) {
                throw ((Error) message.obj);
            }
            c();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j8 = jElapsedRealtime - this.f15199i;
            b bVar = (b) p2.a.e(this.f15200j);
            if (this.f15204n) {
                bVar.r(this.f15198h, jElapsedRealtime, j8, false);
                return;
            }
            int i9 = message.what;
            if (i9 == 1) {
                try {
                    bVar.m(this.f15198h, jElapsedRealtime, j8);
                    return;
                } catch (RuntimeException e8) {
                    p2.r.d("LoadTask", "Unexpected exception handling load completed", e8);
                    i0.this.f15194c = new h(e8);
                    return;
                }
            }
            if (i9 != 2) {
                return;
            }
            IOException iOException = (IOException) message.obj;
            this.f15201k = iOException;
            int i10 = this.f15202l + 1;
            this.f15202l = i10;
            c cVarT = bVar.t(this.f15198h, jElapsedRealtime, j8, iOException, i10);
            if (cVarT.f15195a == 3) {
                i0.this.f15194c = this.f15201k;
            } else if (cVarT.f15195a != 2) {
                if (cVarT.f15195a == 1) {
                    this.f15202l = 1;
                }
                f(cVarT.f15196b != -9223372036854775807L ? cVarT.f15196b : d());
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            h hVar;
            Message messageObtainMessage;
            boolean z8;
            try {
                synchronized (this) {
                    z8 = !this.f15204n;
                    this.f15203m = Thread.currentThread();
                }
                if (z8) {
                    p2.j0.a("load:" + this.f15198h.getClass().getSimpleName());
                    try {
                        this.f15198h.a();
                        p2.j0.c();
                    } catch (Throwable th) {
                        p2.j0.c();
                        throw th;
                    }
                }
                synchronized (this) {
                    this.f15203m = null;
                    Thread.interrupted();
                }
                if (this.f15205o) {
                    return;
                }
                sendEmptyMessage(1);
            } catch (IOException e8) {
                if (this.f15205o) {
                    return;
                }
                messageObtainMessage = obtainMessage(2, e8);
                messageObtainMessage.sendToTarget();
            } catch (Exception e9) {
                if (this.f15205o) {
                    return;
                }
                p2.r.d("LoadTask", "Unexpected exception loading stream", e9);
                hVar = new h(e9);
                messageObtainMessage = obtainMessage(2, hVar);
                messageObtainMessage.sendToTarget();
            } catch (OutOfMemoryError e10) {
                if (this.f15205o) {
                    return;
                }
                p2.r.d("LoadTask", "OutOfMemory error loading stream", e10);
                hVar = new h(e10);
                messageObtainMessage = obtainMessage(2, hVar);
                messageObtainMessage.sendToTarget();
            } catch (Error e11) {
                if (!this.f15205o) {
                    p2.r.d("LoadTask", "Unexpected error loading stream", e11);
                    obtainMessage(3, e11).sendToTarget();
                }
                throw e11;
            }
        }
    }

    public interface e {
        void a() throws IOException;

        void c();
    }

    public interface f {
        void h();
    }

    private static final class g implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        private final f f15207g;

        public g(f fVar) {
            this.f15207g = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f15207g.h();
        }
    }

    public static final class h extends IOException {
        public h(Throwable th) {
            super("Unexpected " + th.getClass().getSimpleName() + ": " + th.getMessage(), th);
        }
    }

    static {
        long j8 = -9223372036854775807L;
        f15190f = new c(2, j8);
        f15191g = new c(3, j8);
    }

    public i0(String str) {
        this.f15192a = p2.m0.C0("ExoPlayer:Loader:" + str);
    }

    public static c h(boolean z8, long j8) {
        return new c(z8 ? 1 : 0, j8);
    }

    @Override // o2.j0
    public void b() throws IOException {
        k(Integer.MIN_VALUE);
    }

    public void f() {
        ((d) p2.a.h(this.f15193b)).a(false);
    }

    public void g() {
        this.f15194c = null;
    }

    public boolean i() {
        return this.f15194c != null;
    }

    public boolean j() {
        return this.f15193b != null;
    }

    public void k(int i8) throws IOException {
        IOException iOException = this.f15194c;
        if (iOException != null) {
            throw iOException;
        }
        d<? extends e> dVar = this.f15193b;
        if (dVar != null) {
            if (i8 == Integer.MIN_VALUE) {
                i8 = dVar.f15197g;
            }
            dVar.e(i8);
        }
    }

    public void l() {
        m(null);
    }

    public void m(f fVar) {
        d<? extends e> dVar = this.f15193b;
        if (dVar != null) {
            dVar.a(true);
        }
        if (fVar != null) {
            this.f15192a.execute(new g(fVar));
        }
        this.f15192a.shutdown();
    }

    public <T extends e> long n(T t8, b<T> bVar, int i8) {
        Looper looper = (Looper) p2.a.h(Looper.myLooper());
        this.f15194c = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        new d(looper, t8, bVar, i8, jElapsedRealtime).f(0L);
        return jElapsedRealtime;
    }
}
