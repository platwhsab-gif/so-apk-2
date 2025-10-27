package w1;

import com.google.android.exoplayer2.drm.k;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import o2.h0;
import o2.i0;
import p2.m0;
import p2.r;
import u1.e0;
import u1.o0;
import u1.p0;
import u1.q;
import u1.q0;
import u1.t;
import v0.i3;
import v0.r1;
import v0.s1;
import w1.j;

/* loaded from: classes.dex */
public class i<T extends j> implements p0, q0, i0.b<f>, i0.f {
    private int A;
    private w1.a B;
    boolean C;

    /* renamed from: g, reason: collision with root package name */
    public final int f18267g;

    /* renamed from: h, reason: collision with root package name */
    private final int[] f18268h;

    /* renamed from: i, reason: collision with root package name */
    private final r1[] f18269i;

    /* renamed from: j, reason: collision with root package name */
    private final boolean[] f18270j;

    /* renamed from: k, reason: collision with root package name */
    private final T f18271k;

    /* renamed from: l, reason: collision with root package name */
    private final q0.a<i<T>> f18272l;

    /* renamed from: m, reason: collision with root package name */
    private final e0.a f18273m;

    /* renamed from: n, reason: collision with root package name */
    private final h0 f18274n;

    /* renamed from: o, reason: collision with root package name */
    private final i0 f18275o;

    /* renamed from: p, reason: collision with root package name */
    private final h f18276p;

    /* renamed from: q, reason: collision with root package name */
    private final ArrayList<w1.a> f18277q;

    /* renamed from: r, reason: collision with root package name */
    private final List<w1.a> f18278r;

    /* renamed from: s, reason: collision with root package name */
    private final o0 f18279s;

    /* renamed from: t, reason: collision with root package name */
    private final o0[] f18280t;

    /* renamed from: u, reason: collision with root package name */
    private final c f18281u;

    /* renamed from: v, reason: collision with root package name */
    private f f18282v;

    /* renamed from: w, reason: collision with root package name */
    private r1 f18283w;

    /* renamed from: x, reason: collision with root package name */
    private b<T> f18284x;

    /* renamed from: y, reason: collision with root package name */
    private long f18285y;

    /* renamed from: z, reason: collision with root package name */
    private long f18286z;

    public final class a implements p0 {

        /* renamed from: g, reason: collision with root package name */
        public final i<T> f18287g;

        /* renamed from: h, reason: collision with root package name */
        private final o0 f18288h;

        /* renamed from: i, reason: collision with root package name */
        private final int f18289i;

        /* renamed from: j, reason: collision with root package name */
        private boolean f18290j;

        public a(i<T> iVar, o0 o0Var, int i8) {
            this.f18287g = iVar;
            this.f18288h = o0Var;
            this.f18289i = i8;
        }

        private void a() {
            if (this.f18290j) {
                return;
            }
            i.this.f18273m.i(i.this.f18268h[this.f18289i], i.this.f18269i[this.f18289i], 0, null, i.this.f18286z);
            this.f18290j = true;
        }

        @Override // u1.p0
        public boolean F() {
            return !i.this.I() && this.f18288h.K(i.this.C);
        }

        @Override // u1.p0
        public void b() {
        }

        public void c() {
            p2.a.f(i.this.f18270j[this.f18289i]);
            i.this.f18270j[this.f18289i] = false;
        }

        @Override // u1.p0
        public int d(long j8) {
            if (i.this.I()) {
                return 0;
            }
            int iE = this.f18288h.E(j8, i.this.C);
            if (i.this.B != null) {
                iE = Math.min(iE, i.this.B.i(this.f18289i + 1) - this.f18288h.C());
            }
            this.f18288h.e0(iE);
            if (iE > 0) {
                a();
            }
            return iE;
        }

        @Override // u1.p0
        public int j(s1 s1Var, y0.g gVar, int i8) {
            if (i.this.I()) {
                return -3;
            }
            if (i.this.B != null && i.this.B.i(this.f18289i + 1) <= this.f18288h.C()) {
                return -3;
            }
            a();
            return this.f18288h.S(s1Var, gVar, i8, i.this.C);
        }
    }

