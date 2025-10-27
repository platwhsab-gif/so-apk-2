package k1;

import k1.i0;
import v0.r1;

/* loaded from: classes.dex */
public final class k implements m {

    /* renamed from: b, reason: collision with root package name */
    private final String f13718b;

    /* renamed from: c, reason: collision with root package name */
    private String f13719c;

    /* renamed from: d, reason: collision with root package name */
    private a1.e0 f13720d;

    /* renamed from: f, reason: collision with root package name */
    private int f13722f;

    /* renamed from: g, reason: collision with root package name */
    private int f13723g;

    /* renamed from: h, reason: collision with root package name */
    private long f13724h;

    /* renamed from: i, reason: collision with root package name */
    private r1 f13725i;

    /* renamed from: j, reason: collision with root package name */
    private int f13726j;

    /* renamed from: a, reason: collision with root package name */
    private final p2.a0 f13717a = new p2.a0(new byte[18]);

    /* renamed from: e, reason: collision with root package name */
    private int f13721e = 0;

    /* renamed from: k, reason: collision with root package name */
    private long f13727k = -9223372036854775807L;

    public k(String str) {
        this.f13718b = str;
    }

    private boolean a(p2.a0 a0Var, byte[] bArr, int i8) {
        int iMin = Math.min(a0Var.a(), i8 - this.f13722f);
        a0Var.j(bArr, this.f13722f, iMin);
        int i9 = this.f13722f + iMin;
        this.f13722f = i9;
        return i9 == i8;
    }

    private void g() {
        byte[] bArrD = this.f13717a.d();
        if (this.f13725i == null) {
            r1 r1VarG = x0.b0.g(bArrD, this.f13719c, this.f13718b, null);
            this.f13725i = r1VarG;
            this.f13720d.b(r1VarG);
        }
        this.f13726j = x0.b0.a(bArrD);
        this.f13724h = (int) ((x0.b0.f(bArrD) * 1000000) / this.f13725i.F);
    }

    private boolean h(p2.a0 a0Var) {
        while (a0Var.a() > 0) {
            int i8 = this.f13723g << 8;
            this.f13723g = i8;
            int iC = i8 | a0Var.C();
            this.f13723g = iC;
            if (x0.b0.d(iC)) {
                byte[] bArrD = this.f13717a.d();
                int i9 = this.f13723g;
                bArrD[0] = (byte) ((i9 >> 24) & 255);
                bArrD[1] = (byte) ((i9 >> 16) & 255);
                bArrD[2] = (byte) ((i9 >> 8) & 255);
                bArrD[3] = (byte) (i9 & 255);
                this.f13722f = 4;
                this.f13723g = 0;
                return true;
            }
        }
        return false;
    }

    @Override // k1.m
    public void b() {
        this.f13721e = 0;
        this.f13722f = 0;
        this.f13723g = 0;
        this.f13727k = -9223372036854775807L;
    }

    @Override // k1.m
    public void c(p2.a0 a0Var) {
        p2.a.h(this.f13720d);
        while (a0Var.a() > 0) {
            int i8 = this.f13721e;
            if (i8 != 0) {
                if (i8 != 1) {
                    if (i8 != 2) {
                        throw new IllegalStateException();
                    }
                    int iMin = Math.min(a0Var.a(), this.f13726j - this.f13722f);
                    this.f13720d.d(a0Var, iMin);
                    int i9 = this.f13722f + iMin;
                    this.f13722f = i9;
                    int i10 = this.f13726j;
                    if (i9 == i10) {
                        long j8 = this.f13727k;
                        if (j8 != -9223372036854775807L) {
                            this.f13720d.f(j8, 1, i10, 0, null);
                            this.f13727k += this.f13724h;
                        }
                        this.f13721e = 0;
                    }
                } else if (a(a0Var, this.f13717a.d(), 18)) {
                    g();
                    this.f13717a.O(0);
                    this.f13720d.d(this.f13717a, 18);
                    this.f13721e = 2;
                }
            } else if (h(a0Var)) {
                this.f13721e = 1;
            }
        }
    }

    @Override // k1.m
    public void d() {
    }

    @Override // k1.m
    public void e(a1.n nVar, i0.d dVar) {
        dVar.a();
        this.f13719c = dVar.b();
        this.f13720d = nVar.d(dVar.c(), 1);
    }

    @Override // k1.m
    public void f(long j8, int i8) {
        if (j8 != -9223372036854775807L) {
            this.f13727k = j8;
        }
    }
}
