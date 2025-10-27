package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzii extends zzbfc<zzii> {

    /* renamed from: c, reason: collision with root package name */
    private Integer f9183c = null;

    /* renamed from: d, reason: collision with root package name */
    public String f9184d = null;

    /* renamed from: e, reason: collision with root package name */
    private Integer f9185e = null;

    /* renamed from: f, reason: collision with root package name */
    private Integer f9186f = null;

    /* renamed from: g, reason: collision with root package name */
    private zzit f9187g = null;

    /* renamed from: h, reason: collision with root package name */
    public long[] f9188h = zzbfl.f8643b;

    /* renamed from: i, reason: collision with root package name */
    public zzig f9189i = null;

    /* renamed from: j, reason: collision with root package name */
    private zzih f9190j = null;

    /* renamed from: k, reason: collision with root package name */
    private zzim f9191k = null;

    /* renamed from: l, reason: collision with root package name */
    public zzib f9192l = null;

    public zzii() {
        this.f8631b = null;
        this.f8641a = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.ads.zzbfi
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public final zzii a(zzbez zzbezVar) throws IOException {
        zzbfi zzbfiVar;
        while (true) {
            int iF = zzbezVar.f();
            switch (iF) {
                case 0:
                    return this;
                case 72:
                    this.f9183c = Integer.valueOf(zzbezVar.k());
                    continue;
                case 82:
                    this.f9184d = zzbezVar.c();
                    continue;
                case 88:
                    this.f9185e = Integer.valueOf(zzbezVar.k());
                    continue;
                case 96:
                    int iA = zzbezVar.a();
                    try {
                        this.f9186f = Integer.valueOf(zzia.a(zzbezVar.k()));
                        continue;
                    } catch (IllegalArgumentException unused) {
                        zzbezVar.u(iA);
                        i(zzbezVar, iF);
                    }
                case 106:
                    if (this.f9187g == null) {
                        this.f9187g = new zzit();
                    }
                    zzbfiVar = this.f9187g;
                    break;
                case 112:
                    int iA2 = zzbfl.a(zzbezVar, 112);
                    long[] jArr = this.f9188h;
                    int length = jArr == null ? 0 : jArr.length;
                    int i8 = iA2 + length;
                    long[] jArr2 = new long[i8];
                    if (length != 0) {
                        System.arraycopy(jArr, 0, jArr2, 0, length);
                    }
                    while (length < i8 - 1) {
                        jArr2[length] = zzbezVar.l();
                        zzbezVar.f();
                        length++;
                    }
                    jArr2[length] = zzbezVar.l();
                    this.f9188h = jArr2;
                    continue;
                case 114:
                    int iR = zzbezVar.r(zzbezVar.k());
                    int iA3 = zzbezVar.a();
                    int i9 = 0;
                    while (zzbezVar.o() > 0) {
                        zzbezVar.l();
                        i9++;
                    }
                    zzbezVar.u(iA3);
                    long[] jArr3 = this.f9188h;
                    int length2 = jArr3 == null ? 0 : jArr3.length;
                    int i10 = i9 + length2;
                    long[] jArr4 = new long[i10];
                    if (length2 != 0) {
                        System.arraycopy(jArr3, 0, jArr4, 0, length2);
                    }
                    while (length2 < i10) {
                        jArr4[length2] = zzbezVar.l();
                        length2++;
                    }
                    this.f9188h = jArr4;
                    zzbezVar.s(iR);
                    continue;
                case 122:
                    if (this.f9189i == null) {
                        this.f9189i = new zzig();
                    }
                    zzbfiVar = this.f9189i;
                    break;
                case 130:
                    if (this.f9190j == null) {
                        this.f9190j = new zzih();
                    }
                    zzbfiVar = this.f9190j;
                    break;
                case 138:
                    if (this.f9191k == null) {
                        this.f9191k = new zzim();
                    }
                    zzbfiVar = this.f9191k;
                    break;
                case 146:
                    if (this.f9192l == null) {
                        this.f9192l = new zzib();
                    }
                    zzbfiVar = this.f9192l;
                    break;
                default:
                    if (!super.i(zzbezVar, iF)) {
                        return this;
                    }
                    continue;
            }
            zzbezVar.d(zzbfiVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    public final void d(zzbfa zzbfaVar) throws IOException {
        Integer num = this.f9183c;
        if (num != null) {
            zzbfaVar.w(9, num.intValue());
        }
        String str = this.f9184d;
        if (str != null) {
            zzbfaVar.q(10, str);
        }
        Integer num2 = this.f9185e;
        int i8 = 0;
        if (num2 != null) {
            int iIntValue = num2.intValue();
            zzbfaVar.v(11, 0);
            zzbfaVar.n(iIntValue);
        }
        Integer num3 = this.f9186f;
        if (num3 != null) {
            zzbfaVar.w(12, num3.intValue());
        }
        zzit zzitVar = this.f9187g;
        if (zzitVar != null) {
            zzbfaVar.c(13, zzitVar);
        }
        long[] jArr = this.f9188h;
        if (jArr != null && jArr.length > 0) {
            while (true) {
                long[] jArr2 = this.f9188h;
                if (i8 >= jArr2.length) {
                    break;
                }
                zzbfaVar.b(14, jArr2[i8]);
                i8++;
            }
        }
        zzig zzigVar = this.f9189i;
        if (zzigVar != null) {
            zzbfaVar.c(15, zzigVar);
        }
        zzih zzihVar = this.f9190j;
        if (zzihVar != null) {
            zzbfaVar.c(16, zzihVar);
        }
        zzim zzimVar = this.f9191k;
        if (zzimVar != null) {
            zzbfaVar.c(17, zzimVar);
        }
        zzib zzibVar = this.f9192l;
        if (zzibVar != null) {
            zzbfaVar.c(18, zzibVar);
        }
        super.d(zzbfaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    protected final int h() {
        long[] jArr;
        int iH = super.h();
        Integer num = this.f9183c;
        if (num != null) {
            iH += zzbfa.x(9, num.intValue());
        }
        String str = this.f9184d;
        if (str != null) {
            iH += zzbfa.s(10, str);
        }
        Integer num2 = this.f9185e;
        if (num2 != null) {
            iH += zzbfa.i(11) + zzbfa.k(num2.intValue());
        }
        Integer num3 = this.f9186f;
        if (num3 != null) {
            iH += zzbfa.x(12, num3.intValue());
        }
        zzit zzitVar = this.f9187g;
        if (zzitVar != null) {
            iH += zzbfa.g(13, zzitVar);
        }
        long[] jArr2 = this.f9188h;
        if (jArr2 != null && jArr2.length > 0) {
            int i8 = 0;
            int iC = 0;
            while (true) {
                jArr = this.f9188h;
                if (i8 >= jArr.length) {
                    break;
                }
                iC += zzbfa.C(jArr[i8]);
                i8++;
            }
            iH = iH + iC + (jArr.length * 1);
        }
        zzig zzigVar = this.f9189i;
        if (zzigVar != null) {
            iH += zzbfa.g(15, zzigVar);
        }
        zzih zzihVar = this.f9190j;
        if (zzihVar != null) {
            iH += zzbfa.g(16, zzihVar);
        }
        zzim zzimVar = this.f9191k;
        if (zzimVar != null) {
            iH += zzbfa.g(17, zzimVar);
        }
        zzib zzibVar = this.f9192l;
        return zzibVar != null ? iH + zzbfa.g(18, zzibVar) : iH;
    }
}