    public interface b<T extends j> {
        void d(i<T> iVar);
    }

    public i(int i8, int[] iArr, r1[] r1VarArr, T t8, q0.a<i<T>> aVar, o2.b bVar, long j8, com.google.android.exoplayer2.drm.l lVar, k.a aVar2, h0 h0Var, e0.a aVar3) {
        this.f18267g = i8;
        int i9 = 0;
        iArr = iArr == null ? new int[0] : iArr;
        this.f18268h = iArr;
        this.f18269i = r1VarArr == null ? new r1[0] : r1VarArr;
        this.f18271k = t8;
        this.f18272l = aVar;
        this.f18273m = aVar3;
        this.f18274n = h0Var;
        this.f18275o = new i0("ChunkSampleStream");
        this.f18276p = new h();
        ArrayList<w1.a> arrayList = new ArrayList<>();
        this.f18277q = arrayList;
        this.f18278r = Collections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.f18280t = new o0[length];
        this.f18270j = new boolean[length];
        int i10 = length + 1;
        int[] iArr2 = new int[i10];
        o0[] o0VarArr = new o0[i10];
        o0 o0VarK = o0.k(bVar, lVar, aVar2);
        this.f18279s = o0VarK;
        iArr2[0] = i8;
        o0VarArr[0] = o0VarK;
        while (i9 < length) {
            o0 o0VarL = o0.l(bVar);
            this.f18280t[i9] = o0VarL;
            int i11 = i9 + 1;
            o0VarArr[i11] = o0VarL;
            iArr2[i11] = this.f18268h[i9];
            i9 = i11;
        }
        this.f18281u = new c(iArr2, o0VarArr);
        this.f18285y = j8;
        this.f18286z = j8;
    }

    private void A(int i8) {
        int iMin = Math.min(O(i8, 0), this.A);
        if (iMin > 0) {
            m0.M0(this.f18277q, 0, iMin);
            this.A -= iMin;
        }
    }

    private void B(int i8) {
        p2.a.f(!this.f18275o.j());
        int size = this.f18277q.size();
        while (true) {
            if (i8 >= size) {
                i8 = -1;
                break;
            } else if (!G(i8)) {
                break;
            } else {
                i8++;
            }
        }
        if (i8 == -1) {
            return;
        }
        long j8 = E().f18263h;
        w1.a aVarC = C(i8);
        if (this.f18277q.isEmpty()) {
            this.f18285y = this.f18286z;
        }
        this.C = false;
        this.f18273m.D(this.f18267g, aVarC.f18262g, j8);
    }

    private w1.a C(int i8) {
        w1.a aVar = this.f18277q.get(i8);
        ArrayList<w1.a> arrayList = this.f18277q;
        m0.M0(arrayList, i8, arrayList.size());
        this.A = Math.max(this.A, this.f18277q.size());
        o0 o0Var = this.f18279s;
        int i9 = 0;
        while (true) {
            o0Var.u(aVar.i(i9));
            o0[] o0VarArr = this.f18280t;
            if (i9 >= o0VarArr.length) {
                return aVar;
            }
            o0Var = o0VarArr[i9];
            i9++;
        }
    }

    private w1.a E() {
        return this.f18277q.get(r0.size() - 1);
    }

    private boolean G(int i8) {
        int iC;
        w1.a aVar = this.f18277q.get(i8);
        if (this.f18279s.C() > aVar.i(0)) {
            return true;
        }
        int i9 = 0;
        do {
            o0[] o0VarArr = this.f18280t;
            if (i9 >= o0VarArr.length) {
                return false;
            }
            iC = o0VarArr[i9].C();
            i9++;
        } while (iC <= aVar.i(i9));
        return true;
    }

    private boolean H(f fVar) {
        return fVar instanceof w1.a;
    }

