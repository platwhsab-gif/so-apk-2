package m1;

import java.nio.ByteBuffer;

/* loaded from: classes.dex */
final class h extends y0.g {

    /* renamed from: o, reason: collision with root package name */
    private long f14529o;

    /* renamed from: p, reason: collision with root package name */
    private int f14530p;

    /* renamed from: q, reason: collision with root package name */
    private int f14531q;

    public h() {
        super(2);
        this.f14531q = 32;
    }

    private boolean B(y0.g gVar) {
        ByteBuffer byteBuffer;
        if (!F()) {
            return true;
        }
        if (this.f14530p >= this.f14531q || gVar.p() != p()) {
            return false;
        }
        ByteBuffer byteBuffer2 = gVar.f18988i;
        return byteBuffer2 == null || (byteBuffer = this.f18988i) == null || byteBuffer.position() + byteBuffer2.remaining() <= 3072000;
    }

    public boolean A(y0.g gVar) {
        p2.a.a(!gVar.x());
        p2.a.a(!gVar.o());
        p2.a.a(!gVar.q());
        if (!B(gVar)) {
            return false;
        }
        int i8 = this.f14530p;
        this.f14530p = i8 + 1;
        if (i8 == 0) {
            this.f18990k = gVar.f18990k;
            if (gVar.s()) {
                t(1);
            }
        }
        if (gVar.p()) {
            t(Integer.MIN_VALUE);
        }
        ByteBuffer byteBuffer = gVar.f18988i;
        if (byteBuffer != null) {
            v(byteBuffer.remaining());
            this.f18988i.put(byteBuffer);
        }
        this.f14529o = gVar.f18990k;
        return true;
    }

    public long C() {
        return this.f18990k;
    }

    public long D() {
        return this.f14529o;
    }

    public int E() {
        return this.f14530p;
    }

    public boolean F() {
        return this.f14530p > 0;
    }

    public void G(int i8) {
        p2.a.a(i8 > 0);
        this.f14531q = i8;
    }

    @Override // y0.g, y0.a
    public void k() {
        super.k();
        this.f14530p = 0;
    }
}
