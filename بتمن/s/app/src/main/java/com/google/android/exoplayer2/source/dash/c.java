package com.google.android.exoplayer2.source.dash;

import android.os.SystemClock;
import com.google.android.exoplayer2.source.dash.a;
import com.google.android.exoplayer2.source.dash.e;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import n2.t;
import o2.d0;
import o2.h0;
import o2.j0;
import o2.l;
import o2.q0;
import p2.m0;
import v0.i3;
import v0.r1;
import w0.u1;
import w1.g;
import w1.h;
import w1.k;
import w1.m;
import w1.n;
import w1.o;
import w1.p;
import x1.f;
import y1.i;
import y1.j;

/* loaded from: classes.dex */
public class c implements com.google.android.exoplayer2.source.dash.a {

    /* renamed from: a, reason: collision with root package name */
    private final j0 f4739a;

    /* renamed from: b, reason: collision with root package name */
    private final x1.b f4740b;

    /* renamed from: c, reason: collision with root package name */
    private final int[] f4741c;

    /* renamed from: d, reason: collision with root package name */
    private final int f4742d;

    /* renamed from: e, reason: collision with root package name */
    private final l f4743e;

    /* renamed from: f, reason: collision with root package name */
    private final long f4744f;

    /* renamed from: g, reason: collision with root package name */
    private final int f4745g;

    /* renamed from: h, reason: collision with root package name */
    private final e.c f4746h;

    /* renamed from: i, reason: collision with root package name */
    protected final b[] f4747i;

    /* renamed from: j, reason: collision with root package name */
    private t f4748j;

    /* renamed from: k, reason: collision with root package name */
    private y1.c f4749k;

    /* renamed from: l, reason: collision with root package name */
    private int f4750l;

    /* renamed from: m, reason: collision with root package name */
    private IOException f4751m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f4752n;

    public static final class a implements a.InterfaceC0073a {

        /* renamed from: a, reason: collision with root package name */
        private final l.a f4753a;

        /* renamed from: b, reason: collision with root package name */
        private final int f4754b;

        /* renamed from: c, reason: collision with root package name */
        private final g.a f4755c;

        public a(l.a aVar) {
            this(aVar, 1);
        }

        public a(l.a aVar, int i8) {
            this(w1.e.f18238p, aVar, i8);
        }

        public a(g.a aVar, l.a aVar2, int i8) {
            this.f4755c = aVar;
            this.f4753a = aVar2;
            this.f4754b = i8;
        }

        @Override // com.google.android.exoplayer2.source.dash.a.InterfaceC0073a
        public com.google.android.exoplayer2.source.dash.a a(j0 j0Var, y1.c cVar, x1.b bVar, int i8, int[] iArr, t tVar, int i9, long j8, boolean z8, List<r1> list, e.c cVar2, q0 q0Var, u1 u1Var) {
            l lVarA = this.f4753a.a();
            if (q0Var != null) {
                lVarA.c(q0Var);
            }
            return new c(this.f4755c, j0Var, cVar, bVar, i8, iArr, tVar, i9, lVarA, j8, this.f4754b, z8, list, cVar2, u1Var);
        }
    }

    protected static final class b {

        /* renamed from: a, reason: collision with root package name */
        final g f4756a;

        /* renamed from: b, reason: collision with root package name */
        public final j f4757b;

        /* renamed from: c, reason: collision with root package name */
        public final y1.b f4758c;

        /* renamed from: d, reason: collision with root package name */
        public final f f4759d;

        /* renamed from: e, reason: collision with root package name */
        private final long f4760e;

        /* renamed from: f, reason: collision with root package name */
        private final long f4761f;

        b(long j8, j jVar, y1.b bVar, g gVar, long j9, f fVar) {
            this.f4760e = j8;
            this.f4757b = jVar;
            this.f4758c = bVar;
            this.f4761f = j9;
            this.f4756a = gVar;
            this.f4759d = fVar;
        }

