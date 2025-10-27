package v7;

import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public interface e extends s, ReadableByteChannel {
    boolean A(long j8) throws IOException;

    String D() throws IOException;

    int E() throws IOException;

    byte[] G(long j8) throws IOException;

    short I() throws IOException;

    long O(r rVar) throws IOException;

    void P(long j8) throws IOException;

    long R(byte b8) throws IOException;

    long S() throws IOException;

    InputStream T();

    c c();

    f g(long j8) throws IOException;

    boolean k(long j8, f fVar) throws IOException;

    boolean m() throws IOException;

    byte readByte() throws IOException;

    void readFully(byte[] bArr) throws IOException;

    int readInt() throws IOException;

    short readShort() throws IOException;

    String s(long j8) throws IOException;

    void skip(long j8) throws IOException;

    String w(Charset charset) throws IOException;
}
