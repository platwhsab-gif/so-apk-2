package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzib extends zzbfc<zzib> {

    /* renamed from: c, reason: collision with root package name */
    public Integer f9143c = null;

    /* renamed from: d, reason: collision with root package name */
    private Integer f9144d = null;

    /* renamed from: e, reason: collision with root package name */
    private zzid f9145e = null;

    /* renamed from: f, reason: collision with root package name */
    public zzie f9146f = null;

    /* renamed from: g, reason: collision with root package name */
    private zzic[] f9147g = zzic.k();

    /* renamed from: h, reason: collision with root package name */
    private zzif f9148h = null;

    /* renamed from: i, reason: collision with root package name */
    private zzio f9149i = null;

    /* renamed from: j, reason: collision with root package name */
    private zzin f9150j = null;

    /* renamed from: k, reason: collision with root package name */
    private zzik f9151k = null;

    /* renamed from: l, reason: collision with root package name */
    private zzil f9152l = null;

    /* renamed from: m, reason: collision with root package name */
    private zziu[] f9153m = zziu.j();

    public zzib() {
        this.f8631b = null;
        this.f8641a = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.ads.zzbfi
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public final zzib a(zzbez zzbezVar) throws IOException {
        int iA;
        zzbfi zzbfiVar;
        while (true) {
            int iF = zzbezVar.f();
            switch (iF) {
                case 0:
                    return this;
                case 56:
                    iA = zzbezVar.a();
                    int iK = zzbezVar.k();
                    if (iK < 0 || iK > 9) {
                        StringBuilder sb = new StringBuilder(43);
                        sb.append(iK);
                        sb.append(" is not a valid enum AdInitiater");
                        throw new IllegalArgumentException(sb.toString());
                        break;
                    } else {
                        this.f9143c = Integer.valueOf(iK);
                    }
                    break;
                case 64:
                    iA = zzbezVar.a();
                    try {
                        this.f9144d = Integer.valueOf(zzia.a(zzbezVar.k()));
                    } catch (IllegalArgumentException unused) {
                        zzbezVar.u(iA);
                        i(zzbezVar, iF);
                    }
                case 74:
                    if (this.f9145e == null) {
                        this.f9145e = new zzid();
                    }
                    zzbfiVar = this.f9145e;
                    zzbezVar.d(zzbfiVar);
                case 82:
                    if (this.f9146f == null) {
                        this.f9146f = new zzie();
                    }
                    zzbfiVar = this.f9146f;
                    zzbezVar.d(zzbfiVar);
                case 90:
                    int iA2 = zzbfl.a(zzbezVar, 90);
                    zzic[] zzicVarArr = this.f9147g;
                    int length = zzicVarArr == null ? 0 : zzicVarArr.length;
                    int i8 = iA2 + length;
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
                    this.f9147g = zzicVarArr2;
                case 98:
                    if (this.f9148h == null) {
                        this.f9148h = new zzif();
                    }
                    zzbfiVar = this.f9148h;
                    zzbezVar.d(zzbfiVar);
                case 106:
                    if (this.f9149i == null) {
                        this.f9149i = new zzio();
                    }
                    zzbfiVar = this.f9149i;
                    zzbezVar.d(zzbfiVar);
                case 114:
                    if (this.f9150j == null) {
                        this.f9150j = new zzin();
                    }
                    zzbfiVar = this.f9150j;
                    zzbezVar.d(zzbfiVar);
                case 122:
                    if (this.f9151k == null) {
                        this.f9151k = new zzik();
                    }
                    zzbfiVar = this.f9151k;
                    zzbezVar.d(zzbfiVar);
                case 130:
                    if (this.f9152l == null) {
                        this.f9152l = new zzil();
                    }
                    zzbfiVar = this.f9152l;
                    zzbezVar.d(zzbfiVar);
                case 138:
                    int iA3 = zzbfl.a(zzbezVar, 138);
                    zziu[] zziuVarArr = this.f9153m;
                    int length2 = zziuVarArr == null ? 0 : zziuVarArr.length;
                    int i9 = iA3 + length2;
                    zziu[] zziuVarArr2 = new zziu[i9];
                    if (length2 != 0) {
                        System.arraycopy(zziuVarArr, 0, zziuVarArr2, 0, length2);
                    }
                    while (length2 < i9 - 1) {
                        zziuVarArr2[length2] = new zziu();
                        zzbezVar.d(zziuVarArr2[length2]);
                        zzbezVar.f();
                        length2++;
                    }
                    zziuVarArr2[length2] = new zziu();
                    zzbezVar.d(zziuVarArr2[length2]);
                    this.f9153m = zziuVarArr2;
                default:
                    if (!super.i(zzbezVar, iF)) {
                        return this;
                    }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    public final void d(zzbfa zzbfaVar) throws IOException {
        Integer num = this.f9143c;
        if (num != null) {
            zzbfaVar.w(7, num.intValue());
        }
        Integer num2 = this.f9144d;
        if (num2 != null) {
            zzbfaVar.w(8, num2.intValue());
        }
        zzid zzidVar = this.f9145e;
        if (zzidVar != null) {
            zzbfaVar.c(9, zzidVar);
        }
        zzie zzieVar = this.f9146f;
        if (zzieVar != null) {
            zzbfaVar.c(10, zzieVar);
        }
        zzic[] zzicVarArr = this.f9147g;
        int i8 = 0;
        if (zzicVarArr != null && zzicVarArr.length > 0) {
            int i9 = 0;
            while (true) {
                zzic[] zzicVarArr2 = this.f9147g;
                if (i9 >= zzicVarArr2.length) {
                    break;
                }
                zzic zzicVar = zzicVarArr2[i9];
                if (zzicVar != null) {
                    zzbfaVar.c(11, zzicVar);
                }
                i9++;
            }
        }
        zzif zzifVar = this.f9148h;
        if (zzifVar != null) {
            zzbfaVar.c(12, zzifVar);
        }
        zzio zzioVar = this.f9149i;
        if (zzioVar != null) {
            zzbfaVar.c(13, zzioVar);
        }
        zzin zzinVar = this.f9150j;
        if (zzinVar != null) {
            zzbfaVar.c(14, zzinVar);
        }
        zzik zzikVar = this.f9151k;
        if (zzikVar != null) {
            zzbfaVar.c(15, zzikVar);
        }
        zzil zzilVar = this.f9152l;
        if (zzilVar != null) {
            zzbfaVar.c(16, zzilVar);
        }
        zziu[] zziuVarArr = this.f9153m;
        if (zziuVarArr != null && zziuVarArr.length > 0) {
            while (true) {
                zziu[] zziuVarArr2 = this.f9153m;
                if (i8 >= zziuVarArr2.length) {
                    break;
                }
                zziu zziuVar = zziuVarArr2[i8];
                if (zziuVar != null) {
                    zzbfaVar.c(17, zziuVar);
                }
                i8++;
            }
        }
        super.d(zzbfaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    protected final int h() {
        int iH = super.h();
        Integer num = this.f9143c;
        if (num != null) {
            iH += zzbfa.x(7, num.intValue());
        }
        Integer num2 = this.f9144d;
        if (num2 != null) {
            iH += zzbfa.x(8, num2.intValue());
        }
        zzid zzidVar = this.f9145e;
        if (zzidVar != null) {
            iH += zzbfa.g(9, zzidVar);
        }
        zzie zzieVar = this.f9146f;
        if (zzieVar != null) {
            iH += zzbfa.g(10, zzieVar);
        }
        zzic[] zzicVarArr = this.f9147g;
        int i8 = 0;
        if (zzicVarArr != null && zzicVarArr.length > 0) {
            int i9 = 0;
            while (true) {
                zzic[] zzicVarArr2 = this.f9147g;
                if (i9 >= zzicVarArr2.length) {
                    break;
                }
                zzic zzicVar = zzicVarArr2[i9];
                if (zzicVar != null) {
                    iH += zzbfa.g(11, zzicVar);
                }
                i9++;
            }
        }
        zzif zzifVar = this.f9148h;
        if (zzifVar != null) {
            iH += zzbfa.g(12, zzifVar);
        }
        zzio zzioVar = this.f9149i;
        if (zzioVar != null) {
            iH += zzbfa.g(13, zzioVar);
        }
        zzin zzinVar = this.f9150j;
        if (zzinVar != null) {
            iH += zzbfa.g(14, zzinVar);
        }
        zzik zzikVar = this.f9151k;
        if (zzikVar != null) {
            iH += zzbfa.g(15, zzikVar);
        }
        zzil zzilVar = this.f9152l;
        if (zzilVar != null) {
            iH += zzbfa.g(16, zzilVar);
        }
        zziu[] zziuVarArr = this.f9153m;
        if (zziuVarArr != null && zziuVarArr.length > 0) {
            while (true) {
                zziu[] zziuVarArr2 = this.f9153m;
                if (i8 >= zziuVarArr2.length) {
                    break;
                }
                zziu zziuVar = zziuVarArr2[i8];
                if (zziuVar != null) {
                    iH += zzbfa.g(17, zziuVar);
                }
                i8++;
            }
        }
        return iH;
    }
}
