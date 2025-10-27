package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzaxi;
import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
final class k7 implements zzaug<zzatz> {
    k7() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.ads.zzaug
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final zzatz e(zzbah zzbahVar) throws GeneralSecurityException {
        try {
            zzaxz zzaxzVarE = zzaxz.E(zzbahVar);
            if (!(zzaxzVarE instanceof zzaxz)) {
                throw new GeneralSecurityException("expected KmsEnvelopeAeadKey proto");
            }
            zzazq.b(zzaxzVarE.w(), 0);
            String strW = zzaxzVarE.B().w();
            return new zzauy(zzaxzVarE.B().x(), zzauj.a(strW).b(strW));
        } catch (zzbbu e8) {
            throw new GeneralSecurityException("expected serialized KmSEnvelopeAeadKey proto", e8);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final int T0() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final zzbcu a(zzbcu zzbcuVar) throws GeneralSecurityException {
        if (!(zzbcuVar instanceof zzayb)) {
            throw new GeneralSecurityException("expected KmsEnvelopeAeadKeyFormat proto");
        }
        return zzaxz.C().u((zzayb) zzbcuVar).v(0).s();
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final /* synthetic */ zzatz b(zzbcu zzbcuVar) throws GeneralSecurityException {
        if (!(zzbcuVar instanceof zzaxz)) {
            throw new GeneralSecurityException("expected KmsEnvelopeAeadKey proto");
        }
        zzaxz zzaxzVar = (zzaxz) zzbcuVar;
        zzazq.b(zzaxzVar.w(), 0);
        String strW = zzaxzVar.B().w();
        return new zzauy(zzaxzVar.B().x(), zzauj.a(strW).b(strW));
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final zzaxi c(zzbah zzbahVar) throws GeneralSecurityException {
        return zzaxi.F().w("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey").u(((zzaxz) d(zzbahVar)).h()).v(zzaxi.zzb.REMOTE).s();
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final zzbcu d(zzbah zzbahVar) throws GeneralSecurityException {
        try {
            return a(zzayb.A(zzbahVar));
        } catch (zzbbu e8) {
            throw new GeneralSecurityException("expected serialized KmsEnvelopeAeadKeyFormat proto", e8);
        }
    }
}
