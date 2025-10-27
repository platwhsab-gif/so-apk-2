package k1;

import java.util.Collections;
import k1.i0;
import v0.m2;
import v0.r1;
import x0.a;

/* loaded from: classes.dex */
public final class s implements m {

    /* renamed from: a, reason: collision with root package name */
    private final String f13866a;

    /* renamed from: b, reason: collision with root package name */
    private final p2.a0 f13867b;

    /* renamed from: c, reason: collision with root package name */
    private final p2.z f13868c;

    /* renamed from: d, reason: collision with root package name */
    private a1.e0 f13869d;

    /* renamed from: e, reason: collision with root package name */
    private String f13870e;

    /* renamed from: f, reason: collision with root package name */
    private r1 f13871f;

    /* renamed from: g, reason: collision with root package name */
    private int f13872g;

    /* renamed from: h, reason: collision with root package name */
    private int f13873h;

    /* renamed from: i, reason: collision with root package name */
    private int f13874i;

    /* renamed from: j, reason: collision with root package name */
    private int f13875j;

    /* renamed from: k, reason: collision with root package name */
    private long f13876k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f13877l;

    /* renamed from: m, reason: collision with root package name */
    private int f13878m;

    /* renamed from: n, reason: collision with root package name */
    private int f13879n;

    /* renamed from: o, reason: collision with root package name */
    private int f13880o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f13881p;

    /* renamed from: q, reason: collision with root package name */
    private long f13882q;

    /* renamed from: r, reason: collision with root package name */
    private int f13883r;

    /* renamed from: s, reason: collision with root package name */
    private long f13884s;

    /* renamed from: t, reason: collision with root package name */
    private int f13885t;

    /* renamed from: u, reason: collision with root package name */
    private String f13886u;

    public s(String str) {
        this.f13866a = str;
        p2.a0 a0Var = new p2.a0(1024);
        this.f13867b = a0Var;
        this.f13868c = new p2.z(a0Var.d());
        this.f13876k = -9223372036854775807L;
    }

    private static long a(p2.z zVar) {
        return zVar.h((zVar.h(2) + 1) * 8);
    }

    private void g(p2.z zVar) throws m2 {
        if (!zVar.g()) {
            this.f13877l = true;
            l(zVar);
        } else if (!this.f13877l) {
            return;
        }
        if (this.f13878m != 0) {
            throw m2.a(null, null);
        }
        if (this.f13879n != 0) {
            throw m2.a(null, null);
        }
        k(zVar, j(zVar));
        if (this.f13881p) {
            zVar.r((int) this.f13882q);
        }
    }

    private int h(p2.z zVar) throws m2 {
        int iB = zVar.b();
        a.b bVarE = x0.a.e(zVar, true);
        this.f13886u = bVarE.f18405c;
        this.f13883r = bVarE.f18403a;
        this.f13885t = bVarE.f18404b;
        return iB - zVar.b();
    }

    private void i(p2.z zVar) {
        int i8;
        int iH = zVar.h(3);
        this.f13880o = iH;
        if (iH == 0) {
            i8 = 8;
        } else {
            if (iH != 1) {
                if (iH == 3 || iH == 4 || iH == 5) {
                    zVar.r(6);
                    return;
                } else {
                    if (iH != 6 && iH != 7) {
                        throw new IllegalStateException();
                    }
                    zVar.r(1);
                    return;
                }
            }
            i8 = 9;
        }
        zVar.r(i8);
    }

    private int j(p2.z zVar) throws m2 {
        int iH;
        if (this.f13880o != 0) {
            throw m2.a(null, null);
        }
        int i8 = 0;
        do {
            iH = zVar.h(8);
            i8 += iH;
        } while (iH == 255);
        return i8;
    }

    private void k(p2.z zVar, int i8) {
        int iE = zVar.e();
        if ((iE & 7) == 0) {
            this.f13867b.O(iE >> 3);
        } else {
            zVar.i(this.f13867b.d(), 0, i8 * 8);
            this.f13867b.O(0);
        }
        this.f13869d.d(this.f13867b, i8);
        long j8 = this.f13876k;
        if (j8 != -9223372036854775807L) {
            this.f13869d.f(j8, 1, i8, 0, null);
            this.f13876k += this.f13884s;
        }
    }

