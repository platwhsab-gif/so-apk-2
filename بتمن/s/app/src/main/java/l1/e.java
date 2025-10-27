package l1;

import a1.b0;
import a1.c0;
import p2.m0;

/* loaded from: classes.dex */
final class e implements b0 {

    /* renamed from: a, reason: collision with root package name */
    private final c f14253a;

    /* renamed from: b, reason: collision with root package name */
    private final int f14254b;

    /* renamed from: c, reason: collision with root package name */
    private final long f14255c;

    /* renamed from: d, reason: collision with root package name */
    private final long f14256d;

    /* renamed from: e, reason: collision with root package name */
    private final long f14257e;

    public e(c cVar, int i8, long j8, long j9) {
        this.f14253a = cVar;
        this.f14254b = i8;
        this.f14255c = j8;
        long j10 = (j9 - j8) / cVar.f14248e;
        this.f14256d = j10;
        this.f14257e = a(j10);
    }

    private long a(long j8) {
        return m0.N0(j8 * this.f14254b, 1000000L, this.f14253a.f14246c);
    }

    @Override // a1.b0
    public boolean g() {
        return true;
    }

    @Override // a1.b0
    public b0.a i(long j8) {
        long jR = m0.r((this.f14253a.f14246c * j8) / (this.f14254b * 1000000), 0L, this.f14256d - 1);
        long j9 = this.f14255c + (this.f14253a.f14248e * jR);
        long jA = a(jR);
        c0 c0Var = new c0(jA, j9);
        if (jA >= j8 || jR == this.f14256d - 1) {
            return new b0.a(c0Var);
        }
        long j10 = jR + 1;
        return new b0.a(c0Var, new c0(a(j10), this.f14255c + (this.f14253a.f14248e * j10)));
    }

    @Override // a1.b0
    public long j() {
        return this.f14257e;
    }
}
