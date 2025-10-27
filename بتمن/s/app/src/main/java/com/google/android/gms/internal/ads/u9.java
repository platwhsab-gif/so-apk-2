package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
final class u9 {
    static int a(int i8, byte[] bArr, int i9, int i10, v9 v9Var) throws zzbbu {
        if ((i8 >>> 3) == 0) {
            throw zzbbu.d();
        }
        int i11 = i8 & 7;
        if (i11 == 0) {
            return g(bArr, i9, v9Var);
        }
        if (i11 == 1) {
            return i9 + 8;
        }
        if (i11 == 2) {
            return e(bArr, i9, v9Var) + v9Var.f7227a;
        }
        if (i11 != 3) {
            if (i11 == 5) {
                return i9 + 4;
            }
            throw zzbbu.d();
        }
        int i12 = (i8 & (-8)) | 4;
        int i13 = 0;
        while (i9 < i10) {
            i9 = e(bArr, i9, v9Var);
            i13 = v9Var.f7227a;
            if (i13 == i12) {
                break;
            }
            i9 = a(i13, bArr, i9, i10, v9Var);
        }
        if (i9 > i10 || i13 != i12) {
            throw zzbbu.g();
        }
        return i9;
    }

    static int b(int i8, byte[] bArr, int i9, int i10, zzbbt<?> zzbbtVar, v9 v9Var) {
        wa waVar = (wa) zzbbtVar;
        int iE = e(bArr, i9, v9Var);
        while (true) {
            waVar.e(v9Var.f7227a);
            if (iE >= i10) {
                break;
            }
            int iE2 = e(bArr, iE, v9Var);
            if (i8 != v9Var.f7227a) {
                break;
            }
            iE = e(bArr, iE2, v9Var);
        }
        return iE;
    }

    static int c(int i8, byte[] bArr, int i9, int i10, zzbef zzbefVar, v9 v9Var) throws IOException {
        if ((i8 >>> 3) == 0) {
            throw zzbbu.d();
        }
        int i11 = i8 & 7;
        if (i11 == 0) {
            int iG = g(bArr, i9, v9Var);
            zzbefVar.i(i8, Long.valueOf(v9Var.f7228b));
            return iG;
        }
        if (i11 == 1) {
            zzbefVar.i(i8, Long.valueOf(l(bArr, i9)));
            return i9 + 8;
        }
        if (i11 == 2) {
            int iE = e(bArr, i9, v9Var);
            int i12 = v9Var.f7227a;
            zzbefVar.i(i8, i12 == 0 ? zzbah.f8521h : zzbah.n(bArr, iE, i12));
            return iE + i12;
        }
        if (i11 != 3) {
            if (i11 != 5) {
                throw zzbbu.d();
            }
            zzbefVar.i(i8, Integer.valueOf(j(bArr, i9)));
            return i9 + 4;
        }
        zzbef zzbefVarG = zzbef.g();
        int i13 = (i8 & (-8)) | 4;
        int i14 = 0;
        while (true) {
            if (i9 >= i10) {
                break;
            }
            int iE2 = e(bArr, i9, v9Var);
            int i15 = v9Var.f7227a;
            i14 = i15;
            if (i15 == i13) {
                i9 = iE2;
                break;
            }
            int iC = c(i14, bArr, iE2, i10, zzbefVarG, v9Var);
            i14 = i15;
            i9 = iC;
        }
        if (i9 > i10 || i14 != i13) {
            throw zzbbu.g();
        }
        zzbefVar.i(i8, zzbefVarG);
        return i9;
    }

    static int d(int i8, byte[] bArr, int i9, v9 v9Var) {
        int i10;
        int i11;
        int i12 = i8 & 127;
        int i13 = i9 + 1;
        byte b8 = bArr[i9];
        if (b8 < 0) {
            int i14 = i12 | ((b8 & 127) << 7);
            int i15 = i13 + 1;
            byte b9 = bArr[i13];
            if (b9 >= 0) {
                i10 = b9 << 14;
            } else {
                i12 = i14 | ((b9 & 127) << 14);
                i13 = i15 + 1;
                byte b10 = bArr[i15];
                if (b10 >= 0) {
                    i11 = b10 << 21;
                } else {
                    i14 = i12 | ((b10 & 127) << 21);
                    i15 = i13 + 1;
                    byte b11 = bArr[i13];
                    if (b11 >= 0) {
                        i10 = b11 << 28;
                    } else {
                        int i16 = i14 | ((b11 & 127) << 28);
                        while (true) {
                            int i17 = i15 + 1;
                            if (bArr[i15] >= 0) {
                                v9Var.f7227a = i16;
                                return i17;
                            }
                            i15 = i17;
                        }
                    }
                }
            }
            v9Var.f7227a = i14 | i10;
            return i15;
        }
        i11 = b8 << 7;
        v9Var.f7227a = i12 | i11;
        return i13;
    }

