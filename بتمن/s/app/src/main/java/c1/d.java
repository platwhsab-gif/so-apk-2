package c1;

import p2.a0;
import p2.m0;
import p2.r;

/* loaded from: classes.dex */
final class d implements a {

    /* renamed from: a, reason: collision with root package name */
    public final int f3089a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3090b;

    /* renamed from: c, reason: collision with root package name */
    public final int f3091c;

    /* renamed from: d, reason: collision with root package name */
    public final int f3092d;

    /* renamed from: e, reason: collision with root package name */
    public final int f3093e;

    /* renamed from: f, reason: collision with root package name */
    public final int f3094f;

    private d(int i8, int i9, int i10, int i11, int i12, int i13) {
        this.f3089a = i8;
        this.f3090b = i9;
        this.f3091c = i10;
        this.f3092d = i11;
        this.f3093e = i12;
        this.f3094f = i13;
    }

    public static d c(a0 a0Var) {
        int iP = a0Var.p();
        a0Var.P(12);
        int iP2 = a0Var.p();
        int iP3 = a0Var.p();
        int iP4 = a0Var.p();
        a0Var.P(4);
        int iP5 = a0Var.p();
        int iP6 = a0Var.p();
        a0Var.P(8);
        return new d(iP, iP2, iP3, iP4, iP5, iP6);
    }

    public long a() {
        return m0.N0(this.f3093e, this.f3091c * 1000000, this.f3092d);
    }

    public int b() {
        int i8 = this.f3089a;
        if (i8 == 1935960438) {
            return 2;
        }
        if (i8 == 1935963489) {
            return 1;
        }
        if (i8 == 1937012852) {
            return 3;
        }
        r.i("AviStreamHeaderChunk", "Found unsupported streamType fourCC: " + Integer.toHexString(this.f3089a));
        return -1;
    }

    @Override // c1.a
    public int x() {
        return 1752331379;
    }
}
