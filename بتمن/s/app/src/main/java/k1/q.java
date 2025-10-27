package k1;

import java.util.Collections;
import k1.i0;
import p2.m0;
import v0.r1;

/* loaded from: classes.dex */
public final class q implements m {

    /* renamed from: a, reason: collision with root package name */
    private final d0 f13833a;

    /* renamed from: b, reason: collision with root package name */
    private String f13834b;

    /* renamed from: c, reason: collision with root package name */
    private a1.e0 f13835c;

    /* renamed from: d, reason: collision with root package name */
    private a f13836d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f13837e;

    /* renamed from: l, reason: collision with root package name */
    private long f13844l;

    /* renamed from: f, reason: collision with root package name */
    private final boolean[] f13838f = new boolean[3];

    /* renamed from: g, reason: collision with root package name */
    private final u f13839g = new u(32, 128);

    /* renamed from: h, reason: collision with root package name */
    private final u f13840h = new u(33, 128);

    /* renamed from: i, reason: collision with root package name */
    private final u f13841i = new u(34, 128);

    /* renamed from: j, reason: collision with root package name */
    private final u f13842j = new u(39, 128);

    /* renamed from: k, reason: collision with root package name */
    private final u f13843k = new u(40, 128);

    /* renamed from: m, reason: collision with root package name */
    private long f13845m = -9223372036854775807L;

    /* renamed from: n, reason: collision with root package name */
    private final p2.a0 f13846n = new p2.a0();

    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final a1.e0 f13847a;

        /* renamed from: b, reason: collision with root package name */
        private long f13848b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f13849c;

        /* renamed from: d, reason: collision with root package name */
        private int f13850d;

        /* renamed from: e, reason: collision with root package name */
        private long f13851e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f13852f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f13853g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f13854h;

        /* renamed from: i, reason: collision with root package name */
        private boolean f13855i;

        /* renamed from: j, reason: collision with root package name */
        private boolean f13856j;

        /* renamed from: k, reason: collision with root package name */
        private long f13857k;

        /* renamed from: l, reason: collision with root package name */
        private long f13858l;

        /* renamed from: m, reason: collision with root package name */
        private boolean f13859m;

        public a(a1.e0 e0Var) {
            this.f13847a = e0Var;
        }

        private static boolean b(int i8) {
            return (32 <= i8 && i8 <= 35) || i8 == 39;
        }

        private static boolean c(int i8) {
            return i8 < 32 || i8 == 40;
        }

        private void d(int i8) {
            long j8 = this.f13858l;
            if (j8 == -9223372036854775807L) {
                return;
            }
            boolean z8 = this.f13859m;
            this.f13847a.f(j8, z8 ? 1 : 0, (int) (this.f13848b - this.f13857k), i8, null);
        }

        public void a(long j8, int i8, boolean z8) {
            if (this.f13856j && this.f13853g) {
                this.f13859m = this.f13849c;
                this.f13856j = false;
            } else if (this.f13854h || this.f13853g) {
                if (z8 && this.f13855i) {
                    d(i8 + ((int) (j8 - this.f13848b)));
                }
                this.f13857k = this.f13848b;
                this.f13858l = this.f13851e;
                this.f13859m = this.f13849c;
                this.f13855i = true;
            }
        }

        public void e(byte[] bArr, int i8, int i9) {
            if (this.f13852f) {
                int i10 = this.f13850d;
                int i11 = (i8 + 2) - i10;
                if (i11 >= i9) {
                    this.f13850d = i10 + (i9 - i8);
                } else {
                    this.f13853g = (bArr[i11] & 128) != 0;
                    this.f13852f = false;
                }
            }
        }

        public void f() {
            this.f13852f = false;
            this.f13853g = false;
            this.f13854h = false;
            this.f13855i = false;
            this.f13856j = false;
        }

