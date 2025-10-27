package y0;

import java.nio.ByteBuffer;
import v0.o1;

/* loaded from: classes.dex */
public class g extends y0.a {

    /* renamed from: h, reason: collision with root package name */
    public final c f18987h;

    /* renamed from: i, reason: collision with root package name */
    public ByteBuffer f18988i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f18989j;

    /* renamed from: k, reason: collision with root package name */
    public long f18990k;

    /* renamed from: l, reason: collision with root package name */
    public ByteBuffer f18991l;

    /* renamed from: m, reason: collision with root package name */
    private final int f18992m;

    /* renamed from: n, reason: collision with root package name */
    private final int f18993n;

    public static final class a extends IllegalStateException {

        /* renamed from: g, reason: collision with root package name */
        public final int f18994g;

        /* renamed from: h, reason: collision with root package name */
        public final int f18995h;

        public a(int i8, int i9) {
            super("Buffer too small (" + i8 + " < " + i9 + ")");
            this.f18994g = i8;
            this.f18995h = i9;
        }
    }

    static {
        o1.a("goog.exo.decoder");
    }

    public g(int i8) {
        this(i8, 0);
    }

    public g(int i8, int i9) {
        this.f18987h = new c();
        this.f18992m = i8;
        this.f18993n = i9;
    }

    private ByteBuffer u(int i8) {
        int i9 = this.f18992m;
        if (i9 == 1) {
            return ByteBuffer.allocate(i8);
        }
        if (i9 == 2) {
            return ByteBuffer.allocateDirect(i8);
        }
        ByteBuffer byteBuffer = this.f18988i;
        throw new a(byteBuffer == null ? 0 : byteBuffer.capacity(), i8);
    }

    public static g y() {
        return new g(0);
    }

    @Override // y0.a
    public void k() {
        super.k();
        ByteBuffer byteBuffer = this.f18988i;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f18991l;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.f18989j = false;
    }

    public void v(int i8) {
        int i9 = i8 + this.f18993n;
        ByteBuffer byteBuffer = this.f18988i;
        if (byteBuffer == null) {
            this.f18988i = u(i9);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = byteBuffer.position();
        int i10 = i9 + iPosition;
        if (iCapacity >= i10) {
            this.f18988i = byteBuffer;
            return;
        }
        ByteBuffer byteBufferU = u(i10);
        byteBufferU.order(byteBuffer.order());
        if (iPosition > 0) {
            byteBuffer.flip();
            byteBufferU.put(byteBuffer);
        }
        this.f18988i = byteBufferU;
    }

    public final void w() {
        ByteBuffer byteBuffer = this.f18988i;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f18991l;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }

    public final boolean x() {
        return n(1073741824);
    }

    public void z(int i8) {
        ByteBuffer byteBuffer = this.f18991l;
        if (byteBuffer == null || byteBuffer.capacity() < i8) {
            this.f18991l = ByteBuffer.allocate(i8);
        } else {
            this.f18991l.clear();
        }
    }
}
