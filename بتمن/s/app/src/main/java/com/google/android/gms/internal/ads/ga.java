package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
final class ga extends zzbaq {

    /* renamed from: f, reason: collision with root package name */
    private final byte[] f6651f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f6652g;

    /* renamed from: h, reason: collision with root package name */
    private int f6653h;

    /* renamed from: i, reason: collision with root package name */
    private int f6654i;

    /* renamed from: j, reason: collision with root package name */
    private int f6655j;

    /* renamed from: k, reason: collision with root package name */
    private int f6656k;

    /* renamed from: l, reason: collision with root package name */
    private int f6657l;

    /* renamed from: m, reason: collision with root package name */
    private int f6658m;

    private ga(byte[] bArr, int i8, int i9, boolean z8) {
        super();
        this.f6658m = Integer.MAX_VALUE;
        this.f6651f = bArr;
        this.f6653h = i9 + i8;
        this.f6655j = i8;
        this.f6656k = i8;
        this.f6652g = z8;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0066, code lost:
    
        if (r2[r3] >= 0) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final int D() throws java.io.IOException {
        /*
            r5 = this;
            int r0 = r5.f6655j
            int r1 = r5.f6653h
            if (r1 == r0) goto L6b
            byte[] r2 = r5.f6651f
            int r3 = r0 + 1
            r0 = r2[r0]
            if (r0 < 0) goto L11
            r5.f6655j = r3
            return r0
        L11:
            int r1 = r1 - r3
            r4 = 9
            if (r1 < r4) goto L6b
            int r1 = r3 + 1
            r3 = r2[r3]
            int r3 = r3 << 7
            r0 = r0 ^ r3
            if (r0 >= 0) goto L22
            r0 = r0 ^ (-128(0xffffffffffffff80, float:NaN))
            goto L68
        L22:
            int r3 = r1 + 1
            r1 = r2[r1]
            int r1 = r1 << 14
            r0 = r0 ^ r1
            if (r0 < 0) goto L2f
            r0 = r0 ^ 16256(0x3f80, float:2.278E-41)
        L2d:
            r1 = r3
            goto L68
        L2f:
            int r1 = r3 + 1
            r3 = r2[r3]
            int r3 = r3 << 21
            r0 = r0 ^ r3
            if (r0 >= 0) goto L3d
            r2 = -2080896(0xffffffffffe03f80, float:NaN)
            r0 = r0 ^ r2
            goto L68
        L3d:
            int r3 = r1 + 1
            r1 = r2[r1]
            int r4 = r1 << 28
            r0 = r0 ^ r4
            r4 = 266354560(0xfe03f80, float:2.2112565E-29)
            r0 = r0 ^ r4
            if (r1 >= 0) goto L2d
            int r1 = r3 + 1
            r3 = r2[r3]
            if (r3 >= 0) goto L68
            int r3 = r1 + 1
            r1 = r2[r1]
            if (r1 >= 0) goto L2d
            int r1 = r3 + 1
            r3 = r2[r3]
            if (r3 >= 0) goto L68
            int r3 = r1 + 1
            r1 = r2[r1]
            if (r1 >= 0) goto L2d
            int r1 = r3 + 1
            r2 = r2[r3]
            if (r2 < 0) goto L6b
        L68:
            r5.f6655j = r1
            return r0
        L6b:
            long r0 = r5.t()
            int r1 = (int) r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.ga.D():int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b0, code lost:
    
        if (r2[r0] >= 0) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final long E() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 189
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.ga.E():long");
    }

    private final int F() throws IOException {
        int i8 = this.f6655j;
        if (this.f6653h - i8 < 4) {
            throw zzbbu.a();
        }
        byte[] bArr = this.f6651f;
        this.f6655j = i8 + 4;
        return ((bArr[i8 + 3] & 255) << 24) | (bArr[i8] & 255) | ((bArr[i8 + 1] & 255) << 8) | ((bArr[i8 + 2] & 255) << 16);
    }

    private final long G() throws IOException {
        int i8 = this.f6655j;
        if (this.f6653h - i8 < 8) {
            throw zzbbu.a();
        }
        byte[] bArr = this.f6651f;
        this.f6655j = i8 + 8;
        return ((bArr[i8 + 7] & 255) << 56) | (bArr[i8] & 255) | ((bArr[i8 + 1] & 255) << 8) | ((bArr[i8 + 2] & 255) << 16) | ((bArr[i8 + 3] & 255) << 24) | ((bArr[i8 + 4] & 255) << 32) | ((bArr[i8 + 5] & 255) << 40) | ((bArr[i8 + 6] & 255) << 48);
    }

    private final void H() {
        int i8 = this.f6653h + this.f6654i;
        this.f6653h = i8;
        int i9 = i8 - this.f6656k;
        int i10 = this.f6658m;
        if (i9 <= i10) {
            this.f6654i = 0;
            return;
        }
        int i11 = i9 - i10;
        this.f6654i = i11;
        this.f6653h = i8 - i11;
    }

    private final byte I() throws IOException {
        int i8 = this.f6655j;
        if (i8 == this.f6653h) {
            throw zzbbu.a();
        }
        byte[] bArr = this.f6651f;
        this.f6655j = i8 + 1;
        return bArr[i8];
    }

    @Override // com.google.android.gms.internal.ads.zzbaq
    public final void A(int i8) throws IOException {
        if (i8 >= 0) {
            int i9 = this.f6653h;
            int i10 = this.f6655j;
            if (i8 <= i9 - i10) {
                this.f6655j = i10 + i8;
                return;
            }
        }
        if (i8 >= 0) {
            throw zzbbu.a();
        }
        throw zzbbu.b();
    }

    @Override // com.google.android.gms.internal.ads.zzbaq
    public final double a() throws IOException {
        return Double.longBitsToDouble(G());
    }

    @Override // com.google.android.gms.internal.ads.zzbaq
    public final float b() throws IOException {
        return Float.intBitsToFloat(F());
    }

    @Override // com.google.android.gms.internal.ads.zzbaq
    public final String c() throws IOException {
        int iD = D();
        if (iD > 0) {
            int i8 = this.f6653h;
            int i9 = this.f6655j;
            if (iD <= i8 - i9) {
                String str = new String(this.f6651f, i9, iD, zzbbq.f8579a);
                this.f6655j += iD;
                return str;
            }
        }
        if (iD == 0) {
            return "";
        }
        if (iD < 0) {
            throw zzbbu.b();
        }
        throw zzbbu.a();
    }

    @Override // com.google.android.gms.internal.ads.zzbaq
    public final int e() throws IOException {
        if (u()) {
            this.f6657l = 0;
            return 0;
        }
        int iD = D();
        this.f6657l = iD;
        if ((iD >>> 3) != 0) {
            return iD;
        }
        throw zzbbu.d();
    }

    @Override // com.google.android.gms.internal.ads.zzbaq
    public final long f() throws IOException {
        return E();
    }

    @Override // com.google.android.gms.internal.ads.zzbaq
    public final long g() throws IOException {
        return E();
    }

    @Override // com.google.android.gms.internal.ads.zzbaq
    public final int h() throws IOException {
        return D();
    }

    @Override // com.google.android.gms.internal.ads.zzbaq
    public final long i() throws IOException {
        return G();
    }

    @Override // com.google.android.gms.internal.ads.zzbaq
    public final int j() throws IOException {
        return F();
    }

    @Override // com.google.android.gms.internal.ads.zzbaq
    public final boolean k() throws IOException {
        return E() != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbaq
    public final String l() throws IOException {
        int iD = D();
        if (iD > 0) {
            int i8 = this.f6653h;
            int i9 = this.f6655j;
            if (iD <= i8 - i9) {
                if (!xc.g(this.f6651f, i9, i9 + iD)) {
                    throw zzbbu.h();
                }
                int i10 = this.f6655j;
                this.f6655j = i10 + iD;
                return new String(this.f6651f, i10, iD, zzbbq.f8579a);
            }
        }
        if (iD == 0) {
            return "";
        }
        if (iD <= 0) {
            throw zzbbu.b();
        }
        throw zzbbu.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    @Override // com.google.android.gms.internal.ads.zzbaq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.internal.ads.zzbah m() throws java.io.IOException {
        /*
            r3 = this;
            int r0 = r3.D()
            if (r0 <= 0) goto L19
            int r1 = r3.f6653h
            int r2 = r3.f6655j
            int r1 = r1 - r2
            if (r0 > r1) goto L19
            byte[] r1 = r3.f6651f
            com.google.android.gms.internal.ads.zzbah r1 = com.google.android.gms.internal.ads.zzbah.n(r1, r2, r0)
            int r2 = r3.f6655j
            int r2 = r2 + r0
            r3.f6655j = r2
            return r1
        L19:
            if (r0 != 0) goto L1e
            com.google.android.gms.internal.ads.zzbah r0 = com.google.android.gms.internal.ads.zzbah.f8521h
            return r0
        L1e:
            if (r0 <= 0) goto L31
            int r1 = r3.f6653h
            int r2 = r3.f6655j
            int r1 = r1 - r2
            if (r0 > r1) goto L31
            int r0 = r0 + r2
            r3.f6655j = r0
            byte[] r1 = r3.f6651f
            byte[] r0 = java.util.Arrays.copyOfRange(r1, r2, r0)
            goto L37
        L31:
            if (r0 > 0) goto L41
            if (r0 != 0) goto L3c
            byte[] r0 = com.google.android.gms.internal.ads.zzbbq.f8581c
        L37:
            com.google.android.gms.internal.ads.zzbah r0 = com.google.android.gms.internal.ads.zzbah.s(r0)
            return r0
        L3c:
            com.google.android.gms.internal.ads.zzbbu r0 = com.google.android.gms.internal.ads.zzbbu.b()
            throw r0
        L41:
            com.google.android.gms.internal.ads.zzbbu r0 = com.google.android.gms.internal.ads.zzbbu.a()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.ga.m():com.google.android.gms.internal.ads.zzbah");
    }

    @Override // com.google.android.gms.internal.ads.zzbaq
    public final int n() throws IOException {
        return D();
    }

    @Override // com.google.android.gms.internal.ads.zzbaq
    public final int o() throws IOException {
        return D();
    }

    @Override // com.google.android.gms.internal.ads.zzbaq
    public final int p() throws IOException {
        return F();
    }

    @Override // com.google.android.gms.internal.ads.zzbaq
    public final long q() throws IOException {
        return G();
    }

    @Override // com.google.android.gms.internal.ads.zzbaq
    public final int r() throws IOException {
        return zzbaq.B(D());
    }

    @Override // com.google.android.gms.internal.ads.zzbaq
    public final long s() throws IOException {
        return zzbaq.C(E());
    }

    @Override // com.google.android.gms.internal.ads.zzbaq
    final long t() throws IOException {
        long j8 = 0;
        for (int i8 = 0; i8 < 64; i8 += 7) {
            j8 |= (r3 & 127) << i8;
            if ((I() & 128) == 0) {
                return j8;
            }
        }
        throw zzbbu.c();
    }

    @Override // com.google.android.gms.internal.ads.zzbaq
    public final boolean u() throws IOException {
        return this.f6655j == this.f6653h;
    }

    @Override // com.google.android.gms.internal.ads.zzbaq
    public final int v() {
        return this.f6655j - this.f6656k;
    }

    @Override // com.google.android.gms.internal.ads.zzbaq
    public final void w(int i8) throws zzbbu {
        if (this.f6657l != i8) {
            throw zzbbu.e();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbaq
    public final boolean x(int i8) throws IOException {
        int iE;
        int i9 = i8 & 7;
        int i10 = 0;
        if (i9 == 0) {
            if (this.f6653h - this.f6655j < 10) {
                while (i10 < 10) {
                    if (I() < 0) {
                        i10++;
                    }
                }
                throw zzbbu.c();
            }
            while (i10 < 10) {
                byte[] bArr = this.f6651f;
                int i11 = this.f6655j;
                this.f6655j = i11 + 1;
                if (bArr[i11] < 0) {
                    i10++;
                }
            }
            throw zzbbu.c();
            return true;
        }
        if (i9 == 1) {
            A(8);
            return true;
        }
        if (i9 == 2) {
            A(D());
            return true;
        }
        if (i9 != 3) {
            if (i9 == 4) {
                return false;
            }
            if (i9 != 5) {
                throw zzbbu.f();
            }
            A(4);
            return true;
        }
        do {
            iE = e();
            if (iE == 0) {
                break;
            }
        } while (x(iE));
        w(((i8 >>> 3) << 3) | 4);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzbaq
    public final int y(int i8) throws zzbbu {
        if (i8 < 0) {
            throw zzbbu.b();
        }
        int iV = i8 + v();
        int i9 = this.f6658m;
        if (iV > i9) {
            throw zzbbu.a();
        }
        this.f6658m = iV;
        H();
        return i9;
    }

    @Override // com.google.android.gms.internal.ads.zzbaq
    public final void z(int i8) {
        this.f6658m = i8;
        H();
    }
}
