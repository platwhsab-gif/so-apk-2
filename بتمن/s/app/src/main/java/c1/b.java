package c1;

import a1.b0;
import a1.e0;
import a1.j;
import a1.l;
import a1.m;
import a1.n;
import com.google.common.collect.s0;
import java.io.IOException;
import java.util.ArrayList;
import p2.a0;
import p2.r;
import p2.v;
import v0.m2;
import v0.r1;

/* loaded from: classes.dex */
public final class b implements l {

    /* renamed from: c, reason: collision with root package name */
    private int f3068c;

    /* renamed from: e, reason: collision with root package name */
    private c1.c f3070e;

    /* renamed from: h, reason: collision with root package name */
    private long f3073h;

    /* renamed from: i, reason: collision with root package name */
    private e f3074i;

    /* renamed from: m, reason: collision with root package name */
    private int f3078m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f3079n;

    /* renamed from: a, reason: collision with root package name */
    private final a0 f3066a = new a0(12);

    /* renamed from: b, reason: collision with root package name */
    private final c f3067b = new c();

    /* renamed from: d, reason: collision with root package name */
    private n f3069d = new j();

    /* renamed from: g, reason: collision with root package name */
    private e[] f3072g = new e[0];

    /* renamed from: k, reason: collision with root package name */
    private long f3076k = -1;

    /* renamed from: l, reason: collision with root package name */
    private long f3077l = -1;

    /* renamed from: j, reason: collision with root package name */
    private int f3075j = -1;

    /* renamed from: f, reason: collision with root package name */
    private long f3071f = -9223372036854775807L;

    /* renamed from: c1.b$b, reason: collision with other inner class name */
    private class C0051b implements b0 {

        /* renamed from: a, reason: collision with root package name */
        private final long f3080a;

        public C0051b(long j8) {
            this.f3080a = j8;
        }

        @Override // a1.b0
        public boolean g() {
            return true;
        }

        @Override // a1.b0
        public b0.a i(long j8) {
            b0.a aVarI = b.this.f3072g[0].i(j8);
            for (int i8 = 1; i8 < b.this.f3072g.length; i8++) {
                b0.a aVarI2 = b.this.f3072g[i8].i(j8);
                if (aVarI2.f97a.f103b < aVarI.f97a.f103b) {
                    aVarI = aVarI2;
                }
            }
            return aVarI;
        }

        @Override // a1.b0
        public long j() {
            return this.f3080a;
        }
    }

    private static class c {

        /* renamed from: a, reason: collision with root package name */
        public int f3082a;

        /* renamed from: b, reason: collision with root package name */
        public int f3083b;

        /* renamed from: c, reason: collision with root package name */
        public int f3084c;

        private c() {
        }

        public void a(a0 a0Var) {
            this.f3082a = a0Var.p();
            this.f3083b = a0Var.p();
            this.f3084c = 0;
        }

        public void b(a0 a0Var) throws m2 {
            a(a0Var);
            if (this.f3082a == 1414744396) {
                this.f3084c = a0Var.p();
                return;
            }
            throw m2.a("LIST expected, found: " + this.f3082a, null);
        }
    }

    private static void e(m mVar) throws IOException {
        if ((mVar.getPosition() & 1) == 1) {
            mVar.l(1);
        }
    }

    private e g(int i8) {
        for (e eVar : this.f3072g) {
            if (eVar.j(i8)) {
                return eVar;
            }
        }
        return null;
    }

    private void i(a0 a0Var) throws IOException {
        f fVarC = f.c(1819436136, a0Var);
        if (fVarC.x() != 1819436136) {
            throw m2.a("Unexpected header list type " + fVarC.x(), null);
        }
        c1.c cVar = (c1.c) fVarC.b(c1.c.class);
        if (cVar == null) {
            throw m2.a("AviHeader not found", null);
        }
        this.f3070e = cVar;
        this.f3071f = cVar.f3087c * cVar.f3085a;
        ArrayList arrayList = new ArrayList();
        s0<c1.a> it = fVarC.f3107a.iterator();
        int i8 = 0;
        while (it.hasNext()) {
            c1.a next = it.next();
            if (next.x() == 1819440243) {
                int i9 = i8 + 1;
                e eVarL = l((f) next, i8);
                if (eVarL != null) {
                    arrayList.add(eVarL);
                }
                i8 = i9;
            }
        }
        this.f3072g = (e[]) arrayList.toArray(new e[0]);
        this.f3069d.o();
    }

