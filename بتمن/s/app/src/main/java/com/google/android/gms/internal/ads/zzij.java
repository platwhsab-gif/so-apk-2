package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzij extends zzbfc<zzij> {

    /* renamed from: c, reason: collision with root package name */
    private String f9193c = null;

    /* renamed from: d, reason: collision with root package name */
    private Integer f9194d = null;

    /* renamed from: e, reason: collision with root package name */
    private int[] f9195e = zzbfl.f8642a;

    /* renamed from: f, reason: collision with root package name */
    private zzis f9196f = null;

    public zzij() {
        this.f8631b = null;
        this.f8641a = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.ads.zzbfi
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public final zzij a(zzbez zzbezVar) throws IOException {
        while (true) {
            int iF = zzbezVar.f();
            if (iF == 0) {
                return this;
            }
            if (iF == 10) {
                this.f9193c = zzbezVar.c();
            } else if (iF == 16) {
                int iA = zzbezVar.a();
                try {
                    this.f9194d = Integer.valueOf(zzia.a(zzbezVar.k()));
                } catch (IllegalArgumentException unused) {
                    zzbezVar.u(iA);
                    i(zzbezVar, iF);
                }
            } else if (iF == 24) {
                int iA2 = zzbfl.a(zzbezVar, 24);
                int[] iArr = this.f9195e;
                int length = iArr == null ? 0 : iArr.length;
                int i8 = iA2 + length;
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
                this.f9195e = iArr2;
            } else if (iF == 26) {
                int iR = zzbezVar.r(zzbezVar.k());
                int iA3 = zzbezVar.a();
                int i9 = 0;
                while (zzbezVar.o() > 0) {
                    zzbezVar.k();
                    i9++;
                }
                zzbezVar.u(iA3);
                int[] iArr3 = this.f9195e;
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
                this.f9195e = iArr4;
                zzbezVar.s(iR);
            } else if (iF == 34) {
                if (this.f9196f == null) {
                    this.f9196f = new zzis();
                }
                zzbezVar.d(this.f9196f);
            } else if (!super.i(zzbezVar, iF)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    public final void d(zzbfa zzbfaVar) throws IOException {
        String str = this.f9193c;
        if (str != null) {
            zzbfaVar.q(1, str);
        }
        Integer num = this.f9194d;
        if (num != null) {
            zzbfaVar.w(2, num.intValue());
        }
        int[] iArr = this.f9195e;
        if (iArr != null && iArr.length > 0) {
            int i8 = 0;
            while (true) {
                int[] iArr2 = this.f9195e;
                if (i8 >= iArr2.length) {
                    break;
                }
                zzbfaVar.w(3, iArr2[i8]);
                i8++;
            }
        }
        zzis zzisVar = this.f9196f;
        if (zzisVar != null) {
            zzbfaVar.c(4, zzisVar);
        }
        super.d(zzbfaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    protected final int h() {
        int[] iArr;
        int iH = super.h();
        String str = this.f9193c;
        if (str != null) {
            iH += zzbfa.s(1, str);
        }
        Integer num = this.f9194d;
        if (num != null) {
            iH += zzbfa.x(2, num.intValue());
        }
        int[] iArr2 = this.f9195e;
        if (iArr2 != null && iArr2.length > 0) {
            int i8 = 0;
            int iJ = 0;
            while (true) {
                iArr = this.f9195e;
                if (i8 >= iArr.length) {
                    break;
                }
                iJ += zzbfa.j(iArr[i8]);
                i8++;
            }
            iH = iH + iJ + (iArr.length * 1);
        }
        zzis zzisVar = this.f9196f;
        return zzisVar != null ? iH + zzbfa.g(4, zzisVar) : iH;
    }
}
