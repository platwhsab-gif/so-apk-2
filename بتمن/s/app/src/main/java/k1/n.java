package k1;

import java.util.Arrays;
import k1.i0;

/* loaded from: classes.dex */
public final class n implements m {

    /* renamed from: q, reason: collision with root package name */
    private static final double[] f13736q = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* renamed from: a, reason: collision with root package name */
    private String f13737a;

    /* renamed from: b, reason: collision with root package name */
    private a1.e0 f13738b;

    /* renamed from: c, reason: collision with root package name */
    private final k0 f13739c;

    /* renamed from: d, reason: collision with root package name */
    private final p2.a0 f13740d;

    /* renamed from: e, reason: collision with root package name */
    private final u f13741e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean[] f13742f;

    /* renamed from: g, reason: collision with root package name */
    private final a f13743g;

    /* renamed from: h, reason: collision with root package name */
    private long f13744h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f13745i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f13746j;

    /* renamed from: k, reason: collision with root package name */
    private long f13747k;

    /* renamed from: l, reason: collision with root package name */
    private long f13748l;

    /* renamed from: m, reason: collision with root package name */
    private long f13749m;

    /* renamed from: n, reason: collision with root package name */
    private long f13750n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f13751o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f13752p;

    private static final class a {

        /* renamed from: e, reason: collision with root package name */
        private static final byte[] f13753e = {0, 0, 1};

        /* renamed from: a, reason: collision with root package name */
        private boolean f13754a;

        /* renamed from: b, reason: collision with root package name */
        public int f13755b;

        /* renamed from: c, reason: collision with root package name */
        public int f13756c;

        /* renamed from: d, reason: collision with root package name */
        public byte[] f13757d;

        public a(int i8) {
            this.f13757d = new byte[i8];
        }

        public void a(byte[] bArr, int i8, int i9) {
            if (this.f13754a) {
                int i10 = i9 - i8;
                byte[] bArr2 = this.f13757d;
                int length = bArr2.length;
                int i11 = this.f13755b;
                if (length < i11 + i10) {
                    this.f13757d = Arrays.copyOf(bArr2, (i11 + i10) * 2);
                }
                System.arraycopy(bArr, i8, this.f13757d, this.f13755b, i10);
                this.f13755b += i10;
            }
        }

        public boolean b(int i8, int i9) {
            if (this.f13754a) {
                int i10 = this.f13755b - i9;
                this.f13755b = i10;
                if (this.f13756c != 0 || i8 != 181) {
                    this.f13754a = false;
                    return true;
                }
                this.f13756c = i10;
            } else if (i8 == 179) {
                this.f13754a = true;
            }
            byte[] bArr = f13753e;
            a(bArr, 0, bArr.length);
            return false;
        }

        public void c() {
            this.f13754a = false;
            this.f13755b = 0;
            this.f13756c = 0;
        }
    }

    public n() {
        this(null);
    }

    n(k0 k0Var) {
        p2.a0 a0Var;
        this.f13739c = k0Var;
        this.f13742f = new boolean[4];
        this.f13743g = new a(128);
        if (k0Var != null) {
            this.f13741e = new u(178, 128);
            a0Var = new p2.a0();
        } else {
            a0Var = null;
            this.f13741e = null;
        }
        this.f13740d = a0Var;
        this.f13748l = -9223372036854775807L;
        this.f13750n = -9223372036854775807L;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.util.Pair<v0.r1, java.lang.Long> a(k1.n.a r8, java.lang.String r9) {
        /*
            byte[] r0 = r8.f13757d
            int r1 = r8.f13755b
            byte[] r0 = java.util.Arrays.copyOf(r0, r1)
            r1 = 4
            r2 = r0[r1]
            r2 = r2 & 255(0xff, float:3.57E-43)
            r3 = 5
            r4 = r0[r3]
            r4 = r4 & 255(0xff, float:3.57E-43)
            r5 = 6
            r5 = r0[r5]
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r2 = r2 << r1
            int r6 = r4 >> 4
            r2 = r2 | r6
            r4 = r4 & 15
            int r4 = r4 << 8
            r4 = r4 | r5
            r5 = 7
            r6 = r0[r5]
            r6 = r6 & 240(0xf0, float:3.36E-43)
            int r6 = r6 >> r1
            r7 = 2
            if (r6 == r7) goto L3d
            r7 = 3
            if (r6 == r7) goto L37
            if (r6 == r1) goto L31
            r1 = 1065353216(0x3f800000, float:1.0)
            goto L44
        L31:
            int r1 = r4 * 121
            float r1 = (float) r1
            int r6 = r2 * 100
            goto L42
        L37:
            int r1 = r4 * 16
            float r1 = (float) r1
            int r6 = r2 * 9
            goto L42
        L3d:
            int r1 = r4 * 4
            float r1 = (float) r1
            int r6 = r2 * 3
        L42:
            float r6 = (float) r6
            float r1 = r1 / r6
        L44:
            v0.r1$b r6 = new v0.r1$b
            r6.<init>()
            v0.r1$b r9 = r6.S(r9)
            java.lang.String r6 = "video/mpeg2"
            v0.r1$b r9 = r9.e0(r6)
            v0.r1$b r9 = r9.j0(r2)
            v0.r1$b r9 = r9.Q(r4)
            v0.r1$b r9 = r9.a0(r1)
            java.util.List r1 = java.util.Collections.singletonList(r0)
            v0.r1$b r9 = r9.T(r1)
            v0.r1 r9 = r9.E()
            r1 = 0
            r4 = r0[r5]
            r4 = r4 & 15
            int r4 = r4 + (-1)
            if (r4 < 0) goto La3
            double[] r5 = k1.n.f13736q
            int r6 = r5.length
            if (r4 >= r6) goto La3
            r1 = r5[r4]
            int r8 = r8.f13756c
            int r8 = r8 + 9
            r4 = r0[r8]
            r4 = r4 & 96
            int r3 = r4 >> 5
            r8 = r0[r8]
            r8 = r8 & 31
            if (r3 == r8) goto L9c
            double r3 = (double) r3
            r5 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            java.lang.Double.isNaN(r3)
            double r3 = r3 + r5
            int r8 = r8 + 1
            double r5 = (double) r8
            java.lang.Double.isNaN(r5)
            double r3 = r3 / r5
            double r1 = r1 * r3
        L9c:
            r3 = 4696837146684686336(0x412e848000000000, double:1000000.0)
            double r3 = r3 / r1
            long r1 = (long) r3
        La3:
            java.lang.Long r8 = java.lang.Long.valueOf(r1)
            android.util.Pair r8 = android.util.Pair.create(r9, r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: k1.n.a(k1.n$a, java.lang.String):android.util.Pair");
    }

    @Override // k1.m
    public void b() {
        p2.w.a(this.f13742f);
        this.f13743g.c();
        u uVar = this.f13741e;
        if (uVar != null) {
            uVar.d();
        }
        this.f13744h = 0L;
        this.f13745i = false;
        this.f13748l = -9223372036854775807L;
        this.f13750n = -9223372036854775807L;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0142  */
    @Override // k1.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(p2.a0 r21) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k1.n.c(p2.a0):void");
    }

    @Override // k1.m
    public void d() {
    }

    @Override // k1.m
    public void e(a1.n nVar, i0.d dVar) {
        dVar.a();
        this.f13737a = dVar.b();
        this.f13738b = nVar.d(dVar.c(), 2);
        k0 k0Var = this.f13739c;
        if (k0Var != null) {
            k0Var.b(nVar, dVar);
        }
    }

    @Override // k1.m
    public void f(long j8, int i8) {
        this.f13748l = j8;
    }
}
