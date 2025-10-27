package q7;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import q7.d;
import v7.s;
import v7.t;

/* loaded from: classes.dex */
final class h implements Closeable {

    /* renamed from: k, reason: collision with root package name */
    static final Logger f16270k = Logger.getLogger(e.class.getName());

    /* renamed from: g, reason: collision with root package name */
    private final v7.e f16271g;

    /* renamed from: h, reason: collision with root package name */
    private final a f16272h;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f16273i;

    /* renamed from: j, reason: collision with root package name */
    final d.a f16274j;

    static final class a implements s {

        /* renamed from: g, reason: collision with root package name */
        private final v7.e f16275g;

        /* renamed from: h, reason: collision with root package name */
        int f16276h;

        /* renamed from: i, reason: collision with root package name */
        byte f16277i;

        /* renamed from: j, reason: collision with root package name */
        int f16278j;

        /* renamed from: k, reason: collision with root package name */
        int f16279k;

        /* renamed from: l, reason: collision with root package name */
        short f16280l;

        a(v7.e eVar) {
            this.f16275g = eVar;
        }

        private void a() throws IOException {
            int i8 = this.f16278j;
            int iR = h.r(this.f16275g);
            this.f16279k = iR;
            this.f16276h = iR;
            byte b8 = (byte) (this.f16275g.readByte() & 255);
            this.f16277i = (byte) (this.f16275g.readByte() & 255);
            Logger logger = h.f16270k;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(e.b(true, this.f16278j, this.f16276h, b8, this.f16277i));
            }
            int i9 = this.f16275g.readInt() & Integer.MAX_VALUE;
            this.f16278j = i9;
            if (b8 != 9) {
                throw e.d("%s != TYPE_CONTINUATION", Byte.valueOf(b8));
            }
            if (i9 != i8) {
                throw e.d("TYPE_CONTINUATION streamId changed", new Object[0]);
            }
        }

        @Override // v7.s, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        @Override // v7.s
        public t d() {
            return this.f16275g.d();
        }

