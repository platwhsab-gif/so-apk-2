package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzaxi;
import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
final class j7 implements zzaug<zzatz> {
    j7() {
    }

    private static zzatz f(zzbcu zzbcuVar) throws GeneralSecurityException {
        if (!(zzbcuVar instanceof zzaxv)) {
            throw new GeneralSecurityException("expected KmsAeadKey proto");
        }
        zzaxv zzaxvVar = (zzaxv) zzbcuVar;
        zzazq.b(zzaxvVar.w(), 0);
        String strW = zzaxvVar.D().w();
        return zzauj.a(strW).b(strW);
    }

    private static zzatz g(zzbah zzbahVar) throws GeneralSecurityException {
        try {
            return f(zzaxv.C(zzbahVar));
        } catch (zzbbu e8) {
            throw new GeneralSecurityException("expected KmsAeadKey proto", e8);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final int T0() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final zzbcu a(zzbcu zzbcuVar) throws GeneralSecurityException {
        if (!(zzbcuVar instanceof zzaxx)) {
            throw new GeneralSecurityException("expected KmsAeadKeyFormat proto");
        }
        return zzaxv.E().u((zzaxx) zzbcuVar).v(0).s();
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final /* synthetic */ zzatz b(zzbcu zzbcuVar) throws GeneralSecurityException {
        return f(zzbcuVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final zzaxi c(zzbah zzbahVar) throws GeneralSecurityException {
        return zzaxi.F().w("type.googleapis.com/google.crypto.tink.KmsAeadKey").u(((zzaxv) d(zzbahVar)).h()).v(zzaxi.zzb.REMOTE).s();
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final zzbcu d(zzbah zzbahVar) throws GeneralSecurityException {
        try {
            return a(zzaxx.z(zzbahVar));
        } catch (zzbbu e8) {
            throw new GeneralSecurityException("expected serialized KmsAeadKeyFormat proto", e8);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final /* synthetic */ zzatz e(zzbah zzbahVar) throws GeneralSecurityException {
        return g(zzbahVar);
    }
}
