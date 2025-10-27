package a1;

/* loaded from: classes.dex */
public final class c {
    public static void a(long j8, p2.a0 a0Var, e0[] e0VarArr) {
        while (true) {
            if (a0Var.a() <= 1) {
                return;
            }
            int iC = c(a0Var);
            int iC2 = c(a0Var);
            int iE = a0Var.e() + iC2;
            if (iC2 == -1 || iC2 > a0Var.a()) {
                p2.r.i("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                iE = a0Var.f();
            } else if (iC == 4 && iC2 >= 8) {
                int iC3 = a0Var.C();
                int I = a0Var.I();
                int iM = I == 49 ? a0Var.m() : 0;
                int iC4 = a0Var.C();
                if (I == 47) {
                    a0Var.P(1);
                }
                boolean z8 = iC3 == 181 && (I == 49 || I == 47) && iC4 == 3;
                if (I == 49) {
                    z8 &= iM == 1195456820;
                }
                if (z8) {
                    b(j8, a0Var, e0VarArr);
                }
            }
            a0Var.O(iE);
        }
    }

    public static void b(long j8, p2.a0 a0Var, e0[] e0VarArr) {
        int iC = a0Var.C();
        if ((iC & 64) != 0) {
            a0Var.P(1);
            int i8 = (iC & 31) * 3;
            int iE = a0Var.e();
            for (e0 e0Var : e0VarArr) {
                a0Var.O(iE);
                e0Var.d(a0Var, i8);
                if (j8 != -9223372036854775807L) {
                    e0Var.f(j8, 1, i8, 0, null);
                }
            }
        }
    }

    private static int c(p2.a0 a0Var) {
        int i8 = 0;
        while (a0Var.a() != 0) {
            int iC = a0Var.C();
            i8 += iC;
            if (iC != 255) {
                return i8;
            }
        }
        return -1;
    }
}
