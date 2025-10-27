package a1;

import java.io.IOException;

/* loaded from: classes.dex */
public interface m extends o2.i {
    long a();

    boolean b(byte[] bArr, int i8, int i9, boolean z8) throws IOException;

    boolean d(byte[] bArr, int i8, int i9, boolean z8) throws IOException;

    long e();

    void f(int i8) throws IOException;

    int g(int i8) throws IOException;

    long getPosition();

    int h(byte[] bArr, int i8, int i9) throws IOException;

    void k();

    void l(int i8) throws IOException;

    boolean m(int i8, boolean z8) throws IOException;

    void n(byte[] bArr, int i8, int i9) throws IOException;

    @Override // o2.i
    int read(byte[] bArr, int i8, int i9) throws IOException;

    void readFully(byte[] bArr, int i8, int i9) throws IOException;
}
