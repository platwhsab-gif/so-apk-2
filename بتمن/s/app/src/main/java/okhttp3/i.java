package okhttp3;

import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import n7.g;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: g, reason: collision with root package name */
    private static final Executor f15602g = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), l7.c.F("OkHttp ConnectionPool", true));

    /* renamed from: a, reason: collision with root package name */
    private final int f15603a;

    /* renamed from: b, reason: collision with root package name */
    private final long f15604b;

    /* renamed from: c, reason: collision with root package name */
    private final Runnable f15605c;

    /* renamed from: d, reason: collision with root package name */
    private final Deque<n7.c> f15606d;

    /* renamed from: e, reason: collision with root package name */
    final n7.d f15607e;

    /* renamed from: f, reason: collision with root package name */
    boolean f15608f;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            while (true) {
                long jA = i.this.a(System.nanoTime());
                if (jA == -1) {
                    return;
                }
                if (jA > 0) {
                    long j8 = jA / 1000000;
                    long j9 = jA - (1000000 * j8);
                    synchronized (i.this) {
                        try {
                            i.this.wait(j8, (int) j9);
                        } catch (InterruptedException unused) {
                        }
                    }
                }
            }
        }
    }

    public i() {
        this(5, 5L, TimeUnit.MINUTES);
    }

    public i(int i8, long j8, TimeUnit timeUnit) {
        this.f15605c = new a();
        this.f15606d = new ArrayDeque();
        this.f15607e = new n7.d();
        this.f15603a = i8;
        this.f15604b = timeUnit.toNanos(j8);
        if (j8 > 0) {
            return;
        }
        throw new IllegalArgumentException("keepAliveDuration <= 0: " + j8);
    }

    private int e(n7.c cVar, long j8) {
        List<Reference<n7.g>> list = cVar.f15069n;
        int i8 = 0;
        while (i8 < list.size()) {
            Reference<n7.g> reference = list.get(i8);
            if (reference.get() != null) {
                i8++;
            } else {
                r7.g.l().t("A connection to " + cVar.q().a().l() + " was leaked. Did you forget to close a response body?", ((g.a) reference).f15098a);
                list.remove(i8);
                cVar.f15066k = true;
                if (list.isEmpty()) {
                    cVar.f15070o = j8 - this.f15604b;
                    return 0;
                }
            }
        }
        return list.size();
    }

    long a(long j8) {
        synchronized (this) {
            n7.c cVar = null;
            long j9 = Long.MIN_VALUE;
            int i8 = 0;
            int i9 = 0;
            for (n7.c cVar2 : this.f15606d) {
                if (e(cVar2, j8) > 0) {
                    i9++;
                } else {
                    i8++;
                    long j10 = j8 - cVar2.f15070o;
                    if (j10 > j9) {
                        cVar = cVar2;
                        j9 = j10;
                    }
                }
            }
            long j11 = this.f15604b;
            if (j9 < j11 && i8 <= this.f15603a) {
                if (i8 > 0) {
                    return j11 - j9;
                }
                if (i9 > 0) {
                    return j11;
                }
                this.f15608f = false;
                return -1L;
            }
            this.f15606d.remove(cVar);
            l7.c.g(cVar.r());
            return 0L;
        }
    }

    boolean b(n7.c cVar) {
        if (cVar.f15066k || this.f15603a == 0) {
            this.f15606d.remove(cVar);
            return true;
        }
        notifyAll();
        return false;
    }

    Socket c(okhttp3.a aVar, n7.g gVar) {
        for (n7.c cVar : this.f15606d) {
            if (cVar.m(aVar, null) && cVar.o() && cVar != gVar.d()) {
                return gVar.m(cVar);
            }
        }
        return null;
    }

    n7.c d(okhttp3.a aVar, n7.g gVar, d0 d0Var) {
        for (n7.c cVar : this.f15606d) {
            if (cVar.m(aVar, d0Var)) {
                gVar.a(cVar, true);
                return cVar;
            }
        }
        return null;
    }

    void f(n7.c cVar) {
        if (!this.f15608f) {
            this.f15608f = true;
            f15602g.execute(this.f15605c);
        }
        this.f15606d.add(cVar);
    }
}
