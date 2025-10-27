package k1;

import k1.i0;
import v0.r1;
import x0.c;

/* loaded from: classes.dex */
public final class f implements m {

    /* renamed from: a, reason: collision with root package name */
    private final p2.z f13617a;

    /* renamed from: b, reason: collision with root package name */
    private final p2.a0 f13618b;

    /* renamed from: c, reason: collision with root package name */
    private final String f13619c;

    /* renamed from: d, reason: collision with root package name */
    private String f13620d;

    /* renamed from: e, reason: collision with root package name */
    private a1.e0 f13621e;

    /* renamed from: f, reason: collision with root package name */
    private int f13622f;

    /* renamed from: g, reason: collision with root package name */
    private int f13623g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f13624h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f13625i;

    /* renamed from: j, reason: collision with root package name */
    private long f13626j;

    /* renamed from: k, reason: collision with root package name */
    private r1 f13627k;

    /* renamed from: l, reason: collision with root package name */
    private int f13628l;

    /* renamed from: m, reason: collision with root package name */
    private long f13629m;

    public f() {
        this(null);
    }

    public f(String str) {
        p2.z zVar = new p2.z(new byte[16]);
        this.f13617a = zVar;
        this.f13618b = new p2.a0(zVar.f15940a);
        this.f13622f = 0;
        this.f13623g = 0;
        this.f13624h = false;
        this.f13625i = false;
        this.f13629m = -9223372036854775807L;
        this.f13619c = str;
    }

    private boolean a(p2.a0 a0Var, byte[] bArr, int i8) {
        int iMin = Math.min(a0Var.a(), i8 - this.f13623g);
        a0Var.j(bArr, this.f13623g, iMin);
        int i9 = this.f13623g + iMin;
        this.f13623g = i9;
        return i9 == i8;
    }

    private void g() {
        this.f13617a.p(0);
        c.b bVarD = x0.c.d(this.f13617a);
        r1 r1Var = this.f13627k;
        if (r1Var == null || bVarD.f18436c != r1Var.E || bVarD.f18435b != r1Var.F || !"audio/ac4".equals(r1Var.f17538r)) {
            r1 r1VarE = new r1.b().S(this.f13620d).e0("audio/ac4").H(bVarD.f18436c).f0(bVarD.f18435b).V(this.f13619c).E();
            this.f13627k = r1VarE;
            this.f13621e.b(r1VarE);
        }
        this.f13628l = bVarD.f18437d;
        this.f13626j = (bVarD.f18438e * 1000000) / this.f13627k.F;
    }

    private boolean h(p2.a0 a0Var) {
        int iC;
        while (true) {
            if (a0Var.a() <= 0) {
                return false;
            }
            if (this.f13624h) {
                iC = a0Var.C();
                this.f13624h = iC == 172;
                if (iC == 64 || iC == 65) {
                    break;
                }
            } else {
                this.f13624h = a0Var.C() == 172;
            }
        }
        this.f13625i = iC == 65;
        return true;
    }

    @Override // k1.m
    public void b() {
        this.f13622f = 0;
        this.f13623g = 0;
        this.f13624h = false;
        this.f13625i = false;
        this.f13629m = -9223372036854775807L;
    }

    @Override // k1.m
    public void c(p2.a0 a0Var) {
        p2.a.h(this.f13621e);
        while (a0Var.a() > 0) {
            int i8 = this.f13622f;
            if (i8 != 0) {
                if (i8 != 1) {
                    if (i8 == 2) {
                        int iMin = Math.min(a0Var.a(), this.f13628l - this.f13623g);
                        this.f13621e.d(a0Var, iMin);
                        int i9 = this.f13623g + iMin;
                        this.f13623g = i9;
                        int i10 = this.f13628l;
                        if (i9 == i10) {
                            long j8 = this.f13629m;
                            if (j8 != -9223372036854775807L) {
                                this.f13621e.f(j8, 1, i10, 0, null);
                                this.f13629m += this.f13626j;
                            }
                            this.f13622f = 0;
                        }
                    }
                } else if (a(a0Var, this.f13618b.d(), 16)) {
                    g();
                    this.f13618b.O(0);
                    this.f13621e.d(this.f13618b, 16);
                    this.f13622f = 2;
                }
            } else if (h(a0Var)) {
                this.f13622f = 1;
                this.f13618b.d()[0] = -84;
                this.f13618b.d()[1] = (byte) (this.f13625i ? 65 : 64);
                this.f13623g = 2;
            }
        }
    }

    @Override // k1.m
    public void d() {
    }

    @Override // k1.m
    public void e(a1.n nVar, i0.d dVar) {
        dVar.a();
        this.f13620d = dVar.b();
        this.f13621e = nVar.d(dVar.c(), 1);
    }

    @Override // k1.m
    public void f(long j8, int i8) {
        if (j8 != -9223372036854775807L) {
            this.f13629m = j8;
        }
    }
}
