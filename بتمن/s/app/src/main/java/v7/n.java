package v7;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
final class n implements e {

    /* renamed from: g, reason: collision with root package name */
    public final c f17976g = new c();

    /* renamed from: h, reason: collision with root package name */
    public final s f17977h;

    /* renamed from: i, reason: collision with root package name */
    boolean f17978i;

    class a extends InputStream {
        a() {
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            n nVar = n.this;
            if (nVar.f17978i) {
                throw new IOException("closed");
            }
            return (int) Math.min(nVar.f17976g.f17947h, 2147483647L);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            n.this.close();
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            n nVar = n.this;
            if (nVar.f17978i) {
                throw new IOException("closed");
            }
            c cVar = nVar.f17976g;
            if (cVar.f17947h == 0 && nVar.f17977h.p(cVar, 8192L) == -1) {
                return -1;
            }
            return n.this.f17976g.readByte() & 255;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i8, int i9) throws IOException {
            if (n.this.f17978i) {
                throw new IOException("closed");
            }
            u.b(bArr.length, i8, i9);
            n nVar = n.this;
            c cVar = nVar.f17976g;
            if (cVar.f17947h == 0 && nVar.f17977h.p(cVar, 8192L) == -1) {
                return -1;
            }
            return n.this.f17976g.read(bArr, i8, i9);
        }

        public String toString() {
            return n.this + ".inputStream()";
        }
    }

    n(s sVar) {
        if (sVar == null) {
            throw new NullPointerException("source == null");
        }
        this.f17977h = sVar;
    }

