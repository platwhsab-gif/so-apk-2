package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
final class m7 implements zzaug<zzauf> {
    m7() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.ads.zzaug
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final zzauf e(zzbah zzbahVar) throws GeneralSecurityException {
        try {
            zzawu zzawuVarC = zzawu.C(zzbahVar);
            if (!(zzawuVarC instanceof zzawu)) {
                throw new GeneralSecurityException("expected EciesAeadHkdfPublicKey proto");
            }
            zzazq.b(zzawuVarC.w(), 0);
            q7.d(zzawuVarC.F());
            zzawq zzawqVarF = zzawuVarC.F();
            zzaww zzawwVarW = zzawqVarF.w();
            return new zzayp(zzayt.c(q7.a(zzawwVarW.w()), zzawuVarC.G().a(), zzawuVarC.H().a()), zzawwVarW.y().a(), q7.c(zzawwVarW.x()), q7.b(zzawqVarF.y()), new s7(zzawqVarF.x().w()));
        } catch (zzbbu e8) {
            throw new GeneralSecurityException("expected serialized EciesAeadHkdfPublicKey proto", e8);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final int T0() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final zzbcu a(zzbcu zzbcuVar) throws GeneralSecurityException {
        throw new GeneralSecurityException("Not implemented.");
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final /* synthetic */ zzauf b(zzbcu zzbcuVar) throws GeneralSecurityException {
        if (!(zzbcuVar instanceof zzawu)) {
            throw new GeneralSecurityException("expected EciesAeadHkdfPublicKey proto");
        }
        zzawu zzawuVar = (zzawu) zzbcuVar;
        zzazq.b(zzawuVar.w(), 0);
        q7.d(zzawuVar.F());
        zzawq zzawqVarF = zzawuVar.F();
        zzaww zzawwVarW = zzawqVarF.w();
        return new zzayp(zzayt.c(q7.a(zzawwVarW.w()), zzawuVar.G().a(), zzawuVar.H().a()), zzawwVarW.y().a(), q7.c(zzawwVarW.x()), q7.b(zzawqVarF.y()), new s7(zzawqVarF.x().w()));
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final zzaxi c(zzbah zzbahVar) throws GeneralSecurityException {
        throw new GeneralSecurityException("Not implemented.");
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final zzbcu d(zzbah zzbahVar) throws GeneralSecurityException {
        throw new GeneralSecurityException("Not implemented.");
    }
}
