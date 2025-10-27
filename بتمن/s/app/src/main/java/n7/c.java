package n7;

import java.io.IOException;
import java.lang.ref.Reference;
import java.net.ConnectException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import okhttp3.b0;
import okhttp3.d0;
import okhttp3.h;
import okhttp3.i;
import okhttp3.j;
import okhttp3.o;
import okhttp3.q;
import okhttp3.s;
import okhttp3.t;
import okhttp3.w;
import okhttp3.x;
import okhttp3.z;
import q7.g;
import v7.l;

/* loaded from: classes.dex */
public final class c extends g.j implements h {

    /* renamed from: b, reason: collision with root package name */
    private final i f15057b;

    /* renamed from: c, reason: collision with root package name */
    private final d0 f15058c;

    /* renamed from: d, reason: collision with root package name */
    private Socket f15059d;

    /* renamed from: e, reason: collision with root package name */
    private Socket f15060e;

    /* renamed from: f, reason: collision with root package name */
    private q f15061f;

    /* renamed from: g, reason: collision with root package name */
    private x f15062g;

    /* renamed from: h, reason: collision with root package name */
    private q7.g f15063h;

    /* renamed from: i, reason: collision with root package name */
    private v7.e f15064i;

    /* renamed from: j, reason: collision with root package name */
    private v7.d f15065j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f15066k;

    /* renamed from: l, reason: collision with root package name */
    public int f15067l;

    /* renamed from: m, reason: collision with root package name */
    public int f15068m = 1;

    /* renamed from: n, reason: collision with root package name */
    public final List<Reference<g>> f15069n = new ArrayList();

    /* renamed from: o, reason: collision with root package name */
    public long f15070o = Long.MAX_VALUE;

    public c(i iVar, d0 d0Var) {
        this.f15057b = iVar;
        this.f15058c = d0Var;
    }

