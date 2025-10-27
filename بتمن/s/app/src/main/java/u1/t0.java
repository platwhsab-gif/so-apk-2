package u1;

import android.net.Uri;
import v0.r3;
import v0.z1;

/* loaded from: classes.dex */
public final class t0 extends r3 {

    /* renamed from: v, reason: collision with root package name */
    private static final Object f16995v = new Object();

    /* renamed from: w, reason: collision with root package name */
    private static final z1 f16996w = new z1.c().c("SinglePeriodTimeline").f(Uri.EMPTY).a();

    /* renamed from: i, reason: collision with root package name */
    private final long f16997i;

    /* renamed from: j, reason: collision with root package name */
    private final long f16998j;

    /* renamed from: k, reason: collision with root package name */
    private final long f16999k;

    /* renamed from: l, reason: collision with root package name */
    private final long f17000l;

    /* renamed from: m, reason: collision with root package name */
    private final long f17001m;

    /* renamed from: n, reason: collision with root package name */
    private final long f17002n;

    /* renamed from: o, reason: collision with root package name */
    private final long f17003o;

    /* renamed from: p, reason: collision with root package name */
    private final boolean f17004p;

    /* renamed from: q, reason: collision with root package name */
    private final boolean f17005q;

    /* renamed from: r, reason: collision with root package name */
    private final boolean f17006r;

    /* renamed from: s, reason: collision with root package name */
    private final Object f17007s;

    /* renamed from: t, reason: collision with root package name */
    private final z1 f17008t;

    /* renamed from: u, reason: collision with root package name */
    private final z1.g f17009u;

    public t0(long j8, long j9, long j10, long j11, long j12, long j13, long j14, boolean z8, boolean z9, boolean z10, Object obj, z1 z1Var, z1.g gVar) {
        this.f16997i = j8;
        this.f16998j = j9;
        this.f16999k = j10;
        this.f17000l = j11;
        this.f17001m = j12;
        this.f17002n = j13;
        this.f17003o = j14;
        this.f17004p = z8;
        this.f17005q = z9;
        this.f17006r = z10;
        this.f17007s = obj;
        this.f17008t = (z1) p2.a.e(z1Var);
        this.f17009u = gVar;
    }

    public t0(long j8, long j9, long j10, long j11, boolean z8, boolean z9, boolean z10, Object obj, z1 z1Var) {
        this(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, j8, j9, j10, j11, z8, z9, false, obj, z1Var, z10 ? z1Var.f17746j : null);
    }

    public t0(long j8, boolean z8, boolean z9, boolean z10, Object obj, z1 z1Var) {
        this(j8, j8, 0L, 0L, z8, z9, z10, obj, z1Var);
    }

    @Override // v0.r3
    public int f(Object obj) {
        return f16995v.equals(obj) ? 0 : -1;
    }

    @Override // v0.r3
    public r3.b k(int i8, r3.b bVar, boolean z8) {
        p2.a.c(i8, 0, 1);
        return bVar.v(null, z8 ? f16995v : null, 0, this.f17000l, -this.f17002n);
    }

    @Override // v0.r3
    public int m() {
        return 1;
    }

    @Override // v0.r3
    public Object q(int i8) {
        p2.a.c(i8, 0, 1);
        return f16995v;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002e A[PHI: r1
  0x002e: PHI (r1v2 long) = (r1v1 long), (r1v1 long), (r1v1 long), (r1v6 long) binds: [B:3:0x0012, B:5:0x0016, B:7:0x001c, B:12:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // v0.r3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public v0.r3.d s(int r25, v0.r3.d r26, long r27) {
        /*
            r24 = this;
            r0 = r24
            r1 = 0
            r2 = 1
            r3 = r25
            p2.a.c(r3, r1, r2)
            long r1 = r0.f17003o
            boolean r14 = r0.f17005q
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r14 == 0) goto L2e
            boolean r5 = r0.f17006r
            if (r5 != 0) goto L2e
            r5 = 0
            int r7 = (r27 > r5 ? 1 : (r27 == r5 ? 0 : -1))
            if (r7 == 0) goto L2e
            long r5 = r0.f17001m
            int r7 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r7 != 0) goto L27
        L24:
            r16 = r3
            goto L30
        L27:
            long r1 = r1 + r27
            int r7 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r7 <= 0) goto L2e
            goto L24
        L2e:
            r16 = r1
        L30:
            java.lang.Object r4 = v0.r3.d.f17607x
            v0.z1 r5 = r0.f17008t
            java.lang.Object r6 = r0.f17007s
            long r7 = r0.f16997i
            long r9 = r0.f16998j
            long r11 = r0.f16999k
            boolean r13 = r0.f17004p
            v0.z1$g r15 = r0.f17009u
            long r1 = r0.f17001m
            r18 = r1
            r20 = 0
            r21 = 0
            long r1 = r0.f17002n
            r22 = r1
            r3 = r26
            v0.r3$d r1 = r3.j(r4, r5, r6, r7, r9, r11, r13, r14, r15, r16, r18, r20, r21, r22)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: u1.t0.s(int, v0.r3$d, long):v0.r3$d");
    }

    @Override // v0.r3
    public int t() {
        return 1;
    }
}
