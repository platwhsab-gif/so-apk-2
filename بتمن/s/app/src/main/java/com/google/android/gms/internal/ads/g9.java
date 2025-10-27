package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.InvalidKeyException;

/* loaded from: classes.dex */
final class g9 extends k9 {

    /* renamed from: d, reason: collision with root package name */
    private static final byte[] f6650d = new byte[16];

    g9(byte[] bArr, int i8) throws InvalidKeyException {
        super(bArr, i8);
    }

    private static void g(int[] iArr, int i8, int i9, int i10, int i11) {
        iArr[i8] = iArr[i8] + iArr[i9];
        iArr[i11] = k9.b(iArr[i11] ^ iArr[i8], 16);
        iArr[i10] = iArr[i10] + iArr[i11];
        iArr[i9] = k9.b(iArr[i9] ^ iArr[i10], 12);
        iArr[i8] = iArr[i8] + iArr[i9];
        iArr[i11] = k9.b(iArr[i8] ^ iArr[i11], 8);
        iArr[i10] = iArr[i10] + iArr[i11];
        iArr[i9] = k9.b(iArr[i9] ^ iArr[i10], 7);
    }

    @Override // com.google.android.gms.internal.ads.k9
    final int e() {
        return 12;
    }

    @Override // com.google.android.gms.internal.ads.k9
    final ByteBuffer f(byte[] bArr, int i8) {
        int[] iArr = new int[16];
        int[] iArr2 = k9.f6813c;
        System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
        int[] iArrD = k9.d(ByteBuffer.wrap(this.f6814a.a()));
        int i9 = 4;
        System.arraycopy(iArrD, 0, iArr, 4, iArrD.length);
        iArr[12] = i8;
        int i10 = 13;
        System.arraycopy(k9.d(ByteBuffer.wrap(bArr)), 0, iArr, 13, 3);
        int[] iArr3 = (int[]) iArr.clone();
        int i11 = 0;
        while (i11 < 10) {
            g(iArr3, 0, i9, 8, 12);
            g(iArr3, 1, 5, 9, i10);
            g(iArr3, 2, 6, 10, 14);
            g(iArr3, 3, 7, 11, 15);
            g(iArr3, 0, 5, 10, 15);
            g(iArr3, 1, 6, 11, 12);
            g(iArr3, 2, 7, 8, 13);
            g(iArr3, 3, 4, 9, 14);
            i11++;
            i9 = 4;
            i10 = 13;
        }
        for (int i12 = 0; i12 < 16; i12++) {
            iArr[i12] = iArr[i12] + iArr3[i12];
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.asIntBuffer().put(iArr, 0, 16);
        return byteBufferOrder;
    }
}
