package x7;

import java.io.IOException;
import okhttp3.b0;
import okhttp3.c0;
import okhttp3.d;
import okhttp3.z;

/* loaded from: classes.dex */
final class l<T> implements x7.b<T> {

    /* renamed from: g, reason: collision with root package name */
    private final q f18809g;

    /* renamed from: h, reason: collision with root package name */
    private final Object[] f18810h;

    /* renamed from: i, reason: collision with root package name */
    private final d.a f18811i;

    /* renamed from: j, reason: collision with root package name */
    private final f<c0, T> f18812j;

    /* renamed from: k, reason: collision with root package name */
    private volatile boolean f18813k;

    /* renamed from: l, reason: collision with root package name */
    private okhttp3.d f18814l;

    /* renamed from: m, reason: collision with root package name */
    private Throwable f18815m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f18816n;

    class a implements okhttp3.e {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ d f18817g;

        a(d dVar) {
            this.f18817g = dVar;
        }

        private void a(Throwable th) {
            try {
                this.f18817g.b(l.this, th);
            } catch (Throwable th2) {
                w.t(th2);
                th2.printStackTrace();
            }
        }

        @Override // okhttp3.e
        public void c(okhttp3.d dVar, b0 b0Var) {
            try {
                try {
                    this.f18817g.a(l.this, l.this.f(b0Var));
                } catch (Throwable th) {
                    w.t(th);
                    th.printStackTrace();
                }
            } catch (Throwable th2) {
                w.t(th2);
                a(th2);
            }
        }

        @Override // okhttp3.e
        public void d(okhttp3.d dVar, IOException iOException) {
            a(iOException);
        }
    }

    static final class b extends c0 {

        /* renamed from: h, reason: collision with root package name */
        private final c0 f18819h;

        /* renamed from: i, reason: collision with root package name */
        private final v7.e f18820i;

        /* renamed from: j, reason: collision with root package name */
        IOException f18821j;

        class a extends v7.h {
            a(v7.s sVar) {
                super(sVar);
            }

            @Override // v7.h, v7.s
            public long p(v7.c cVar, long j8) throws IOException {
                try {
                    return super.p(cVar, j8);
                } catch (IOException e8) {
                    b.this.f18821j = e8;
                    throw e8;
                }
            }
        }

        b(c0 c0Var) {
            this.f18819h = c0Var;
            this.f18820i = v7.l.b(new a(c0Var.r()));
        }

        @Override // okhttp3.c0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f18819h.close();
        }

        @Override // okhttp3.c0
        public long f() {
            return this.f18819h.f();
        }

        @Override // okhttp3.c0
        public okhttp3.u h() {
            return this.f18819h.h();
        }

        @Override // okhttp3.c0
        public v7.e r() {
            return this.f18820i;
        }

