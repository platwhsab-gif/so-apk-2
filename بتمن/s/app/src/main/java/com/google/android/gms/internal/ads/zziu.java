package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zziu extends zzbfc<zziu> {

    /* renamed from: s, reason: collision with root package name */
    private static volatile zziu[] f9232s;

    /* renamed from: c, reason: collision with root package name */
    private zziy f9233c = null;

    /* renamed from: d, reason: collision with root package name */
    private zzja f9234d = null;

    /* renamed from: e, reason: collision with root package name */
    private zzjb f9235e = null;

    /* renamed from: f, reason: collision with root package name */
    private zzjc f9236f = null;

    /* renamed from: g, reason: collision with root package name */
    private zziv f9237g = null;

    /* renamed from: h, reason: collision with root package name */
    private zziz f9238h = null;

    /* renamed from: i, reason: collision with root package name */
    private zzix f9239i = null;

    /* renamed from: j, reason: collision with root package name */
    private Integer f9240j = null;

    /* renamed from: k, reason: collision with root package name */
    private Integer f9241k = null;

    /* renamed from: l, reason: collision with root package name */
    private zzis f9242l = null;

    /* renamed from: m, reason: collision with root package name */
    private Integer f9243m = null;

    /* renamed from: n, reason: collision with root package name */
    private Integer f9244n = null;

    /* renamed from: o, reason: collision with root package name */
    private Integer f9245o = null;

    /* renamed from: p, reason: collision with root package name */
    private Integer f9246p = null;

    /* renamed from: q, reason: collision with root package name */
    private Integer f9247q = null;

    /* renamed from: r, reason: collision with root package name */
    private Long f9248r = null;

    public zziu() {
        this.f8631b = null;
        this.f8641a = -1;
    }

    public static zziu[] j() {
        if (f9232s == null) {
            synchronized (zzbfg.f8640c) {
                if (f9232s == null) {
                    f9232s = new zziu[0];
                }
            }
        }
        return f9232s;
    }

    @Override // com.google.android.gms.internal.ads.zzbfi
    public final /* synthetic */ zzbfi a(zzbez zzbezVar) throws IOException {
        zzbfi zzbfiVar;
        while (true) {
            int iF = zzbezVar.f();
            switch (iF) {
                case 0:
                    return this;
                case 42:
                    if (this.f9233c == null) {
                        this.f9233c = new zziy();
                    }
                    zzbfiVar = this.f9233c;
                    break;
                case 50:
                    if (this.f9234d == null) {
                        this.f9234d = new zzja();
                    }
                    zzbfiVar = this.f9234d;
                    break;
                case 58:
                    if (this.f9235e == null) {
                        this.f9235e = new zzjb();
                    }
                    zzbfiVar = this.f9235e;
                    break;
                case 66:
                    if (this.f9236f == null) {
                        this.f9236f = new zzjc();
                    }
                    zzbfiVar = this.f9236f;
                    break;
                case 74:
                    if (this.f9237g == null) {
                        this.f9237g = new zziv();
                    }
                    zzbfiVar = this.f9237g;
                    break;
                case 82:
                    if (this.f9238h == null) {
                        this.f9238h = new zziz();
                    }
                    zzbfiVar = this.f9238h;
                    break;
                case 90:
                    if (this.f9239i == null) {
                        this.f9239i = new zzix();
                    }
                    zzbfiVar = this.f9239i;
                    break;
                case 96:
                    this.f9240j = Integer.valueOf(zzbezVar.k());
                    continue;
                case 104:
                    this.f9241k = Integer.valueOf(zzbezVar.k());
                    continue;
                case 114:
                    if (this.f9242l == null) {
                        this.f9242l = new zzis();
                    }
                    zzbfiVar = this.f9242l;
                    break;
                case 120:
                    this.f9243m = Integer.valueOf(zzbezVar.k());
                    continue;
                case 128:
                    this.f9244n = Integer.valueOf(zzbezVar.k());
                    continue;
                case 136:
                    this.f9245o = Integer.valueOf(zzbezVar.k());
                    continue;
                case 144:
                    this.f9246p = Integer.valueOf(zzbezVar.k());
                    continue;
                case 152:
                    this.f9247q = Integer.valueOf(zzbezVar.k());
                    continue;
                case 160:
                    this.f9248r = Long.valueOf(zzbezVar.l());
                    continue;
                default:
                    if (!super.i(zzbezVar, iF)) {
                        return this;
                    }
                    continue;
            }
            zzbezVar.d(zzbfiVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    public final void d(zzbfa zzbfaVar) throws IOException {
        zziy zziyVar = this.f9233c;
        if (zziyVar != null) {
            zzbfaVar.c(5, zziyVar);
        }
        zzja zzjaVar = this.f9234d;
        if (zzjaVar != null) {
            zzbfaVar.c(6, zzjaVar);
        }
        zzjb zzjbVar = this.f9235e;
        if (zzjbVar != null) {
            zzbfaVar.c(7, zzjbVar);
        }
        zzjc zzjcVar = this.f9236f;
        if (zzjcVar != null) {
            zzbfaVar.c(8, zzjcVar);
        }
        zziv zzivVar = this.f9237g;
        if (zzivVar != null) {
            zzbfaVar.c(9, zzivVar);
        }
        zziz zzizVar = this.f9238h;
        if (zzizVar != null) {
            zzbfaVar.c(10, zzizVar);
        }
        zzix zzixVar = this.f9239i;
        if (zzixVar != null) {
            zzbfaVar.c(11, zzixVar);
        }
        Integer num = this.f9240j;
        if (num != null) {
            zzbfaVar.w(12, num.intValue());
        }
        Integer num2 = this.f9241k;
        if (num2 != null) {
            zzbfaVar.w(13, num2.intValue());
        }
        zzis zzisVar = this.f9242l;
        if (zzisVar != null) {
            zzbfaVar.c(14, zzisVar);
        }
        Integer num3 = this.f9243m;
        if (num3 != null) {
            zzbfaVar.w(15, num3.intValue());
        }
        Integer num4 = this.f9244n;
        if (num4 != null) {
            zzbfaVar.w(16, num4.intValue());
        }
        Integer num5 = this.f9245o;
        if (num5 != null) {
            zzbfaVar.w(17, num5.intValue());
        }
        Integer num6 = this.f9246p;
        if (num6 != null) {
            zzbfaVar.w(18, num6.intValue());
        }
        Integer num7 = this.f9247q;
        if (num7 != null) {
            zzbfaVar.w(19, num7.intValue());
        }
        Long l8 = this.f9248r;
        if (l8 != null) {
            zzbfaVar.b(20, l8.longValue());
        }
        super.d(zzbfaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    protected final int h() {
        int iH = super.h();
        zziy zziyVar = this.f9233c;
        if (zziyVar != null) {
            iH += zzbfa.g(5, zziyVar);
        }
        zzja zzjaVar = this.f9234d;
        if (zzjaVar != null) {
            iH += zzbfa.g(6, zzjaVar);
        }
        zzjb zzjbVar = this.f9235e;
        if (zzjbVar != null) {
            iH += zzbfa.g(7, zzjbVar);
        }
        zzjc zzjcVar = this.f9236f;
        if (zzjcVar != null) {
            iH += zzbfa.g(8, zzjcVar);
        }
        zziv zzivVar = this.f9237g;
        if (zzivVar != null) {
            iH += zzbfa.g(9, zzivVar);
        }
        zziz zzizVar = this.f9238h;
        if (zzizVar != null) {
            iH += zzbfa.g(10, zzizVar);
        }
        zzix zzixVar = this.f9239i;
        if (zzixVar != null) {
            iH += zzbfa.g(11, zzixVar);
        }
        Integer num = this.f9240j;
        if (num != null) {
            iH += zzbfa.x(12, num.intValue());
        }
        Integer num2 = this.f9241k;
        if (num2 != null) {
            iH += zzbfa.x(13, num2.intValue());
        }
        zzis zzisVar = this.f9242l;
        if (zzisVar != null) {
            iH += zzbfa.g(14, zzisVar);
        }
        Integer num3 = this.f9243m;
        if (num3 != null) {
            iH += zzbfa.x(15, num3.intValue());
        }
        Integer num4 = this.f9244n;
        if (num4 != null) {
            iH += zzbfa.x(16, num4.intValue());
        }
        Integer num5 = this.f9245o;
        if (num5 != null) {
            iH += zzbfa.x(17, num5.intValue());
        }
        Integer num6 = this.f9246p;
        if (num6 != null) {
            iH += zzbfa.x(18, num6.intValue());
        }
        Integer num7 = this.f9247q;
        if (num7 != null) {
            iH += zzbfa.x(19, num7.intValue());
        }
        Long l8 = this.f9248r;
        return l8 != null ? iH + zzbfa.o(20, l8.longValue()) : iH;
    }
}
