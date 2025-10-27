package v0;

import v0.r3;

/* loaded from: classes.dex */
public abstract class e implements u2 {

    /* renamed from: a, reason: collision with root package name */
    protected final r3.d f17200a = new r3.d();

    protected e() {
    }

    private int K() {
        int iL0 = L0();
        if (iL0 == 1) {
            return 0;
        }
        return iL0;
    }

    @Override // v0.u2
    public final boolean E() {
        r3 r3VarA = A();
        return !r3VarA.u() && r3VarA.r(x(), this.f17200a).h();
    }

    public final long F() {
        r3 r3VarA = A();
        if (r3VarA.u()) {
            return -9223372036854775807L;
        }
        return r3VarA.r(x(), this.f17200a).f();
    }

    @Deprecated
    public final int G() {
        return x();
    }

    public final int H() {
        return A().t();
    }

    public final int I() {
        r3 r3VarA = A();
        if (r3VarA.u()) {
            return -1;
        }
        return r3VarA.i(x(), K(), B());
    }

    public final int J() {
        r3 r3VarA = A();
        if (r3VarA.u()) {
            return -1;
        }
        return r3VarA.p(x(), K(), B());
    }

    @Deprecated
    public final boolean L() {
        return v();
    }

    public final void M(int i8) {
        i(i8, -9223372036854775807L);
    }

    public final void N() {
        int I = I();
        if (I != -1) {
            M(I);
        }
    }

    @Deprecated
    public final void O() {
        N();
    }

    @Override // v0.u2
    public final boolean l() {
        return J() != -1;
    }

    @Override // v0.u2
    public final void n0(long j8) {
        i(x(), j8);
    }

    @Override // v0.u2
    public final boolean s() {
        r3 r3VarA = A();
        return !r3VarA.u() && r3VarA.r(x(), this.f17200a).f17617n;
    }

    @Override // v0.u2
    public final boolean v() {
        return I() != -1;
    }

    @Override // v0.u2
    public final boolean y() {
        r3 r3VarA = A();
        return !r3VarA.u() && r3VarA.r(x(), this.f17200a).f17618o;
    }
}
