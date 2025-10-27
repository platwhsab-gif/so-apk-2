package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzaxi;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECPoint;
import java.security.spec.ECPrivateKeySpec;

/* loaded from: classes.dex */
final class l7 implements zzaug<zzaue> {
    l7() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.ads.zzaug
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final zzaue e(zzbah zzbahVar) throws GeneralSecurityException {
        try {
            zzaws zzawsVarE = zzaws.E(zzbahVar);
            if (!(zzawsVarE instanceof zzaws)) {
                throw new GeneralSecurityException("expected EciesAeadHkdfPrivateKey proto");
            }
            zzazq.b(zzawsVarE.w(), 0);
            q7.d(zzawsVarE.F().F());
            zzawq zzawqVarF = zzawsVarE.F().F();
            zzaww zzawwVarW = zzawqVarF.w();
            zzayv zzayvVarA = q7.a(zzawwVarW.w());
            byte[] bArrA = zzawsVarE.D().a();
            return new zzayo((ECPrivateKey) zzayy.f8460l.b("EC").generatePrivate(new ECPrivateKeySpec(new BigInteger(1, bArrA), zzayt.d(zzayvVarA))), zzawwVarW.y().a(), q7.c(zzawwVarW.x()), q7.b(zzawqVarF.y()), new s7(zzawqVarF.x().w()));
        } catch (zzbbu e8) {
            throw new GeneralSecurityException("expected serialized EciesAeadHkdfPrivateKey proto", e8);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final int T0() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final zzbcu a(zzbcu zzbcuVar) throws GeneralSecurityException {
        if (!(zzbcuVar instanceof zzawo)) {
            throw new GeneralSecurityException("expected EciesAeadHkdfKeyFormat proto");
        }
        zzawo zzawoVar = (zzawo) zzbcuVar;
        q7.d(zzawoVar.x());
        KeyPair keyPairB = zzayt.b(zzayt.d(q7.a(zzawoVar.x().w().w())));
        ECPublicKey eCPublicKey = (ECPublicKey) keyPairB.getPublic();
        ECPrivateKey eCPrivateKey = (ECPrivateKey) keyPairB.getPrivate();
        ECPoint w8 = eCPublicKey.getW();
        return zzaws.G().u(0).v(zzawu.I().w(0).x(zzawoVar.x()).u(zzbah.r(w8.getAffineX().toByteArray())).v(zzbah.r(w8.getAffineY().toByteArray())).s()).w(zzbah.r(eCPrivateKey.getS().toByteArray())).s();
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final /* synthetic */ zzaue b(zzbcu zzbcuVar) throws GeneralSecurityException {
        if (!(zzbcuVar instanceof zzaws)) {
            throw new GeneralSecurityException("expected EciesAeadHkdfPrivateKey proto");
        }
        zzaws zzawsVar = (zzaws) zzbcuVar;
        zzazq.b(zzawsVar.w(), 0);
        q7.d(zzawsVar.F().F());
        zzawq zzawqVarF = zzawsVar.F().F();
        zzaww zzawwVarW = zzawqVarF.w();
        zzayv zzayvVarA = q7.a(zzawwVarW.w());
        byte[] bArrA = zzawsVar.D().a();
        return new zzayo((ECPrivateKey) zzayy.f8460l.b("EC").generatePrivate(new ECPrivateKeySpec(new BigInteger(1, bArrA), zzayt.d(zzayvVarA))), zzawwVarW.y().a(), q7.c(zzawwVarW.x()), q7.b(zzawqVarF.y()), new s7(zzawqVarF.x().w()));
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final zzaxi c(zzbah zzbahVar) throws GeneralSecurityException {
        return zzaxi.F().w("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey").u(((zzaws) d(zzbahVar)).h()).v(zzaxi.zzb.ASYMMETRIC_PRIVATE).s();
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final zzbcu d(zzbah zzbahVar) throws GeneralSecurityException {
        try {
            return a(zzawo.w(zzbahVar));
        } catch (zzbbu e8) {
            throw new GeneralSecurityException("invalid EciesAeadHkdf key format", e8);
        }
    }
}
