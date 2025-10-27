package g1;

import a1.m;
import java.io.IOException;
import p2.a0;

/* loaded from: classes.dex */
final class f {

    /* renamed from: a, reason: collision with root package name */
    private final a0 f11782a = new a0(8);

    /* renamed from: b, reason: collision with root package name */
    private int f11783b;

    private long a(m mVar) throws IOException {
        int i8 = 0;
        mVar.n(this.f11782a.d(), 0, 1);
        int i9 = this.f11782a.d()[0] & 255;
        if (i9 == 0) {
            return Long.MIN_VALUE;
        }
        int i10 = 128;
        int i11 = 0;
        while ((i9 & i10) == 0) {
            i10 >>= 1;
            i11++;
        }
        int i12 = i9 & (i10 ^ (-1));
        mVar.n(this.f11782a.d(), 1, i11);
        while (i8 < i11) {
            i8++;
            i12 = (this.f11782a.d()[i8] & 255) + (i12 << 8);
        }
        this.f11783b += i11 + 1;
        return i12;
    }

    public boolean b(m mVar) throws IOException {
        long jA = mVar.a();
        long j8 = 1024;
        if (jA != -1 && jA <= 1024) {
            j8 = jA;
        }
        int i8 = (int) j8;
        mVar.n(this.f11782a.d(), 0, 4);
        long jE = this.f11782a.E();
        this.f11783b = 4;
        while (jE != 440786851) {
            int i9 = this.f11783b + 1;
            this.f11783b = i9;
            if (i9 == i8) {
                return false;
            }
            mVar.n(this.f11782a.d(), 0, 1);
            jE = ((jE << 8) & (-256)) | (this.f11782a.d()[0] & 255);
        }
        long jA2 = a(mVar);
        long j9 = this.f11783b;
        if (jA2 == Long.MIN_VALUE) {
            return false;
        }
        if (jA != -1 && j9 + jA2 >= jA) {
            return false;
        }
        while (true) {
            int i10 = this.f11783b;
            long j10 = j9 + jA2;
            if (i10 >= j10) {
                return ((long) i10) == j10;
            }
            if (a(mVar) == Long.MIN_VALUE) {
                return false;
            }
            long jA3 = a(mVar);
            if (jA3 < 0 || jA3 > 2147483647L) {
                break;
            }
            if (jA3 != 0) {
                int i11 = (int) jA3;
                mVar.f(i11);
                this.f11783b += i11;
            }
        }
        return false;
    }
}
