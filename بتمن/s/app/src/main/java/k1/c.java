package k1;

import k1.i0;
import p2.m0;
import v0.r1;
import x0.b;

/* loaded from: classes.dex */
public final class c implements m {

    /* renamed from: a, reason: collision with root package name */
    private final p2.z f13588a;

    /* renamed from: b, reason: collision with root package name */
    private final p2.a0 f13589b;

    /* renamed from: c, reason: collision with root package name */
    private final String f13590c;

    /* renamed from: d, reason: collision with root package name */
    private String f13591d;

    /* renamed from: e, reason: collision with root package name */
    private a1.e0 f13592e;

    /* renamed from: f, reason: collision with root package name */
    private int f13593f;

    /* renamed from: g, reason: collision with root package name */
    private int f13594g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f13595h;

    /* renamed from: i, reason: collision with root package name */
    private long f13596i;

    /* renamed from: j, reason: collision with root package name */
    private r1 f13597j;

    /* renamed from: k, reason: collision with root package name */
    private int f13598k;

    /* renamed from: l, reason: collision with root package name */
    private long f13599l;

    public c() {
        this(null);
    }

    public c(String str) {
        p2.z zVar = new p2.z(new byte[128]);
        this.f13588a = zVar;
        this.f13589b = new p2.a0(zVar.f15940a);
        this.f13593f = 0;
        this.f13599l = -9223372036854775807L;
        this.f13590c = str;
    }

    private boolean a(p2.a0 a0Var, byte[] bArr, int i8) {
        int iMin = Math.min(a0Var.a(), i8 - this.f13594g);
        a0Var.j(bArr, this.f13594g, iMin);
        int i9 = this.f13594g + iMin;
        this.f13594g = i9;
        return i9 == i8;
    }

    private void g() {
        this.f13588a.p(0);
        b.C0222b c0222bE = x0.b.e(this.f13588a);
        r1 r1Var = this.f13597j;
        if (r1Var == null || c0222bE.f18427d != r1Var.E || c0222bE.f18426c != r1Var.F || !m0.c(c0222bE.f18424a, r1Var.f17538r)) {
            r1 r1VarE = new r1.b().S(this.f13591d).e0(c0222bE.f18424a).H(c0222bE.f18427d).f0(c0222bE.f18426c).V(this.f13590c).E();
            this.f13597j = r1VarE;
            this.f13592e.b(r1VarE);
        }
        this.f13598k = c0222bE.f18428e;
        this.f13596i = (c0222bE.f18429f * 1000000) / this.f13597j.F;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean h(p2.a0 r6) {
        /*
            r5 = this;
        L0:
            int r0 = r6.a()
            r1 = 0
            if (r0 <= 0) goto L26
            boolean r0 = r5.f13595h
            r2 = 11
            r3 = 1
            if (r0 != 0) goto L18
            int r0 = r6.C()
            if (r0 != r2) goto L15
        L14:
            r1 = 1
        L15:
            r5.f13595h = r1
            goto L0
        L18:
            int r0 = r6.C()
            r4 = 119(0x77, float:1.67E-43)
            if (r0 != r4) goto L23
            r5.f13595h = r1
            return r3
        L23:
            if (r0 != r2) goto L15
            goto L14
        L26:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: k1.c.h(p2.a0):boolean");
    }

    @Override // k1.m
    public void b() {
        this.f13593f = 0;
        this.f13594g = 0;
        this.f13595h = false;
        this.f13599l = -9223372036854775807L;
    }

    @Override // k1.m
    public void c(p2.a0 a0Var) {
        p2.a.h(this.f13592e);
        while (a0Var.a() > 0) {
            int i8 = this.f13593f;
            if (i8 != 0) {
                if (i8 != 1) {
                    if (i8 == 2) {
                        int iMin = Math.min(a0Var.a(), this.f13598k - this.f13594g);
                        this.f13592e.d(a0Var, iMin);
                        int i9 = this.f13594g + iMin;
                        this.f13594g = i9;
                        int i10 = this.f13598k;
                        if (i9 == i10) {
                            long j8 = this.f13599l;
                            if (j8 != -9223372036854775807L) {
                                this.f13592e.f(j8, 1, i10, 0, null);
                                this.f13599l += this.f13596i;
                            }
                            this.f13593f = 0;
                        }
                    }
                } else if (a(a0Var, this.f13589b.d(), 128)) {
                    g();
                    this.f13589b.O(0);
                    this.f13592e.d(this.f13589b, 128);
                    this.f13593f = 2;
                }
            } else if (h(a0Var)) {
                this.f13593f = 1;
                this.f13589b.d()[0] = 11;
                this.f13589b.d()[1] = 119;
                this.f13594g = 2;
            }
        }
    }

    @Override // k1.m
    public void d() {
    }

    @Override // k1.m
    public void e(a1.n nVar, i0.d dVar) {
        dVar.a();
        this.f13591d = dVar.b();
        this.f13592e = nVar.d(dVar.c(), 1);
    }

    @Override // k1.m
    public void f(long j8, int i8) {
        if (j8 != -9223372036854775807L) {
            this.f13599l = j8;
        }
    }
}
