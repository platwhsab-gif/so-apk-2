package m1;

import java.nio.ByteBuffer;
import v0.r1;
import x0.e0;

/* loaded from: classes.dex */
final class i {

    /* renamed from: a, reason: collision with root package name */
    private long f14532a;

    /* renamed from: b, reason: collision with root package name */
    private long f14533b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f14534c;

    i() {
    }

    private long a(long j8) {
        return this.f14532a + Math.max(0L, ((this.f14533b - 529) * 1000000) / j8);
    }

    public long b(r1 r1Var) {
        return a(r1Var.F);
    }

    public void c() {
        this.f14532a = 0L;
        this.f14533b = 0L;
        this.f14534c = false;
    }

    public long d(r1 r1Var, y0.g gVar) {
        if (this.f14533b == 0) {
            this.f14532a = gVar.f18990k;
        }
        if (this.f14534c) {
            return gVar.f18990k;
        }
        ByteBuffer byteBuffer = (ByteBuffer) p2.a.e(gVar.f18988i);
        int i8 = 0;
        for (int i9 = 0; i9 < 4; i9++) {
            i8 = (i8 << 8) | (byteBuffer.get(i9) & 255);
        }
        int iM = e0.m(i8);
        if (iM != -1) {
            long jA = a(r1Var.F);
            this.f14533b += iM;
            return jA;
        }
        this.f14534c = true;
        this.f14533b = 0L;
        this.f14532a = gVar.f18990k;
        p2.r.i("C2Mp3TimestampTracker", "MPEG audio header is invalid.");
        return gVar.f18990k;
    }
}
