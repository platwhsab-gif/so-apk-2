package com.bumptech.glide.util;

import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

@Deprecated
/* loaded from: classes.dex */
public class ExceptionCatchingInputStream extends InputStream {

    /* renamed from: i, reason: collision with root package name */
    private static final Queue<ExceptionCatchingInputStream> f4254i = Util.f(0);

    /* renamed from: g, reason: collision with root package name */
    private InputStream f4255g;

    /* renamed from: h, reason: collision with root package name */
    private IOException f4256h;

    ExceptionCatchingInputStream() {
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.f4255g.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f4255g.close();
    }

    @Override // java.io.InputStream
    public void mark(int i8) {
        this.f4255g.mark(i8);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f4255g.markSupported();
    }

    @Override // java.io.InputStream
    public int read() {
        try {
            return this.f4255g.read();
        } catch (IOException e8) {
            this.f4256h = e8;
            return -1;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        try {
            return this.f4255g.read(bArr);
        } catch (IOException e8) {
            this.f4256h = e8;
            return -1;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i8, int i9) {
        try {
            return this.f4255g.read(bArr, i8, i9);
        } catch (IOException e8) {
            this.f4256h = e8;
            return -1;
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        this.f4255g.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j8) {
        try {
            return this.f4255g.skip(j8);
        } catch (IOException e8) {
            this.f4256h = e8;
            return 0L;
        }
    }
}
