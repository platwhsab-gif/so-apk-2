package p7;

import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import o7.h;
import o7.k;
import okhttp3.b0;
import okhttp3.c0;
import okhttp3.r;
import okhttp3.w;
import okhttp3.z;
import v7.i;
import v7.l;
import v7.r;
import v7.s;
import v7.t;

/* loaded from: classes.dex */
public final class a implements o7.c {

    /* renamed from: a, reason: collision with root package name */
    final w f15950a;

    /* renamed from: b, reason: collision with root package name */
    final n7.g f15951b;

    /* renamed from: c, reason: collision with root package name */
    final v7.e f15952c;

    /* renamed from: d, reason: collision with root package name */
    final v7.d f15953d;

    /* renamed from: e, reason: collision with root package name */
    int f15954e = 0;

    /* renamed from: f, reason: collision with root package name */
    private long f15955f = 262144;

    private abstract class b implements s {

        /* renamed from: g, reason: collision with root package name */
        protected final i f15956g;

        /* renamed from: h, reason: collision with root package name */
        protected boolean f15957h;

        /* renamed from: i, reason: collision with root package name */
        protected long f15958i;

        private b() {
            this.f15956g = new i(a.this.f15952c.d());
            this.f15958i = 0L;
        }

        protected final void a(boolean z8, IOException iOException) throws IOException {
            a aVar = a.this;
            int i8 = aVar.f15954e;
            if (i8 == 6) {
                return;
            }
            if (i8 != 5) {
                throw new IllegalStateException("state: " + a.this.f15954e);
            }
            aVar.g(this.f15956g);
            a aVar2 = a.this;
            aVar2.f15954e = 6;
            n7.g gVar = aVar2.f15951b;
            if (gVar != null) {
                gVar.r(!z8, aVar2, this.f15958i, iOException);
            }
        }

        @Override // v7.s
        public t d() {
            return this.f15956g;
        }

        @Override // v7.s
        public long p(v7.c cVar, long j8) throws IOException {
            try {
                long jP = a.this.f15952c.p(cVar, j8);
                if (jP > 0) {
                    this.f15958i += jP;
                }
                return jP;
            } catch (IOException e8) {
                a(false, e8);
                throw e8;
            }
        }
    }

    private final class c implements r {

        /* renamed from: g, reason: collision with root package name */
        private final i f15960g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f15961h;

        c() {
            this.f15960g = new i(a.this.f15953d.d());
        }

        @Override // v7.r
        public void B(v7.c cVar, long j8) throws IOException {
            if (this.f15961h) {
                throw new IllegalStateException("closed");
            }
            if (j8 == 0) {
                return;
            }
            a.this.f15953d.z(j8);
            a.this.f15953d.v("\r\n");
            a.this.f15953d.B(cVar, j8);
            a.this.f15953d.v("\r\n");
        }

        @Override // v7.r, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() throws IOException {
            if (this.f15961h) {
                return;
            }
            this.f15961h = true;
            a.this.f15953d.v("0\r\n\r\n");
            a.this.g(this.f15960g);
            a.this.f15954e = 3;
        }

        @Override // v7.r
        public t d() {
            return this.f15960g;
        }

