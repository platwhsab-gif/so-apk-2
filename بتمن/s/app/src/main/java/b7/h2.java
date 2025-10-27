package b7;

/* loaded from: classes.dex */
public final class h2 extends g0 {

    /* renamed from: h, reason: collision with root package name */
    public static final h2 f2989h = new h2();

    private h2() {
    }

    @Override // b7.g0
    public void M(n6.g gVar, Runnable runnable) {
        k2 k2Var = (k2) gVar.get(k2.f2996h);
        if (k2Var == null) {
            throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
        k2Var.f2997g = true;
    }

    @Override // b7.g0
    public boolean N(n6.g gVar) {
        return false;
    }

    @Override // b7.g0
    public String toString() {
        return "Dispatchers.Unconfined";
    }
}
