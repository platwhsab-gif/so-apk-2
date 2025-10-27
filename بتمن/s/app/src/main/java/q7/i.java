package q7;

import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import okhttp3.r;
import q7.c;
import v7.s;
import v7.t;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    long f16281a = 0;

    /* renamed from: b, reason: collision with root package name */
    long f16282b;

    /* renamed from: c, reason: collision with root package name */
    final int f16283c;

    /* renamed from: d, reason: collision with root package name */
    final g f16284d;

    /* renamed from: e, reason: collision with root package name */
    private final Deque<r> f16285e;

    /* renamed from: f, reason: collision with root package name */
    private c.a f16286f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f16287g;

    /* renamed from: h, reason: collision with root package name */
    private final b f16288h;

    /* renamed from: i, reason: collision with root package name */
    final a f16289i;

    /* renamed from: j, reason: collision with root package name */
    final c f16290j;

    /* renamed from: k, reason: collision with root package name */
    final c f16291k;

    /* renamed from: l, reason: collision with root package name */
    q7.b f16292l;

    final class a implements v7.r {

        /* renamed from: g, reason: collision with root package name */
        private final v7.c f16293g = new v7.c();

        /* renamed from: h, reason: collision with root package name */
        boolean f16294h;

        /* renamed from: i, reason: collision with root package name */
        boolean f16295i;

        a() {
        }

        private void a(boolean z8) throws IOException {
            i iVar;
            long jMin;
            i iVar2;
            synchronized (i.this) {
                i.this.f16291k.k();
                while (true) {
                    try {
                        iVar = i.this;
                        if (iVar.f16282b > 0 || this.f16295i || this.f16294h || iVar.f16292l != null) {
                            break;
                        } else {
                            iVar.t();
                        }
                    } finally {
                    }
                }
                iVar.f16291k.u();
                i.this.e();
                jMin = Math.min(i.this.f16282b, this.f16293g.d0());
                iVar2 = i.this;
                iVar2.f16282b -= jMin;
            }
            iVar2.f16291k.k();
            try {
                i iVar3 = i.this;
                iVar3.f16284d.h0(iVar3.f16283c, z8 && jMin == this.f16293g.d0(), this.f16293g, jMin);
            } finally {
            }
        }

        @Override // v7.r
        public void B(v7.c cVar, long j8) throws IOException {
            this.f16293g.B(cVar, j8);
            while (this.f16293g.d0() >= 16384) {
                a(false);
            }
        }

        @Override // v7.r, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            synchronized (i.this) {
                if (this.f16294h) {
                    return;
                }
                if (!i.this.f16289i.f16295i) {
                    if (this.f16293g.d0() > 0) {
                        while (this.f16293g.d0() > 0) {
                            a(true);
                        }
                    } else {
                        i iVar = i.this;
                        iVar.f16284d.h0(iVar.f16283c, true, null, 0L);
                    }
                }
                synchronized (i.this) {
                    this.f16294h = true;
                }
                i.this.f16284d.flush();
                i.this.d();
            }
        }

        @Override // v7.r
        public t d() {
            return i.this.f16291k;
        }

        @Override // v7.r, java.io.Flushable
        public void flush() throws IOException {
            synchronized (i.this) {
                i.this.e();
            }
            while (this.f16293g.d0() > 0) {
                a(false);
                i.this.f16284d.flush();
            }
        }
    }

    private final class b implements s {

        /* renamed from: g, reason: collision with root package name */
        private final v7.c f16297g = new v7.c();

        /* renamed from: h, reason: collision with root package name */
        private final v7.c f16298h = new v7.c();

        /* renamed from: i, reason: collision with root package name */
        private final long f16299i;

        /* renamed from: j, reason: collision with root package name */
        boolean f16300j;

        /* renamed from: k, reason: collision with root package name */
        boolean f16301k;

        b(long j8) {
            this.f16299i = j8;
        }

        private void b(long j8) {
            i.this.f16284d.g0(j8);
        }

        void a(v7.e eVar, long j8) throws IOException {
            boolean z8;
            boolean z9;
            boolean z10;
            long jD0;
            while (j8 > 0) {
                synchronized (i.this) {
                    z8 = this.f16301k;
                    z9 = true;
                    z10 = this.f16298h.d0() + j8 > this.f16299i;
                }
                if (z10) {
                    eVar.skip(j8);
                    i.this.h(q7.b.FLOW_CONTROL_ERROR);
                    return;
                }
                if (z8) {
                    eVar.skip(j8);
                    return;
                }
                long jP = eVar.p(this.f16297g, j8);
                if (jP == -1) {
                    throw new EOFException();
                }
                j8 -= jP;
                synchronized (i.this) {
                    if (this.f16300j) {
                        jD0 = this.f16297g.d0();
                        this.f16297g.f();
                    } else {
                        if (this.f16298h.d0() != 0) {
                            z9 = false;
                        }
                        this.f16298h.k0(this.f16297g);
                        if (z9) {
                            i.this.notifyAll();
                        }
                        jD0 = 0;
                    }
                }
                if (jD0 > 0) {
                    b(jD0);
                }
            }
        }

        @Override // v7.s, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            long jD0;
            c.a aVar;
            ArrayList arrayList;
            synchronized (i.this) {
                this.f16300j = true;
                jD0 = this.f16298h.d0();
                this.f16298h.f();
                aVar = null;
                if (i.this.f16285e.isEmpty() || i.this.f16286f == null) {
                    arrayList = null;
                } else {
                    ArrayList arrayList2 = new ArrayList(i.this.f16285e);
                    i.this.f16285e.clear();
                    aVar = i.this.f16286f;
                    arrayList = arrayList2;
                }
                i.this.notifyAll();
            }
            if (jD0 > 0) {
                b(jD0);
            }
            i.this.d();
            if (aVar != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    aVar.a((r) it.next());
                }
            }
        }

        @Override // v7.s
        public t d() {
            return i.this.f16290j;
        }

        @Override // v7.s
        public long p(v7.c cVar, long j8) throws IOException {
            q7.b bVar;
            long jP;
            r rVar;
            c.a aVar;
            if (j8 < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j8);
            }
            while (true) {
                synchronized (i.this) {
                    i.this.f16290j.k();
                    try {
                        i iVar = i.this;
                        bVar = iVar.f16292l;
                        if (bVar == null) {
                            bVar = null;
                        }
                        if (!this.f16300j) {
                            if (!iVar.f16285e.isEmpty() && i.this.f16286f != null) {
                                rVar = (r) i.this.f16285e.removeFirst();
                                aVar = i.this.f16286f;
                            } else if (this.f16298h.d0() > 0) {
                                v7.c cVar2 = this.f16298h;
                                jP = cVar2.p(cVar, Math.min(j8, cVar2.d0()));
                                i iVar2 = i.this;
                                long j9 = iVar2.f16281a + jP;
                                iVar2.f16281a = j9;
                                if (bVar == null && j9 >= iVar2.f16284d.f16225z.d() / 2) {
                                    i iVar3 = i.this;
                                    iVar3.f16284d.l0(iVar3.f16283c, iVar3.f16281a);
                                    i.this.f16281a = 0L;
                                }
                                rVar = null;
                                aVar = null;
                                if (rVar == null || aVar == null) {
                                    break;
                                }
                                aVar.a(rVar);
                            } else if (this.f16301k || bVar != null) {
                                rVar = null;
                                aVar = null;
                            } else {
                                i.this.t();
                                i.this.f16290j.u();
                            }
                            jP = -1;
                            if (rVar == null) {
                                break;
                            }
                            break;
                            break;
                        }
                        throw new IOException("stream closed");
                    } finally {
                    }
                }
            }
            if (jP != -1) {
                b(jP);
                return jP;
            }
            if (bVar == null) {
                return -1L;
            }
            throw new n(bVar);
        }
    }

    class c extends v7.a {
        c() {
        }

        @Override // v7.a
        protected IOException o(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        @Override // v7.a
        protected void t() {
            i.this.h(q7.b.CANCEL);
            i.this.f16284d.c0();
        }

        public void u() throws IOException {
            if (n()) {
                throw o(null);
            }
        }
    }

    i(int i8, g gVar, boolean z8, boolean z9, r rVar) {
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f16285e = arrayDeque;
        this.f16290j = new c();
        this.f16291k = new c();
        this.f16292l = null;
        if (gVar == null) {
            throw new NullPointerException("connection == null");
        }
        this.f16283c = i8;
        this.f16284d = gVar;
        this.f16282b = gVar.A.d();
        b bVar = new b(gVar.f16225z.d());
        this.f16288h = bVar;
        a aVar = new a();
        this.f16289i = aVar;
        bVar.f16301k = z9;
        aVar.f16295i = z8;
        if (rVar != null) {
            arrayDeque.add(rVar);
        }
        if (l() && rVar != null) {
            throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
        }
        if (!l() && rVar == null) {
            throw new IllegalStateException("remotely-initiated streams should have headers");
        }
    }

    private boolean g(q7.b bVar) {
        synchronized (this) {
            if (this.f16292l != null) {
                return false;
            }
            if (this.f16288h.f16301k && this.f16289i.f16295i) {
                return false;
            }
            this.f16292l = bVar;
            notifyAll();
            this.f16284d.b0(this.f16283c);
            return true;
        }
    }

    void c(long j8) {
        this.f16282b += j8;
        if (j8 > 0) {
            notifyAll();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void d() throws java.io.IOException {
        /*
            r2 = this;
            monitor-enter(r2)
            q7.i$b r0 = r2.f16288h     // Catch: java.lang.Throwable -> L2f
            boolean r1 = r0.f16301k     // Catch: java.lang.Throwable -> L2f
            if (r1 != 0) goto L17
            boolean r0 = r0.f16300j     // Catch: java.lang.Throwable -> L2f
            if (r0 == 0) goto L17
            q7.i$a r0 = r2.f16289i     // Catch: java.lang.Throwable -> L2f
            boolean r1 = r0.f16295i     // Catch: java.lang.Throwable -> L2f
            if (r1 != 0) goto L15
            boolean r0 = r0.f16294h     // Catch: java.lang.Throwable -> L2f
            if (r0 == 0) goto L17
        L15:
            r0 = 1
            goto L18
        L17:
            r0 = 0
        L18:
            boolean r1 = r2.m()     // Catch: java.lang.Throwable -> L2f
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2f
            if (r0 == 0) goto L25
            q7.b r0 = q7.b.CANCEL
            r2.f(r0)
            goto L2e
        L25:
            if (r1 != 0) goto L2e
            q7.g r0 = r2.f16284d
            int r1 = r2.f16283c
            r0.b0(r1)
        L2e:
            return
        L2f:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2f
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: q7.i.d():void");
    }

    void e() throws IOException {
        a aVar = this.f16289i;
        if (aVar.f16294h) {
            throw new IOException("stream closed");
        }
        if (aVar.f16295i) {
            throw new IOException("stream finished");
        }
        if (this.f16292l != null) {
            throw new n(this.f16292l);
        }
    }

    public void f(q7.b bVar) throws IOException {
        if (g(bVar)) {
            this.f16284d.j0(this.f16283c, bVar);
        }
    }

    public void h(q7.b bVar) {
        if (g(bVar)) {
            this.f16284d.k0(this.f16283c, bVar);
        }
    }

    public int i() {
        return this.f16283c;
    }

    public v7.r j() {
        synchronized (this) {
            if (!this.f16287g && !l()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return this.f16289i;
    }

    public s k() {
        return this.f16288h;
    }

    public boolean l() {
        return this.f16284d.f16206g == ((this.f16283c & 1) == 1);
    }

    public synchronized boolean m() {
        if (this.f16292l != null) {
            return false;
        }
        b bVar = this.f16288h;
        if (bVar.f16301k || bVar.f16300j) {
            a aVar = this.f16289i;
            if (aVar.f16295i || aVar.f16294h) {
                if (this.f16287g) {
                    return false;
                }
            }
        }
        return true;
    }

    public t n() {
        return this.f16290j;
    }

    void o(v7.e eVar, int i8) throws IOException {
        this.f16288h.a(eVar, i8);
    }

    void p() {
        boolean zM;
        synchronized (this) {
            this.f16288h.f16301k = true;
            zM = m();
            notifyAll();
        }
        if (zM) {
            return;
        }
        this.f16284d.b0(this.f16283c);
    }

    void q(List<q7.c> list) {
        boolean zM;
        synchronized (this) {
            this.f16287g = true;
            this.f16285e.add(l7.c.G(list));
            zM = m();
            notifyAll();
        }
        if (zM) {
            return;
        }
        this.f16284d.b0(this.f16283c);
    }

    synchronized void r(q7.b bVar) {
        if (this.f16292l == null) {
            this.f16292l = bVar;
            notifyAll();
        }
    }

    public synchronized r s() throws IOException {
        this.f16290j.k();
        while (this.f16285e.isEmpty() && this.f16292l == null) {
            try {
                t();
            } catch (Throwable th) {
                this.f16290j.u();
                throw th;
            }
        }
        this.f16290j.u();
        if (this.f16285e.isEmpty()) {
            throw new n(this.f16292l);
        }
        return this.f16285e.removeFirst();
    }

    void t() throws InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    public t u() {
        return this.f16291k;
    }
}
