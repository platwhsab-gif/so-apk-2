package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzbg extends zzbfc<zzbg> {

    /* renamed from: c, reason: collision with root package name */
    public byte[][] f8707c = zzbfl.f8648g;

    /* renamed from: d, reason: collision with root package name */
    public byte[] f8708d = null;

    /* renamed from: e, reason: collision with root package name */
    private Integer f8709e;

    /* renamed from: f, reason: collision with root package name */
    public Integer f8710f;

    public zzbg() {
        this.f8641a = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.ads.zzbfi
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public final zzbg a(zzbez zzbezVar) throws IOException {
        while (true) {
            int iF = zzbezVar.f();
            if (iF == 0) {
                return this;
            }
            if (iF == 10) {
                int iA = zzbfl.a(zzbezVar, 10);
                byte[][] bArr = this.f8707c;
                int length = bArr == null ? 0 : bArr.length;
                int i8 = iA + length;
                byte[][] bArr2 = new byte[i8][];
                if (length != 0) {
                    System.arraycopy(bArr, 0, bArr2, 0, length);
                }
                while (length < i8 - 1) {
                    bArr2[length] = zzbezVar.b();
                    zzbezVar.f();
                    length++;
                }
                bArr2[length] = zzbezVar.b();
                this.f8707c = bArr2;
            } else if (iF == 18) {
                this.f8708d = zzbezVar.b();
            } else if (iF == 24) {
                zzbezVar.a();
                this.f8709e = Integer.valueOf(zzaz.b(zzbezVar.k()));
            } else if (iF == 32) {
                int iA2 = zzbezVar.a();
                try {
                    this.f8710f = Integer.valueOf(zzaz.c(zzbezVar.k()));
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
        byte[][] bArr = this.f8707c;
        if (bArr != null && bArr.length > 0) {
            int i8 = 0;
            while (true) {
                byte[][] bArr2 = this.f8707c;
                if (i8 >= bArr2.length) {
                    break;
                }
                byte[] bArr3 = bArr2[i8];
                if (bArr3 != null) {
                    zzbfaVar.d(1, bArr3);
                }
                i8++;
            }
        }
        byte[] bArr4 = this.f8708d;
        if (bArr4 != null) {
            zzbfaVar.d(2, bArr4);
        }
        Integer num = this.f8709e;
        if (num != null) {
            zzbfaVar.w(3, num.intValue());
        }
        Integer num2 = this.f8710f;
        if (num2 != null) {
            zzbfaVar.w(4, num2.intValue());
        }
        super.d(zzbfaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbfc, com.google.android.gms.internal.ads.zzbfi
    protected final int h() {
        int iH = super.h();
        byte[][] bArr = this.f8707c;
        if (bArr != null && bArr.length > 0) {
            int i8 = 0;
            int iZ = 0;
            int i9 = 0;
            while (true) {
                byte[][] bArr2 = this.f8707c;
                if (i8 >= bArr2.length) {
                    break;
                }
                byte[] bArr3 = bArr2[i8];
                if (bArr3 != null) {
                    i9++;
                    iZ += zzbfa.z(bArr3);
                }
                i8++;
            }
            iH = iH + iZ + (i9 * 1);
        }
        byte[] bArr4 = this.f8708d;
        if (bArr4 != null) {
            iH += zzbfa.h(2, bArr4);
        }
        Integer num = this.f8709e;
        if (num != null) {
            iH += zzbfa.x(3, num.intValue());
        }
        Integer num2 = this.f8710f;
        return num2 != null ? iH + zzbfa.x(4, num2.intValue()) : iH;
    }
}
