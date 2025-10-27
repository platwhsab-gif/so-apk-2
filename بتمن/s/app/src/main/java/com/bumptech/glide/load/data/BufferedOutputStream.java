package com.bumptech.glide.load.data;

import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes.dex */
public final class BufferedOutputStream extends OutputStream {

    /* renamed from: g, reason: collision with root package name */
    private final OutputStream f3388g;

    /* renamed from: h, reason: collision with root package name */
    private byte[] f3389h;

    /* renamed from: i, reason: collision with root package name */
    private ArrayPool f3390i;

    /* renamed from: j, reason: collision with root package name */
    private int f3391j;

    public BufferedOutputStream(OutputStream outputStream, ArrayPool arrayPool) {
        this(outputStream, arrayPool, 65536);
    }

    BufferedOutputStream(OutputStream outputStream, ArrayPool arrayPool, int i8) {
        this.f3388g = outputStream;
        this.f3390i = arrayPool;
        this.f3389h = (byte[]) arrayPool.e(i8, byte[].class);
    }

    private void a() throws IOException {
        int i8 = this.f3391j;
        if (i8 > 0) {
            this.f3388g.write(this.f3389h, 0, i8);
            this.f3391j = 0;
        }
    }

    private void b() throws IOException {
        if (this.f3391j == this.f3389h.length) {
            a();
        }
    }

    private void e() {
        byte[] bArr = this.f3389h;
        if (bArr != null) {
            this.f3390i.d(bArr);
            this.f3389h = null;
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            flush();
            this.f3388g.close();
            e();
        } catch (Throwable th) {
            this.f3388g.close();
            throw th;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        a();
        this.f3388g.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i8) throws IOException {
        byte[] bArr = this.f3389h;
        int i9 = this.f3391j;
        this.f3391j = i9 + 1;
        bArr[i9] = (byte) i8;
        b();
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i8, int i9) throws IOException {
        int i10 = 0;
        do {
            int i11 = i9 - i10;
            int i12 = i8 + i10;
            int i13 = this.f3391j;
            if (i13 == 0 && i11 >= this.f3389h.length) {
                this.f3388g.write(bArr, i12, i11);
                return;
            }
            int iMin = Math.min(i11, this.f3389h.length - i13);
            System.arraycopy(bArr, i12, this.f3389h, this.f3391j, iMin);
            this.f3391j += iMin;
            i10 += iMin;
            b();
        } while (i10 < i9);
    }
}
