package v7;

import java.io.Closeable;
import java.io.IOException;

/* loaded from: classes.dex */
public interface s extends Closeable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close() throws IOException;

    t d();

    long p(c cVar, long j8) throws IOException;
}
