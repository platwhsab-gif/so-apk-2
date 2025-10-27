package k1;

/* loaded from: classes.dex */
public final class j0 {
    public static int a(byte[] bArr, int i8, int i9) {
        while (i8 < i9 && bArr[i8] != 71) {
            i8++;
        }
        return i8;
    }

    public static boolean b(byte[] bArr, int i8, int i9, int i10) {
        int i11 = 0;
        for (int i12 = -4; i12 <= 4; i12++) {
            int i13 = (i12 * 188) + i10;
            if (i13 < i8 || i13 >= i9 || bArr[i13] != 71) {
                i11 = 0;
            } else {
                i11++;
                if (i11 == 5) {
                    return true;
                }
            }
        }
        return false;
    }

    public static long c(p2.a0 a0Var, int i8, int i9) {
        a0Var.O(i8);
        if (a0Var.a() < 5) {
            return -9223372036854775807L;
        }
        int iM = a0Var.m();
        if ((8388608 & iM) != 0 || ((2096896 & iM) >> 8) != i9) {
            return -9223372036854775807L;
        }
        if (((iM & 32) != 0) && a0Var.C() >= 7 && a0Var.a() >= 7) {
            if ((a0Var.C() & 16) == 16) {
                byte[] bArr = new byte[6];
                a0Var.j(bArr, 0, 6);
                return d(bArr);
            }
        }
        return -9223372036854775807L;
    }

    private static long d(byte[] bArr) {
        return ((bArr[0] & 255) << 25) | ((bArr[1] & 255) << 17) | ((bArr[2] & 255) << 9) | ((bArr[3] & 255) << 1) | ((255 & bArr[4]) >> 7);
    }
}
