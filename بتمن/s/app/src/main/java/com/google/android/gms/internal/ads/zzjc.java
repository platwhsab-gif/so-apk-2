package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzjc extends zzbfc<zzjc> {

    /* renamed from: c, reason: collision with root package name */
    private Integer f9274c = null;

    /* renamed from: d, reason: collision with root package name */
    private zziw f9275d = null;

    public zzjc() {
        this.f8631b = null;
        this.f8641a = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.ads.zzbfi
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public final zzjc a(zzbez zzbezVar) throws IOException {
        while (true) {
            int iF = zzbezVar.f();
            if (iF == 0) {
                return this;
            }
            if (iF == 8) {
                int iA = zzbezVar.a();
                try {
                    this.f9274c = Integer.valueOf(zzia.a(zzbezVar.k()));
                } catch (IllegalArgumentException unused) {
                    zzbezVar.u(iA);
                    i(zzbezVar, iF);
                }
            } else if (iF == 18) {
                if (this.f9275d == null) {
                    this.f9275d = new zziw();
                }
                zzbezVar.d(this.f9275d);
            } else if (!super.i(zzbezVar, iF)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    public final void d(zzbfa zzbfaVar) throws IOException {
        Integer num = this.f9274c;
        if (num != null) {
            zzbfaVar.w(1, num.intValue());
        }
        zziw zziwVar = this.f9275d;
        if (zziwVar != null) {
            zzbfaVar.c(2, zziwVar);
        }
        super.d(zzbfaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    protected final int h() {
        int iH = super.h();
        Integer num = this.f9274c;
        if (num != null) {
            iH += zzbfa.x(1, num.intValue());
        }
        zziw zziwVar = this.f9275d;
        return zziwVar != null ? iH + zzbfa.g(2, zziwVar) : iH;
    }
}
