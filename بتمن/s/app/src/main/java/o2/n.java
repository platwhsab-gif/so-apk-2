package o2;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class n extends InputStream {

    /* renamed from: g, reason: collision with root package name */
    private final l f15227g;

    /* renamed from: h, reason: collision with root package name */
    private final p f15228h;

    /* renamed from: l, reason: collision with root package name */
    private long f15232l;

    /* renamed from: j, reason: collision with root package name */
    private boolean f15230j = false;

    /* renamed from: k, reason: collision with root package name */
    private boolean f15231k = false;

    /* renamed from: i, reason: collision with root package name */
    private final byte[] f15229i = new byte[1];

    public n(l lVar, p pVar) {
        this.f15227g = lVar;
        this.f15228h = pVar;
    }

    private void a() throws IOException {
        if (this.f15230j) {
            return;
        }
        this.f15227g.j(this.f15228h);
        this.f15230j = true;
    }

    public void b() throws IOException {
        a();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f15231k) {
            return;
        }
        this.f15227g.close();
        this.f15231k = true;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (read(this.f15229i) == -1) {
            return -1;
        }
        return this.f15229i[0] & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i8, int i9) throws IOException {
        p2.a.f(!this.f15231k);
        a();
        int i10 = this.f15227g.read(bArr, i8, i9);
        if (i10 == -1) {
            return -1;
        }
        this.f15232l += i10;
        return i10;
    }
}
