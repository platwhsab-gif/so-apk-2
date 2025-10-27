package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public final class zzayj implements zzatz {

    /* renamed from: a, reason: collision with root package name */
    private final SecretKey f8431a;

    public zzayj(byte[] bArr) {
        this.f8431a = new SecretKeySpec(bArr, "AES");
    }

    @Override // com.google.android.gms.internal.ads.zzatz
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length > 2147483619) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArr3 = new byte[bArr.length + 12 + 16];
        byte[] bArrC = zzazl.c(12);
        System.arraycopy(bArrC, 0, bArr3, 0, 12);
        Cipher cipherB = zzayy.f8454f.b("AES/GCM/NoPadding");
        cipherB.init(1, this.f8431a, new GCMParameterSpec(128, bArrC));
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        cipherB.updateAAD(bArr2);
        cipherB.doFinal(bArr, 0, bArr.length, bArr3, 12);
        return bArr3;
    }
}
