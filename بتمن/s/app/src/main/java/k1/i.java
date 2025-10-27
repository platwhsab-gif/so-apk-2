package k1;

import java.util.Arrays;
import java.util.Collections;
import k1.i0;
import p2.m0;
import v0.m2;
import v0.r1;
import x0.a;

/* loaded from: classes.dex */
public final class i implements m {

    /* renamed from: v, reason: collision with root package name */
    private static final byte[] f13681v = {73, 68, 51};

    /* renamed from: a, reason: collision with root package name */
    private final boolean f13682a;

    /* renamed from: b, reason: collision with root package name */
    private final p2.z f13683b;

    /* renamed from: c, reason: collision with root package name */
    private final p2.a0 f13684c;

    /* renamed from: d, reason: collision with root package name */
    private final String f13685d;

    /* renamed from: e, reason: collision with root package name */
    private String f13686e;

    /* renamed from: f, reason: collision with root package name */
    private a1.e0 f13687f;

    /* renamed from: g, reason: collision with root package name */
    private a1.e0 f13688g;

    /* renamed from: h, reason: collision with root package name */
    private int f13689h;

    /* renamed from: i, reason: collision with root package name */
    private int f13690i;

    /* renamed from: j, reason: collision with root package name */
    private int f13691j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f13692k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f13693l;

    /* renamed from: m, reason: collision with root package name */
    private int f13694m;

    /* renamed from: n, reason: collision with root package name */
    private int f13695n;

    /* renamed from: o, reason: collision with root package name */
    private int f13696o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f13697p;

    /* renamed from: q, reason: collision with root package name */
    private long f13698q;

    /* renamed from: r, reason: collision with root package name */
    private int f13699r;

    /* renamed from: s, reason: collision with root package name */
    private long f13700s;

    /* renamed from: t, reason: collision with root package name */
    private a1.e0 f13701t;

    /* renamed from: u, reason: collision with root package name */
    private long f13702u;

    public i(boolean z8) {
        this(z8, null);
    }

    public i(boolean z8, String str) {
        this.f13683b = new p2.z(new byte[7]);
        this.f13684c = new p2.a0(Arrays.copyOf(f13681v, 10));
        s();
        this.f13694m = -1;
        this.f13695n = -1;
        this.f13698q = -9223372036854775807L;
        this.f13700s = -9223372036854775807L;
        this.f13682a = z8;
        this.f13685d = str;
    }

    private void a() {
        p2.a.e(this.f13687f);
        m0.j(this.f13701t);
        m0.j(this.f13688g);
    }

    private void g(p2.a0 a0Var) {
        if (a0Var.a() == 0) {
            return;
        }
        this.f13683b.f15940a[0] = a0Var.d()[a0Var.e()];
        this.f13683b.p(2);
        int iH = this.f13683b.h(4);
        int i8 = this.f13695n;
        if (i8 != -1 && iH != i8) {
            q();
            return;
        }
        if (!this.f13693l) {
            this.f13693l = true;
            this.f13694m = this.f13696o;
            this.f13695n = iH;
        }
        t();
    }

    private boolean h(p2.a0 a0Var, int i8) {
        a0Var.O(i8 + 1);
        if (!w(a0Var, this.f13683b.f15940a, 1)) {
            return false;
        }
        this.f13683b.p(4);
        int iH = this.f13683b.h(1);
        int i9 = this.f13694m;
        if (i9 != -1 && iH != i9) {
            return false;
        }
        if (this.f13695n != -1) {
            if (!w(a0Var, this.f13683b.f15940a, 1)) {
                return true;
            }
            this.f13683b.p(2);
            if (this.f13683b.h(4) != this.f13695n) {
                return false;
            }
            a0Var.O(i8 + 2);
        }
        if (!w(a0Var, this.f13683b.f15940a, 4)) {
            return true;
        }
        this.f13683b.p(14);
        int iH2 = this.f13683b.h(13);
        if (iH2 < 7) {
            return false;
        }
        byte[] bArrD = a0Var.d();
        int iF = a0Var.f();
        int i10 = i8 + iH2;
        if (i10 >= iF) {
            return true;
        }
        if (bArrD[i10] == -1) {
            int i11 = i10 + 1;
            if (i11 == iF) {
                return true;
            }
            return l((byte) -1, bArrD[i11]) && ((bArrD[i11] & 8) >> 3) == iH;
        }
        if (bArrD[i10] != 73) {
            return false;
        }
        int i12 = i10 + 1;
        if (i12 == iF) {
            return true;
        }
        if (bArrD[i12] != 68) {
            return false;
        }
        int i13 = i10 + 2;
        return i13 == iF || bArrD[i13] == 51;
    }

    private boolean i(p2.a0 a0Var, byte[] bArr, int i8) {
        int iMin = Math.min(a0Var.a(), i8 - this.f13690i);
        a0Var.j(bArr, this.f13690i, iMin);
        int i9 = this.f13690i + iMin;
        this.f13690i = i9;
        return i9 == i8;
    }

