package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzbbo;
import java.io.IOException;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class zzbef {

    /* renamed from: f, reason: collision with root package name */
    private static final zzbef f8609f = new zzbef(0, new int[0], new Object[0], false);

    /* renamed from: a, reason: collision with root package name */
    private int f8610a;

    /* renamed from: b, reason: collision with root package name */
    private int[] f8611b;

    /* renamed from: c, reason: collision with root package name */
    private Object[] f8612c;

    /* renamed from: d, reason: collision with root package name */
    private int f8613d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f8614e;

    private zzbef() {
        this(0, new int[8], new Object[8], true);
    }

    private zzbef(int i8, int[] iArr, Object[] objArr, boolean z8) {
        this.f8613d = -1;
        this.f8610a = i8;
        this.f8611b = iArr;
        this.f8612c = objArr;
        this.f8614e = z8;
    }

    static zzbef a(zzbef zzbefVar, zzbef zzbefVar2) {
        int i8 = zzbefVar.f8610a + zzbefVar2.f8610a;
        int[] iArrCopyOf = Arrays.copyOf(zzbefVar.f8611b, i8);
        System.arraycopy(zzbefVar2.f8611b, 0, iArrCopyOf, zzbefVar.f8610a, zzbefVar2.f8610a);
        Object[] objArrCopyOf = Arrays.copyOf(zzbefVar.f8612c, i8);
        System.arraycopy(zzbefVar2.f8612c, 0, objArrCopyOf, zzbefVar.f8610a, zzbefVar2.f8610a);
        return new zzbef(i8, iArrCopyOf, objArrCopyOf, true);
    }

    public static zzbef f() {
        return f8609f;
    }

    static zzbef g() {
        return new zzbef();
    }

    private static void j(int i8, Object obj, hd hdVar) throws IOException {
        int i9 = i8 >>> 3;
        int i10 = i8 & 7;
        if (i10 == 0) {
            hdVar.o(i9, ((Long) obj).longValue());
            return;
        }
        if (i10 == 1) {
            hdVar.h(i9, ((Long) obj).longValue());
            return;
        }
        if (i10 == 2) {
            hdVar.u(i9, (zzbah) obj);
            return;
        }
        if (i10 != 3) {
            if (i10 != 5) {
                throw new RuntimeException(zzbbu.f());
            }
            hdVar.F(i9, ((Integer) obj).intValue());
        } else if (hdVar.J() == zzbbo.zze.f8576l) {
            hdVar.O(i9);
            ((zzbef) obj).k(hdVar);
            hdVar.z(i9);
        } else {
            hdVar.z(i9);
            ((zzbef) obj).k(hdVar);
            hdVar.O(i9);
        }
    }

    final void b(hd hdVar) throws IOException {
        if (hdVar.J() == zzbbo.zze.f8577m) {
            for (int i8 = this.f8610a - 1; i8 >= 0; i8--) {
                hdVar.i(this.f8611b[i8] >>> 3, this.f8612c[i8]);
            }
            return;
        }
        for (int i9 = 0; i9 < this.f8610a; i9++) {
            hdVar.i(this.f8611b[i9] >>> 3, this.f8612c[i9]);
        }
    }

    final void c(StringBuilder sb, int i8) {
        for (int i9 = 0; i9 < this.f8610a; i9++) {
            ob.c(sb, i8, String.valueOf(this.f8611b[i9] >>> 3), this.f8612c[i9]);
        }
    }

    public final void d() {
        this.f8614e = false;
    }

    public final int e() {
        int iX;
        int i8 = this.f8613d;
        if (i8 != -1) {
            return i8;
        }
        int i9 = 0;
        for (int i10 = 0; i10 < this.f8610a; i10++) {
            int i11 = this.f8611b[i10];
            int i12 = i11 >>> 3;
            int i13 = i11 & 7;
            if (i13 == 0) {
                iX = zzbav.X(i12, ((Long) this.f8612c[i10]).longValue());
            } else if (i13 == 1) {
                iX = zzbav.f0(i12, ((Long) this.f8612c[i10]).longValue());
            } else if (i13 == 2) {
                iX = zzbav.G(i12, (zzbah) this.f8612c[i10]);
            } else if (i13 == 3) {
                iX = (zzbav.M(i12) << 1) + ((zzbef) this.f8612c[i10]).e();
            } else {
                if (i13 != 5) {
                    throw new IllegalStateException(zzbbu.f());
                }
                iX = zzbav.B0(i12, ((Integer) this.f8612c[i10]).intValue());
            }
            i9 += iX;
        }
        this.f8613d = i9;
        return i9;
    }

    public final boolean equals(Object obj) {
        boolean z8;
        boolean z9;
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzbef)) {
            return false;
        }
        zzbef zzbefVar = (zzbef) obj;
        int i8 = this.f8610a;
        if (i8 == zzbefVar.f8610a) {
            int[] iArr = this.f8611b;
            int[] iArr2 = zzbefVar.f8611b;
            int i9 = 0;
            while (true) {
                if (i9 >= i8) {
                    z8 = true;
                    break;
                }
                if (iArr[i9] != iArr2[i9]) {
                    z8 = false;
                    break;
                }
                i9++;
            }
            if (z8) {
                Object[] objArr = this.f8612c;
                Object[] objArr2 = zzbefVar.f8612c;
                int i10 = this.f8610a;
                int i11 = 0;
                while (true) {
                    if (i11 >= i10) {
                        z9 = true;
                        break;
                    }
                    if (!objArr[i11].equals(objArr2[i11])) {
                        z9 = false;
                        break;
                    }
                    i11++;
                }
                if (z9) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int h() {
        int i8 = this.f8613d;
        if (i8 != -1) {
            return i8;
        }
        int iW = 0;
        for (int i9 = 0; i9 < this.f8610a; i9++) {
            iW += zzbav.W(this.f8611b[i9] >>> 3, (zzbah) this.f8612c[i9]);
        }
        this.f8613d = iW;
        return iW;
    }

    public final int hashCode() {
        int i8 = this.f8610a;
        int i9 = (i8 + 527) * 31;
        int[] iArr = this.f8611b;
        int iHashCode = 17;
        int i10 = 17;
        for (int i11 = 0; i11 < i8; i11++) {
            i10 = (i10 * 31) + iArr[i11];
        }
        int i12 = (i9 + i10) * 31;
        Object[] objArr = this.f8612c;
        int i13 = this.f8610a;
        for (int i14 = 0; i14 < i13; i14++) {
            iHashCode = (iHashCode * 31) + objArr[i14].hashCode();
        }
        return i12 + iHashCode;
    }

    final void i(int i8, Object obj) {
        if (!this.f8614e) {
            throw new UnsupportedOperationException();
        }
        int i9 = this.f8610a;
        int[] iArr = this.f8611b;
        if (i9 == iArr.length) {
            int i10 = i9 + (i9 < 4 ? 8 : i9 >> 1);
            this.f8611b = Arrays.copyOf(iArr, i10);
            this.f8612c = Arrays.copyOf(this.f8612c, i10);
        }
        int[] iArr2 = this.f8611b;
        int i11 = this.f8610a;
        iArr2[i11] = i8;
        this.f8612c[i11] = obj;
        this.f8610a = i11 + 1;
    }

    public final void k(hd hdVar) throws IOException {
        if (this.f8610a == 0) {
            return;
        }
        if (hdVar.J() == zzbbo.zze.f8576l) {
            for (int i8 = 0; i8 < this.f8610a; i8++) {
                j(this.f8611b[i8], this.f8612c[i8], hdVar);
            }
            return;
        }
        for (int i9 = this.f8610a - 1; i9 >= 0; i9--) {
            j(this.f8611b[i9], this.f8612c[i9], hdVar);
        }
    }
}
