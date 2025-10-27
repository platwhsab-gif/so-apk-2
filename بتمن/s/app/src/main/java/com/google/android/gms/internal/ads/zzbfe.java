package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class zzbfe implements Cloneable {

    /* renamed from: k, reason: collision with root package name */
    private static final id f8633k = new id();

    /* renamed from: g, reason: collision with root package name */
    private boolean f8634g;

    /* renamed from: h, reason: collision with root package name */
    private int[] f8635h;

    /* renamed from: i, reason: collision with root package name */
    private id[] f8636i;

    /* renamed from: j, reason: collision with root package name */
    private int f8637j;

    zzbfe() {
        this(10);
    }

    private zzbfe(int i8) {
        this.f8634g = false;
        int iC = c(i8);
        this.f8635h = new int[iC];
        this.f8636i = new id[iC];
        this.f8637j = 0;
    }

    private static int c(int i8) {
        int i9 = i8 << 2;
        int i10 = 4;
        while (true) {
            if (i10 >= 32) {
                break;
            }
            int i11 = (1 << i10) - 12;
            if (i9 <= i11) {
                i9 = i11;
                break;
            }
            i10++;
        }
        return i9 / 4;
    }

    private final int i(int i8) {
        int i9 = this.f8637j - 1;
        int i10 = 0;
        while (i10 <= i9) {
            int i11 = (i10 + i9) >>> 1;
            int i12 = this.f8635h[i11];
            if (i12 < i8) {
                i10 = i11 + 1;
            } else {
                if (i12 <= i8) {
                    return i11;
                }
                i9 = i11 - 1;
            }
        }
        return i10 ^ (-1);
    }

    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        int i8 = this.f8637j;
        zzbfe zzbfeVar = new zzbfe(i8);
        System.arraycopy(this.f8635h, 0, zzbfeVar.f8635h, 0, i8);
        for (int i9 = 0; i9 < i8; i9++) {
            id[] idVarArr = this.f8636i;
            if (idVarArr[i9] != null) {
                zzbfeVar.f8636i[i9] = (id) idVarArr[i9].clone();
            }
        }
        zzbfeVar.f8637j = i8;
        return zzbfeVar;
    }

    final int d() {
        return this.f8637j;
    }

    public final boolean equals(Object obj) {
        boolean z8;
        boolean z9;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzbfe)) {
            return false;
        }
        zzbfe zzbfeVar = (zzbfe) obj;
        int i8 = this.f8637j;
        if (i8 != zzbfeVar.f8637j) {
            return false;
        }
        int[] iArr = this.f8635h;
        int[] iArr2 = zzbfeVar.f8635h;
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
            id[] idVarArr = this.f8636i;
            id[] idVarArr2 = zzbfeVar.f8636i;
            int i10 = this.f8637j;
            int i11 = 0;
            while (true) {
                if (i11 >= i10) {
                    z9 = true;
                    break;
                }
                if (!idVarArr[i11].equals(idVarArr2[i11])) {
                    z9 = false;
                    break;
                }
                i11++;
            }
            if (z9) {
                return true;
            }
        }
        return false;
    }

    final void f(int i8, id idVar) {
        int i9 = i(i8);
        if (i9 >= 0) {
            this.f8636i[i9] = idVar;
            return;
        }
        int i10 = i9 ^ (-1);
        int i11 = this.f8637j;
        if (i10 < i11) {
            id[] idVarArr = this.f8636i;
            if (idVarArr[i10] == f8633k) {
                this.f8635h[i10] = i8;
                idVarArr[i10] = idVar;
                return;
            }
        }
        if (i11 >= this.f8635h.length) {
            int iC = c(i11 + 1);
            int[] iArr = new int[iC];
            id[] idVarArr2 = new id[iC];
            int[] iArr2 = this.f8635h;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            id[] idVarArr3 = this.f8636i;
            System.arraycopy(idVarArr3, 0, idVarArr2, 0, idVarArr3.length);
            this.f8635h = iArr;
            this.f8636i = idVarArr2;
        }
        int i12 = this.f8637j;
        if (i12 - i10 != 0) {
            int[] iArr3 = this.f8635h;
            int i13 = i10 + 1;
            System.arraycopy(iArr3, i10, iArr3, i13, i12 - i10);
            id[] idVarArr4 = this.f8636i;
            System.arraycopy(idVarArr4, i10, idVarArr4, i13, this.f8637j - i10);
        }
        this.f8635h[i10] = i8;
        this.f8636i[i10] = idVar;
        this.f8637j++;
    }

    final id g(int i8) {
        int i9 = i(i8);
        if (i9 < 0) {
            return null;
        }
        id[] idVarArr = this.f8636i;
        if (idVarArr[i9] == f8633k) {
            return null;
        }
        return idVarArr[i9];
    }

    final id h(int i8) {
        return this.f8636i[i8];
    }

    public final int hashCode() {
        int iHashCode = 17;
        for (int i8 = 0; i8 < this.f8637j; i8++) {
            iHashCode = (((iHashCode * 31) + this.f8635h[i8]) * 31) + this.f8636i[i8].hashCode();
        }
        return iHashCode;
    }
}
