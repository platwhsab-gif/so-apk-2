package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzaxi;
import java.security.GeneralSecurityException;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
final class t7 implements zzaug<zzauk> {
    t7() {
    }

    private static void f(zzaxg zzaxgVar) throws GeneralSecurityException {
        if (zzaxgVar.x() < 10) {
            throw new GeneralSecurityException("tag size too small");
        }
        int i8 = u7.f7204a[zzaxgVar.w().ordinal()];
        if (i8 == 1) {
            if (zzaxgVar.x() > 20) {
                throw new GeneralSecurityException("tag size too big");
            }
        } else if (i8 == 2) {
            if (zzaxgVar.x() > 32) {
                throw new GeneralSecurityException("tag size too big");
            }
        } else {
            if (i8 != 3) {
                throw new GeneralSecurityException("unknown hash type");
            }
            if (zzaxgVar.x() > 64) {
                throw new GeneralSecurityException("tag size too big");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.ads.zzaug
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public final zzauk e(zzbah zzbahVar) throws GeneralSecurityException {
        try {
            zzaxc zzaxcVarB = zzaxc.B(zzbahVar);
            if (!(zzaxcVarB instanceof zzaxc)) {
                throw new GeneralSecurityException("expected HmacKey proto");
            }
            zzazq.b(zzaxcVarB.w(), 0);
            if (zzaxcVarB.E().size() < 16) {
                throw new GeneralSecurityException("key too short");
            }
            f(zzaxcVarB.F());
            zzaxa zzaxaVarW = zzaxcVarB.F().w();
            SecretKeySpec secretKeySpec = new SecretKeySpec(zzaxcVarB.E().a(), "HMAC");
            int iX = zzaxcVarB.F().x();
            int i8 = u7.f7204a[zzaxaVarW.ordinal()];
            if (i8 == 1) {
                return new zzazj("HMACSHA1", secretKeySpec, iX);
            }
            if (i8 == 2) {
                return new zzazj("HMACSHA256", secretKeySpec, iX);
            }
            if (i8 == 3) {
                return new zzazj("HMACSHA512", secretKeySpec, iX);
            }
            throw new GeneralSecurityException("unknown hash");
        } catch (zzbbu e8) {
            throw new GeneralSecurityException("expected serialized HmacKey proto", e8);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final int T0() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final zzbcu a(zzbcu zzbcuVar) throws GeneralSecurityException {
        if (!(zzbcuVar instanceof zzaxe)) {
            throw new GeneralSecurityException("expected HmacKeyFormat proto");
        }
        zzaxe zzaxeVar = (zzaxe) zzbcuVar;
        if (zzaxeVar.w() < 16) {
            throw new GeneralSecurityException("key too short");
        }
        f(zzaxeVar.y());
        return zzaxc.G().v(0).w(zzaxeVar.y()).u(zzbah.r(zzazl.c(zzaxeVar.w()))).s();
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final /* synthetic */ zzauk b(zzbcu zzbcuVar) throws GeneralSecurityException {
        if (!(zzbcuVar instanceof zzaxc)) {
            throw new GeneralSecurityException("expected HmacKey proto");
        }
        zzaxc zzaxcVar = (zzaxc) zzbcuVar;
        zzazq.b(zzaxcVar.w(), 0);
        if (zzaxcVar.E().size() < 16) {
            throw new GeneralSecurityException("key too short");
        }
        f(zzaxcVar.F());
        zzaxa zzaxaVarW = zzaxcVar.F().w();
        SecretKeySpec secretKeySpec = new SecretKeySpec(zzaxcVar.E().a(), "HMAC");
        int iX = zzaxcVar.F().x();
        int i8 = u7.f7204a[zzaxaVarW.ordinal()];
        if (i8 == 1) {
            return new zzazj("HMACSHA1", secretKeySpec, iX);
        }
        if (i8 == 2) {
            return new zzazj("HMACSHA256", secretKeySpec, iX);
        }
        if (i8 == 3) {
            return new zzazj("HMACSHA512", secretKeySpec, iX);
        }
        throw new GeneralSecurityException("unknown hash");
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final zzaxi c(zzbah zzbahVar) throws GeneralSecurityException {
        return zzaxi.F().w("type.googleapis.com/google.crypto.tink.HmacKey").u(((zzaxc) d(zzbahVar)).h()).v(zzaxi.zzb.SYMMETRIC).s();
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final zzbcu d(zzbah zzbahVar) throws GeneralSecurityException {
        try {
            return a(zzaxe.x(zzbahVar));
        } catch (zzbbu e8) {
            throw new GeneralSecurityException("expected serialized HmacKeyFormat proto", e8);
        }
    }
}
