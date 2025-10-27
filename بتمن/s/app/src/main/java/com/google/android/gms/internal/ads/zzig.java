package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzig extends zzbfc<zzig> {

    /* renamed from: c, reason: collision with root package name */
    public String f9171c = null;

    /* renamed from: d, reason: collision with root package name */
    private zzis f9172d = null;

    /* renamed from: e, reason: collision with root package name */
    private Integer f9173e = null;

    /* renamed from: f, reason: collision with root package name */
    public zzit f9174f = null;

    /* renamed from: g, reason: collision with root package name */
    private Integer f9175g = null;

    /* renamed from: h, reason: collision with root package name */
    private Integer f9176h = null;

    /* renamed from: i, reason: collision with root package name */
    private Integer f9177i = null;

    /* renamed from: j, reason: collision with root package name */
    private Integer f9178j = null;

    public zzig() {
        this.f8631b = null;
        this.f8641a = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.ads.zzbfi
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public final zzig a(zzbez zzbezVar) throws IOException {
        zzbfi zzbfiVar;
        while (true) {
            int iF = zzbezVar.f();
            if (iF == 0) {
                return this;
            }
            if (iF != 10) {
                if (iF == 18) {
                    if (this.f9172d == null) {
                        this.f9172d = new zzis();
                    }
                    zzbfiVar = this.f9172d;
                } else if (iF == 24) {
                    this.f9173e = Integer.valueOf(zzbezVar.k());
                } else if (iF == 34) {
                    if (this.f9174f == null) {
                        this.f9174f = new zzit();
                    }
                    zzbfiVar = this.f9174f;
                } else if (iF == 40) {
                    this.f9175g = Integer.valueOf(zzbezVar.k());
                } else if (iF == 48) {
                    zzbezVar.a();
                    this.f9176h = Integer.valueOf(zzia.a(zzbezVar.k()));
                } else if (iF == 56) {
                    zzbezVar.a();
                    this.f9177i = Integer.valueOf(zzia.a(zzbezVar.k()));
                } else if (iF == 64) {
                    int iA = zzbezVar.a();
                    try {
                        this.f9178j = Integer.valueOf(zzia.a(zzbezVar.k()));
                    } catch (IllegalArgumentException unused) {
                        zzbezVar.u(iA);
                        i(zzbezVar, iF);
                    }
                } else if (!super.i(zzbezVar, iF)) {
                    return this;
                }
                zzbezVar.d(zzbfiVar);
            } else {
                this.f9171c = zzbezVar.c();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    public final void d(zzbfa zzbfaVar) throws IOException {
        String str = this.f9171c;
        if (str != null) {
            zzbfaVar.q(1, str);
        }
        zzis zzisVar = this.f9172d;
        if (zzisVar != null) {
            zzbfaVar.c(2, zzisVar);
        }
        Integer num = this.f9173e;
        if (num != null) {
            zzbfaVar.w(3, num.intValue());
        }
        zzit zzitVar = this.f9174f;
        if (zzitVar != null) {
            zzbfaVar.c(4, zzitVar);
        }
        Integer num2 = this.f9175g;
        if (num2 != null) {
            zzbfaVar.w(5, num2.intValue());
        }
        Integer num3 = this.f9176h;
        if (num3 != null) {
            zzbfaVar.w(6, num3.intValue());
        }
        Integer num4 = this.f9177i;
        if (num4 != null) {
            zzbfaVar.w(7, num4.intValue());
        }
        Integer num5 = this.f9178j;
        if (num5 != null) {
            zzbfaVar.w(8, num5.intValue());
        }
        super.d(zzbfaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    protected final int h() {
        int iH = super.h();
        String str = this.f9171c;
        if (str != null) {
            iH += zzbfa.s(1, str);
        }
        zzis zzisVar = this.f9172d;
        if (zzisVar != null) {
            iH += zzbfa.g(2, zzisVar);
        }
        Integer num = this.f9173e;
        if (num != null) {
            iH += zzbfa.x(3, num.intValue());
        }
        zzit zzitVar = this.f9174f;
        if (zzitVar != null) {
            iH += zzbfa.g(4, zzitVar);
        }
        Integer num2 = this.f9175g;
        if (num2 != null) {
            iH += zzbfa.x(5, num2.intValue());
        }
        Integer num3 = this.f9176h;
        if (num3 != null) {
            iH += zzbfa.x(6, num3.intValue());
        }
        Integer num4 = this.f9177i;
        if (num4 != null) {
            iH += zzbfa.x(7, num4.intValue());
        }
        Integer num5 = this.f9178j;
        return num5 != null ? iH + zzbfa.x(8, num5.intValue()) : iH;
    }
}
