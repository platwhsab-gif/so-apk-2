package w1;

import java.io.IOException;
import o2.p0;
import v0.r1;
import w1.g;

/* loaded from: classes.dex */
public class k extends a {

    /* renamed from: o, reason: collision with root package name */
    private final int f18292o;

    /* renamed from: p, reason: collision with root package name */
    private final long f18293p;

    /* renamed from: q, reason: collision with root package name */
    private final g f18294q;

    /* renamed from: r, reason: collision with root package name */
    private long f18295r;

    /* renamed from: s, reason: collision with root package name */
    private volatile boolean f18296s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f18297t;

    public k(o2.l lVar, o2.p pVar, r1 r1Var, int i8, Object obj, long j8, long j9, long j10, long j11, long j12, int i9, long j13, g gVar) {
        super(lVar, pVar, r1Var, i8, obj, j8, j9, j10, j11, j12);
        this.f18292o = i9;
        this.f18293p = j13;
        this.f18294q = gVar;
    }

    @Override // o2.i0.e
    public final void a() throws IOException {
        if (this.f18295r == 0) {
            c cVarJ = j();
            cVarJ.b(this.f18293p);
            g gVar = this.f18294q;
            g.b bVarL = l(cVarJ);
            long j8 = this.f18228k;
            long j9 = j8 == -9223372036854775807L ? -9223372036854775807L : j8 - this.f18293p;
            long j10 = this.f18229l;
            gVar.e(bVarL, j9, j10 == -9223372036854775807L ? -9223372036854775807L : j10 - this.f18293p);
        }
        try {
            o2.p pVarE = this.f18257b.e(this.f18295r);
            p0 p0Var = this.f18264i;
            a1.f fVar = new a1.f(p0Var, pVarE.f15252g, p0Var.j(pVarE));
            do {
                try {
                    if (this.f18296s) {
                        break;
                    }
                } finally {
                    this.f18295r = fVar.getPosition() - this.f18257b.f15252g;
                }
            } while (this.f18294q.b(fVar));
            o2.o.a(this.f18264i);
            this.f18297t = !this.f18296s;
        } catch (Throwable th) {
            o2.o.a(this.f18264i);
            throw th;
        }
    }

    @Override // o2.i0.e
    public final void c() {
        this.f18296s = true;
    }

    @Override // w1.n
    public long g() {
        return this.f18304j + this.f18292o;
    }

    @Override // w1.n
    public boolean h() {
        return this.f18297t;
    }

    protected g.b l(c cVar) {
        return cVar;
    }
}
