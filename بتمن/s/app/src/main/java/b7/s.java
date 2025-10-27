package b7;

/* loaded from: classes.dex */
public final class s extends r1 implements r {

    /* renamed from: k, reason: collision with root package name */
    public final t f3021k;

    public s(t tVar) {
        this.f3021k = tVar;
    }

    @Override // b7.r
    public boolean f(Throwable th) {
        return z().x(th);
    }

    @Override // b7.r
    public p1 getParent() {
        return z();
    }

    @Override // u6.l
    public /* bridge */ /* synthetic */ k6.r invoke(Throwable th) {
        y(th);
        return k6.r.f14034a;
    }

    @Override // b7.b0
    public void y(Throwable th) {
        this.f3021k.C(z());
    }
}
