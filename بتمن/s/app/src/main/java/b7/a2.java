package b7;

/* loaded from: classes.dex */
public final class a2 extends kotlinx.coroutines.internal.l implements k1 {
    @Override // b7.k1
    public boolean b() {
        return true;
    }

    @Override // b7.k1
    public a2 e() {
        return this;
    }

    @Override // kotlinx.coroutines.internal.n
    public String toString() {
        return q0.c() ? y("Active") : super.toString();
    }

    public final String y(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("List{");
        sb.append(str);
        sb.append("}[");
        boolean z8 = true;
        for (kotlinx.coroutines.internal.n nVarP = (kotlinx.coroutines.internal.n) o(); !kotlin.jvm.internal.i.a(nVarP, this); nVarP = nVarP.p()) {
            if (nVarP instanceof v1) {
                v1 v1Var = (v1) nVarP;
                if (z8) {
                    z8 = false;
                } else {
                    sb.append(", ");
                }
                sb.append(v1Var);
            }
        }
        sb.append("]");
        String string = sb.toString();
        kotlin.jvm.internal.i.d(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
