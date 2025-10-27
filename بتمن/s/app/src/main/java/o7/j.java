package o7;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;
import okhttp3.b0;
import okhttp3.d0;
import okhttp3.o;
import okhttp3.s;
import okhttp3.t;
import okhttp3.w;
import okhttp3.z;

/* loaded from: classes.dex */
public final class j implements t {

    /* renamed from: a, reason: collision with root package name */
    private final w f15439a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f15440b;

    /* renamed from: c, reason: collision with root package name */
    private volatile n7.g f15441c;

    /* renamed from: d, reason: collision with root package name */
    private Object f15442d;

    /* renamed from: e, reason: collision with root package name */
    private volatile boolean f15443e;

    public j(w wVar, boolean z8) {
        this.f15439a = wVar;
        this.f15440b = z8;
    }

    private okhttp3.a c(s sVar) {
        SSLSocketFactory sSLSocketFactory;
        HostnameVerifier hostnameVerifierU;
        okhttp3.f fVarG;
        if (sVar.n()) {
            SSLSocketFactory sSLSocketFactoryI = this.f15439a.I();
            hostnameVerifierU = this.f15439a.u();
            sSLSocketFactory = sSLSocketFactoryI;
            fVarG = this.f15439a.g();
        } else {
            sSLSocketFactory = null;
            hostnameVerifierU = null;
            fVarG = null;
        }
        return new okhttp3.a(sVar.m(), sVar.y(), this.f15439a.n(), this.f15439a.H(), sSLSocketFactory, hostnameVerifierU, fVarG, this.f15439a.D(), this.f15439a.C(), this.f15439a.B(), this.f15439a.j(), this.f15439a.E());
    }

    private z d(b0 b0Var, d0 d0Var) throws IOException {
        String strH;
        s sVarC;
        if (b0Var == null) {
            throw new IllegalStateException();
        }
        int iE = b0Var.e();
        String strF = b0Var.F().f();
        if (iE == 307 || iE == 308) {
            if (!strF.equals("GET") && !strF.equals("HEAD")) {
                return null;
            }
        } else {
            if (iE == 401) {
                return this.f15439a.d().a(d0Var, b0Var);
            }
            if (iE == 503) {
                if ((b0Var.y() == null || b0Var.y().e() != 503) && i(b0Var, Integer.MAX_VALUE) == 0) {
                    return b0Var.F();
                }
                return null;
            }
            if (iE == 407) {
                if (d0Var.b().type() == Proxy.Type.HTTP) {
                    return this.f15439a.D().a(d0Var, b0Var);
                }
                throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
            }
            if (iE == 408) {
                if (!this.f15439a.G()) {
                    return null;
                }
                b0Var.F().a();
                if ((b0Var.y() == null || b0Var.y().e() != 408) && i(b0Var, 0) <= 0) {
                    return b0Var.F();
                }
                return null;
            }
            switch (iE) {
                case 300:
                case 301:
                case 302:
                case 303:
                    break;
                default:
                    return null;
            }
        }
        if (!this.f15439a.q() || (strH = b0Var.h("Location")) == null || (sVarC = b0Var.F().i().C(strH)) == null) {
            return null;
        }
        if (!sVarC.D().equals(b0Var.F().i().D()) && !this.f15439a.s()) {
            return null;
        }
        z.a aVarG = b0Var.F().g();
        if (f.b(strF)) {
            boolean zD = f.d(strF);
            if (f.c(strF)) {
                aVarG.e("GET", null);
            } else {
                aVarG.e(strF, zD ? b0Var.F().a() : null);
            }
            if (!zD) {
                aVarG.f("Transfer-Encoding");
                aVarG.f("Content-Length");
                aVarG.f("Content-Type");
            }
        }
        if (!j(b0Var, sVarC)) {
            aVarG.f("Authorization");
        }
        return aVarG.i(sVarC).b();
    }

    private boolean f(IOException iOException, boolean z8) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        return iOException instanceof InterruptedIOException ? (iOException instanceof SocketTimeoutException) && !z8 : (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) ? false : true;
    }

    private boolean g(IOException iOException, n7.g gVar, boolean z8, z zVar) {
        gVar.q(iOException);
        if (this.f15439a.G()) {
            return !(z8 && h(iOException, zVar)) && f(iOException, z8) && gVar.h();
        }
        return false;
    }

    private boolean h(IOException iOException, z zVar) {
        zVar.a();
        return iOException instanceof FileNotFoundException;
    }

    private int i(b0 b0Var, int i8) {
        String strH = b0Var.h("Retry-After");
        if (strH == null) {
            return i8;
        }
        if (strH.matches("\\d+")) {
            return Integer.valueOf(strH).intValue();
        }
        return Integer.MAX_VALUE;
    }

    private boolean j(b0 b0Var, s sVar) {
        s sVarI = b0Var.F().i();
        return sVarI.m().equals(sVar.m()) && sVarI.y() == sVar.y() && sVarI.D().equals(sVar.D());
    }

    @Override // okhttp3.t
    public b0 a(t.a aVar) throws IOException {
        b0 b0VarJ;
        z zVarA = aVar.a();
        g gVar = (g) aVar;
        okhttp3.d dVarG = gVar.g();
        o oVarH = gVar.h();
        n7.g gVar2 = new n7.g(this.f15439a.i(), c(zVarA.i()), dVarG, oVarH, this.f15442d);
        this.f15441c = gVar2;
        b0 b0Var = null;
        int i8 = 0;
        while (!this.f15443e) {
            try {
                try {
                    b0VarJ = gVar.j(zVarA, gVar2, null, null);
                    if (b0Var != null) {
                        b0VarJ = b0VarJ.u().m(b0Var.u().b(null).c()).c();
                    }
                } catch (IOException e8) {
                    if (!g(e8, gVar2, !(e8 instanceof q7.a), zVarA)) {
                        throw e8;
                    }
                } catch (n7.e e9) {
                    if (!g(e9.c(), gVar2, false, zVarA)) {
                        throw e9.b();
                    }
                }
                try {
                    z zVarD = d(b0VarJ, gVar2.o());
                    if (zVarD == null) {
                        gVar2.k();
                        return b0VarJ;
                    }
                    l7.c.f(b0VarJ.a());
                    int i9 = i8 + 1;
                    if (i9 > 20) {
                        gVar2.k();
                        throw new ProtocolException("Too many follow-up requests: " + i9);
                    }
                    zVarD.a();
                    if (!j(b0VarJ, zVarD.i())) {
                        gVar2.k();
                        gVar2 = new n7.g(this.f15439a.i(), c(zVarD.i()), dVarG, oVarH, this.f15442d);
                        this.f15441c = gVar2;
                    } else if (gVar2.c() != null) {
                        throw new IllegalStateException("Closing the body of " + b0VarJ + " didn't close its backing stream. Bad interceptor?");
                    }
                    b0Var = b0VarJ;
                    zVarA = zVarD;
                    i8 = i9;
                } catch (IOException e10) {
                    gVar2.k();
                    throw e10;
                }
            } catch (Throwable th) {
                gVar2.q(null);
                gVar2.k();
                throw th;
            }
        }
        gVar2.k();
        throw new IOException("Canceled");
    }

    public void b() {
        this.f15443e = true;
        n7.g gVar = this.f15441c;
        if (gVar != null) {
            gVar.b();
        }
    }

    public boolean e() {
        return this.f15443e;
    }

    public void k(Object obj) {
        this.f15442d = obj;
    }
}
