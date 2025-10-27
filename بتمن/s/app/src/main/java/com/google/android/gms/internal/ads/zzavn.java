package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class zzavn {

    /* renamed from: a, reason: collision with root package name */
    public static final zzayf f8407a;

    /* renamed from: b, reason: collision with root package name */
    private static final zzayf f8408b;

    static {
        zzayf zzayfVarS = zzayf.A().v("TINK_MAC_1_0_0").u(zzaub.a("TinkMac", "Mac", "HmacKey", 0, true)).s();
        f8407a = zzayfVarS;
        f8408b = zzayf.A().k(zzayfVarS).v("TINK_MAC_1_1_0").s();
        try {
            a();
        } catch (GeneralSecurityException e8) {
            throw new ExceptionInInitializerError(e8);
        }
    }

    public static void a() throws GeneralSecurityException {
        zzauo.f("TinkMac", new v7());
    }
}