    private void J() {
        int iO = O(this.f18279s.C(), this.A - 1);
        while (true) {
            int i8 = this.A;
            if (i8 > iO) {
                return;
            }
            this.A = i8 + 1;
            K(i8);
        }
    }

    private void K(int i8) {
        w1.a aVar = this.f18277q.get(i8);
        r1 r1Var = aVar.f18259d;
        if (!r1Var.equals(this.f18283w)) {
            this.f18273m.i(this.f18267g, r1Var, aVar.f18260e, aVar.f18261f, aVar.f18262g);
        }
        this.f18283w = r1Var;
    }

    private int O(int i8, int i9) {
        do {
            i9++;
            if (i9 >= this.f18277q.size()) {
                return this.f18277q.size() - 1;
            }
        } while (this.f18277q.get(i9).i(0) <= i8);
        return i9 - 1;
    }

    private void R() {
        this.f18279s.V();
        for (o0 o0Var : this.f18280t) {
            o0Var.V();
        }
    }

    public T D() {
        return this.f18271k;
    }

    @Override // u1.p0
    public boolean F() {
        return !I() && this.f18279s.K(this.C);
    }

    boolean I() {
        return this.f18285y != -9223372036854775807L;
    }

    @Override // o2.i0.b
    /* renamed from: L, reason: merged with bridge method [inline-methods] */
    public void r(f fVar, long j8, long j9, boolean z8) {
        this.f18282v = null;
        this.B = null;
        q qVar = new q(fVar.f18256a, fVar.f18257b, fVar.f(), fVar.e(), j8, j9, fVar.b());
        this.f18274n.b(fVar.f18256a);
        this.f18273m.r(qVar, fVar.f18258c, this.f18267g, fVar.f18259d, fVar.f18260e, fVar.f18261f, fVar.f18262g, fVar.f18263h);
        if (z8) {
            return;
        }
        if (I()) {
            R();
        } else if (H(fVar)) {
            C(this.f18277q.size() - 1);
            if (this.f18277q.isEmpty()) {
                this.f18285y = this.f18286z;
            }
        }
        this.f18272l.h(this);
    }

    @Override // o2.i0.b
    /* renamed from: M, reason: merged with bridge method [inline-methods] */
    public void m(f fVar, long j8, long j9) {
        this.f18282v = null;
        this.f18271k.j(fVar);
        q qVar = new q(fVar.f18256a, fVar.f18257b, fVar.f(), fVar.e(), j8, j9, fVar.b());
        this.f18274n.b(fVar.f18256a);
        this.f18273m.u(qVar, fVar.f18258c, this.f18267g, fVar.f18259d, fVar.f18260e, fVar.f18261f, fVar.f18262g, fVar.f18263h);
        this.f18272l.h(this);
    }

