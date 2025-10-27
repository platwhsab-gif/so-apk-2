package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public final class zzayr {

    /* renamed from: a, reason: collision with root package name */
    private ECPublicKey f8446a;

    public zzayr(ECPublicKey eCPublicKey) {
        this.f8446a = eCPublicKey;
    }

    public final zzays a(String str, byte[] bArr, byte[] bArr2, int i8, zzayw zzaywVar) throws IllegalStateException, GeneralSecurityException {
        byte[] bArr3;
        KeyPair keyPairB = zzayt.b(this.f8446a.getParams());
        ECPublicKey eCPublicKey = (ECPublicKey) keyPairB.getPublic();
        ECPrivateKey eCPrivateKey = (ECPrivateKey) keyPairB.getPrivate();
        ECPublicKey eCPublicKey2 = this.f8446a;
        ECParameterSpec params = eCPublicKey2.getParams();
        ECParameterSpec params2 = eCPrivateKey.getParams();
        if (!params.getCurve().equals(params2.getCurve()) || !params.getGenerator().equals(params2.getGenerator()) || !params.getOrder().equals(params2.getOrder()) || params.getCofactor() != params2.getCofactor()) {
            throw new GeneralSecurityException("invalid public key spec");
        }
        byte[] bArrG = zzayt.g(eCPrivateKey, eCPublicKey2.getW());
        EllipticCurve curve = eCPublicKey.getParams().getCurve();
        ECPoint w8 = eCPublicKey.getW();
        zzayt.f(w8, curve);
        int iH = zzayt.h(curve);
        int i9 = h9.f6693a[zzaywVar.ordinal()];
        int i10 = 1;
        if (i9 == 1) {
            int i11 = (iH * 2) + 1;
            byte[] bArr4 = new byte[i11];
            byte[] byteArray = w8.getAffineX().toByteArray();
            byte[] byteArray2 = w8.getAffineY().toByteArray();
            System.arraycopy(byteArray2, 0, bArr4, i11 - byteArray2.length, byteArray2.length);
            System.arraycopy(byteArray, 0, bArr4, (iH + 1) - byteArray.length, byteArray.length);
            bArr4[0] = 4;
            bArr3 = bArr4;
        } else {
            if (i9 != 2) {
                String strValueOf = String.valueOf(zzaywVar);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 15);
                sb.append("invalid format:");
                sb.append(strValueOf);
                throw new GeneralSecurityException(sb.toString());
            }
            int i12 = iH + 1;
            bArr3 = new byte[i12];
            byte[] byteArray3 = w8.getAffineX().toByteArray();
            System.arraycopy(byteArray3, 0, bArr3, i12 - byteArray3.length, byteArray3.length);
            bArr3[0] = (byte) (w8.getAffineY().testBit(0) ? 3 : 2);
        }
        byte[] bArrB = zzayk.b(bArr3, bArrG);
        Mac macB = zzayy.f8455g.b(str);
        if (i8 > macB.getMacLength() * 255) {
            throw new GeneralSecurityException("size too large");
        }
        if (bArr == null || bArr.length == 0) {
            macB.init(new SecretKeySpec(new byte[macB.getMacLength()], str));
        } else {
            macB.init(new SecretKeySpec(bArr, str));
        }
        byte[] bArrDoFinal = macB.doFinal(bArrB);
        byte[] bArr5 = new byte[i8];
        macB.init(new SecretKeySpec(bArrDoFinal, str));
        byte[] bArrDoFinal2 = new byte[0];
        int length = 0;
        while (true) {
            macB.update(bArrDoFinal2);
            macB.update(bArr2);
            macB.update((byte) i10);
            bArrDoFinal2 = macB.doFinal();
            if (bArrDoFinal2.length + length >= i8) {
                System.arraycopy(bArrDoFinal2, 0, bArr5, length, i8 - length);
                return new zzays(bArr3, bArr5);
            }
            System.arraycopy(bArrDoFinal2, 0, bArr5, length, bArrDoFinal2.length);
            length += bArrDoFinal2.length;
            i10++;
        }
    }
}
