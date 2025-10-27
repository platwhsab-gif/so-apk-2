package k1;

import java.util.Arrays;
import k1.i0;
import p2.m0;

/* loaded from: classes.dex */
public final class o implements m {

    /* renamed from: l, reason: collision with root package name */
    private static final float[] f13758l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};

    /* renamed from: a, reason: collision with root package name */
    private final k0 f13759a;

    /* renamed from: b, reason: collision with root package name */
    private final p2.a0 f13760b;

    /* renamed from: e, reason: collision with root package name */
    private final u f13763e;

    /* renamed from: f, reason: collision with root package name */
    private b f13764f;

    /* renamed from: g, reason: collision with root package name */
    private long f13765g;

    /* renamed from: h, reason: collision with root package name */
    private String f13766h;

    /* renamed from: i, reason: collision with root package name */
    private a1.e0 f13767i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f13768j;

    /* renamed from: c, reason: collision with root package name */
    private final boolean[] f13761c = new boolean[4];

    /* renamed from: d, reason: collision with root package name */
    private final a f13762d = new a(128);

    /* renamed from: k, reason: collision with root package name */
    private long f13769k = -9223372036854775807L;

    private static final class a {

        /* renamed from: f, reason: collision with root package name */
        private static final byte[] f13770f = {0, 0, 1};

        /* renamed from: a, reason: collision with root package name */
        private boolean f13771a;

        /* renamed from: b, reason: collision with root package name */
        private int f13772b;

        /* renamed from: c, reason: collision with root package name */
        public int f13773c;

        /* renamed from: d, reason: collision with root package name */
        public int f13774d;

        /* renamed from: e, reason: collision with root package name */
        public byte[] f13775e;

        public a(int i8) {
            this.f13775e = new byte[i8];
        }

        public void a(byte[] bArr, int i8, int i9) {
            if (this.f13771a) {
                int i10 = i9 - i8;
                byte[] bArr2 = this.f13775e;
                int length = bArr2.length;
                int i11 = this.f13773c;
                if (length < i11 + i10) {
                    this.f13775e = Arrays.copyOf(bArr2, (i11 + i10) * 2);
                }
                System.arraycopy(bArr, i8, this.f13775e, this.f13773c, i10);
                this.f13773c += i10;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x0041  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean b(int r9, int r10) {
            /*
                r8 = this;
                int r0 = r8.f13772b
                r1 = 0
                r2 = 1
                if (r0 == 0) goto L4b
                r3 = 181(0xb5, float:2.54E-43)
                r4 = 2
                java.lang.String r5 = "Unexpected start code value"
                java.lang.String r6 = "H263Reader"
                if (r0 == r2) goto L3f
                r7 = 3
                if (r0 == r4) goto L37
                r4 = 4
                if (r0 == r7) goto L2b
                if (r0 != r4) goto L25
                r0 = 179(0xb3, float:2.51E-43)
                if (r9 == r0) goto L1d
                if (r9 != r3) goto L53
            L1d:
                int r9 = r8.f13773c
                int r9 = r9 - r10
                r8.f13773c = r9
                r8.f13771a = r1
                return r2
            L25:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                r9.<init>()
                throw r9
            L2b:
                r9 = r9 & 240(0xf0, float:3.36E-43)
                r10 = 32
                if (r9 == r10) goto L32
                goto L41
            L32:
                int r9 = r8.f13773c
                r8.f13774d = r9
                goto L48
            L37:
                r10 = 31
                if (r9 <= r10) goto L3c
                goto L41
            L3c:
                r8.f13772b = r7
                goto L53
            L3f:
                if (r9 == r3) goto L48
            L41:
                p2.r.i(r6, r5)
                r8.c()
                goto L53
            L48:
                r8.f13772b = r4
                goto L53
            L4b:
                r10 = 176(0xb0, float:2.47E-43)
                if (r9 != r10) goto L53
                r8.f13772b = r2
                r8.f13771a = r2
            L53:
                byte[] r9 = k1.o.a.f13770f
                int r10 = r9.length
                r8.a(r9, r1, r10)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: k1.o.a.b(int, int):boolean");
        }

        public void c() {
            this.f13771a = false;
            this.f13773c = 0;
            this.f13772b = 0;
        }
    }

    private static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final a1.e0 f13776a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f13777b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f13778c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f13779d;

        /* renamed from: e, reason: collision with root package name */
        private int f13780e;

        /* renamed from: f, reason: collision with root package name */
        private int f13781f;

        /* renamed from: g, reason: collision with root package name */
        private long f13782g;

        /* renamed from: h, reason: collision with root package name */
        private long f13783h;

        public b(a1.e0 e0Var) {
            this.f13776a = e0Var;
        }

        public void a(byte[] bArr, int i8, int i9) {
            if (this.f13778c) {
                int i10 = this.f13781f;
                int i11 = (i8 + 1) - i10;
                if (i11 >= i9) {
                    this.f13781f = i10 + (i9 - i8);
                } else {
                    this.f13779d = ((bArr[i11] & 192) >> 6) == 0;
                    this.f13778c = false;
                }
            }
        }

        public void b(long j8, int i8, boolean z8) {
            if (this.f13780e == 182 && z8 && this.f13777b) {
                long j9 = this.f13783h;
                if (j9 != -9223372036854775807L) {
                    this.f13776a.f(j9, this.f13779d ? 1 : 0, (int) (j8 - this.f13782g), i8, null);
                }
            }
            if (this.f13780e != 179) {
                this.f13782g = j8;
            }
        }

        public void c(int i8, long j8) {
            this.f13780e = i8;
            this.f13779d = false;
            this.f13777b = i8 == 182 || i8 == 179;
            this.f13778c = i8 == 182;
            this.f13781f = 0;
            this.f13783h = j8;
        }

        public void d() {
            this.f13777b = false;
            this.f13778c = false;
            this.f13779d = false;
            this.f13780e = -1;
        }
    }

    o(k0 k0Var) {
        p2.a0 a0Var;
        this.f13759a = k0Var;
        if (k0Var != null) {
            this.f13763e = new u(178, 128);
            a0Var = new p2.a0();
        } else {
            a0Var = null;
            this.f13763e = null;
        }
        this.f13760b = a0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static v0.r1 a(k1.o.a r8, int r9, java.lang.String r10) {
        /*
            byte[] r0 = r8.f13775e
            int r8 = r8.f13773c
            byte[] r8 = java.util.Arrays.copyOf(r0, r8)
            p2.z r0 = new p2.z
            r0.<init>(r8)
            r0.s(r9)
            r9 = 4
            r0.s(r9)
            r0.q()
            r1 = 8
            r0.r(r1)
            boolean r2 = r0.g()
            r3 = 3
            if (r2 == 0) goto L29
            r0.r(r9)
            r0.r(r3)
        L29:
            int r9 = r0.h(r9)
            r2 = 1065353216(0x3f800000, float:1.0)
            java.lang.String r4 = "Invalid aspect ratio"
            java.lang.String r5 = "H263Reader"
            r6 = 15
            if (r9 != r6) goto L47
            int r9 = r0.h(r1)
            int r1 = r0.h(r1)
            if (r1 != 0) goto L42
            goto L4f
        L42:
            float r9 = (float) r9
            float r1 = (float) r1
            float r9 = r9 / r1
            r2 = r9
            goto L52
        L47:
            float[] r1 = k1.o.f13758l
            int r7 = r1.length
            if (r9 >= r7) goto L4f
            r2 = r1[r9]
            goto L52
        L4f:
            p2.r.i(r5, r4)
        L52:
            boolean r9 = r0.g()
            r1 = 2
            if (r9 == 0) goto L89
            r0.r(r1)
            r9 = 1
            r0.r(r9)
            boolean r9 = r0.g()
            if (r9 == 0) goto L89
            r0.r(r6)
            r0.q()
            r0.r(r6)
            r0.q()
            r0.r(r6)
            r0.q()
            r0.r(r3)
            r9 = 11
            r0.r(r9)
            r0.q()
            r0.r(r6)
            r0.q()
        L89:
            int r9 = r0.h(r1)
            if (r9 == 0) goto L94
            java.lang.String r9 = "Unhandled video object layer shape"
            p2.r.i(r5, r9)
        L94:
            r0.q()
            r9 = 16
            int r9 = r0.h(r9)
            r0.q()
            boolean r1 = r0.g()
            if (r1 == 0) goto Lbb
            if (r9 != 0) goto Lae
            java.lang.String r9 = "Invalid vop_increment_time_resolution"
            p2.r.i(r5, r9)
            goto Lbb
        Lae:
            int r9 = r9 + (-1)
            r1 = 0
        Lb1:
            if (r9 <= 0) goto Lb8
            int r1 = r1 + 1
            int r9 = r9 >> 1
            goto Lb1
        Lb8:
            r0.r(r1)
        Lbb:
            r0.q()
            r9 = 13
            int r1 = r0.h(r9)
            r0.q()
            int r9 = r0.h(r9)
            r0.q()
            r0.q()
            v0.r1$b r0 = new v0.r1$b
            r0.<init>()
            v0.r1$b r10 = r0.S(r10)
            java.lang.String r0 = "video/mp4v-es"
            v0.r1$b r10 = r10.e0(r0)
            v0.r1$b r10 = r10.j0(r1)
            v0.r1$b r9 = r10.Q(r9)
            v0.r1$b r9 = r9.a0(r2)
            java.util.List r8 = java.util.Collections.singletonList(r8)
            v0.r1$b r8 = r9.T(r8)
            v0.r1 r8 = r8.E()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: k1.o.a(k1.o$a, int, java.lang.String):v0.r1");
    }

    @Override // k1.m
    public void b() {
        p2.w.a(this.f13761c);
        this.f13762d.c();
        b bVar = this.f13764f;
        if (bVar != null) {
            bVar.d();
        }
        u uVar = this.f13763e;
        if (uVar != null) {
            uVar.d();
        }
        this.f13765g = 0L;
        this.f13769k = -9223372036854775807L;
    }

    @Override // k1.m
    public void c(p2.a0 a0Var) {
        p2.a.h(this.f13764f);
        p2.a.h(this.f13767i);
        int iE = a0Var.e();
        int iF = a0Var.f();
        byte[] bArrD = a0Var.d();
        this.f13765g += a0Var.a();
        this.f13767i.d(a0Var, a0Var.a());
        while (true) {
            int iC = p2.w.c(bArrD, iE, iF, this.f13761c);
            if (iC == iF) {
                break;
            }
            int i8 = iC + 3;
            int i9 = a0Var.d()[i8] & 255;
            int i10 = iC - iE;
            int i11 = 0;
            if (!this.f13768j) {
                if (i10 > 0) {
                    this.f13762d.a(bArrD, iE, iC);
                }
                if (this.f13762d.b(i9, i10 < 0 ? -i10 : 0)) {
                    a1.e0 e0Var = this.f13767i;
                    a aVar = this.f13762d;
                    e0Var.b(a(aVar, aVar.f13774d, (String) p2.a.e(this.f13766h)));
                    this.f13768j = true;
                }
            }
            this.f13764f.a(bArrD, iE, iC);
            u uVar = this.f13763e;
            if (uVar != null) {
                if (i10 > 0) {
                    uVar.a(bArrD, iE, iC);
                } else {
                    i11 = -i10;
                }
                if (this.f13763e.b(i11)) {
                    u uVar2 = this.f13763e;
                    ((p2.a0) m0.j(this.f13760b)).M(this.f13763e.f13902d, p2.w.q(uVar2.f13902d, uVar2.f13903e));
                    ((k0) m0.j(this.f13759a)).a(this.f13769k, this.f13760b);
                }
                if (i9 == 178 && a0Var.d()[iC + 2] == 1) {
                    this.f13763e.e(i9);
                }
            }
            int i12 = iF - iC;
            this.f13764f.b(this.f13765g - i12, i12, this.f13768j);
            this.f13764f.c(i9, this.f13769k);
            iE = i8;
        }
        if (!this.f13768j) {
            this.f13762d.a(bArrD, iE, iF);
        }
        this.f13764f.a(bArrD, iE, iF);
        u uVar3 = this.f13763e;
        if (uVar3 != null) {
            uVar3.a(bArrD, iE, iF);
        }
    }

    @Override // k1.m
    public void d() {
    }

    @Override // k1.m
    public void e(a1.n nVar, i0.d dVar) {
        dVar.a();
        this.f13766h = dVar.b();
        a1.e0 e0VarD = nVar.d(dVar.c(), 2);
        this.f13767i = e0VarD;
        this.f13764f = new b(e0VarD);
        k0 k0Var = this.f13759a;
        if (k0Var != null) {
            k0Var.b(nVar, dVar);
        }
    }

    @Override // k1.m
    public void f(long j8, int i8) {
        if (j8 != -9223372036854775807L) {
            this.f13769k = j8;
        }
    }
}
