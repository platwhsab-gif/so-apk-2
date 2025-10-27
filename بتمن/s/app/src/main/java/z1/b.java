package z1;

import a1.a0;
import java.io.IOException;
import k1.h0;
import p2.i0;
import v0.r1;

/* loaded from: classes.dex */
public final class b implements j {

    /* renamed from: d, reason: collision with root package name */
    private static final a0 f19222d = new a0();

    /* renamed from: a, reason: collision with root package name */
    final a1.l f19223a;

    /* renamed from: b, reason: collision with root package name */
    private final r1 f19224b;

    /* renamed from: c, reason: collision with root package name */
    private final i0 f19225c;

    public b(a1.l lVar, r1 r1Var, i0 i0Var) {
        this.f19223a = lVar;
        this.f19224b = r1Var;
        this.f19225c = i0Var;
    }

    @Override // z1.j
    public void a() {
        this.f19223a.c(0L, 0L);
    }

    @Override // z1.j
    public boolean b(a1.m mVar) throws IOException {
        return this.f19223a.f(mVar, f19222d) == 0;
    }

    @Override // z1.j
    public boolean c() {
        a1.l lVar = this.f19223a;
        return (lVar instanceof k1.h) || (lVar instanceof k1.b) || (lVar instanceof k1.e) || (lVar instanceof h1.f);
    }

    @Override // z1.j
    public void d(a1.n nVar) {
        this.f19223a.d(nVar);
    }

    @Override // z1.j
    public boolean e() {
        a1.l lVar = this.f19223a;
        return (lVar instanceof h0) || (lVar instanceof i1.g);
    }

    @Override // z1.j
    public j f() {
        a1.l fVar;
        p2.a.f(!e());
        a1.l lVar = this.f19223a;
        if (lVar instanceof s) {
            fVar = new s(this.f19224b.f17529i, this.f19225c);
        } else if (lVar instanceof k1.h) {
            fVar = new k1.h();
        } else if (lVar instanceof k1.b) {
            fVar = new k1.b();
        } else if (lVar instanceof k1.e) {
            fVar = new k1.e();
        } else {
            if (!(lVar instanceof h1.f)) {
                throw new IllegalStateException("Unexpected extractor type for recreation: " + this.f19223a.getClass().getSimpleName());
            }
            fVar = new h1.f();
        }
        return new b(fVar, this.f19224b, this.f19225c);
    }
}
