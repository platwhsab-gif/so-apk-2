package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzbd extends zzbfc<zzbd> {

    /* renamed from: c, reason: collision with root package name */
    private Long f8599c = null;

    /* renamed from: d, reason: collision with root package name */
    private Integer f8600d = null;

    /* renamed from: e, reason: collision with root package name */
    private Boolean f8601e = null;

    /* renamed from: f, reason: collision with root package name */
    private int[] f8602f = zzbfl.f8642a;

    /* renamed from: g, reason: collision with root package name */
    private Long f8603g = null;

    public zzbd() {
        this.f8641a = -1;
    }

    @Override // com.google.android.gms.internal.ads.zzbfi
    public final /* synthetic */ zzbfi a(zzbez zzbezVar) throws IOException {
        while (true) {
            int iF = zzbezVar.f();
            if (iF == 0) {
                return this;
            }
            if (iF == 8) {
                this.f8599c = Long.valueOf(zzbezVar.l());
            } else if (iF == 16) {
                this.f8600d = Integer.valueOf(zzbezVar.k());
            } else if (iF == 24) {
                this.f8601e = Boolean.valueOf(zzbezVar.i());
            } else if (iF == 32) {
                int iA = zzbfl.a(zzbezVar, 32);
                int[] iArr = this.f8602f;
                int length = iArr == null ? 0 : iArr.length;
                int i8 = iA + length;
                int[] iArr2 = new int[i8];
                if (length != 0) {
                    System.arraycopy(iArr, 0, iArr2, 0, length);
                }
                while (length < i8 - 1) {
                    iArr2[length] = zzbezVar.k();
                    zzbezVar.f();
                    length++;
                }
                iArr2[length] = zzbezVar.k();
                this.f8602f = iArr2;
            } else if (iF == 34) {
                int iR = zzbezVar.r(zzbezVar.k());
                int iA2 = zzbezVar.a();
                int i9 = 0;
                while (zzbezVar.o() > 0) {
                    zzbezVar.k();
                    i9++;
                }
                zzbezVar.u(iA2);
                int[] iArr3 = this.f8602f;
                int length2 = iArr3 == null ? 0 : iArr3.length;
                int i10 = i9 + length2;
                int[] iArr4 = new int[i10];
                if (length2 != 0) {
                    System.arraycopy(iArr3, 0, iArr4, 0, length2);
                }
                while (length2 < i10) {
                    iArr4[length2] = zzbezVar.k();
                    length2++;
                }
                this.f8602f = iArr4;
                zzbezVar.s(iR);
            } else if (iF == 40) {
                this.f8603g = Long.valueOf(zzbezVar.l());
            } else if (!super.i(zzbezVar, iF)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    public final void d(zzbfa zzbfaVar) throws IOException {
        Long l8 = this.f8599c;
        if (l8 != null) {
            zzbfaVar.t(1, l8.longValue());
        }
        Integer num = this.f8600d;
        if (num != null) {
            zzbfaVar.w(2, num.intValue());
        }
        Boolean bool = this.f8601e;
        if (bool != null) {
            zzbfaVar.r(3, bool.booleanValue());
        }
        int[] iArr = this.f8602f;
        if (iArr != null && iArr.length > 0) {
            int i8 = 0;
            while (true) {
                int[] iArr2 = this.f8602f;
                if (i8 >= iArr2.length) {
                    break;
                }
                zzbfaVar.w(4, iArr2[i8]);
                i8++;
            }
        }
        Long l9 = this.f8603g;
        if (l9 != null) {
            zzbfaVar.b(5, l9.longValue());
        }
        super.d(zzbfaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    protected final int h() {
        int[] iArr;
        int iH = super.h();
        Long l8 = this.f8599c;
        if (l8 != null) {
            iH += zzbfa.l(1, l8.longValue());
        }
        Integer num = this.f8600d;
        if (num != null) {
            iH += zzbfa.x(2, num.intValue());
        }
        Boolean bool = this.f8601e;
        if (bool != null) {
            bool.booleanValue();
            iH += zzbfa.i(3) + 1;
        }
        int[] iArr2 = this.f8602f;
        if (iArr2 != null && iArr2.length > 0) {
            int i8 = 0;
            int iJ = 0;
            while (true) {
                iArr = this.f8602f;
                if (i8 >= iArr.length) {
                    break;
                }
                iJ += zzbfa.j(iArr[i8]);
                i8++;
            }
            iH = iH + iJ + (iArr.length * 1);
        }
        Long l9 = this.f8603g;
        return l9 != null ? iH + zzbfa.o(5, l9.longValue()) : iH;
    }
}
