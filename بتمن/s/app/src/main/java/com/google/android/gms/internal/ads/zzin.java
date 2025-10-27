package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzin extends zzbfc<zzin> {

    /* renamed from: c, reason: collision with root package name */
    private Integer f9205c = null;

    /* renamed from: d, reason: collision with root package name */
    private zzis f9206d = null;

    public zzin() {
        this.f8631b = null;
        this.f8641a = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.ads.zzbfi
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public final zzin a(zzbez zzbezVar) throws IOException {
        while (true) {
            int iF = zzbezVar.f();
            if (iF == 0) {
                return this;
            }
            if (iF == 8) {
                int iA = zzbezVar.a();
                try {
                    this.f9205c = Integer.valueOf(zzia.a(zzbezVar.k()));
                } catch (IllegalArgumentException unused) {
                    zzbezVar.u(iA);
                    i(zzbezVar, iF);
                }
            } else if (iF == 18) {
                if (this.f9206d == null) {
                    this.f9206d = new zzis();
                }
                zzbezVar.d(this.f9206d);
            } else if (!super.i(zzbezVar, iF)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    public final void d(zzbfa zzbfaVar) throws IOException {
        Integer num = this.f9205c;
        if (num != null) {
            zzbfaVar.w(1, num.intValue());
        }
        zzis zzisVar = this.f9206d;
        if (zzisVar != null) {
            zzbfaVar.c(2, zzisVar);
        }
        super.d(zzbfaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    protected final int h() {
        int iH = super.h();
        Integer num = this.f9205c;
        if (num != null) {
            iH += zzbfa.x(1, num.intValue());
        }
        zzis zzisVar = this.f9206d;
        return zzisVar != null ? iH + zzbfa.g(2, zzisVar) : iH;
    }
}