    private void f(int i8, int i9, okhttp3.d dVar, o oVar) throws IOException {
        Proxy proxyB = this.f15058c.b();
        this.f15059d = (proxyB.type() == Proxy.Type.DIRECT || proxyB.type() == Proxy.Type.HTTP) ? this.f15058c.a().j().createSocket() : new Socket(proxyB);
        oVar.f(dVar, this.f15058c.d(), proxyB);
        this.f15059d.setSoTimeout(i9);
        try {
            r7.g.l().h(this.f15059d, this.f15058c.d(), i8);
            try {
                this.f15064i = l.b(l.i(this.f15059d));
                this.f15065j = l.a(l.f(this.f15059d));
            } catch (NullPointerException e8) {
                if ("throw with null exception".equals(e8.getMessage())) {
                    throw new IOException(e8);
                }
            }
        } catch (ConnectException e9) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.f15058c.d());
            connectException.initCause(e9);
            throw connectException;
        }
    }

    private void g(b bVar) throws Throwable {
        okhttp3.a aVarA = this.f15058c.a();
        SSLSocket sSLSocket = null;
        try {
            try {
                SSLSocket sSLSocket2 = (SSLSocket) aVarA.k().createSocket(this.f15059d, aVarA.l().m(), aVarA.l().y(), true);
                try {
                    j jVarA = bVar.a(sSLSocket2);
                    if (jVarA.f()) {
                        r7.g.l().g(sSLSocket2, aVarA.l().m(), aVarA.f());
                    }
                    sSLSocket2.startHandshake();
                    SSLSession session = sSLSocket2.getSession();
                    q qVarB = q.b(session);
                    if (aVarA.e().verify(aVarA.l().m(), session)) {
                        aVarA.a().a(aVarA.l().m(), qVarB.c());
                        String strN = jVarA.f() ? r7.g.l().n(sSLSocket2) : null;
                        this.f15060e = sSLSocket2;
                        this.f15064i = l.b(l.i(sSLSocket2));
                        this.f15065j = l.a(l.f(this.f15060e));
                        this.f15061f = qVarB;
                        this.f15062g = strN != null ? x.get(strN) : x.HTTP_1_1;
                        r7.g.l().a(sSLSocket2);
                        return;
                    }
                    List<Certificate> listC = qVarB.c();
                    if (listC.isEmpty()) {
                        throw new SSLPeerUnverifiedException("Hostname " + aVarA.l().m() + " not verified (no certificates)");
                    }
                    X509Certificate x509Certificate = (X509Certificate) listC.get(0);
                    throw new SSLPeerUnverifiedException("Hostname " + aVarA.l().m() + " not verified:\n    certificate: " + okhttp3.f.c(x509Certificate) + "\n    DN: " + x509Certificate.getSubjectDN().getName() + "\n    subjectAltNames: " + t7.d.a(x509Certificate));
                } catch (AssertionError e8) {
                    e = e8;
                    if (!l7.c.z(e)) {
                        throw e;
                    }
                    throw new IOException(e);
                } catch (Throwable th) {
                    th = th;
                    sSLSocket = sSLSocket2;
                    if (sSLSocket != null) {
                        r7.g.l().a(sSLSocket);
                    }
                    l7.c.g(sSLSocket);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (AssertionError e9) {
            e = e9;
        }
    }

    private void h(int i8, int i9, int i10, okhttp3.d dVar, o oVar) throws IOException {
        z zVarJ = j();
        s sVarI = zVarJ.i();
        for (int i11 = 0; i11 < 21; i11++) {
            f(i8, i9, dVar, oVar);
            zVarJ = i(i9, i10, zVarJ, sVarI);
            if (zVarJ == null) {
                return;
            }
            l7.c.g(this.f15059d);
            this.f15059d = null;
            this.f15065j = null;
            this.f15064i = null;
            oVar.d(dVar, this.f15058c.d(), this.f15058c.b(), null);
        }
    }

    private z i(int i8, int i9, z zVar, s sVar) throws IOException {
        String str = "CONNECT " + l7.c.r(sVar, true) + " HTTP/1.1";
        while (true) {
            p7.a aVar = new p7.a(null, null, this.f15064i, this.f15065j);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.f15064i.d().g(i8, timeUnit);
            this.f15065j.d().g(i9, timeUnit);
            aVar.o(zVar.d(), str);
            aVar.a();
            b0 b0VarC = aVar.d(false).p(zVar).c();
            long jB = o7.e.b(b0VarC);
            if (jB == -1) {
                jB = 0;
            }
            v7.s sVarK = aVar.k(jB);
            l7.c.C(sVarK, Integer.MAX_VALUE, timeUnit);
            sVarK.close();
            int iE = b0VarC.e();
            if (iE == 200) {
                if (this.f15064i.c().m() && this.f15065j.c().m()) {
                    return null;
                }
                throw new IOException("TLS tunnel buffered too many bytes!");
            }
            if (iE != 407) {
                throw new IOException("Unexpected response code for CONNECT: " + b0VarC.e());
            }
            z zVarA = this.f15058c.a().h().a(this.f15058c, b0VarC);
            if (zVarA == null) {
                throw new IOException("Failed to authenticate with proxy");
            }
            if ("close".equalsIgnoreCase(b0VarC.h("Connection"))) {
                return zVarA;
            }
            zVar = zVarA;
        }
    }

    private z j() throws IOException {
        z zVarB = new z.a().i(this.f15058c.a().l()).e("CONNECT", null).c("Host", l7.c.r(this.f15058c.a().l(), true)).c("Proxy-Connection", "Keep-Alive").c("User-Agent", l7.d.a()).b();
        z zVarA = this.f15058c.a().h().a(this.f15058c, new b0.a().p(zVarB).n(x.HTTP_1_1).g(407).k("Preemptive Authenticate").b(l7.c.f14407c).q(-1L).o(-1L).i("Proxy-Authenticate", "OkHttp-Preemptive").c());
        return zVarA != null ? zVarA : zVarB;
    }

    private void k(b bVar, int i8, okhttp3.d dVar, o oVar) throws Throwable {
        if (this.f15058c.a().k() != null) {
            oVar.u(dVar);
            g(bVar);
            oVar.t(dVar, this.f15061f);
            if (this.f15062g == x.HTTP_2) {
                s(i8);
                return;
            }
            return;
        }
        List<x> listF = this.f15058c.a().f();
        x xVar = x.H2_PRIOR_KNOWLEDGE;
        if (!listF.contains(xVar)) {
            this.f15060e = this.f15059d;
            this.f15062g = x.HTTP_1_1;
        } else {
            this.f15060e = this.f15059d;
            this.f15062g = xVar;
            s(i8);
        }
    }

    private void s(int i8) throws IOException {
        this.f15060e.setSoTimeout(0);
        q7.g gVarA = new g.h(true).d(this.f15060e, this.f15058c.a().l().m(), this.f15064i, this.f15065j).b(this).c(i8).a();
        this.f15063h = gVarA;
        gVarA.e0();
    }

    @Override // okhttp3.h
    public x a() {
        return this.f15062g;
    }

    @Override // q7.g.j
    public void b(q7.g gVar) {
        synchronized (this.f15057b) {
            this.f15068m = gVar.M();
        }
    }

    @Override // q7.g.j
    public void c(q7.i iVar) throws IOException {
        iVar.f(q7.b.REFUSED_STREAM);
    }

    public void d() {
        l7.c.g(this.f15059d);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f4 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0142 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e(int r17, int r18, int r19, int r20, boolean r21, okhttp3.d r22, okhttp3.o r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 346
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: n7.c.e(int, int, int, int, boolean, okhttp3.d, okhttp3.o):void");
    }

    public q l() {
        return this.f15061f;
    }

    public boolean m(okhttp3.a aVar, d0 d0Var) {
        if (this.f15069n.size() >= this.f15068m || this.f15066k || !l7.a.f14403a.g(this.f15058c.a(), aVar)) {
            return false;
        }
        if (aVar.l().m().equals(q().a().l().m())) {
            return true;
        }
        if (this.f15063h == null || d0Var == null || d0Var.b().type() != Proxy.Type.DIRECT || this.f15058c.b().type() != Proxy.Type.DIRECT || !this.f15058c.d().equals(d0Var.d()) || d0Var.a().e() != t7.d.f16663a || !t(aVar.l())) {
            return false;
        }
        try {
            aVar.a().a(aVar.l().m(), l().c());
            return true;
        } catch (SSLPeerUnverifiedException unused) {
            return false;
        }
    }

    public boolean n(boolean z8) {
        if (this.f15060e.isClosed() || this.f15060e.isInputShutdown() || this.f15060e.isOutputShutdown()) {
            return false;
        }
        q7.g gVar = this.f15063h;
        if (gVar != null) {
            return gVar.L(System.nanoTime());
        }
        if (z8) {
            try {
                int soTimeout = this.f15060e.getSoTimeout();
                try {
                    this.f15060e.setSoTimeout(1);
                    return !this.f15064i.m();
                } finally {
                    this.f15060e.setSoTimeout(soTimeout);
                }
            } catch (SocketTimeoutException unused) {
            } catch (IOException unused2) {
                return false;
            }
        }
        return true;
    }

    public boolean o() {
        return this.f15063h != null;
    }

    public o7.c p(w wVar, t.a aVar, g gVar) throws SocketException {
        if (this.f15063h != null) {
            return new q7.f(wVar, aVar, gVar, this.f15063h);
        }
        this.f15060e.setSoTimeout(aVar.b());
        v7.t tVarD = this.f15064i.d();
        long jB = aVar.b();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        tVarD.g(jB, timeUnit);
        this.f15065j.d().g(aVar.c(), timeUnit);
        return new p7.a(wVar, gVar, this.f15064i, this.f15065j);
    }

    public d0 q() {
        return this.f15058c;
    }

    public Socket r() {
        return this.f15060e;
    }

    public boolean t(s sVar) {
        if (sVar.y() != this.f15058c.a().l().y()) {
            return false;
        }
        if (sVar.m().equals(this.f15058c.a().l().m())) {
            return true;
        }
        return this.f15061f != null && t7.d.f16663a.c(sVar.m(), (X509Certificate) this.f15061f.c().get(0));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Connection{");
        sb.append(this.f15058c.a().l().m());
        sb.append(":");
        sb.append(this.f15058c.a().l().y());
        sb.append(", proxy=");
        sb.append(this.f15058c.b());
        sb.append(" hostAddress=");
        sb.append(this.f15058c.d());
        sb.append(" cipherSuite=");
        q qVar = this.f15061f;
        sb.append(qVar != null ? qVar.a() : "none");
        sb.append(" protocol=");
        sb.append(this.f15062g);
        sb.append('}');
        return sb.toString();
    }
}
