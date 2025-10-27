package com.google.android.exoplayer2.source.smoothstreaming;

import android.net.Uri;
import c2.a;
import com.google.android.exoplayer2.source.smoothstreaming.b;
import i1.o;
import i1.p;
import java.io.IOException;
import java.util.List;
import n2.b0;
import n2.t;
import o2.h0;
import o2.j0;
import o2.l;
import o2.q0;
import v0.i3;
import v0.r1;
import w1.e;
import w1.f;
import w1.g;
import w1.h;
import w1.k;
import w1.n;

/* loaded from: classes.dex */
public class a implements com.google.android.exoplayer2.source.smoothstreaming.b {

    /* renamed from: a, reason: collision with root package name */
    private final j0 f4845a;

    /* renamed from: b, reason: collision with root package name */
    private final int f4846b;

    /* renamed from: c, reason: collision with root package name */
    private final g[] f4847c;

    /* renamed from: d, reason: collision with root package name */
    private final l f4848d;

    /* renamed from: e, reason: collision with root package name */
    private t f4849e;

    /* renamed from: f, reason: collision with root package name */
    private c2.a f4850f;

    /* renamed from: g, reason: collision with root package name */
    private int f4851g;

    /* renamed from: h, reason: collision with root package name */
    private IOException f4852h;

    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.a$a, reason: collision with other inner class name */
    public static final class C0075a implements b.a {

        /* renamed from: a, reason: collision with root package name */
        private final l.a f4853a;

        public C0075a(l.a aVar) {
            this.f4853a = aVar;
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.b.a
        public com.google.android.exoplayer2.source.smoothstreaming.b a(j0 j0Var, c2.a aVar, int i8, t tVar, q0 q0Var) {
            l lVarA = this.f4853a.a();
            if (q0Var != null) {
                lVarA.c(q0Var);
            }
            return new a(j0Var, aVar, i8, tVar, lVarA);
        }
    }

    private static final class b extends w1.b {

        /* renamed from: e, reason: collision with root package name */
        private final a.b f4854e;

        /* renamed from: f, reason: collision with root package name */
        private final int f4855f;

        public b(a.b bVar, int i8, int i9) {
            super(i9, bVar.f3132k - 1);
            this.f4854e = bVar;
            this.f4855f = i8;
        }

        @Override // w1.o
        public long a() {
            c();
            return this.f4854e.e((int) d());
        }

        @Override // w1.o
        public long b() {
            return a() + this.f4854e.c((int) d());
        }
    }

    public a(j0 j0Var, c2.a aVar, int i8, t tVar, l lVar) {
        this.f4845a = j0Var;
        this.f4850f = aVar;
        this.f4846b = i8;
        this.f4849e = tVar;
        this.f4848d = lVar;
        a.b bVar = aVar.f3116f[i8];
        this.f4847c = new g[tVar.length()];
        int i9 = 0;
        while (i9 < this.f4847c.length) {
            int iD = tVar.d(i9);
            r1 r1Var = bVar.f3131j[iD];
            p[] pVarArr = r1Var.f17541u != null ? ((a.C0052a) p2.a.e(aVar.f3115e)).f3121c : null;
            int i10 = bVar.f3122a;
            int i11 = i9;
            this.f4847c[i11] = new e(new i1.g(3, null, new o(iD, i10, bVar.f3124c, -9223372036854775807L, aVar.f3117g, r1Var, 0, pVarArr, i10 == 2 ? 4 : 0, null, null)), bVar.f3122a, r1Var);
            i9 = i11 + 1;
        }
    }

    private static n l(r1 r1Var, l lVar, Uri uri, int i8, long j8, long j9, long j10, int i9, Object obj, g gVar) {
        return new k(lVar, new o2.p(uri), r1Var, i9, obj, j8, j9, j10, -9223372036854775807L, i8, 1, j8, gVar);
    }

    private long m(long j8) {
        c2.a aVar = this.f4850f;
        if (!aVar.f3114d) {
            return -9223372036854775807L;
        }
        a.b bVar = aVar.f3116f[this.f4846b];
        int i8 = bVar.f3132k - 1;
        return (bVar.e(i8) + bVar.c(i8)) - j8;
    }

    @Override // w1.j
    public void a() {
        for (g gVar : this.f4847c) {
            gVar.a();
        }
    }

