package h1;

import a1.b0;
import a1.c0;
import p2.m0;
import p2.s;

/* loaded from: classes.dex */
final class b implements g {

    /* renamed from: a, reason: collision with root package name */
    private final long f11914a;

    /* renamed from: b, reason: collision with root package name */
    private final s f11915b;

    /* renamed from: c, reason: collision with root package name */
    private final s f11916c;

    /* renamed from: d, reason: collision with root package name */
    private long f11917d;

    public b(long j8, long j9, long j10) {
        this.f11917d = j8;
        this.f11914a = j10;
        s sVar = new s();
        this.f11915b = sVar;
        s sVar2 = new s();
        this.f11916c = sVar2;
        sVar.a(0L);
        sVar2.a(j9);
    }

    public boolean a(long j8) {
        s sVar = this.f11915b;
        return j8 - sVar.b(sVar.c() - 1) < 100000;
    }

    @Override // h1.g
    public long b(long j8) {
        return this.f11915b.b(m0.g(this.f11916c, j8, true, true));
    }

    public void c(long j8, long j9) {
        if (a(j8)) {
            return;
        }
        this.f11915b.a(j8);
        this.f11916c.a(j9);
    }

    void d(long j8) {
        this.f11917d = j8;
    }

    @Override // h1.g
    public long e() {
        return this.f11914a;
    }

    @Override // a1.b0
    public boolean g() {
        return true;
    }

    @Override // a1.b0
    public b0.a i(long j8) {
        int iG = m0.g(this.f11915b, j8, true, true);
        c0 c0Var = new c0(this.f11915b.b(iG), this.f11916c.b(iG));
        if (c0Var.f102a == j8 || iG == this.f11915b.c() - 1) {
            return new b0.a(c0Var);
        }
        int i8 = iG + 1;
        return new b0.a(c0Var, new c0(this.f11915b.b(i8), this.f11916c.b(i8)));
    }

    @Override // a1.b0
    public long j() {
        return this.f11917d;
    }
}
