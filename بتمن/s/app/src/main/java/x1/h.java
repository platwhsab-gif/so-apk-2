package x1;

import y1.i;

/* loaded from: classes.dex */
public final class h implements f {

    /* renamed from: a, reason: collision with root package name */
    private final a1.d f18692a;

    /* renamed from: b, reason: collision with root package name */
    private final long f18693b;

    public h(a1.d dVar, long j8) {
        this.f18692a = dVar;
        this.f18693b = j8;
    }

    @Override // x1.f
    public long a(long j8, long j9) {
        return this.f18692a.f107d[(int) j8];
    }

    @Override // x1.f
    public long b(long j8) {
        return this.f18692a.f108e[(int) j8] - this.f18693b;
    }

    @Override // x1.f
    public long c(long j8, long j9) {
        return 0L;
    }

    @Override // x1.f
    public long d(long j8, long j9) {
        return -9223372036854775807L;
    }

    @Override // x1.f
    public i e(long j8) {
        return new i(null, this.f18692a.f106c[(int) j8], r0.f105b[r9]);
    }

    @Override // x1.f
    public long f(long j8, long j9) {
        return this.f18692a.a(j8 + this.f18693b);
    }

    @Override // x1.f
    public boolean g() {
        return true;
    }

    @Override // x1.f
    public long h() {
        return 0L;
    }

    @Override // x1.f
    public long i(long j8) {
        return this.f18692a.f104a;
    }

    @Override // x1.f
    public long j(long j8, long j9) {
        return this.f18692a.f104a;
    }
}
