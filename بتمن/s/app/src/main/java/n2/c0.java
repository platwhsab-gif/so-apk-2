package n2;

import u1.x;
import u1.y0;
import v0.f3;
import v0.r3;

/* loaded from: classes.dex */
public abstract class c0 {

    /* renamed from: a, reason: collision with root package name */
    private a f14916a;

    /* renamed from: b, reason: collision with root package name */
    private o2.f f14917b;

    public interface a {
        void c();
    }

    protected final o2.f a() {
        return (o2.f) p2.a.h(this.f14917b);
    }

    public void b(a aVar, o2.f fVar) {
        this.f14916a = aVar;
        this.f14917b = fVar;
    }

    protected final void c() {
        a aVar = this.f14916a;
        if (aVar != null) {
            aVar.c();
        }
    }

    public boolean d() {
        return false;
    }

    public abstract void e(Object obj);

    public void f() {
        this.f14916a = null;
        this.f14917b = null;
    }

    public abstract d0 g(f3[] f3VarArr, y0 y0Var, x.b bVar, r3 r3Var) throws v0.r;

    public void h(x0.e eVar) {
    }
}
