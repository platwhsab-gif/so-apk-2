package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzbe extends zzbfc<zzbe> {

    /* renamed from: c, reason: collision with root package name */
    public byte[] f8604c = null;

    /* renamed from: d, reason: collision with root package name */
    public byte[] f8605d = null;

    /* renamed from: e, reason: collision with root package name */
    public byte[] f8606e = null;

    /* renamed from: f, reason: collision with root package name */
    public byte[] f8607f = null;

    public zzbe() {
        this.f8641a = -1;
    }

    @Override // com.google.android.gms.internal.ads.zzbfi
    public final /* synthetic */ zzbfi a(zzbez zzbezVar) throws IOException {
        while (true) {
            int iF = zzbezVar.f();
            if (iF == 0) {
                return this;
            }
            if (iF == 10) {
                this.f8604c = zzbezVar.b();
            } else if (iF == 18) {
                this.f8605d = zzbezVar.b();
            } else if (iF == 26) {
                this.f8606e = zzbezVar.b();
            } else if (iF == 34) {
                this.f8607f = zzbezVar.b();
            } else if (!super.i(zzbezVar, iF)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    public final void d(zzbfa zzbfaVar) throws IOException {
        byte[] bArr = this.f8604c;
        if (bArr != null) {
            zzbfaVar.d(1, bArr);
        }
        byte[] bArr2 = this.f8605d;
        if (bArr2 != null) {
            zzbfaVar.d(2, bArr2);
        }
        byte[] bArr3 = this.f8606e;
        if (bArr3 != null) {
            zzbfaVar.d(3, bArr3);
        }
        byte[] bArr4 = this.f8607f;
        if (bArr4 != null) {
            zzbfaVar.d(4, bArr4);
        }
        super.d(zzbfaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    protected final int h() {
        int iH = super.h();
        byte[] bArr = this.f8604c;
        if (bArr != null) {
            iH += zzbfa.h(1, bArr);
        }
        byte[] bArr2 = this.f8605d;
        if (bArr2 != null) {
            iH += zzbfa.h(2, bArr2);
        }
        byte[] bArr3 = this.f8606e;
        if (bArr3 != null) {
            iH += zzbfa.h(3, bArr3);
        }
        byte[] bArr4 = this.f8607f;
        return bArr4 != null ? iH + zzbfa.h(4, bArr4) : iH;
    }
}
