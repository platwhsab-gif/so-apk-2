package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* loaded from: classes.dex */
final class i9 {
    private static long a(byte[] bArr, int i8, int i9) {
        return (c(bArr, i8) >> i9) & 67108863;
    }

    private static void b(byte[] bArr, long j8, int i8) {
        int i9 = 0;
        while (i9 < 4) {
            bArr[i8 + i9] = (byte) (255 & j8);
            i9++;
            j8 >>= 8;
        }
    }

    private static long c(byte[] bArr, int i8) {
        return (((bArr[i8 + 3] & 255) << 24) | (bArr[i8] & 255) | ((bArr[i8 + 1] & 255) << 8) | ((bArr[i8 + 2] & 255) << 16)) & 4294967295L;
    }

    static byte[] d(byte[] bArr, byte[] bArr2) {
        if (bArr.length != 32) {
            throw new IllegalArgumentException("The key length in bytes must be 32.");
        }
        long jA = a(bArr, 0, 0) & 67108863;
        int i8 = 3;
        long jA2 = a(bArr, 3, 2) & 67108611;
        long jA3 = a(bArr, 6, 4) & 67092735;
        long jA4 = a(bArr, 9, 6) & 66076671;
        long jA5 = a(bArr, 12, 8) & 1048575;
        long j8 = jA2 * 5;
        long j9 = jA3 * 5;
        long j10 = jA4 * 5;
        long j11 = jA5 * 5;
        int i9 = 17;
        byte[] bArr3 = new byte[17];
        long j12 = 0;
        long j13 = 0;
        long j14 = 0;
        long j15 = 0;
        long j16 = 0;
        int i10 = 0;
        while (i10 < bArr2.length) {
            int iMin = Math.min(16, bArr2.length - i10);
            System.arraycopy(bArr2, i10, bArr3, 0, iMin);
            bArr3[iMin] = 1;
            if (iMin != 16) {
                Arrays.fill(bArr3, iMin + 1, i9, (byte) 0);
            }
            long jA6 = j16 + a(bArr3, 0, 0);
            long jA7 = j12 + a(bArr3, i8, 2);
            long jA8 = j13 + a(bArr3, 6, 4);
            long jA9 = j14 + a(bArr3, 9, 6);
            long jA10 = j15 + (a(bArr3, 12, 8) | (bArr3[16] << 24));
            long j17 = (jA6 * jA) + (jA7 * j11) + (jA8 * j10) + (jA9 * j9) + (jA10 * j8);
            long j18 = (jA6 * jA2) + (jA7 * jA) + (jA8 * j11) + (jA9 * j10) + (jA10 * j9);
            long j19 = (jA6 * jA3) + (jA7 * jA2) + (jA8 * jA) + (jA9 * j11) + (jA10 * j10);
            long j20 = (jA6 * jA4) + (jA7 * jA3) + (jA8 * jA2) + (jA9 * jA) + (jA10 * j11);
            long j21 = j18 + (j17 >> 26);
            long j22 = j19 + (j21 >> 26);
            long j23 = j20 + (j22 >> 26);
            long j24 = (jA6 * jA5) + (jA7 * jA4) + (jA8 * jA3) + (jA9 * jA2) + (jA10 * jA) + (j23 >> 26);
            long j25 = (j17 & 67108863) + ((j24 >> 26) * 5);
            j12 = (j21 & 67108863) + (j25 >> 26);
            i10 += 16;
            j13 = j22 & 67108863;
            j14 = j23 & 67108863;
            j15 = j24 & 67108863;
            i9 = 17;
            i8 = 3;
            j16 = j25 & 67108863;
        }
        long j26 = j13 + (j12 >> 26);
        long j27 = j26 & 67108863;
        long j28 = j14 + (j26 >> 26);
        long j29 = j28 & 67108863;
        long j30 = j15 + (j28 >> 26);
        long j31 = j30 & 67108863;
        long j32 = j16 + ((j30 >> 26) * 5);
        long j33 = j32 & 67108863;
        long j34 = (j12 & 67108863) + (j32 >> 26);
        long j35 = j33 + 5;
        long j36 = j35 & 67108863;
        long j37 = (j35 >> 26) + j34;
        long j38 = j27 + (j37 >> 26);
        long j39 = j29 + (j38 >> 26);
        long j40 = j39 & 67108863;
        long j41 = (j31 + (j39 >> 26)) - 67108864;
        long j42 = j41 >> 63;
        long j43 = j33 & j42;
        long j44 = j34 & j42;
        long j45 = j27 & j42;
        long j46 = j29 & j42;
        long j47 = j31 & j42;
        long j48 = j42 ^ (-1);
        long j49 = (j37 & 67108863 & j48) | j44;
        long j50 = (j38 & 67108863 & j48) | j45;
        long j51 = (j40 & j48) | j46;
        long j52 = (j41 & j48) | j47;
        long j53 = ((j49 << 26) | j43 | (j36 & j48)) & 4294967295L;
        long j54 = ((j49 >> 6) | (j50 << 20)) & 4294967295L;
        long j55 = ((j50 >> 12) | (j51 << 14)) & 4294967295L;
        long jC = j53 + c(bArr, 16);
        long jC2 = j54 + c(bArr, 20) + (jC >> 32);
        long jC3 = j55 + c(bArr, 24) + (jC2 >> 32);
        long jC4 = ((((j51 >> 18) | (j52 << 8)) & 4294967295L) + c(bArr, 28) + (jC3 >> 32)) & 4294967295L;
        byte[] bArr4 = new byte[16];
        b(bArr4, jC & 4294967295L, 0);
        b(bArr4, jC2 & 4294967295L, 4);
        b(bArr4, jC3 & 4294967295L, 8);
        b(bArr4, jC4, 12);
        return bArr4;
    }
}