        public void g(long j8, int i8, int i9, long j9, boolean z8) {
            this.f13853g = false;
            this.f13854h = false;
            this.f13851e = j9;
            this.f13850d = 0;
            this.f13848b = j8;
            if (!c(i9)) {
                if (this.f13855i && !this.f13856j) {
                    if (z8) {
                        d(i8);
                    }
                    this.f13855i = false;
                }
                if (b(i9)) {
                    this.f13854h = !this.f13856j;
                    this.f13856j = true;
                }
            }
            boolean z9 = i9 >= 16 && i9 <= 21;
            this.f13849c = z9;
            this.f13852f = z9 || i9 <= 9;
        }
    }

    public q(d0 d0Var) {
        this.f13833a = d0Var;
    }

    private void a() {
        p2.a.h(this.f13835c);
        m0.j(this.f13836d);
    }

    private void g(long j8, int i8, int i9, long j9) {
        this.f13836d.a(j8, i8, this.f13837e);
        if (!this.f13837e) {
            this.f13839g.b(i9);
            this.f13840h.b(i9);
            this.f13841i.b(i9);
            if (this.f13839g.c() && this.f13840h.c() && this.f13841i.c()) {
                this.f13835c.b(i(this.f13834b, this.f13839g, this.f13840h, this.f13841i));
                this.f13837e = true;
            }
        }
        if (this.f13842j.b(i9)) {
            u uVar = this.f13842j;
            this.f13846n.M(this.f13842j.f13902d, p2.w.q(uVar.f13902d, uVar.f13903e));
            this.f13846n.P(5);
            this.f13833a.a(j9, this.f13846n);
        }
        if (this.f13843k.b(i9)) {
            u uVar2 = this.f13843k;
            this.f13846n.M(this.f13843k.f13902d, p2.w.q(uVar2.f13902d, uVar2.f13903e));
            this.f13846n.P(5);
            this.f13833a.a(j9, this.f13846n);
        }
    }

    private void h(byte[] bArr, int i8, int i9) {
        this.f13836d.e(bArr, i8, i9);
        if (!this.f13837e) {
            this.f13839g.a(bArr, i8, i9);
            this.f13840h.a(bArr, i8, i9);
            this.f13841i.a(bArr, i8, i9);
        }
        this.f13842j.a(bArr, i8, i9);
        this.f13843k.a(bArr, i8, i9);
    }

    private static r1 i(String str, u uVar, u uVar2, u uVar3) {
        int i8 = uVar.f13903e;
        byte[] bArr = new byte[uVar2.f13903e + i8 + uVar3.f13903e];
        System.arraycopy(uVar.f13902d, 0, bArr, 0, i8);
        System.arraycopy(uVar2.f13902d, 0, bArr, uVar.f13903e, uVar2.f13903e);
        System.arraycopy(uVar3.f13902d, 0, bArr, uVar.f13903e + uVar2.f13903e, uVar3.f13903e);
        p2.b0 b0Var = new p2.b0(uVar2.f13902d, 0, uVar2.f13903e);
        b0Var.l(44);
        int iE = b0Var.e(3);
        b0Var.k();
        int iE2 = b0Var.e(2);
        boolean zD = b0Var.d();
        int iE3 = b0Var.e(5);
        int i9 = 0;
        for (int i10 = 0; i10 < 32; i10++) {
            if (b0Var.d()) {
                i9 |= 1 << i10;
            }
        }
        int[] iArr = new int[6];
        for (int i11 = 0; i11 < 6; i11++) {
            iArr[i11] = b0Var.e(8);
        }
        int iE4 = b0Var.e(8);
        int i12 = 0;
        for (int i13 = 0; i13 < iE; i13++) {
            if (b0Var.d()) {
                i12 += 89;
            }
            if (b0Var.d()) {
                i12 += 8;
            }
        }
        b0Var.l(i12);
        if (iE > 0) {
            b0Var.l((8 - iE) * 2);
        }
        b0Var.h();
        int iH = b0Var.h();
        if (iH == 3) {
            b0Var.k();
        }
        int iH2 = b0Var.h();
        int iH3 = b0Var.h();
        if (b0Var.d()) {
            int iH4 = b0Var.h();
            int iH5 = b0Var.h();
            int iH6 = b0Var.h();
            int iH7 = b0Var.h();
            iH2 -= ((iH == 1 || iH == 2) ? 2 : 1) * (iH4 + iH5);
            iH3 -= (iH == 1 ? 2 : 1) * (iH6 + iH7);
        }
        b0Var.h();
        b0Var.h();
        int iH8 = b0Var.h();
        int i14 = b0Var.d() ? 0 : iE;
        while (true) {
            b0Var.h();
            b0Var.h();
            b0Var.h();
            if (i14 > iE) {
                break;
            }
            i14++;
        }
        b0Var.h();
        b0Var.h();
        b0Var.h();
        if (b0Var.d() && b0Var.d()) {
            j(b0Var);
        }
        b0Var.l(2);
        if (b0Var.d()) {
            b0Var.l(8);
            b0Var.h();
            b0Var.h();
            b0Var.k();
        }
        k(b0Var);
        if (b0Var.d()) {
            for (int i15 = 0; i15 < b0Var.h(); i15++) {
                b0Var.l(iH8 + 4 + 1);
            }
        }
        b0Var.l(2);
        float f8 = 1.0f;
        if (b0Var.d()) {
            if (b0Var.d()) {
                int iE5 = b0Var.e(8);
                if (iE5 == 255) {
                    int iE6 = b0Var.e(16);
                    int iE7 = b0Var.e(16);
                    if (iE6 != 0 && iE7 != 0) {
                        f8 = iE6 / iE7;
                    }
                } else {
                    float[] fArr = p2.w.f15901b;
                    if (iE5 < fArr.length) {
                        f8 = fArr[iE5];
                    } else {
                        p2.r.i("H265Reader", "Unexpected aspect_ratio_idc value: " + iE5);
                    }
                }
            }
            if (b0Var.d()) {
                b0Var.k();
            }
            if (b0Var.d()) {
                b0Var.l(4);
                if (b0Var.d()) {
                    b0Var.l(24);
                }
            }
            if (b0Var.d()) {
                b0Var.h();
                b0Var.h();
            }
            b0Var.k();
            if (b0Var.d()) {
                iH3 *= 2;
            }
        }
        return new r1.b().S(str).e0("video/hevc").I(p2.e.c(iE2, zD, iE3, i9, iArr, iE4)).j0(iH2).Q(iH3).a0(f8).T(Collections.singletonList(bArr)).E();
    }

    private static void j(p2.b0 b0Var) {
        for (int i8 = 0; i8 < 4; i8++) {
            int i9 = 0;
            while (i9 < 6) {
                int i10 = 1;
                if (b0Var.d()) {
                    int iMin = Math.min(64, 1 << ((i8 << 1) + 4));
                    if (i8 > 1) {
                        b0Var.g();
                    }
                    for (int i11 = 0; i11 < iMin; i11++) {
                        b0Var.g();
                    }
                } else {
                    b0Var.h();
                }
                if (i8 == 3) {
                    i10 = 3;
                }
                i9 += i10;
            }
        }
    }

    private static void k(p2.b0 b0Var) {
        int iH = b0Var.h();
        boolean zD = false;
        int i8 = 0;
        for (int i9 = 0; i9 < iH; i9++) {
            if (i9 != 0) {
                zD = b0Var.d();
            }
            if (zD) {
                b0Var.k();
                b0Var.h();
                for (int i10 = 0; i10 <= i8; i10++) {
                    if (b0Var.d()) {
                        b0Var.k();
                    }
                }
            } else {
                int iH2 = b0Var.h();
                int iH3 = b0Var.h();
                int i11 = iH2 + iH3;
                for (int i12 = 0; i12 < iH2; i12++) {
                    b0Var.h();
                    b0Var.k();
                }
                for (int i13 = 0; i13 < iH3; i13++) {
                    b0Var.h();
                    b0Var.k();
                }
                i8 = i11;
            }
        }
    }

    private void l(long j8, int i8, int i9, long j9) {
        this.f13836d.g(j8, i8, i9, j9, this.f13837e);
        if (!this.f13837e) {
            this.f13839g.e(i9);
            this.f13840h.e(i9);
            this.f13841i.e(i9);
        }
        this.f13842j.e(i9);
        this.f13843k.e(i9);
    }

    @Override // k1.m
    public void b() {
        this.f13844l = 0L;
        this.f13845m = -9223372036854775807L;
        p2.w.a(this.f13838f);
        this.f13839g.d();
        this.f13840h.d();
        this.f13841i.d();
        this.f13842j.d();
        this.f13843k.d();
        a aVar = this.f13836d;
        if (aVar != null) {
            aVar.f();
        }
    }

    @Override // k1.m
    public void c(p2.a0 a0Var) {
        a();
        while (a0Var.a() > 0) {
            int iE = a0Var.e();
            int iF = a0Var.f();
            byte[] bArrD = a0Var.d();
            this.f13844l += a0Var.a();
            this.f13835c.d(a0Var, a0Var.a());
            while (iE < iF) {
                int iC = p2.w.c(bArrD, iE, iF, this.f13838f);
                if (iC == iF) {
                    h(bArrD, iE, iF);
                    return;
                }
                int iE2 = p2.w.e(bArrD, iC);
                int i8 = iC - iE;
                if (i8 > 0) {
                    h(bArrD, iE, iC);
                }
                int i9 = iF - iC;
                long j8 = this.f13844l - i9;
                g(j8, i9, i8 < 0 ? -i8 : 0, this.f13845m);
                l(j8, i9, iE2, this.f13845m);
                iE = iC + 3;
            }
        }
    }

    @Override // k1.m
    public void d() {
    }

    @Override // k1.m
    public void e(a1.n nVar, i0.d dVar) {
        dVar.a();
        this.f13834b = dVar.b();
        a1.e0 e0VarD = nVar.d(dVar.c(), 2);
        this.f13835c = e0VarD;
        this.f13836d = new a(e0VarD);
        this.f13833a.b(nVar, dVar);
    }

    @Override // k1.m
    public void f(long j8, int i8) {
        if (j8 != -9223372036854775807L) {
            this.f13845m = j8;
        }
    }
}
