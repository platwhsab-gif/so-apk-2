package x0;

import java.nio.ByteBuffer;
import p2.m0;
import x0.g;

/* loaded from: classes.dex */
public final class h0 extends x {

    /* renamed from: i, reason: collision with root package name */
    private final long f18482i;

    /* renamed from: j, reason: collision with root package name */
    private final long f18483j;

    /* renamed from: k, reason: collision with root package name */
    private final short f18484k;

    /* renamed from: l, reason: collision with root package name */
    private int f18485l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f18486m;

    /* renamed from: n, reason: collision with root package name */
    private byte[] f18487n;

    /* renamed from: o, reason: collision with root package name */
    private byte[] f18488o;

    /* renamed from: p, reason: collision with root package name */
    private int f18489p;

    /* renamed from: q, reason: collision with root package name */
    private int f18490q;

    /* renamed from: r, reason: collision with root package name */
    private int f18491r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f18492s;

    /* renamed from: t, reason: collision with root package name */
    private long f18493t;

    public h0() {
        this(150000L, 20000L, (short) 1024);
    }

    public h0(long j8, long j9, short s8) {
        p2.a.a(j9 <= j8);
        this.f18482i = j8;
        this.f18483j = j9;
        this.f18484k = s8;
        byte[] bArr = m0.f15864f;
        this.f18487n = bArr;
        this.f18488o = bArr;
    }

    private int n(long j8) {
        return (int) ((j8 * this.f18613b.f18478a) / 1000000);
    }

    private int o(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        do {
            iLimit -= 2;
            if (iLimit < byteBuffer.position()) {
                return byteBuffer.position();
            }
        } while (Math.abs((int) byteBuffer.getShort(iLimit)) <= this.f18484k);
        int i8 = this.f18485l;
        return ((iLimit / i8) * i8) + i8;
    }

    private int p(ByteBuffer byteBuffer) {
        for (int iPosition = byteBuffer.position(); iPosition < byteBuffer.limit(); iPosition += 2) {
            if (Math.abs((int) byteBuffer.getShort(iPosition)) > this.f18484k) {
                int i8 = this.f18485l;
                return i8 * (iPosition / i8);
            }
        }
        return byteBuffer.limit();
    }

    private void r(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        m(iRemaining).put(byteBuffer).flip();
        if (iRemaining > 0) {
            this.f18492s = true;
        }
    }

    private void s(byte[] bArr, int i8) {
        m(i8).put(bArr, 0, i8).flip();
        if (i8 > 0) {
            this.f18492s = true;
        }
    }

    private void t(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        int iP = p(byteBuffer);
        int iPosition = iP - byteBuffer.position();
        byte[] bArr = this.f18487n;
        int length = bArr.length;
        int i8 = this.f18490q;
        int i9 = length - i8;
        if (iP < iLimit && iPosition < i9) {
            s(bArr, i8);
            this.f18490q = 0;
            this.f18489p = 0;
            return;
        }
        int iMin = Math.min(iPosition, i9);
        byteBuffer.limit(byteBuffer.position() + iMin);
        byteBuffer.get(this.f18487n, this.f18490q, iMin);
        int i10 = this.f18490q + iMin;
        this.f18490q = i10;
        byte[] bArr2 = this.f18487n;
        if (i10 == bArr2.length) {
            if (this.f18492s) {
                s(bArr2, this.f18491r);
                this.f18493t += (this.f18490q - (this.f18491r * 2)) / this.f18485l;
            } else {
                this.f18493t += (i10 - this.f18491r) / this.f18485l;
            }
            x(byteBuffer, this.f18487n, this.f18490q);
            this.f18490q = 0;
            this.f18489p = 2;
        }
        byteBuffer.limit(iLimit);
    }

    private void u(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        byteBuffer.limit(Math.min(iLimit, byteBuffer.position() + this.f18487n.length));
        int iO = o(byteBuffer);
        if (iO == byteBuffer.position()) {
            this.f18489p = 1;
        } else {
            byteBuffer.limit(iO);
            r(byteBuffer);
        }
        byteBuffer.limit(iLimit);
    }

    private void v(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        int iP = p(byteBuffer);
        byteBuffer.limit(iP);
        this.f18493t += byteBuffer.remaining() / this.f18485l;
        x(byteBuffer, this.f18488o, this.f18491r);
        if (iP < iLimit) {
            s(this.f18488o, this.f18491r);
            this.f18489p = 0;
            byteBuffer.limit(iLimit);
        }
    }

    private void x(ByteBuffer byteBuffer, byte[] bArr, int i8) {
        int iMin = Math.min(byteBuffer.remaining(), this.f18491r);
        int i9 = this.f18491r - iMin;
        System.arraycopy(bArr, i8 - i9, this.f18488o, 0, i9);
        byteBuffer.position(byteBuffer.limit() - iMin);
        byteBuffer.get(this.f18488o, i9, iMin);
    }

    @Override // x0.x, x0.g
    public boolean b() {
        return this.f18486m;
    }

    @Override // x0.g
    public void e(ByteBuffer byteBuffer) {
        while (byteBuffer.hasRemaining() && !h()) {
            int i8 = this.f18489p;
            if (i8 == 0) {
                u(byteBuffer);
            } else if (i8 == 1) {
                t(byteBuffer);
            } else {
                if (i8 != 2) {
                    throw new IllegalStateException();
                }
                v(byteBuffer);
            }
        }
    }

    @Override // x0.x
    public g.a i(g.a aVar) throws g.b {
        if (aVar.f18480c == 2) {
            return this.f18486m ? aVar : g.a.f18477e;
        }
        throw new g.b(aVar);
    }

    @Override // x0.x
    protected void j() {
        if (this.f18486m) {
            this.f18485l = this.f18613b.f18481d;
            int iN = n(this.f18482i) * this.f18485l;
            if (this.f18487n.length != iN) {
                this.f18487n = new byte[iN];
            }
            int iN2 = n(this.f18483j) * this.f18485l;
            this.f18491r = iN2;
            if (this.f18488o.length != iN2) {
                this.f18488o = new byte[iN2];
            }
        }
        this.f18489p = 0;
        this.f18493t = 0L;
        this.f18490q = 0;
        this.f18492s = false;
    }

    @Override // x0.x
    protected void k() {
        int i8 = this.f18490q;
        if (i8 > 0) {
            s(this.f18487n, i8);
        }
        if (this.f18492s) {
            return;
        }
        this.f18493t += this.f18491r / this.f18485l;
    }

    @Override // x0.x
    protected void l() {
        this.f18486m = false;
        this.f18491r = 0;
        byte[] bArr = m0.f15864f;
        this.f18487n = bArr;
        this.f18488o = bArr;
    }

    public long q() {
        return this.f18493t;
    }

    public void w(boolean z8) {
        this.f18486m = z8;
    }
}
