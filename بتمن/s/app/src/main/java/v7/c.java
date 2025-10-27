package v7;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class c implements e, d, Cloneable, ByteChannel {

    /* renamed from: i, reason: collision with root package name */
    private static final byte[] f17945i = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};

    /* renamed from: g, reason: collision with root package name */
    o f17946g;

    /* renamed from: h, reason: collision with root package name */
    long f17947h;

    class a extends OutputStream {
        a() {
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
        }

        public String toString() {
            return c.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i8) {
            c.this.n((byte) i8);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i8, int i9) {
            c.this.x(bArr, i8, i9);
        }
    }

    class b extends InputStream {
        b() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(c.this.f17947h, 2147483647L);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.InputStream
        public int read() {
            c cVar = c.this;
            if (cVar.f17947h > 0) {
                return cVar.readByte() & 255;
            }
            return -1;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i8, int i9) {
            return c.this.read(bArr, i8, i9);
        }

        public String toString() {
            return c.this + ".inputStream()";
        }
    }

    @Override // v7.e
    public boolean A(long j8) {
        return this.f17947h >= j8;
    }

    @Override // v7.r
    public void B(c cVar, long j8) {
        if (cVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (cVar == this) {
            throw new IllegalArgumentException("source == this");
        }
        u.b(cVar.f17947h, 0L, j8);
        while (j8 > 0) {
            o oVar = cVar.f17946g;
            if (j8 < oVar.f17982c - oVar.f17981b) {
                o oVar2 = this.f17946g;
                o oVar3 = oVar2 != null ? oVar2.f17986g : null;
                if (oVar3 != null && oVar3.f17984e) {
                    if ((oVar3.f17982c + j8) - (oVar3.f17983d ? 0 : oVar3.f17981b) <= 8192) {
                        oVar.f(oVar3, (int) j8);
                        cVar.f17947h -= j8;
                        this.f17947h += j8;
                        return;
                    }
                }
                cVar.f17946g = oVar.e((int) j8);
            }
            o oVar4 = cVar.f17946g;
            long j9 = oVar4.f17982c - oVar4.f17981b;
            cVar.f17946g = oVar4.b();
            o oVar5 = this.f17946g;
            if (oVar5 == null) {
                this.f17946g = oVar4;
                oVar4.f17986g = oVar4;
                oVar4.f17985f = oVar4;
            } else {
                oVar5.f17986g.c(oVar4).a();
            }
            cVar.f17947h -= j9;
            this.f17947h += j9;
            j8 -= j9;
        }
    }

    public final c C(c cVar, long j8, long j9) {
        if (cVar == null) {
            throw new IllegalArgumentException("out == null");
        }
        u.b(this.f17947h, j8, j9);
        if (j9 == 0) {
            return this;
        }
        cVar.f17947h += j9;
        o oVar = this.f17946g;
        while (true) {
            int i8 = oVar.f17982c;
            int i9 = oVar.f17981b;
            if (j8 < i8 - i9) {
                break;
            }
            j8 -= i8 - i9;
            oVar = oVar.f17985f;
        }
        while (j9 > 0) {
            o oVarD = oVar.d();
            int i10 = (int) (oVarD.f17981b + j8);
            oVarD.f17981b = i10;
            oVarD.f17982c = Math.min(i10 + ((int) j9), oVarD.f17982c);
            o oVar2 = cVar.f17946g;
            if (oVar2 == null) {
                oVarD.f17986g = oVarD;
                oVarD.f17985f = oVarD;
                cVar.f17946g = oVarD;
            } else {
                oVar2.f17986g.c(oVarD);
            }
            j9 -= oVarD.f17982c - oVarD.f17981b;
            oVar = oVar.f17985f;
            j8 = 0;
        }
        return this;
    }

    @Override // v7.e
    public String D() throws EOFException {
        return s(Long.MAX_VALUE);
    }

    @Override // v7.e
    public int E() {
        return u.c(readInt());
    }

    @Override // v7.d
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public c q() {
        return this;
    }

    @Override // v7.e
    public byte[] G(long j8) throws EOFException {
        u.b(this.f17947h, 0L, j8);
        if (j8 <= 2147483647L) {
            byte[] bArr = new byte[(int) j8];
            readFully(bArr);
            return bArr;
        }
        throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j8);
    }

    @Override // v7.e
    public short I() {
        return u.d(readShort());
    }

    public final byte K(long j8) {
        int i8;
        u.b(this.f17947h, j8, 1L);
        long j9 = this.f17947h;
        if (j9 - j8 <= j8) {
            long j10 = j8 - j9;
            o oVar = this.f17946g;
            do {
                oVar = oVar.f17986g;
                int i9 = oVar.f17982c;
                i8 = oVar.f17981b;
                j10 += i9 - i8;
            } while (j10 < 0);
            return oVar.f17980a[i8 + ((int) j10)];
        }
        o oVar2 = this.f17946g;
        while (true) {
            int i10 = oVar2.f17982c;
            int i11 = oVar2.f17981b;
            long j11 = i10 - i11;
            if (j8 < j11) {
                return oVar2.f17980a[i11 + ((int) j8)];
            }
            j8 -= j11;
            oVar2 = oVar2.f17985f;
        }
    }

    public long M(byte b8, long j8, long j9) {
        o oVar;
        long j10 = 0;
        if (j8 < 0 || j9 < j8) {
            throw new IllegalArgumentException(String.format("size=%s fromIndex=%s toIndex=%s", Long.valueOf(this.f17947h), Long.valueOf(j8), Long.valueOf(j9)));
        }
        long j11 = this.f17947h;
        long j12 = j9 > j11 ? j11 : j9;
        if (j8 == j12 || (oVar = this.f17946g) == null) {
            return -1L;
        }
        if (j11 - j8 < j8) {
            while (j11 > j8) {
                oVar = oVar.f17986g;
                j11 -= oVar.f17982c - oVar.f17981b;
            }
        } else {
            while (true) {
                long j13 = (oVar.f17982c - oVar.f17981b) + j10;
                if (j13 >= j8) {
                    break;
                }
                oVar = oVar.f17985f;
                j10 = j13;
            }
            j11 = j10;
        }
        long j14 = j8;
        while (j11 < j12) {
            byte[] bArr = oVar.f17980a;
            int iMin = (int) Math.min(oVar.f17982c, (oVar.f17981b + j12) - j11);
            for (int i8 = (int) ((oVar.f17981b + j14) - j11); i8 < iMin; i8++) {
                if (bArr[i8] == b8) {
                    return (i8 - oVar.f17981b) + j11;
                }
            }
            j11 += oVar.f17982c - oVar.f17981b;
            oVar = oVar.f17985f;
            j14 = j11;
        }
        return -1L;
    }

    public OutputStream N() {
        return new a();
    }

    @Override // v7.e
    public long O(r rVar) throws IOException {
        long j8 = this.f17947h;
        if (j8 > 0) {
            rVar.B(this, j8);
        }
        return j8;
    }

    @Override // v7.e
    public void P(long j8) throws EOFException {
        if (this.f17947h < j8) {
            throw new EOFException();
        }
    }

    @Override // v7.e
    public long R(byte b8) {
        return M(b8, 0L, Long.MAX_VALUE);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a5 A[EDGE_INSN: B:45:0x00a5->B:38:0x00a5 BREAK  A[LOOP:0: B:5:0x000b->B:47:?], SYNTHETIC] */
    @Override // v7.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long S() {
        /*
            r15 = this;
            long r0 = r15.f17947h
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto Lac
            r0 = 0
            r4 = r2
            r1 = 0
        Lb:
            v7.o r6 = r15.f17946g
            byte[] r7 = r6.f17980a
            int r8 = r6.f17981b
            int r9 = r6.f17982c
        L13:
            if (r8 >= r9) goto L91
            r10 = r7[r8]
            r11 = 48
            if (r10 < r11) goto L22
            r11 = 57
            if (r10 > r11) goto L22
            int r11 = r10 + (-48)
            goto L3a
        L22:
            r11 = 97
            if (r10 < r11) goto L2f
            r11 = 102(0x66, float:1.43E-43)
            if (r10 > r11) goto L2f
            int r11 = r10 + (-97)
        L2c:
            int r11 = r11 + 10
            goto L3a
        L2f:
            r11 = 65
            if (r10 < r11) goto L72
            r11 = 70
            if (r10 > r11) goto L72
            int r11 = r10 + (-65)
            goto L2c
        L3a:
            r12 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r12 = r12 & r4
            int r14 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r14 != 0) goto L4a
            r10 = 4
            long r4 = r4 << r10
            long r10 = (long) r11
            long r4 = r4 | r10
            int r8 = r8 + 1
            int r0 = r0 + 1
            goto L13
        L4a:
            v7.c r0 = new v7.c
            r0.<init>()
            v7.c r0 = r0.z(r4)
            v7.c r0 = r0.n(r10)
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Number too large: "
            r2.append(r3)
            java.lang.String r0 = r0.Z()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L72:
            if (r0 == 0) goto L76
            r1 = 1
            goto L91
        L76:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Expected leading [0-9a-fA-F] character but was 0x"
            r1.append(r2)
            java.lang.String r2 = java.lang.Integer.toHexString(r10)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L91:
            if (r8 != r9) goto L9d
            v7.o r7 = r6.b()
            r15.f17946g = r7
            v7.p.a(r6)
            goto L9f
        L9d:
            r6.f17981b = r8
        L9f:
            if (r1 != 0) goto La5
            v7.o r6 = r15.f17946g
            if (r6 != 0) goto Lb
        La5:
            long r1 = r15.f17947h
            long r6 = (long) r0
            long r1 = r1 - r6
            r15.f17947h = r1
            return r4
        Lac:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "size == 0"
            r0.<init>(r1)
            goto Lb5
        Lb4:
            throw r0
        Lb5:
            goto Lb4
        */
        throw new UnsupportedOperationException("Method not decompiled: v7.c.S():long");
    }

    @Override // v7.e
    public InputStream T() {
        return new b();
    }

    public boolean V(long j8, f fVar, int i8, int i9) {
        if (j8 < 0 || i8 < 0 || i9 < 0 || this.f17947h - j8 < i9 || fVar.u() - i8 < i9) {
            return false;
        }
        for (int i10 = 0; i10 < i9; i10++) {
            if (K(i10 + j8) != fVar.n(i8 + i10)) {
                return false;
            }
        }
        return true;
    }

    public byte[] W() {
        try {
            return G(this.f17947h);
        } catch (EOFException e8) {
            throw new AssertionError(e8);
        }
    }

    public f X() {
        return new f(W());
    }

    public String Y(long j8, Charset charset) throws EOFException {
        u.b(this.f17947h, 0L, j8);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j8 > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j8);
        }
        if (j8 == 0) {
            return "";
        }
        o oVar = this.f17946g;
        int i8 = oVar.f17981b;
        if (i8 + j8 > oVar.f17982c) {
            return new String(G(j8), charset);
        }
        String str = new String(oVar.f17980a, i8, (int) j8, charset);
        int i9 = (int) (oVar.f17981b + j8);
        oVar.f17981b = i9;
        this.f17947h -= j8;
        if (i9 == oVar.f17982c) {
            this.f17946g = oVar.b();
            p.a(oVar);
        }
        return str;
    }

    public String Z() {
        try {
            return Y(this.f17947h, u.f17995a);
        } catch (EOFException e8) {
            throw new AssertionError(e8);
        }
    }

    public String a0(long j8) throws EOFException {
        return Y(j8, u.f17995a);
    }

    public int b0() throws EOFException {
        int i8;
        int i9;
        int i10;
        if (this.f17947h == 0) {
            throw new EOFException();
        }
        byte bK = K(0L);
        if ((bK & 128) == 0) {
            i8 = bK & 127;
            i9 = 1;
            i10 = 0;
        } else if ((bK & 224) == 192) {
            i8 = bK & 31;
            i9 = 2;
            i10 = 128;
        } else if ((bK & 240) == 224) {
            i8 = bK & 15;
            i9 = 3;
            i10 = 2048;
        } else {
            if ((bK & 248) != 240) {
                skip(1L);
                return 65533;
            }
            i8 = bK & 7;
            i9 = 4;
            i10 = 65536;
        }
        long j8 = i9;
        if (this.f17947h < j8) {
            throw new EOFException("size < " + i9 + ": " + this.f17947h + " (to read code point prefixed 0x" + Integer.toHexString(bK) + ")");
        }
        for (int i11 = 1; i11 < i9; i11++) {
            long j9 = i11;
            byte bK2 = K(j9);
            if ((bK2 & 192) != 128) {
                skip(j9);
                return 65533;
            }
            i8 = (i8 << 6) | (bK2 & 63);
        }
        skip(j8);
        if (i8 > 1114111) {
            return 65533;
        }
        if ((i8 < 55296 || i8 > 57343) && i8 >= i10) {
            return i8;
        }
        return 65533;
    }

    @Override // v7.e, v7.d
    public c c() {
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    java.lang.String c0(long r7) throws java.io.EOFException {
        /*
            r6 = this;
            r0 = 1
            r2 = 0
            int r4 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r4 <= 0) goto L1c
            long r2 = r7 - r0
            byte r4 = r6.K(r2)
            r5 = 13
            if (r4 != r5) goto L1c
            java.lang.String r7 = r6.a0(r2)
            r0 = 2
        L18:
            r6.skip(r0)
            return r7
        L1c:
            java.lang.String r7 = r6.a0(r7)
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: v7.c.c0(long):java.lang.String");
    }

    @Override // v7.s, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // v7.s
    public t d() {
        return t.f17991d;
    }

    public final long d0() {
        return this.f17947h;
    }

    public final f e0() {
        long j8 = this.f17947h;
        if (j8 <= 2147483647L) {
            return f0((int) j8);
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.f17947h);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        long j8 = this.f17947h;
        if (j8 != cVar.f17947h) {
            return false;
        }
        long j9 = 0;
        if (j8 == 0) {
            return true;
        }
        o oVar = this.f17946g;
        o oVar2 = cVar.f17946g;
        int i8 = oVar.f17981b;
        int i9 = oVar2.f17981b;
        while (j9 < this.f17947h) {
            long jMin = Math.min(oVar.f17982c - i8, oVar2.f17982c - i9);
            int i10 = 0;
            while (i10 < jMin) {
                int i11 = i8 + 1;
                int i12 = i9 + 1;
                if (oVar.f17980a[i8] != oVar2.f17980a[i9]) {
                    return false;
                }
                i10++;
                i8 = i11;
                i9 = i12;
            }
            if (i8 == oVar.f17982c) {
                oVar = oVar.f17985f;
                i8 = oVar.f17981b;
            }
            if (i9 == oVar2.f17982c) {
                oVar2 = oVar2.f17985f;
                i9 = oVar2.f17981b;
            }
            j9 += jMin;
        }
        return true;
    }

    public final void f() {
        try {
            skip(this.f17947h);
        } catch (EOFException e8) {
            throw new AssertionError(e8);
        }
    }

    public final f f0(int i8) {
        return i8 == 0 ? f.f17951k : new q(this, i8);
    }

    @Override // v7.d, v7.r, java.io.Flushable
    public void flush() {
    }

    @Override // v7.e
    public f g(long j8) throws EOFException {
        return new f(G(j8));
    }

    o g0(int i8) {
        if (i8 < 1 || i8 > 8192) {
            throw new IllegalArgumentException();
        }
        o oVar = this.f17946g;
        if (oVar != null) {
            o oVar2 = oVar.f17986g;
            return (oVar2.f17982c + i8 > 8192 || !oVar2.f17984e) ? oVar2.c(p.b()) : oVar2;
        }
        o oVarB = p.b();
        this.f17946g = oVarB;
        oVarB.f17986g = oVarB;
        oVarB.f17985f = oVarB;
        return oVarB;
    }

    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public c clone() {
        c cVar = new c();
        if (this.f17947h == 0) {
            return cVar;
        }
        o oVarD = this.f17946g.d();
        cVar.f17946g = oVarD;
        oVarD.f17986g = oVarD;
        oVarD.f17985f = oVarD;
        o oVar = this.f17946g;
        while (true) {
            oVar = oVar.f17985f;
            if (oVar == this.f17946g) {
                cVar.f17947h = this.f17947h;
                return cVar;
            }
            cVar.f17946g.f17986g.c(oVar.d());
        }
    }

    @Override // v7.d
    /* renamed from: h0, reason: merged with bridge method [inline-methods] */
    public c J(f fVar) {
        if (fVar == null) {
            throw new IllegalArgumentException("byteString == null");
        }
        fVar.A(this);
        return this;
    }

    public int hashCode() {
        o oVar = this.f17946g;
        if (oVar == null) {
            return 0;
        }
        int i8 = 1;
        do {
            int i9 = oVar.f17982c;
            for (int i10 = oVar.f17981b; i10 < i9; i10++) {
                i8 = (i8 * 31) + oVar.f17980a[i10];
            }
            oVar = oVar.f17985f;
        } while (oVar != this.f17946g);
        return i8;
    }

    @Override // v7.d
    /* renamed from: i0, reason: merged with bridge method [inline-methods] */
    public c H(byte[] bArr) {
        if (bArr != null) {
            return x(bArr, 0, bArr.length);
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    @Override // v7.d
    /* renamed from: j0, reason: merged with bridge method [inline-methods] */
    public c x(byte[] bArr, int i8, int i9) {
        if (bArr == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j8 = i9;
        u.b(bArr.length, i8, j8);
        int i10 = i9 + i8;
        while (i8 < i10) {
            o oVarG0 = g0(1);
            int iMin = Math.min(i10 - i8, 8192 - oVarG0.f17982c);
            System.arraycopy(bArr, i8, oVarG0.f17980a, oVarG0.f17982c, iMin);
            i8 += iMin;
            oVarG0.f17982c += iMin;
        }
        this.f17947h += j8;
        return this;
    }

    @Override // v7.e
    public boolean k(long j8, f fVar) {
        return V(j8, fVar, 0, fVar.u());
    }

    public long k0(s sVar) throws IOException {
        if (sVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j8 = 0;
        while (true) {
            long jP = sVar.p(this, 8192L);
            if (jP == -1) {
                return j8;
            }
            j8 += jP;
        }
    }

    @Override // v7.d
    /* renamed from: l0, reason: merged with bridge method [inline-methods] */
    public c n(int i8) {
        o oVarG0 = g0(1);
        byte[] bArr = oVarG0.f17980a;
        int i9 = oVarG0.f17982c;
        oVarG0.f17982c = i9 + 1;
        bArr[i9] = (byte) i8;
        this.f17947h++;
        return this;
    }

    @Override // v7.e
    public boolean m() {
        return this.f17947h == 0;
    }

    @Override // v7.d
    /* renamed from: m0, reason: merged with bridge method [inline-methods] */
    public c Q(long j8) {
        if (j8 == 0) {
            return n(48);
        }
        boolean z8 = false;
        int i8 = 1;
        if (j8 < 0) {
            j8 = -j8;
            if (j8 < 0) {
                return v("-9223372036854775808");
            }
            z8 = true;
        }
        if (j8 >= 100000000) {
            i8 = j8 < 1000000000000L ? j8 < 10000000000L ? j8 < 1000000000 ? 9 : 10 : j8 < 100000000000L ? 11 : 12 : j8 < 1000000000000000L ? j8 < 10000000000000L ? 13 : j8 < 100000000000000L ? 14 : 15 : j8 < 100000000000000000L ? j8 < 10000000000000000L ? 16 : 17 : j8 < 1000000000000000000L ? 18 : 19;
        } else if (j8 >= 10000) {
            i8 = j8 < 1000000 ? j8 < 100000 ? 5 : 6 : j8 < 10000000 ? 7 : 8;
        } else if (j8 >= 100) {
            i8 = j8 < 1000 ? 3 : 4;
        } else if (j8 >= 10) {
            i8 = 2;
        }
        if (z8) {
            i8++;
        }
        o oVarG0 = g0(i8);
        byte[] bArr = oVarG0.f17980a;
        int i9 = oVarG0.f17982c + i8;
        while (j8 != 0) {
            i9--;
            bArr[i9] = f17945i[(int) (j8 % 10)];
            j8 /= 10;
        }
        if (z8) {
            bArr[i9 - 1] = 45;
        }
        oVarG0.f17982c += i8;
        this.f17947h += i8;
        return this;
    }

    @Override // v7.d
    /* renamed from: n0, reason: merged with bridge method [inline-methods] */
    public c z(long j8) {
        if (j8 == 0) {
            return n(48);
        }
        int iNumberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j8)) / 4) + 1;
        o oVarG0 = g0(iNumberOfTrailingZeros);
        byte[] bArr = oVarG0.f17980a;
        int i8 = oVarG0.f17982c;
        for (int i9 = (i8 + iNumberOfTrailingZeros) - 1; i9 >= i8; i9--) {
            bArr[i9] = f17945i[(int) (15 & j8)];
            j8 >>>= 4;
        }
        oVarG0.f17982c += iNumberOfTrailingZeros;
        this.f17947h += iNumberOfTrailingZeros;
        return this;
    }

    @Override // v7.d
    /* renamed from: o0, reason: merged with bridge method [inline-methods] */
    public c j(int i8) {
        o oVarG0 = g0(4);
        byte[] bArr = oVarG0.f17980a;
        int i9 = oVarG0.f17982c;
        int i10 = i9 + 1;
        bArr[i9] = (byte) ((i8 >>> 24) & 255);
        int i11 = i10 + 1;
        bArr[i10] = (byte) ((i8 >>> 16) & 255);
        int i12 = i11 + 1;
        bArr[i11] = (byte) ((i8 >>> 8) & 255);
        bArr[i12] = (byte) (i8 & 255);
        oVarG0.f17982c = i12 + 1;
        this.f17947h += 4;
        return this;
    }

    @Override // v7.s
    public long p(c cVar, long j8) {
        if (cVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j8 < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j8);
        }
        long j9 = this.f17947h;
        if (j9 == 0) {
            return -1L;
        }
        if (j8 > j9) {
            j8 = j9;
        }
        cVar.B(this, j8);
        return j8;
    }

    @Override // v7.d
    /* renamed from: p0, reason: merged with bridge method [inline-methods] */
    public c i(int i8) {
        o oVarG0 = g0(2);
        byte[] bArr = oVarG0.f17980a;
        int i9 = oVarG0.f17982c;
        int i10 = i9 + 1;
        bArr[i9] = (byte) ((i8 >>> 8) & 255);
        bArr[i10] = (byte) (i8 & 255);
        oVarG0.f17982c = i10 + 1;
        this.f17947h += 2;
        return this;
    }

    public c q0(String str, int i8, int i9, Charset charset) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i8 < 0) {
            throw new IllegalAccessError("beginIndex < 0: " + i8);
        }
        if (i9 < i8) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i9 + " < " + i8);
        }
        if (i9 <= str.length()) {
            if (charset == null) {
                throw new IllegalArgumentException("charset == null");
            }
            if (charset.equals(u.f17995a)) {
                return s0(str, i8, i9);
            }
            byte[] bytes = str.substring(i8, i9).getBytes(charset);
            return x(bytes, 0, bytes.length);
        }
        throw new IllegalArgumentException("endIndex > string.length: " + i9 + " > " + str.length());
    }

    @Override // v7.d
    /* renamed from: r0, reason: merged with bridge method [inline-methods] */
    public c v(String str) {
        return s0(str, 0, str.length());
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        o oVar = this.f17946g;
        if (oVar == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), oVar.f17982c - oVar.f17981b);
        byteBuffer.put(oVar.f17980a, oVar.f17981b, iMin);
        int i8 = oVar.f17981b + iMin;
        oVar.f17981b = i8;
        this.f17947h -= iMin;
        if (i8 == oVar.f17982c) {
            this.f17946g = oVar.b();
            p.a(oVar);
        }
        return iMin;
    }

    public int read(byte[] bArr, int i8, int i9) {
        u.b(bArr.length, i8, i9);
        o oVar = this.f17946g;
        if (oVar == null) {
            return -1;
        }
        int iMin = Math.min(i9, oVar.f17982c - oVar.f17981b);
        System.arraycopy(oVar.f17980a, oVar.f17981b, bArr, i8, iMin);
        int i10 = oVar.f17981b + iMin;
        oVar.f17981b = i10;
        this.f17947h -= iMin;
        if (i10 == oVar.f17982c) {
            this.f17946g = oVar.b();
            p.a(oVar);
        }
        return iMin;
    }

    @Override // v7.e
    public byte readByte() {
        long j8 = this.f17947h;
        if (j8 == 0) {
            throw new IllegalStateException("size == 0");
        }
        o oVar = this.f17946g;
        int i8 = oVar.f17981b;
        int i9 = oVar.f17982c;
        int i10 = i8 + 1;
        byte b8 = oVar.f17980a[i8];
        this.f17947h = j8 - 1;
        if (i10 == i9) {
            this.f17946g = oVar.b();
            p.a(oVar);
        } else {
            oVar.f17981b = i10;
        }
        return b8;
    }

    @Override // v7.e
    public void readFully(byte[] bArr) throws EOFException {
        int i8 = 0;
        while (i8 < bArr.length) {
            int i9 = read(bArr, i8, bArr.length - i8);
            if (i9 == -1) {
                throw new EOFException();
            }
            i8 += i9;
        }
    }

    @Override // v7.e
    public int readInt() {
        long j8 = this.f17947h;
        if (j8 < 4) {
            throw new IllegalStateException("size < 4: " + this.f17947h);
        }
        o oVar = this.f17946g;
        int i8 = oVar.f17981b;
        int i9 = oVar.f17982c;
        if (i9 - i8 < 4) {
            return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
        }
        byte[] bArr = oVar.f17980a;
        int i10 = i8 + 1;
        int i11 = i10 + 1;
        int i12 = ((bArr[i8] & 255) << 24) | ((bArr[i10] & 255) << 16);
        int i13 = i11 + 1;
        int i14 = i12 | ((bArr[i11] & 255) << 8);
        int i15 = i13 + 1;
        int i16 = i14 | (bArr[i13] & 255);
        this.f17947h = j8 - 4;
        if (i15 == i9) {
            this.f17946g = oVar.b();
            p.a(oVar);
        } else {
            oVar.f17981b = i15;
        }
        return i16;
    }

    @Override // v7.e
    public short readShort() {
        long j8 = this.f17947h;
        if (j8 < 2) {
            throw new IllegalStateException("size < 2: " + this.f17947h);
        }
        o oVar = this.f17946g;
        int i8 = oVar.f17981b;
        int i9 = oVar.f17982c;
        if (i9 - i8 < 2) {
            return (short) (((readByte() & 255) << 8) | (readByte() & 255));
        }
        byte[] bArr = oVar.f17980a;
        int i10 = i8 + 1;
        int i11 = i10 + 1;
        int i12 = ((bArr[i8] & 255) << 8) | (bArr[i10] & 255);
        this.f17947h = j8 - 2;
        if (i11 == i9) {
            this.f17946g = oVar.b();
            p.a(oVar);
        } else {
            oVar.f17981b = i11;
        }
        return (short) i12;
    }

    @Override // v7.e
    public String s(long j8) throws EOFException {
        if (j8 < 0) {
            throw new IllegalArgumentException("limit < 0: " + j8);
        }
        long j9 = j8 != Long.MAX_VALUE ? j8 + 1 : Long.MAX_VALUE;
        long jM = M((byte) 10, 0L, j9);
        if (jM != -1) {
            return c0(jM);
        }
        if (j9 < d0() && K(j9 - 1) == 13 && K(j9) == 10) {
            return c0(j9);
        }
        c cVar = new c();
        C(cVar, 0L, Math.min(32L, d0()));
        throw new EOFException("\\n not found: limit=" + Math.min(d0(), j8) + " content=" + cVar.X().o() + (char) 8230);
    }

    public c s0(String str, int i8, int i9) {
        int i10;
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i8 < 0) {
            throw new IllegalArgumentException("beginIndex < 0: " + i8);
        }
        if (i9 < i8) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i9 + " < " + i8);
        }
        if (i9 > str.length()) {
            throw new IllegalArgumentException("endIndex > string.length: " + i9 + " > " + str.length());
        }
        while (i8 < i9) {
            char cCharAt = str.charAt(i8);
            if (cCharAt < 128) {
                o oVarG0 = g0(1);
                byte[] bArr = oVarG0.f17980a;
                int i11 = oVarG0.f17982c - i8;
                int iMin = Math.min(i9, 8192 - i11);
                int i12 = i8 + 1;
                bArr[i8 + i11] = (byte) cCharAt;
                while (i12 < iMin) {
                    char cCharAt2 = str.charAt(i12);
                    if (cCharAt2 >= 128) {
                        break;
                    }
                    bArr[i12 + i11] = (byte) cCharAt2;
                    i12++;
                }
                int i13 = oVarG0.f17982c;
                int i14 = (i11 + i12) - i13;
                oVarG0.f17982c = i13 + i14;
                this.f17947h += i14;
                i8 = i12;
            } else {
                if (cCharAt < 2048) {
                    i10 = (cCharAt >> 6) | 192;
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    n((cCharAt >> '\f') | 224);
                    i10 = ((cCharAt >> 6) & 63) | 128;
                } else {
                    int i15 = i8 + 1;
                    char cCharAt3 = i15 < i9 ? str.charAt(i15) : (char) 0;
                    if (cCharAt > 56319 || cCharAt3 < 56320 || cCharAt3 > 57343) {
                        n(63);
                        i8 = i15;
                    } else {
                        int i16 = (((cCharAt & 10239) << 10) | (9215 & cCharAt3)) + 65536;
                        n((i16 >> 18) | 240);
                        n(((i16 >> 12) & 63) | 128);
                        n(((i16 >> 6) & 63) | 128);
                        n((i16 & 63) | 128);
                        i8 += 2;
                    }
                }
                n(i10);
                n((cCharAt & '?') | 128);
                i8++;
            }
        }
        return this;
    }

    @Override // v7.e
    public void skip(long j8) throws EOFException {
        while (j8 > 0) {
            if (this.f17946g == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j8, r0.f17982c - r0.f17981b);
            long j9 = iMin;
            this.f17947h -= j9;
            j8 -= j9;
            o oVar = this.f17946g;
            int i8 = oVar.f17981b + iMin;
            oVar.f17981b = i8;
            if (i8 == oVar.f17982c) {
                this.f17946g = oVar.b();
                p.a(oVar);
            }
        }
    }

    public c t0(int i8) {
        int i9;
        int i10;
        if (i8 >= 128) {
            if (i8 < 2048) {
                i10 = (i8 >> 6) | 192;
            } else {
                if (i8 < 65536) {
                    if (i8 < 55296 || i8 > 57343) {
                        i9 = (i8 >> 12) | 224;
                    } else {
                        n(63);
                    }
                } else {
                    if (i8 > 1114111) {
                        throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i8));
                    }
                    n((i8 >> 18) | 240);
                    i9 = ((i8 >> 12) & 63) | 128;
                }
                n(i9);
                i10 = ((i8 >> 6) & 63) | 128;
            }
            n(i10);
            i8 = (i8 & 63) | 128;
            n(i8);
        } else {
            n(i8);
        }
        return this;
    }

    public String toString() {
        return e0().toString();
    }

    public final long u() {
        long j8 = this.f17947h;
        if (j8 == 0) {
            return 0L;
        }
        o oVar = this.f17946g.f17986g;
        return (oVar.f17982c >= 8192 || !oVar.f17984e) ? j8 : j8 - (r3 - oVar.f17981b);
    }

    @Override // v7.e
    public String w(Charset charset) {
        try {
            return Y(this.f17947h, charset);
        } catch (EOFException e8) {
            throw new AssertionError(e8);
        }
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer == null) {
            throw new IllegalArgumentException("source == null");
        }
        int iRemaining = byteBuffer.remaining();
        int i8 = iRemaining;
        while (i8 > 0) {
            o oVarG0 = g0(1);
            int iMin = Math.min(i8, 8192 - oVarG0.f17982c);
            byteBuffer.get(oVarG0.f17980a, oVarG0.f17982c, iMin);
            i8 -= iMin;
            oVarG0.f17982c += iMin;
        }
        this.f17947h += iRemaining;
        return iRemaining;
    }
}