        b b(long j8, j jVar) throws u1.b {
            long jF;
            long jF2;
            f fVarL = this.f4757b.l();
            f fVarL2 = jVar.l();
            if (fVarL == null) {
                return new b(j8, jVar, this.f4758c, this.f4756a, this.f4761f, fVarL);
            }
            if (!fVarL.g()) {
                return new b(j8, jVar, this.f4758c, this.f4756a, this.f4761f, fVarL2);
            }
            long jI = fVarL.i(j8);
            if (jI == 0) {
                return new b(j8, jVar, this.f4758c, this.f4756a, this.f4761f, fVarL2);
            }
            long jH = fVarL.h();
            long jB = fVarL.b(jH);
            long j9 = (jI + jH) - 1;
            long jB2 = fVarL.b(j9) + fVarL.a(j9, j8);
            long jH2 = fVarL2.h();
            long jB3 = fVarL2.b(jH2);
            long j10 = this.f4761f;
            if (jB2 == jB3) {
                jF = j9 + 1;
            } else {
                if (jB2 < jB3) {
                    throw new u1.b();
                }
                if (jB3 < jB) {
                    jF2 = j10 - (fVarL2.f(jB, j8) - jH);
                    return new b(j8, jVar, this.f4758c, this.f4756a, jF2, fVarL2);
                }
                jF = fVarL.f(jB3, j8);
            }
            jF2 = j10 + (jF - jH2);
            return new b(j8, jVar, this.f4758c, this.f4756a, jF2, fVarL2);
        }

        b c(f fVar) {
            return new b(this.f4760e, this.f4757b, this.f4758c, this.f4756a, this.f4761f, fVar);
        }

        b d(y1.b bVar) {
            return new b(this.f4760e, this.f4757b, bVar, this.f4756a, this.f4761f, this.f4759d);
        }

        public long e(long j8) {
            return this.f4759d.c(this.f4760e, j8) + this.f4761f;
        }

        public long f() {
            return this.f4759d.h() + this.f4761f;
        }

        public long g(long j8) {
            return (e(j8) + this.f4759d.j(this.f4760e, j8)) - 1;
        }

        public long h() {
            return this.f4759d.i(this.f4760e);
        }

        public long i(long j8) {
            return k(j8) + this.f4759d.a(j8 - this.f4761f, this.f4760e);
        }

        public long j(long j8) {
            return this.f4759d.f(j8, this.f4760e) + this.f4761f;
        }

        public long k(long j8) {
            return this.f4759d.b(j8 - this.f4761f);
        }

        public i l(long j8) {
            return this.f4759d.e(j8 - this.f4761f);
        }

        public boolean m(long j8, long j9) {
            return this.f4759d.g() || j9 == -9223372036854775807L || i(j8) <= j9;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.c$c, reason: collision with other inner class name */
    protected static final class C0074c extends w1.b {

        /* renamed from: e, reason: collision with root package name */
        private final b f4762e;

        /* renamed from: f, reason: collision with root package name */
        private final long f4763f;

        public C0074c(b bVar, long j8, long j9, long j10) {
            super(j8, j9);
            this.f4762e = bVar;
            this.f4763f = j10;
        }

        @Override // w1.o
        public long a() {
            c();
            return this.f4762e.k(d());
        }

        @Override // w1.o
        public long b() {
            c();
            return this.f4762e.i(d());
        }
    }

    public c(g.a aVar, j0 j0Var, y1.c cVar, x1.b bVar, int i8, int[] iArr, t tVar, int i9, l lVar, long j8, int i10, boolean z8, List<r1> list, e.c cVar2, u1 u1Var) {
        this.f4739a = j0Var;
        this.f4749k = cVar;
        this.f4740b = bVar;
        this.f4741c = iArr;
        this.f4748j = tVar;
        this.f4742d = i9;
        this.f4743e = lVar;
        this.f4750l = i8;
        this.f4744f = j8;
        this.f4745g = i10;
        this.f4746h = cVar2;
        long jG = cVar.g(i8);
        ArrayList<j> arrayListO = o();
        this.f4747i = new b[tVar.length()];
        int i11 = 0;
        while (i11 < this.f4747i.length) {
            j jVar = arrayListO.get(tVar.d(i11));
            y1.b bVarJ = bVar.j(jVar.f19078c);
            b[] bVarArr = this.f4747i;
            if (bVarJ == null) {
                bVarJ = jVar.f19078c.get(0);
            }
            int i12 = i11;
            bVarArr[i12] = new b(jG, jVar, bVarJ, aVar.a(i9, jVar.f19077b, z8, list, cVar2, u1Var), 0L, jVar.l());
            i11 = i12 + 1;
        }
    }

    private h0.a l(t tVar, List<y1.b> list) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int length = tVar.length();
        int i8 = 0;
        for (int i9 = 0; i9 < length; i9++) {
            if (tVar.j(i9, jElapsedRealtime)) {
                i8++;
            }
        }
        int iF = x1.b.f(list);
        return new h0.a(iF, iF - this.f4740b.g(list), length, i8);
    }