    private void l(p2.z zVar) throws m2 {
        boolean zG;
        int iH = zVar.h(1);
        int iH2 = iH == 1 ? zVar.h(1) : 0;
        this.f13878m = iH2;
        if (iH2 != 0) {
            throw m2.a(null, null);
        }
        if (iH == 1) {
            a(zVar);
        }
        if (!zVar.g()) {
            throw m2.a(null, null);
        }
        this.f13879n = zVar.h(6);
        int iH3 = zVar.h(4);
        int iH4 = zVar.h(3);
        if (iH3 != 0 || iH4 != 0) {
            throw m2.a(null, null);
        }
        if (iH == 0) {
            int iE = zVar.e();
            int iH5 = h(zVar);
            zVar.p(iE);
            byte[] bArr = new byte[(iH5 + 7) / 8];
            zVar.i(bArr, 0, iH5);
            r1 r1VarE = new r1.b().S(this.f13870e).e0("audio/mp4a-latm").I(this.f13886u).H(this.f13885t).f0(this.f13883r).T(Collections.singletonList(bArr)).V(this.f13866a).E();
            if (!r1VarE.equals(this.f13871f)) {
                this.f13871f = r1VarE;
                this.f13884s = 1024000000 / r1VarE.F;
                this.f13869d.b(r1VarE);
            }
        } else {
            zVar.r(((int) a(zVar)) - h(zVar));
        }
        i(zVar);
        boolean zG2 = zVar.g();
        this.f13881p = zG2;
        this.f13882q = 0L;
        if (zG2) {
            if (iH == 1) {
                this.f13882q = a(zVar);
            } else {
                do {
                    zG = zVar.g();
                    this.f13882q = (this.f13882q << 8) + zVar.h(8);
                } while (zG);
            }
        }
        if (zVar.g()) {
            zVar.r(8);
        }
    }

    private void m(int i8) {
        this.f13867b.K(i8);
        this.f13868c.n(this.f13867b.d());
    }

    @Override // k1.m
    public void b() {
        this.f13872g = 0;
        this.f13876k = -9223372036854775807L;
        this.f13877l = false;
    }

    @Override // k1.m
    public void c(p2.a0 a0Var) throws m2 {
        p2.a.h(this.f13869d);
        while (a0Var.a() > 0) {
            int i8 = this.f13872g;
            if (i8 != 0) {
                if (i8 == 1) {
                    int iC = a0Var.C();
                    if ((iC & 224) == 224) {
                        this.f13875j = iC;
                        this.f13872g = 2;
                    } else if (iC != 86) {
                        this.f13872g = 0;
                    }
                } else if (i8 == 2) {
                    int iC2 = ((this.f13875j & (-225)) << 8) | a0Var.C();
                    this.f13874i = iC2;
                    if (iC2 > this.f13867b.d().length) {
                        m(this.f13874i);
                    }
                    this.f13873h = 0;
                    this.f13872g = 3;
                } else {
                    if (i8 != 3) {
                        throw new IllegalStateException();
                    }
                    int iMin = Math.min(a0Var.a(), this.f13874i - this.f13873h);
                    a0Var.j(this.f13868c.f15940a, this.f13873h, iMin);
                    int i9 = this.f13873h + iMin;
                    this.f13873h = i9;
                    if (i9 == this.f13874i) {
                        this.f13868c.p(0);
                        g(this.f13868c);
                        this.f13872g = 0;
                    }
                }
            } else if (a0Var.C() == 86) {
                this.f13872g = 1;
            }
        }
    }

    @Override // k1.m
    public void d() {
    }

    @Override // k1.m
    public void e(a1.n nVar, i0.d dVar) {
        dVar.a();
        this.f13869d = nVar.d(dVar.c(), 1);
        this.f13870e = dVar.b();
    }

    @Override // k1.m
    public void f(long j8, int i8) {
        if (j8 != -9223372036854775807L) {
            this.f13876k = j8;
        }
    }
}
