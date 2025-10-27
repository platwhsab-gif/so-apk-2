package v7;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class a extends t {

    /* renamed from: h, reason: collision with root package name */
    private static final long f17933h;

    /* renamed from: i, reason: collision with root package name */
    private static final long f17934i;

    /* renamed from: j, reason: collision with root package name */
    static a f17935j;

    /* renamed from: e, reason: collision with root package name */
    private boolean f17936e;

    /* renamed from: f, reason: collision with root package name */
    private a f17937f;

    /* renamed from: g, reason: collision with root package name */
    private long f17938g;

    /* renamed from: v7.a$a, reason: collision with other inner class name */
    class C0216a implements r {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ r f17939g;

        C0216a(r rVar) {
            this.f17939g = rVar;
        }

        @Override // v7.r
        public void B(v7.c cVar, long j8) throws IOException {
            u.b(cVar.f17947h, 0L, j8);
            while (true) {
                long j9 = 0;
                if (j8 <= 0) {
                    return;
                }
                o oVar = cVar.f17946g;
                while (true) {
                    if (j9 >= 65536) {
                        break;
                    }
                    j9 += oVar.f17982c - oVar.f17981b;
                    if (j9 >= j8) {
                        j9 = j8;
                        break;
                    }
                    oVar = oVar.f17985f;
                }
                a.this.k();
                try {
                    try {
                        this.f17939g.B(cVar, j9);
                        j8 -= j9;
                        a.this.m(true);
                    } catch (IOException e8) {
                        throw a.this.l(e8);
                    }
                } catch (Throwable th) {
                    a.this.m(false);
                    throw th;
                }
            }
        }

        @Override // v7.r, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            a.this.k();
            try {
                try {
                    this.f17939g.close();
                    a.this.m(true);
                } catch (IOException e8) {
                    throw a.this.l(e8);
                }
            } catch (Throwable th) {
                a.this.m(false);
                throw th;
            }
        }

        @Override // v7.r
        public t d() {
            return a.this;
        }

        @Override // v7.r, java.io.Flushable
        public void flush() throws IOException {
            a.this.k();
            try {
                try {
                    this.f17939g.flush();
                    a.this.m(true);
                } catch (IOException e8) {
                    throw a.this.l(e8);
                }
            } catch (Throwable th) {
                a.this.m(false);
                throw th;
            }
        }

        public String toString() {
            return "AsyncTimeout.sink(" + this.f17939g + ")";
        }
    }

    class b implements s {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ s f17941g;

        b(s sVar) {
            this.f17941g = sVar;
        }

        @Override // v7.s, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            try {
                try {
                    this.f17941g.close();
                    a.this.m(true);
                } catch (IOException e8) {
                    throw a.this.l(e8);
                }
            } catch (Throwable th) {
                a.this.m(false);
                throw th;
            }
        }

        @Override // v7.s
        public t d() {
            return a.this;
        }

        @Override // v7.s
        public long p(v7.c cVar, long j8) throws IOException {
            a.this.k();
            try {
                try {
                    long jP = this.f17941g.p(cVar, j8);
                    a.this.m(true);
                    return jP;
                } catch (IOException e8) {
                    throw a.this.l(e8);
                }
            } catch (Throwable th) {
                a.this.m(false);
                throw th;
            }
        }

        public String toString() {
            return "AsyncTimeout.source(" + this.f17941g + ")";
        }
    }

    private static final class c extends Thread {
        c() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0015, code lost:
        
            r1.t();
         */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                r3 = this;
            L0:
                java.lang.Class<v7.a> r0 = v7.a.class
                monitor-enter(r0)     // Catch: java.lang.InterruptedException -> L0
                v7.a r1 = v7.a.i()     // Catch: java.lang.Throwable -> L19
                if (r1 != 0) goto Lb
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                goto L0
            Lb:
                v7.a r2 = v7.a.f17935j     // Catch: java.lang.Throwable -> L19
                if (r1 != r2) goto L14
                r1 = 0
                v7.a.f17935j = r1     // Catch: java.lang.Throwable -> L19
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                return
            L14:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                r1.t()     // Catch: java.lang.InterruptedException -> L0
                goto L0
            L19:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                goto L1d
            L1c:
                throw r1
            L1d:
                goto L1c
            */
            throw new UnsupportedOperationException("Method not decompiled: v7.a.c.run():void");
        }
    }

    static {
        long millis = TimeUnit.SECONDS.toMillis(60L);
        f17933h = millis;
        f17934i = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    static a i() throws InterruptedException {
        a aVar = f17935j.f17937f;
        long jNanoTime = System.nanoTime();
        if (aVar == null) {
            a.class.wait(f17933h);
            if (f17935j.f17937f != null || System.nanoTime() - jNanoTime < f17934i) {
                return null;
            }
            return f17935j;
        }
        long jP = aVar.p(jNanoTime);
        if (jP > 0) {
            long j8 = jP / 1000000;
            a.class.wait(j8, (int) (jP - (1000000 * j8)));
            return null;
        }
        f17935j.f17937f = aVar.f17937f;
        aVar.f17937f = null;
        return aVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x000b, code lost:
    
        r1.f17937f = r3.f17937f;
        r3.f17937f = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0012, code lost:
    
        r3 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static synchronized boolean j(v7.a r3) {
        /*
            java.lang.Class<v7.a> r0 = v7.a.class
            monitor-enter(r0)
            v7.a r1 = v7.a.f17935j     // Catch: java.lang.Throwable -> L19
        L5:
            if (r1 == 0) goto L17
            v7.a r2 = r1.f17937f     // Catch: java.lang.Throwable -> L19
            if (r2 != r3) goto L15
            v7.a r2 = r3.f17937f     // Catch: java.lang.Throwable -> L19
            r1.f17937f = r2     // Catch: java.lang.Throwable -> L19
            r1 = 0
            r3.f17937f = r1     // Catch: java.lang.Throwable -> L19
            r3 = 0
        L13:
            monitor-exit(r0)
            return r3
        L15:
            r1 = r2
            goto L5
        L17:
            r3 = 1
            goto L13
        L19:
            r3 = move-exception
            monitor-exit(r0)
            goto L1d
        L1c:
            throw r3
        L1d:
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: v7.a.j(v7.a):boolean");
    }

    private long p(long j8) {
        return this.f17938g - j8;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005c A[Catch: all -> 0x0067, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:7:0x0016, B:10:0x0022, B:11:0x002b, B:17:0x003c, B:18:0x0042, B:20:0x0046, B:23:0x004f, B:24:0x0052, B:26:0x005c, B:16:0x0036, B:29:0x0061, B:30:0x0066), top: B:36:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static synchronized void q(v7.a r6, long r7, boolean r9) {
        /*
            java.lang.Class<v7.a> r0 = v7.a.class
            monitor-enter(r0)
            v7.a r1 = v7.a.f17935j     // Catch: java.lang.Throwable -> L67
            if (r1 != 0) goto L16
            v7.a r1 = new v7.a     // Catch: java.lang.Throwable -> L67
            r1.<init>()     // Catch: java.lang.Throwable -> L67
            v7.a.f17935j = r1     // Catch: java.lang.Throwable -> L67
            v7.a$c r1 = new v7.a$c     // Catch: java.lang.Throwable -> L67
            r1.<init>()     // Catch: java.lang.Throwable -> L67
            r1.start()     // Catch: java.lang.Throwable -> L67
        L16:
            long r1 = java.lang.System.nanoTime()     // Catch: java.lang.Throwable -> L67
            r3 = 0
            int r5 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r5 == 0) goto L2f
            if (r9 == 0) goto L2f
            long r3 = r6.c()     // Catch: java.lang.Throwable -> L67
            long r3 = r3 - r1
            long r7 = java.lang.Math.min(r7, r3)     // Catch: java.lang.Throwable -> L67
        L2b:
            long r7 = r7 + r1
            r6.f17938g = r7     // Catch: java.lang.Throwable -> L67
            goto L3c
        L2f:
            int r5 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r5 == 0) goto L34
            goto L2b
        L34:
            if (r9 == 0) goto L61
            long r7 = r6.c()     // Catch: java.lang.Throwable -> L67
            r6.f17938g = r7     // Catch: java.lang.Throwable -> L67
        L3c:
            long r7 = r6.p(r1)     // Catch: java.lang.Throwable -> L67
            v7.a r9 = v7.a.f17935j     // Catch: java.lang.Throwable -> L67
        L42:
            v7.a r3 = r9.f17937f     // Catch: java.lang.Throwable -> L67
            if (r3 == 0) goto L52
            long r3 = r3.p(r1)     // Catch: java.lang.Throwable -> L67
            int r5 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r5 >= 0) goto L4f
            goto L52
        L4f:
            v7.a r9 = r9.f17937f     // Catch: java.lang.Throwable -> L67
            goto L42
        L52:
            v7.a r7 = r9.f17937f     // Catch: java.lang.Throwable -> L67
            r6.f17937f = r7     // Catch: java.lang.Throwable -> L67
            r9.f17937f = r6     // Catch: java.lang.Throwable -> L67
            v7.a r6 = v7.a.f17935j     // Catch: java.lang.Throwable -> L67
            if (r9 != r6) goto L5f
            r0.notify()     // Catch: java.lang.Throwable -> L67
        L5f:
            monitor-exit(r0)
            return
        L61:
            java.lang.AssertionError r6 = new java.lang.AssertionError     // Catch: java.lang.Throwable -> L67
            r6.<init>()     // Catch: java.lang.Throwable -> L67
            throw r6     // Catch: java.lang.Throwable -> L67
        L67:
            r6 = move-exception
            monitor-exit(r0)
            goto L6b
        L6a:
            throw r6
        L6b:
            goto L6a
        */
        throw new UnsupportedOperationException("Method not decompiled: v7.a.q(v7.a, long, boolean):void");
    }

    public final void k() {
        if (this.f17936e) {
            throw new IllegalStateException("Unbalanced enter/exit");
        }
        long jH = h();
        boolean zE = e();
        if (jH != 0 || zE) {
            this.f17936e = true;
            q(this, jH, zE);
        }
    }

    final IOException l(IOException iOException) throws IOException {
        return !n() ? iOException : o(iOException);
    }

    final void m(boolean z8) throws IOException {
        if (n() && z8) {
            throw o(null);
        }
    }

    public final boolean n() {
        if (!this.f17936e) {
            return false;
        }
        this.f17936e = false;
        return j(this);
    }

    protected IOException o(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public final r r(r rVar) {
        return new C0216a(rVar);
    }

    public final s s(s sVar) {
        return new b(sVar);
    }

    protected void t() {
    }
}
