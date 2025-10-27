package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzio extends zzbfc<zzio> {

    /* renamed from: c, reason: collision with root package name */
    private Integer f9207c = null;

    /* renamed from: d, reason: collision with root package name */
    private Integer f9208d = null;

    /* renamed from: e, reason: collision with root package name */
    private Integer f9209e = null;

    /* renamed from: f, reason: collision with root package name */
    private Integer f9210f = null;

    /* renamed from: g, reason: collision with root package name */
    private Integer f9211g = null;

    /* renamed from: h, reason: collision with root package name */
    private Integer f9212h = null;

    /* renamed from: i, reason: collision with root package name */
    private Integer f9213i = null;

    /* renamed from: j, reason: collision with root package name */
    private Integer f9214j = null;

    /* renamed from: k, reason: collision with root package name */
    private Integer f9215k = null;

    /* renamed from: l, reason: collision with root package name */
    private Integer f9216l = null;

    /* renamed from: m, reason: collision with root package name */
    private zzip f9217m = null;

    public zzio() {
        this.f8631b = null;
        this.f8641a = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.ads.zzbfi
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public final zzio a(zzbez zzbezVar) throws IOException {
        while (true) {
            int iF = zzbezVar.f();
            switch (iF) {
                case 0:
                    return this;
                case 8:
                    zzbezVar.a();
                    this.f9207c = Integer.valueOf(zzia.a(zzbezVar.k()));
                    break;
                case 16:
                    int iA = zzbezVar.a();
                    try {
                        this.f9208d = Integer.valueOf(zzia.a(zzbezVar.k()));
                        break;
                    } catch (IllegalArgumentException unused) {
                        zzbezVar.u(iA);
                        i(zzbezVar, iF);
                        break;
                    }
                case 24:
                    this.f9209e = Integer.valueOf(zzbezVar.k());
                    break;
                case 32:
                    this.f9210f = Integer.valueOf(zzbezVar.k());
                    break;
                case 40:
                    this.f9211g = Integer.valueOf(zzbezVar.k());
                    break;
                case 48:
                    this.f9212h = Integer.valueOf(zzbezVar.k());
                    break;
                case 56:
                    this.f9213i = Integer.valueOf(zzbezVar.k());
                    break;
                case 64:
                    this.f9214j = Integer.valueOf(zzbezVar.k());
                    break;
                case 72:
                    this.f9215k = Integer.valueOf(zzbezVar.k());
                    break;
                case 80:
                    this.f9216l = Integer.valueOf(zzbezVar.k());
                    break;
                case 90:
                    if (this.f9217m == null) {
                        this.f9217m = new zzip();
                    }
                    zzbezVar.d(this.f9217m);
                    break;
                default:
                    if (!super.i(zzbezVar, iF)) {
                        return this;
                    }
                    break;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    public final void d(zzbfa zzbfaVar) throws IOException {
        Integer num = this.f9207c;
        if (num != null) {
            zzbfaVar.w(1, num.intValue());
        }
        Integer num2 = this.f9208d;
        if (num2 != null) {
            zzbfaVar.w(2, num2.intValue());
        }
        Integer num3 = this.f9209e;
        if (num3 != null) {
            zzbfaVar.w(3, num3.intValue());
        }
        Integer num4 = this.f9210f;
        if (num4 != null) {
            zzbfaVar.w(4, num4.intValue());
        }
        Integer num5 = this.f9211g;
        if (num5 != null) {
            zzbfaVar.w(5, num5.intValue());
        }
        Integer num6 = this.f9212h;
        if (num6 != null) {
            zzbfaVar.w(6, num6.intValue());
        }
        Integer num7 = this.f9213i;
        if (num7 != null) {
            zzbfaVar.w(7, num7.intValue());
        }
        Integer num8 = this.f9214j;
        if (num8 != null) {
            zzbfaVar.w(8, num8.intValue());
        }
        Integer num9 = this.f9215k;
        if (num9 != null) {
            zzbfaVar.w(9, num9.intValue());
        }
        Integer num10 = this.f9216l;
        if (num10 != null) {
            zzbfaVar.w(10, num10.intValue());
        }
        zzip zzipVar = this.f9217m;
        if (zzipVar != null) {
            zzbfaVar.c(11, zzipVar);
        }
        super.d(zzbfaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    protected final int h() {
        int iH = super.h();
        Integer num = this.f9207c;
        if (num != null) {
            iH += zzbfa.x(1, num.intValue());
        }
        Integer num2 = this.f9208d;
        if (num2 != null) {
            iH += zzbfa.x(2, num2.intValue());
        }
        Integer num3 = this.f9209e;
        if (num3 != null) {
            iH += zzbfa.x(3, num3.intValue());
        }
        Integer num4 = this.f9210f;
        if (num4 != null) {
            iH += zzbfa.x(4, num4.intValue());
        }
        Integer num5 = this.f9211g;
        if (num5 != null) {
            iH += zzbfa.x(5, num5.intValue());
        }
        Integer num6 = this.f9212h;
        if (num6 != null) {
            iH += zzbfa.x(6, num6.intValue());
        }
        Integer num7 = this.f9213i;
        if (num7 != null) {
            iH += zzbfa.x(7, num7.intValue());
        }
        Integer num8 = this.f9214j;
        if (num8 != null) {
            iH += zzbfa.x(8, num8.intValue());
        }
        Integer num9 = this.f9215k;
        if (num9 != null) {
            iH += zzbfa.x(9, num9.intValue());
        }
        Integer num10 = this.f9216l;
        if (num10 != null) {
            iH += zzbfa.x(10, num10.intValue());
        }
        zzip zzipVar = this.f9217m;
        return zzipVar != null ? iH + zzbfa.g(11, zzipVar) : iH;
    }
}
