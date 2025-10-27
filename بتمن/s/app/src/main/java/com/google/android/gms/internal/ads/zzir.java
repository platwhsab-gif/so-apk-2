package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzir extends zzbfc<zzir> {

    /* renamed from: f, reason: collision with root package name */
    private static volatile zzir[] f9222f;

    /* renamed from: c, reason: collision with root package name */
    private String f9223c = null;

    /* renamed from: d, reason: collision with root package name */
    private Integer f9224d = null;

    /* renamed from: e, reason: collision with root package name */
    private zzis f9225e = null;

    public zzir() {
        this.f8631b = null;
        this.f8641a = -1;
    }

    public static zzir[] j() {
        if (f9222f == null) {
            synchronized (zzbfg.f8640c) {
                if (f9222f == null) {
                    f9222f = new zzir[0];
                }
            }
        }
        return f9222f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.ads.zzbfi
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public final zzir a(zzbez zzbezVar) throws IOException {
        while (true) {
            int iF = zzbezVar.f();
            if (iF == 0) {
                return this;
            }
            if (iF == 10) {
                this.f9223c = zzbezVar.c();
            } else if (iF == 16) {
                int iA = zzbezVar.a();
                try {
                    this.f9224d = Integer.valueOf(zzia.a(zzbezVar.k()));
                } catch (IllegalArgumentException unused) {
                    zzbezVar.u(iA);
                    i(zzbezVar, iF);
                }
            } else if (iF == 26) {
                if (this.f9225e == null) {
                    this.f9225e = new zzis();
                }
                zzbezVar.d(this.f9225e);
            } else if (!super.i(zzbezVar, iF)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    public final void d(zzbfa zzbfaVar) throws IOException {
        String str = this.f9223c;
        if (str != null) {
            zzbfaVar.q(1, str);
        }
        Integer num = this.f9224d;
        if (num != null) {
            zzbfaVar.w(2, num.intValue());
        }
        zzis zzisVar = this.f9225e;
        if (zzisVar != null) {
            zzbfaVar.c(3, zzisVar);
        }
        super.d(zzbfaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    protected final int h() {
        int iH = super.h();
        String str = this.f9223c;
        if (str != null) {
            iH += zzbfa.s(1, str);
        }
        Integer num = this.f9224d;
        if (num != null) {
            iH += zzbfa.x(2, num.intValue());
        }
        zzis zzisVar = this.f9225e;
        return zzisVar != null ? iH + zzbfa.g(3, zzisVar) : iH;
    }
}
