package b7;

/* loaded from: classes.dex */
final class m1 extends i {

    /* renamed from: g, reason: collision with root package name */
    private final u6.l<Throwable, k6.r> f3006g;

    /* JADX WARN: Multi-variable type inference failed */
    public m1(u6.l<? super Throwable, k6.r> lVar) {
        this.f3006g = lVar;
    }

    @Override // b7.j
    public void a(Throwable th) {
        this.f3006g.invoke(th);
    }

    @Override // u6.l
    public /* bridge */ /* synthetic */ k6.r invoke(Throwable th) {
        a(th);
        return k6.r.f14034a;
    }

    public String toString() {
        return "InvokeOnCancel[" + r0.a(this.f3006g) + '@' + r0.b(this) + ']';
    }
}
