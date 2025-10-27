package v7;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* loaded from: classes.dex */
public final class k implements s {

    /* renamed from: g, reason: collision with root package name */
    private final e f17963g;

    /* renamed from: h, reason: collision with root package name */
    private final Inflater f17964h;

    /* renamed from: i, reason: collision with root package name */
    private int f17965i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f17966j;

    k(e eVar, Inflater inflater) {
        if (eVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (inflater == null) {
            throw new IllegalArgumentException("inflater == null");
        }
        this.f17963g = eVar;
        this.f17964h = inflater;
    }

    private void b() throws IOException {
        int i8 = this.f17965i;
        if (i8 == 0) {
            return;
        }
        int remaining = i8 - this.f17964h.getRemaining();
        this.f17965i -= remaining;
        this.f17963g.skip(remaining);
    }

    public final boolean a() throws IOException {
        if (!this.f17964h.needsInput()) {
            return false;
        }
        b();
        if (this.f17964h.getRemaining() != 0) {
            throw new IllegalStateException("?");
        }
        if (this.f17963g.m()) {
            return true;
        }
        o oVar = this.f17963g.c().f17946g;
        int i8 = oVar.f17982c;
        int i9 = oVar.f17981b;
        int i10 = i8 - i9;
        this.f17965i = i10;
        this.f17964h.setInput(oVar.f17980a, i9, i10);
        return false;
    }

    @Override // v7.s, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f17966j) {
            return;
        }
        this.f17964h.end();
        this.f17966j = true;
        this.f17963g.close();
    }

    @Override // v7.s
    public t d() {
        return this.f17963g.d();
    }

    @Override // v7.s
    public long p(c cVar, long j8) throws IOException {
        boolean zA;
        if (j8 < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j8);
        }
        if (this.f17966j) {
            throw new IllegalStateException("closed");
        }
        if (j8 == 0) {
            return 0L;
        }
        do {
            zA = a();
            try {
                o oVarG0 = cVar.g0(1);
                int iInflate = this.f17964h.inflate(oVarG0.f17980a, oVarG0.f17982c, (int) Math.min(j8, 8192 - oVarG0.f17982c));
                if (iInflate > 0) {
                    oVarG0.f17982c += iInflate;
                    long j9 = iInflate;
                    cVar.f17947h += j9;
                    return j9;
                }
                if (!this.f17964h.finished() && !this.f17964h.needsDictionary()) {
                }
                b();
                if (oVarG0.f17981b != oVarG0.f17982c) {
                    return -1L;
                }
                cVar.f17946g = oVarG0.b();
                p.a(oVarG0);
                return -1L;
            } catch (DataFormatException e8) {
                throw new IOException(e8);
            }
        } while (!zA);
        throw new EOFException("source exhausted prematurely");
    }
}
