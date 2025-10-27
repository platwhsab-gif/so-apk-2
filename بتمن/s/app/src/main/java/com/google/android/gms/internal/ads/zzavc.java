package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class zzavc {

    /* renamed from: a, reason: collision with root package name */
    public static final zzayf f8404a;

    /* renamed from: b, reason: collision with root package name */
    private static final zzayf f8405b;

    static {
        zzayf zzayfVarS = zzayf.A().k(zzaur.f8397a).u(zzaub.a("TinkHybridDecrypt", "HybridDecrypt", "EciesAeadHkdfPrivateKey", 0, true)).u(zzaub.a("TinkHybridEncrypt", "HybridEncrypt", "EciesAeadHkdfPublicKey", 0, true)).v("TINK_HYBRID_1_0_0").s();
        f8404a = zzayfVarS;
        f8405b = zzayf.A().k(zzayfVarS).v("TINK_HYBRID_1_1_0").s();
        try {
            zzauo.f("TinkHybridEncrypt", new o7());
            zzauo.f("TinkHybridDecrypt", new n7());
            zzaur.a();
        } catch (GeneralSecurityException e8) {
            throw new ExceptionInInitializerError(e8);
        }
    }
}
