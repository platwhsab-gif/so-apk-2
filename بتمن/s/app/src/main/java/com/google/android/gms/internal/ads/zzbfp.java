package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzbfp extends zzbfc<zzbfp> {

    /* renamed from: c, reason: collision with root package name */
    private zzbfq f8672c = null;

    /* renamed from: d, reason: collision with root package name */
    public zzbfo[] f8673d = zzbfo.j();

    /* renamed from: e, reason: collision with root package name */
    private byte[] f8674e = null;

    /* renamed from: f, reason: collision with root package name */
    private byte[] f8675f = null;

    /* renamed from: g, reason: collision with root package name */
    private Integer f8676g = null;

    public zzbfp() {
        this.f8631b = null;
        this.f8641a = -1;
    }

    @Override // com.google.android.gms.internal.ads.zzbfi
    public final /* synthetic */ zzbfi a(zzbez zzbezVar) throws IOException {
        while (true) {
            int iF = zzbezVar.f();
            if (iF == 0) {
                return this;
            }
            if (iF == 10) {
                if (this.f8672c == null) {
                    this.f8672c = new zzbfq();
                }
                zzbezVar.d(this.f8672c);
            } else if (iF == 18) {
                int iA = zzbfl.a(zzbezVar, 18);
                zzbfo[] zzbfoVarArr = this.f8673d;
                int length = zzbfoVarArr == null ? 0 : zzbfoVarArr.length;
                int i8 = iA + length;
                zzbfo[] zzbfoVarArr2 = new zzbfo[i8];
                if (length != 0) {
                    System.arraycopy(zzbfoVarArr, 0, zzbfoVarArr2, 0, length);
                }
                while (length < i8 - 1) {
                    zzbfoVarArr2[length] = new zzbfo();
                    zzbezVar.d(zzbfoVarArr2[length]);
                    zzbezVar.f();
                    length++;
                }
                zzbfoVarArr2[length] = new zzbfo();
                zzbezVar.d(zzbfoVarArr2[length]);
                this.f8673d = zzbfoVarArr2;
            } else if (iF == 26) {
                this.f8674e = zzbezVar.b();
            } else if (iF == 34) {
                this.f8675f = zzbezVar.b();
            } else if (iF == 40) {
                this.f8676g = Integer.valueOf(zzbezVar.h());
            } else if (!super.i(zzbezVar, iF)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    public final void d(zzbfa zzbfaVar) throws IOException {
        zzbfq zzbfqVar = this.f8672c;
        if (zzbfqVar != null) {
            zzbfaVar.c(1, zzbfqVar);
        }
        zzbfo[] zzbfoVarArr = this.f8673d;
        if (zzbfoVarArr != null && zzbfoVarArr.length > 0) {
            int i8 = 0;
            while (true) {
                zzbfo[] zzbfoVarArr2 = this.f8673d;
                if (i8 >= zzbfoVarArr2.length) {
                    break;
                }
                zzbfo zzbfoVar = zzbfoVarArr2[i8];
                if (zzbfoVar != null) {
                    zzbfaVar.c(2, zzbfoVar);
                }
                i8++;
            }
        }
        byte[] bArr = this.f8674e;
        if (bArr != null) {
            zzbfaVar.d(3, bArr);
        }
        byte[] bArr2 = this.f8675f;
        if (bArr2 != null) {
            zzbfaVar.d(4, bArr2);
        }
        Integer num = this.f8676g;
        if (num != null) {
            zzbfaVar.w(5, num.intValue());
        }
        super.d(zzbfaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    protected final int h() {
        int iH = super.h();
        zzbfq zzbfqVar = this.f8672c;
        if (zzbfqVar != null) {
            iH += zzbfa.g(1, zzbfqVar);
        }
        zzbfo[] zzbfoVarArr = this.f8673d;
        if (zzbfoVarArr != null && zzbfoVarArr.length > 0) {
            int i8 = 0;
            while (true) {
                zzbfo[] zzbfoVarArr2 = this.f8673d;
                if (i8 >= zzbfoVarArr2.length) {
                    break;
                }
                zzbfo zzbfoVar = zzbfoVarArr2[i8];
                if (zzbfoVar != null) {
                    iH += zzbfa.g(2, zzbfoVar);
                }
                i8++;
            }
        }
        byte[] bArr = this.f8674e;
        if (bArr != null) {
            iH += zzbfa.h(3, bArr);
        }
        byte[] bArr2 = this.f8675f;
        if (bArr2 != null) {
            iH += zzbfa.h(4, bArr2);
        }
        Integer num = this.f8676g;
        return num != null ? iH + zzbfa.x(5, num.intValue()) : iH;
    }
}
