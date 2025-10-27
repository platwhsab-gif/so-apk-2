package okhttp3;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import okhttp3.b0;
import okhttp3.d;
import okhttp3.o;
import okhttp3.r;

/* loaded from: classes.dex */
public class w implements Cloneable, d.a {
    static final List<x> H = l7.c.t(x.HTTP_2, x.HTTP_1_1);
    static final List<j> I = l7.c.t(j.f15621h, j.f15623j);
    final boolean A;
    final boolean B;
    final int C;
    final int D;
    final int E;
    final int F;
    final int G;

    /* renamed from: g, reason: collision with root package name */
    final m f15710g;

    /* renamed from: h, reason: collision with root package name */
    final Proxy f15711h;

    /* renamed from: i, reason: collision with root package name */
    final List<x> f15712i;

    /* renamed from: j, reason: collision with root package name */
    final List<j> f15713j;

    /* renamed from: k, reason: collision with root package name */
    final List<t> f15714k;

    /* renamed from: l, reason: collision with root package name */
    final List<t> f15715l;

    /* renamed from: m, reason: collision with root package name */
    final o.c f15716m;

    /* renamed from: n, reason: collision with root package name */
    final ProxySelector f15717n;

    /* renamed from: o, reason: collision with root package name */
    final l f15718o;

    /* renamed from: p, reason: collision with root package name */
    final m7.d f15719p;

    /* renamed from: q, reason: collision with root package name */
    final SocketFactory f15720q;

    /* renamed from: r, reason: collision with root package name */
    final SSLSocketFactory f15721r;

    /* renamed from: s, reason: collision with root package name */
    final t7.c f15722s;

    /* renamed from: t, reason: collision with root package name */
    final HostnameVerifier f15723t;

    /* renamed from: u, reason: collision with root package name */
    final f f15724u;

    /* renamed from: v, reason: collision with root package name */
    final okhttp3.b f15725v;

    /* renamed from: w, reason: collision with root package name */
    final okhttp3.b f15726w;

    /* renamed from: x, reason: collision with root package name */
    final i f15727x;

    /* renamed from: y, reason: collision with root package name */
    final n f15728y;

    /* renamed from: z, reason: collision with root package name */
    final boolean f15729z;

    class a extends l7.a {
        a() {
        }

        @Override // l7.a
        public void a(r.a aVar, String str) {
            aVar.c(str);
        }

        @Override // l7.a
        public void b(r.a aVar, String str, String str2) {
            aVar.d(str, str2);
        }

        @Override // l7.a
        public void c(j jVar, SSLSocket sSLSocket, boolean z8) {
            jVar.a(sSLSocket, z8);
        }

        @Override // l7.a
        public int d(b0.a aVar) {
            return aVar.f15480c;
        }

        @Override // l7.a
        public boolean e(i iVar, n7.c cVar) {
            return iVar.b(cVar);
        }

        @Override // l7.a
        public Socket f(i iVar, okhttp3.a aVar, n7.g gVar) {
            return iVar.c(aVar, gVar);
        }

        @Override // l7.a
        public boolean g(okhttp3.a aVar, okhttp3.a aVar2) {
            return aVar.d(aVar2);
        }

        @Override // l7.a
        public n7.c h(i iVar, okhttp3.a aVar, n7.g gVar, d0 d0Var) {
            return iVar.d(aVar, gVar, d0Var);
        }

        @Override // l7.a
        public void i(i iVar, n7.c cVar) {
            iVar.f(cVar);
        }

        @Override // l7.a
        public n7.d j(i iVar) {
            return iVar.f15607e;
        }

        @Override // l7.a
        public IOException k(d dVar, IOException iOException) {
            return ((y) dVar).j(iOException);
        }
    }

    public static final class b {
        int A;

        /* renamed from: b, reason: collision with root package name */
        Proxy f15731b;

        /* renamed from: h, reason: collision with root package name */
        ProxySelector f15737h;