    private void j(a0 a0Var) {
        long jK = k(a0Var);
        while (a0Var.a() >= 16) {
            int iP = a0Var.p();
            int iP2 = a0Var.p();
            long jP = a0Var.p() + jK;
            a0Var.p();
            e eVarG = g(iP);
            if (eVarG != null) {
                if ((iP2 & 16) == 16) {
                    eVarG.b(jP);
                }
                eVarG.k();
            }
        }
        for (e eVar : this.f3072g) {
            eVar.c();
        }
        this.f3079n = true;
        this.f3069d.j(new C0051b(this.f3071f));
    }

    private long k(a0 a0Var) {
        if (a0Var.a() < 16) {
            return 0L;
        }
        int iE = a0Var.e();
        a0Var.P(8);
        long jP = a0Var.p();
        long j8 = this.f3076k;
        long j9 = jP <= j8 ? 8 + j8 : 0L;
        a0Var.O(iE);
        return j9;
    }

    private e l(f fVar, int i8) {
        String str;
        d dVar = (d) fVar.b(d.class);
        g gVar = (g) fVar.b(g.class);
        if (dVar == null) {
            str = "Missing Stream Header";
        } else {
            if (gVar != null) {
                long jA = dVar.a();
                r1 r1Var = gVar.f3109a;
                r1.b bVarB = r1Var.b();
                bVarB.R(i8);
                int i9 = dVar.f3094f;
                if (i9 != 0) {
                    bVarB.W(i9);
                }
                h hVar = (h) fVar.b(h.class);
                if (hVar != null) {
                    bVarB.U(hVar.f3110a);
                }
                int iK = v.k(r1Var.f17538r);
                if (iK != 1 && iK != 2) {
                    return null;
                }
                e0 e0VarD = this.f3069d.d(i8, iK);
                e0VarD.b(bVarB.E());
                e eVar = new e(i8, iK, jA, dVar.f3093e, e0VarD);
                this.f3071f = jA;
                return eVar;
            }
            str = "Missing Stream Format";
        }
        r.i("AviExtractor", str);
        return null;
    }

    private int m(m mVar) throws IOException {
        if (mVar.getPosition() >= this.f3077l) {
            return -1;
        }
        e eVar = this.f3074i;
        if (eVar == null) {
            e(mVar);
            mVar.n(this.f3066a.d(), 0, 12);
            this.f3066a.O(0);
            int iP = this.f3066a.p();
            if (iP == 1414744396) {
                this.f3066a.O(8);
                mVar.l(this.f3066a.p() != 1769369453 ? 8 : 12);
                mVar.k();
                return 0;
            }
            int iP2 = this.f3066a.p();
            if (iP == 1263424842) {
                this.f3073h = mVar.getPosition() + iP2 + 8;
                return 0;
            }
            mVar.l(8);
            mVar.k();
            e eVarG = g(iP);
            if (eVarG == null) {
                this.f3073h = mVar.getPosition() + iP2;
                return 0;
            }
            eVarG.n(iP2);
            this.f3074i = eVarG;
        } else if (eVar.m(mVar)) {
            this.f3074i = null;
        }
        return 0;
    }

    private boolean n(m mVar, a1.a0 a0Var) throws IOException {
        boolean z8;
        if (this.f3073h != -1) {
            long position = mVar.getPosition();
            long j8 = this.f3073h;
            if (j8 < position || j8 > 262144 + position) {
                a0Var.f96a = j8;
                z8 = true;
            } else {
                mVar.l((int) (j8 - position));
                z8 = false;
            }
        } else {
            z8 = false;
        }
        this.f3073h = -1L;
        return z8;
    }

