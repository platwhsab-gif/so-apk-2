package v7;

import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
final class m implements d {

    /* renamed from: g, reason: collision with root package name */
    public final c f17973g = new c();

    /* renamed from: h, reason: collision with root package name */
    public final r f17974h;

    /* renamed from: i, reason: collision with root package name */
    boolean f17975i;

    m(r rVar) {
        if (rVar == null) {
            throw new NullPointerException("sink == null");
        }
        this.f17974h = rVar;
    }

    @Override // v7.r
    public void B(c cVar, long j8) throws IOException {
        if (this.f17975i) {
            throw new IllegalStateException("closed");
        }
        this.f17973g.B(cVar, j8);
        q();
    }

    @Override // v7.d
    public d H(byte[] bArr) throws IOException {
        if (this.f17975i) {
            throw new IllegalStateException("closed");
        }
        this.f17973g.H(bArr);
        return q();
    }

    @Override // v7.d
    public d J(f fVar) throws IOException {
        if (this.f17975i) {
            throw new IllegalStateException("closed");
        }
        this.f17973g.J(fVar);
        return q();
    }

    @Override // v7.d
    public d Q(long j8) throws IOException {
        if (this.f17975i) {
            throw new IllegalStateException("closed");
        }
        this.f17973g.Q(j8);
        return q();
    }

    @Override // v7.d
    public c c() {
        return this.f17973g;
    }

    @Override // v7.r, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.f17975i) {
            return;
        }
        Throwable th = null;
        try {
            c cVar = this.f17973g;
            long j8 = cVar.f17947h;
            if (j8 > 0) {
                this.f17974h.B(cVar, j8);
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            this.f17974h.close();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        this.f17975i = true;
        if (th != null) {
            u.e(th);
        }
    }

    @Override // v7.r
    public t d() {
        return this.f17974h.d();
    }

    @Override // v7.d, v7.r, java.io.Flushable
    public void flush() throws IOException {
        if (this.f17975i) {
            throw new IllegalStateException("closed");
        }
        c cVar = this.f17973g;
        long j8 = cVar.f17947h;
        if (j8 > 0) {
            this.f17974h.B(cVar, j8);
        }
        this.f17974h.flush();
    }

    @Override // v7.d
    public d i(int i8) throws IOException {
        if (this.f17975i) {
            throw new IllegalStateException("closed");
        }
        this.f17973g.i(i8);
        return q();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f17975i;
    }

    @Override // v7.d
    public d j(int i8) throws IOException {
        if (this.f17975i) {
            throw new IllegalStateException("closed");
        }
        this.f17973g.j(i8);
        return q();
    }

    @Override // v7.d
    public d n(int i8) throws IOException {
        if (this.f17975i) {
            throw new IllegalStateException("closed");
        }
        this.f17973g.n(i8);
        return q();
    }

    @Override // v7.d
    public d q() throws IOException {
        if (this.f17975i) {
            throw new IllegalStateException("closed");
        }
        long jU = this.f17973g.u();
        if (jU > 0) {
            this.f17974h.B(this.f17973g, jU);
        }
        return this;
    }

    public String toString() {
        return "buffer(" + this.f17974h + ")";
    }

    @Override // v7.d
    public d v(String str) throws IOException {
        if (this.f17975i) {
            throw new IllegalStateException("closed");
        }
        this.f17973g.v(str);
        return q();
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (this.f17975i) {
            throw new IllegalStateException("closed");
        }
        int iWrite = this.f17973g.write(byteBuffer);
        q();
        return iWrite;
    }

    @Override // v7.d
    public d x(byte[] bArr, int i8, int i9) throws IOException {
        if (this.f17975i) {
            throw new IllegalStateException("closed");
        }
        this.f17973g.x(bArr, i8, i9);
        return q();
    }

    @Override // v7.d
    public d z(long j8) throws IOException {
        if (this.f17975i) {
            throw new IllegalStateException("closed");
        }
        this.f17973g.z(j8);
        return q();
    }
}
