package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class zzaur {

    /* renamed from: a, reason: collision with root package name */
    public static final zzayf f8397a;

    /* renamed from: b, reason: collision with root package name */
    private static final zzayf f8398b;

    static {
        zzayf zzayfVarS = zzayf.A().k(zzavn.f8407a).u(zzaub.a("TinkAead", "Aead", "AesCtrHmacAeadKey", 0, true)).u(zzaub.a("TinkAead", "Aead", "AesEaxKey", 0, true)).u(zzaub.a("TinkAead", "Aead", "AesGcmKey", 0, true)).u(zzaub.a("TinkAead", "Aead", "ChaCha20Poly1305Key", 0, true)).u(zzaub.a("TinkAead", "Aead", "KmsAeadKey", 0, true)).u(zzaub.a("TinkAead", "Aead", "KmsEnvelopeAeadKey", 0, true)).v("TINK_AEAD_1_0_0").s();
        f8397a = zzayfVarS;
        f8398b = zzayf.A().k(zzayfVarS).v("TINK_AEAD_1_1_0").s();
        try {
            a();
        } catch (GeneralSecurityException e8) {
            throw new ExceptionInInitializerError(e8);
        }
    }

    public static void a() throws GeneralSecurityException {
        zzauo.f("TinkAead", new d7());
        zzavn.a();
    }
}
