package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zziw extends zzbfc<zziw> {

    /* renamed from: c, reason: collision with root package name */
    private Integer f9252c = null;

    public zziw() {
        this.f8631b = null;
        this.f8641a = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.ads.zzbfi
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public final zziw a(zzbez zzbezVar) throws IOException {
        while (true) {
            int iF = zzbezVar.f();
            if (iF == 0) {
                return this;
            }
            if (iF == 8) {
                int iA = zzbezVar.a();
                try {
                    int iK = zzbezVar.k();
                    if (iK < 0 || iK > 3) {
                        StringBuilder sb = new StringBuilder(46);
                        sb.append(iK);
                        sb.append(" is not a valid enum VideoErrorCode");
                        throw new IllegalArgumentException(sb.toString());
                    }
                    this.f9252c = Integer.valueOf(iK);
                } catch (IllegalArgumentException unused) {
                    zzbezVar.u(iA);
                    i(zzbezVar, iF);
                }
            } else if (!super.i(zzbezVar, iF)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    public final void d(zzbfa zzbfaVar) throws IOException {
        Integer num = this.f9252c;
        if (num != null) {
            zzbfaVar.w(1, num.intValue());
        }
        super.d(zzbfaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    protected final int h() {
        int iH = super.h();
        Integer num = this.f9252c;
        return num != null ? iH + zzbfa.x(1, num.intValue()) : iH;
    }
}
