package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
final class d7 implements zzaua<zzatz> {
    @Override // com.google.android.gms.internal.ads.zzaua
    public final zzaug<zzatz> a(String str, String str2, int i8) throws GeneralSecurityException {
        zzaug<zzatz> i7Var;
        String lowerCase = str2.toLowerCase();
        lowerCase.hashCode();
        if (!lowerCase.equals("aead")) {
            throw new GeneralSecurityException(String.format("No support for primitive '%s'.", str2));
        }
        str.hashCode();
        switch (str) {
            case "type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key":
                i7Var = new i7();
                break;
            case "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey":
                i7Var = new e7();
                break;
            case "type.googleapis.com/google.crypto.tink.KmsAeadKey":
                i7Var = new j7();
                break;
            case "type.googleapis.com/google.crypto.tink.AesEaxKey":
                i7Var = new g7();
                break;
            case "type.googleapis.com/google.crypto.tink.AesGcmKey":
                i7Var = new h7();
                break;
            case "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey":
                i7Var = new k7();
                break;
            default:
                throw new GeneralSecurityException(String.format("No support for primitive 'Aead' with key type '%s'.", str));
        }
        if (i7Var.T0() >= i8) {
            return i7Var;
        }
        throw new GeneralSecurityException(String.format("No key manager for key type '%s' with version at least %d.", str, Integer.valueOf(i8)));
    }
}
