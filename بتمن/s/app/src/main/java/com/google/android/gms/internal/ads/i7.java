package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzaxi;
import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
final class i7 implements zzaug<zzatz> {
    i7() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.ads.zzaug
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final zzatz e(zzbah zzbahVar) throws GeneralSecurityException {
        try {
            zzawi zzawiVarB = zzawi.B(zzbahVar);
            if (!(zzawiVarB instanceof zzawi)) {
                throw new GeneralSecurityException("expected ChaCha20Poly1305Key proto");
            }
            zzazq.b(zzawiVarB.w(), 0);
            if (zzawiVarB.C().size() == 32) {
                return new zzaym(zzawiVarB.C().a());
            }
            throw new GeneralSecurityException("invalid ChaCha20Poly1305Key: incorrect key length");
        } catch (zzbbu e8) {
            throw new GeneralSecurityException("invalid ChaCha20Poly1305 key", e8);
        }
    }

    private static zzawi g() throws GeneralSecurityException {
        return zzawi.D().u(0).v(zzbah.r(zzazl.c(32))).s();
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final int T0() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final zzbcu a(zzbcu zzbcuVar) throws GeneralSecurityException {
        return g();
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final /* synthetic */ zzatz b(zzbcu zzbcuVar) throws GeneralSecurityException {
        if (!(zzbcuVar instanceof zzawi)) {
            throw new GeneralSecurityException("expected ChaCha20Poly1305Key proto");
        }
        zzawi zzawiVar = (zzawi) zzbcuVar;
        zzazq.b(zzawiVar.w(), 0);
        if (zzawiVar.C().size() == 32) {
            return new zzaym(zzawiVar.C().a());
        }
        throw new GeneralSecurityException("invalid ChaCha20Poly1305Key: incorrect key length");
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final zzaxi c(zzbah zzbahVar) throws GeneralSecurityException {
        return zzaxi.F().w("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key").u(g().h()).v(zzaxi.zzb.SYMMETRIC).s();
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final zzbcu d(zzbah zzbahVar) throws GeneralSecurityException {
        return g();
    }
}
