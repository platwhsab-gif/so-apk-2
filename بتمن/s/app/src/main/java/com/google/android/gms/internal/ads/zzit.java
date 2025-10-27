package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzit extends zzbfc<zzit> {

    /* renamed from: c, reason: collision with root package name */
    public Integer f9229c = null;

    /* renamed from: d, reason: collision with root package name */
    public Integer f9230d = null;

    /* renamed from: e, reason: collision with root package name */
    public Integer f9231e = null;

    public zzit() {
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
                this.f9229c = Integer.valueOf(zzbezVar.k());
            } else if (iF == 16) {
                this.f9230d = Integer.valueOf(zzbezVar.k());
            } else if (iF == 24) {
                this.f9231e = Integer.valueOf(zzbezVar.k());
            } else if (!super.i(zzbezVar, iF)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    public final void d(zzbfa zzbfaVar) throws IOException {
        Integer num = this.f9229c;
        if (num != null) {
            zzbfaVar.w(1, num.intValue());
        }
        Integer num2 = this.f9230d;
        if (num2 != null) {
            zzbfaVar.w(2, num2.intValue());
        }
        Integer num3 = this.f9231e;
        if (num3 != null) {
            zzbfaVar.w(3, num3.intValue());
        }
        super.d(zzbfaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    protected final int h() {
        int iH = super.h();
        Integer num = this.f9229c;
        if (num != null) {
            iH += zzbfa.x(1, num.intValue());
        }
        Integer num2 = this.f9230d;
        if (num2 != null) {
            iH += zzbfa.x(2, num2.intValue());
        }
        Integer num3 = this.f9231e;
        return num3 != null ? iH + zzbfa.x(3, num3.intValue()) : iH;
    }
}
