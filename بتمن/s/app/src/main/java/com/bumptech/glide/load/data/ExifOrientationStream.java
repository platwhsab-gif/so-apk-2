package com.bumptech.glide.load.data;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class ExifOrientationStream extends FilterInputStream {

    /* renamed from: i, reason: collision with root package name */
    private static final byte[] f3395i;

    /* renamed from: j, reason: collision with root package name */
    private static final int f3396j;

    /* renamed from: k, reason: collision with root package name */
    private static final int f3397k;

    /* renamed from: g, reason: collision with root package name */
    private final byte f3398g;

    /* renamed from: h, reason: collision with root package name */
    private int f3399h;

    static {
        byte[] bArr = {-1, -31, 0, 28, 69, 120, 105, 102, 0, 0, 77, 77, 0, 0, 0, 0, 0, 8, 0, 1, 1, 18, 0, 2, 0, 0, 0, 1, 0};
        f3395i = bArr;
        int length = bArr.length;
        f3396j = length;
        f3397k = length + 2;
    }

    public ExifOrientationStream(InputStream inputStream, int i8) {
        super(inputStream);
        if (i8 >= -1 && i8 <= 8) {
            this.f3398g = (byte) i8;
            return;
        }
        throw new IllegalArgumentException("Cannot add invalid orientation: " + i8);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int i8) {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i8;
        int i9 = this.f3399h;
        int i10 = (i9 < 2 || i9 > (i8 = f3397k)) ? super.read() : i9 == i8 ? this.f3398g : f3395i[i9 - 2] & 255;
        if (i10 != -1) {
            this.f3399h++;
        }
        return i10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i8, int i9) throws IOException {
        int i10;
        int i11 = this.f3399h;
        int i12 = f3397k;
        if (i11 > i12) {
            i10 = super.read(bArr, i8, i9);
        } else if (i11 == i12) {
            bArr[i8] = this.f3398g;
            i10 = 1;
        } else if (i11 < 2) {
            i10 = super.read(bArr, i8, 2 - i11);
        } else {
            int iMin = Math.min(i12 - i11, i9);
            System.arraycopy(f3395i, this.f3399h - 2, bArr, i8, iMin);
            i10 = iMin;
        }
        if (i10 > 0) {
            this.f3399h += i10;
        }
        return i10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j8) throws IOException {
        long jSkip = super.skip(j8);
        if (jSkip > 0) {
            this.f3399h = (int) (this.f3399h + jSkip);
        }
        return jSkip;
    }
}
