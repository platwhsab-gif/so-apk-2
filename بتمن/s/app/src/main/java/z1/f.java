package z1;

import a2.g;
import android.net.Uri;
import android.os.SystemClock;
import android.util.Pair;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import n2.t;
import o2.p;
import o2.q0;
import p2.k0;
import p2.m0;
import u1.w0;
import v0.i3;
import v0.r1;
import w0.u1;

/* loaded from: classes.dex */
class f {

    /* renamed from: a, reason: collision with root package name */
    private final h f19232a;

    /* renamed from: b, reason: collision with root package name */
    private final o2.l f19233b;

    /* renamed from: c, reason: collision with root package name */
    private final o2.l f19234c;

    /* renamed from: d, reason: collision with root package name */
    private final r f19235d;

    /* renamed from: e, reason: collision with root package name */
    private final Uri[] f19236e;

    /* renamed from: f, reason: collision with root package name */
    private final r1[] f19237f;

    /* renamed from: g, reason: collision with root package name */
    private final a2.l f19238g;

    /* renamed from: h, reason: collision with root package name */
    private final w0 f19239h;

    /* renamed from: i, reason: collision with root package name */
    private final List<r1> f19240i;

    /* renamed from: k, reason: collision with root package name */
    private final u1 f19242k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f19243l;

    /* renamed from: n, reason: collision with root package name */
    private IOException f19245n;

    /* renamed from: o, reason: collision with root package name */
    private Uri f19246o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f19247p;

    /* renamed from: q, reason: collision with root package name */
    private t f19248q;

    /* renamed from: s, reason: collision with root package name */
    private boolean f19250s;

    /* renamed from: j, reason: collision with root package name */
    private final z1.e f19241j = new z1.e(4);

    /* renamed from: m, reason: collision with root package name */
    private byte[] f19244m = m0.f15864f;

    /* renamed from: r, reason: collision with root package name */
    private long f19249r = -9223372036854775807L;

    private static final class a extends w1.l {

        /* renamed from: l, reason: collision with root package name */
        private byte[] f19251l;

        public a(o2.l lVar, o2.p pVar, r1 r1Var, int i8, Object obj, byte[] bArr) {
            super(lVar, pVar, 3, r1Var, i8, obj, bArr);
        }

        @Override // w1.l
        protected void g(byte[] bArr, int i8) {
            this.f19251l = Arrays.copyOf(bArr, i8);
        }

        public byte[] j() {
            return this.f19251l;
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public w1.f f19252a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f19253b;

        /* renamed from: c, reason: collision with root package name */
        public Uri f19254c;

        public b() {
            a();
        }

        public void a() {
            this.f19252a = null;
            this.f19253b = false;
            this.f19254c = null;
        }
    }

    static final class c extends w1.b {

        /* renamed from: e, reason: collision with root package name */
        private final List<g.e> f19255e;

        /* renamed from: f, reason: collision with root package name */
        private final long f19256f;

        /* renamed from: g, reason: collision with root package name */
        private final String f19257g;

        public c(String str, long j8, List<g.e> list) {
            super(0L, list.size() - 1);
            this.f19257g = str;
            this.f19256f = j8;
            this.f19255e = list;
        }

        @Override // w1.o
        public long a() {
            c();
            return this.f19256f + this.f19255e.get((int) d()).f275k;
        }

        @Override // w1.o
        public long b() {
            c();
            g.e eVar = this.f19255e.get((int) d());
            return this.f19256f + eVar.f275k + eVar.f273i;
        }
    }

    private static final class d extends n2.c {

        /* renamed from: h, reason: collision with root package name */
        private int f19258h;

        public d(w0 w0Var, int[] iArr) {
            super(w0Var, iArr);
            this.f19258h = b(w0Var.b(iArr[0]));
        }

        @Override // n2.t
        public int g() {
            return this.f19258h;
        }

