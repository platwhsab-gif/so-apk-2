package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zziz extends zzbfc<zziz> {

    /* renamed from: c, reason: collision with root package name */
    private Integer f9262c = null;

    /* renamed from: d, reason: collision with root package name */
    private zziw f9263d = null;

    /* renamed from: e, reason: collision with root package name */
    private zzis f9264e = null;

    public zziz() {
        this.f8631b = null;
        this.f8641a = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.ads.zzbfi
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public final zziz a(zzbez zzbezVar) throws IOException {
        zzbfi zzbfiVar;
        while (true) {
            int iF = zzbezVar.f();
            if (iF == 0) {
                return this;
            }
            if (iF != 8) {
                if (iF == 18) {
                    if (this.f9263d == null) {
                        this.f9263d = new zziw();
                    }
                    zzbfiVar = this.f9263d;
                } else if (iF == 26) {
                    if (this.f9264e == null) {
                        this.f9264e = new zzis();
                    }
                    zzbfiVar = this.f9264e;
                } else if (!super.i(zzbezVar, iF)) {
                    return this;
                }
                zzbezVar.d(zzbfiVar);
            } else {
                int iA = zzbezVar.a();
                try {
                    this.f9262c = Integer.valueOf(zzia.a(zzbezVar.k()));
                } catch (IllegalArgumentException unused) {
                    zzbezVar.u(iA);
                    i(zzbezVar, iF);
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    public final void d(zzbfa zzbfaVar) throws IOException {
        Integer num = this.f9262c;
        if (num != null) {
            zzbfaVar.w(1, num.intValue());
        }
        zziw zziwVar = this.f9263d;
        if (zziwVar != null) {
            zzbfaVar.c(2, zziwVar);
        }
        zzis zzisVar = this.f9264e;
        if (zzisVar != null) {
            zzbfaVar.c(3, zzisVar);
        }
        super.d(zzbfaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    protected final int h() {
        int iH = super.h();
        Integer num = this.f9262c;
        if (num != null) {
            iH += zzbfa.x(1, num.intValue());
        }
        zziw zziwVar = this.f9263d;
        if (zziwVar != null) {
            iH += zzbfa.g(2, zziwVar);
        }
        zzis zzisVar = this.f9264e;
        return zzisVar != null ? iH + zzbfa.g(3, zzisVar) : iH;
    }
}
