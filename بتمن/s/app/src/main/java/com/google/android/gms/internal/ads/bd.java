package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class bd extends yc {
    bd() {
    }

    private static int d(byte[] bArr, int i8, long j8, int i9) {
        if (i9 == 0) {
            return xc.d(i8);
        }
        if (i9 == 1) {
            return xc.l(i8, vc.a(bArr, j8));
        }
        if (i9 == 2) {
            return xc.f(i8, vc.a(bArr, j8), vc.a(bArr, j8 + 1));
        }
        throw new AssertionError();
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0061, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x008b, code lost:
    
        return -1;
     */
    @Override // com.google.android.gms.internal.ads.yc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final int a(int r16, byte[] r17, int r18, int r19) {
        /*
            Method dump skipped, instructions count: 219
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.bd.a(int, byte[], int, int):int");
    }

    @Override // com.google.android.gms.internal.ads.yc
    final int b(CharSequence charSequence, byte[] bArr, int i8, int i9) {
        char c8;
        long j8;
        long j9;
        long j10;
        int i10;
        char cCharAt;
        long j11 = i8;
        long j12 = i9 + j11;
        int length = charSequence.length();
        if (length > i9 || bArr.length - i9 < i8) {
            char cCharAt2 = charSequence.charAt(length - 1);
            StringBuilder sb = new StringBuilder(37);
            sb.append("Failed writing ");
            sb.append(cCharAt2);
            sb.append(" at index ");
            sb.append(i8 + i9);
            throw new ArrayIndexOutOfBoundsException(sb.toString());
        }
        int i11 = 0;
        while (true) {
            c8 = 128;
            j8 = 1;
            if (i11 >= length || (cCharAt = charSequence.charAt(i11)) >= 128) {
                break;
            }
            vc.i(bArr, j11, (byte) cCharAt);
            i11++;
            j11 = 1 + j11;
        }
        if (i11 == length) {
            return (int) j11;
        }
        while (i11 < length) {
            char cCharAt3 = charSequence.charAt(i11);
            if (cCharAt3 >= c8 || j11 >= j12) {
                if (cCharAt3 < 2048 && j11 <= j12 - 2) {
                    long j13 = j11 + j8;
                    vc.i(bArr, j11, (byte) ((cCharAt3 >>> 6) | 960));
                    vc.i(bArr, j13, (byte) ((cCharAt3 & '?') | 128));
                    j9 = j13 + j8;
                    j10 = j8;
                } else {
                    if ((cCharAt3 >= 55296 && 57343 >= cCharAt3) || j11 > j12 - 3) {
                        if (j11 > j12 - 4) {
                            if (55296 <= cCharAt3 && cCharAt3 <= 57343 && ((i10 = i11 + 1) == length || !Character.isSurrogatePair(cCharAt3, charSequence.charAt(i10)))) {
                                throw new ad(i11, length);
                            }
                            StringBuilder sb2 = new StringBuilder(46);
                            sb2.append("Failed writing ");
                            sb2.append(cCharAt3);
                            sb2.append(" at index ");
                            sb2.append(j11);
                            throw new ArrayIndexOutOfBoundsException(sb2.toString());
                        }
                        int i12 = i11 + 1;
                        if (i12 != length) {
                            char cCharAt4 = charSequence.charAt(i12);
                            if (Character.isSurrogatePair(cCharAt3, cCharAt4)) {
                                int codePoint = Character.toCodePoint(cCharAt3, cCharAt4);
                                long j14 = j11 + 1;
                                vc.i(bArr, j11, (byte) ((codePoint >>> 18) | 240));
                                long j15 = j14 + 1;
                                vc.i(bArr, j14, (byte) (((codePoint >>> 12) & 63) | 128));
                                long j16 = j15 + 1;
                                vc.i(bArr, j15, (byte) (((codePoint >>> 6) & 63) | 128));
                                j10 = 1;
                                j9 = j16 + 1;
                                vc.i(bArr, j16, (byte) ((codePoint & 63) | 128));
                                i11 = i12;
                            } else {
                                i11 = i12;
                            }
                        }
                        throw new ad(i11 - 1, length);
                    }
                    long j17 = j11 + j8;
                    vc.i(bArr, j11, (byte) ((cCharAt3 >>> '\f') | 480));
                    long j18 = j17 + j8;
                    vc.i(bArr, j17, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                    vc.i(bArr, j18, (byte) ((cCharAt3 & '?') | 128));
                    j9 = j18 + 1;
                    j10 = 1;
                }
                i11++;
                c8 = 128;
                long j19 = j10;
                j11 = j9;
                j8 = j19;
            } else {
                long j20 = j11 + j8;
                vc.i(bArr, j11, (byte) cCharAt3);
                j10 = j8;
                j9 = j20;
            }
            i11++;
            c8 = 128;
            long j192 = j10;
            j11 = j9;
            j8 = j192;
        }
        return (int) j11;
    }
}
