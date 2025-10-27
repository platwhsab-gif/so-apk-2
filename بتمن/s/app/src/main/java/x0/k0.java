package x0;

import java.nio.ByteBuffer;
import p2.m0;
import x0.g;

/* loaded from: classes.dex */
final class k0 extends x {

    /* renamed from: i, reason: collision with root package name */
    private int f18539i;

    /* renamed from: j, reason: collision with root package name */
    private int f18540j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f18541k;

    /* renamed from: l, reason: collision with root package name */
    private int f18542l;

    /* renamed from: m, reason: collision with root package name */
    private byte[] f18543m = m0.f15864f;

    /* renamed from: n, reason: collision with root package name */
    private int f18544n;

    /* renamed from: o, reason: collision with root package name */
    private long f18545o;

    @Override // x0.x, x0.g
    public ByteBuffer a() {
        int i8;
        if (super.d() && (i8 = this.f18544n) > 0) {
            m(i8).put(this.f18543m, 0, this.f18544n).flip();
            this.f18544n = 0;
        }
        return super.a();
    }

    @Override // x0.x, x0.g
    public boolean d() {
        return super.d() && this.f18544n == 0;
    }

    @Override // x0.g
    public void e(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i8 = iLimit - iPosition;
        if (i8 == 0) {
            return;
        }
        int iMin = Math.min(i8, this.f18542l);
        this.f18545o += iMin / this.f18613b.f18481d;
        this.f18542l -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.f18542l > 0) {
            return;
        }
        int i9 = i8 - iMin;
        int length = (this.f18544n + i9) - this.f18543m.length;
        ByteBuffer byteBufferM = m(length);
        int iQ = m0.q(length, 0, this.f18544n);
        byteBufferM.put(this.f18543m, 0, iQ);
        int iQ2 = m0.q(length - iQ, 0, i9);
        byteBuffer.limit(byteBuffer.position() + iQ2);
        byteBufferM.put(byteBuffer);
        byteBuffer.limit(iLimit);
        int i10 = i9 - iQ2;
        int i11 = this.f18544n - iQ;
        this.f18544n = i11;
        byte[] bArr = this.f18543m;
        System.arraycopy(bArr, iQ, bArr, 0, i11);
        byteBuffer.get(this.f18543m, this.f18544n, i10);
        this.f18544n += i10;
        byteBufferM.flip();
    }

    @Override // x0.x
    public g.a i(g.a aVar) throws g.b {
        if (aVar.f18480c != 2) {
            throw new g.b(aVar);
        }
        this.f18541k = true;
        return (this.f18539i == 0 && this.f18540j == 0) ? g.a.f18477e : aVar;
    }

    @Override // x0.x
    protected void j() {
        if (this.f18541k) {
            this.f18541k = false;
            int i8 = this.f18540j;
            int i9 = this.f18613b.f18481d;
            this.f18543m = new byte[i8 * i9];
            this.f18542l = this.f18539i * i9;
        }
        this.f18544n = 0;
    }

    @Override // x0.x
    protected void k() {
        if (this.f18541k) {
            if (this.f18544n > 0) {
                this.f18545o += r0 / this.f18613b.f18481d;
            }
            this.f18544n = 0;
        }
    }

    @Override // x0.x
    protected void l() {
        this.f18543m = m0.f15864f;
    }

    public long n() {
        return this.f18545o;
    }

    public void o() {
        this.f18545o = 0L;
    }

    public void p(int i8, int i9) {
        this.f18539i = i8;
        this.f18540j = i9;
    }
}