        /* renamed from: i, reason: collision with root package name */
        l f15738i;

        /* renamed from: j, reason: collision with root package name */
        m7.d f15739j;

        /* renamed from: k, reason: collision with root package name */
        SocketFactory f15740k;

        /* renamed from: l, reason: collision with root package name */
        SSLSocketFactory f15741l;

        /* renamed from: m, reason: collision with root package name */
        t7.c f15742m;

        /* renamed from: n, reason: collision with root package name */
        HostnameVerifier f15743n;

        /* renamed from: o, reason: collision with root package name */
        f f15744o;

        /* renamed from: p, reason: collision with root package name */
        okhttp3.b f15745p;

        /* renamed from: q, reason: collision with root package name */
        okhttp3.b f15746q;

        /* renamed from: r, reason: collision with root package name */
        i f15747r;

        /* renamed from: s, reason: collision with root package name */
        n f15748s;

        /* renamed from: t, reason: collision with root package name */
        boolean f15749t;

        /* renamed from: u, reason: collision with root package name */
        boolean f15750u;

        /* renamed from: v, reason: collision with root package name */
        boolean f15751v;

        /* renamed from: w, reason: collision with root package name */
        int f15752w;

        /* renamed from: x, reason: collision with root package name */
        int f15753x;

        /* renamed from: y, reason: collision with root package name */
        int f15754y;

        /* renamed from: z, reason: collision with root package name */
        int f15755z;

        /* renamed from: e, reason: collision with root package name */
        final List<t> f15734e = new ArrayList();

        /* renamed from: f, reason: collision with root package name */
        final List<t> f15735f = new ArrayList();

        /* renamed from: a, reason: collision with root package name */
        m f15730a = new m();

        /* renamed from: c, reason: collision with root package name */
        List<x> f15732c = w.H;

        /* renamed from: d, reason: collision with root package name */
        List<j> f15733d = w.I;

        /* renamed from: g, reason: collision with root package name */
        o.c f15736g = o.k(o.f15654a);

        public b() {
            ProxySelector proxySelector = ProxySelector.getDefault();
            this.f15737h = proxySelector;
            if (proxySelector == null) {
                this.f15737h = new s7.a();
            }
            this.f15738i = l.f15645a;
            this.f15740k = SocketFactory.getDefault();
            this.f15743n = t7.d.f16663a;
            this.f15744o = f.f15524c;
            okhttp3.b bVar = okhttp3.b.f15464a;
            this.f15745p = bVar;
            this.f15746q = bVar;
            this.f15747r = new i();
            this.f15748s = n.f15653a;
            this.f15749t = true;
            this.f15750u = true;
            this.f15751v = true;
            this.f15752w = 0;
            this.f15753x = 10000;
            this.f15754y = 10000;
            this.f15755z = 10000;
            this.A = 0;
        }

        public b a(t tVar) {
            if (tVar == null) {
                throw new IllegalArgumentException("interceptor == null");
            }
            this.f15734e.add(tVar);
            return this;
        }

        public b b(okhttp3.b bVar) {
            if (bVar == null) {
                throw new NullPointerException("authenticator == null");
            }
            this.f15746q = bVar;
            return this;
        }

        public w c() {
            return new w(this);
        }

        public b d(SSLSocketFactory sSLSocketFactory, X509TrustManager x509TrustManager) {
            if (sSLSocketFactory == null) {
                throw new NullPointerException("sslSocketFactory == null");
            }
            if (x509TrustManager == null) {
                throw new NullPointerException("trustManager == null");
            }
            this.f15741l = sSLSocketFactory;
            this.f15742m = t7.c.b(x509TrustManager);
            return this;
        }
    }

    static {
        l7.a.f14403a = new a();
    }

    public w() {
        this(new b());
    }

