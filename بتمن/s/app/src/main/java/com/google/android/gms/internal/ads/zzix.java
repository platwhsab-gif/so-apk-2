package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzix extends zzbfc<zzix> {

    /* renamed from: c, reason: collision with root package name */
    private zzit f9253c = null;

    /* renamed from: d, reason: collision with root package name */
    private Integer f9254d = null;

    /* renamed from: e, reason: collision with root package name */
    private zziw f9255e = null;

    /* renamed from: f, reason: collision with root package name */
    private zzis f9256f = null;

    public zzix() {
        this.f8631b = null;
        this.f8641a = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.ads.zzbfi
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public final zzix a(zzbez zzbezVar) throws IOException {
        zzbfi zzbfiVar;
        while (true) {
            int iF = zzbezVar.f();
            if (iF == 0) {
                return this;
            }
            if (iF == 10) {
                if (this.f9253c == null) {
                    this.f9253c = new zzit();
                }
                zzbfiVar = this.f9253c;
            } else if (iF == 16) {
                int iA = zzbezVar.a();
                try {
                    this.f9254d = Integer.valueOf(zzia.a(zzbezVar.k()));
                } catch (IllegalArgumentException unused) {
                    zzbezVar.u(iA);
                    i(zzbezVar, iF);
                }
            } else if (iF == 26) {
                if (this.f9255e == null) {
                    this.f9255e = new zziw();
                }
                zzbfiVar = this.f9255e;
            } else if (iF == 34) {
                if (this.f9256f == null) {
                    this.f9256f = new zzis();
                }
                zzbfiVar = this.f9256f;
            } else if (!super.i(zzbezVar, iF)) {
                return this;
            }
            zzbezVar.d(zzbfiVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    public final void d(zzbfa zzbfaVar) throws IOException {
        zzit zzitVar = this.f9253c;
        if (zzitVar != null) {
            zzbfaVar.c(1, zzitVar);
        }
        Integer num = this.f9254d;
        if (num != null) {
            zzbfaVar.w(2, num.intValue());
        }
        zziw zziwVar = this.f9255e;
        if (zziwVar != null) {
            zzbfaVar.c(3, zziwVar);
        }
        zzis zzisVar = this.f9256f;
        if (zzisVar != null) {
            zzbfaVar.c(4, zzisVar);
        }
        super.d(zzbfaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    protected final int h() {
        int iH = super.h();
        zzit zzitVar = this.f9253c;
        if (zzitVar != null) {
            iH += zzbfa.g(1, zzitVar);
        }
        Integer num = this.f9254d;
        if (num != null) {
            iH += zzbfa.x(2, num.intValue());
        }
        zziw zziwVar = this.f9255e;
        if (zziwVar != null) {
            iH += zzbfa.g(3, zziwVar);
        }
        zzis zzisVar = this.f9256f;
        return zzisVar != null ? iH + zzbfa.g(4, zzisVar) : iH;
    }
}
