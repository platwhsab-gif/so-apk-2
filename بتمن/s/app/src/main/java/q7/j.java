package q7;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import q7.d;

/* loaded from: classes.dex */
final class j implements Closeable {

    /* renamed from: m, reason: collision with root package name */
    private static final Logger f16304m = Logger.getLogger(e.class.getName());

    /* renamed from: g, reason: collision with root package name */
    private final v7.d f16305g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f16306h;

    /* renamed from: i, reason: collision with root package name */
    private final v7.c f16307i;

    /* renamed from: j, reason: collision with root package name */
    private int f16308j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f16309k;

    /* renamed from: l, reason: collision with root package name */
    final d.b f16310l;

    j(v7.d dVar, boolean z8) {
        this.f16305g = dVar;
        this.f16306h = z8;
        v7.c cVar = new v7.c();
        this.f16307i = cVar;
        this.f16310l = new d.b(cVar);
        this.f16308j = 16384;
    }

    private void L(int i8, long j8) throws IOException {
        while (j8 > 0) {
            int iMin = (int) Math.min(this.f16308j, j8);
            long j9 = iMin;
            j8 -= j9;
            h(i8, iMin, (byte) 9, j8 == 0 ? (byte) 4 : (byte) 0);
            this.f16305g.B(this.f16307i, j9);
        }
    }

    private static void M(v7.d dVar, int i8) throws IOException {
        dVar.n((i8 >>> 16) & 255);
        dVar.n((i8 >>> 8) & 255);
        dVar.n(i8 & 255);
    }

    public synchronized void C(m mVar) throws IOException {
        if (this.f16309k) {
            throw new IOException("closed");
        }
        int i8 = 0;
        h(0, mVar.j() * 6, (byte) 4, (byte) 0);
        while (i8 < 10) {
            if (mVar.g(i8)) {
                this.f16305g.i(i8 == 4 ? 3 : i8 == 7 ? 4 : i8);
                this.f16305g.j(mVar.b(i8));
            }
            i8++;
        }
        this.f16305g.flush();
    }

    public synchronized void F(boolean z8, int i8, int i9, List<c> list) throws IOException {
        if (this.f16309k) {
            throw new IOException("closed");
        }
        o(z8, i8, list);
    }

    public synchronized void K(int i8, long j8) throws IOException {
        if (this.f16309k) {
            throw new IOException("closed");
        }
        if (j8 == 0 || j8 > 2147483647L) {
            throw e.c("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", Long.valueOf(j8));
        }
        h(i8, 4, (byte) 8, (byte) 0);
        this.f16305g.j((int) j8);
        this.f16305g.flush();
    }

    public synchronized void a(m mVar) throws IOException {
        if (this.f16309k) {
            throw new IOException("closed");
        }
        this.f16308j = mVar.f(this.f16308j);
        if (mVar.c() != -1) {
            this.f16310l.e(mVar.c());
        }
        h(0, 0, (byte) 4, (byte) 1);
        this.f16305g.flush();
    }

    public synchronized void b() throws IOException {
        if (this.f16309k) {
            throw new IOException("closed");
        }
        if (this.f16306h) {
            Logger logger = f16304m;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(l7.c.q(">> CONNECTION %s", e.f16192a.o()));
            }
            this.f16305g.H(e.f16192a.y());
            this.f16305g.flush();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.f16309k = true;
        this.f16305g.close();
    }

    public synchronized void e(boolean z8, int i8, v7.c cVar, int i9) throws IOException {
        if (this.f16309k) {
            throw new IOException("closed");
        }
        f(i8, z8 ? (byte) 1 : (byte) 0, cVar, i9);
    }

    void f(int i8, byte b8, v7.c cVar, int i9) throws IOException {
        h(i8, i9, (byte) 0, b8);
        if (i9 > 0) {
            this.f16305g.B(cVar, i9);
        }
    }

    public synchronized void flush() throws IOException {
        if (this.f16309k) {
            throw new IOException("closed");
        }
        this.f16305g.flush();
    }

    public void h(int i8, int i9, byte b8, byte b9) throws IOException {
        Logger logger = f16304m;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(e.b(false, i8, i9, b8, b9));
        }
        int i10 = this.f16308j;
        if (i9 > i10) {
            throw e.c("FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf(i10), Integer.valueOf(i9));
        }
        if ((Integer.MIN_VALUE & i8) != 0) {
            throw e.c("reserved bit set: %s", Integer.valueOf(i8));
        }
        M(this.f16305g, i9);
        this.f16305g.n(b8 & 255);
        this.f16305g.n(b9 & 255);
        this.f16305g.j(i8 & Integer.MAX_VALUE);
    }

    public synchronized void l(int i8, b bVar, byte[] bArr) throws IOException {
        if (this.f16309k) {
            throw new IOException("closed");
        }
        if (bVar.httpCode == -1) {
            throw e.c("errorCode.httpCode == -1", new Object[0]);
        }
        h(0, bArr.length + 8, (byte) 7, (byte) 0);
        this.f16305g.j(i8);
        this.f16305g.j(bVar.httpCode);
        if (bArr.length > 0) {
            this.f16305g.H(bArr);
        }
        this.f16305g.flush();
    }

    void o(boolean z8, int i8, List<c> list) throws IOException {
        if (this.f16309k) {
            throw new IOException("closed");
        }
        this.f16310l.g(list);
        long jD0 = this.f16307i.d0();
        int iMin = (int) Math.min(this.f16308j, jD0);
        long j8 = iMin;
        byte b8 = jD0 == j8 ? (byte) 4 : (byte) 0;
        if (z8) {
            b8 = (byte) (b8 | 1);
        }
        h(i8, iMin, (byte) 1, b8);
        this.f16305g.B(this.f16307i, j8);
        if (jD0 > j8) {
            L(i8, jD0 - j8);
        }
    }

    public int r() {
        return this.f16308j;
    }

    public synchronized void t(boolean z8, int i8, int i9) throws IOException {
        if (this.f16309k) {
            throw new IOException("closed");
        }
        h(0, 8, (byte) 6, z8 ? (byte) 1 : (byte) 0);
        this.f16305g.j(i8);
        this.f16305g.j(i9);
        this.f16305g.flush();
    }

    public synchronized void u(int i8, int i9, List<c> list) throws IOException {
        if (this.f16309k) {
            throw new IOException("closed");
        }
        this.f16310l.g(list);
        long jD0 = this.f16307i.d0();
        int iMin = (int) Math.min(this.f16308j - 4, jD0);
        long j8 = iMin;
        h(i8, iMin + 4, (byte) 5, jD0 == j8 ? (byte) 4 : (byte) 0);
        this.f16305g.j(i9 & Integer.MAX_VALUE);
        this.f16305g.B(this.f16307i, j8);
        if (jD0 > j8) {
            L(i8, jD0 - j8);
        }
    }

    public synchronized void y(int i8, b bVar) throws IOException {
        if (this.f16309k) {
            throw new IOException("closed");
        }
        if (bVar.httpCode == -1) {
            throw new IllegalArgumentException();
        }
        h(i8, 4, (byte) 3, (byte) 0);
        this.f16305g.j(bVar.httpCode);
        this.f16305g.flush();
    }
}
