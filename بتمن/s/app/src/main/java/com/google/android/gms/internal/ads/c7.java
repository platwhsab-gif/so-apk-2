package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzaxi;
import com.google.android.gms.internal.ads.zzaxr;
import com.google.android.gms.internal.ads.zzaxt;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
final class c7 {

    /* renamed from: a, reason: collision with root package name */
    private static final Charset f6516a = Charset.forName("UTF-8");

    public static zzaxt a(zzaxr zzaxrVar) {
        zzaxt.zza zzaVarV = zzaxt.A().v(zzaxrVar.x());
        for (zzaxr.zzb zzbVar : zzaxrVar.y()) {
            zzaVarV.u(zzaxt.zzb.E().x(zzbVar.x().C()).u(zzbVar.y()).v(zzbVar.A()).w(zzbVar.z()).s());
        }
        return zzaVarV.s();
    }

    public static void b(zzaxr zzaxrVar) throws GeneralSecurityException {
        if (zzaxrVar.z() == 0) {
            throw new GeneralSecurityException("empty keyset");
        }
        int iX = zzaxrVar.x();
        boolean z8 = false;
        boolean z9 = true;
        for (zzaxr.zzb zzbVar : zzaxrVar.y()) {
            if (!zzbVar.w()) {
                throw new GeneralSecurityException(String.format("key %d has no key data", Integer.valueOf(zzbVar.z())));
            }
            if (zzbVar.A() == zzayd.UNKNOWN_PREFIX) {
                throw new GeneralSecurityException(String.format("key %d has unknown prefix", Integer.valueOf(zzbVar.z())));
            }
            if (zzbVar.y() == zzaxl.UNKNOWN_STATUS) {
                throw new GeneralSecurityException(String.format("key %d has unknown status", Integer.valueOf(zzbVar.z())));
            }
            if (zzbVar.y() == zzaxl.ENABLED && zzbVar.z() == iX) {
                if (z8) {
                    throw new GeneralSecurityException("keyset contains multiple primary keys");
                }
                z8 = true;
            }
            if (zzbVar.x().E() != zzaxi.zzb.ASYMMETRIC_PUBLIC) {
                z9 = false;
            }
        }
        if (!z8 && !z9) {
            throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
        }
    }
}
