package u1;

import java.io.IOException;
import u1.u;
import u1.x;
import v0.i3;

/* loaded from: classes.dex */
public final class r implements u, u.a {

    /* renamed from: g, reason: collision with root package name */
    public final x.b f16950g;

    /* renamed from: h, reason: collision with root package name */
    private final long f16951h;

    /* renamed from: i, reason: collision with root package name */
    private final o2.b f16952i;

    /* renamed from: j, reason: collision with root package name */
    private x f16953j;

    /* renamed from: k, reason: collision with root package name */
    private u f16954k;

    /* renamed from: l, reason: collision with root package name */
    private u.a f16955l;

    /* renamed from: m, reason: collision with root package name */
    private a f16956m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f16957n;

    /* renamed from: o, reason: collision with root package name */
    private long f16958o = -9223372036854775807L;

    public interface a {
        void a(x.b bVar);

        void b(x.b bVar, IOException iOException);
    }

    public r(x.b bVar, o2.b bVar2, long j8) {
        this.f16950g = bVar;
        this.f16952i = bVar2;
        this.f16951h = j8;
    }

    private long t(long j8) {
        long j9 = this.f16958o;
        return j9 != -9223372036854775807L ? j9 : j8;
    }

    @Override // u1.u, u1.q0
    public long a() {
        return ((u) p2.m0.j(this.f16954k)).a();
    }

    @Override // u1.u, u1.q0
    public boolean c(long j8) {
        u uVar = this.f16954k;
        return uVar != null && uVar.c(j8);
    }

    public void d(x.b bVar) {
        long jT = t(this.f16951h);
        u uVarP = ((x) p2.a.e(this.f16953j)).p(bVar, this.f16952i, jT);
        this.f16954k = uVarP;
        if (this.f16955l != null) {
            uVarP.i(this, jT);
        }
    }

    @Override // u1.u, u1.q0
    public long e() {
        return ((u) p2.m0.j(this.f16954k)).e();
    }

    @Override // u1.u
    public long f(long j8, i3 i3Var) {
        return ((u) p2.m0.j(this.f16954k)).f(j8, i3Var);
    }

    @Override // u1.u, u1.q0
    public void g(long j8) {
        ((u) p2.m0.j(this.f16954k)).g(j8);
    }

    @Override // u1.u
    public void i(u.a aVar, long j8) {
        this.f16955l = aVar;
        u uVar = this.f16954k;
        if (uVar != null) {
            uVar.i(this, t(this.f16951h));
        }
    }

    @Override // u1.u.a
    public void j(u uVar) {
        ((u.a) p2.m0.j(this.f16955l)).j(this);
        a aVar = this.f16956m;
        if (aVar != null) {
            aVar.a(this.f16950g);
        }
    }

    @Override // u1.u
    public void k() throws IOException {
        try {
            u uVar = this.f16954k;
            if (uVar != null) {
                uVar.k();
            } else {
                x xVar = this.f16953j;
                if (xVar != null) {
                    xVar.l();
                }
            }
        } catch (IOException e8) {
            a aVar = this.f16956m;
            if (aVar == null) {
                throw e8;
            }
            if (this.f16957n) {
                return;
            }
            this.f16957n = true;
            aVar.b(this.f16950g, e8);
        }
    }

    @Override // u1.u
    public long l(long j8) {
        return ((u) p2.m0.j(this.f16954k)).l(j8);
    }

    public long m() {
        return this.f16958o;
    }

    @Override // u1.u, u1.q0
    public boolean n() {
        u uVar = this.f16954k;
        return uVar != null && uVar.n();
    }

    public long o() {
        return this.f16951h;
    }

    @Override // u1.u
    public long p() {
        return ((u) p2.m0.j(this.f16954k)).p();
    }

    @Override // u1.u
    public y0 q() {
        return ((u) p2.m0.j(this.f16954k)).q();
    }

    @Override // u1.u
    public void s(long j8, boolean z8) {
        ((u) p2.m0.j(this.f16954k)).s(j8, z8);
    }

    @Override // u1.u
    public long u(n2.t[] tVarArr, boolean[] zArr, p0[] p0VarArr, boolean[] zArr2, long j8) {
        long j9;
        long j10 = this.f16958o;
        if (j10 == -9223372036854775807L || j8 != this.f16951h) {
            j9 = j8;
        } else {
            this.f16958o = -9223372036854775807L;
            j9 = j10;
        }
        return ((u) p2.m0.j(this.f16954k)).u(tVarArr, zArr, p0VarArr, zArr2, j9);
    }

    @Override // u1.q0.a
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void h(u uVar) {
        ((u.a) p2.m0.j(this.f16955l)).h(this);
    }

    public void w(long j8) {
        this.f16958o = j8;
    }

    public void x() {
        if (this.f16954k != null) {
            ((x) p2.a.e(this.f16953j)).j(this.f16954k);
        }
    }

    public void y(x xVar) {
        p2.a.f(this.f16953j == null);
        this.f16953j = xVar;
    }
}
