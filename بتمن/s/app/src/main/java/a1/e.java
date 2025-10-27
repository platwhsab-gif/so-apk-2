package a1;

import a1.b0;

/* loaded from: classes.dex */
public class e implements b0 {

    /* renamed from: a, reason: collision with root package name */
    private final long f110a;

    /* renamed from: b, reason: collision with root package name */
    private final long f111b;

    /* renamed from: c, reason: collision with root package name */
    private final int f112c;

    /* renamed from: d, reason: collision with root package name */
    private final long f113d;

    /* renamed from: e, reason: collision with root package name */
    private final int f114e;

    /* renamed from: f, reason: collision with root package name */
    private final long f115f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f116g;

    public e(long j8, long j9, int i8, int i9, boolean z8) {
        long jD;
        this.f110a = j8;
        this.f111b = j9;
        this.f112c = i9 == -1 ? 1 : i9;
        this.f114e = i8;
        this.f116g = z8;
        if (j8 == -1) {
            this.f113d = -1L;
            jD = -9223372036854775807L;
        } else {
            this.f113d = j8 - j9;
            jD = d(j8, j9, i8);
        }
        this.f115f = jD;
    }

    private long a(long j8) {
        int i8 = this.f112c;
        long jMin = (((j8 * this.f114e) / 8000000) / i8) * i8;
        long j9 = this.f113d;
        if (j9 != -1) {
            jMin = Math.min(jMin, j9 - i8);
        }
        return this.f111b + Math.max(jMin, 0L);
    }

    private static long d(long j8, long j9, int i8) {
        return ((Math.max(0L, j8 - j9) * 8) * 1000000) / i8;
    }

    public long c(long j8) {
        return d(j8, this.f111b, this.f114e);
    }

    @Override // a1.b0
    public boolean g() {
        return this.f113d != -1 || this.f116g;
    }

    @Override // a1.b0
    public b0.a i(long j8) {
        if (this.f113d == -1 && !this.f116g) {
            return new b0.a(new c0(0L, this.f111b));
        }
        long jA = a(j8);
        long jC = c(jA);
        c0 c0Var = new c0(jC, jA);
        if (this.f113d != -1 && jC < j8) {
            int i8 = this.f112c;
            if (i8 + jA < this.f110a) {
                long j9 = jA + i8;
                return new b0.a(c0Var, new c0(c(j9), j9));
            }
        }
        return new b0.a(c0Var);
    }

    @Override // a1.b0
    public long j() {
        return this.f115f;
    }
}
