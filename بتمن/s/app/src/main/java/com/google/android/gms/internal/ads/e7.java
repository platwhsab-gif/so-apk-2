package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzaxi;
import java.security.GeneralSecurityException;
import java.util.logging.Logger;

/* loaded from: classes.dex */
class e7 implements zzaug<zzatz> {

    /* renamed from: a, reason: collision with root package name */
    private static final Logger f6593a = Logger.getLogger(e7.class.getName());

    e7() throws GeneralSecurityException {
        zzauo.g("type.googleapis.com/google.crypto.tink.AesCtrKey", new f7());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.ads.zzaug
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final zzatz e(zzbah zzbahVar) throws GeneralSecurityException {
        try {
            zzavo zzavoVarD = zzavo.D(zzbahVar);
            if (!(zzavoVarD instanceof zzavo)) {
                throw new GeneralSecurityException("expected AesCtrHmacAeadKey proto");
            }
            zzazq.b(zzavoVarD.w(), 0);
            return new zzayx((zzazi) zzauo.j("type.googleapis.com/google.crypto.tink.AesCtrKey", zzavoVarD.E()), (zzauk) zzauo.j("type.googleapis.com/google.crypto.tink.HmacKey", zzavoVarD.F()), zzavoVarD.F().F().x());
        } catch (zzbbu e8) {
            throw new GeneralSecurityException("expected serialized AesCtrHmacAeadKey proto", e8);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final int T0() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final zzbcu a(zzbcu zzbcuVar) throws GeneralSecurityException {
        if (!(zzbcuVar instanceof zzavq)) {
            throw new GeneralSecurityException("expected AesCtrHmacAeadKeyFormat proto");
        }
        zzavq zzavqVar = (zzavq) zzbcuVar;
        zzavs zzavsVar = (zzavs) zzauo.c("type.googleapis.com/google.crypto.tink.AesCtrKey", zzavqVar.x());
        return zzavo.G().v(zzavsVar).w((zzaxc) zzauo.c("type.googleapis.com/google.crypto.tink.HmacKey", zzavqVar.y())).u(0).s();
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final /* synthetic */ zzatz b(zzbcu zzbcuVar) throws GeneralSecurityException {
        if (!(zzbcuVar instanceof zzavo)) {
            throw new GeneralSecurityException("expected AesCtrHmacAeadKey proto");
        }
        zzavo zzavoVar = (zzavo) zzbcuVar;
        zzazq.b(zzavoVar.w(), 0);
        return new zzayx((zzazi) zzauo.j("type.googleapis.com/google.crypto.tink.AesCtrKey", zzavoVar.E()), (zzauk) zzauo.j("type.googleapis.com/google.crypto.tink.HmacKey", zzavoVar.F()), zzavoVar.F().F().x());
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final zzaxi c(zzbah zzbahVar) throws GeneralSecurityException {
        return zzaxi.F().w("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey").u(((zzavo) d(zzbahVar)).h()).v(zzaxi.zzb.SYMMETRIC).s();
    }

    @Override // com.google.android.gms.internal.ads.zzaug
    public final zzbcu d(zzbah zzbahVar) throws GeneralSecurityException {
        try {
            return a(zzavq.w(zzbahVar));
        } catch (zzbbu e8) {
            throw new GeneralSecurityException("expected serialized AesCtrHmacAeadKeyFormat proto", e8);
        }
    }
}
