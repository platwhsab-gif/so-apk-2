package b7;

/* loaded from: classes.dex */
public abstract class z1 extends g0 {
    public abstract z1 U();

    protected final String V() {
        z1 z1VarU;
        z1 z1VarC = x0.c();
        if (this == z1VarC) {
            return "Dispatchers.Main";
        }
        try {
            z1VarU = z1VarC.U();
        } catch (UnsupportedOperationException unused) {
            z1VarU = null;
        }
        if (this == z1VarU) {
            return "Dispatchers.Main.immediate";
        }
        return null;
    }

    @Override // b7.g0
    public String toString() {
        String strV = V();
        if (strV != null) {
            return strV;
        }
        return r0.a(this) + '@' + r0.b(this);
    }
}