    @Override // v7.e
    public boolean A(long j8) throws IOException {
        c cVar;
        if (j8 < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j8);
        }
        if (this.f17978i) {
            throw new IllegalStateException("closed");
        }
        do {
            cVar = this.f17976g;
            if (cVar.f17947h >= j8) {
                return true;
            }
        } while (this.f17977h.p(cVar, 8192L) != -1);
        return false;
    }

    @Override // v7.e
    public String D() throws IOException {
        return s(Long.MAX_VALUE);
    }

    @Override // v7.e
    public int E() throws IOException {
        P(4L);
        return this.f17976g.E();
    }

    @Override // v7.e
    public byte[] G(long j8) throws IOException {
        P(j8);
        return this.f17976g.G(j8);
    }

    @Override // v7.e
    public short I() throws IOException {
        P(2L);
        return this.f17976g.I();
    }

    @Override // v7.e
    public long O(r rVar) throws IOException {
        c cVar;
        if (rVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        long j8 = 0;
        while (true) {
            long jP = this.f17977h.p(this.f17976g, 8192L);
            cVar = this.f17976g;
            if (jP == -1) {
                break;
            }
            long jU = cVar.u();
            if (jU > 0) {
                j8 += jU;
                rVar.B(this.f17976g, jU);
            }
        }
        if (cVar.d0() <= 0) {
            return j8;
        }
        long jD0 = j8 + this.f17976g.d0();
        c cVar2 = this.f17976g;
        rVar.B(cVar2, cVar2.d0());
        return jD0;
    }

    @Override // v7.e
    public void P(long j8) throws IOException {
        if (!A(j8)) {
            throw new EOFException();
        }
    }

    @Override // v7.e
    public long R(byte b8) throws IOException {
        return a(b8, 0L, Long.MAX_VALUE);
    }

    @Override // v7.e
    public long S() throws IOException {
        byte bK;
        P(1L);
        int i8 = 0;
        while (true) {
            int i9 = i8 + 1;
            if (!A(i9)) {
                break;
            }
            bK = this.f17976g.K(i8);
            if ((bK < 48 || bK > 57) && ((bK < 97 || bK > 102) && (bK < 65 || bK > 70))) {
                break;
            }
            i8 = i9;
        }
        if (i8 == 0) {
            throw new NumberFormatException(String.format("Expected leading [0-9a-fA-F] character but was %#x", Byte.valueOf(bK)));
        }
        return this.f17976g.S();
    }

    @Override // v7.e
    public InputStream T() {
        return new a();
    }

    public long a(byte b8, long j8, long j9) throws IOException {
        if (this.f17978i) {
            throw new IllegalStateException("closed");
        }
        if (j8 < 0 || j9 < j8) {
            throw new IllegalArgumentException(String.format("fromIndex=%s toIndex=%s", Long.valueOf(j8), Long.valueOf(j9)));
        }
        while (j8 < j9) {
            long jM = this.f17976g.M(b8, j8, j9);
            if (jM != -1) {
                return jM;
            }
            c cVar = this.f17976g;
            long j10 = cVar.f17947h;
            if (j10 >= j9 || this.f17977h.p(cVar, 8192L) == -1) {
                break;
            }
            j8 = Math.max(j8, j10);
        }
        return -1L;
    }

    public boolean b(long j8, f fVar, int i8, int i9) throws IOException {
        if (this.f17978i) {
            throw new IllegalStateException("closed");
        }
        if (j8 < 0 || i8 < 0 || i9 < 0 || fVar.u() - i8 < i9) {
            return false;
        }
        for (int i10 = 0; i10 < i9; i10++) {
            long j9 = i10 + j8;
            if (!A(1 + j9) || this.f17976g.K(j9) != fVar.n(i8 + i10)) {
                return false;
            }
        }
        return true;
    }

    @Override // v7.e, v7.d
    public c c() {
        return this.f17976g;
    }

    @Override // v7.s, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f17978i) {
            return;
        }
        this.f17978i = true;
        this.f17977h.close();
        this.f17976g.f();
    }

    @Override // v7.s
    public t d() {
        return this.f17977h.d();
    }

    @Override // v7.e
    public f g(long j8) throws IOException {
        P(j8);
        return this.f17976g.g(j8);
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f17978i;
    }

    @Override // v7.e
    public boolean k(long j8, f fVar) throws IOException {
        return b(j8, fVar, 0, fVar.u());
    }

    @Override // v7.e
    public boolean m() throws IOException {
        if (this.f17978i) {
            throw new IllegalStateException("closed");
        }
        return this.f17976g.m() && this.f17977h.p(this.f17976g, 8192L) == -1;
    }

    @Override // v7.s
    public long p(c cVar, long j8) throws IOException {
        if (cVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j8 < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j8);
        }
        if (this.f17978i) {
            throw new IllegalStateException("closed");
        }
        c cVar2 = this.f17976g;
        if (cVar2.f17947h == 0 && this.f17977h.p(cVar2, 8192L) == -1) {
            return -1L;
        }
        return this.f17976g.p(cVar, Math.min(j8, this.f17976g.f17947h));
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        c cVar = this.f17976g;
        if (cVar.f17947h == 0 && this.f17977h.p(cVar, 8192L) == -1) {
            return -1;
        }
        return this.f17976g.read(byteBuffer);
    }

    @Override // v7.e
    public byte readByte() throws IOException {
        P(1L);
        return this.f17976g.readByte();
    }

    @Override // v7.e
    public void readFully(byte[] bArr) throws IOException {
        try {
            P(bArr.length);
            this.f17976g.readFully(bArr);
        } catch (EOFException e8) {
            int i8 = 0;
            while (true) {
                c cVar = this.f17976g;
                long j8 = cVar.f17947h;
                if (j8 <= 0) {
                    throw e8;
                }
                int i9 = cVar.read(bArr, i8, (int) j8);
                if (i9 == -1) {
                    throw new AssertionError();
                }
                i8 += i9;
            }
        }
    }

    @Override // v7.e
    public int readInt() throws IOException {
        P(4L);
        return this.f17976g.readInt();
    }

    @Override // v7.e
    public short readShort() throws IOException {
        P(2L);
        return this.f17976g.readShort();
    }

    @Override // v7.e
    public String s(long j8) throws IOException {
        if (j8 < 0) {
            throw new IllegalArgumentException("limit < 0: " + j8);
        }
        long j9 = j8 == Long.MAX_VALUE ? Long.MAX_VALUE : j8 + 1;
        long jA = a((byte) 10, 0L, j9);
        if (jA != -1) {
            return this.f17976g.c0(jA);
        }
        if (j9 < Long.MAX_VALUE && A(j9) && this.f17976g.K(j9 - 1) == 13 && A(1 + j9) && this.f17976g.K(j9) == 10) {
            return this.f17976g.c0(j9);
        }
        c cVar = new c();
        c cVar2 = this.f17976g;
        cVar2.C(cVar, 0L, Math.min(32L, cVar2.d0()));
        throw new EOFException("\\n not found: limit=" + Math.min(this.f17976g.d0(), j8) + " content=" + cVar.X().o() + (char) 8230);
    }

    @Override // v7.e
    public void skip(long j8) throws IOException {
        if (this.f17978i) {
            throw new IllegalStateException("closed");
        }
        while (j8 > 0) {
            c cVar = this.f17976g;
            if (cVar.f17947h == 0 && this.f17977h.p(cVar, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j8, this.f17976g.d0());
            this.f17976g.skip(jMin);
            j8 -= jMin;
        }
    }

    public String toString() {
        return "buffer(" + this.f17977h + ")";
    }

    @Override // v7.e
    public String w(Charset charset) throws IOException {
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        this.f17976g.k0(this.f17977h);
        return this.f17976g.w(charset);
    }
}
