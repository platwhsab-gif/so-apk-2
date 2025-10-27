package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzbfu extends zzbfc<zzbfu> {

    /* renamed from: l, reason: collision with root package name */
    private static volatile zzbfu[] f8692l;

    /* renamed from: c, reason: collision with root package name */
    public Integer f8693c = null;

    /* renamed from: d, reason: collision with root package name */
    public String f8694d = null;

    /* renamed from: e, reason: collision with root package name */
    public zzbfp f8695e = null;

    /* renamed from: f, reason: collision with root package name */
    private zzbfr f8696f = null;

    /* renamed from: g, reason: collision with root package name */
    private Integer f8697g = null;

    /* renamed from: h, reason: collision with root package name */
    private int[] f8698h = zzbfl.f8642a;

    /* renamed from: i, reason: collision with root package name */
    private String f8699i = null;

    /* renamed from: j, reason: collision with root package name */
    public Integer f8700j = null;

    /* renamed from: k, reason: collision with root package name */
    public String[] f8701k = zzbfl.f8647f;

    public zzbfu() {
        this.f8631b = null;
        this.f8641a = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.ads.zzbfi
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public final zzbfu a(zzbez zzbezVar) throws IOException {
        zzbfi zzbfiVar;
        int iH;
        while (true) {
            int iF = zzbezVar.f();
            switch (iF) {
                case 0:
                    return this;
                case 8:
                    this.f8693c = Integer.valueOf(zzbezVar.h());
                    continue;
                case 18:
                    this.f8694d = zzbezVar.c();
                    continue;
                case 26:
                    if (this.f8695e == null) {
                        this.f8695e = new zzbfp();
                    }
                    zzbfiVar = this.f8695e;
                    break;
                case 34:
                    if (this.f8696f == null) {
                        this.f8696f = new zzbfr();
                    }
                    zzbfiVar = this.f8696f;
                    break;
                case 40:
                    this.f8697g = Integer.valueOf(zzbezVar.h());
                    continue;
                case 48:
                    int iA = zzbfl.a(zzbezVar, 48);
                    int[] iArr = this.f8698h;
                    int length = iArr == null ? 0 : iArr.length;
                    int i8 = iA + length;
                    int[] iArr2 = new int[i8];
                    if (length != 0) {
                        System.arraycopy(iArr, 0, iArr2, 0, length);
                    }
                    while (length < i8 - 1) {
                        iArr2[length] = zzbezVar.h();
                        zzbezVar.f();
                        length++;
                    }
                    iArr2[length] = zzbezVar.h();
                    this.f8698h = iArr2;
                    continue;
                case 50:
                    int iR = zzbezVar.r(zzbezVar.k());
                    int iA2 = zzbezVar.a();
                    int i9 = 0;
                    while (zzbezVar.o() > 0) {
                        zzbezVar.h();
                        i9++;
                    }
                    zzbezVar.u(iA2);
                    int[] iArr3 = this.f8698h;
                    int length2 = iArr3 == null ? 0 : iArr3.length;
                    int i10 = i9 + length2;
                    int[] iArr4 = new int[i10];
                    if (length2 != 0) {
                        System.arraycopy(iArr3, 0, iArr4, 0, length2);
                    }
                    while (length2 < i10) {
                        iArr4[length2] = zzbezVar.h();
                        length2++;
                    }
                    this.f8698h = iArr4;
                    zzbezVar.s(iR);
                    continue;
                case 58:
                    this.f8699i = zzbezVar.c();
                    continue;
                case 64:
                    int iA3 = zzbezVar.a();
                    try {
                        iH = zzbezVar.h();
                    } catch (IllegalArgumentException unused) {
                        zzbezVar.u(iA3);
                        i(zzbezVar, iF);
                    }
                    if (iH < 0 || iH > 3) {
                        StringBuilder sb = new StringBuilder(46);
                        sb.append(iH);
                        sb.append(" is not a valid enum AdResourceType");
                        throw new IllegalArgumentException(sb.toString());
                        break;
                    } else {
                        this.f8700j = Integer.valueOf(iH);
                        continue;
                    }
                    break;
                case 74:
                    int iA4 = zzbfl.a(zzbezVar, 74);
                    String[] strArr = this.f8701k;
                    int length3 = strArr == null ? 0 : strArr.length;
                    int i11 = iA4 + length3;
                    String[] strArr2 = new String[i11];
                    if (length3 != 0) {
                        System.arraycopy(strArr, 0, strArr2, 0, length3);
                    }
                    while (length3 < i11 - 1) {
                        strArr2[length3] = zzbezVar.c();
                        zzbezVar.f();
                        length3++;
                    }
                    strArr2[length3] = zzbezVar.c();
                    this.f8701k = strArr2;
                    continue;
                default:
                    if (!super.i(zzbezVar, iF)) {
                        return this;
                    }
                    continue;
            }
            zzbezVar.d(zzbfiVar);
        }
    }

    public static zzbfu[] k() {
        if (f8692l == null) {
            synchronized (zzbfg.f8640c) {
                if (f8692l == null) {
                    f8692l = new zzbfu[0];
                }
            }
        }
        return f8692l;
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    public final void d(zzbfa zzbfaVar) throws IOException {
        zzbfaVar.w(1, this.f8693c.intValue());
        String str = this.f8694d;
        if (str != null) {
            zzbfaVar.q(2, str);
        }
        zzbfp zzbfpVar = this.f8695e;
        if (zzbfpVar != null) {
            zzbfaVar.c(3, zzbfpVar);
        }
        zzbfr zzbfrVar = this.f8696f;
        if (zzbfrVar != null) {
            zzbfaVar.c(4, zzbfrVar);
        }
        Integer num = this.f8697g;
        if (num != null) {
            zzbfaVar.w(5, num.intValue());
        }
        int[] iArr = this.f8698h;
        int i8 = 0;
        if (iArr != null && iArr.length > 0) {
            int i9 = 0;
            while (true) {
                int[] iArr2 = this.f8698h;
                if (i9 >= iArr2.length) {
                    break;
                }
                zzbfaVar.w(6, iArr2[i9]);
                i9++;
            }
        }
        String str2 = this.f8699i;
        if (str2 != null) {
            zzbfaVar.q(7, str2);
        }
        Integer num2 = this.f8700j;
        if (num2 != null) {
            zzbfaVar.w(8, num2.intValue());
        }
        String[] strArr = this.f8701k;
        if (strArr != null && strArr.length > 0) {
            while (true) {
                String[] strArr2 = this.f8701k;
                if (i8 >= strArr2.length) {
                    break;
                }
                String str3 = strArr2[i8];
                if (str3 != null) {
                    zzbfaVar.q(9, str3);
                }
                i8++;
            }
        }
        super.d(zzbfaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    protected final int h() {
        int[] iArr;
        int iH = super.h() + zzbfa.x(1, this.f8693c.intValue());
        String str = this.f8694d;
        if (str != null) {
            iH += zzbfa.s(2, str);
        }
        zzbfp zzbfpVar = this.f8695e;
        if (zzbfpVar != null) {
            iH += zzbfa.g(3, zzbfpVar);
        }
        zzbfr zzbfrVar = this.f8696f;
        if (zzbfrVar != null) {
            iH += zzbfa.g(4, zzbfrVar);
        }
        Integer num = this.f8697g;
        if (num != null) {
            iH += zzbfa.x(5, num.intValue());
        }
        int[] iArr2 = this.f8698h;
        int i8 = 0;
        if (iArr2 != null && iArr2.length > 0) {
            int i9 = 0;
            int iJ = 0;
            while (true) {
                iArr = this.f8698h;
                if (i9 >= iArr.length) {
                    break;
                }
                iJ += zzbfa.j(iArr[i9]);
                i9++;
            }
            iH = iH + iJ + (iArr.length * 1);
        }
        String str2 = this.f8699i;
        if (str2 != null) {
            iH += zzbfa.s(7, str2);
        }
        Integer num2 = this.f8700j;
        if (num2 != null) {
            iH += zzbfa.x(8, num2.intValue());
        }
        String[] strArr = this.f8701k;
        if (strArr == null || strArr.length <= 0) {
            return iH;
        }
        int iP = 0;
        int i10 = 0;
        while (true) {
            String[] strArr2 = this.f8701k;
            if (i8 >= strArr2.length) {
                return iH + iP + (i10 * 1);
            }
            String str3 = strArr2[i8];
            if (str3 != null) {
                i10++;
                iP += zzbfa.p(str3);
            }
            i8++;
        }
    }
}
