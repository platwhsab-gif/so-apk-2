package a1;

import java.io.IOException;
import p2.m0;
import v0.m2;

/* loaded from: classes.dex */
public final class s {

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public long f185a;
    }

    private static boolean a(p2.a0 a0Var, v vVar, int i8) {
        int iJ = j(a0Var, i8);
        return iJ != -1 && iJ <= vVar.f190b;
    }

    private static boolean b(p2.a0 a0Var, int i8) {
        return a0Var.C() == m0.u(a0Var.d(), i8, a0Var.e() - 1, 0);
    }

    private static boolean c(p2.a0 a0Var, v vVar, boolean z8, a aVar) {
        try {
            long J = a0Var.J();
            if (!z8) {
                J *= vVar.f190b;
            }
            aVar.f185a = J;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static boolean d(p2.a0 a0Var, v vVar, int i8, a aVar) {
        int iE = a0Var.e();
        long jE = a0Var.E();
        long j8 = jE >>> 16;
        if (j8 != i8) {
            return false;
        }
        return g((int) (15 & (jE >> 4)), vVar) && f((int) ((jE >> 1) & 7), vVar) && !(((jE & 1) > 1L ? 1 : ((jE & 1) == 1L ? 0 : -1)) == 0) && c(a0Var, vVar, ((j8 & 1) > 1L ? 1 : ((j8 & 1) == 1L ? 0 : -1)) == 0, aVar) && a(a0Var, vVar, (int) ((jE >> 12) & 15)) && e(a0Var, vVar, (int) ((jE >> 8) & 15)) && b(a0Var, iE);
    }

    private static boolean e(p2.a0 a0Var, v vVar, int i8) {
        int i9 = vVar.f193e;
        if (i8 == 0) {
            return true;
        }
        if (i8 <= 11) {
            return i8 == vVar.f194f;
        }
        if (i8 == 12) {
            return a0Var.C() * 1000 == i9;
        }
        if (i8 > 14) {
            return false;
        }
        int I = a0Var.I();
        if (i8 == 14) {
            I *= 10;
        }
        return I == i9;
    }

    private static boolean f(int i8, v vVar) {
        return i8 == 0 || i8 == vVar.f197i;
    }

    private static boolean g(int i8, v vVar) {
        return i8 <= 7 ? i8 == vVar.f195g - 1 : i8 <= 10 && vVar.f195g == 2;
    }

    public static boolean h(m mVar, v vVar, int i8, a aVar) throws IOException {
        long jE = mVar.e();
        byte[] bArr = new byte[2];
        mVar.n(bArr, 0, 2);
        if ((((bArr[0] & 255) << 8) | (bArr[1] & 255)) != i8) {
            mVar.k();
            mVar.f((int) (jE - mVar.getPosition()));
            return false;
        }
        p2.a0 a0Var = new p2.a0(16);
        System.arraycopy(bArr, 0, a0Var.d(), 0, 2);
        a0Var.N(o.c(mVar, a0Var.d(), 2, 14));
        mVar.k();
        mVar.f((int) (jE - mVar.getPosition()));
        return d(a0Var, vVar, i8, aVar);
    }

    public static long i(m mVar, v vVar) throws IOException {
        mVar.k();
        mVar.f(1);
        byte[] bArr = new byte[1];
        mVar.n(bArr, 0, 1);
        boolean z8 = (bArr[0] & 1) == 1;
        mVar.f(2);
        int i8 = z8 ? 7 : 6;
        p2.a0 a0Var = new p2.a0(i8);
        a0Var.N(o.c(mVar, a0Var.d(), 0, i8));
        mVar.k();
        a aVar = new a();
        if (c(a0Var, vVar, z8, aVar)) {
            return aVar.f185a;
        }
        throw m2.a(null, null);
    }

    public static int j(p2.a0 a0Var, int i8) {
        switch (i8) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i8 - 2);
            case 6:
                return a0Var.C() + 1;
            case 7:
                return a0Var.I() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i8 - 8);
            default:
                return -1;
        }
    }
}
