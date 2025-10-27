package okhttp3;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
final class y implements d {

    /* renamed from: g, reason: collision with root package name */
    final w f15756g;

    /* renamed from: h, reason: collision with root package name */
    final o7.j f15757h;

    /* renamed from: i, reason: collision with root package name */
    final v7.a f15758i;

    /* renamed from: j, reason: collision with root package name */
    private o f15759j;

    /* renamed from: k, reason: collision with root package name */
    final z f15760k;

    /* renamed from: l, reason: collision with root package name */
    final boolean f15761l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f15762m;

    class a extends v7.a {
        a() {
        }

        @Override // v7.a
        protected void t() {
            y.this.cancel();
        }
    }

    final class b extends l7.b {

        /* renamed from: h, reason: collision with root package name */
        private final e f15764h;

        b(e eVar) {
            super("OkHttp %s", y.this.i());
            this.f15764h = eVar;
        }

        @Override // l7.b
        protected void k() {
            Throwable th;
            boolean z8;
            IOException e8;
            y.this.f15758i.k();
            try {
                try {
                    z8 = true;
                } catch (IOException e9) {
                    e8 = e9;
                    z8 = false;
                } catch (Throwable th2) {
                    th = th2;
                    z8 = false;
                }
                try {
                    this.f15764h.c(y.this, y.this.g());
                } catch (IOException e10) {
                    e8 = e10;
                    IOException iOExceptionJ = y.this.j(e8);
                    if (z8) {
                        r7.g.l().s(4, "Callback failure for " + y.this.k(), iOExceptionJ);
                    } else {
                        y.this.f15759j.b(y.this, iOExceptionJ);
                        this.f15764h.d(y.this, iOExceptionJ);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    y.this.cancel();
                    if (!z8) {
                        this.f15764h.d(y.this, new IOException("canceled due to " + th));
                    }
                    throw th;
                }
            } finally {
                y.this.f15756g.m().f(this);
            }
        }

        void l(ExecutorService executorService) {
            try {
                try {
                    executorService.execute(this);
                } catch (RejectedExecutionException e8) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                    interruptedIOException.initCause(e8);
                    y.this.f15759j.b(y.this, interruptedIOException);
                    this.f15764h.d(y.this, interruptedIOException);
                    y.this.f15756g.m().f(this);
                }
            } catch (Throwable th) {
                y.this.f15756g.m().f(this);
                throw th;
            }
        }

        y m() {
            return y.this;
        }

        String n() {
            return y.this.f15760k.i().m();
        }
    }

    private y(w wVar, z zVar, boolean z8) {
        this.f15756g = wVar;
        this.f15760k = zVar;
        this.f15761l = z8;
        this.f15757h = new o7.j(wVar, z8);
        a aVar = new a();
        this.f15758i = aVar;
        aVar.g(wVar.f(), TimeUnit.MILLISECONDS);
    }

    private void d() {
        this.f15757h.k(r7.g.l().o("response.body().close()"));
    }

    static y h(w wVar, z zVar, boolean z8) {
        y yVar = new y(wVar, zVar, z8);
        yVar.f15759j = wVar.p().a(yVar);
        return yVar;
    }

    @Override // okhttp3.d
    public z a() {
        return this.f15760k;
    }

    @Override // okhttp3.d
    public boolean b() {
        return this.f15757h.e();
    }

    @Override // okhttp3.d
    public void cancel() {
        this.f15757h.b();
    }

    @Override // okhttp3.d
    public b0 e() throws IOException {
        synchronized (this) {
            if (this.f15762m) {
                throw new IllegalStateException("Already Executed");
            }
            this.f15762m = true;
        }
        d();
        this.f15758i.k();
        this.f15759j.c(this);
        try {
            try {
                this.f15756g.m().c(this);
                b0 b0VarG = g();
                if (b0VarG != null) {
                    return b0VarG;
                }
                throw new IOException("Canceled");
            } catch (IOException e8) {
                IOException iOExceptionJ = j(e8);
                this.f15759j.b(this, iOExceptionJ);
                throw iOExceptionJ;
            }
        } finally {
            this.f15756g.m().g(this);
        }
    }

    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public y clone() {
        return h(this.f15756g, this.f15760k, this.f15761l);
    }

    b0 g() throws IOException {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f15756g.v());
        arrayList.add(this.f15757h);
        arrayList.add(new o7.a(this.f15756g.k()));
        arrayList.add(new m7.a(this.f15756g.w()));
        arrayList.add(new n7.a(this.f15756g));
        if (!this.f15761l) {
            arrayList.addAll(this.f15756g.x());
        }
        arrayList.add(new o7.b(this.f15761l));
        b0 b0VarD = new o7.g(arrayList, null, null, null, 0, this.f15760k, this, this.f15759j, this.f15756g.h(), this.f15756g.F(), this.f15756g.J()).d(this.f15760k);
        if (!this.f15757h.e()) {
            return b0VarD;
        }
        l7.c.f(b0VarD);
        throw new IOException("Canceled");
    }

    String i() {
        return this.f15760k.i().B();
    }

    IOException j(IOException iOException) {
        if (!this.f15758i.n()) {
            return iOException;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    String k() {
        StringBuilder sb = new StringBuilder();
        sb.append(b() ? "canceled " : "");
        sb.append(this.f15761l ? "web socket" : "call");
        sb.append(" to ");
        sb.append(i());
        return sb.toString();
    }

    @Override // okhttp3.d
    public void l(e eVar) {
        synchronized (this) {
            if (this.f15762m) {
                throw new IllegalStateException("Already Executed");
            }
            this.f15762m = true;
        }
        d();
        this.f15759j.c(this);
        this.f15756g.m().b(new b(eVar));
    }
}
