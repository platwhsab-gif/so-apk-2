package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public abstract class zzbav extends zzbag {

    /* renamed from: b, reason: collision with root package name */
    private static final Logger f8529b = Logger.getLogger(zzbav.class.getName());

    /* renamed from: c, reason: collision with root package name */
    private static final boolean f8530c = vc.k();

    /* renamed from: a, reason: collision with root package name */
    ja f8531a;

    static class a extends zzbav {

        /* renamed from: d, reason: collision with root package name */
        private final byte[] f8532d;

        /* renamed from: e, reason: collision with root package name */
        private final int f8533e;

        /* renamed from: f, reason: collision with root package name */
        private final int f8534f;

        /* renamed from: g, reason: collision with root package name */
        private int f8535g;

        a(byte[] bArr, int i8, int i9) {
            super();
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            int i10 = i9 + 0;
            if ((i9 | 0 | (bArr.length - i10)) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), 0, Integer.valueOf(i9)));
            }
            this.f8532d = bArr;
            this.f8533e = 0;
            this.f8535g = 0;
            this.f8534f = i10;
        }

        @Override // com.google.android.gms.internal.ads.zzbav
        public final void C(int i8, zzbah zzbahVar) throws IOException {
            k0(1, 3);
            n0(2, i8);
            j(3, zzbahVar);
            k0(1, 4);
        }

        @Override // com.google.android.gms.internal.ads.zzbav
        public final void D(int i8) throws IOException {
            if (i8 >= 0) {
                J(i8);
            } else {
                m0(i8);
            }
        }

        @Override // com.google.android.gms.internal.ads.zzbav
        public final void I(int i8, long j8) throws IOException {
            k0(i8, 1);
            q0(j8);
        }

        @Override // com.google.android.gms.internal.ads.zzbav
        public final void J(int i8) throws IOException {
            if (zzbav.f8530c && n() >= 10) {
                while ((i8 & (-128)) != 0) {
                    byte[] bArr = this.f8532d;
                    int i9 = this.f8535g;
                    this.f8535g = i9 + 1;
                    vc.i(bArr, i9, (byte) ((i8 & 127) | 128));
                    i8 >>>= 7;
                }
                byte[] bArr2 = this.f8532d;
                int i10 = this.f8535g;
                this.f8535g = i10 + 1;
                vc.i(bArr2, i10, (byte) i8);
                return;
            }
            while ((i8 & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.f8532d;
                    int i11 = this.f8535g;
                    this.f8535g = i11 + 1;
                    bArr3[i11] = (byte) ((i8 & 127) | 128);
                    i8 >>>= 7;
                } catch (IndexOutOfBoundsException e8) {
                    throw new zzb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f8535g), Integer.valueOf(this.f8534f), 1), e8);
                }
            }
            byte[] bArr4 = this.f8532d;
            int i12 = this.f8535g;
            this.f8535g = i12 + 1;
            bArr4[i12] = (byte) i8;
        }

        @Override // com.google.android.gms.internal.ads.zzbav
        public final void L(int i8) throws IOException {
            try {
                byte[] bArr = this.f8532d;
                int i9 = this.f8535g;
                int i10 = i9 + 1;
                this.f8535g = i10;
                bArr[i9] = (byte) i8;
                int i11 = i10 + 1;
                this.f8535g = i11;
                bArr[i10] = (byte) (i8 >> 8);
                int i12 = i11 + 1;
                this.f8535g = i12;
                bArr[i11] = (byte) (i8 >> 16);
                this.f8535g = i12 + 1;
                bArr[i12] = i8 >> 24;
            } catch (IndexOutOfBoundsException e8) {
                throw new zzb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f8535g), Integer.valueOf(this.f8534f), 1), e8);
            }
        }

        @Override // com.google.android.gms.internal.ads.zzbav
        public final void Y(zzbcu zzbcuVar) throws IOException {
            J(zzbcuVar.c());
            zzbcuVar.d(this);
        }

        @Override // com.google.android.gms.internal.ads.zzbav
        public final void Z(String str) throws IOException {
            int i8 = this.f8535g;
            try {
                int iO = zzbav.O(str.length() * 3);
                int iO2 = zzbav.O(str.length());
                if (iO2 != iO) {
                    J(xc.a(str));
                    this.f8535g = xc.b(str, this.f8532d, this.f8535g, n());
                    return;
                }
                int i9 = i8 + iO2;
                this.f8535g = i9;
                int iB = xc.b(str, this.f8532d, i9, n());
                this.f8535g = i8;
                J((iB - i8) - iO2);
                this.f8535g = iB;
            } catch (ad e8) {
                this.f8535g = i8;
                m(str, e8);
            } catch (IndexOutOfBoundsException e9) {
                throw new zzb(e9);
            }
        }

        @Override // com.google.android.gms.internal.ads.zzbag
        public final void a(byte[] bArr, int i8, int i9) throws IOException {
            b(bArr, i8, i9);
        }

        @Override // com.google.android.gms.internal.ads.zzbav
        public final void b(byte[] bArr, int i8, int i9) throws IOException {
            try {
                System.arraycopy(bArr, i8, this.f8532d, this.f8535g, i9);
                this.f8535g += i9;
            } catch (IndexOutOfBoundsException e8) {
                throw new zzb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f8535g), Integer.valueOf(this.f8534f), Integer.valueOf(i9)), e8);
            }
        }

        @Override // com.google.android.gms.internal.ads.zzbav
        public final void d0(int i8, String str) throws IOException {
            k0(i8, 2);
            Z(str);
        }

        @Override // com.google.android.gms.internal.ads.zzbav
        public final void e0(int i8, boolean z8) throws IOException {
            k0(i8, 0);
            f(z8 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.android.gms.internal.ads.zzbav
        public final void f(byte b8) throws IOException {
            try {
                byte[] bArr = this.f8532d;
                int i8 = this.f8535g;
                this.f8535g = i8 + 1;
                bArr[i8] = b8;
            } catch (IndexOutOfBoundsException e8) {
                throw new zzb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f8535g), Integer.valueOf(this.f8534f), 1), e8);
            }
        }

        @Override // com.google.android.gms.internal.ads.zzbav
        public final void i(int i8, long j8) throws IOException {
            k0(i8, 0);
            m0(j8);
        }

        @Override // com.google.android.gms.internal.ads.zzbav
        public final void j(int i8, zzbah zzbahVar) throws IOException {
            k0(i8, 2);
            q(zzbahVar);
        }

        @Override // com.google.android.gms.internal.ads.zzbav
        public final void k(int i8, zzbcu zzbcuVar) throws IOException {
            k0(1, 3);
            n0(2, i8);
            k0(3, 2);
            Y(zzbcuVar);
            k0(1, 4);
        }

        @Override // com.google.android.gms.internal.ads.zzbav
        public final void k0(int i8, int i9) throws IOException {
            J((i8 << 3) | i9);
        }

        @Override // com.google.android.gms.internal.ads.zzbav
        final void l(int i8, zzbcu zzbcuVar, ac acVar) throws IOException {
            k0(i8, 2);
            zzazy zzazyVar = (zzazy) zzbcuVar;
            int iA = zzazyVar.a();
            if (iA == -1) {
                iA = acVar.d(zzazyVar);
                zzazyVar.b(iA);
            }
            J(iA);
            acVar.g(zzbcuVar, this.f8531a);
        }

        @Override // com.google.android.gms.internal.ads.zzbav
        public final void l0(int i8, int i9) throws IOException {
            k0(i8, 0);
            D(i9);
        }

        @Override // com.google.android.gms.internal.ads.zzbav
        public final void m0(long j8) throws IOException {
            if (zzbav.f8530c && n() >= 10) {
                while ((j8 & (-128)) != 0) {
                    byte[] bArr = this.f8532d;
                    int i8 = this.f8535g;
                    this.f8535g = i8 + 1;
                    vc.i(bArr, i8, (byte) ((((int) j8) & 127) | 128));
                    j8 >>>= 7;
                }
                byte[] bArr2 = this.f8532d;
                int i9 = this.f8535g;
                this.f8535g = i9 + 1;
                vc.i(bArr2, i9, (byte) j8);
                return;
            }
            while ((j8 & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.f8532d;
                    int i10 = this.f8535g;
                    this.f8535g = i10 + 1;
                    bArr3[i10] = (byte) ((((int) j8) & 127) | 128);
                    j8 >>>= 7;
                } catch (IndexOutOfBoundsException e8) {
                    throw new zzb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f8535g), Integer.valueOf(this.f8534f), 1), e8);
                }
            }
            byte[] bArr4 = this.f8532d;
            int i11 = this.f8535g;
            this.f8535g = i11 + 1;
            bArr4[i11] = (byte) j8;
        }

        @Override // com.google.android.gms.internal.ads.zzbav
        public final int n() {
            return this.f8534f - this.f8535g;
        }

        @Override // com.google.android.gms.internal.ads.zzbav
        public final void n0(int i8, int i9) throws IOException {
            k0(i8, 0);
            J(i9);
        }

        @Override // com.google.android.gms.internal.ads.zzbav
        public final void q(zzbah zzbahVar) throws IOException {
            J(zzbahVar.size());
            zzbahVar.c(this);
        }

        @Override // com.google.android.gms.internal.ads.zzbav
        public final void q0(long j8) throws IOException {
            try {
                byte[] bArr = this.f8532d;
                int i8 = this.f8535g;
                int i9 = i8 + 1;
                this.f8535g = i9;
                bArr[i8] = (byte) j8;
                int i10 = i9 + 1;
                this.f8535g = i10;
                bArr[i9] = (byte) (j8 >> 8);
                int i11 = i10 + 1;
                this.f8535g = i11;
                bArr[i10] = (byte) (j8 >> 16);
                int i12 = i11 + 1;
                this.f8535g = i12;
                bArr[i11] = (byte) (j8 >> 24);
                int i13 = i12 + 1;
                this.f8535g = i13;
                bArr[i12] = (byte) (j8 >> 32);
                int i14 = i13 + 1;
                this.f8535g = i14;
                bArr[i13] = (byte) (j8 >> 40);
                int i15 = i14 + 1;
                this.f8535g = i15;
                bArr[i14] = (byte) (j8 >> 48);
                this.f8535g = i15 + 1;
                bArr[i15] = (byte) (j8 >> 56);
            } catch (IndexOutOfBoundsException e8) {
                throw new zzb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f8535g), Integer.valueOf(this.f8534f), 1), e8);
            }
        }

        @Override // com.google.android.gms.internal.ads.zzbav
        public final void s0(int i8, int i9) throws IOException {
            k0(i8, 5);
            L(i9);
        }
    }

    public static class zzb extends IOException {
        zzb() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }

        /* JADX WARN: Illegal instructions before constructor call */
        zzb(String str, Throwable th) {
            String strValueOf = String.valueOf(str);
            super(strValueOf.length() != 0 ? "CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(strValueOf) : new String("CodedOutputStream was writing to a flat byte array and ran out of space.: "), th);
        }

        zzb(Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
        }
    }

    private zzbav() {
    }

    public static int A0(long j8) {
        return 8;
    }

    public static int B0(int i8, int i9) {
        return M(i8) + 4;
    }

    public static int C0(long j8) {
        return 8;
    }

    public static int D0(int i8, int i9) {
        return M(i8) + 4;
    }

    public static int E(double d8) {
        return 8;
    }

    private static long E0(long j8) {
        return (j8 >> 63) ^ (j8 << 1);
    }

    public static int F(float f8) {
        return 4;
    }

    public static int F0(int i8, int i9) {
        return M(i8) + N(i9);
    }

    public static int G(int i8, zzbah zzbahVar) {
        int iM = M(i8);
        int size = zzbahVar.size();
        return iM + O(size) + size;
    }

    @Deprecated
    static int H(int i8, zzbcu zzbcuVar, ac acVar) {
        int iM = M(i8) << 1;
        zzazy zzazyVar = (zzazy) zzbcuVar;
        int iA = zzazyVar.a();
        if (iA == -1) {
            iA = acVar.d(zzazyVar);
            zzazyVar.b(iA);
        }
        return iM + iA;
    }

    public static int M(int i8) {
        return O(i8 << 3);
    }

    public static int N(int i8) {
        if (i8 >= 0) {
            return O(i8);
        }
        return 10;
    }

    public static int O(int i8) {
        if ((i8 & (-128)) == 0) {
            return 1;
        }
        if ((i8 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i8) == 0) {
            return 3;
        }
        return (i8 & (-268435456)) == 0 ? 4 : 5;
    }

    public static int P(int i8) {
        return O(T(i8));
    }

    public static int Q(int i8) {
        return 4;
    }

    public static int R(int i8) {
        return 4;
    }

    public static int S(int i8) {
        return N(i8);
    }

    private static int T(int i8) {
        return (i8 >> 31) ^ (i8 << 1);
    }

    @Deprecated
    public static int U(int i8) {
        return O(i8);
    }

    public static int V(int i8, long j8) {
        return M(i8) + u0(j8);
    }

    public static int W(int i8, zzbah zzbahVar) {
        return (M(1) << 1) + w0(2, i8) + G(3, zzbahVar);
    }

    public static int X(int i8, long j8) {
        return M(i8) + u0(j8);
    }

    public static int a0(String str) {
        int length;
        try {
            length = xc.a(str);
        } catch (ad unused) {
            length = str.getBytes(zzbbq.f8579a).length;
        }
        return O(length) + length;
    }

    public static int b0(int i8, long j8) {
        return M(i8) + u0(E0(j8));
    }

    public static int c(int i8, zzbcb zzbcbVar) {
        int iM = M(i8);
        int iB = zzbcbVar.b();
        return iM + O(iB) + iB;
    }

    public static int c0(zzbcu zzbcuVar) {
        int iC = zzbcuVar.c();
        return O(iC) + iC;
    }

    public static int d(zzbcb zzbcbVar) {
        int iB = zzbcbVar.b();
        return O(iB) + iB;
    }

    static int e(zzbcu zzbcuVar, ac acVar) {
        zzazy zzazyVar = (zzazy) zzbcuVar;
        int iA = zzazyVar.a();
        if (iA == -1) {
            iA = acVar.d(zzazyVar);
            zzazyVar.b(iA);
        }
        return O(iA) + iA;
    }

    public static int f0(int i8, long j8) {
        return M(i8) + 8;
    }

    public static int g0(int i8, String str) {
        return M(i8) + a0(str);
    }

    public static int h0(int i8, boolean z8) {
        return M(i8) + 1;
    }

    @Deprecated
    public static int i0(zzbcu zzbcuVar) {
        return zzbcuVar.c();
    }

    public static int j0(int i8, long j8) {
        return M(i8) + 8;
    }

    public static int r(zzbah zzbahVar) {
        int size = zzbahVar.size();
        return O(size) + size;
    }

    public static int r0(long j8) {
        return u0(j8);
    }

    public static int t(boolean z8) {
        return 1;
    }

    public static int t0(int i8, int i9) {
        return M(i8) + N(i9);
    }

    public static int u(int i8, double d8) {
        return M(i8) + 8;
    }

    public static int u0(long j8) {
        int i8;
        if (((-128) & j8) == 0) {
            return 1;
        }
        if (j8 < 0) {
            return 10;
        }
        if (((-34359738368L) & j8) != 0) {
            i8 = 6;
            j8 >>>= 28;
        } else {
            i8 = 2;
        }
        if (((-2097152) & j8) != 0) {
            i8 += 2;
            j8 >>>= 14;
        }
        return (j8 & (-16384)) != 0 ? i8 + 1 : i8;
    }

    public static int v(int i8, float f8) {
        return M(i8) + 4;
    }

    public static zzbav v0(byte[] bArr) {
        return new a(bArr, 0, bArr.length);
    }

    public static int w(int i8, zzbcb zzbcbVar) {
        return (M(1) << 1) + w0(2, i8) + c(3, zzbcbVar);
    }

    public static int w0(int i8, int i9) {
        return M(i8) + O(i9);
    }

    public static int x(int i8, zzbcu zzbcuVar) {
        return (M(1) << 1) + w0(2, i8) + M(3) + c0(zzbcuVar);
    }

    public static int x0(long j8) {
        return u0(E0(j8));
    }

    static int y(int i8, zzbcu zzbcuVar, ac acVar) {
        return M(i8) + e(zzbcuVar, acVar);
    }

    public static int y0(byte[] bArr) {
        int length = bArr.length;
        return O(length) + length;
    }

    public static int z0(int i8, int i9) {
        return M(i8) + O(T(i9));
    }

    public final void A(float f8) throws IOException {
        L(Float.floatToRawIntBits(f8));
    }

    public final void B(int i8, long j8) throws IOException {
        i(i8, E0(j8));
    }

    public abstract void C(int i8, zzbah zzbahVar) throws IOException;

    public abstract void D(int i8) throws IOException;

    public abstract void I(int i8, long j8) throws IOException;

    public abstract void J(int i8) throws IOException;

    public final void K(int i8) throws IOException {
        J(T(i8));
    }

    public abstract void L(int i8) throws IOException;

    public abstract void Y(zzbcu zzbcuVar) throws IOException;

    public abstract void Z(String str) throws IOException;

    public abstract void b(byte[] bArr, int i8, int i9) throws IOException;

    public abstract void d0(int i8, String str) throws IOException;

    public abstract void e0(int i8, boolean z8) throws IOException;

    public abstract void f(byte b8) throws IOException;

    public final void g(int i8, double d8) throws IOException {
        I(i8, Double.doubleToRawLongBits(d8));
    }

    public final void h(int i8, float f8) throws IOException {
        s0(i8, Float.floatToRawIntBits(f8));
    }

    public abstract void i(int i8, long j8) throws IOException;

    public abstract void j(int i8, zzbah zzbahVar) throws IOException;

    public abstract void k(int i8, zzbcu zzbcuVar) throws IOException;

    public abstract void k0(int i8, int i9) throws IOException;

    abstract void l(int i8, zzbcu zzbcuVar, ac acVar) throws IOException;

    public abstract void l0(int i8, int i9) throws IOException;

    final void m(String str, ad adVar) throws IOException {
        f8529b.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) adVar);
        byte[] bytes = str.getBytes(zzbbq.f8579a);
        try {
            J(bytes.length);
            a(bytes, 0, bytes.length);
        } catch (zzb e8) {
            throw e8;
        } catch (IndexOutOfBoundsException e9) {
            throw new zzb(e9);
        }
    }

    public abstract void m0(long j8) throws IOException;

    public abstract int n();

    public abstract void n0(int i8, int i9) throws IOException;

    public final void o() {
        if (n() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    public final void o0(long j8) throws IOException {
        m0(E0(j8));
    }

    public final void p0(int i8, int i9) throws IOException {
        n0(i8, T(i9));
    }

    public abstract void q(zzbah zzbahVar) throws IOException;

    public abstract void q0(long j8) throws IOException;

    public final void s(boolean z8) throws IOException {
        f(z8 ? (byte) 1 : (byte) 0);
    }

    public abstract void s0(int i8, int i9) throws IOException;

    public final void z(double d8) throws IOException {
        q0(Double.doubleToRawLongBits(d8));
    }
}
