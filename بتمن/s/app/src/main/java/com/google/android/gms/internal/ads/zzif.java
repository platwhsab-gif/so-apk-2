package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzif extends zzbfc<zzif> {

    /* renamed from: c, reason: collision with root package name */
    private Integer f9165c = null;

    /* renamed from: d, reason: collision with root package name */
    private zzis f9166d = null;

    /* renamed from: e, reason: collision with root package name */
    private zzis f9167e = null;

    /* renamed from: f, reason: collision with root package name */
    private zzis f9168f = null;

    /* renamed from: g, reason: collision with root package name */
    private zzis[] f9169g = zzis.j();

    /* renamed from: h, reason: collision with root package name */
    private Integer f9170h = null;

    public zzif() {
        this.f8631b = null;
        this.f8641a = -1;
    }

    @Override // com.google.android.gms.internal.ads.zzbfi
    public final /* synthetic */ zzbfi a(zzbez zzbezVar) throws IOException {
        zzbfi zzbfiVar;
        while (true) {
            int iF = zzbezVar.f();
            if (iF == 0) {
                return this;
            }
            if (iF != 8) {
                if (iF == 18) {
                    if (this.f9166d == null) {
                        this.f9166d = new zzis();
                    }
                    zzbfiVar = this.f9166d;
                } else if (iF == 26) {
                    if (this.f9167e == null) {
                        this.f9167e = new zzis();
                    }
                    zzbfiVar = this.f9167e;
                } else if (iF == 34) {
                    if (this.f9168f == null) {
                        this.f9168f = new zzis();
                    }
                    zzbfiVar = this.f9168f;
                } else if (iF == 42) {
                    int iA = zzbfl.a(zzbezVar, 42);
                    zzis[] zzisVarArr = this.f9169g;
                    int length = zzisVarArr == null ? 0 : zzisVarArr.length;
                    int i8 = iA + length;
                    zzis[] zzisVarArr2 = new zzis[i8];
                    if (length != 0) {
                        System.arraycopy(zzisVarArr, 0, zzisVarArr2, 0, length);
                    }
                    while (length < i8 - 1) {
                        zzisVarArr2[length] = new zzis();
                        zzbezVar.d(zzisVarArr2[length]);
                        zzbezVar.f();
                        length++;
                    }
                    zzisVarArr2[length] = new zzis();
                    zzbezVar.d(zzisVarArr2[length]);
                    this.f9169g = zzisVarArr2;
                } else if (iF == 48) {
                    this.f9170h = Integer.valueOf(zzbezVar.k());
                } else if (!super.i(zzbezVar, iF)) {
                    return this;
                }
                zzbezVar.d(zzbfiVar);
            } else {
                this.f9165c = Integer.valueOf(zzbezVar.k());
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    public final void d(zzbfa zzbfaVar) throws IOException {
        Integer num = this.f9165c;
        if (num != null) {
            zzbfaVar.w(1, num.intValue());
        }
        zzis zzisVar = this.f9166d;
        if (zzisVar != null) {
            zzbfaVar.c(2, zzisVar);
        }
        zzis zzisVar2 = this.f9167e;
        if (zzisVar2 != null) {
            zzbfaVar.c(3, zzisVar2);
        }
        zzis zzisVar3 = this.f9168f;
        if (zzisVar3 != null) {
            zzbfaVar.c(4, zzisVar3);
        }
        zzis[] zzisVarArr = this.f9169g;
        if (zzisVarArr != null && zzisVarArr.length > 0) {
            int i8 = 0;
            while (true) {
                zzis[] zzisVarArr2 = this.f9169g;
                if (i8 >= zzisVarArr2.length) {
                    break;
                }
                zzis zzisVar4 = zzisVarArr2[i8];
                if (zzisVar4 != null) {
                    zzbfaVar.c(5, zzisVar4);
                }
                i8++;
            }
        }
        Integer num2 = this.f9170h;
        if (num2 != null) {
            zzbfaVar.w(6, num2.intValue());
        }
        super.d(zzbfaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    protected final int h() {
        int iH = super.h();
        Integer num = this.f9165c;
        if (num != null) {
            iH += zzbfa.x(1, num.intValue());
        }
        zzis zzisVar = this.f9166d;
        if (zzisVar != null) {
            iH += zzbfa.g(2, zzisVar);
        }
        zzis zzisVar2 = this.f9167e;
        if (zzisVar2 != null) {
            iH += zzbfa.g(3, zzisVar2);
        }
        zzis zzisVar3 = this.f9168f;
        if (zzisVar3 != null) {
            iH += zzbfa.g(4, zzisVar3);
        }
        zzis[] zzisVarArr = this.f9169g;
        if (zzisVarArr != null && zzisVarArr.length > 0) {
            int i8 = 0;
            while (true) {
                zzis[] zzisVarArr2 = this.f9169g;
                if (i8 >= zzisVarArr2.length) {
                    break;
                }
                zzis zzisVar4 = zzisVarArr2[i8];
                if (zzisVar4 != null) {
                    iH += zzbfa.g(5, zzisVar4);
                }
                i8++;
            }
        }
        Integer num2 = this.f9170h;
        return num2 != null ? iH + zzbfa.x(6, num2.intValue()) : iH;
    }
}
