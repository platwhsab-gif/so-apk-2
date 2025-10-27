package b7;

/* loaded from: classes.dex */
public abstract class v1 extends b0 implements y0, k1 {

    /* renamed from: j, reason: collision with root package name */
    public w1 f3029j;

    public final void A(w1 w1Var) {
        this.f3029j = w1Var;
    }

    @Override // b7.k1
    public boolean b() {
        return true;
    }

    @Override // b7.y0
    public void c() {
        z().g0(this);
    }

    @Override // b7.k1
    public a2 e() {
        return null;
    }

    @Override // kotlinx.coroutines.internal.n
    public String toString() {
        return r0.a(this) + '@' + r0.b(this) + "[job@" + r0.b(z()) + ']';
    }

    public final w1 z() {
        w1 w1Var = this.f3029j;
        if (w1Var != null) {
            return w1Var;
        }
        kotlin.jvm.internal.i.q("job");
        return null;
    }
}
