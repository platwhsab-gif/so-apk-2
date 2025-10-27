package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public final class zzayh implements zzazi {

    /* renamed from: a, reason: collision with root package name */
    private final SecretKeySpec f8424a;

    /* renamed from: b, reason: collision with root package name */
    private final int f8425b;

    /* renamed from: c, reason: collision with root package name */
    private final int f8426c;

    public zzayh(byte[] bArr, int i8) throws GeneralSecurityException {
        this.f8424a = new SecretKeySpec(bArr, "AES");
        int blockSize = zzayy.f8454f.b("AES/CTR/NoPadding").getBlockSize();
        this.f8426c = blockSize;
        if (i8 < 12 || i8 > blockSize) {
            throw new GeneralSecurityException("invalid IV size");
        }
        this.f8425b = i8;
    }

    @Override // com.google.android.gms.internal.ads.zzazi
    public final byte[] a(byte[] bArr) throws GeneralSecurityException {
        int length = bArr.length;
        int i8 = this.f8425b;
        if (length > Integer.MAX_VALUE - i8) {
            int i9 = Integer.MAX_VALUE - this.f8425b;
            StringBuilder sb = new StringBuilder(43);
            sb.append("plaintext length can not exceed ");
            sb.append(i9);
            throw new GeneralSecurityException(sb.toString());
        }
        byte[] bArr2 = new byte[bArr.length + i8];
        byte[] bArrC = zzazl.c(i8);
        System.arraycopy(bArrC, 0, bArr2, 0, this.f8425b);
        int length2 = bArr.length;
        int i10 = this.f8425b;
        Cipher cipherB = zzayy.f8454f.b("AES/CTR/NoPadding");
        byte[] bArr3 = new byte[this.f8426c];
        System.arraycopy(bArrC, 0, bArr3, 0, this.f8425b);
        cipherB.init(1, this.f8424a, new IvParameterSpec(bArr3));
        if (cipherB.doFinal(bArr, 0, length2, bArr2, i10) == length2) {
            return bArr2;
        }
        throw new GeneralSecurityException("stored output's length does not match input's length");
    }
}
