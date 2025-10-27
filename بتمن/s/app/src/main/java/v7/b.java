package v7;

import java.io.UnsupportedEncodingException;

/* loaded from: classes.dex */
final class b {

    /* renamed from: a, reason: collision with root package name */
    private static final byte[] f17943a = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

    /* renamed from: b, reason: collision with root package name */
    private static final byte[] f17944b = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

    public static String a(byte[] bArr) {
        return b(bArr, f17943a);
    }

    private static String b(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[((bArr.length + 2) / 3) * 4];
        int length = bArr.length - (bArr.length % 3);
        int i8 = 0;
        for (int i9 = 0; i9 < length; i9 += 3) {
            int i10 = i8 + 1;
            bArr3[i8] = bArr2[(bArr[i9] & 255) >> 2];
            int i11 = i10 + 1;
            int i12 = i9 + 1;
            bArr3[i10] = bArr2[((bArr[i9] & 3) << 4) | ((bArr[i12] & 255) >> 4)];
            int i13 = i11 + 1;
            int i14 = (bArr[i12] & 15) << 2;
            int i15 = i9 + 2;
            bArr3[i11] = bArr2[i14 | ((bArr[i15] & 255) >> 6)];
            i8 = i13 + 1;
            bArr3[i13] = bArr2[bArr[i15] & 63];
        }
        int length2 = bArr.length % 3;
        if (length2 == 1) {
            int i16 = i8 + 1;
            bArr3[i8] = bArr2[(bArr[length] & 255) >> 2];
            int i17 = i16 + 1;
            bArr3[i16] = bArr2[(bArr[length] & 3) << 4];
            bArr3[i17] = 61;
            bArr3[i17 + 1] = 61;
        } else if (length2 == 2) {
            int i18 = i8 + 1;
            bArr3[i8] = bArr2[(bArr[length] & 255) >> 2];
            int i19 = i18 + 1;
            int i20 = (bArr[length] & 3) << 4;
            int i21 = length + 1;
            bArr3[i18] = bArr2[((bArr[i21] & 255) >> 4) | i20];
            bArr3[i19] = bArr2[(bArr[i21] & 15) << 2];
            bArr3[i19 + 1] = 61;
        }
        try {
            return new String(bArr3, "US-ASCII");
        } catch (UnsupportedEncodingException e8) {
            throw new AssertionError(e8);
        }
    }
}
