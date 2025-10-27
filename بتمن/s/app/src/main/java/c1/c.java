package c1;

import p2.a0;

/* loaded from: classes.dex */
final class c implements a {

    /* renamed from: a, reason: collision with root package name */
    public final int f3085a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3086b;

    /* renamed from: c, reason: collision with root package name */
    public final int f3087c;

    /* renamed from: d, reason: collision with root package name */
    public final int f3088d;

    private c(int i8, int i9, int i10, int i11) {
        this.f3085a = i8;
        this.f3086b = i9;
        this.f3087c = i10;
        this.f3088d = i11;
    }

    public static c b(a0 a0Var) {
        int iP = a0Var.p();
        a0Var.P(8);
        int iP2 = a0Var.p();
        int iP3 = a0Var.p();
        a0Var.P(4);
        int iP4 = a0Var.p();
        a0Var.P(12);
        return new c(iP, iP2, iP3, iP4);
    }

    public boolean a() {
        return (this.f3086b & 16) == 16;
    }

    @Override // c1.a
    public int x() {
        return 1751742049;
    }
}
