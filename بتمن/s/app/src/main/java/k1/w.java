package k1;

import k1.i0;

/* loaded from: classes.dex */
public final class w implements i0 {

    /* renamed from: a, reason: collision with root package name */
    private final m f13907a;

    /* renamed from: b, reason: collision with root package name */
    private final p2.z f13908b = new p2.z(new byte[10]);

    /* renamed from: c, reason: collision with root package name */
    private int f13909c = 0;

    /* renamed from: d, reason: collision with root package name */
    private int f13910d;

    /* renamed from: e, reason: collision with root package name */
    private p2.i0 f13911e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f13912f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f13913g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f13914h;

    /* renamed from: i, reason: collision with root package name */
    private int f13915i;

    /* renamed from: j, reason: collision with root package name */
    private int f13916j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f13917k;

    /* renamed from: l, reason: collision with root package name */
    private long f13918l;

    public w(m mVar) {
        this.f13907a = mVar;
    }

    private boolean d(p2.a0 a0Var, byte[] bArr, int i8) {
        int iMin = Math.min(a0Var.a(), i8 - this.f13910d);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            a0Var.P(iMin);
        } else {
            a0Var.j(bArr, this.f13910d, iMin);
        }
        int i9 = this.f13910d + iMin;
        this.f13910d = i9;
        return i9 == i8;
    }

    private boolean e() {
        this.f13908b.p(0);
        int iH = this.f13908b.h(24);
        if (iH != 1) {
            p2.r.i("PesReader", "Unexpected start code prefix: " + iH);
            this.f13916j = -1;
            return false;
        }
        this.f13908b.r(8);
        int iH2 = this.f13908b.h(16);
        this.f13908b.r(5);
        this.f13917k = this.f13908b.g();
        this.f13908b.r(2);
        this.f13912f = this.f13908b.g();
        this.f13913g = this.f13908b.g();
        this.f13908b.r(6);
        int iH3 = this.f13908b.h(8);
        this.f13915i = iH3;
        if (iH2 == 0) {
            this.f13916j = -1;
        } else {
            int i8 = ((iH2 + 6) - 9) - iH3;
            this.f13916j = i8;
            if (i8 < 0) {
                p2.r.i("PesReader", "Found negative packet payload size: " + this.f13916j);
                this.f13916j = -1;
            }
        }
        return true;
    }

    private void f() {
        this.f13908b.p(0);
        this.f13918l = -9223372036854775807L;
        if (this.f13912f) {
            this.f13908b.r(4);
            this.f13908b.r(1);
            this.f13908b.r(1);
            long jH = (this.f13908b.h(3) << 30) | (this.f13908b.h(15) << 15) | this.f13908b.h(15);
            this.f13908b.r(1);
            if (!this.f13914h && this.f13913g) {
                this.f13908b.r(4);
                this.f13908b.r(1);
                this.f13908b.r(1);
                this.f13908b.r(1);
                this.f13911e.b((this.f13908b.h(3) << 30) | (this.f13908b.h(15) << 15) | this.f13908b.h(15));
                this.f13914h = true;
            }
            this.f13918l = this.f13911e.b(jH);
        }
    }

    private void g(int i8) {
        this.f13909c = i8;
        this.f13910d = 0;
    }

    @Override // k1.i0
    public void a(p2.i0 i0Var, a1.n nVar, i0.d dVar) {
        this.f13911e = i0Var;
        this.f13907a.e(nVar, dVar);
    }

    @Override // k1.i0
    public final void b() {
        this.f13909c = 0;
        this.f13910d = 0;
        this.f13914h = false;
        this.f13907a.b();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x007a -> B:35:0x007c). Please report as a decompilation issue!!! */
    @Override // k1.i0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(p2.a0 r8, int r9) throws v0.m2 {
        /*
            r7 = this;
            p2.i0 r0 = r7.f13911e
            p2.a.h(r0)
            r0 = r9 & 1
            r1 = -1
            r2 = 3
            r3 = 2
            r4 = 1
            if (r0 == 0) goto L47
            int r0 = r7.f13909c
            if (r0 == 0) goto L44
            if (r0 == r4) goto L44
            java.lang.String r5 = "PesReader"
            if (r0 == r3) goto L3f
            if (r0 != r2) goto L39
            int r0 = r7.f13916j
            if (r0 == r1) goto L7c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r6 = "Unexpected start indicator: expected "
            r0.append(r6)
            int r6 = r7.f13916j
            r0.append(r6)
            java.lang.String r6 = " more bytes"
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            p2.r.i(r5, r0)
            goto L7c
        L39:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            r8.<init>()
            throw r8
        L3f:
            java.lang.String r0 = "Unexpected start indicator reading extended header"
            p2.r.i(r5, r0)
        L44:
            r7.g(r4)
        L47:
            int r0 = r8.a()
            if (r0 <= 0) goto Ld8
            int r0 = r7.f13909c
            if (r0 == 0) goto Lcf
            r5 = 0
            if (r0 == r4) goto Lb7
            if (r0 == r3) goto L88
            if (r0 != r2) goto L82
            int r0 = r8.a()
            int r6 = r7.f13916j
            if (r6 != r1) goto L61
            goto L63
        L61:
            int r5 = r0 - r6
        L63:
            if (r5 <= 0) goto L6e
            int r0 = r0 - r5
            int r5 = r8.e()
            int r5 = r5 + r0
            r8.N(r5)
        L6e:
            k1.m r5 = r7.f13907a
            r5.c(r8)
            int r5 = r7.f13916j
            if (r5 == r1) goto L47
            int r5 = r5 - r0
            r7.f13916j = r5
            if (r5 != 0) goto L47
        L7c:
            k1.m r0 = r7.f13907a
            r0.d()
            goto L44
        L82:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            r8.<init>()
            throw r8
        L88:
            r0 = 10
            int r6 = r7.f13915i
            int r0 = java.lang.Math.min(r0, r6)
            p2.z r6 = r7.f13908b
            byte[] r6 = r6.f15940a
            boolean r0 = r7.d(r8, r6, r0)
            if (r0 == 0) goto L47
            r0 = 0
            int r6 = r7.f13915i
            boolean r0 = r7.d(r8, r0, r6)
            if (r0 == 0) goto L47
            r7.f()
            boolean r0 = r7.f13917k
            if (r0 == 0) goto Lab
            r5 = 4
        Lab:
            r9 = r9 | r5
            k1.m r0 = r7.f13907a
            long r5 = r7.f13918l
            r0.f(r5, r9)
            r7.g(r2)
            goto L47
        Lb7:
            p2.z r0 = r7.f13908b
            byte[] r0 = r0.f15940a
            r6 = 9
            boolean r0 = r7.d(r8, r0, r6)
            if (r0 == 0) goto L47
            boolean r0 = r7.e()
            if (r0 == 0) goto Lca
            r5 = 2
        Lca:
            r7.g(r5)
            goto L47
        Lcf:
            int r0 = r8.a()
            r8.P(r0)
            goto L47
        Ld8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: k1.w.c(p2.a0, int):void");
    }
}
