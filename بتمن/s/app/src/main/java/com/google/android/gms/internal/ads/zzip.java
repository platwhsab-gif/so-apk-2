package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzip extends zzbfc<zzip> {

    /* renamed from: c, reason: collision with root package name */
    private Integer f9218c = null;

    /* renamed from: d, reason: collision with root package name */
    private Integer f9219d = null;

    public zzip() {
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
                this.f9218c = Integer.valueOf(zzbezVar.k());
            } else if (iF == 16) {
                this.f9219d = Integer.valueOf(zzbezVar.k());
            } else if (!super.i(zzbezVar, iF)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    public final void d(zzbfa zzbfaVar) throws IOException {
        Integer num = this.f9218c;
        if (num != null) {
            zzbfaVar.w(1, num.intValue());
        }
        Integer num2 = this.f9219d;
        if (num2 != null) {
            zzbfaVar.w(2, num2.intValue());
        }
        super.d(zzbfaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    protected final int h() {
        int iH = super.h();
        Integer num = this.f9218c;
        if (num != null) {
            iH += zzbfa.x(1, num.intValue());
        }
        Integer num2 = this.f9219d;
        return num2 != null ? iH + zzbfa.x(2, num2.intValue()) : iH;
    }
}
