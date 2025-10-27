package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzbfm extends zzbfc<zzbfm> {

    /* renamed from: c, reason: collision with root package name */
    public Integer f8650c = null;

    /* renamed from: d, reason: collision with root package name */
    private Integer f8651d = null;

    /* renamed from: e, reason: collision with root package name */
    public String f8652e = null;

    /* renamed from: f, reason: collision with root package name */
    public String f8653f = null;

    /* renamed from: g, reason: collision with root package name */
    private String f8654g = null;

    /* renamed from: h, reason: collision with root package name */
    public zzbfn f8655h = null;

    /* renamed from: i, reason: collision with root package name */
    public zzbfu[] f8656i = zzbfu.k();

    /* renamed from: j, reason: collision with root package name */
    public String f8657j = null;

    /* renamed from: k, reason: collision with root package name */
    public zzbft f8658k = null;

    /* renamed from: l, reason: collision with root package name */
    private Boolean f8659l = null;

    /* renamed from: m, reason: collision with root package name */
    private String[] f8660m;

    /* renamed from: n, reason: collision with root package name */
    private String f8661n;

    /* renamed from: o, reason: collision with root package name */
    private Boolean f8662o;

    /* renamed from: p, reason: collision with root package name */
    private Boolean f8663p;

    /* renamed from: q, reason: collision with root package name */
    private byte[] f8664q;

    /* renamed from: r, reason: collision with root package name */
    public zzbfv f8665r;

    /* renamed from: s, reason: collision with root package name */
    public String[] f8666s;

    /* renamed from: t, reason: collision with root package name */
    public String[] f8667t;

    public zzbfm() {
        String[] strArr = zzbfl.f8647f;
        this.f8660m = strArr;
        this.f8661n = null;
        this.f8662o = null;
        this.f8663p = null;
        this.f8664q = null;
        this.f8665r = null;
        this.f8666s = strArr;
        this.f8667t = strArr;
        this.f8631b = null;
        this.f8641a = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00bd, code lost:
    
        r5 = new java.lang.StringBuilder(39);
        r5.append(r2);
        r5.append(" is not a valid enum Verdict");
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00d5, code lost:
    
        throw new java.lang.IllegalArgumentException(r5.toString());
     */
    @Override // com.google.android.gms.internal.ads.zzbfi
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.internal.ads.zzbfm a(com.google.android.gms.internal.ads.zzbez r7) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 522
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzbfm.a(com.google.android.gms.internal.ads.zzbez):com.google.android.gms.internal.ads.zzbfm");
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    public final void d(zzbfa zzbfaVar) throws IOException {
        String str = this.f8652e;
        if (str != null) {
            zzbfaVar.q(1, str);
        }
        String str2 = this.f8653f;
        if (str2 != null) {
            zzbfaVar.q(2, str2);
        }
        String str3 = this.f8654g;
        if (str3 != null) {
            zzbfaVar.q(3, str3);
        }
        zzbfu[] zzbfuVarArr = this.f8656i;
        int i8 = 0;
        if (zzbfuVarArr != null && zzbfuVarArr.length > 0) {
            int i9 = 0;
            while (true) {
                zzbfu[] zzbfuVarArr2 = this.f8656i;
                if (i9 >= zzbfuVarArr2.length) {
                    break;
                }
                zzbfu zzbfuVar = zzbfuVarArr2[i9];
                if (zzbfuVar != null) {
                    zzbfaVar.c(4, zzbfuVar);
                }
                i9++;
            }
        }
        Boolean bool = this.f8659l;
        if (bool != null) {
            zzbfaVar.r(5, bool.booleanValue());
        }
        String[] strArr = this.f8660m;
        if (strArr != null && strArr.length > 0) {
            int i10 = 0;
            while (true) {
                String[] strArr2 = this.f8660m;
                if (i10 >= strArr2.length) {
                    break;
                }
                String str4 = strArr2[i10];
                if (str4 != null) {
                    zzbfaVar.q(6, str4);
                }
                i10++;
            }
        }
        String str5 = this.f8661n;
        if (str5 != null) {
            zzbfaVar.q(7, str5);
        }
        Boolean bool2 = this.f8662o;
        if (bool2 != null) {
            zzbfaVar.r(8, bool2.booleanValue());
        }
        Boolean bool3 = this.f8663p;
        if (bool3 != null) {
            zzbfaVar.r(9, bool3.booleanValue());
        }
        Integer num = this.f8650c;
        if (num != null) {
            zzbfaVar.w(10, num.intValue());
        }
        Integer num2 = this.f8651d;
        if (num2 != null) {
            zzbfaVar.w(11, num2.intValue());
        }
        zzbfn zzbfnVar = this.f8655h;
        if (zzbfnVar != null) {
            zzbfaVar.c(12, zzbfnVar);
        }
        String str6 = this.f8657j;
        if (str6 != null) {
            zzbfaVar.q(13, str6);
        }
        zzbft zzbftVar = this.f8658k;
        if (zzbftVar != null) {
            zzbfaVar.c(14, zzbftVar);
        }
        byte[] bArr = this.f8664q;
        if (bArr != null) {
            zzbfaVar.d(15, bArr);
        }
        zzbfv zzbfvVar = this.f8665r;
        if (zzbfvVar != null) {
            zzbfaVar.c(17, zzbfvVar);
        }
        String[] strArr3 = this.f8666s;
        if (strArr3 != null && strArr3.length > 0) {
            int i11 = 0;
            while (true) {
                String[] strArr4 = this.f8666s;
                if (i11 >= strArr4.length) {
                    break;
                }
                String str7 = strArr4[i11];
                if (str7 != null) {
                    zzbfaVar.q(20, str7);
                }
                i11++;
            }
        }
        String[] strArr5 = this.f8667t;
        if (strArr5 != null && strArr5.length > 0) {
            while (true) {
                String[] strArr6 = this.f8667t;
                if (i8 >= strArr6.length) {
                    break;
                }
                String str8 = strArr6[i8];
                if (str8 != null) {
                    zzbfaVar.q(21, str8);
                }
                i8++;
            }
        }
        super.d(zzbfaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    protected final int h() {
        int iH = super.h();
        String str = this.f8652e;
        if (str != null) {
            iH += zzbfa.s(1, str);
        }
        String str2 = this.f8653f;
        if (str2 != null) {
            iH += zzbfa.s(2, str2);
        }
        String str3 = this.f8654g;
        if (str3 != null) {
            iH += zzbfa.s(3, str3);
        }
        zzbfu[] zzbfuVarArr = this.f8656i;
        int i8 = 0;
        if (zzbfuVarArr != null && zzbfuVarArr.length > 0) {
            int i9 = 0;
            while (true) {
                zzbfu[] zzbfuVarArr2 = this.f8656i;
                if (i9 >= zzbfuVarArr2.length) {
                    break;
                }
                zzbfu zzbfuVar = zzbfuVarArr2[i9];
                if (zzbfuVar != null) {
                    iH += zzbfa.g(4, zzbfuVar);
                }
                i9++;
            }
        }
        Boolean bool = this.f8659l;
        if (bool != null) {
            bool.booleanValue();
            iH += zzbfa.i(5) + 1;
        }
        String[] strArr = this.f8660m;
        if (strArr != null && strArr.length > 0) {
            int i10 = 0;
            int iP = 0;
            int i11 = 0;
            while (true) {
                String[] strArr2 = this.f8660m;
                if (i10 >= strArr2.length) {
                    break;
                }
                String str4 = strArr2[i10];
                if (str4 != null) {
                    i11++;
                    iP += zzbfa.p(str4);
                }
                i10++;
            }
            iH = iH + iP + (i11 * 1);
        }
        String str5 = this.f8661n;
        if (str5 != null) {
            iH += zzbfa.s(7, str5);
        }
        Boolean bool2 = this.f8662o;
        if (bool2 != null) {
            bool2.booleanValue();
            iH += zzbfa.i(8) + 1;
        }
        Boolean bool3 = this.f8663p;
        if (bool3 != null) {
            bool3.booleanValue();
            iH += zzbfa.i(9) + 1;
        }
        Integer num = this.f8650c;
        if (num != null) {
            iH += zzbfa.x(10, num.intValue());
        }
        Integer num2 = this.f8651d;
        if (num2 != null) {
            iH += zzbfa.x(11, num2.intValue());
        }
        zzbfn zzbfnVar = this.f8655h;
        if (zzbfnVar != null) {
            iH += zzbfa.g(12, zzbfnVar);
        }
        String str6 = this.f8657j;
        if (str6 != null) {
            iH += zzbfa.s(13, str6);
        }
        zzbft zzbftVar = this.f8658k;
        if (zzbftVar != null) {
            iH += zzbfa.g(14, zzbftVar);
        }
        byte[] bArr = this.f8664q;
        if (bArr != null) {
            iH += zzbfa.h(15, bArr);
        }
        zzbfv zzbfvVar = this.f8665r;
        if (zzbfvVar != null) {
            iH += zzbfa.g(17, zzbfvVar);
        }
        String[] strArr3 = this.f8666s;
        if (strArr3 != null && strArr3.length > 0) {
            int i12 = 0;
            int iP2 = 0;
            int i13 = 0;
            while (true) {
                String[] strArr4 = this.f8666s;
                if (i12 >= strArr4.length) {
                    break;
                }
                String str7 = strArr4[i12];
                if (str7 != null) {
                    i13++;
                    iP2 += zzbfa.p(str7);
                }
                i12++;
            }
            iH = iH + iP2 + (i13 * 2);
        }
        String[] strArr5 = this.f8667t;
        if (strArr5 == null || strArr5.length <= 0) {
            return iH;
        }
        int iP3 = 0;
        int i14 = 0;
        while (true) {
            String[] strArr6 = this.f8667t;
            if (i8 >= strArr6.length) {
                return iH + iP3 + (i14 * 2);
            }
            String str8 = strArr6[i8];
            if (str8 != null) {
                i14++;
                iP3 += zzbfa.p(str8);
            }
            i8++;
        }
    }
}
