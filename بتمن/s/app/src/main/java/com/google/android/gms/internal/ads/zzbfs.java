package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzbfs extends zzbfc<zzbfs> {

    /* renamed from: c, reason: collision with root package name */
    private Integer f8686c = null;

    /* renamed from: d, reason: collision with root package name */
    private byte[] f8687d = null;

    /* renamed from: e, reason: collision with root package name */
    private byte[] f8688e = null;

    public zzbfs() {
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
            if (iF == 8) {
                this.f8686c = Integer.valueOf(zzbezVar.h());
            } else if (iF == 18) {
                this.f8687d = zzbezVar.b();
            } else if (iF == 26) {
                this.f8688e = zzbezVar.b();
            } else if (!super.i(zzbezVar, iF)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    public final void d(zzbfa zzbfaVar) throws IOException {
        Integer num = this.f8686c;
        if (num != null) {
            zzbfaVar.w(1, num.intValue());
        }
        byte[] bArr = this.f8687d;
        if (bArr != null) {
            zzbfaVar.d(2, bArr);
        }
        byte[] bArr2 = this.f8688e;
        if (bArr2 != null) {
            zzbfaVar.d(3, bArr2);
        }
        super.d(zzbfaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    protected final int h() {
        int iH = super.h();
        Integer num = this.f8686c;
        if (num != null) {
            iH += zzbfa.x(1, num.intValue());
        }
        byte[] bArr = this.f8687d;
        if (bArr != null) {
            iH += zzbfa.h(2, bArr);
        }
        byte[] bArr2 = this.f8688e;
        return bArr2 != null ? iH + zzbfa.h(3, bArr2) : iH;
    }
}
