package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class xc {

    /* renamed from: a, reason: collision with root package name */
    private static final yc f7350a;

    static {
        f7350a = vc.k() && vc.l() ? new bd() : new zc();
    }

    static int a(CharSequence charSequence) {
        int length = charSequence.length();
        int i8 = 0;
        int i9 = 0;
        while (i9 < length && charSequence.charAt(i9) < 128) {
            i9++;
        }
        int i10 = length;
        while (true) {
            if (i9 >= length) {
                break;
            }
            char cCharAt = charSequence.charAt(i9);
            if (cCharAt < 2048) {
                i10 += (127 - cCharAt) >>> 31;
                i9++;
            } else {
                int length2 = charSequence.length();
                while (i9 < length2) {
                    char cCharAt2 = charSequence.charAt(i9);
                    if (cCharAt2 < 2048) {
                        i8 += (127 - cCharAt2) >>> 31;
                    } else {
                        i8 += 2;
                        if (55296 <= cCharAt2 && cCharAt2 <= 57343) {
                            if (Character.codePointAt(charSequence, i9) < 65536) {
                                throw new ad(i9, length2);
                            }
                            i9++;
                        }
                    }
                    i9++;
                }
                i10 += i8;
            }
        }
        if (i10 >= length) {
            return i10;
        }
        long j8 = i10 + 4294967296L;
        StringBuilder sb = new StringBuilder(54);
        sb.append("UTF-8 length does not fit in int: ");
        sb.append(j8);
        throw new IllegalArgumentException(sb.toString());
    }

    static int b(CharSequence charSequence, byte[] bArr, int i8, int i9) {
        return f7350a.b(charSequence, bArr, i8, i9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int d(int i8) {
        if (i8 > -12) {
            return -1;
        }
        return i8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int f(int i8, int i9, int i10) {
        if (i8 > -12 || i9 > -65 || i10 > -65) {
            return -1;
        }
        return (i8 ^ (i9 << 8)) ^ (i10 << 16);
    }

    public static boolean g(byte[] bArr, int i8, int i9) {
        return f7350a.c(bArr, i8, i9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int i(byte[] bArr, int i8, int i9) {
        byte b8 = bArr[i8 - 1];
        int i10 = i9 - i8;
        if (i10 == 0) {
            return d(b8);
        }
        if (i10 == 1) {
            return l(b8, bArr[i8]);
        }
        if (i10 == 2) {
            return f(b8, bArr[i8], bArr[i8 + 1]);
        }
        throw new AssertionError();
    }

    public static boolean k(byte[] bArr) {
        return f7350a.c(bArr, 0, bArr.length);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int l(int i8, int i9) {
        if (i8 > -12 || i9 > -65) {
            return -1;
        }
        return i8 ^ (i9 << 8);
    }
}