    static int e(byte[] bArr, int i8, v9 v9Var) {
        int i9 = i8 + 1;
        byte b8 = bArr[i8];
        if (b8 < 0) {
            return d(b8, bArr, i9, v9Var);
        }
        v9Var.f7227a = b8;
        return i9;
    }

    static int f(byte[] bArr, int i8, zzbbt<?> zzbbtVar, v9 v9Var) throws IOException {
        wa waVar = (wa) zzbbtVar;
        int iE = e(bArr, i8, v9Var);
        int i9 = v9Var.f7227a + iE;
        while (iE < i9) {
            iE = e(bArr, iE, v9Var);
            waVar.e(v9Var.f7227a);
        }
        if (iE == i9) {
            return iE;
        }
        throw zzbbu.a();
    }

    static int g(byte[] bArr, int i8, v9 v9Var) {
        int i9 = i8 + 1;
        long j8 = bArr[i8];
        if (j8 >= 0) {
            v9Var.f7228b = j8;
            return i9;
        }
        int i10 = i9 + 1;
        byte b8 = bArr[i9];
        long j9 = (j8 & 127) | ((b8 & 127) << 7);
        int i11 = 7;
        while (b8 < 0) {
            int i12 = i10 + 1;
            i11 += 7;
            j9 |= (r10 & 127) << i11;
            b8 = bArr[i10];
            i10 = i12;
        }
        v9Var.f7228b = j9;
        return i10;
    }

    static int h(byte[] bArr, int i8, v9 v9Var) {
        int iE = e(bArr, i8, v9Var);
        int i9 = v9Var.f7227a;
        if (i9 == 0) {
            v9Var.f7229c = "";
            return iE;
        }
        v9Var.f7229c = new String(bArr, iE, i9, zzbbq.f8579a);
        return iE + i9;
    }

    static int i(byte[] bArr, int i8, v9 v9Var) throws IOException {
        int iE = e(bArr, i8, v9Var);
        int i9 = v9Var.f7227a;
        if (i9 == 0) {
            v9Var.f7229c = "";
            return iE;
        }
        int i10 = iE + i9;
        if (!xc.g(bArr, iE, i10)) {
            throw zzbbu.h();
        }
        v9Var.f7229c = new String(bArr, iE, i9, zzbbq.f8579a);
        return i10;
    }

    static int j(byte[] bArr, int i8) {
        return ((bArr[i8 + 3] & 255) << 24) | (bArr[i8] & 255) | ((bArr[i8 + 1] & 255) << 8) | ((bArr[i8 + 2] & 255) << 16);
    }

    static int k(byte[] bArr, int i8, v9 v9Var) {
        int iE = e(bArr, i8, v9Var);
        int i9 = v9Var.f7227a;
        if (i9 == 0) {
            v9Var.f7229c = zzbah.f8521h;
            return iE;
        }
        v9Var.f7229c = zzbah.n(bArr, iE, i9);
        return iE + i9;
    }

    static long l(byte[] bArr, int i8) {
        return ((bArr[i8 + 7] & 255) << 56) | (bArr[i8] & 255) | ((bArr[i8 + 1] & 255) << 8) | ((bArr[i8 + 2] & 255) << 16) | ((bArr[i8 + 3] & 255) << 24) | ((bArr[i8 + 4] & 255) << 32) | ((bArr[i8 + 5] & 255) << 40) | ((bArr[i8 + 6] & 255) << 48);
    }

    static double m(byte[] bArr, int i8) {
        return Double.longBitsToDouble(l(bArr, i8));
    }

    static float n(byte[] bArr, int i8) {
        return Float.intBitsToFloat(j(bArr, i8));
    }
}
