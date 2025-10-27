package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzbf extends zzbfc<zzbf> {

    /* renamed from: c, reason: collision with root package name */
    public Long f8627c = null;

    /* renamed from: d, reason: collision with root package name */
    private String f8628d = null;

    /* renamed from: e, reason: collision with root package name */
    private byte[] f8629e = null;

    public zzbf() {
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
                this.f8627c = Long.valueOf(zzbezVar.l());
            } else if (iF == 26) {
                this.f8628d = zzbezVar.c();
            } else if (iF == 34) {
                this.f8629e = zzbezVar.b();
            } else if (!super.i(zzbezVar, iF)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    public final void d(zzbfa zzbfaVar) throws IOException {
        Long l8 = this.f8627c;
        if (l8 != null) {
            zzbfaVar.t(1, l8.longValue());
        }
        String str = this.f8628d;
        if (str != null) {
            zzbfaVar.q(3, str);
        }
        byte[] bArr = this.f8629e;
        if (bArr != null) {
            zzbfaVar.d(4, bArr);
        }
        super.d(zzbfaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    protected final int h() {
        int iH = super.h();
        Long l8 = this.f8627c;
        if (l8 != null) {
            iH += zzbfa.l(1, l8.longValue());
        }
        String str = this.f8628d;
        if (str != null) {
            iH += zzbfa.s(3, str);
        }
        byte[] bArr = this.f8629e;
        return bArr != null ? iH + zzbfa.h(4, bArr) : iH;
    }
}
