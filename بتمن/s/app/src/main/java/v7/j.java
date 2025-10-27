package v7;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* loaded from: classes.dex */
public final class j implements s {

    /* renamed from: h, reason: collision with root package name */
    private final e f17959h;

    /* renamed from: i, reason: collision with root package name */
    private final Inflater f17960i;

    /* renamed from: j, reason: collision with root package name */
    private final k f17961j;

    /* renamed from: g, reason: collision with root package name */
    private int f17958g = 0;

    /* renamed from: k, reason: collision with root package name */
    private final CRC32 f17962k = new CRC32();

    public j(s sVar) {
        if (sVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        Inflater inflater = new Inflater(true);
        this.f17960i = inflater;
        e eVarB = l.b(sVar);
        this.f17959h = eVarB;
        this.f17961j = new k(eVarB, inflater);
    }

    private void a(String str, int i8, int i9) throws IOException {
        if (i9 != i8) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", str, Integer.valueOf(i9), Integer.valueOf(i8)));
        }
    }

    private void b() throws IOException {
        this.f17959h.P(10L);
        byte bK = this.f17959h.c().K(3L);
        boolean z8 = ((bK >> 1) & 1) == 1;
        if (z8) {
            f(this.f17959h.c(), 0L, 10L);
        }
        a("ID1ID2", 8075, this.f17959h.readShort());
        this.f17959h.skip(8L);
        if (((bK >> 2) & 1) == 1) {
            this.f17959h.P(2L);
            if (z8) {
                f(this.f17959h.c(), 0L, 2L);
            }
            long jI = this.f17959h.c().I();
            this.f17959h.P(jI);
            if (z8) {
                f(this.f17959h.c(), 0L, jI);
            }
            this.f17959h.skip(jI);
        }
        if (((bK >> 3) & 1) == 1) {
            long jR = this.f17959h.R((byte) 0);
            if (jR == -1) {
                throw new EOFException();
            }
            if (z8) {
                f(this.f17959h.c(), 0L, jR + 1);
            }
            this.f17959h.skip(jR + 1);
        }
        if (((bK >> 4) & 1) == 1) {
            long jR2 = this.f17959h.R((byte) 0);
            if (jR2 == -1) {
                throw new EOFException();
            }
            if (z8) {
                f(this.f17959h.c(), 0L, jR2 + 1);
            }
            this.f17959h.skip(jR2 + 1);
        }
        if (z8) {
            a("FHCRC", this.f17959h.I(), (short) this.f17962k.getValue());
            this.f17962k.reset();
        }
    }

    private void e() throws IOException {
        a("CRC", this.f17959h.E(), (int) this.f17962k.getValue());
        a("ISIZE", this.f17959h.E(), (int) this.f17960i.getBytesWritten());
    }

    private void f(c cVar, long j8, long j9) {
        o oVar = cVar.f17946g;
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
            int iMin = (int) Math.min(oVar.f17982c - r7, j9);
            this.f17962k.update(oVar.f17980a, (int) (oVar.f17981b + j8), iMin);
            j9 -= iMin;
            oVar = oVar.f17985f;
            j8 = 0;
        }
    }

    @Override // v7.s, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f17961j.close();
    }

    @Override // v7.s
    public t d() {
        return this.f17959h.d();
    }

    @Override // v7.s
    public long p(c cVar, long j8) throws IOException {
        if (j8 < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j8);
        }
        if (j8 == 0) {
            return 0L;
        }
        if (this.f17958g == 0) {
            b();
            this.f17958g = 1;
        }
        if (this.f17958g == 1) {
            long j9 = cVar.f17947h;
            long jP = this.f17961j.p(cVar, j8);
            if (jP != -1) {
                f(cVar, j9, jP);
                return jP;
            }
            this.f17958g = 2;
        }
        if (this.f17958g == 2) {
            e();
            this.f17958g = 3;
            if (!this.f17959h.m()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }
}