    @Override // w1.j
    public void b() throws IOException {
        IOException iOException = this.f4852h;
        if (iOException != null) {
            throw iOException;
        }
        this.f4845a.b();
    }

    @Override // com.google.android.exoplayer2.source.smoothstreaming.b
    public void c(t tVar) {
        this.f4849e = tVar;
    }

    @Override // w1.j
    public boolean d(f fVar, boolean z8, h0.c cVar, h0 h0Var) {
        h0.b bVarD = h0Var.d(b0.c(this.f4849e), cVar);
        if (z8 && bVarD != null && bVarD.f15182a == 2) {
            t tVar = this.f4849e;
            if (tVar.i(tVar.b(fVar.f18259d), bVarD.f15183b)) {
                return true;
            }
        }
        return false;
    }

    @Override // w1.j
    public int e(long j8, List<? extends n> list) {
        return (this.f4852h != null || this.f4849e.length() < 2) ? list.size() : this.f4849e.m(j8, list);
    }

    @Override // w1.j
    public long f(long j8, i3 i3Var) {
        a.b bVar = this.f4850f.f3116f[this.f4846b];
        int iD = bVar.d(j8);
        long jE = bVar.e(iD);
        return i3Var.a(j8, jE, (jE >= j8 || iD >= bVar.f3132k + (-1)) ? jE : bVar.e(iD + 1));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    @Override // com.google.android.exoplayer2.source.smoothstreaming.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void g(c2.a r9) {
        /*
            r8 = this;
            c2.a r0 = r8.f4850f
            c2.a$b[] r0 = r0.f3116f
            int r1 = r8.f4846b
            r0 = r0[r1]
            int r2 = r0.f3132k
            c2.a$b[] r3 = r9.f3116f
            r1 = r3[r1]
            if (r2 == 0) goto L34
            int r3 = r1.f3132k
            if (r3 != 0) goto L15
            goto L34
        L15:
            int r3 = r2 + (-1)
            long r4 = r0.e(r3)
            long r6 = r0.c(r3)
            long r4 = r4 + r6
            r3 = 0
            long r6 = r1.e(r3)
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 > 0) goto L2a
            goto L34
        L2a:
            int r1 = r8.f4851g
            int r0 = r0.d(r6)
            int r1 = r1 + r0
            r8.f4851g = r1
            goto L39
        L34:
            int r0 = r8.f4851g
            int r0 = r0 + r2
            r8.f4851g = r0
        L39:
            r8.f4850f = r9
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.smoothstreaming.a.g(c2.a):void");
    }

    @Override // w1.j
    public final void h(long j8, long j9, List<? extends n> list, h hVar) {
        int iG;
        long j10 = j9;
        if (this.f4852h != null) {
            return;
        }
        a.b bVar = this.f4850f.f3116f[this.f4846b];
        if (bVar.f3132k == 0) {
            hVar.f18266b = !r4.f3114d;
            return;
        }
        if (list.isEmpty()) {
            iG = bVar.d(j10);
        } else {
            iG = (int) (list.get(list.size() - 1).g() - this.f4851g);
            if (iG < 0) {
                this.f4852h = new u1.b();
                return;
            }
        }
        if (iG >= bVar.f3132k) {
            hVar.f18266b = !this.f4850f.f3114d;
            return;
        }
        long j11 = j10 - j8;
        long jM = m(j8);
        int length = this.f4849e.length();
        w1.o[] oVarArr = new w1.o[length];
        for (int i8 = 0; i8 < length; i8++) {
            oVarArr[i8] = new b(bVar, this.f4849e.d(i8), iG);
        }
        this.f4849e.n(j8, j11, jM, list, oVarArr);
        long jE = bVar.e(iG);
        long jC = jE + bVar.c(iG);
        if (!list.isEmpty()) {
            j10 = -9223372036854775807L;
        }
        long j12 = j10;
        int i9 = iG + this.f4851g;
        int iG2 = this.f4849e.g();
        hVar.f18265a = l(this.f4849e.p(), this.f4848d, bVar.a(this.f4849e.d(iG2), iG), i9, jE, jC, j12, this.f4849e.q(), this.f4849e.s(), this.f4847c[iG2]);
    }

    @Override // w1.j
    public void j(f fVar) {
    }

    @Override // w1.j
    public boolean k(long j8, f fVar, List<? extends n> list) {
        if (this.f4852h != null) {
            return false;
        }
        return this.f4849e.h(j8, fVar, list);
    }
}
