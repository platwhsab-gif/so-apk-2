package okhttp3;

import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: e, reason: collision with root package name */
    private static final g[] f15618e;

    /* renamed from: f, reason: collision with root package name */
    private static final g[] f15619f;

    /* renamed from: g, reason: collision with root package name */
    public static final j f15620g;

    /* renamed from: h, reason: collision with root package name */
    public static final j f15621h;

    /* renamed from: i, reason: collision with root package name */
    public static final j f15622i;

    /* renamed from: j, reason: collision with root package name */
    public static final j f15623j;

    /* renamed from: a, reason: collision with root package name */
    final boolean f15624a;

    /* renamed from: b, reason: collision with root package name */
    final boolean f15625b;

    /* renamed from: c, reason: collision with root package name */
    final String[] f15626c;

    /* renamed from: d, reason: collision with root package name */
    final String[] f15627d;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        boolean f15628a;

        /* renamed from: b, reason: collision with root package name */
        String[] f15629b;

        /* renamed from: c, reason: collision with root package name */
        String[] f15630c;

        /* renamed from: d, reason: collision with root package name */
        boolean f15631d;

        public a(j jVar) {
            this.f15628a = jVar.f15624a;
            this.f15629b = jVar.f15626c;
            this.f15630c = jVar.f15627d;
            this.f15631d = jVar.f15625b;
        }

        a(boolean z8) {
            this.f15628a = z8;
        }

        public j a() {
            return new j(this);
        }

        public a b(String... strArr) {
            if (!this.f15628a) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            }
            if (strArr.length == 0) {
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
            this.f15629b = (String[]) strArr.clone();
            return this;
        }

        public a c(g... gVarArr) {
            if (!this.f15628a) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            }
            String[] strArr = new String[gVarArr.length];
            for (int i8 = 0; i8 < gVarArr.length; i8++) {
                strArr[i8] = gVarArr[i8].f15601a;
            }
            return b(strArr);
        }

        public a d(boolean z8) {
            if (!this.f15628a) {
                throw new IllegalStateException("no TLS extensions for cleartext connections");
            }
            this.f15631d = z8;
            return this;
        }

        public a e(String... strArr) {
            if (!this.f15628a) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            }
            if (strArr.length == 0) {
                throw new IllegalArgumentException("At least one TLS version is required");
            }
            this.f15630c = (String[]) strArr.clone();
            return this;
        }

        public a f(e0... e0VarArr) {
            if (!this.f15628a) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            }
            String[] strArr = new String[e0VarArr.length];
            for (int i8 = 0; i8 < e0VarArr.length; i8++) {
                strArr[i8] = e0VarArr[i8].javaName;
            }
            return e(strArr);
        }
    }

    static {
        g gVar = g.f15572n1;
        g gVar2 = g.f15575o1;
        g gVar3 = g.f15578p1;
        g gVar4 = g.f15581q1;
        g gVar5 = g.f15584r1;
        g gVar6 = g.Z0;
        g gVar7 = g.f15542d1;
        g gVar8 = g.f15533a1;
        g gVar9 = g.f15545e1;
        g gVar10 = g.f15563k1;
        g gVar11 = g.f15560j1;
        g[] gVarArr = {gVar, gVar2, gVar3, gVar4, gVar5, gVar6, gVar7, gVar8, gVar9, gVar10, gVar11};
        f15618e = gVarArr;
        g[] gVarArr2 = {gVar, gVar2, gVar3, gVar4, gVar5, gVar6, gVar7, gVar8, gVar9, gVar10, gVar11, g.K0, g.L0, g.f15556i0, g.f15559j0, g.G, g.K, g.f15561k};
        f15619f = gVarArr2;
        a aVarC = new a(true).c(gVarArr);
        e0 e0Var = e0.TLS_1_3;
        e0 e0Var2 = e0.TLS_1_2;
        f15620g = aVarC.f(e0Var, e0Var2).d(true).a();
        a aVarC2 = new a(true).c(gVarArr2);
        e0 e0Var3 = e0.TLS_1_0;
        f15621h = aVarC2.f(e0Var, e0Var2, e0.TLS_1_1, e0Var3).d(true).a();
        f15622i = new a(true).c(gVarArr2).f(e0Var3).d(true).a();
        f15623j = new a(false).a();
    }

    j(a aVar) {
        this.f15624a = aVar.f15628a;
        this.f15626c = aVar.f15629b;
        this.f15627d = aVar.f15630c;
        this.f15625b = aVar.f15631d;
    }

    private j e(SSLSocket sSLSocket, boolean z8) {
        String[] strArrY = this.f15626c != null ? l7.c.y(g.f15534b, sSLSocket.getEnabledCipherSuites(), this.f15626c) : sSLSocket.getEnabledCipherSuites();
        String[] strArrY2 = this.f15627d != null ? l7.c.y(l7.c.f14421q, sSLSocket.getEnabledProtocols(), this.f15627d) : sSLSocket.getEnabledProtocols();
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        int iV = l7.c.v(g.f15534b, supportedCipherSuites, "TLS_FALLBACK_SCSV");
        if (z8 && iV != -1) {
            strArrY = l7.c.h(strArrY, supportedCipherSuites[iV]);
        }
        return new a(this).b(strArrY).e(strArrY2).a();
    }

    void a(SSLSocket sSLSocket, boolean z8) {
        j jVarE = e(sSLSocket, z8);
        String[] strArr = jVarE.f15627d;
        if (strArr != null) {
            sSLSocket.setEnabledProtocols(strArr);
        }
        String[] strArr2 = jVarE.f15626c;
        if (strArr2 != null) {
            sSLSocket.setEnabledCipherSuites(strArr2);
        }
    }

    public List<g> b() {
        String[] strArr = this.f15626c;
        if (strArr != null) {
            return g.b(strArr);
        }
        return null;
    }

    public boolean c(SSLSocket sSLSocket) {
        if (!this.f15624a) {
            return false;
        }
        String[] strArr = this.f15627d;
        if (strArr != null && !l7.c.A(l7.c.f14421q, strArr, sSLSocket.getEnabledProtocols())) {
            return false;
        }
        String[] strArr2 = this.f15626c;
        return strArr2 == null || l7.c.A(g.f15534b, strArr2, sSLSocket.getEnabledCipherSuites());
    }

    public boolean d() {
        return this.f15624a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        j jVar = (j) obj;
        boolean z8 = this.f15624a;
        if (z8 != jVar.f15624a) {
            return false;
        }
        return !z8 || (Arrays.equals(this.f15626c, jVar.f15626c) && Arrays.equals(this.f15627d, jVar.f15627d) && this.f15625b == jVar.f15625b);
    }

    public boolean f() {
        return this.f15625b;
    }

    public List<e0> g() {
        String[] strArr = this.f15627d;
        if (strArr != null) {
            return e0.forJavaNames(strArr);
        }
        return null;
    }

    public int hashCode() {
        if (this.f15624a) {
            return ((((527 + Arrays.hashCode(this.f15626c)) * 31) + Arrays.hashCode(this.f15627d)) * 31) + (!this.f15625b ? 1 : 0);
        }
        return 17;
    }

    public String toString() {
        if (!this.f15624a) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + (this.f15626c != null ? b().toString() : "[all enabled]") + ", tlsVersions=" + (this.f15627d != null ? g().toString() : "[all enabled]") + ", supportsTlsExtensions=" + this.f15625b + ")";
    }
}
