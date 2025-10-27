package w1;

import java.io.IOException;
import o2.p0;
import v0.r1;
import w1.g;

/* loaded from: classes.dex */
public final class m extends f {

    /* renamed from: j, reason: collision with root package name */
    private final g f18300j;

    /* renamed from: k, reason: collision with root package name */
    private g.b f18301k;

    /* renamed from: l, reason: collision with root package name */
    private long f18302l;

    /* renamed from: m, reason: collision with root package name */
    private volatile boolean f18303m;

    public m(o2.l lVar, o2.p pVar, r1 r1Var, int i8, Object obj, g gVar) {
        super(lVar, pVar, 2, r1Var, i8, obj, -9223372036854775807L, -9223372036854775807L);
        this.f18300j = gVar;
    }

    @Override // o2.i0.e
    public void a() throws IOException {
        if (this.f18302l == 0) {
            this.f18300j.e(this.f18301k, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            o2.p pVarE = this.f18257b.e(this.f18302l);
            p0 p0Var = this.f18264i;
            a1.f fVar = new a1.f(p0Var, pVarE.f15252g, p0Var.j(pVarE));
            while (!this.f18303m && this.f18300j.b(fVar)) {
                try {
                } finally {
                    this.f18302l = fVar.getPosition() - this.f18257b.f15252g;
                }
            }
        } finally {
            o2.o.a(this.f18264i);
        }
    }

    @Override // o2.i0.e
    public void c() {
        this.f18303m = true;
    }

    public void g(g.b bVar) {
        this.f18301k = bVar;
    }
}
