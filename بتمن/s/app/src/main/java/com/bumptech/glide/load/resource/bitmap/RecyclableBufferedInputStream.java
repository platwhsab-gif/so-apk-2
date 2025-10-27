package com.bumptech.glide.load.resource.bitmap;

import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public class RecyclableBufferedInputStream extends FilterInputStream {

    /* renamed from: g, reason: collision with root package name */
    private volatile byte[] f3942g;

    /* renamed from: h, reason: collision with root package name */
    private int f3943h;

    /* renamed from: i, reason: collision with root package name */
    private int f3944i;

    /* renamed from: j, reason: collision with root package name */
    private int f3945j;

    /* renamed from: k, reason: collision with root package name */
    private int f3946k;

    /* renamed from: l, reason: collision with root package name */
    private final ArrayPool f3947l;

    static class a extends IOException {
        a(String str) {
            super(str);
        }
    }

    public RecyclableBufferedInputStream(InputStream inputStream, ArrayPool arrayPool) {
        this(inputStream, arrayPool, 65536);
    }

    RecyclableBufferedInputStream(InputStream inputStream, ArrayPool arrayPool, int i8) {
        super(inputStream);
        this.f3945j = -1;
        this.f3947l = arrayPool;
        this.f3942g = (byte[]) arrayPool.e(i8, byte[].class);
    }

    private int a(InputStream inputStream, byte[] bArr) throws IOException {
        int i8 = this.f3945j;
        if (i8 != -1) {
            int i9 = this.f3946k - i8;
            int i10 = this.f3944i;
            if (i9 < i10) {
                if (i8 == 0 && i10 > bArr.length && this.f3943h == bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i10) {
                        i10 = length;
                    }
                    byte[] bArr2 = (byte[]) this.f3947l.e(i10, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f3942g = bArr2;
                    this.f3947l.d(bArr);
                    bArr = bArr2;
                } else if (i8 > 0) {
                    System.arraycopy(bArr, i8, bArr, 0, bArr.length - i8);
                }
                int i11 = this.f3946k - this.f3945j;
                this.f3946k = i11;
                this.f3945j = 0;
                this.f3943h = 0;
                int i12 = inputStream.read(bArr, i11, bArr.length - i11);
                int i13 = this.f3946k;
                if (i12 > 0) {
                    i13 += i12;
                }
                this.f3943h = i13;
                return i12;
            }
        }
        int i14 = inputStream.read(bArr);
        if (i14 > 0) {
            this.f3945j = -1;
            this.f3946k = 0;
            this.f3943h = i14;
        }
        return i14;
    }

    private static IOException f() throws IOException {
        throw new IOException("BufferedInputStream is closed");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() throws IOException {
        InputStream inputStream;
        inputStream = ((FilterInputStream) this).in;
        if (this.f3942g == null || inputStream == null) {
            throw f();
        }
        return (this.f3943h - this.f3946k) + inputStream.available();
    }

    public synchronized void b() {
        this.f3944i = this.f3942g.length;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f3942g != null) {
            this.f3947l.d(this.f3942g);
            this.f3942g = null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        ((FilterInputStream) this).in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    public synchronized void e() {
        if (this.f3942g != null) {
            this.f3947l.d(this.f3942g);
            this.f3942g = null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i8) {
        this.f3944i = Math.max(this.f3944i, i8);
        this.f3945j = this.f3946k;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() throws IOException {
        byte[] bArr = this.f3942g;
        InputStream inputStream = ((FilterInputStream) this).in;
        if (bArr == null || inputStream == null) {
            throw f();
        }
        if (this.f3946k >= this.f3943h && a(inputStream, bArr) == -1) {
            return -1;
        }
        if (bArr != this.f3942g && (bArr = this.f3942g) == null) {
            throw f();
        }
        int i8 = this.f3943h;
        int i9 = this.f3946k;
        if (i8 - i9 <= 0) {
            return -1;
        }
        this.f3946k = i9 + 1;
        return bArr[i9] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i8, int i9) throws IOException {
        int i10;
        int i11;
        byte[] bArr2 = this.f3942g;
        if (bArr2 == null) {
            throw f();
        }
        if (i9 == 0) {
            return 0;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream == null) {
            throw f();
        }
        int i12 = this.f3946k;
        int i13 = this.f3943h;
        if (i12 < i13) {
            int i14 = i13 - i12 >= i9 ? i9 : i13 - i12;
            System.arraycopy(bArr2, i12, bArr, i8, i14);
            this.f3946k += i14;
            if (i14 == i9 || inputStream.available() == 0) {
                return i14;
            }
            i8 += i14;
            i10 = i9 - i14;
        } else {
            i10 = i9;
        }
        while (true) {
            if (this.f3945j == -1 && i10 >= bArr2.length) {
                i11 = inputStream.read(bArr, i8, i10);
                if (i11 == -1) {
                    return i10 != i9 ? i9 - i10 : -1;
                }
            } else {
                if (a(inputStream, bArr2) == -1) {
                    return i10 != i9 ? i9 - i10 : -1;
                }
                if (bArr2 != this.f3942g && (bArr2 = this.f3942g) == null) {
                    throw f();
                }
                int i15 = this.f3943h;
                int i16 = this.f3946k;
                i11 = i15 - i16 >= i10 ? i10 : i15 - i16;
                System.arraycopy(bArr2, i16, bArr, i8, i11);
                this.f3946k += i11;
            }
            i10 -= i11;
            if (i10 == 0) {
                return i9;
            }
            if (inputStream.available() == 0) {
                return i9 - i10;
            }
            i8 += i11;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        if (this.f3942g == null) {
            throw new IOException("Stream is closed");
        }
        int i8 = this.f3945j;
        if (-1 == i8) {
            throw new a("Mark has been invalidated, pos: " + this.f3946k + " markLimit: " + this.f3944i);
        }
        this.f3946k = i8;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j8) throws IOException {
        if (j8 < 1) {
            return 0L;
        }
        byte[] bArr = this.f3942g;
        if (bArr == null) {
            throw f();
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream == null) {
            throw f();
        }
        int i8 = this.f3943h;
        int i9 = this.f3946k;
        if (i8 - i9 >= j8) {
            this.f3946k = (int) (i9 + j8);
            return j8;
        }
        long j9 = i8 - i9;
        this.f3946k = i8;
        if (this.f3945j == -1 || j8 > this.f3944i) {
            long jSkip = inputStream.skip(j8 - j9);
            if (jSkip > 0) {
                this.f3945j = -1;
            }
            return j9 + jSkip;
        }
        if (a(inputStream, bArr) == -1) {
            return j9;
        }
        int i10 = this.f3943h;
        int i11 = this.f3946k;
        if (i10 - i11 >= j8 - j9) {
            this.f3946k = (int) ((i11 + j8) - j9);
            return j8;
        }
        long j10 = (j9 + i10) - i11;
        this.f3946k = i10;
        return j10;
    }
}
