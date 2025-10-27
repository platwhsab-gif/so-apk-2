package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzay extends zzbfc<zzay> {

    /* renamed from: c, reason: collision with root package name */
    public String f8419c;

    /* renamed from: d, reason: collision with root package name */
    private String f8420d;

    /* renamed from: e, reason: collision with root package name */
    private String f8421e;

    /* renamed from: f, reason: collision with root package name */
    private String f8422f;

    /* renamed from: g, reason: collision with root package name */
    private String f8423g;

    @Override // com.google.android.gms.internal.ads.zzbfi
    public final /* synthetic */ zzbfi a(zzbez zzbezVar) throws IOException {
        while (true) {
            int iF = zzbezVar.f();
            if (iF == 0) {
                return this;
            }
            if (iF == 10) {
                this.f8419c = zzbezVar.c();
            } else if (iF == 18) {
                this.f8420d = zzbezVar.c();
            } else if (iF == 26) {
                this.f8421e = zzbezVar.c();
            } else if (iF == 34) {
                this.f8422f = zzbezVar.c();
            } else if (iF == 42) {
                this.f8423g = zzbezVar.c();
            } else if (!super.i(zzbezVar, iF)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    public final void d(zzbfa zzbfaVar) throws IOException {
        String str = this.f8419c;
        if (str != null) {
            zzbfaVar.q(1, str);
        }
        String str2 = this.f8420d;
        if (str2 != null) {
            zzbfaVar.q(2, str2);
        }
        String str3 = this.f8421e;
        if (str3 != null) {
            zzbfaVar.q(3, str3);
        }
        String str4 = this.f8422f;
        if (str4 != null) {
            zzbfaVar.q(4, str4);
        }
        String str5 = this.f8423g;
        if (str5 != null) {
            zzbfaVar.q(5, str5);
        }
        super.d(zzbfaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    protected final int h() {
        int iH = super.h();
        String str = this.f8419c;
        if (str != null) {
            iH += zzbfa.s(1, str);
        }
        String str2 = this.f8420d;
        if (str2 != null) {
            iH += zzbfa.s(2, str2);
        }
        String str3 = this.f8421e;
        if (str3 != null) {
            iH += zzbfa.s(3, str3);
        }
        String str4 = this.f8422f;
        if (str4 != null) {
            iH += zzbfa.s(4, str4);
        }
        String str5 = this.f8423g;
        return str5 != null ? iH + zzbfa.s(5, str5) : iH;
    }
}
