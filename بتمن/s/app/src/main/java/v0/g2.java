package v0;

import u1.x;

/* loaded from: classes.dex */
final class g2 {

    /* renamed from: a, reason: collision with root package name */
    public final x.b f17281a;

    /* renamed from: b, reason: collision with root package name */
    public final long f17282b;

    /* renamed from: c, reason: collision with root package name */
    public final long f17283c;

    /* renamed from: d, reason: collision with root package name */
    public final long f17284d;

    /* renamed from: e, reason: collision with root package name */
    public final long f17285e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f17286f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f17287g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f17288h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f17289i;

    g2(x.b bVar, long j8, long j9, long j10, long j11, boolean z8, boolean z9, boolean z10, boolean z11) {
        boolean z12 = false;
        p2.a.a(!z11 || z9);
        p2.a.a(!z10 || z9);
        if (!z8 || (!z9 && !z10 && !z11)) {
            z12 = true;
        }
        p2.a.a(z12);
        this.f17281a = bVar;
        this.f17282b = j8;
        this.f17283c = j9;
        this.f17284d = j10;
        this.f17285e = j11;
        this.f17286f = z8;
        this.f17287g = z9;
        this.f17288h = z10;
        this.f17289i = z11;
    }

    public g2 a(long j8) {
        return j8 == this.f17283c ? this : new g2(this.f17281a, this.f17282b, j8, this.f17284d, this.f17285e, this.f17286f, this.f17287g, this.f17288h, this.f17289i);
    }

    public g2 b(long j8) {
        return j8 == this.f17282b ? this : new g2(this.f17281a, j8, this.f17283c, this.f17284d, this.f17285e, this.f17286f, this.f17287g, this.f17288h, this.f17289i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g2.class != obj.getClass()) {
            return false;
        }
        g2 g2Var = (g2) obj;
        return this.f17282b == g2Var.f17282b && this.f17283c == g2Var.f17283c && this.f17284d == g2Var.f17284d && this.f17285e == g2Var.f17285e && this.f17286f == g2Var.f17286f && this.f17287g == g2Var.f17287g && this.f17288h == g2Var.f17288h && this.f17289i == g2Var.f17289i && p2.m0.c(this.f17281a, g2Var.f17281a);
    }

    public int hashCode() {
        return ((((((((((((((((527 + this.f17281a.hashCode()) * 31) + ((int) this.f17282b)) * 31) + ((int) this.f17283c)) * 31) + ((int) this.f17284d)) * 31) + ((int) this.f17285e)) * 31) + (this.f17286f ? 1 : 0)) * 31) + (this.f17287g ? 1 : 0)) * 31) + (this.f17288h ? 1 : 0)) * 31) + (this.f17289i ? 1 : 0);
    }
}