    private void j(p2.a0 a0Var) {
        int i8;
        byte[] bArrD = a0Var.d();
        int iE = a0Var.e();
        int iF = a0Var.f();
        while (iE < iF) {
            int i9 = iE + 1;
            int i10 = bArrD[iE] & 255;
            if (this.f13691j == 512 && l((byte) -1, (byte) i10) && (this.f13693l || h(a0Var, i9 - 2))) {
                this.f13696o = (i10 & 8) >> 3;
                this.f13692k = (i10 & 1) == 0;
                if (this.f13693l) {
                    t();
                } else {
                    r();
                }
                a0Var.O(i9);
                return;
            }
            int i11 = this.f13691j;
            int i12 = i10 | i11;
            if (i12 != 329) {
                if (i12 == 511) {
                    this.f13691j = 512;
                } else if (i12 == 836) {
                    i8 = 1024;
                } else if (i12 == 1075) {
                    u();
                    a0Var.O(i9);
                    return;
                } else if (i11 != 256) {
                    this.f13691j = 256;
                    i9--;
                }
                iE = i9;
            } else {
                i8 = 768;
            }
            this.f13691j = i8;
            iE = i9;
        }
        a0Var.O(iE);
    }

    private boolean l(byte b8, byte b9) {
        return m(((b8 & 255) << 8) | (b9 & 255));
    }

    public static boolean m(int i8) {
        return (i8 & 65526) == 65520;
    }

    private void n() throws m2 {
        this.f13683b.p(0);
        if (this.f13697p) {
            this.f13683b.r(10);
        } else {
            int iH = this.f13683b.h(2) + 1;
            if (iH != 2) {
                p2.r.i("AdtsReader", "Detected audio object type: " + iH + ", but assuming AAC LC.");
                iH = 2;
            }
            this.f13683b.r(5);
            byte[] bArrB = x0.a.b(iH, this.f13695n, this.f13683b.h(3));
            a.b bVarF = x0.a.f(bArrB);
            r1 r1VarE = new r1.b().S(this.f13686e).e0("audio/mp4a-latm").I(bVarF.f18405c).H(bVarF.f18404b).f0(bVarF.f18403a).T(Collections.singletonList(bArrB)).V(this.f13685d).E();
            this.f13698q = 1024000000 / r1VarE.F;
            this.f13687f.b(r1VarE);
            this.f13697p = true;
        }
        this.f13683b.r(4);
        int iH2 = (this.f13683b.h(13) - 2) - 5;
        if (this.f13692k) {
            iH2 -= 2;
        }
        v(this.f13687f, this.f13698q, 0, iH2);
    }

    private void o() {
        this.f13688g.d(this.f13684c, 10);
        this.f13684c.O(6);
        v(this.f13688g, 0L, 10, this.f13684c.B() + 10);
    }

    private void p(p2.a0 a0Var) {
        int iMin = Math.min(a0Var.a(), this.f13699r - this.f13690i);
        this.f13701t.d(a0Var, iMin);
        int i8 = this.f13690i + iMin;
        this.f13690i = i8;
        int i9 = this.f13699r;
        if (i8 == i9) {
            long j8 = this.f13700s;
            if (j8 != -9223372036854775807L) {
                this.f13701t.f(j8, 1, i9, 0, null);
                this.f13700s += this.f13702u;
            }
            s();
        }
    }

    private void q() {
        this.f13693l = false;
        s();
    }

    private void r() {
        this.f13689h = 1;
        this.f13690i = 0;
    }

    private void s() {
        this.f13689h = 0;
        this.f13690i = 0;
        this.f13691j = 256;
    }

    private void t() {
        this.f13689h = 3;
        this.f13690i = 0;
    }

    private void u() {
        this.f13689h = 2;
        this.f13690i = f13681v.length;
        this.f13699r = 0;
        this.f13684c.O(0);
    }

    private void v(a1.e0 e0Var, long j8, int i8, int i9) {
        this.f13689h = 4;
        this.f13690i = i8;
        this.f13701t = e0Var;
        this.f13702u = j8;
        this.f13699r = i9;
    }

    private boolean w(p2.a0 a0Var, byte[] bArr, int i8) {
        if (a0Var.a() < i8) {
            return false;
        }
        a0Var.j(bArr, 0, i8);
        return true;
    }

    @Override // k1.m
    public void b() {
        this.f13700s = -9223372036854775807L;
        q();
    }

    @Override // k1.m
    public void c(p2.a0 a0Var) throws m2 {
        a();
        while (a0Var.a() > 0) {
            int i8 = this.f13689h;
            if (i8 == 0) {
                j(a0Var);
            } else if (i8 == 1) {
                g(a0Var);
            } else if (i8 != 2) {
                if (i8 == 3) {
                    if (i(a0Var, this.f13683b.f15940a, this.f13692k ? 7 : 5)) {
                        n();
                    }
                } else {
                    if (i8 != 4) {
                        throw new IllegalStateException();
                    }
                    p(a0Var);
                }
            } else if (i(a0Var, this.f13684c.d(), 10)) {
                o();
            }
        }
    }

    @Override // k1.m
    public void d() {
    }

    @Override // k1.m
    public void e(a1.n nVar, i0.d dVar) {
        dVar.a();
        this.f13686e = dVar.b();
        a1.e0 e0VarD = nVar.d(dVar.c(), 1);
        this.f13687f = e0VarD;
        this.f13701t = e0VarD;
        if (!this.f13682a) {
            this.f13688g = new a1.k();
            return;
        }
        dVar.a();
        a1.e0 e0VarD2 = nVar.d(dVar.c(), 5);
        this.f13688g = e0VarD2;
        e0VarD2.b(new r1.b().S(dVar.b()).e0("application/id3").E());
    }

    @Override // k1.m
    public void f(long j8, int i8) {
        if (j8 != -9223372036854775807L) {
            this.f13700s = j8;
        }
    }

    public long k() {
        return this.f13698q;
    }
}