    @Override // a1.l
    public void a() {
    }

    @Override // a1.l
    public void c(long j8, long j9) {
        this.f3073h = -1L;
        this.f3074i = null;
        for (e eVar : this.f3072g) {
            eVar.o(j8);
        }
        if (j8 != 0) {
            this.f3068c = 6;
        } else if (this.f3072g.length == 0) {
            this.f3068c = 0;
        } else {
            this.f3068c = 3;
        }
    }

    @Override // a1.l
    public void d(n nVar) {
        this.f3068c = 0;
        this.f3069d = nVar;
        this.f3073h = -1L;
    }

    @Override // a1.l
    public int f(m mVar, a1.a0 a0Var) throws IOException {
        if (n(mVar, a0Var)) {
            return 1;
        }
        switch (this.f3068c) {
            case 0:
                if (!h(mVar)) {
                    throw m2.a("AVI Header List not found", null);
                }
                mVar.l(12);
                this.f3068c = 1;
                return 0;
            case 1:
                mVar.readFully(this.f3066a.d(), 0, 12);
                this.f3066a.O(0);
                this.f3067b.b(this.f3066a);
                c cVar = this.f3067b;
                if (cVar.f3084c == 1819436136) {
                    this.f3075j = cVar.f3083b;
                    this.f3068c = 2;
                    return 0;
                }
                throw m2.a("hdrl expected, found: " + this.f3067b.f3084c, null);
            case 2:
                int i8 = this.f3075j - 4;
                a0 a0Var2 = new a0(i8);
                mVar.readFully(a0Var2.d(), 0, i8);
                i(a0Var2);
                this.f3068c = 3;
                return 0;
            case 3:
                if (this.f3076k != -1) {
                    long position = mVar.getPosition();
                    long j8 = this.f3076k;
                    if (position != j8) {
                        this.f3073h = j8;
                        return 0;
                    }
                }
                mVar.n(this.f3066a.d(), 0, 12);
                mVar.k();
                this.f3066a.O(0);
                this.f3067b.a(this.f3066a);
                int iP = this.f3066a.p();
                int i9 = this.f3067b.f3082a;
                if (i9 == 1179011410) {
                    mVar.l(12);
                    return 0;
                }
                if (i9 != 1414744396 || iP != 1769369453) {
                    this.f3073h = mVar.getPosition() + this.f3067b.f3083b + 8;
                    return 0;
                }
                long position2 = mVar.getPosition();
                this.f3076k = position2;
                this.f3077l = position2 + this.f3067b.f3083b + 8;
                if (!this.f3079n) {
                    if (((c1.c) p2.a.e(this.f3070e)).a()) {
                        this.f3068c = 4;
                        this.f3073h = this.f3077l;
                        return 0;
                    }
                    this.f3069d.j(new b0.b(this.f3071f));
                    this.f3079n = true;
                }
                this.f3073h = mVar.getPosition() + 12;
                this.f3068c = 6;
                return 0;
            case 4:
                mVar.readFully(this.f3066a.d(), 0, 8);
                this.f3066a.O(0);
                int iP2 = this.f3066a.p();
                int iP3 = this.f3066a.p();
                if (iP2 == 829973609) {
                    this.f3068c = 5;
                    this.f3078m = iP3;
                } else {
                    this.f3073h = mVar.getPosition() + iP3;
                }
                return 0;
            case 5:
                a0 a0Var3 = new a0(this.f3078m);
                mVar.readFully(a0Var3.d(), 0, this.f3078m);
                j(a0Var3);
                this.f3068c = 6;
                this.f3073h = this.f3076k;
                return 0;
            case 6:
                return m(mVar);
            default:
                throw new AssertionError();
        }
    }

    @Override // a1.l
    public boolean h(m mVar) throws IOException {
        mVar.n(this.f3066a.d(), 0, 12);
        this.f3066a.O(0);
        if (this.f3066a.p() != 1179011410) {
            return false;
        }
        this.f3066a.P(4);
        return this.f3066a.p() == 541677121;
    }
}
