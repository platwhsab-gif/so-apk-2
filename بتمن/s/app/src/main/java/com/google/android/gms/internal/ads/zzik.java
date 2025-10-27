package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzik extends zzbfc<zzik> {

    /* renamed from: c, reason: collision with root package name */
    private Integer f9197c = null;

    /* renamed from: d, reason: collision with root package name */
    private int[] f9198d = zzbfl.f8642a;

    public zzik() {
        this.f8631b = null;
        this.f8641a = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.ads.zzbfi
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public final zzik a(zzbez zzbezVar) throws IOException {
        while (true) {
            int iF = zzbezVar.f();
            if (iF == 0) {
                return this;
            }
            if (iF == 8) {
                int iA = zzbezVar.a();
                try {
                    this.f9197c = Integer.valueOf(zzia.a(zzbezVar.k()));
                } catch (IllegalArgumentException unused) {
                    zzbezVar.u(iA);
                    i(zzbezVar, iF);
                }
            } else if (iF == 16) {
                int iA2 = zzbfl.a(zzbezVar, 16);
                int[] iArr = this.f9198d;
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
                this.f9198d = iArr2;
            } else if (iF == 18) {
                int iR = zzbezVar.r(zzbezVar.k());
                int iA3 = zzbezVar.a();
                int i9 = 0;
                while (zzbezVar.o() > 0) {
                    zzbezVar.k();
                    i9++;
                }
                zzbezVar.u(iA3);
                int[] iArr3 = this.f9198d;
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
                this.f9198d = iArr4;
                zzbezVar.s(iR);
            } else if (!super.i(zzbezVar, iF)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    public final void d(zzbfa zzbfaVar) throws IOException {
        Integer num = this.f9197c;
        if (num != null) {
            zzbfaVar.w(1, num.intValue());
        }
        int[] iArr = this.f9198d;
        if (iArr != null && iArr.length > 0) {
            int i8 = 0;
            while (true) {
                int[] iArr2 = this.f9198d;
                if (i8 >= iArr2.length) {
                    break;
                }
                zzbfaVar.w(2, iArr2[i8]);
                i8++;
            }
        }
        super.d(zzbfaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    protected final int h() {
        int iH = super.h();
        Integer num = this.f9197c;
        if (num != null) {
            iH += zzbfa.x(1, num.intValue());
        }
        int[] iArr = this.f9198d;
        if (iArr == null || iArr.length <= 0) {
            return iH;
        }
        int i8 = 0;
        int iJ = 0;
        while (true) {
            int[] iArr2 = this.f9198d;
            if (i8 >= iArr2.length) {
                return iH + iJ + (iArr2.length * 1);
            }
            iJ += zzbfa.j(iArr2[i8]);
            i8++;
        }
    }
}
