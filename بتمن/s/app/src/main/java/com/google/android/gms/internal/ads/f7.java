package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzaxi;
import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
final class f7 implements zzaug<zzazi> {
    f7() {
    }

    private static void f(zzavw zzavwVar) throws GeneralSecurityException {
        if (zzavwVar.w() < 12 || zzavwVar.w() > 16) {
            throw new GeneralSecurityException("invalid IV size");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.ads.zzaug
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public final zzayh e(zzbah zzbahVar) throws GeneralSecurityException {
        try {
            zzavs zzavsVarD = zzavs.D(zzbahVar);
            if (!(zzavsVarD instanceof zzavs)) {
                throw new GeneralSecurityException("expected AesCtrKey proto");
            }
            zzazq.b(zzavsVarD.w(), 0);
            zzazq.a(zzavsVarD.F().size());
            f(zzavsVarD.E());
            return new zzayh(zzavsVarD.F().a(), zzavsVarD.E().w());
        } catch (zzbbu e8) {
            throw new GeneralSecurityException("expected serialized AesCtrKey proto", e8);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final int T0() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final zzbcu a(zzbcu zzbcuVar) throws GeneralSecurityException {
        if (!(zzbcuVar instanceof zzavu)) {
            throw new GeneralSecurityException("expected AesCtrKeyFormat proto");
        }
        zzavu zzavuVar = (zzavu) zzbcuVar;
        zzazq.a(zzavuVar.w());
        f(zzavuVar.y());
        return zzavs.G().v(zzavuVar.y()).w(zzbah.r(zzazl.c(zzavuVar.w()))).u(0).s();
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final /* synthetic */ zzazi b(zzbcu zzbcuVar) throws GeneralSecurityException {
        if (!(zzbcuVar instanceof zzavs)) {
            throw new GeneralSecurityException("expected AesCtrKey proto");
        }
        zzavs zzavsVar = (zzavs) zzbcuVar;
        zzazq.b(zzavsVar.w(), 0);
        zzazq.a(zzavsVar.F().size());
        f(zzavsVar.E());
        return new zzayh(zzavsVar.F().a(), zzavsVar.E().w());
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final zzaxi c(zzbah zzbahVar) throws GeneralSecurityException {
        return zzaxi.F().w("type.googleapis.com/google.crypto.tink.AesCtrKey").u(((zzavs) d(zzbahVar)).h()).v(zzaxi.zzb.SYMMETRIC).s();
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final zzbcu d(zzbah zzbahVar) throws GeneralSecurityException {
        try {
            return a(zzavu.x(zzbahVar));
        } catch (zzbbu e8) {
            throw new GeneralSecurityException("expected serialized AesCtrKeyFormat proto", e8);
        }
    }
}