        @Override // v7.r, java.io.Flushable
        public synchronized void flush() throws IOException {
            if (this.f15961h) {
                return;
            }
            a.this.f15953d.flush();
        }
    }

    private class d extends b {

        /* renamed from: k, reason: collision with root package name */
        private final okhttp3.s f15963k;

        /* renamed from: l, reason: collision with root package name */
        private long f15964l;

        /* renamed from: m, reason: collision with root package name */
        private boolean f15965m;

        d(okhttp3.s sVar) {
            super();
            this.f15964l = -1L;
            this.f15965m = true;
            this.f15963k = sVar;
        }

        private void b() throws IOException {
            if (this.f15964l != -1) {
                a.this.f15952c.D();
            }
            try {
                this.f15964l = a.this.f15952c.S();
                String strTrim = a.this.f15952c.D().trim();
                if (this.f15964l < 0 || !(strTrim.isEmpty() || strTrim.startsWith(";"))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f15964l + strTrim + "\"");
                }
                if (this.f15964l == 0) {
                    this.f15965m = false;
                    o7.e.e(a.this.f15950a.k(), this.f15963k, a.this.n());
                    a(true, null);
                }
            } catch (NumberFormatException e8) {
                throw new ProtocolException(e8.getMessage());
            }
        }

        @Override // v7.s, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f15957h) {
                return;
            }
            if (this.f15965m && !l7.c.o(this, 100, TimeUnit.MILLISECONDS)) {
                a(false, null);
            }
            this.f15957h = true;
        }

        @Override // p7.a.b, v7.s
        public long p(v7.c cVar, long j8) throws IOException {
            if (j8 < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j8);
            }
            if (this.f15957h) {
                throw new IllegalStateException("closed");
            }
            if (!this.f15965m) {
                return -1L;
            }
            long j9 = this.f15964l;
            if (j9 == 0 || j9 == -1) {
                b();
                if (!this.f15965m) {
                    return -1L;
                }
            }
            long jP = super.p(cVar, Math.min(j8, this.f15964l));
            if (jP != -1) {
                this.f15964l -= jP;
                return jP;
            }
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            a(false, protocolException);
            throw protocolException;
        }
    }

    private final class e implements r {

        /* renamed from: g, reason: collision with root package name */
        private final i f15967g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f15968h;

        /* renamed from: i, reason: collision with root package name */
        private long f15969i;

        e(long j8) {
            this.f15967g = new i(a.this.f15953d.d());
            this.f15969i = j8;
        }

        @Override // v7.r
        public void B(v7.c cVar, long j8) throws IOException {
            if (this.f15968h) {
                throw new IllegalStateException("closed");
            }
            l7.c.e(cVar.d0(), 0L, j8);
            if (j8 <= this.f15969i) {
                a.this.f15953d.B(cVar, j8);
                this.f15969i -= j8;
                return;
            }
            throw new ProtocolException("expected " + this.f15969i + " bytes but received " + j8);
        }

        @Override // v7.r, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f15968h) {
                return;
            }
            this.f15968h = true;
            if (this.f15969i > 0) {
                throw new ProtocolException("unexpected end of stream");
            }
            a.this.g(this.f15967g);
            a.this.f15954e = 3;
        }

        @Override // v7.r
        public t d() {
            return this.f15967g;
        }

        @Override // v7.r, java.io.Flushable
        public void flush() throws IOException {
            if (this.f15968h) {
                return;
            }
            a.this.f15953d.flush();
        }
    }

    private class f extends b {

        /* renamed from: k, reason: collision with root package name */
        private long f15971k;

        f(long j8) throws IOException {
            super();
            this.f15971k = j8;
            if (j8 == 0) {
                a(true, null);
            }
        }

        @Override // v7.s, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f15957h) {
                return;
            }
            if (this.f15971k != 0 && !l7.c.o(this, 100, TimeUnit.MILLISECONDS)) {
                a(false, null);
            }
            this.f15957h = true;
        }

        @Override // p7.a.b, v7.s
        public long p(v7.c cVar, long j8) throws IOException {
            if (j8 < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j8);
            }
            if (this.f15957h) {
                throw new IllegalStateException("closed");
            }
            long j9 = this.f15971k;
            if (j9 == 0) {
                return -1L;
            }
            long jP = super.p(cVar, Math.min(j9, j8));
            if (jP == -1) {
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                a(false, protocolException);
                throw protocolException;
            }
            long j10 = this.f15971k - jP;
            this.f15971k = j10;
            if (j10 == 0) {
                a(true, null);
            }
            return jP;
        }
    }

    private class g extends b {

        /* renamed from: k, reason: collision with root package name */
        private boolean f15973k;

        g() {
            super();
        }

        @Override // v7.s, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f15957h) {
                return;
            }
            if (!this.f15973k) {
                a(false, null);
            }
            this.f15957h = true;
        }

        @Override // p7.a.b, v7.s
        public long p(v7.c cVar, long j8) throws IOException {
            if (j8 < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j8);
            }
            if (this.f15957h) {
                throw new IllegalStateException("closed");
            }
            if (this.f15973k) {
                return -1L;
            }
            long jP = super.p(cVar, j8);
            if (jP != -1) {
                return jP;
            }
            this.f15973k = true;
            a(true, null);
            return -1L;
        }
    }

    public a(w wVar, n7.g gVar, v7.e eVar, v7.d dVar) {
        this.f15950a = wVar;
        this.f15951b = gVar;
        this.f15952c = eVar;
        this.f15953d = dVar;
    }

    private String m() throws IOException {
        String strS = this.f15952c.s(this.f15955f);
        this.f15955f -= strS.length();
        return strS;
    }

    @Override // o7.c
    public void a() throws IOException {
        this.f15953d.flush();
    }

    @Override // o7.c
    public void b(z zVar) throws IOException {
        o(zVar.d(), o7.i.a(zVar, this.f15951b.d().q().b().type()));
    }

    @Override // o7.c
    public c0 c(b0 b0Var) throws IOException {
        n7.g gVar = this.f15951b;
        gVar.f15089f.q(gVar.f15088e);
        String strH = b0Var.h("Content-Type");
        if (!o7.e.c(b0Var)) {
            return new h(strH, 0L, l.b(k(0L)));
        }
        if ("chunked".equalsIgnoreCase(b0Var.h("Transfer-Encoding"))) {
            return new h(strH, -1L, l.b(i(b0Var.F().i())));
        }
        long jB = o7.e.b(b0Var);
        return jB != -1 ? new h(strH, jB, l.b(k(jB))) : new h(strH, -1L, l.b(l()));
    }

    @Override // o7.c
    public void cancel() {
        n7.c cVarD = this.f15951b.d();
        if (cVarD != null) {
            cVarD.d();
        }
    }

    @Override // o7.c
    public b0.a d(boolean z8) throws IOException {
        int i8 = this.f15954e;
        if (i8 != 1 && i8 != 3) {
            throw new IllegalStateException("state: " + this.f15954e);
        }
        try {
            k kVarA = k.a(m());
            b0.a aVarJ = new b0.a().n(kVarA.f15444a).g(kVarA.f15445b).k(kVarA.f15446c).j(n());
            if (z8 && kVarA.f15445b == 100) {
                return null;
            }
            if (kVarA.f15445b == 100) {
                this.f15954e = 3;
                return aVarJ;
            }
            this.f15954e = 4;
            return aVarJ;
        } catch (EOFException e8) {
            IOException iOException = new IOException("unexpected end of stream on " + this.f15951b);
            iOException.initCause(e8);
            throw iOException;
        }
    }

    @Override // o7.c
    public void e() throws IOException {
        this.f15953d.flush();
    }

    @Override // o7.c
    public r f(z zVar, long j8) {
        if ("chunked".equalsIgnoreCase(zVar.c("Transfer-Encoding"))) {
            return h();
        }
        if (j8 != -1) {
            return j(j8);
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    void g(i iVar) {
        t tVarI = iVar.i();
        iVar.j(t.f17991d);
        tVarI.a();
        tVarI.b();
    }

    public r h() {
        if (this.f15954e == 1) {
            this.f15954e = 2;
            return new c();
        }
        throw new IllegalStateException("state: " + this.f15954e);
    }

    public s i(okhttp3.s sVar) throws IOException {
        if (this.f15954e == 4) {
            this.f15954e = 5;
            return new d(sVar);
        }
        throw new IllegalStateException("state: " + this.f15954e);
    }

    public r j(long j8) {
        if (this.f15954e == 1) {
            this.f15954e = 2;
            return new e(j8);
        }
        throw new IllegalStateException("state: " + this.f15954e);
    }

    public s k(long j8) throws IOException {
        if (this.f15954e == 4) {
            this.f15954e = 5;
            return new f(j8);
        }
        throw new IllegalStateException("state: " + this.f15954e);
    }

    public s l() throws IOException {
        if (this.f15954e != 4) {
            throw new IllegalStateException("state: " + this.f15954e);
        }
        n7.g gVar = this.f15951b;
        if (gVar == null) {
            throw new IllegalStateException("streamAllocation == null");
        }
        this.f15954e = 5;
        gVar.j();
        return new g();
    }

    public okhttp3.r n() throws IOException {
        r.a aVar = new r.a();
        while (true) {
            String strM = m();
            if (strM.length() == 0) {
                return aVar.e();
            }
            l7.a.f14403a.a(aVar, strM);
        }
    }

    public void o(okhttp3.r rVar, String str) throws IOException {
        if (this.f15954e != 0) {
            throw new IllegalStateException("state: " + this.f15954e);
        }
        this.f15953d.v(str).v("\r\n");
        int iH = rVar.h();
        for (int i8 = 0; i8 < iH; i8++) {
            this.f15953d.v(rVar.e(i8)).v(": ").v(rVar.i(i8)).v("\r\n");
        }
        this.f15953d.v("\r\n");
        this.f15954e = 1;
    }
}
