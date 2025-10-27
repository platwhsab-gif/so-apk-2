package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzaxi;
import com.google.android.gms.internal.ads.zzaxr;
import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class zzaul {
    @Deprecated
    public static final zzauh a(byte[] bArr) throws GeneralSecurityException {
        try {
            zzaxr zzaxrVarW = zzaxr.w(bArr);
            for (zzaxr.zzb zzbVar : zzaxrVarW.y()) {
                if (zzbVar.x().E() == zzaxi.zzb.UNKNOWN_KEYMATERIAL || zzbVar.x().E() == zzaxi.zzb.SYMMETRIC || zzbVar.x().E() == zzaxi.zzb.ASYMMETRIC_PRIVATE) {
                    throw new GeneralSecurityException("keyset contains secret key material");
                }
            }
            return zzauh.a(zzaxrVarW);
        } catch (zzbbu unused) {
            throw new GeneralSecurityException("invalid keyset");
        }
    }
}
