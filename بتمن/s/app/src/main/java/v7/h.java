package v7;

import java.io.IOException;

/* loaded from: classes.dex */
public abstract class h implements s {

    /* renamed from: g, reason: collision with root package name */
    private final s f17956g;

    public h(s sVar) {
        if (sVar == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.f17956g = sVar;
    }

    public final s a() {
        return this.f17956g;
    }

    @Override // v7.s, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f17956g.close();
    }

    @Override // v7.s
    public t d() {
        return this.f17956g.d();
    }

    @Override // v7.s
    public long p(c cVar, long j8) throws IOException {
        return this.f17956g.p(cVar, j8);
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.f17956g.toString() + ")";
    }
}
