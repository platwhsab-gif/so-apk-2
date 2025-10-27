package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzie extends zzbfc<zzie> {

    /* renamed from: c, reason: collision with root package name */
    private String f9160c = null;

    /* renamed from: d, reason: collision with root package name */
    private zzic[] f9161d = zzic.k();

    /* renamed from: e, reason: collision with root package name */
    private Integer f9162e = null;

    /* renamed from: f, reason: collision with root package name */
    private Integer f9163f = null;

    /* renamed from: g, reason: collision with root package name */
    private Integer f9164g = null;

    public zzie() {
        this.f8631b = null;
        this.f8641a = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.ads.zzbfi
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public final zzie a(zzbez zzbezVar) throws IOException {
        while (true) {
            int iF = zzbezVar.f();
            if (iF == 0) {
                return this;
            }
            if (iF == 10) {
                this.f9160c = zzbezVar.c();
            } else if (iF == 18) {
                int iA = zzbfl.a(zzbezVar, 18);
                zzic[] zzicVarArr = this.f9161d;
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
                this.f9161d = zzicVarArr2;
            } else if (iF == 24) {
                zzbezVar.a();
                this.f9162e = Integer.valueOf(zzia.a(zzbezVar.k()));
            } else if (iF == 32) {
                zzbezVar.a();
                this.f9163f = Integer.valueOf(zzia.a(zzbezVar.k()));
            } else if (iF == 40) {
                int iA2 = zzbezVar.a();
                try {
                    this.f9164g = Integer.valueOf(zzia.a(zzbezVar.k()));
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
        String str = this.f9160c;
        if (str != null) {
            zzbfaVar.q(1, str);
        }
        zzic[] zzicVarArr = this.f9161d;
        if (zzicVarArr != null && zzicVarArr.length > 0) {
            int i8 = 0;
            while (true) {
                zzic[] zzicVarArr2 = this.f9161d;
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
        Integer num = this.f9162e;
        if (num != null) {
            zzbfaVar.w(3, num.intValue());
        }
        Integer num2 = this.f9163f;
        if (num2 != null) {
            zzbfaVar.w(4, num2.intValue());
        }
        Integer num3 = this.f9164g;
        if (num3 != null) {
            zzbfaVar.w(5, num3.intValue());
        }
        super.d(zzbfaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    protected final int h() {
        int iH = super.h();
        String str = this.f9160c;
        if (str != null) {
            iH += zzbfa.s(1, str);
        }
        zzic[] zzicVarArr = this.f9161d;
        if (zzicVarArr != null && zzicVarArr.length > 0) {
            int i8 = 0;
            while (true) {
                zzic[] zzicVarArr2 = this.f9161d;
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
        Integer num = this.f9162e;
        if (num != null) {
            iH += zzbfa.x(3, num.intValue());
        }
        Integer num2 = this.f9163f;
        if (num2 != null) {
            iH += zzbfa.x(4, num2.intValue());
        }
        Integer num3 = this.f9164g;
        return num3 != null ? iH + zzbfa.x(5, num3.intValue()) : iH;
    }
}
