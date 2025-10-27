package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzbfv extends zzbfc<zzbfv> {

    /* renamed from: c, reason: collision with root package name */
    public String f8702c = null;

    /* renamed from: d, reason: collision with root package name */
    public Long f8703d = null;

    /* renamed from: e, reason: collision with root package name */
    public Boolean f8704e = null;

    public zzbfv() {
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
                this.f8702c = zzbezVar.c();
            } else if (iF == 16) {
                this.f8703d = Long.valueOf(zzbezVar.g());
            } else if (iF == 24) {
                this.f8704e = Boolean.valueOf(zzbezVar.i());
            } else if (!super.i(zzbezVar, iF)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    public final void d(zzbfa zzbfaVar) throws IOException {
        String str = this.f8702c;
        if (str != null) {
            zzbfaVar.q(1, str);
        }
        Long l8 = this.f8703d;
        if (l8 != null) {
            zzbfaVar.t(2, l8.longValue());
        }
        Boolean bool = this.f8704e;
        if (bool != null) {
            zzbfaVar.r(3, bool.booleanValue());
        }
        super.d(zzbfaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    protected final int h() {
        int iH = super.h();
        String str = this.f8702c;
        if (str != null) {
            iH += zzbfa.s(1, str);
        }
        Long l8 = this.f8703d;
        if (l8 != null) {
            iH += zzbfa.l(2, l8.longValue());
        }
        Boolean bool = this.f8704e;
        if (bool == null) {
            return iH;
        }
        bool.booleanValue();
        return iH + zzbfa.i(3) + 1;
    }
}
