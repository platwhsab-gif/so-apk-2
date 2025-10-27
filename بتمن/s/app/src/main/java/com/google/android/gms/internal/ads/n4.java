package com.google.android.gms.internal.ads;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
final class n4 extends FilterInputStream {

    /* renamed from: g, reason: collision with root package name */
    private final long f6931g;

    /* renamed from: h, reason: collision with root package name */
    private long f6932h;

    n4(InputStream inputStream, long j8) {
        super(inputStream);
        this.f6931g = j8;
    }

    final long a() {
        return this.f6931g - this.f6932h;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        int i8 = super.read();
        if (i8 != -1) {
            this.f6932h++;
        }
        return i8;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i8, int i9) throws IOException {
        int i10 = super.read(bArr, i8, i9);
        if (i10 != -1) {
            this.f6932h += i10;
        }
        return i10;
    }
}
