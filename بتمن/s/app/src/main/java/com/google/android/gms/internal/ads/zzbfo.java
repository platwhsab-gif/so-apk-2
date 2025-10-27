package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzbfo extends zzbfc<zzbfo> {

    /* renamed from: e, reason: collision with root package name */
    private static volatile zzbfo[] f8669e;

    /* renamed from: c, reason: collision with root package name */
    public byte[] f8670c = null;

    /* renamed from: d, reason: collision with root package name */
    public byte[] f8671d = null;

    public zzbfo() {
        this.f8631b = null;
        this.f8641a = -1;
    }

    public static zzbfo[] j() {
        if (f8669e == null) {
            synchronized (zzbfg.f8640c) {
                if (f8669e == null) {
                    f8669e = new zzbfo[0];
                }
            }
        }
        return f8669e;
    }

    @Override // com.google.android.gms.internal.ads.zzbfi
    public final /* synthetic */ zzbfi a(zzbez zzbezVar) throws IOException {
        while (true) {
            int iF = zzbezVar.f();
            if (iF == 0) {
                return this;
            }
            if (iF == 10) {
                this.f8670c = zzbezVar.b();
            } else if (iF == 18) {
                this.f8671d = zzbezVar.b();
            } else if (!super.i(zzbezVar, iF)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    public final void d(zzbfa zzbfaVar) throws IOException {
        zzbfaVar.d(1, this.f8670c);
        byte[] bArr = this.f8671d;
        if (bArr != null) {
            zzbfaVar.d(2, bArr);
        }
        super.d(zzbfaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    protected final int h() {
        int iH = super.h() + zzbfa.h(1, this.f8670c);
        byte[] bArr = this.f8671d;
        return bArr != null ? iH + zzbfa.h(2, bArr) : iH;
    }
}
