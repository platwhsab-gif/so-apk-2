package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Arrays;

/* loaded from: classes.dex */
final class s7 implements zzayn {

    /* renamed from: a, reason: collision with root package name */
    private final String f7104a;

    /* renamed from: b, reason: collision with root package name */
    private final int f7105b;

    /* renamed from: c, reason: collision with root package name */
    private zzawe f7106c;

    /* renamed from: d, reason: collision with root package name */
    private zzavo f7107d;

    /* renamed from: e, reason: collision with root package name */
    private int f7108e;

    s7(zzaxn zzaxnVar) throws GeneralSecurityException {
        String strW = zzaxnVar.w();
        this.f7104a = strW;
        if (strW.equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
            try {
                zzawg zzawgVarX = zzawg.x(zzaxnVar.x());
                this.f7106c = (zzawe) zzauo.i(zzaxnVar);
                this.f7105b = zzawgVarX.w();
                return;
            } catch (zzbbu e8) {
                throw new GeneralSecurityException("invalid KeyFormat protobuf, expected AesGcmKeyFormat", e8);
            }
        }
        if (!strW.equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
            String strValueOf = String.valueOf(strW);
            throw new GeneralSecurityException(strValueOf.length() != 0 ? "unsupported AEAD DEM key type: ".concat(strValueOf) : new String("unsupported AEAD DEM key type: "));
        }
        try {
            zzavq zzavqVarW = zzavq.w(zzaxnVar.x());
            this.f7107d = (zzavo) zzauo.i(zzaxnVar);
            this.f7108e = zzavqVarW.x().w();
            this.f7105b = this.f7108e + zzavqVarW.y().w();
        } catch (zzbbu e9) {
            throw new GeneralSecurityException("invalid KeyFormat protobuf, expected AesGcmKeyFormat", e9);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzayn
    public final zzatz a(byte[] bArr) throws GeneralSecurityException {
        zzavo zzavoVarS;
        if (bArr.length != this.f7105b) {
            throw new GeneralSecurityException("Symmetric key has incorrect length");
        }
        if (this.f7104a.equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
            zzavoVarS = zzawe.D().k(this.f7106c).v(zzbah.n(bArr, 0, this.f7105b)).s();
        } else {
            if (!this.f7104a.equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
                throw new GeneralSecurityException("unknown DEM key type");
            }
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, this.f7108e);
            byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, this.f7108e, this.f7105b);
            zzavs zzavsVarS = zzavs.G().k(this.f7107d.E()).w(zzbah.r(bArrCopyOfRange)).s();
            zzavoVarS = zzavo.G().u(this.f7107d.w()).v(zzavsVarS).w(zzaxc.G().k(this.f7107d.F()).u(zzbah.r(bArrCopyOfRange2)).s()).s();
        }
        return (zzatz) zzauo.j(this.f7104a, zzavoVarS);
    }

    @Override // com.google.android.gms.internal.ads.zzayn
    public final int b() {
        return this.f7105b;
    }
}
