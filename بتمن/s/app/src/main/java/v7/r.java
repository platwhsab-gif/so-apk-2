package v7;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;

/* loaded from: classes.dex */
public interface r extends Closeable, Flushable {
    void B(c cVar, long j8) throws IOException;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close() throws IOException;

    t d();

    void flush() throws IOException;
}
