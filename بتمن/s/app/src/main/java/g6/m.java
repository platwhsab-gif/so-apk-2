package g6;

import java.lang.Thread;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
class m {

    /* renamed from: a, reason: collision with root package name */
    private final p f11866a;

    /* renamed from: b, reason: collision with root package name */
    private final g6.a f11867b;

    /* renamed from: f, reason: collision with root package name */
    private volatile Thread f11871f;

    /* renamed from: g, reason: collision with root package name */
    private volatile boolean f11872g;

    /* renamed from: c, reason: collision with root package name */
    private final Object f11868c = new Object();

    /* renamed from: d, reason: collision with root package name */
    private final Object f11869d = new Object();

    /* renamed from: h, reason: collision with root package name */
    private volatile int f11873h = -1;

    /* renamed from: e, reason: collision with root package name */
    private final AtomicInteger f11870e = new AtomicInteger();

    private class b implements Runnable {
        private b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            m.this.k();
        }
    }

    public m(p pVar, g6.a aVar) {
        this.f11866a = (p) l.a(pVar);
        this.f11867b = (g6.a) l.a(aVar);
    }

    private void b() throws n {
        int i8 = this.f11870e.get();
        if (i8 < 1) {
            return;
        }
        this.f11870e.set(0);
        throw new n("Error reading source " + i8 + " times");
    }

    private void d(long j8, long j9) {
        h(j8, j9);
        synchronized (this.f11868c) {
            this.f11868c.notifyAll();
        }
    }

    private void g() {
        try {
            this.f11866a.close();
        } catch (n e8) {
            f(new n("Error closing source " + this.f11866a, e8));
        }
    }

    private boolean i() {
        return Thread.currentThread().isInterrupted() || this.f11872g;
    }

    private void j() {
        this.f11873h = 100;
        c(this.f11873h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        long jA = -1;
        long jB = 0;
        try {
            jB = this.f11867b.b();
            this.f11866a.b(jB);
            jA = this.f11866a.a();
            byte[] bArr = new byte[8192];
            while (true) {
                int iC = this.f11866a.c(bArr);
                if (iC == -1) {
                    n();
                    j();
                    break;
                }
                synchronized (this.f11869d) {
                    if (i()) {
                        return;
                    } else {
                        this.f11867b.c(bArr, iC);
                    }
                }
                jB += iC;
                d(jB, jA);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    private synchronized void l() {
        boolean z8 = (this.f11871f == null || this.f11871f.getState() == Thread.State.TERMINATED) ? false : true;
        if (!this.f11872g && !this.f11867b.c() && !z8) {
            this.f11871f = new Thread(new b(), "Source reader for " + this.f11866a);
            this.f11871f.start();
        }
    }

    private void n() {
        synchronized (this.f11869d) {
            if (!i() && this.f11867b.b() == this.f11866a.a()) {
                this.f11867b.a();
            }
        }
    }

    private void o() {
        synchronized (this.f11868c) {
            try {
                try {
                    this.f11868c.wait(1000L);
                } catch (InterruptedException e8) {
                    throw new n("Waiting source data is interrupted!", e8);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int a(byte[] bArr, long j8, int i8) throws n {
        o.d(bArr, j8, i8);
        while (!this.f11867b.c() && this.f11867b.b() < i8 + j8 && !this.f11872g) {
            l();
            o();
            b();
        }
        int iD = this.f11867b.d(bArr, j8, i8);
        if (this.f11867b.c() && this.f11873h != 100) {
            this.f11873h = 100;
            c(100);
        }
        return iD;
    }

    protected void c(int i8) {
        throw null;
    }

    protected final void f(Throwable th) {
        if (th instanceof j) {
            b6.b.d("ProxyCache is interrupted");
        } else {
            b6.b.p("ProxyCache error");
            th.printStackTrace();
        }
    }

    protected void h(long j8, long j9) {
        int i8 = (j9 > 0L ? 1 : (j9 == 0L ? 0 : -1)) == 0 ? 100 : (int) ((j8 / j9) * 100.0f);
        boolean z8 = i8 != this.f11873h;
        if ((j9 >= 0) && z8) {
            c(i8);
        }
        this.f11873h = i8;
    }

    public void m() {
        synchronized (this.f11869d) {
            b6.b.d("Shutdown proxy for " + this.f11866a);
            try {
                this.f11872g = true;
                if (this.f11871f != null) {
                    this.f11871f.interrupt();
                }
                this.f11867b.close();
            } catch (n e8) {
                f(e8);
            }
        }
    }
}