        @Override // n2.t
        public void n(long j8, long j9, long j10, List<? extends w1.n> list, w1.o[] oVarArr) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (j(this.f19258h, jElapsedRealtime)) {
                for (int i8 = this.f14910b - 1; i8 >= 0; i8--) {
                    if (!j(i8, jElapsedRealtime)) {
                        this.f19258h = i8;
                        return;
                    }
                }
                throw new IllegalStateException();
            }
        }

        @Override // n2.t
        public int q() {
            return 0;
        }

        @Override // n2.t
        public Object s() {
            return null;
        }
    }

    static final class e {

        /* renamed from: a, reason: collision with root package name */
        public final g.e f19259a;

        /* renamed from: b, reason: collision with root package name */
        public final long f19260b;

        /* renamed from: c, reason: collision with root package name */
        public final int f19261c;

        /* renamed from: d, reason: collision with root package name */
        public final boolean f19262d;

        public e(g.e eVar, long j8, int i8) {
            this.f19259a = eVar;
            this.f19260b = j8;
            this.f19261c = i8;
            this.f19262d = (eVar instanceof g.b) && ((g.b) eVar).f265s;
        }
    }

    public f(h hVar, a2.l lVar, Uri[] uriArr, r1[] r1VarArr, g gVar, q0 q0Var, r rVar, List<r1> list, u1 u1Var) {
        this.f19232a = hVar;
        this.f19238g = lVar;
        this.f19236e = uriArr;
        this.f19237f = r1VarArr;
        this.f19235d = rVar;
        this.f19240i = list;
        this.f19242k = u1Var;
        o2.l lVarA = gVar.a(1);
        this.f19233b = lVarA;
        if (q0Var != null) {
            lVarA.c(q0Var);
        }
        this.f19234c = gVar.a(3);
        this.f19239h = new w0(r1VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i8 = 0; i8 < uriArr.length; i8++) {
            if ((r1VarArr[i8].f17531k & 16384) == 0) {
                arrayList.add(Integer.valueOf(i8));
            }
        }
        this.f19248q = new d(this.f19239h, u2.d.k(arrayList));
    }

    private static Uri d(a2.g gVar, g.e eVar) {
        String str;
        if (eVar == null || (str = eVar.f277m) == null) {
            return null;
        }
        return k0.e(gVar.f308a, str);
    }

    private Pair<Long, Integer> f(i iVar, boolean z8, a2.g gVar, long j8, long j9) {
        if (iVar != null && !z8) {
            if (!iVar.h()) {
                return new Pair<>(Long.valueOf(iVar.f18304j), Integer.valueOf(iVar.f19268o));
            }
            Long lValueOf = Long.valueOf(iVar.f19268o == -1 ? iVar.g() : iVar.f18304j);
            int i8 = iVar.f19268o;
            return new Pair<>(lValueOf, Integer.valueOf(i8 != -1 ? i8 + 1 : -1));
        }
        long j10 = gVar.f262u + j8;
        if (iVar != null && !this.f19247p) {
            j9 = iVar.f18262g;
        }
        if (!gVar.f256o && j9 >= j10) {
            return new Pair<>(Long.valueOf(gVar.f252k + gVar.f259r.size()), -1);
        }
        long j11 = j9 - j8;
        int i9 = 0;
        int iF = m0.f(gVar.f259r, Long.valueOf(j11), true, !this.f19238g.g() || iVar == null);
        long j12 = iF + gVar.f252k;
        if (iF >= 0) {
            g.d dVar = gVar.f259r.get(iF);
            List<g.b> list = j11 < dVar.f275k + dVar.f273i ? dVar.f270s : gVar.f260s;
            while (true) {
                if (i9 >= list.size()) {
                    break;
                }
                g.b bVar = list.get(i9);
                if (j11 >= bVar.f275k + bVar.f273i) {
                    i9++;
                } else if (bVar.f264r) {
                    j12 += list == gVar.f260s ? 1L : 0L;
                    i = i9;
                }
            }
        }
        return new Pair<>(Long.valueOf(j12), Integer.valueOf(i));
    }

