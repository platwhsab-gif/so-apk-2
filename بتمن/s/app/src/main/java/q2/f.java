package q2;

import java.util.Collections;
import java.util.List;
import p2.a0;
import p2.w;
import v0.m2;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final List<byte[]> f16009a;

    /* renamed from: b, reason: collision with root package name */
    public final int f16010b;

    /* renamed from: c, reason: collision with root package name */
    public final int f16011c;

    /* renamed from: d, reason: collision with root package name */
    public final int f16012d;

    /* renamed from: e, reason: collision with root package name */
    public final float f16013e;

    /* renamed from: f, reason: collision with root package name */
    public final String f16014f;

    private f(List<byte[]> list, int i8, int i9, int i10, float f8, String str) {
        this.f16009a = list;
        this.f16010b = i8;
        this.f16011c = i9;
        this.f16012d = i10;
        this.f16013e = f8;
        this.f16014f = str;
    }

    public static f a(a0 a0Var) throws m2 {
        int i8;
        int i9;
        try {
            a0Var.P(21);
            int iC = a0Var.C() & 3;
            int iC2 = a0Var.C();
            int iE = a0Var.e();
            int i10 = 0;
            int i11 = 0;
            for (int i12 = 0; i12 < iC2; i12++) {
                a0Var.P(1);
                int I = a0Var.I();
                for (int i13 = 0; i13 < I; i13++) {
                    int I2 = a0Var.I();
                    i11 += I2 + 4;
                    a0Var.P(I2);
                }
            }
            a0Var.O(iE);
            byte[] bArr = new byte[i11];
            String strC = null;
            int i14 = 0;
            int i15 = 0;
            int i16 = -1;
            int i17 = -1;
            float f8 = 1.0f;
            while (i14 < iC2) {
                int iC3 = a0Var.C() & 127;
                int I3 = a0Var.I();
                int i18 = 0;
                while (i18 < I3) {
                    int I4 = a0Var.I();
                    byte[] bArr2 = p2.w.f15900a;
                    int i19 = iC2;
                    System.arraycopy(bArr2, i10, bArr, i15, bArr2.length);
                    int length = i15 + bArr2.length;
                    System.arraycopy(a0Var.d(), a0Var.e(), bArr, length, I4);
                    if (iC3 == 33 && i18 == 0) {
                        w.a aVarH = p2.w.h(bArr, length, length + I4);
                        int i20 = aVarH.f15911h;
                        i17 = aVarH.f15912i;
                        f8 = aVarH.f15913j;
                        i8 = iC3;
                        i9 = I3;
                        i16 = i20;
                        strC = p2.e.c(aVarH.f15904a, aVarH.f15905b, aVarH.f15906c, aVarH.f15907d, aVarH.f15908e, aVarH.f15909f);
                    } else {
                        i8 = iC3;
                        i9 = I3;
                    }
                    i15 = length + I4;
                    a0Var.P(I4);
                    i18++;
                    iC2 = i19;
                    iC3 = i8;
                    I3 = i9;
                    i10 = 0;
                }
                i14++;
                i10 = 0;
            }
            return new f(i11 == 0 ? Collections.emptyList() : Collections.singletonList(bArr), iC + 1, i16, i17, f8, strC);
        } catch (ArrayIndexOutOfBoundsException e8) {
            throw m2.a("Error parsing HEVC config", e8);
        }
    }
}
