package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzbez {

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f8616a;

    /* renamed from: b, reason: collision with root package name */
    private final int f8617b;

    /* renamed from: c, reason: collision with root package name */
    private final int f8618c;

    /* renamed from: d, reason: collision with root package name */
    private int f8619d;

    /* renamed from: e, reason: collision with root package name */
    private int f8620e;

    /* renamed from: f, reason: collision with root package name */
    private int f8621f;

    /* renamed from: g, reason: collision with root package name */
    private int f8622g;

    /* renamed from: i, reason: collision with root package name */
    private int f8624i;

    /* renamed from: h, reason: collision with root package name */
    private int f8623h = Integer.MAX_VALUE;

    /* renamed from: j, reason: collision with root package name */
    private int f8625j = 64;

    /* renamed from: k, reason: collision with root package name */
    private int f8626k = 67108864;

    private zzbez(byte[] bArr, int i8, int i9) {
        this.f8616a = bArr;
        this.f8617b = i8;
        int i10 = i9 + i8;
        this.f8619d = i10;
        this.f8618c = i10;
        this.f8621f = i8;
    }

    private final void m() {
        int i8 = this.f8619d + this.f8620e;
        this.f8619d = i8;
        int i9 = this.f8623h;
        if (i8 <= i9) {
            this.f8620e = 0;
            return;
        }
        int i10 = i8 - i9;
        this.f8620e = i10;
        this.f8619d = i8 - i10;
    }

    private final byte n() throws IOException {
        int i8 = this.f8621f;
        if (i8 == this.f8619d) {
            throw zzbfh.a();
        }
        byte[] bArr = this.f8616a;
        this.f8621f = i8 + 1;
        return bArr[i8];
    }

    private final void t(int i8) throws IOException {
        if (i8 < 0) {
            throw zzbfh.b();
        }
        int i9 = this.f8621f;
        int i10 = i9 + i8;
        int i11 = this.f8623h;
        if (i10 > i11) {
            t(i11 - i9);
            throw zzbfh.a();
        }
        if (i8 > this.f8619d - i9) {
            throw zzbfh.a();
        }
        this.f8621f = i9 + i8;
    }

    public static zzbez v(byte[] bArr, int i8, int i9) {
        return new zzbez(bArr, 0, i9);
    }

    public final int a() {
        return this.f8621f - this.f8617b;
    }

    public final byte[] b() throws IOException {
        int iK = k();
        if (iK < 0) {
            throw zzbfh.b();
        }
        if (iK == 0) {
            return zzbfl.f8649h;
        }
        int i8 = this.f8619d;
        int i9 = this.f8621f;
        if (iK > i8 - i9) {
            throw zzbfh.a();
        }
        byte[] bArr = new byte[iK];
        System.arraycopy(this.f8616a, i9, bArr, 0, iK);
        this.f8621f += iK;
        return bArr;
    }

    public final String c() throws IOException {
        int iK = k();
        if (iK < 0) {
            throw zzbfh.b();
        }
        int i8 = this.f8619d;
        int i9 = this.f8621f;
        if (iK > i8 - i9) {
            throw zzbfh.a();
        }
        String str = new String(this.f8616a, i9, iK, zzbfg.f8638a);
        this.f8621f += iK;
        return str;
    }

    public final void d(zzbfi zzbfiVar) throws IOException {
        int iK = k();
        if (this.f8624i >= this.f8625j) {
            throw new zzbfh("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
        int iR = r(iK);
        this.f8624i++;
        zzbfiVar.a(this);
        p(0);
        this.f8624i--;
        s(iR);
    }

    public final byte[] e(int i8, int i9) {
        if (i9 == 0) {
            return zzbfl.f8649h;
        }
        byte[] bArr = new byte[i9];
        System.arraycopy(this.f8616a, this.f8617b + i8, bArr, 0, i9);
        return bArr;
    }

    public final int f() throws IOException {
        if (this.f8621f == this.f8619d) {
            this.f8622g = 0;
            return 0;
        }
        int iK = k();
        this.f8622g = iK;
        if (iK != 0) {
            return iK;
        }
        throw new zzbfh("Protocol message contained an invalid tag (zero).");
    }

    public final long g() throws IOException {
        return l();
    }

    public final int h() throws IOException {
        return k();
    }

    public final boolean i() throws IOException {
        return k() != 0;
    }

    final void j(int i8, int i9) {
        int i10 = this.f8621f;
        int i11 = this.f8617b;
        if (i8 > i10 - i11) {
            int i12 = this.f8621f - this.f8617b;
            StringBuilder sb = new StringBuilder(50);
            sb.append("Position ");
            sb.append(i8);
            sb.append(" is beyond current ");
            sb.append(i12);
            throw new IllegalArgumentException(sb.toString());
        }
        if (i8 >= 0) {
            this.f8621f = i11 + i8;
            this.f8622g = i9;
        } else {
            StringBuilder sb2 = new StringBuilder(24);
            sb2.append("Bad position ");
            sb2.append(i8);
            throw new IllegalArgumentException(sb2.toString());
        }
    }

    public final int k() throws IOException {
        int i8;
        byte bN = n();
        if (bN >= 0) {
            return bN;
        }
        int i9 = bN & 127;
        byte bN2 = n();
        if (bN2 >= 0) {
            i8 = bN2 << 7;
        } else {
            i9 |= (bN2 & 127) << 7;
            byte bN3 = n();
            if (bN3 >= 0) {
                i8 = bN3 << 14;
            } else {
                i9 |= (bN3 & 127) << 14;
                byte bN4 = n();
                if (bN4 < 0) {
                    int i10 = i9 | ((bN4 & 127) << 21);
                    byte bN5 = n();
                    int i11 = i10 | (bN5 << 28);
                    if (bN5 >= 0) {
                        return i11;
                    }
                    for (int i12 = 0; i12 < 5; i12++) {
                        if (n() >= 0) {
                            return i11;
                        }
                    }
                    throw zzbfh.c();
                }
                i8 = bN4 << 21;
            }
        }
        return i9 | i8;
    }

    public final long l() throws IOException {
        long j8 = 0;
        for (int i8 = 0; i8 < 64; i8 += 7) {
            j8 |= (r3 & 127) << i8;
            if ((n() & 128) == 0) {
                return j8;
            }
        }
        throw zzbfh.c();
    }

    public final int o() {
        int i8 = this.f8623h;
        if (i8 == Integer.MAX_VALUE) {
            return -1;
        }
        return i8 - this.f8621f;
    }

    public final void p(int i8) throws zzbfh {
        if (this.f8622g != i8) {
            throw new zzbfh("Protocol message end-group tag did not match expected tag.");
        }
    }

    public final boolean q(int i8) throws IOException {
        int iF;
        int i9 = i8 & 7;
        if (i9 == 0) {
            k();
            return true;
        }
        if (i9 == 1) {
            n();
            n();
            n();
            n();
            n();
            n();
            n();
            n();
            return true;
        }
        if (i9 == 2) {
            t(k());
            return true;
        }
        if (i9 == 3) {
            do {
                iF = f();
                if (iF == 0) {
                    break;
                }
            } while (q(iF));
            p(((i8 >>> 3) << 3) | 4);
            return true;
        }
        if (i9 == 4) {
            return false;
        }
        if (i9 != 5) {
            throw new zzbfh("Protocol message tag had invalid wire type.");
        }
        n();
        n();
        n();
        n();
        return true;
    }

    public final int r(int i8) throws zzbfh {
        if (i8 < 0) {
            throw zzbfh.b();
        }
        int i9 = i8 + this.f8621f;
        int i10 = this.f8623h;
        if (i9 > i10) {
            throw zzbfh.a();
        }
        this.f8623h = i9;
        m();
        return i10;
    }

    public final void s(int i8) {
        this.f8623h = i8;
        m();
    }

    public final void u(int i8) {
        j(i8, this.f8622g);
    }
}