    private static e g(a2.g gVar, long j8, int i8) {
        int i9 = (int) (j8 - gVar.f252k);
        if (i9 == gVar.f259r.size()) {
            if (i8 == -1) {
                i8 = 0;
            }
            if (i8 < gVar.f260s.size()) {
                return new e(gVar.f260s.get(i8), j8, i8);
            }
            return null;
        }
        g.d dVar = gVar.f259r.get(i9);
        if (i8 == -1) {
            return new e(dVar, j8, -1);
        }
        if (i8 < dVar.f270s.size()) {
            return new e(dVar.f270s.get(i8), j8, i8);
        }
        int i10 = i9 + 1;
        if (i10 < gVar.f259r.size()) {
            return new e(gVar.f259r.get(i10), j8 + 1, -1);
        }
        if (gVar.f260s.isEmpty()) {
            return null;
        }
        return new e(gVar.f260s.get(0), j8 + 1, 0);
    }

    static List<g.e> i(a2.g gVar, long j8, int i8) {
        int i9 = (int) (j8 - gVar.f252k);
        if (i9 < 0 || gVar.f259r.size() < i9) {
            return com.google.common.collect.q.r();
        }
        ArrayList arrayList = new ArrayList();
        if (i9 < gVar.f259r.size()) {
            if (i8 != -1) {
                g.d dVar = gVar.f259r.get(i9);
                if (i8 == 0) {
                    arrayList.add(dVar);
                } else if (i8 < dVar.f270s.size()) {
                    List<g.b> list = dVar.f270s;
                    arrayList.addAll(list.subList(i8, list.size()));
                }
                i9++;
            }
            List<g.d> list2 = gVar.f259r;
            arrayList.addAll(list2.subList(i9, list2.size()));
            i8 = 0;
        }
        if (gVar.f255n != -9223372036854775807L) {
            int i10 = i8 != -1 ? i8 : 0;
            if (i10 < gVar.f260s.size()) {
                List<g.b> list3 = gVar.f260s;
                arrayList.addAll(list3.subList(i10, list3.size()));
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    private w1.f l(Uri uri, int i8) {
        if (uri == null) {
            return null;
        }
        byte[] bArrC = this.f19241j.c(uri);
        if (bArrC != null) {
            this.f19241j.b(uri, bArrC);
            return null;
        }
        return new a(this.f19234c, new p.b().i(uri).b(1).a(), this.f19237f[i8], this.f19248q.q(), this.f19248q.s(), this.f19244m);
    }

    private long s(long j8) {
        long j9 = this.f19249r;
        if (j9 != -9223372036854775807L) {
            return j9 - j8;
        }
        return -9223372036854775807L;
    }

    private void w(a2.g gVar) {
        this.f19249r = gVar.f256o ? -9223372036854775807L : gVar.e() - this.f19238g.e();
    }

    public w1.o[] a(i iVar, long j8) {
        int i8;
        int iC = iVar == null ? -1 : this.f19239h.c(iVar.f18259d);
        int length = this.f19248q.length();
        w1.o[] oVarArr = new w1.o[length];
        boolean z8 = false;
        int i9 = 0;
        while (i9 < length) {
            int iD = this.f19248q.d(i9);
            Uri uri = this.f19236e[iD];
            if (this.f19238g.b(uri)) {
                a2.g gVarL = this.f19238g.l(uri, z8);
                p2.a.e(gVarL);
                long jE = gVarL.f249h - this.f19238g.e();
                i8 = i9;
                Pair<Long, Integer> pairF = f(iVar, iD != iC, gVarL, jE, j8);
                oVarArr[i8] = new c(gVarL.f308a, jE, i(gVarL, ((Long) pairF.first).longValue(), ((Integer) pairF.second).intValue()));
            } else {
                oVarArr[i9] = w1.o.f18305a;
                i8 = i9;
            }
            i9 = i8 + 1;
            z8 = false;
        }
        return oVarArr;
    }

    public long b(long j8, i3 i3Var) {
        int iG = this.f19248q.g();
        Uri[] uriArr = this.f19236e;
        a2.g gVarL = (iG >= uriArr.length || iG == -1) ? null : this.f19238g.l(uriArr[this.f19248q.o()], true);
        if (gVarL == null || gVarL.f259r.isEmpty() || !gVarL.f310c) {
            return j8;
        }
        long jE = gVarL.f249h - this.f19238g.e();
        long j9 = j8 - jE;
        int iF = m0.f(gVarL.f259r, Long.valueOf(j9), true, true);
        long j10 = gVarL.f259r.get(iF).f275k;
        return i3Var.a(j9, j10, iF != gVarL.f259r.size() - 1 ? gVarL.f259r.get(iF + 1).f275k : j10) + jE;
    }

    public int c(i iVar) {
        if (iVar.f19268o == -1) {
            return 1;
        }
        a2.g gVar = (a2.g) p2.a.e(this.f19238g.l(this.f19236e[this.f19239h.c(iVar.f18259d)], false));
        int i8 = (int) (iVar.f18304j - gVar.f252k);
        if (i8 < 0) {
            return 1;
        }
        List<g.b> list = i8 < gVar.f259r.size() ? gVar.f259r.get(i8).f270s : gVar.f260s;
        if (iVar.f19268o >= list.size()) {
            return 2;
        }
        g.b bVar = list.get(iVar.f19268o);
        if (bVar.f265s) {
            return 0;
        }
        return m0.c(Uri.parse(k0.d(gVar.f308a, bVar.f271g)), iVar.f18257b.f15246a) ? 1 : 2;
    }

    public void e(long j8, long j9, List<i> list, boolean z8, b bVar) {
        a2.g gVar;
        long jE;
        Uri uri;
        int i8;
        i iVar = list.isEmpty() ? null : (i) com.google.common.collect.t.c(list);
        int iC = iVar == null ? -1 : this.f19239h.c(iVar.f18259d);
        long jMax = j9 - j8;
        long jS = s(j8);
        if (iVar != null && !this.f19247p) {
            long jD = iVar.d();
            jMax = Math.max(0L, jMax - jD);
            if (jS != -9223372036854775807L) {
                jS = Math.max(0L, jS - jD);
            }
        }
        this.f19248q.n(j8, jMax, jS, list, a(iVar, j9));
        int iO = this.f19248q.o();
        boolean z9 = iC != iO;
        Uri uri2 = this.f19236e[iO];
        if (!this.f19238g.b(uri2)) {
            bVar.f19254c = uri2;
            this.f19250s &= uri2.equals(this.f19246o);
            this.f19246o = uri2;
            return;
        }
        a2.g gVarL = this.f19238g.l(uri2, true);
        p2.a.e(gVarL);
        this.f19247p = gVarL.f310c;
        w(gVarL);
        long jE2 = gVarL.f249h - this.f19238g.e();
        Pair<Long, Integer> pairF = f(iVar, z9, gVarL, jE2, j9);
        long jLongValue = ((Long) pairF.first).longValue();
        int iIntValue = ((Integer) pairF.second).intValue();
        if (jLongValue >= gVarL.f252k || iVar == null || !z9) {
            gVar = gVarL;
            jE = jE2;
            uri = uri2;
            i8 = iO;
        } else {
            Uri uri3 = this.f19236e[iC];
            a2.g gVarL2 = this.f19238g.l(uri3, true);
            p2.a.e(gVarL2);
            jE = gVarL2.f249h - this.f19238g.e();
            Pair<Long, Integer> pairF2 = f(iVar, false, gVarL2, jE, j9);
            jLongValue = ((Long) pairF2.first).longValue();
            iIntValue = ((Integer) pairF2.second).intValue();
            i8 = iC;
            uri = uri3;
            gVar = gVarL2;
        }
        if (jLongValue < gVar.f252k) {
            this.f19245n = new u1.b();
            return;
        }
        e eVarG = g(gVar, jLongValue, iIntValue);
        if (eVarG == null) {
            if (!gVar.f256o) {
                bVar.f19254c = uri;
                this.f19250s &= uri.equals(this.f19246o);
                this.f19246o = uri;
                return;
            } else {
                if (z8 || gVar.f259r.isEmpty()) {
                    bVar.f19253b = true;
                    return;
                }
                eVarG = new e((g.e) com.google.common.collect.t.c(gVar.f259r), (gVar.f252k + gVar.f259r.size()) - 1, -1);
            }
        }
        this.f19250s = false;
        this.f19246o = null;
        Uri uriD = d(gVar, eVarG.f19259a.f272h);
        w1.f fVarL = l(uriD, i8);
        bVar.f19252a = fVarL;
        if (fVarL != null) {
            return;
        }
        Uri uriD2 = d(gVar, eVarG.f19259a);
        w1.f fVarL2 = l(uriD2, i8);
        bVar.f19252a = fVarL2;
        if (fVarL2 != null) {
            return;
        }
        boolean zW = i.w(iVar, uri, gVar, eVarG, jE);
        if (zW && eVarG.f19262d) {
            return;
        }
        bVar.f19252a = i.j(this.f19232a, this.f19233b, this.f19237f[i8], jE, gVar, eVarG, uri, this.f19240i, this.f19248q.q(), this.f19248q.s(), this.f19243l, this.f19235d, iVar, this.f19241j.a(uriD2), this.f19241j.a(uriD), zW, this.f19242k);
    }

    public int h(long j8, List<? extends w1.n> list) {
        return (this.f19245n != null || this.f19248q.length() < 2) ? list.size() : this.f19248q.m(j8, list);
    }

    public w0 j() {
        return this.f19239h;
    }

    public t k() {
        return this.f19248q;
    }

    public boolean m(w1.f fVar, long j8) {
        t tVar = this.f19248q;
        return tVar.i(tVar.e(this.f19239h.c(fVar.f18259d)), j8);
    }

    public void n() throws IOException {
        IOException iOException = this.f19245n;
        if (iOException != null) {
            throw iOException;
        }
        Uri uri = this.f19246o;
        if (uri == null || !this.f19250s) {
            return;
        }
        this.f19238g.c(uri);
    }

    public boolean o(Uri uri) {
        return m0.s(this.f19236e, uri);
    }

    public void p(w1.f fVar) {
        if (fVar instanceof a) {
            a aVar = (a) fVar;
            this.f19244m = aVar.h();
            this.f19241j.b(aVar.f18257b.f15246a, (byte[]) p2.a.e(aVar.j()));
        }
    }

    public boolean q(Uri uri, long j8) {
        int iE;
        int i8 = 0;
        while (true) {
            Uri[] uriArr = this.f19236e;
            if (i8 >= uriArr.length) {
                i8 = -1;
                break;
            }
            if (uriArr[i8].equals(uri)) {
                break;
            }
            i8++;
        }
        if (i8 == -1 || (iE = this.f19248q.e(i8)) == -1) {
            return true;
        }
        this.f19250s |= uri.equals(this.f19246o);
        return j8 == -9223372036854775807L || (this.f19248q.i(iE, j8) && this.f19238g.i(uri, j8));
    }

    public void r() {
        this.f19245n = null;
    }

    public void t(boolean z8) {
        this.f19243l = z8;
    }

    public void u(t tVar) {
        this.f19248q = tVar;
    }

    public boolean v(long j8, w1.f fVar, List<? extends w1.n> list) {
        if (this.f19245n != null) {
            return false;
        }
        return this.f19248q.h(j8, fVar, list);
    }
}
