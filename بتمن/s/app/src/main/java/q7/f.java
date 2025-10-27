package q7;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import okhttp3.b0;
import okhttp3.c0;
import okhttp3.r;
import okhttp3.t;
import okhttp3.w;
import okhttp3.x;
import okhttp3.z;
import v7.s;

/* loaded from: classes.dex */
public final class f implements o7.c {

    /* renamed from: f, reason: collision with root package name */
    private static final List<String> f16196f = l7.c.t("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");

    /* renamed from: g, reason: collision with root package name */
    private static final List<String> f16197g = l7.c.t("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");

    /* renamed from: a, reason: collision with root package name */
    private final t.a f16198a;

    /* renamed from: b, reason: collision with root package name */
    final n7.g f16199b;

    /* renamed from: c, reason: collision with root package name */
    private final g f16200c;

    /* renamed from: d, reason: collision with root package name */
    private i f16201d;

    /* renamed from: e, reason: collision with root package name */
    private final x f16202e;

    class a extends v7.h {

        /* renamed from: h, reason: collision with root package name */
        boolean f16203h;

        /* renamed from: i, reason: collision with root package name */
        long f16204i;

        a(s sVar) {
            super(sVar);
            this.f16203h = false;
            this.f16204i = 0L;
        }

        private void b(IOException iOException) {
            if (this.f16203h) {
                return;
            }
            this.f16203h = true;
            f fVar = f.this;
            fVar.f16199b.r(false, fVar, this.f16204i, iOException);
        }

        @Override // v7.h, v7.s, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            super.close();
            b(null);
        }

        @Override // v7.h, v7.s
        public long p(v7.c cVar, long j8) throws IOException {
            try {
                long jP = a().p(cVar, j8);
                if (jP > 0) {
                    this.f16204i += jP;
                }
                return jP;
            } catch (IOException e8) {
                b(e8);
                throw e8;
            }
        }
    }

    public f(w wVar, t.a aVar, n7.g gVar, g gVar2) {
        this.f16198a = aVar;
        this.f16199b = gVar;
        this.f16200c = gVar2;
        List<x> listB = wVar.B();
        x xVar = x.H2_PRIOR_KNOWLEDGE;
        this.f16202e = listB.contains(xVar) ? xVar : x.HTTP_2;
    }

    public static List<c> g(z zVar) {
        r rVarD = zVar.d();
        ArrayList arrayList = new ArrayList(rVarD.h() + 4);
        arrayList.add(new c(c.f16165f, zVar.f()));
        arrayList.add(new c(c.f16166g, o7.i.c(zVar.i())));
        String strC = zVar.c("Host");
        if (strC != null) {
            arrayList.add(new c(c.f16168i, strC));
        }
        arrayList.add(new c(c.f16167h, zVar.i().D()));
        int iH = rVarD.h();
        for (int i8 = 0; i8 < iH; i8++) {
            v7.f fVarM = v7.f.m(rVarD.e(i8).toLowerCase(Locale.US));
            if (!f16196f.contains(fVarM.z())) {
                arrayList.add(new c(fVarM, rVarD.i(i8)));
            }
        }
        return arrayList;
    }

    public static b0.a h(r rVar, x xVar) throws IOException {
        r.a aVar = new r.a();
        int iH = rVar.h();
        o7.k kVarA = null;
        for (int i8 = 0; i8 < iH; i8++) {
            String strE = rVar.e(i8);
            String strI = rVar.i(i8);
            if (strE.equals(":status")) {
                kVarA = o7.k.a("HTTP/1.1 " + strI);
            } else if (!f16197g.contains(strE)) {
                l7.a.f14403a.b(aVar, strE, strI);
            }
        }
        if (kVarA != null) {
            return new b0.a().n(xVar).g(kVarA.f15445b).k(kVarA.f15446c).j(aVar.e());
        }
        throw new ProtocolException("Expected ':status' header not present");
    }

    @Override // o7.c
    public void a() throws IOException {
        this.f16201d.j().close();
    }

    @Override // o7.c
    public void b(z zVar) throws IOException {
        if (this.f16201d != null) {
            return;
        }
        i iVarU = this.f16200c.U(g(zVar), zVar.a() != null);
        this.f16201d = iVarU;
        v7.t tVarN = iVarU.n();
        long jB = this.f16198a.b();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        tVarN.g(jB, timeUnit);
        this.f16201d.u().g(this.f16198a.c(), timeUnit);
    }

    @Override // o7.c
    public c0 c(b0 b0Var) throws IOException {
        n7.g gVar = this.f16199b;
        gVar.f15089f.q(gVar.f15088e);
        return new o7.h(b0Var.h("Content-Type"), o7.e.b(b0Var), v7.l.b(new a(this.f16201d.k())));
    }

    @Override // o7.c
    public void cancel() {
        i iVar = this.f16201d;
        if (iVar != null) {
            iVar.h(b.CANCEL);
        }
    }

    @Override // o7.c
    public b0.a d(boolean z8) throws IOException {
        b0.a aVarH = h(this.f16201d.s(), this.f16202e);
        if (z8 && l7.a.f14403a.d(aVarH) == 100) {
            return null;
        }
        return aVarH;
    }

    @Override // o7.c
    public void e() throws IOException {
        this.f16200c.flush();
    }

    @Override // o7.c
    public v7.r f(z zVar, long j8) {
        return this.f16201d.j();
    }
}