    @Override // o2.i0.b
    /* renamed from: N, reason: merged with bridge method [inline-methods] */
    public i0.c t(f fVar, long j8, long j9, IOException iOException, int i8) {
        i0.c cVarH;
        long jB = fVar.b();
        boolean zH = H(fVar);
        int size = this.f18277q.size() - 1;
        boolean z8 = (jB != 0 && zH && G(size)) ? false : true;
        q qVar = new q(fVar.f18256a, fVar.f18257b, fVar.f(), fVar.e(), j8, j9, jB);
        h0.c cVar = new h0.c(qVar, new t(fVar.f18258c, this.f18267g, fVar.f18259d, fVar.f18260e, fVar.f18261f, m0.Y0(fVar.f18262g), m0.Y0(fVar.f18263h)), iOException, i8);
        if (!this.f18271k.d(fVar, z8, cVar, this.f18274n)) {
            cVarH = null;
        } else if (z8) {
            cVarH = i0.f15190f;
            if (zH) {
                p2.a.f(C(size) == fVar);
                if (this.f18277q.isEmpty()) {
                    this.f18285y = this.f18286z;
                }
            }
        } else {
            r.i("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
            cVarH = null;
        }
        if (cVarH == null) {
            long jA = this.f18274n.a(cVar);
            cVarH = jA != -9223372036854775807L ? i0.h(false, jA) : i0.f15191g;
        }
        boolean z9 = !cVarH.c();
        this.f18273m.w(qVar, fVar.f18258c, this.f18267g, fVar.f18259d, fVar.f18260e, fVar.f18261f, fVar.f18262g, fVar.f18263h, iOException, z9);
        if (z9) {
            this.f18282v = null;
            this.f18274n.b(fVar.f18256a);
            this.f18272l.h(this);
        }
        return cVarH;
    }

    public void P() {
        Q(null);
    }

    public void Q(b<T> bVar) {
        this.f18284x = bVar;
        this.f18279s.R();
        for (o0 o0Var : this.f18280t) {
            o0Var.R();
        }
        this.f18275o.m(this);
    }

    public void S(long j8) {
        boolean Z;
        this.f18286z = j8;
        if (I()) {
            this.f18285y = j8;
            return;
        }
        w1.a aVar = null;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            if (i9 >= this.f18277q.size()) {
                break;
            }
            w1.a aVar2 = this.f18277q.get(i9);
            long j9 = aVar2.f18262g;
            if (j9 == j8 && aVar2.f18228k == -9223372036854775807L) {
                aVar = aVar2;
                break;
            } else if (j9 > j8) {
                break;
            } else {
                i9++;
            }
        }
        if (aVar != null) {
            Z = this.f18279s.Y(aVar.i(0));
        } else {
            Z = this.f18279s.Z(j8, j8 < a());
        }
        if (Z) {
            this.A = O(this.f18279s.C(), 0);
            o0[] o0VarArr = this.f18280t;
            int length = o0VarArr.length;
            while (i8 < length) {
                o0VarArr[i8].Z(j8, true);
                i8++;
            }
            return;
        }
        this.f18285y = j8;
        this.C = false;
        this.f18277q.clear();
        this.A = 0;
        if (!this.f18275o.j()) {
            this.f18275o.g();
            R();
            return;
        }
        this.f18279s.r();
        o0[] o0VarArr2 = this.f18280t;
        int length2 = o0VarArr2.length;
        while (i8 < length2) {
            o0VarArr2[i8].r();
            i8++;
        }
        this.f18275o.f();
    }

    public i<T>.a T(long j8, int i8) {
        for (int i9 = 0; i9 < this.f18280t.length; i9++) {
            if (this.f18268h[i9] == i8) {
                p2.a.f(!this.f18270j[i9]);
                this.f18270j[i9] = true;
                this.f18280t[i9].Z(j8, true);
                return new a(this, this.f18280t[i9], i9);
            }
        }
        throw new IllegalStateException();
    }

    @Override // u1.q0
    public long a() {
        if (I()) {
            return this.f18285y;
        }
        if (this.C) {
            return Long.MIN_VALUE;
        }
        return E().f18263h;
    }

    @Override // u1.p0
    public void b() throws IOException {
        this.f18275o.b();
        this.f18279s.N();
        if (this.f18275o.j()) {
            return;
        }
        this.f18271k.b();
    }

