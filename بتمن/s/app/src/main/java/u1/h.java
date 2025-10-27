package u1;

/* loaded from: classes.dex */
public class h implements q0 {

    /* renamed from: g, reason: collision with root package name */
    protected final q0[] f16785g;

    public h(q0[] q0VarArr) {
        this.f16785g = q0VarArr;
    }

    @Override // u1.q0
    public final long a() {
        long jMin = Long.MAX_VALUE;
        for (q0 q0Var : this.f16785g) {
            long jA = q0Var.a();
            if (jA != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jA);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // u1.q0
    public boolean c(long j8) {
        boolean zC;
        boolean z8 = false;
        do {
            long jA = a();
            if (jA == Long.MIN_VALUE) {
                break;
            }
            zC = false;
            for (q0 q0Var : this.f16785g) {
                long jA2 = q0Var.a();
                boolean z9 = jA2 != Long.MIN_VALUE && jA2 <= j8;
                if (jA2 == jA || z9) {
                    zC |= q0Var.c(j8);
                }
            }
            z8 |= zC;
        } while (zC);
        return z8;
    }

    @Override // u1.q0
    public final long e() {
        long jMin = Long.MAX_VALUE;
        for (q0 q0Var : this.f16785g) {
            long jE = q0Var.e();
            if (jE != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jE);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // u1.q0
    public final void g(long j8) {
        for (q0 q0Var : this.f16785g) {
            q0Var.g(j8);
        }
    }

    @Override // u1.q0
    public boolean n() {
        for (q0 q0Var : this.f16785g) {
            if (q0Var.n()) {
                return true;
            }
        }
        return false;
    }
}
