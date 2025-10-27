package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzaxi;
import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
final class g7 implements zzaug<zzatz> {
    g7() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.ads.zzaug
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final zzatz e(zzbah zzbahVar) throws GeneralSecurityException {
        try {
            zzavy zzavyVarD = zzavy.D(zzbahVar);
            if (!(zzavyVarD instanceof zzavy)) {
                throw new GeneralSecurityException("expected AesEaxKey proto");
            }
            zzazq.b(zzavyVarD.w(), 0);
            zzazq.a(zzavyVarD.E().size());
            if (zzavyVarD.F().w() != 12 && zzavyVarD.F().w() != 16) {
                throw new GeneralSecurityException("invalid IV size; acceptable values have 12 or 16 bytes");
            }
            return new zzayi(zzavyVarD.E().a(), zzavyVarD.F().w());
        } catch (zzbbu e8) {
            throw new GeneralSecurityException("expected serialized AesEaxKey proto", e8);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final int T0() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final zzbcu a(zzbcu zzbcuVar) throws GeneralSecurityException {
        if (!(zzbcuVar instanceof zzawa)) {
            throw new GeneralSecurityException("expected AesEaxKeyFormat proto");
        }
        zzawa zzawaVar = (zzawa) zzbcuVar;
        zzazq.a(zzawaVar.w());
        if (zzawaVar.y().w() == 12 || zzawaVar.y().w() == 16) {
            return zzavy.G().w(zzbah.r(zzazl.c(zzawaVar.w()))).v(zzawaVar.y()).u(0).s();
        }
        throw new GeneralSecurityException("invalid IV size; acceptable values have 12 or 16 bytes");
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final /* synthetic */ zzatz b(zzbcu zzbcuVar) throws GeneralSecurityException {
        if (!(zzbcuVar instanceof zzavy)) {
            throw new GeneralSecurityException("expected AesEaxKey proto");
        }
        zzavy zzavyVar = (zzavy) zzbcuVar;
        zzazq.b(zzavyVar.w(), 0);
        zzazq.a(zzavyVar.E().size());
        if (zzavyVar.F().w() == 12 || zzavyVar.F().w() == 16) {
            return new zzayi(zzavyVar.E().a(), zzavyVar.F().w());
        }
        throw new GeneralSecurityException("invalid IV size; acceptable values have 12 or 16 bytes");
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final zzaxi c(zzbah zzbahVar) throws GeneralSecurityException {
        return zzaxi.F().w("type.googleapis.com/google.crypto.tink.AesEaxKey").u(((zzavy) d(zzbahVar)).h()).v(zzaxi.zzb.SYMMETRIC).s();
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final zzbcu d(zzbah zzbahVar) throws GeneralSecurityException {
        try {
            return a(zzawa.x(zzbahVar));
        } catch (zzbbu e8) {
            throw new GeneralSecurityException("expected serialized AesEaxKeyFormat proto", e8);
        }
    }
}
