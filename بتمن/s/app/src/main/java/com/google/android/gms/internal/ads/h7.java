package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzaxi;
import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
final class h7 implements zzaug<zzatz> {
    h7() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.ads.zzaug
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final zzatz e(zzbah zzbahVar) throws GeneralSecurityException {
        try {
            zzawe zzaweVarB = zzawe.B(zzbahVar);
            if (!(zzaweVarB instanceof zzawe)) {
                throw new GeneralSecurityException("expected AesGcmKey proto");
            }
            zzazq.b(zzaweVarB.w(), 0);
            zzazq.a(zzaweVarB.C().size());
            return new zzayj(zzaweVarB.C().a());
        } catch (zzbbu unused) {
            throw new GeneralSecurityException("expected AesGcmKey proto");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final int T0() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final zzbcu a(zzbcu zzbcuVar) throws GeneralSecurityException {
        if (!(zzbcuVar instanceof zzawg)) {
            throw new GeneralSecurityException("expected AesGcmKeyFormat proto");
        }
        zzawg zzawgVar = (zzawg) zzbcuVar;
        zzazq.a(zzawgVar.w());
        return zzawe.D().v(zzbah.r(zzazl.c(zzawgVar.w()))).u(0).s();
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final /* synthetic */ zzatz b(zzbcu zzbcuVar) throws GeneralSecurityException {
        if (!(zzbcuVar instanceof zzawe)) {
            throw new GeneralSecurityException("expected AesGcmKey proto");
        }
        zzawe zzaweVar = (zzawe) zzbcuVar;
        zzazq.b(zzaweVar.w(), 0);
        zzazq.a(zzaweVar.C().size());
        return new zzayj(zzaweVar.C().a());
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final zzaxi c(zzbah zzbahVar) throws GeneralSecurityException {
        return zzaxi.F().w("type.googleapis.com/google.crypto.tink.AesGcmKey").u(((zzawe) d(zzbahVar)).h()).v(zzaxi.zzb.SYMMETRIC).s();
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final zzbcu d(zzbah zzbahVar) throws GeneralSecurityException {
        try {
            return a(zzawg.x(zzbahVar));
        } catch (zzbbu e8) {
            throw new GeneralSecurityException("expected serialized AesGcmKeyFormat proto", e8);
        }
    }
}
