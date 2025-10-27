package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public final class zzayi implements zzatz {

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f8427a;

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f8428b;

    /* renamed from: c, reason: collision with root package name */
    private final SecretKeySpec f8429c;

    /* renamed from: d, reason: collision with root package name */
    private final int f8430d;

    public zzayi(byte[] bArr, int i8) throws GeneralSecurityException {
        if (i8 != 12 && i8 != 16) {
            throw new IllegalArgumentException("IV size should be either 12 or 16 bytes");
        }
        this.f8430d = i8;
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        this.f8429c = secretKeySpec;
        Cipher cipher = Cipher.getInstance("AES/ECB/NOPADDING");
        cipher.init(1, secretKeySpec);
        byte[] bArrD = d(cipher.doFinal(new byte[16]));
        this.f8427a = bArrD;
        this.f8428b = d(bArrD);
    }

    private final byte[] b(Cipher cipher, int i8, byte[] bArr, int i9, int i10) throws BadPaddingException, IllegalBlockSizeException {
        byte[] bArrC;
        byte[] bArr2 = new byte[16];
        bArr2[15] = (byte) i8;
        if (i10 == 0) {
            return cipher.doFinal(c(bArr2, this.f8427a));
        }
        byte[] bArrDoFinal = cipher.doFinal(bArr2);
        int i11 = 0;
        while (i10 - i11 > 16) {
            for (int i12 = 0; i12 < 16; i12++) {
                bArrDoFinal[i12] = (byte) (bArrDoFinal[i12] ^ bArr[(i9 + i11) + i12]);
            }
            bArrDoFinal = cipher.doFinal(bArrDoFinal);
            i11 += 16;
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i11 + i9, i9 + i10);
        if (bArrCopyOfRange.length == 16) {
            bArrC = c(bArrCopyOfRange, this.f8427a);
        } else {
            byte[] bArrCopyOf = Arrays.copyOf(this.f8428b, 16);
            for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
                bArrCopyOf[i13] = (byte) (bArrCopyOf[i13] ^ bArrCopyOfRange[i13]);
            }
            bArrCopyOf[bArrCopyOfRange.length] = (byte) (bArrCopyOf[bArrCopyOfRange.length] ^ 128);
            bArrC = bArrCopyOf;
        }
        return cipher.doFinal(c(bArrDoFinal, bArrC));
    }

    private static byte[] c(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        byte[] bArr3 = new byte[length];
        for (int i8 = 0; i8 < length; i8++) {
            bArr3[i8] = (byte) (bArr[i8] ^ bArr2[i8]);
        }
        return bArr3;
    }

    private static byte[] d(byte[] bArr) {
        byte[] bArr2 = new byte[16];
        int i8 = 0;
        while (i8 < 15) {
            int i9 = i8 + 1;
            bArr2[i8] = (byte) ((bArr[i8] << 1) ^ ((bArr[i9] & 255) >>> 7));
            i8 = i9;
        }
        bArr2[15] = (byte) ((bArr[15] << 1) ^ ((bArr[0] & 128) != 0 ? 135 : 0));
        return bArr2;
    }

    @Override // com.google.android.gms.internal.ads.zzatz
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        int i8 = this.f8430d;
        if (length > (Integer.MAX_VALUE - i8) - 16) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArr3 = new byte[bArr.length + i8 + 16];
        byte[] bArrC = zzazl.c(i8);
        System.arraycopy(bArrC, 0, bArr3, 0, this.f8430d);
        Cipher cipher = Cipher.getInstance("AES/ECB/NOPADDING");
        cipher.init(1, this.f8429c);
        byte[] bArrB = b(cipher, 0, bArrC, 0, bArrC.length);
        byte[] bArr4 = bArr2 == null ? new byte[0] : bArr2;
        byte[] bArrB2 = b(cipher, 1, bArr4, 0, bArr4.length);
        Cipher cipher2 = Cipher.getInstance("AES/CTR/NOPADDING");
        cipher2.init(1, this.f8429c, new IvParameterSpec(bArrB));
        cipher2.doFinal(bArr, 0, bArr.length, bArr3, this.f8430d);
        byte[] bArrB3 = b(cipher, 2, bArr3, this.f8430d, bArr.length);
        int length2 = bArr.length + this.f8430d;
        for (int i9 = 0; i9 < 16; i9++) {
            bArr3[length2 + i9] = (byte) ((bArrB2[i9] ^ bArrB[i9]) ^ bArrB3[i9]);
        }
        return bArr3;
    }
}
