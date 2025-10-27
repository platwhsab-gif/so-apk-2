package b7;

/* loaded from: classes.dex */
public class s1 extends w1 implements x {

    /* renamed from: h, reason: collision with root package name */
    private final boolean f3024h;

    public s1(p1 p1Var) {
        super(true);
        R(p1Var);
        this.f3024h = s0();
    }

    private final boolean s0() {
        r rVarN = N();
        s sVar = rVarN instanceof s ? (s) rVarN : null;
        if (sVar == null) {
            return false;
        }
        do {
            w1 w1VarZ = sVar.z();
            if (w1VarZ.I()) {
                return true;
            }
            r rVarN2 = w1VarZ.N();
            sVar = rVarN2 instanceof s ? (s) rVarN2 : null;
        } while (sVar != null);
        return false;
    }

    @Override // b7.w1
    public boolean I() {
        return this.f3024h;
    }

    @Override // b7.w1
    public boolean J() {
        return true;
    }
}
