package x0;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import x0.g;

/* loaded from: classes.dex */
public abstract class x implements g {

    /* renamed from: b, reason: collision with root package name */
    protected g.a f18613b;

    /* renamed from: c, reason: collision with root package name */
    protected g.a f18614c;

    /* renamed from: d, reason: collision with root package name */
    private g.a f18615d;

    /* renamed from: e, reason: collision with root package name */
    private g.a f18616e;

    /* renamed from: f, reason: collision with root package name */
    private ByteBuffer f18617f;

    /* renamed from: g, reason: collision with root package name */
    private ByteBuffer f18618g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f18619h;

    public x() {
        ByteBuffer byteBuffer = g.f18476a;
        this.f18617f = byteBuffer;
        this.f18618g = byteBuffer;
        g.a aVar = g.a.f18477e;
        this.f18615d = aVar;
        this.f18616e = aVar;
        this.f18613b = aVar;
        this.f18614c = aVar;
    }

    @Override // x0.g
    public ByteBuffer a() {
        ByteBuffer byteBuffer = this.f18618g;
        this.f18618g = g.f18476a;
        return byteBuffer;
    }

    @Override // x0.g
    public boolean b() {
        return this.f18616e != g.a.f18477e;
    }

    @Override // x0.g
    public final void c() {
        flush();
        this.f18617f = g.f18476a;
        g.a aVar = g.a.f18477e;
        this.f18615d = aVar;
        this.f18616e = aVar;
        this.f18613b = aVar;
        this.f18614c = aVar;
        l();
    }

    @Override // x0.g
    public boolean d() {
        return this.f18619h && this.f18618g == g.f18476a;
    }

    @Override // x0.g
    public final void f() {
        this.f18619h = true;
        k();
    }

    @Override // x0.g
    public final void flush() {
        this.f18618g = g.f18476a;
        this.f18619h = false;
        this.f18613b = this.f18615d;
        this.f18614c = this.f18616e;
        j();
    }

    @Override // x0.g
    public final g.a g(g.a aVar) throws g.b {
        this.f18615d = aVar;
        this.f18616e = i(aVar);
        return b() ? this.f18616e : g.a.f18477e;
    }

    protected final boolean h() {
        return this.f18618g.hasRemaining();
    }

    protected abstract g.a i(g.a aVar) throws g.b;

    protected void j() {
    }

    protected void k() {
    }

    protected void l() {
    }

    protected final ByteBuffer m(int i8) {
        if (this.f18617f.capacity() < i8) {
            this.f18617f = ByteBuffer.allocateDirect(i8).order(ByteOrder.nativeOrder());
        } else {
            this.f18617f.clear();
        }
        ByteBuffer byteBuffer = this.f18617f;
        this.f18618g = byteBuffer;
        return byteBuffer;
    }
}
