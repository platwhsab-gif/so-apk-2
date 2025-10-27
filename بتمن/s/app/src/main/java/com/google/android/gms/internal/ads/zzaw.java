package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzaw extends zzbfc<zzaw> {

    /* renamed from: c, reason: collision with root package name */
    public String f8409c = null;

    /* renamed from: d, reason: collision with root package name */
    public Long f8410d = null;

    /* renamed from: e, reason: collision with root package name */
    private String f8411e = null;

    /* renamed from: f, reason: collision with root package name */
    private String f8412f = null;

    /* renamed from: g, reason: collision with root package name */
    private String f8413g = null;

    /* renamed from: h, reason: collision with root package name */
    private Long f8414h = null;

    /* renamed from: i, reason: collision with root package name */
    private Long f8415i = null;

    /* renamed from: j, reason: collision with root package name */
    private String f8416j = null;

    /* renamed from: k, reason: collision with root package name */
    private Long f8417k = null;

    /* renamed from: l, reason: collision with root package name */
    private String f8418l = null;

    public zzaw() {
        this.f8641a = -1;
    }

    @Override // com.google.android.gms.internal.ads.zzbfi
    public final /* synthetic */ zzbfi a(zzbez zzbezVar) throws IOException {
        while (true) {
            int iF = zzbezVar.f();
            switch (iF) {
                case 0:
                    return this;
                case 10:
                    this.f8409c = zzbezVar.c();
                    break;
                case 16:
                    this.f8410d = Long.valueOf(zzbezVar.l());
                    break;
                case 26:
                    this.f8411e = zzbezVar.c();
                    break;
                case 34:
                    this.f8412f = zzbezVar.c();
                    break;
                case 42:
                    this.f8413g = zzbezVar.c();
                    break;
                case 48:
                    this.f8414h = Long.valueOf(zzbezVar.l());
                    break;
                case 56:
                    this.f8415i = Long.valueOf(zzbezVar.l());
                    break;
                case 66:
                    this.f8416j = zzbezVar.c();
                    break;
                case 72:
                    this.f8417k = Long.valueOf(zzbezVar.l());
                    break;
                case 82:
                    this.f8418l = zzbezVar.c();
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
        String str = this.f8409c;
        if (str != null) {
            zzbfaVar.q(1, str);
        }
        Long l8 = this.f8410d;
        if (l8 != null) {
            zzbfaVar.t(2, l8.longValue());
        }
        String str2 = this.f8411e;
        if (str2 != null) {
            zzbfaVar.q(3, str2);
        }
        String str3 = this.f8412f;
        if (str3 != null) {
            zzbfaVar.q(4, str3);
        }
        String str4 = this.f8413g;
        if (str4 != null) {
            zzbfaVar.q(5, str4);
        }
        Long l9 = this.f8414h;
        if (l9 != null) {
            zzbfaVar.t(6, l9.longValue());
        }
        Long l10 = this.f8415i;
        if (l10 != null) {
            zzbfaVar.t(7, l10.longValue());
        }
        String str5 = this.f8416j;
        if (str5 != null) {
            zzbfaVar.q(8, str5);
        }
        Long l11 = this.f8417k;
        if (l11 != null) {
            zzbfaVar.t(9, l11.longValue());
        }
        String str6 = this.f8418l;
        if (str6 != null) {
            zzbfaVar.q(10, str6);
        }
        super.d(zzbfaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    protected final int h() {
        int iH = super.h();
        String str = this.f8409c;
        if (str != null) {
            iH += zzbfa.s(1, str);
        }
        Long l8 = this.f8410d;
        if (l8 != null) {
            iH += zzbfa.l(2, l8.longValue());
        }
        String str2 = this.f8411e;
        if (str2 != null) {
            iH += zzbfa.s(3, str2);
        }
        String str3 = this.f8412f;
        if (str3 != null) {
            iH += zzbfa.s(4, str3);
        }
        String str4 = this.f8413g;
        if (str4 != null) {
            iH += zzbfa.s(5, str4);
        }
        Long l9 = this.f8414h;
        if (l9 != null) {
            iH += zzbfa.l(6, l9.longValue());
        }
        Long l10 = this.f8415i;
        if (l10 != null) {
            iH += zzbfa.l(7, l10.longValue());
        }
        String str5 = this.f8416j;
        if (str5 != null) {
            iH += zzbfa.s(8, str5);
        }
        Long l11 = this.f8417k;
        if (l11 != null) {
            iH += zzbfa.l(9, l11.longValue());
        }
        String str6 = this.f8418l;
        return str6 != null ? iH + zzbfa.s(10, str6) : iH;
    }
}
