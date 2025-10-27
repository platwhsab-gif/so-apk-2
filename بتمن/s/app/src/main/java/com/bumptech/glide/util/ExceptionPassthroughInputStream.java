package com.bumptech.glide.util;

import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

/* loaded from: classes.dex */
public final class ExceptionPassthroughInputStream extends InputStream {

    /* renamed from: i, reason: collision with root package name */
    private static final Queue<ExceptionPassthroughInputStream> f4257i = Util.f(0);

    /* renamed from: g, reason: collision with root package name */
    private InputStream f4258g;

    /* renamed from: h, reason: collision with root package name */
    private IOException f4259h;

    ExceptionPassthroughInputStream() {
    }

    public static ExceptionPassthroughInputStream b(InputStream inputStream) {
        ExceptionPassthroughInputStream exceptionPassthroughInputStreamPoll;
        Queue<ExceptionPassthroughInputStream> queue = f4257i;
        synchronized (queue) {
            exceptionPassthroughInputStreamPoll = queue.poll();
        }
        if (exceptionPassthroughInputStreamPoll == null) {
            exceptionPassthroughInputStreamPoll = new ExceptionPassthroughInputStream();
        }
        exceptionPassthroughInputStreamPoll.f(inputStream);
        return exceptionPassthroughInputStreamPoll;
    }

    public IOException a() {
        return this.f4259h;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.f4258g.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f4258g.close();
    }

    public void e() {
        this.f4259h = null;
        this.f4258g = null;
        Queue<ExceptionPassthroughInputStream> queue = f4257i;
        synchronized (queue) {
            queue.offer(this);
        }
    }

    void f(InputStream inputStream) {
        this.f4258g = inputStream;
    }

    @Override // java.io.InputStream
    public void mark(int i8) {
        this.f4258g.mark(i8);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f4258g.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        try {
            return this.f4258g.read();
        } catch (IOException e8) {
            this.f4259h = e8;
            throw e8;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        try {
            return this.f4258g.read(bArr);
        } catch (IOException e8) {
            this.f4259h = e8;
            throw e8;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i8, int i9) throws IOException {
        try {
            return this.f4258g.read(bArr, i8, i9);
        } catch (IOException e8) {
            this.f4259h = e8;
            throw e8;
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        this.f4258g.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j8) throws IOException {
        try {
            return this.f4258g.skip(j8);
        } catch (IOException e8) {
            this.f4259h = e8;
            throw e8;
        }
    }
}