    @Override // u1.q0
    public boolean c(long j8) {
        List<w1.a> listEmptyList;
        long j9;
        if (this.C || this.f18275o.j() || this.f18275o.i()) {
            return false;
        }
        boolean zI = I();
        if (zI) {
            listEmptyList = Collections.emptyList();
            j9 = this.f18285y;
        } else {
            listEmptyList = this.f18278r;
            j9 = E().f18263h;
        }
        this.f18271k.h(j8, j9, listEmptyList, this.f18276p);
        h hVar = this.f18276p;
        boolean z8 = hVar.f18266b;
        f fVar = hVar.f18265a;
        hVar.a();
        if (z8) {
            this.f18285y = -9223372036854775807L;
            this.C = true;
            return true;
        }
        if (fVar == null) {
            return false;
        }
        this.f18282v = fVar;
        if (H(fVar)) {
            w1.a aVar = (w1.a) fVar;
            if (zI) {
                long j10 = aVar.f18262g;
                long j11 = this.f18285y;
                if (j10 != j11) {
                    this.f18279s.b0(j11);
                    for (o0 o0Var : this.f18280t) {
                        o0Var.b0(this.f18285y);
                    }
                }
                this.f18285y = -9223372036854775807L;
            }
            aVar.k(this.f18281u);
            this.f18277q.add(aVar);
        } else if (fVar instanceof m) {
            ((m) fVar).g(this.f18281u);
        }
        this.f18273m.A(new q(fVar.f18256a, fVar.f18257b, this.f18275o.n(fVar, this, this.f18274n.c(fVar.f18258c))), fVar.f18258c, this.f18267g, fVar.f18259d, fVar.f18260e, fVar.f18261f, fVar.f18262g, fVar.f18263h);
        return true;
    }

    @Override // u1.p0
    public int d(long j8) {
        if (I()) {
            return 0;
        }
        int iE = this.f18279s.E(j8, this.C);
        w1.a aVar = this.B;
        if (aVar != null) {
            iE = Math.min(iE, aVar.i(0) - this.f18279s.C());
        }
        this.f18279s.e0(iE);
        J();
        return iE;
    }

    @Override // u1.q0
    public long e() {
        if (this.C) {
            return Long.MIN_VALUE;
        }
        if (I()) {
            return this.f18285y;
        }
        long jMax = this.f18286z;
        w1.a aVarE = E();
        if (!aVarE.h()) {
            if (this.f18277q.size() > 1) {
                aVarE = this.f18277q.get(r2.size() - 2);
            } else {
                aVarE = null;
            }
        }
        if (aVarE != null) {
            jMax = Math.max(jMax, aVarE.f18263h);
        }
        return Math.max(jMax, this.f18279s.z());
    }

    public long f(long j8, i3 i3Var) {
        return this.f18271k.f(j8, i3Var);
    }

    @Override // u1.q0
    public void g(long j8) {
        if (this.f18275o.i() || I()) {
            return;
        }
        if (!this.f18275o.j()) {
            int iE = this.f18271k.e(j8, this.f18278r);
            if (iE < this.f18277q.size()) {
                B(iE);
                return;
            }
            return;
        }
        f fVar = (f) p2.a.e(this.f18282v);
        if (!(H(fVar) && G(this.f18277q.size() - 1)) && this.f18271k.k(j8, fVar, this.f18278r)) {
            this.f18275o.f();
            if (H(fVar)) {
                this.B = (w1.a) fVar;
            }
        }
    }

    @Override // o2.i0.f
    public void h() {
        this.f18279s.T();
        for (o0 o0Var : this.f18280t) {
            o0Var.T();
        }
        this.f18271k.a();
        b<T> bVar = this.f18284x;
        if (bVar != null) {
            bVar.d(this);
        }
    }

    @Override // u1.p0
    public int j(s1 s1Var, y0.g gVar, int i8) {
        if (I()) {
            return -3;
        }
        w1.a aVar = this.B;
        if (aVar != null && aVar.i(0) <= this.f18279s.C()) {
            return -3;
        }
        J();
        return this.f18279s.S(s1Var, gVar, i8, this.C);
    }

    @Override // u1.q0
    public boolean n() {
        return this.f18275o.j();
    }

    public void s(long j8, boolean z8) {
        if (I()) {
            return;
        }
        int iX = this.f18279s.x();
        this.f18279s.q(j8, z8, true);
        int iX2 = this.f18279s.x();
        if (iX2 > iX) {
            long jY = this.f18279s.y();
            int i8 = 0;
            while (true) {
                o0[] o0VarArr = this.f18280t;
                if (i8 >= o0VarArr.length) {
                    break;
                }
                o0VarArr[i8].q(jY, z8, this.f18270j[i8]);
                i8++;
            }
        }
        A(iX2);
    }
}
