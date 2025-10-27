package g1;

import a1.m;
import java.io.IOException;

/* loaded from: classes.dex */
final class g {

    /* renamed from: d, reason: collision with root package name */
    private static final long[] f11784d = {128, 64, 32, 16, 8, 4, 2, 1};

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f11785a = new byte[8];

    /* renamed from: b, reason: collision with root package name */
    private int f11786b;

    /* renamed from: c, reason: collision with root package name */
    private int f11787c;

    public static long a(byte[] bArr, int i8, boolean z8) {
        long j8 = bArr[0] & 255;
        if (z8) {
            j8 &= f11784d[i8 - 1] ^ (-1);
        }
        for (int i9 = 1; i9 < i8; i9++) {
            j8 = (j8 << 8) | (bArr[i9] & 255);
        }
        return j8;
    }

    public static int c(int i8) {
        long j8;
        int i9 = 0;
        do {
            long[] jArr = f11784d;
            if (i9 >= jArr.length) {
                return -1;
            }
            j8 = jArr[i9] & i8;
            i9++;
        } while (j8 == 0);
        return i9;
    }

    public int b() {
        return this.f11787c;
    }

    public long d(m mVar, boolean z8, boolean z9, int i8) throws IOException {
        if (this.f11786b == 0) {
            if (!mVar.b(this.f11785a, 0, 1, z8)) {
                return -1L;
            }
            int iC = c(this.f11785a[0] & 255);
            this.f11787c = iC;
            if (iC == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.f11786b = 1;
        }
        int i9 = this.f11787c;
        if (i9 > i8) {
            this.f11786b = 0;
            return -2L;
        }
        if (i9 != 1) {
            mVar.readFully(this.f11785a, 1, i9 - 1);
        }
        this.f11786b = 0;
        return a(this.f11785a, this.f11787c, z9);
    }

    public void e() {
        this.f11786b = 0;
        this.f11787c = 0;
    }
}
