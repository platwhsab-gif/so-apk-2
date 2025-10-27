package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzbft extends zzbfc<zzbft> {

    /* renamed from: c, reason: collision with root package name */
    public Integer f8689c = null;

    /* renamed from: d, reason: collision with root package name */
    public String f8690d = null;

    /* renamed from: e, reason: collision with root package name */
    public byte[] f8691e = null;

    public zzbft() {
        this.f8631b = null;
        this.f8641a = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.ads.zzbfi
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public final zzbft a(zzbez zzbezVar) throws IOException {
        while (true) {
            int iF = zzbezVar.f();
            if (iF == 0) {
                return this;
            }
            if (iF == 8) {
                int iA = zzbezVar.a();
                try {
                    int iH = zzbezVar.h();
                    if (iH < 0 || iH > 1) {
                        StringBuilder sb = new StringBuilder(36);
                        sb.append(iH);
                        sb.append(" is not a valid enum Type");
                        throw new IllegalArgumentException(sb.toString());
                    }
                    this.f8689c = Integer.valueOf(iH);
                } catch (IllegalArgumentException unused) {
                    zzbezVar.u(iA);
                    i(zzbezVar, iF);
                }
            } else if (iF == 18) {
                this.f8690d = zzbezVar.c();
            } else if (iF == 26) {
                this.f8691e = zzbezVar.b();
            } else if (!super.i(zzbezVar, iF)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    public final void d(zzbfa zzbfaVar) throws IOException {
        Integer num = this.f8689c;
        if (num != null) {
            zzbfaVar.w(1, num.intValue());
        }
        String str = this.f8690d;
        if (str != null) {
            zzbfaVar.q(2, str);
        }
        byte[] bArr = this.f8691e;
        if (bArr != null) {
            zzbfaVar.d(3, bArr);
        }
        super.d(zzbfaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    protected final int h() {
        int iH = super.h();
        Integer num = this.f8689c;
        if (num != null) {
            iH += zzbfa.x(1, num.intValue());
        }
        String str = this.f8690d;
        if (str != null) {
            iH += zzbfa.s(2, str);
        }
        byte[] bArr = this.f8691e;
        return bArr != null ? iH + zzbfa.h(3, bArr) : iH;
    }
}
