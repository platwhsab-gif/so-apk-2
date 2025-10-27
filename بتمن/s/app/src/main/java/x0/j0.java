package x0;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import p2.m0;
import x0.g;

/* loaded from: classes.dex */
public final class j0 implements g {

    /* renamed from: b, reason: collision with root package name */
    private int f18522b;

    /* renamed from: c, reason: collision with root package name */
    private float f18523c = 1.0f;

    /* renamed from: d, reason: collision with root package name */
    private float f18524d = 1.0f;

    /* renamed from: e, reason: collision with root package name */
    private g.a f18525e;

    /* renamed from: f, reason: collision with root package name */
    private g.a f18526f;

    /* renamed from: g, reason: collision with root package name */
    private g.a f18527g;

    /* renamed from: h, reason: collision with root package name */
    private g.a f18528h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f18529i;

    /* renamed from: j, reason: collision with root package name */
    private i0 f18530j;

    /* renamed from: k, reason: collision with root package name */
    private ByteBuffer f18531k;

    /* renamed from: l, reason: collision with root package name */
    private ShortBuffer f18532l;

    /* renamed from: m, reason: collision with root package name */
    private ByteBuffer f18533m;

    /* renamed from: n, reason: collision with root package name */
    private long f18534n;

    /* renamed from: o, reason: collision with root package name */
    private long f18535o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f18536p;

    public j0() {
        g.a aVar = g.a.f18477e;
        this.f18525e = aVar;
        this.f18526f = aVar;
        this.f18527g = aVar;
        this.f18528h = aVar;
        ByteBuffer byteBuffer = g.f18476a;
        this.f18531k = byteBuffer;
        this.f18532l = byteBuffer.asShortBuffer();
        this.f18533m = byteBuffer;
        this.f18522b = -1;
    }

    @Override // x0.g
    public ByteBuffer a() {
        int iK;
        i0 i0Var = this.f18530j;
        if (i0Var != null && (iK = i0Var.k()) > 0) {
            if (this.f18531k.capacity() < iK) {
                ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(iK).order(ByteOrder.nativeOrder());
                this.f18531k = byteBufferOrder;
                this.f18532l = byteBufferOrder.asShortBuffer();
            } else {
                this.f18531k.clear();
                this.f18532l.clear();
            }
            i0Var.j(this.f18532l);
            this.f18535o += iK;
            this.f18531k.limit(iK);
            this.f18533m = this.f18531k;
        }
        ByteBuffer byteBuffer = this.f18533m;
        this.f18533m = g.f18476a;
        return byteBuffer;
    }

    @Override // x0.g
    public boolean b() {
        return this.f18526f.f18478a != -1 && (Math.abs(this.f18523c - 1.0f) >= 1.0E-4f || Math.abs(this.f18524d - 1.0f) >= 1.0E-4f || this.f18526f.f18478a != this.f18525e.f18478a);
    }

    @Override // x0.g
    public void c() {
        this.f18523c = 1.0f;
        this.f18524d = 1.0f;
        g.a aVar = g.a.f18477e;
        this.f18525e = aVar;
        this.f18526f = aVar;
        this.f18527g = aVar;
        this.f18528h = aVar;
        ByteBuffer byteBuffer = g.f18476a;
        this.f18531k = byteBuffer;
        this.f18532l = byteBuffer.asShortBuffer();
        this.f18533m = byteBuffer;
        this.f18522b = -1;
        this.f18529i = false;
        this.f18530j = null;
        this.f18534n = 0L;
        this.f18535o = 0L;
        this.f18536p = false;
    }

    @Override // x0.g
    public boolean d() {
        i0 i0Var;
        return this.f18536p && ((i0Var = this.f18530j) == null || i0Var.k() == 0);
    }

    @Override // x0.g
    public void e(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            i0 i0Var = (i0) p2.a.e(this.f18530j);
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            int iRemaining = byteBuffer.remaining();
            this.f18534n += iRemaining;
            i0Var.t(shortBufferAsShortBuffer);
            byteBuffer.position(byteBuffer.position() + iRemaining);
        }
    }

    @Override // x0.g
    public void f() {
        i0 i0Var = this.f18530j;
        if (i0Var != null) {
            i0Var.s();
        }
        this.f18536p = true;
    }

    @Override // x0.g
    public void flush() {
        if (b()) {
            g.a aVar = this.f18525e;
            this.f18527g = aVar;
            g.a aVar2 = this.f18526f;
            this.f18528h = aVar2;
            if (this.f18529i) {
                this.f18530j = new i0(aVar.f18478a, aVar.f18479b, this.f18523c, this.f18524d, aVar2.f18478a);
            } else {
                i0 i0Var = this.f18530j;
                if (i0Var != null) {
                    i0Var.i();
                }
            }
        }
        this.f18533m = g.f18476a;
        this.f18534n = 0L;
        this.f18535o = 0L;
        this.f18536p = false;
    }

    @Override // x0.g
    public g.a g(g.a aVar) throws g.b {
        if (aVar.f18480c != 2) {
            throw new g.b(aVar);
        }
        int i8 = this.f18522b;
        if (i8 == -1) {
            i8 = aVar.f18478a;
        }
        this.f18525e = aVar;
        g.a aVar2 = new g.a(i8, aVar.f18479b, 2);
        this.f18526f = aVar2;
        this.f18529i = true;
        return aVar2;
    }

    public long h(long j8) {
        if (this.f18535o >= 1024) {
            long jL = this.f18534n - ((i0) p2.a.e(this.f18530j)).l();
            int i8 = this.f18528h.f18478a;
            int i9 = this.f18527g.f18478a;
            return i8 == i9 ? m0.N0(j8, jL, this.f18535o) : m0.N0(j8, jL * i8, this.f18535o * i9);
        }
        double d8 = this.f18523c;
        double d9 = j8;
        Double.isNaN(d8);
        Double.isNaN(d9);
        return (long) (d8 * d9);
    }

    public void i(float f8) {
        if (this.f18524d != f8) {
            this.f18524d = f8;
            this.f18529i = true;
        }
    }

    public void j(float f8) {
        if (this.f18523c != f8) {
            this.f18523c = f8;
            this.f18529i = true;
        }
    }
}