        @Override // v7.s
        public long p(v7.c cVar, long j8) throws IOException {
            while (true) {
                int i8 = this.f16279k;
                if (i8 != 0) {
                    long jP = this.f16275g.p(cVar, Math.min(j8, i8));
                    if (jP == -1) {
                        return -1L;
                    }
                    this.f16279k = (int) (this.f16279k - jP);
                    return jP;
                }
                this.f16275g.skip(this.f16280l);
                this.f16280l = (short) 0;
                if ((this.f16277i & 4) != 0) {
                    return -1L;
                }
                a();
            }
        }
    }

    interface b {
        void a();

        void b(int i8, q7.b bVar);

        void c(boolean z8, int i8, int i9, List<c> list);

        void d(int i8, long j8);

        void e(int i8, q7.b bVar, v7.f fVar);

        void f(boolean z8, m mVar);

        void g(boolean z8, int i8, int i9);

        void h(int i8, int i9, int i10, boolean z8);

        void i(int i8, int i9, List<c> list) throws IOException;

        void j(boolean z8, int i8, v7.e eVar, int i9) throws IOException;
    }

    h(v7.e eVar, boolean z8) {
        this.f16271g = eVar;
        this.f16273i = z8;
        a aVar = new a(eVar);
        this.f16272h = aVar;
        this.f16274j = new d.a(4096, aVar);
    }

    private void C(b bVar, int i8, byte b8, int i9) throws IOException {
        if (i9 == 0) {
            throw e.d("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
        }
        short s8 = (b8 & 8) != 0 ? (short) (this.f16271g.readByte() & 255) : (short) 0;
        bVar.i(i9, this.f16271g.readInt() & Integer.MAX_VALUE, l(a(i8 - 4, b8, s8), s8, b8, i9));
    }

    private void F(b bVar, int i8, byte b8, int i9) throws IOException {
        if (i8 != 4) {
            throw e.d("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(i8));
        }
        if (i9 == 0) {
            throw e.d("TYPE_RST_STREAM streamId == 0", new Object[0]);
        }
        int i10 = this.f16271g.readInt();
        q7.b bVarFromHttp2 = q7.b.fromHttp2(i10);
        if (bVarFromHttp2 == null) {
            throw e.d("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(i10));
        }
        bVar.b(i9, bVarFromHttp2);
    }

    private void K(b bVar, int i8, byte b8, int i9) throws IOException {
        if (i9 != 0) {
            throw e.d("TYPE_SETTINGS streamId != 0", new Object[0]);
        }
        if ((b8 & 1) != 0) {
            if (i8 != 0) {
                throw e.d("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
            }
            bVar.a();
            return;
        }
        if (i8 % 6 != 0) {
            throw e.d("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(i8));
        }
        m mVar = new m();
        for (int i10 = 0; i10 < i8; i10 += 6) {
            int i11 = this.f16271g.readShort() & 65535;
            int i12 = this.f16271g.readInt();
            if (i11 == 2) {
                if (i12 != 0 && i12 != 1) {
                    throw e.d("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                }
            } else if (i11 == 3) {
                i11 = 4;
            } else if (i11 == 4) {
                i11 = 7;
                if (i12 < 0) {
                    throw e.d("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                }
            } else if (i11 == 5 && (i12 < 16384 || i12 > 16777215)) {
                throw e.d("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(i12));
            }
            mVar.i(i11, i12);
        }
        bVar.f(false, mVar);
    }

    private void L(b bVar, int i8, byte b8, int i9) throws IOException {
        if (i8 != 4) {
            throw e.d("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(i8));
        }
        long j8 = this.f16271g.readInt() & 2147483647L;
        if (j8 == 0) {
            throw e.d("windowSizeIncrement was 0", Long.valueOf(j8));
        }
        bVar.d(i9, j8);
    }

    static int a(int i8, byte b8, short s8) throws IOException {
        if ((b8 & 8) != 0) {
            i8--;
        }
        if (s8 <= i8) {
            return (short) (i8 - s8);
        }
        throw e.d("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s8), Integer.valueOf(i8));
    }

    private void f(b bVar, int i8, byte b8, int i9) throws IOException {
        if (i9 == 0) {
            throw e.d("PROTOCOL_ERROR: TYPE_DATA streamId == 0", new Object[0]);
        }
        boolean z8 = (b8 & 1) != 0;
        if ((b8 & 32) != 0) {
            throw e.d("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
        }
        short s8 = (b8 & 8) != 0 ? (short) (this.f16271g.readByte() & 255) : (short) 0;
        bVar.j(z8, i9, this.f16271g, a(i8, b8, s8));
        this.f16271g.skip(s8);
    }

    private void h(b bVar, int i8, byte b8, int i9) throws IOException {
        if (i8 < 8) {
            throw e.d("TYPE_GOAWAY length < 8: %s", Integer.valueOf(i8));
        }
        if (i9 != 0) {
            throw e.d("TYPE_GOAWAY streamId != 0", new Object[0]);
        }
        int i10 = this.f16271g.readInt();
        int i11 = this.f16271g.readInt();
        int i12 = i8 - 8;
        q7.b bVarFromHttp2 = q7.b.fromHttp2(i11);
        if (bVarFromHttp2 == null) {
            throw e.d("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(i11));
        }
        v7.f fVarG = v7.f.f17951k;
        if (i12 > 0) {
            fVarG = this.f16271g.g(i12);
        }
        bVar.e(i10, bVarFromHttp2, fVarG);
    }

    private List<c> l(int i8, short s8, byte b8, int i9) throws IOException {
        a aVar = this.f16272h;
        aVar.f16279k = i8;
        aVar.f16276h = i8;
        aVar.f16280l = s8;
        aVar.f16277i = b8;
        aVar.f16278j = i9;
        this.f16274j.k();
        return this.f16274j.e();
    }

    private void o(b bVar, int i8, byte b8, int i9) throws IOException {
        if (i9 == 0) {
            throw e.d("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
        }
        boolean z8 = (b8 & 1) != 0;
        short s8 = (b8 & 8) != 0 ? (short) (this.f16271g.readByte() & 255) : (short) 0;
        if ((b8 & 32) != 0) {
            u(bVar, i9);
            i8 -= 5;
        }
        bVar.c(z8, i9, -1, l(a(i8, b8, s8), s8, b8, i9));
    }

    static int r(v7.e eVar) throws IOException {
        return (eVar.readByte() & 255) | ((eVar.readByte() & 255) << 16) | ((eVar.readByte() & 255) << 8);
    }

    private void t(b bVar, int i8, byte b8, int i9) throws IOException {
        if (i8 != 8) {
            throw e.d("TYPE_PING length != 8: %s", Integer.valueOf(i8));
        }
        if (i9 != 0) {
            throw e.d("TYPE_PING streamId != 0", new Object[0]);
        }
        bVar.g((b8 & 1) != 0, this.f16271g.readInt(), this.f16271g.readInt());
    }

    private void u(b bVar, int i8) throws IOException {
        int i9 = this.f16271g.readInt();
        bVar.h(i8, i9 & Integer.MAX_VALUE, (this.f16271g.readByte() & 255) + 1, (Integer.MIN_VALUE & i9) != 0);
    }

    private void y(b bVar, int i8, byte b8, int i9) throws IOException {
        if (i8 != 5) {
            throw e.d("TYPE_PRIORITY length: %d != 5", Integer.valueOf(i8));
        }
        if (i9 == 0) {
            throw e.d("TYPE_PRIORITY streamId == 0", new Object[0]);
        }
        u(bVar, i9);
    }

    public boolean b(boolean z8, b bVar) throws IOException {
        try {
            this.f16271g.P(9L);
            int iR = r(this.f16271g);
            if (iR < 0 || iR > 16384) {
                throw e.d("FRAME_SIZE_ERROR: %s", Integer.valueOf(iR));
            }
            byte b8 = (byte) (this.f16271g.readByte() & 255);
            if (z8 && b8 != 4) {
                throw e.d("Expected a SETTINGS frame but was %s", Byte.valueOf(b8));
            }
            byte b9 = (byte) (this.f16271g.readByte() & 255);
            int i8 = this.f16271g.readInt() & Integer.MAX_VALUE;
            Logger logger = f16270k;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(e.b(true, i8, iR, b8, b9));
            }
            switch (b8) {
                case 0:
                    f(bVar, iR, b9, i8);
                    return true;
                case 1:
                    o(bVar, iR, b9, i8);
                    return true;
                case 2:
                    y(bVar, iR, b9, i8);
                    return true;
                case 3:
                    F(bVar, iR, b9, i8);
                    return true;
                case 4:
                    K(bVar, iR, b9, i8);
                    return true;
                case 5:
                    C(bVar, iR, b9, i8);
                    return true;
                case 6:
                    t(bVar, iR, b9, i8);
                    return true;
                case 7:
                    h(bVar, iR, b9, i8);
                    return true;
                case 8:
                    L(bVar, iR, b9, i8);
                    return true;
                default:
                    this.f16271g.skip(iR);
                    return true;
            }
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f16271g.close();
    }

    public void e(b bVar) throws IOException {
        if (this.f16273i) {
            if (!b(true, bVar)) {
                throw e.d("Required SETTINGS preface not received", new Object[0]);
            }
            return;
        }
        v7.e eVar = this.f16271g;
        v7.f fVar = e.f16192a;
        v7.f fVarG = eVar.g(fVar.u());
        Logger logger = f16270k;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(l7.c.q("<< CONNECTION %s", fVarG.o()));
        }
        if (!fVar.equals(fVarG)) {
            throw e.d("Expected a connection header but was %s", fVarG.z());
        }
    }
}
