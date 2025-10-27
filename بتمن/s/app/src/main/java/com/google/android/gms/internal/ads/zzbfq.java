package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzbfq extends zzbfc<zzbfq> {

    /* renamed from: c, reason: collision with root package name */
    private byte[] f8677c = null;

    /* renamed from: d, reason: collision with root package name */
    private byte[] f8678d = null;

    /* renamed from: e, reason: collision with root package name */
    private byte[] f8679e = null;

    public zzbfq() {
        this.f8631b = null;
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
                this.f8677c = zzbezVar.b();
            } else if (iF == 18) {
                this.f8678d = zzbezVar.b();
            } else if (iF == 26) {
                this.f8679e = zzbezVar.b();
            } else if (!super.i(zzbezVar, iF)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    public final void d(zzbfa zzbfaVar) throws IOException {
        byte[] bArr = this.f8677c;
        if (bArr != null) {
            zzbfaVar.d(1, bArr);
        }
        byte[] bArr2 = this.f8678d;
        if (bArr2 != null) {
            zzbfaVar.d(2, bArr2);
        }
        byte[] bArr3 = this.f8679e;
        if (bArr3 != null) {
            zzbfaVar.d(3, bArr3);
        }
        super.d(zzbfaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    protected final int h() {
        int iH = super.h();
        byte[] bArr = this.f8677c;
        if (bArr != null) {
            iH += zzbfa.h(1, bArr);
        }
        byte[] bArr2 = this.f8678d;
        if (bArr2 != null) {
            iH += zzbfa.h(2, bArr2);
        }
        byte[] bArr3 = this.f8679e;
        return bArr3 != null ? iH + zzbfa.h(3, bArr3) : iH;
    }
}
