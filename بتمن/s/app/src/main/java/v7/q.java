package v7;

import java.util.Arrays;

/* loaded from: classes.dex */
final class q extends f {

    /* renamed from: l, reason: collision with root package name */
    final transient byte[][] f17989l;

    /* renamed from: m, reason: collision with root package name */
    final transient int[] f17990m;

    q(c cVar, int i8) {
        super(null);
        u.b(cVar.f17947h, 0L, i8);
        o oVar = cVar.f17946g;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (i10 < i8) {
            int i12 = oVar.f17982c;
            int i13 = oVar.f17981b;
            if (i12 == i13) {
                throw new AssertionError("s.limit == s.pos");
            }
            i10 += i12 - i13;
            i11++;
            oVar = oVar.f17985f;
        }
        this.f17989l = new byte[i11][];
        this.f17990m = new int[i11 * 2];
        o oVar2 = cVar.f17946g;
        int i14 = 0;
        while (i9 < i8) {
            byte[][] bArr = this.f17989l;
            bArr[i14] = oVar2.f17980a;
            int i15 = oVar2.f17982c;
            int i16 = oVar2.f17981b;
            i9 += i15 - i16;
            if (i9 > i8) {
                i9 = i8;
            }
            int[] iArr = this.f17990m;
            iArr[i14] = i9;
            iArr[bArr.length + i14] = i16;
            oVar2.f17983d = true;
            i14++;
            oVar2 = oVar2.f17985f;
        }
    }

    private int B(int i8) {
        int iBinarySearch = Arrays.binarySearch(this.f17990m, 0, this.f17989l.length, i8 + 1);
        return iBinarySearch >= 0 ? iBinarySearch : iBinarySearch ^ (-1);
    }

    private f C() {
        return new f(y());
    }

    @Override // v7.f
    void A(c cVar) {
        int length = this.f17989l.length;
        int i8 = 0;
        int i9 = 0;
        while (i8 < length) {
            int[] iArr = this.f17990m;
            int i10 = iArr[length + i8];
            int i11 = iArr[i8];
            o oVar = new o(this.f17989l[i8], i10, (i10 + i11) - i9, true, false);
            o oVar2 = cVar.f17946g;
            if (oVar2 == null) {
                oVar.f17986g = oVar;
                oVar.f17985f = oVar;
                cVar.f17946g = oVar;
            } else {
                oVar2.f17986g.c(oVar);
            }
            i8++;
            i9 = i11;
        }
        cVar.f17947h += i9;
    }

    @Override // v7.f
    public String a() {
        return C().a();
    }

    @Override // v7.f
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (fVar.u() == u() && q(0, fVar, 0, u())) {
                return true;
            }
        }
        return false;
    }

    @Override // v7.f
    public int hashCode() {
        int i8 = this.f17953h;
        if (i8 != 0) {
            return i8;
        }
        int length = this.f17989l.length;
        int i9 = 0;
        int i10 = 0;
        int i11 = 1;
        while (i9 < length) {
            byte[] bArr = this.f17989l[i9];
            int[] iArr = this.f17990m;
            int i12 = iArr[length + i9];
            int i13 = iArr[i9];
            int i14 = (i13 - i10) + i12;
            while (i12 < i14) {
                i11 = (i11 * 31) + bArr[i12];
                i12++;
            }
            i9++;
            i10 = i13;
        }
        this.f17953h = i11;
        return i11;
    }

    @Override // v7.f
    public byte n(int i8) {
        u.b(this.f17990m[this.f17989l.length - 1], i8, 1L);
        int iB = B(i8);
        int i9 = iB == 0 ? 0 : this.f17990m[iB - 1];
        int[] iArr = this.f17990m;
        byte[][] bArr = this.f17989l;
        return bArr[iB][(i8 - i9) + iArr[bArr.length + iB]];
    }

    @Override // v7.f
    public String o() {
        return C().o();
    }

    @Override // v7.f
    public boolean q(int i8, f fVar, int i9, int i10) {
        if (i8 < 0 || i8 > u() - i10) {
            return false;
        }
        int iB = B(i8);
        while (i10 > 0) {
            int i11 = iB == 0 ? 0 : this.f17990m[iB - 1];
            int iMin = Math.min(i10, ((this.f17990m[iB] - i11) + i11) - i8);
            int[] iArr = this.f17990m;
            byte[][] bArr = this.f17989l;
            if (!fVar.r(i9, bArr[iB], (i8 - i11) + iArr[bArr.length + iB], iMin)) {
                return false;
            }
            i8 += iMin;
            i9 += iMin;
            i10 -= iMin;
            iB++;
        }
        return true;
    }

    @Override // v7.f
    public boolean r(int i8, byte[] bArr, int i9, int i10) {
        if (i8 < 0 || i8 > u() - i10 || i9 < 0 || i9 > bArr.length - i10) {
            return false;
        }
        int iB = B(i8);
        while (i10 > 0) {
            int i11 = iB == 0 ? 0 : this.f17990m[iB - 1];
            int iMin = Math.min(i10, ((this.f17990m[iB] - i11) + i11) - i8);
            int[] iArr = this.f17990m;
            byte[][] bArr2 = this.f17989l;
            if (!u.a(bArr2[iB], (i8 - i11) + iArr[bArr2.length + iB], bArr, i9, iMin)) {
                return false;
            }
            i8 += iMin;
            i9 += iMin;
            i10 -= iMin;
            iB++;
        }
        return true;
    }

    @Override // v7.f
    public f s() {
        return C().s();
    }

    @Override // v7.f
    public f t() {
        return C().t();
    }

    @Override // v7.f
    public String toString() {
        return C().toString();
    }

    @Override // v7.f
    public int u() {
        return this.f17990m[this.f17989l.length - 1];
    }

    @Override // v7.f
    public f w(int i8, int i9) {
        return C().w(i8, i9);
    }

    @Override // v7.f
    public f x() {
        return C().x();
    }

    @Override // v7.f
    public byte[] y() {
        int[] iArr = this.f17990m;
        byte[][] bArr = this.f17989l;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i8 = 0;
        int i9 = 0;
        while (i8 < length) {
            int[] iArr2 = this.f17990m;
            int i10 = iArr2[length + i8];
            int i11 = iArr2[i8];
            System.arraycopy(this.f17989l[i8], i10, bArr2, i9, i11 - i9);
            i8++;
            i9 = i11;
        }
        return bArr2;
    }

    @Override // v7.f
    public String z() {
        return C().z();
    }
}
