package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzbc extends zzbfc<zzbc> {

    /* renamed from: c, reason: collision with root package name */
    private Long f8585c = null;

    /* renamed from: d, reason: collision with root package name */
    private Long f8586d = null;

    /* renamed from: e, reason: collision with root package name */
    public Long f8587e = null;

    /* renamed from: f, reason: collision with root package name */
    public Long f8588f = null;

    /* renamed from: g, reason: collision with root package name */
    public Long f8589g = null;

    public zzbc() {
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
                this.f8585c = Long.valueOf(zzbezVar.l());
            } else if (iF == 16) {
                this.f8586d = Long.valueOf(zzbezVar.l());
            } else if (iF == 24) {
                this.f8587e = Long.valueOf(zzbezVar.l());
            } else if (iF == 32) {
                this.f8588f = Long.valueOf(zzbezVar.l());
            } else if (iF == 40) {
                this.f8589g = Long.valueOf(zzbezVar.l());
            } else if (!super.i(zzbezVar, iF)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    public final void d(zzbfa zzbfaVar) throws IOException {
        Long l8 = this.f8585c;
        if (l8 != null) {
            zzbfaVar.t(1, l8.longValue());
        }
        Long l9 = this.f8586d;
        if (l9 != null) {
            zzbfaVar.t(2, l9.longValue());
        }
        Long l10 = this.f8587e;
        if (l10 != null) {
            zzbfaVar.t(3, l10.longValue());
        }
        Long l11 = this.f8588f;
        if (l11 != null) {
            zzbfaVar.t(4, l11.longValue());
        }
        Long l12 = this.f8589g;
        if (l12 != null) {
            zzbfaVar.t(5, l12.longValue());
        }
        super.d(zzbfaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    protected final int h() {
        int iH = super.h();
        Long l8 = this.f8585c;
        if (l8 != null) {
            iH += zzbfa.l(1, l8.longValue());
        }
        Long l9 = this.f8586d;
        if (l9 != null) {
            iH += zzbfa.l(2, l9.longValue());
        }
        Long l10 = this.f8587e;
        if (l10 != null) {
            iH += zzbfa.l(3, l10.longValue());
        }
        Long l11 = this.f8588f;
        if (l11 != null) {
            iH += zzbfa.l(4, l11.longValue());
        }
        Long l12 = this.f8589g;
        return l12 != null ? iH + zzbfa.l(5, l12.longValue()) : iH;
    }
}
