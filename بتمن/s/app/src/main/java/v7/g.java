package v7;

import java.io.IOException;

/* loaded from: classes.dex */
public abstract class g implements r {

    /* renamed from: g, reason: collision with root package name */
    private final r f17955g;

    public g(r rVar) {
        if (rVar == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.f17955g = rVar;
    }

    @Override // v7.r
    public void B(c cVar, long j8) throws IOException {
        this.f17955g.B(cVar, j8);
    }

    @Override // v7.r, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f17955g.close();
    }

    @Override // v7.r
    public t d() {
        return this.f17955g.d();
    }

    @Override // v7.r, java.io.Flushable
    public void flush() throws IOException {
        this.f17955g.flush();
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.f17955g.toString() + ")";
    }
}
