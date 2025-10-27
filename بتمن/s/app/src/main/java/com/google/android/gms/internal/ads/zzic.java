package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzic extends zzbfc<zzic> {

    /* renamed from: e, reason: collision with root package name */
    private static volatile zzic[] f9154e;

    /* renamed from: c, reason: collision with root package name */
    private Integer f9155c = null;

    /* renamed from: d, reason: collision with root package name */
    private zziq f9156d = null;

    public zzic() {
        this.f8631b = null;
        this.f8641a = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.ads.zzbfi
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public final zzic a(zzbez zzbezVar) throws IOException {
        while (true) {
            int iF = zzbezVar.f();
            if (iF == 0) {
                return this;
            }
            if (iF == 8) {
                int iA = zzbezVar.a();
                try {
                    int iK = zzbezVar.k();
                    if (iK < 0 || iK > 10) {
                        StringBuilder sb = new StringBuilder(44);
                        sb.append(iK);
                        sb.append(" is not a valid enum AdFormatType");
                        throw new IllegalArgumentException(sb.toString());
                    }
                    this.f9155c = Integer.valueOf(iK);
                } catch (IllegalArgumentException unused) {
                    zzbezVar.u(iA);
                    i(zzbezVar, iF);
                }
            } else if (iF == 18) {
                if (this.f9156d == null) {
                    this.f9156d = new zziq();
                }
                zzbezVar.d(this.f9156d);
            } else if (!super.i(zzbezVar, iF)) {
                return this;
            }
        }
    }

    public static zzic[] k() {
        if (f9154e == null) {
            synchronized (zzbfg.f8640c) {
                if (f9154e == null) {
                    f9154e = new zzic[0];
                }
            }
        }
        return f9154e;
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    public final void d(zzbfa zzbfaVar) throws IOException {
        Integer num = this.f9155c;
        if (num != null) {
            zzbfaVar.w(1, num.intValue());
        }
        zziq zziqVar = this.f9156d;
        if (zziqVar != null) {
            zzbfaVar.c(2, zziqVar);
        }
        super.d(zzbfaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    protected final int h() {
        int iH = super.h();
        Integer num = this.f9155c;
        if (num != null) {
            iH += zzbfa.x(1, num.intValue());
        }
        zziq zziqVar = this.f9156d;
        return zziqVar != null ? iH + zzbfa.g(2, zziqVar) : iH;
    }
}
