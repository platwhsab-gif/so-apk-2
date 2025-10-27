package i1;

import java.io.IOException;
import p2.a0;

/* loaded from: classes.dex */
final class n {

    /* renamed from: a, reason: collision with root package name */
    private static final int[] f12183a = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    private static boolean a(int i8, boolean z8) {
        if ((i8 >>> 8) == 3368816) {
            return true;
        }
        if (i8 == 1751476579 && z8) {
            return true;
        }
        for (int i9 : f12183a) {
            if (i9 == i8) {
                return true;
            }
        }
        return false;
    }

    public static boolean b(a1.m mVar) throws IOException {
        return c(mVar, true, false);
    }

    private static boolean c(a1.m mVar, boolean z8, boolean z9) throws IOException {
        boolean z10;
        long jA = mVar.a();
        long j8 = 4096;
        long j9 = -1;
        if (jA != -1 && jA <= 4096) {
            j8 = jA;
        }
        int i8 = (int) j8;
        a0 a0Var = new a0(64);
        boolean z11 = false;
        int i9 = 0;
        boolean z12 = false;
        while (i9 < i8) {
            a0Var.K(8);
            if (!mVar.d(a0Var.d(), z11 ? 1 : 0, 8, true)) {
                break;
            }
            long jE = a0Var.E();
            int iM = a0Var.m();
            int i10 = 16;
            if (jE == 1) {
                mVar.n(a0Var.d(), 8, 8);
                a0Var.N(16);
                jE = a0Var.v();
            } else {
                if (jE == 0) {
                    long jA2 = mVar.a();
                    if (jA2 != j9) {
                        jE = 8 + (jA2 - mVar.e());
                    }
                }
                i10 = 8;
            }
            long j10 = i10;
            if (jE < j10) {
                return z11;
            }
            i9 += i10;
            if (iM == 1836019574) {
                i8 += (int) jE;
                if (jA != -1 && i8 > jA) {
                    i8 = (int) jA;
                }
                j9 = -1;
            } else {
                if (iM == 1836019558 || iM == 1836475768) {
                    z10 = true;
                    break;
                }
                long j11 = jA;
                if ((i9 + jE) - j10 >= i8) {
                    break;
                }
                int i11 = (int) (jE - j10);
                i9 += i11;
                if (iM == 1718909296) {
                    if (i11 < 8) {
                        return false;
                    }
                    a0Var.K(i11);
                    mVar.n(a0Var.d(), 0, i11);
                    int i12 = i11 / 4;
                    int i13 = 0;
                    while (true) {
                        if (i13 >= i12) {
                            break;
                        }
                        if (i13 == 1) {
                            a0Var.P(4);
                        } else if (a(a0Var.m(), z9)) {
                            z12 = true;
                            break;
                        }
                        i13++;
                    }
                    if (!z12) {
                        return false;
                    }
                } else if (i11 != 0) {
                    mVar.f(i11);
                }
                j9 = -1;
                jA = j11;
                z11 = false;
            }
        }
        z10 = false;
        return z12 && z8 == z10;
    }

    public static boolean d(a1.m mVar, boolean z8) throws IOException {
        return c(mVar, false, z8);
    }
}
