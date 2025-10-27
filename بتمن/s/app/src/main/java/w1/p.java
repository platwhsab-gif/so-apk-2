package w1;

import a1.e0;
import java.io.IOException;
import v0.r1;

/* loaded from: classes.dex */
public final class p extends a {

    /* renamed from: o, reason: collision with root package name */
    private final int f18306o;

    /* renamed from: p, reason: collision with root package name */
    private final r1 f18307p;

    /* renamed from: q, reason: collision with root package name */
    private long f18308q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f18309r;

    public p(o2.l lVar, o2.p pVar, r1 r1Var, int i8, Object obj, long j8, long j9, long j10, int i9, r1 r1Var2) {
        super(lVar, pVar, r1Var, i8, obj, j8, j9, -9223372036854775807L, -9223372036854775807L, j10);
        this.f18306o = i9;
        this.f18307p = r1Var2;
    }

    @Override // o2.i0.e
    public void a() throws IOException {
        c cVarJ = j();
        cVarJ.b(0L);
        e0 e0VarD = cVarJ.d(0, this.f18306o);
        e0VarD.b(this.f18307p);
        try {
            long j8 = this.f18264i.j(this.f18257b.e(this.f18308q));
            if (j8 != -1) {
                j8 += this.f18308q;
            }
            a1.f fVar = new a1.f(this.f18264i, this.f18308q, j8);
            for (int iC = 0; iC != -1; iC = e0VarD.c(fVar, Integer.MAX_VALUE, true)) {
                this.f18308q += iC;
            }
            e0VarD.f(this.f18262g, 1, (int) this.f18308q, 0, null);
            o2.o.a(this.f18264i);
            this.f18309r = true;
        } catch (Throwable th) {
            o2.o.a(this.f18264i);
            throw th;
        }
    }

    @Override // o2.i0.e
    public void c() {
    }

    @Override // w1.n
    public boolean h() {
        return this.f18309r;
    }
}
