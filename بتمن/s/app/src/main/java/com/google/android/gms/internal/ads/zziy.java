package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zziy extends zzbfc<zziy> {

    /* renamed from: c, reason: collision with root package name */
    private Integer f9257c = null;

    /* renamed from: d, reason: collision with root package name */
    private zziw f9258d = null;

    /* renamed from: e, reason: collision with root package name */
    private Integer f9259e = null;

    /* renamed from: f, reason: collision with root package name */
    private Integer f9260f = null;

    /* renamed from: g, reason: collision with root package name */
    private Integer f9261g = null;

    public zziy() {
        this.f8631b = null;
        this.f8641a = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.ads.zzbfi
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public final zziy a(zzbez zzbezVar) throws IOException {
        while (true) {
            int iF = zzbezVar.f();
            if (iF == 0) {
                return this;
            }
            if (iF == 8) {
                int iA = zzbezVar.a();
                try {
                    this.f9257c = Integer.valueOf(zzia.a(zzbezVar.k()));
                } catch (IllegalArgumentException unused) {
                    zzbezVar.u(iA);
                    i(zzbezVar, iF);
                }
            } else if (iF == 18) {
                if (this.f9258d == null) {
                    this.f9258d = new zziw();
                }
                zzbezVar.d(this.f9258d);
            } else if (iF == 24) {
                this.f9259e = Integer.valueOf(zzbezVar.k());
            } else if (iF == 32) {
                this.f9260f = Integer.valueOf(zzbezVar.k());
            } else if (iF == 40) {
                this.f9261g = Integer.valueOf(zzbezVar.k());
            } else if (!super.i(zzbezVar, iF)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    public final void d(zzbfa zzbfaVar) throws IOException {
        Integer num = this.f9257c;
        if (num != null) {
            zzbfaVar.w(1, num.intValue());
        }
        zziw zziwVar = this.f9258d;
        if (zziwVar != null) {
            zzbfaVar.c(2, zziwVar);
        }
        Integer num2 = this.f9259e;
        if (num2 != null) {
            zzbfaVar.w(3, num2.intValue());
        }
        Integer num3 = this.f9260f;
        if (num3 != null) {
            zzbfaVar.w(4, num3.intValue());
        }
        Integer num4 = this.f9261g;
        if (num4 != null) {
            zzbfaVar.w(5, num4.intValue());
        }
        super.d(zzbfaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    protected final int h() {
        int iH = super.h();
        Integer num = this.f9257c;
        if (num != null) {
            iH += zzbfa.x(1, num.intValue());
        }
        zziw zziwVar = this.f9258d;
        if (zziwVar != null) {
            iH += zzbfa.g(2, zziwVar);
        }
        Integer num2 = this.f9259e;
        if (num2 != null) {
            iH += zzbfa.x(3, num2.intValue());
        }
        Integer num3 = this.f9260f;
        if (num3 != null) {
            iH += zzbfa.x(4, num3.intValue());
        }
        Integer num4 = this.f9261g;
        return num4 != null ? iH + zzbfa.x(5, num4.intValue()) : iH;
    }
}
