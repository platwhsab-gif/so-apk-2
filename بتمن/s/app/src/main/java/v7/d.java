package v7;

import java.io.IOException;
import java.nio.channels.WritableByteChannel;

/* loaded from: classes.dex */
public interface d extends r, WritableByteChannel {
    d H(byte[] bArr) throws IOException;

    d J(f fVar) throws IOException;

    d Q(long j8) throws IOException;

    c c();

    @Override // v7.r, java.io.Flushable
    void flush() throws IOException;

    d i(int i8) throws IOException;

    d j(int i8) throws IOException;

    d n(int i8) throws IOException;

    d q() throws IOException;

    d v(String str) throws IOException;

    d x(byte[] bArr, int i8, int i9) throws IOException;

    d z(long j8) throws IOException;
}