        void u() throws IOException {
            IOException iOException = this.f18821j;
            if (iOException != null) {
                throw iOException;
            }
        }
    }

    static final class c extends c0 {

        /* renamed from: h, reason: collision with root package name */
        private final okhttp3.u f18823h;

        /* renamed from: i, reason: collision with root package name */
        private final long f18824i;

        c(okhttp3.u uVar, long j8) {
            this.f18823h = uVar;
            this.f18824i = j8;
        }

        @Override // okhttp3.c0
        public long f() {
            return this.f18824i;
        }

        @Override // okhttp3.c0
        public okhttp3.u h() {
            return this.f18823h;
        }

        @Override // okhttp3.c0
        public v7.e r() {
            throw new IllegalStateException("Cannot read raw response body of a converted body.");
        }
    }

    l(q qVar, Object[] objArr, d.a aVar, f<c0, T> fVar) {
        this.f18809g = qVar;
        this.f18810h = objArr;
        this.f18811i = aVar;
        this.f18812j = fVar;
    }

    private okhttp3.d d() throws IOException {
        okhttp3.d dVarC = this.f18811i.c(this.f18809g.a(this.f18810h));
        if (dVarC != null) {
            return dVarC;
        }
        throw new NullPointerException("Call.Factory returned null.");
    }

    @Override // x7.b
    public synchronized z a() {
        okhttp3.d dVar = this.f18814l;
        if (dVar != null) {
            return dVar.a();
        }
        Throwable th = this.f18815m;
        if (th != null) {
            if (th instanceof IOException) {
                throw new RuntimeException("Unable to create request.", this.f18815m);
            }
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            throw ((Error) th);
        }
        try {
            okhttp3.d dVarD = d();
            this.f18814l = dVarD;
            return dVarD.a();
        } catch (IOException e8) {
            this.f18815m = e8;
            throw new RuntimeException("Unable to create request.", e8);
        } catch (Error e9) {
            e = e9;
            w.t(e);
            this.f18815m = e;
            throw e;
        } catch (RuntimeException e10) {
            e = e10;
            w.t(e);
            this.f18815m = e;
            throw e;
        }
    }

    @Override // x7.b
    public boolean b() {
        boolean z8 = true;
        if (this.f18813k) {
            return true;
        }
        synchronized (this) {
            okhttp3.d dVar = this.f18814l;
            if (dVar == null || !dVar.b()) {
                z8 = false;
            }
        }
        return z8;
    }

    @Override // x7.b
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public l<T> clone() {
        return new l<>(this.f18809g, this.f18810h, this.f18811i, this.f18812j);
    }

    @Override // x7.b
    public void cancel() {
        okhttp3.d dVar;
        this.f18813k = true;
        synchronized (this) {
            dVar = this.f18814l;
        }
        if (dVar != null) {
            dVar.cancel();
        }
    }

    @Override // x7.b
    public r<T> e() throws IOException {
        okhttp3.d dVarD;
        synchronized (this) {
            if (this.f18816n) {
                throw new IllegalStateException("Already executed.");
            }
            this.f18816n = true;
            Throwable th = this.f18815m;
            if (th != null) {
                if (th instanceof IOException) {
                    throw ((IOException) th);
                }
                if (th instanceof RuntimeException) {
                    throw ((RuntimeException) th);
                }
                throw ((Error) th);
            }
            dVarD = this.f18814l;
            if (dVarD == null) {
                try {
                    dVarD = d();
                    this.f18814l = dVarD;
                } catch (IOException | Error | RuntimeException e8) {
                    w.t(e8);
                    this.f18815m = e8;
                    throw e8;
                }
            }
        }
        if (this.f18813k) {
            dVarD.cancel();
        }
        return f(dVarD.e());
    }

    r<T> f(b0 b0Var) throws IOException {
        c0 c0VarA = b0Var.a();
        b0 b0VarC = b0Var.u().b(new c(c0VarA.h(), c0VarA.f())).c();
        int iE = b0VarC.e();
        if (iE < 200 || iE >= 300) {
            try {
                return r.c(w.a(c0VarA), b0VarC);
            } finally {
                c0VarA.close();
            }
        }
        if (iE == 204 || iE == 205) {
            c0VarA.close();
            return r.g(null, b0VarC);
        }
        b bVar = new b(c0VarA);
        try {
            return r.g(this.f18812j.a(bVar), b0VarC);
        } catch (RuntimeException e8) {
            bVar.u();
            throw e8;
        }
    }

    @Override // x7.b
    public void r(d<T> dVar) {
        okhttp3.d dVar2;
        Throwable th;
        w.b(dVar, "callback == null");
        synchronized (this) {
            if (this.f18816n) {
                throw new IllegalStateException("Already executed.");
            }
            this.f18816n = true;
            dVar2 = this.f18814l;
            th = this.f18815m;
            if (dVar2 == null && th == null) {
                try {
                    okhttp3.d dVarD = d();
                    this.f18814l = dVarD;
                    dVar2 = dVarD;
                } catch (Throwable th2) {
                    th = th2;
                    w.t(th);
                    this.f18815m = th;
                }
            }
        }
        if (th != null) {
            dVar.b(this, th);
            return;
        }
        if (this.f18813k) {
            dVar2.cancel();
        }
        dVar2.l(new a(dVar));
    }
}
