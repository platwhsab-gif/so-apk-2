package w1;

import a1.a0;
import a1.b0;
import a1.d0;
import a1.e0;
import android.util.SparseArray;
import java.io.IOException;
import java.util.List;
import p2.m0;
import p2.v;
import v0.r1;
import w0.u1;
import w1.g;

/* loaded from: classes.dex */
public final class e implements a1.n, g {

    /* renamed from: p, reason: collision with root package name */
    public static final g.a f18238p = new g.a() { // from class: w1.d
        @Override // w1.g.a
        public final g a(int i8, r1 r1Var, boolean z8, List list, e0 e0Var, u1 u1Var) {
            return e.h(i8, r1Var, z8, list, e0Var, u1Var);
        }
    };

    /* renamed from: q, reason: collision with root package name */
    private static final a0 f18239q = new a0();

    /* renamed from: g, reason: collision with root package name */
    private final a1.l f18240g;

    /* renamed from: h, reason: collision with root package name */
    private final int f18241h;

    /* renamed from: i, reason: collision with root package name */
    private final r1 f18242i;

    /* renamed from: j, reason: collision with root package name */
    private final SparseArray<a> f18243j = new SparseArray<>();

    /* renamed from: k, reason: collision with root package name */
    private boolean f18244k;

    /* renamed from: l, reason: collision with root package name */
    private g.b f18245l;

    /* renamed from: m, reason: collision with root package name */
    private long f18246m;

    /* renamed from: n, reason: collision with root package name */
    private b0 f18247n;

    /* renamed from: o, reason: collision with root package name */
    private r1[] f18248o;

    private static final class a implements e0 {

        /* renamed from: a, reason: collision with root package name */
        private final int f18249a;

        /* renamed from: b, reason: collision with root package name */
        private final int f18250b;

        /* renamed from: c, reason: collision with root package name */
        private final r1 f18251c;

        /* renamed from: d, reason: collision with root package name */
        private final a1.k f18252d = new a1.k();

        /* renamed from: e, reason: collision with root package name */
        public r1 f18253e;

        /* renamed from: f, reason: collision with root package name */
        private e0 f18254f;

        /* renamed from: g, reason: collision with root package name */
        private long f18255g;

        public a(int i8, int i9, r1 r1Var) {
            this.f18249a = i8;
            this.f18250b = i9;
            this.f18251c = r1Var;
        }

        @Override // a1.e0
        public void a(p2.a0 a0Var, int i8, int i9) {
            ((e0) m0.j(this.f18254f)).d(a0Var, i8);
        }

        @Override // a1.e0
        public void b(r1 r1Var) {
            r1 r1Var2 = this.f18251c;
            if (r1Var2 != null) {
                r1Var = r1Var.j(r1Var2);
            }
            this.f18253e = r1Var;
            ((e0) m0.j(this.f18254f)).b(this.f18253e);
        }

        @Override // a1.e0
        public /* synthetic */ int c(o2.i iVar, int i8, boolean z8) {
            return d0.a(this, iVar, i8, z8);
        }

        @Override // a1.e0
        public /* synthetic */ void d(p2.a0 a0Var, int i8) {
            d0.b(this, a0Var, i8);
        }

        @Override // a1.e0
        public int e(o2.i iVar, int i8, boolean z8, int i9) throws IOException {
            return ((e0) m0.j(this.f18254f)).c(iVar, i8, z8);
        }

        @Override // a1.e0
        public void f(long j8, int i8, int i9, int i10, e0.a aVar) {
            long j9 = this.f18255g;
            if (j9 != -9223372036854775807L && j8 >= j9) {
                this.f18254f = this.f18252d;
            }
            ((e0) m0.j(this.f18254f)).f(j8, i8, i9, i10, aVar);
        }

        public void g(g.b bVar, long j8) {
            if (bVar == null) {
                this.f18254f = this.f18252d;
                return;
            }
            this.f18255g = j8;
            e0 e0VarD = bVar.d(this.f18249a, this.f18250b);
            this.f18254f = e0VarD;
            r1 r1Var = this.f18253e;
            if (r1Var != null) {
                e0VarD.b(r1Var);
            }
        }
    }

    public e(a1.l lVar, int i8, r1 r1Var) {
        this.f18240g = lVar;
        this.f18241h = i8;
        this.f18242i = r1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ g h(int i8, r1 r1Var, boolean z8, List list, e0 e0Var, u1 u1Var) {
        a1.l gVar;
        String str = r1Var.f17537q;
        if (v.r(str)) {
            return null;
        }
        if (v.q(str)) {
            gVar = new g1.e(1);
        } else {
            gVar = new i1.g(z8 ? 4 : 0, null, null, list, e0Var);
        }
        return new e(gVar, i8, r1Var);
    }

    @Override // w1.g
    public void a() {
        this.f18240g.a();
    }

    @Override // w1.g
    public boolean b(a1.m mVar) throws IOException {
        int iF = this.f18240g.f(mVar, f18239q);
        p2.a.f(iF != 1);
        return iF == 0;
    }

    @Override // w1.g
    public r1[] c() {
        return this.f18248o;
    }

    @Override // a1.n
    public e0 d(int i8, int i9) {
        a aVar = this.f18243j.get(i8);
        if (aVar == null) {
            p2.a.f(this.f18248o == null);
            aVar = new a(i8, i9, i9 == this.f18241h ? this.f18242i : null);
            aVar.g(this.f18245l, this.f18246m);
            this.f18243j.put(i8, aVar);
        }
        return aVar;
    }

    @Override // w1.g
    public void e(g.b bVar, long j8, long j9) {
        this.f18245l = bVar;
        this.f18246m = j9;
        if (!this.f18244k) {
            this.f18240g.d(this);
            if (j8 != -9223372036854775807L) {
                this.f18240g.c(0L, j8);
            }
            this.f18244k = true;
            return;
        }
        a1.l lVar = this.f18240g;
        if (j8 == -9223372036854775807L) {
            j8 = 0;
        }
        lVar.c(0L, j8);
        for (int i8 = 0; i8 < this.f18243j.size(); i8++) {
            this.f18243j.valueAt(i8).g(bVar, j9);
        }
    }

    @Override // w1.g
    public a1.d f() {
        b0 b0Var = this.f18247n;
        if (b0Var instanceof a1.d) {
            return (a1.d) b0Var;
        }
        return null;
    }

    @Override // a1.n
    public void j(b0 b0Var) {
        this.f18247n = b0Var;
    }

    @Override // a1.n
    public void o() {
        r1[] r1VarArr = new r1[this.f18243j.size()];
        for (int i8 = 0; i8 < this.f18243j.size(); i8++) {
            r1VarArr[i8] = (r1) p2.a.h(this.f18243j.valueAt(i8).f18253e);
        }
        this.f18248o = r1VarArr;
    }
}