    private long m(long j8, long j9) {
        if (!this.f4749k.f19030d) {
            return -9223372036854775807L;
        }
        return Math.max(0L, Math.min(n(j8), this.f4747i[0].i(this.f4747i[0].g(j8))) - j9);
    }

    private long n(long j8) {
        y1.c cVar = this.f4749k;
        long j9 = cVar.f19027a;
        if (j9 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return j8 - m0.B0(j9 + cVar.d(this.f4750l).f19063b);
    }

    private ArrayList<j> o() {
        List<y1.a> list = this.f4749k.d(this.f4750l).f19064c;
        ArrayList<j> arrayList = new ArrayList<>();
        for (int i8 : this.f4741c) {
            arrayList.addAll(list.get(i8).f19019c);
        }
        return arrayList;
    }

    private long p(b bVar, n nVar, long j8, long j9, long j10) {
        return nVar != null ? nVar.g() : m0.r(bVar.j(j8), j9, j10);
    }

    private b s(int i8) {
        b bVar = this.f4747i[i8];
        y1.b bVarJ = this.f4740b.j(bVar.f4757b.f19078c);
        if (bVarJ == null || bVarJ.equals(bVar.f4758c)) {
            return bVar;
        }
        b bVarD = bVar.d(bVarJ);
        this.f4747i[i8] = bVarD;
        return bVarD;
    }

    @Override // w1.j
    public void a() {
        for (b bVar : this.f4747i) {
            g gVar = bVar.f4756a;
            if (gVar != null) {
                gVar.a();
            }
        }
    }

    @Override // w1.j
    public void b() throws IOException {
        IOException iOException = this.f4751m;
        if (iOException != null) {
            throw iOException;
        }
        this.f4739a.b();
    }

    @Override // com.google.android.exoplayer2.source.dash.a
    public void c(t tVar) {
        this.f4748j = tVar;
    }

    @Override // w1.j
    public boolean d(w1.f fVar, boolean z8, h0.c cVar, h0 h0Var) {
        h0.b bVarD;
        if (!z8) {
            return false;
        }
        e.c cVar2 = this.f4746h;
        if (cVar2 != null && cVar2.j(fVar)) {
            return true;
        }
        if (!this.f4749k.f19030d && (fVar instanceof n)) {
            IOException iOException = cVar.f15186c;
            if ((iOException instanceof d0) && ((d0) iOException).f15152j == 404) {
                b bVar = this.f4747i[this.f4748j.b(fVar.f18259d)];
                long jH = bVar.h();
                if (jH != -1 && jH != 0) {
                    if (((n) fVar).g() > (bVar.f() + jH) - 1) {
                        this.f4752n = true;
                        return true;
                    }
                }
            }
        }
        b bVar2 = this.f4747i[this.f4748j.b(fVar.f18259d)];
        y1.b bVarJ = this.f4740b.j(bVar2.f4757b.f19078c);
        if (bVarJ != null && !bVar2.f4758c.equals(bVarJ)) {
            return true;
        }
        h0.a aVarL = l(this.f4748j, bVar2.f4757b.f19078c);
        if ((!aVarL.a(2) && !aVarL.a(1)) || (bVarD = h0Var.d(aVarL, cVar)) == null || !aVarL.a(bVarD.f15182a)) {
            return false;
        }
        int i8 = bVarD.f15182a;
        if (i8 == 2) {
            t tVar = this.f4748j;
            return tVar.i(tVar.b(fVar.f18259d), bVarD.f15183b);
        }
        if (i8 != 1) {
            return false;
        }
        this.f4740b.e(bVar2.f4758c, bVarD.f15183b);
        return true;
    }

    @Override // w1.j
    public int e(long j8, List<? extends n> list) {
        return (this.f4751m != null || this.f4748j.length() < 2) ? list.size() : this.f4748j.m(j8, list);
    }

    @Override // w1.j
    public long f(long j8, i3 i3Var) {
        for (b bVar : this.f4747i) {
            if (bVar.f4759d != null) {
                long j9 = bVar.j(j8);
                long jK = bVar.k(j9);
                long jH = bVar.h();
                return i3Var.a(j8, jK, (jK >= j8 || (jH != -1 && j9 >= (bVar.f() + jH) - 1)) ? jK : bVar.k(j9 + 1));
            }
        }
        return j8;
    }

    @Override // w1.j
    public void h(long j8, long j9, List<? extends n> list, h hVar) {
        int i8;
        int i9;
        o[] oVarArr;
        long j10;
        long j11;
        if (this.f4751m != null) {
            return;
        }
        long j12 = j9 - j8;
        long jB0 = m0.B0(this.f4749k.f19027a) + m0.B0(this.f4749k.d(this.f4750l).f19063b) + j9;
        e.c cVar = this.f4746h;
        if (cVar == null || !cVar.h(jB0)) {
            long jB02 = m0.B0(m0.a0(this.f4744f));
            long jN = n(jB02);
            n nVar = list.isEmpty() ? null : list.get(list.size() - 1);
            int length = this.f4748j.length();
            o[] oVarArr2 = new o[length];
            int i10 = 0;
            while (i10 < length) {
                b bVar = this.f4747i[i10];
                if (bVar.f4759d == null) {
                    oVarArr2[i10] = o.f18305a;
                    i8 = i10;
                    i9 = length;
                    oVarArr = oVarArr2;
                    j10 = j12;
                    j11 = jB02;
                } else {
                    long jE = bVar.e(jB02);
                    long jG = bVar.g(jB02);
                    i8 = i10;
                    i9 = length;
                    oVarArr = oVarArr2;
                    j10 = j12;
                    j11 = jB02;
                    long jP = p(bVar, nVar, j9, jE, jG);
                    if (jP < jE) {
                        oVarArr[i8] = o.f18305a;
                    } else {
                        oVarArr[i8] = new C0074c(s(i8), jP, jG, jN);
                    }
                }
                i10 = i8 + 1;
                jB02 = j11;
                oVarArr2 = oVarArr;
                length = i9;
                j12 = j10;
            }
            long j13 = j12;
            long j14 = jB02;
            this.f4748j.n(j8, j13, m(j14, j8), list, oVarArr2);
            b bVarS = s(this.f4748j.g());
            g gVar = bVarS.f4756a;
            if (gVar != null) {
                j jVar = bVarS.f4757b;
                i iVarN = gVar.c() == null ? jVar.n() : null;
                i iVarM = bVarS.f4759d == null ? jVar.m() : null;
                if (iVarN != null || iVarM != null) {
                    hVar.f18265a = q(bVarS, this.f4743e, this.f4748j.p(), this.f4748j.q(), this.f4748j.s(), iVarN, iVarM);
                    return;
                }
            }
            long j15 = bVarS.f4760e;
            boolean z8 = j15 != -9223372036854775807L;
            if (bVarS.h() == 0) {
                hVar.f18266b = z8;
                return;
            }
            long jE2 = bVarS.e(j14);
            long jG2 = bVarS.g(j14);
            long jP2 = p(bVarS, nVar, j9, jE2, jG2);
            if (jP2 < jE2) {
                this.f4751m = new u1.b();
                return;
            }
            if (jP2 > jG2 || (this.f4752n && jP2 >= jG2)) {
                hVar.f18266b = z8;
                return;
            }
            if (z8 && bVarS.k(jP2) >= j15) {
                hVar.f18266b = true;
                return;
            }
            int iMin = (int) Math.min(this.f4745g, (jG2 - jP2) + 1);
            if (j15 != -9223372036854775807L) {
                while (iMin > 1 && bVarS.k((iMin + jP2) - 1) >= j15) {
                    iMin--;
                }
            }
            hVar.f18265a = r(bVarS, this.f4743e, this.f4742d, this.f4748j.p(), this.f4748j.q(), this.f4748j.s(), jP2, iMin, list.isEmpty() ? j9 : -9223372036854775807L, jN);
        }
    }

    @Override // com.google.android.exoplayer2.source.dash.a
    public void i(y1.c cVar, int i8) {
        try {
            this.f4749k = cVar;
            this.f4750l = i8;
            long jG = cVar.g(i8);
            ArrayList<j> arrayListO = o();
            for (int i9 = 0; i9 < this.f4747i.length; i9++) {
                j jVar = arrayListO.get(this.f4748j.d(i9));
                b[] bVarArr = this.f4747i;
                bVarArr[i9] = bVarArr[i9].b(jG, jVar);
            }
        } catch (u1.b e8) {
            this.f4751m = e8;
        }
    }

    @Override // w1.j
    public void j(w1.f fVar) {
        a1.d dVarF;
        if (fVar instanceof m) {
            int iB = this.f4748j.b(((m) fVar).f18259d);
            b bVar = this.f4747i[iB];
            if (bVar.f4759d == null && (dVarF = bVar.f4756a.f()) != null) {
                this.f4747i[iB] = bVar.c(new x1.h(dVarF, bVar.f4757b.f19079d));
            }
        }
        e.c cVar = this.f4746h;
        if (cVar != null) {
            cVar.i(fVar);
        }
    }

    @Override // w1.j
    public boolean k(long j8, w1.f fVar, List<? extends n> list) {
        if (this.f4751m != null) {
            return false;
        }
        return this.f4748j.h(j8, fVar, list);
    }

    protected w1.f q(b bVar, l lVar, r1 r1Var, int i8, Object obj, i iVar, i iVar2) {
        i iVar3 = iVar;
        j jVar = bVar.f4757b;
        if (iVar3 != null) {
            i iVarA = iVar3.a(iVar2, bVar.f4758c.f19023a);
            if (iVarA != null) {
                iVar3 = iVarA;
            }
        } else {
            iVar3 = iVar2;
        }
        return new m(lVar, x1.g.a(jVar, bVar.f4758c.f19023a, iVar3, 0), r1Var, i8, obj, bVar.f4756a);
    }

    protected w1.f r(b bVar, l lVar, int i8, r1 r1Var, int i9, Object obj, long j8, int i10, long j9, long j10) {
        j jVar = bVar.f4757b;
        long jK = bVar.k(j8);
        i iVarL = bVar.l(j8);
        if (bVar.f4756a == null) {
            return new p(lVar, x1.g.a(jVar, bVar.f4758c.f19023a, iVarL, bVar.m(j8, j10) ? 0 : 8), r1Var, i9, obj, jK, bVar.i(j8), j8, i8, r1Var);
        }
        int i11 = 1;
        int i12 = 1;
        while (i11 < i10) {
            i iVarA = iVarL.a(bVar.l(i11 + j8), bVar.f4758c.f19023a);
            if (iVarA == null) {
                break;
            }
            i12++;
            i11++;
            iVarL = iVarA;
        }
        long j11 = (i12 + j8) - 1;
        long jI = bVar.i(j11);
        long j12 = bVar.f4760e;
        return new k(lVar, x1.g.a(jVar, bVar.f4758c.f19023a, iVarL, bVar.m(j11, j10) ? 0 : 8), r1Var, i9, obj, jK, jI, j9, (j12 == -9223372036854775807L || j12 > jI) ? -9223372036854775807L : j12, j8, i12, -jVar.f19079d, bVar.f4756a);
    }
}