    w(b bVar) {
        boolean z8;
        t7.c cVarB;
        this.f15710g = bVar.f15730a;
        this.f15711h = bVar.f15731b;
        this.f15712i = bVar.f15732c;
        List<j> list = bVar.f15733d;
        this.f15713j = list;
        this.f15714k = l7.c.s(bVar.f15734e);
        this.f15715l = l7.c.s(bVar.f15735f);
        this.f15716m = bVar.f15736g;
        this.f15717n = bVar.f15737h;
        this.f15718o = bVar.f15738i;
        this.f15719p = bVar.f15739j;
        this.f15720q = bVar.f15740k;
        Iterator<j> it = list.iterator();
        loop0: while (true) {
            while (it.hasNext()) {
                z8 = z8 || it.next().d();
            }
        }
        SSLSocketFactory sSLSocketFactory = bVar.f15741l;
        if (sSLSocketFactory == null && z8) {
            X509TrustManager x509TrustManagerB = l7.c.B();
            this.f15721r = z(x509TrustManagerB);
            cVarB = t7.c.b(x509TrustManagerB);
        } else {
            this.f15721r = sSLSocketFactory;
            cVarB = bVar.f15742m;
        }
        this.f15722s = cVarB;
        if (this.f15721r != null) {
            r7.g.l().f(this.f15721r);
        }
        this.f15723t = bVar.f15743n;
        this.f15724u = bVar.f15744o.f(this.f15722s);
        this.f15725v = bVar.f15745p;
        this.f15726w = bVar.f15746q;
        this.f15727x = bVar.f15747r;
        this.f15728y = bVar.f15748s;
        this.f15729z = bVar.f15749t;
        this.A = bVar.f15750u;
        this.B = bVar.f15751v;
        this.C = bVar.f15752w;
        this.D = bVar.f15753x;
        this.E = bVar.f15754y;
        this.F = bVar.f15755z;
        this.G = bVar.A;
        if (this.f15714k.contains(null)) {
            throw new IllegalStateException("Null interceptor: " + this.f15714k);
        }
        if (this.f15715l.contains(null)) {
            throw new IllegalStateException("Null network interceptor: " + this.f15715l);
        }
    }

    private static SSLSocketFactory z(X509TrustManager x509TrustManager) {
        try {
            SSLContext sSLContextM = r7.g.l().m();
            sSLContextM.init(null, new TrustManager[]{x509TrustManager}, null);
            return sSLContextM.getSocketFactory();
        } catch (GeneralSecurityException e8) {
            throw l7.c.b("No System TLS", e8);
        }
    }

    public int A() {
        return this.G;
    }

    public List<x> B() {
        return this.f15712i;
    }

    public Proxy C() {
        return this.f15711h;
    }

    public okhttp3.b D() {
        return this.f15725v;
    }

    public ProxySelector E() {
        return this.f15717n;
    }

    public int F() {
        return this.E;
    }

    public boolean G() {
        return this.B;
    }

    public SocketFactory H() {
        return this.f15720q;
    }

    public SSLSocketFactory I() {
        return this.f15721r;
    }

    public int J() {
        return this.F;
    }

    @Override // okhttp3.d.a
    public d c(z zVar) {
        return y.h(this, zVar, false);
    }

    public okhttp3.b d() {
        return this.f15726w;
    }

    public int f() {
        return this.C;
    }

    public f g() {
        return this.f15724u;
    }

    public int h() {
        return this.D;
    }

    public i i() {
        return this.f15727x;
    }

    public List<j> j() {
        return this.f15713j;
    }

    public l k() {
        return this.f15718o;
    }

    public m m() {
        return this.f15710g;
    }

    public n n() {
        return this.f15728y;
    }

    public o.c p() {
        return this.f15716m;
    }

    public boolean q() {
        return this.A;
    }

    public boolean s() {
        return this.f15729z;
    }

    public HostnameVerifier u() {
        return this.f15723t;
    }

    public List<t> v() {
        return this.f15714k;
    }

    m7.d w() {
        return this.f15719p;
    }

    public List<t> x() {
        return this.f15715l;
    }
}
