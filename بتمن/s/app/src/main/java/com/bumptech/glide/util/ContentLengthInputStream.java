package com.bumptech.glide.util;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class ContentLengthInputStream extends FilterInputStream {

    /* renamed from: g, reason: collision with root package name */
    private final long f4252g;

    /* renamed from: h, reason: collision with root package name */
    private int f4253h;

    private ContentLengthInputStream(InputStream inputStream, long j8) {
        super(inputStream);
        this.f4252g = j8;
    }

    private int a(int i8) throws IOException {
        if (i8 >= 0) {
            this.f4253h += i8;
        } else if (this.f4252g - this.f4253h > 0) {
            throw new IOException("Failed to read all expected data, expected: " + this.f4252g + ", but read: " + this.f4253h);
        }
        return i8;
    }

    public static InputStream b(InputStream inputStream, long j8) {
        return new ContentLengthInputStream(inputStream, j8);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() throws IOException {
        return (int) Math.max(this.f4252g - this.f4253h, ((FilterInputStream) this).in.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() throws IOException {
        int i8;
        i8 = super.read();
        a(i8 >= 0 ? 1 : -1);
        return i8;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i8, int i9) throws IOException {
        return a(super.read(bArr, i8, i9));
    }
}
