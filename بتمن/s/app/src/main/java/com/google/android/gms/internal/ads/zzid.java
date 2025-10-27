package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzid extends zzbfc<zzid> {

    /* renamed from: c, reason: collision with root package name */
    private String f9157c = null;

    /* renamed from: d, reason: collision with root package name */
    private zzic[] f9158d = zzic.k();

    /* renamed from: e, reason: collision with root package name */
    private Integer f9159e = null;

    public zzid() {
        this.f8631b = null;
        this.f8641a = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.ads.zzbfi
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public final zzid a(zzbez zzbezVar) throws IOException {
        while (true) {
            int iF = zzbezVar.f();
            if (iF == 0) {
                return this;
            }
            if (iF == 10) {
                this.f9157c = zzbezVar.c();
            } else if (iF == 18) {
                int iA = zzbfl.a(zzbezVar, 18);
                zzic[] zzicVarArr = this.f9158d;
                int length = zzicVarArr == null ? 0 : zzicVarArr.length;
                int i8 = iA + length;
                zzic[] zzicVarArr2 = new zzic[i8];
                if (length != 0) {
                    System.arraycopy(zzicVarArr, 0, zzicVarArr2, 0, length);
                }
                while (length < i8 - 1) {
                    zzicVarArr2[length] = new zzic();
                    zzbezVar.d(zzicVarArr2[length]);
                    zzbezVar.f();
                    length++;
                }
                zzicVarArr2[length] = new zzic();
                zzbezVar.d(zzicVarArr2[length]);
                this.f9158d = zzicVarArr2;
            } else if (iF == 24) {
                int iA2 = zzbezVar.a();
                try {
                    this.f9159e = Integer.valueOf(zzia.a(zzbezVar.k()));
                } catch (IllegalArgumentException unused) {
                    zzbezVar.u(iA2);
                    i(zzbezVar, iF);
                }
            } else if (!super.i(zzbezVar, iF)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    public final void d(zzbfa zzbfaVar) throws IOException {
        String str = this.f9157c;
        if (str != null) {
            zzbfaVar.q(1, str);
        }
        zzic[] zzicVarArr = this.f9158d;
        if (zzicVarArr != null && zzicVarArr.length > 0) {
            int i8 = 0;
            while (true) {
                zzic[] zzicVarArr2 = this.f9158d;
                if (i8 >= zzicVarArr2.length) {
                    break;
                }
                zzic zzicVar = zzicVarArr2[i8];
                if (zzicVar != null) {
                    zzbfaVar.c(2, zzicVar);
                }
                i8++;
            }
        }
        Integer num = this.f9159e;
        if (num != null) {
            zzbfaVar.w(3, num.intValue());
        }
        super.d(zzbfaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    protected final int h() {
        int iH = super.h();
        String str = this.f9157c;
        if (str != null) {
            iH += zzbfa.s(1, str);
        }
        zzic[] zzicVarArr = this.f9158d;
        if (zzicVarArr != null && zzicVarArr.length > 0) {
            int i8 = 0;
            while (true) {
                zzic[] zzicVarArr2 = this.f9158d;
                if (i8 >= zzicVarArr2.length) {
                    break;
                }
                zzic zzicVar = zzicVarArr2[i8];
                if (zzicVar != null) {
                    iH += zzbfa.g(2, zzicVar);
                }
                i8++;
            }
        }
        Integer num = this.f9159e;
        return num != null ? iH + zzbfa.x(3, num.intValue()) : iH;
    }
}
