package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzih extends zzbfc<zzih> {

    /* renamed from: c, reason: collision with root package name */
    private Integer f9179c = null;

    /* renamed from: d, reason: collision with root package name */
    private zzit f9180d = null;

    /* renamed from: e, reason: collision with root package name */
    private String f9181e = null;

    /* renamed from: f, reason: collision with root package name */
    private String f9182f = null;

    public zzih() {
        this.f8631b = null;
        this.f8641a = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.ads.zzbfi
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public final zzih a(zzbez zzbezVar) throws IOException {
        while (true) {
            int iF = zzbezVar.f();
            if (iF == 0) {
                return this;
            }
            if (iF == 40) {
                int iA = zzbezVar.a();
                try {
                    int iK = zzbezVar.k();
                    if (iK < 0 || iK > 2) {
                        StringBuilder sb = new StringBuilder(40);
                        sb.append(iK);
                        sb.append(" is not a valid enum Platform");
                        throw new IllegalArgumentException(sb.toString());
                    }
                    this.f9179c = Integer.valueOf(iK);
                } catch (IllegalArgumentException unused) {
                    zzbezVar.u(iA);
                    i(zzbezVar, iF);
                }
            } else if (iF == 50) {
                if (this.f9180d == null) {
                    this.f9180d = new zzit();
                }
                zzbezVar.d(this.f9180d);
            } else if (iF == 58) {
                this.f9181e = zzbezVar.c();
            } else if (iF == 66) {
                this.f9182f = zzbezVar.c();
            } else if (!super.i(zzbezVar, iF)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    public final void d(zzbfa zzbfaVar) throws IOException {
        Integer num = this.f9179c;
        if (num != null) {
            zzbfaVar.w(5, num.intValue());
        }
        zzit zzitVar = this.f9180d;
        if (zzitVar != null) {
            zzbfaVar.c(6, zzitVar);
        }
        String str = this.f9181e;
        if (str != null) {
            zzbfaVar.q(7, str);
        }
        String str2 = this.f9182f;
        if (str2 != null) {
            zzbfaVar.q(8, str2);
        }
        super.d(zzbfaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    protected final int h() {
        int iH = super.h();
        Integer num = this.f9179c;
        if (num != null) {
            iH += zzbfa.x(5, num.intValue());
        }
        zzit zzitVar = this.f9180d;
        if (zzitVar != null) {
            iH += zzbfa.g(6, zzitVar);
        }
        String str = this.f9181e;
        if (str != null) {
            iH += zzbfa.s(7, str);
        }
        String str2 = this.f9182f;
        return str2 != null ? iH + zzbfa.s(8, str2) : iH;
    }
}
