package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzbb extends zzbfc<zzbb> {

    /* renamed from: x, reason: collision with root package name */
    private static volatile zzbb[] f8536x;

    /* renamed from: i, reason: collision with root package name */
    public Integer f8543i;

    /* renamed from: m, reason: collision with root package name */
    public Integer f8547m;

    /* renamed from: c, reason: collision with root package name */
    public Long f8537c = null;

    /* renamed from: d, reason: collision with root package name */
    public Long f8538d = null;

    /* renamed from: e, reason: collision with root package name */
    public Long f8539e = null;

    /* renamed from: f, reason: collision with root package name */
    public Long f8540f = null;

    /* renamed from: g, reason: collision with root package name */
    public Long f8541g = null;

    /* renamed from: h, reason: collision with root package name */
    public Long f8542h = null;

    /* renamed from: j, reason: collision with root package name */
    public Long f8544j = null;

    /* renamed from: k, reason: collision with root package name */
    public Long f8545k = null;

    /* renamed from: l, reason: collision with root package name */
    public Long f8546l = null;

    /* renamed from: n, reason: collision with root package name */
    public Long f8548n = null;

    /* renamed from: o, reason: collision with root package name */
    public Long f8549o = null;

    /* renamed from: p, reason: collision with root package name */
    public Long f8550p = null;

    /* renamed from: q, reason: collision with root package name */
    public Long f8551q = null;

    /* renamed from: r, reason: collision with root package name */
    public Long f8552r = null;

    /* renamed from: s, reason: collision with root package name */
    public Long f8553s = null;

    /* renamed from: t, reason: collision with root package name */
    public Long f8554t = null;

    /* renamed from: u, reason: collision with root package name */
    public Long f8555u = null;

    /* renamed from: v, reason: collision with root package name */
    private Long f8556v = null;

    /* renamed from: w, reason: collision with root package name */
    private Long f8557w = null;

    public zzbb() {
        this.f8641a = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.ads.zzbfi
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public final zzbb a(zzbez zzbezVar) throws IOException {
        while (true) {
            int iF = zzbezVar.f();
            switch (iF) {
                case 0:
                    return this;
                case 8:
                    this.f8537c = Long.valueOf(zzbezVar.l());
                    break;
                case 16:
                    this.f8538d = Long.valueOf(zzbezVar.l());
                    break;
                case 24:
                    this.f8539e = Long.valueOf(zzbezVar.l());
                    break;
                case 32:
                    this.f8540f = Long.valueOf(zzbezVar.l());
                    break;
                case 40:
                    this.f8541g = Long.valueOf(zzbezVar.l());
                    break;
                case 48:
                    this.f8542h = Long.valueOf(zzbezVar.l());
                    break;
                case 56:
                    zzbezVar.a();
                    this.f8543i = Integer.valueOf(zzaz.a(zzbezVar.k()));
                    break;
                case 64:
                    this.f8544j = Long.valueOf(zzbezVar.l());
                    break;
                case 72:
                    this.f8545k = Long.valueOf(zzbezVar.l());
                    break;
                case 80:
                    this.f8546l = Long.valueOf(zzbezVar.l());
                    break;
                case 88:
                    int iA = zzbezVar.a();
                    try {
                        this.f8547m = Integer.valueOf(zzaz.a(zzbezVar.k()));
                        break;
                    } catch (IllegalArgumentException unused) {
                        zzbezVar.u(iA);
                        i(zzbezVar, iF);
                        break;
                    }
                case 96:
                    this.f8548n = Long.valueOf(zzbezVar.l());
                    break;
                case 104:
                    this.f8549o = Long.valueOf(zzbezVar.l());
                    break;
                case 112:
                    this.f8550p = Long.valueOf(zzbezVar.l());
                    break;
                case 120:
                    this.f8551q = Long.valueOf(zzbezVar.l());
                    break;
                case 128:
                    this.f8552r = Long.valueOf(zzbezVar.l());
                    break;
                case 136:
                    this.f8553s = Long.valueOf(zzbezVar.l());
                    break;
                case 144:
                    this.f8554t = Long.valueOf(zzbezVar.l());
                    break;
                case 152:
                    this.f8555u = Long.valueOf(zzbezVar.l());
                    break;
                case 160:
                    this.f8556v = Long.valueOf(zzbezVar.l());
                    break;
                case 168:
                    this.f8557w = Long.valueOf(zzbezVar.l());
                    break;
                default:
                    if (!super.i(zzbezVar, iF)) {
                        return this;
                    }
                    break;
            }
        }
    }

    public static zzbb[] k() {
        if (f8536x == null) {
            synchronized (zzbfg.f8640c) {
                if (f8536x == null) {
                    f8536x = new zzbb[0];
                }
            }
        }
        return f8536x;
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    public final void d(zzbfa zzbfaVar) throws IOException {
        Long l8 = this.f8537c;
        if (l8 != null) {
            zzbfaVar.t(1, l8.longValue());
        }
        Long l9 = this.f8538d;
        if (l9 != null) {
            zzbfaVar.t(2, l9.longValue());
        }
        Long l10 = this.f8539e;
        if (l10 != null) {
            zzbfaVar.t(3, l10.longValue());
        }
        Long l11 = this.f8540f;
        if (l11 != null) {
            zzbfaVar.t(4, l11.longValue());
        }
        Long l12 = this.f8541g;
        if (l12 != null) {
            zzbfaVar.t(5, l12.longValue());
        }
        Long l13 = this.f8542h;
        if (l13 != null) {
            zzbfaVar.t(6, l13.longValue());
        }
        Integer num = this.f8543i;
        if (num != null) {
            zzbfaVar.w(7, num.intValue());
        }
        Long l14 = this.f8544j;
        if (l14 != null) {
            zzbfaVar.t(8, l14.longValue());
        }
        Long l15 = this.f8545k;
        if (l15 != null) {
            zzbfaVar.t(9, l15.longValue());
        }
        Long l16 = this.f8546l;
        if (l16 != null) {
            zzbfaVar.t(10, l16.longValue());
        }
        Integer num2 = this.f8547m;
        if (num2 != null) {
            zzbfaVar.w(11, num2.intValue());
        }
        Long l17 = this.f8548n;
        if (l17 != null) {
            zzbfaVar.t(12, l17.longValue());
        }
        Long l18 = this.f8549o;
        if (l18 != null) {
            zzbfaVar.t(13, l18.longValue());
        }
        Long l19 = this.f8550p;
        if (l19 != null) {
            zzbfaVar.t(14, l19.longValue());
        }
        Long l20 = this.f8551q;
        if (l20 != null) {
            zzbfaVar.t(15, l20.longValue());
        }
        Long l21 = this.f8552r;
        if (l21 != null) {
            zzbfaVar.t(16, l21.longValue());
        }
        Long l22 = this.f8553s;
        if (l22 != null) {
            zzbfaVar.t(17, l22.longValue());
        }
        Long l23 = this.f8554t;
        if (l23 != null) {
            zzbfaVar.t(18, l23.longValue());
        }
        Long l24 = this.f8555u;
        if (l24 != null) {
            zzbfaVar.t(19, l24.longValue());
        }
        Long l25 = this.f8556v;
        if (l25 != null) {
            zzbfaVar.t(20, l25.longValue());
        }
        Long l26 = this.f8557w;
        if (l26 != null) {
            zzbfaVar.t(21, l26.longValue());
        }
        super.d(zzbfaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    protected final int h() {
        int iH = super.h();
        Long l8 = this.f8537c;
        if (l8 != null) {
            iH += zzbfa.l(1, l8.longValue());
        }
        Long l9 = this.f8538d;
        if (l9 != null) {
            iH += zzbfa.l(2, l9.longValue());
        }
        Long l10 = this.f8539e;
        if (l10 != null) {
            iH += zzbfa.l(3, l10.longValue());
        }
        Long l11 = this.f8540f;
        if (l11 != null) {
            iH += zzbfa.l(4, l11.longValue());
        }
        Long l12 = this.f8541g;
        if (l12 != null) {
            iH += zzbfa.l(5, l12.longValue());
        }
        Long l13 = this.f8542h;
        if (l13 != null) {
            iH += zzbfa.l(6, l13.longValue());
        }
        Integer num = this.f8543i;
        if (num != null) {
            iH += zzbfa.x(7, num.intValue());
        }
        Long l14 = this.f8544j;
        if (l14 != null) {
            iH += zzbfa.l(8, l14.longValue());
        }
        Long l15 = this.f8545k;
        if (l15 != null) {
            iH += zzbfa.l(9, l15.longValue());
        }
        Long l16 = this.f8546l;
        if (l16 != null) {
            iH += zzbfa.l(10, l16.longValue());
        }
        Integer num2 = this.f8547m;
        if (num2 != null) {
            iH += zzbfa.x(11, num2.intValue());
        }
        Long l17 = this.f8548n;
        if (l17 != null) {
            iH += zzbfa.l(12, l17.longValue());
        }
        Long l18 = this.f8549o;
        if (l18 != null) {
            iH += zzbfa.l(13, l18.longValue());
        }
        Long l19 = this.f8550p;
        if (l19 != null) {
            iH += zzbfa.l(14, l19.longValue());
        }
        Long l20 = this.f8551q;
        if (l20 != null) {
            iH += zzbfa.l(15, l20.longValue());
        }
        Long l21 = this.f8552r;
        if (l21 != null) {
            iH += zzbfa.l(16, l21.longValue());
        }
        Long l22 = this.f8553s;
        if (l22 != null) {
            iH += zzbfa.l(17, l22.longValue());
        }
        Long l23 = this.f8554t;
        if (l23 != null) {
            iH += zzbfa.l(18, l23.longValue());
        }
        Long l24 = this.f8555u;
        if (l24 != null) {
            iH += zzbfa.l(19, l24.longValue());
        }
        Long l25 = this.f8556v;
        if (l25 != null) {
            iH += zzbfa.l(20, l25.longValue());
        }
        Long l26 = this.f8557w;
        return l26 != null ? iH + zzbfa.l(21, l26.longValue()) : iH;
    }
}
