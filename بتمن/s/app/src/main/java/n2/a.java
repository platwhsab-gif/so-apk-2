package n2;

import com.google.common.collect.q;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import n2.t;
import p2.m0;
import u1.w0;
import u1.x;
import v0.r1;
import v0.r3;

/* loaded from: classes.dex */
public class a extends c {

    /* renamed from: h, reason: collision with root package name */
    private final o2.f f14837h;

    /* renamed from: i, reason: collision with root package name */
    private final long f14838i;

    /* renamed from: j, reason: collision with root package name */
    private final long f14839j;

    /* renamed from: k, reason: collision with root package name */
    private final long f14840k;

    /* renamed from: l, reason: collision with root package name */
    private final int f14841l;

    /* renamed from: m, reason: collision with root package name */
    private final int f14842m;

    /* renamed from: n, reason: collision with root package name */
    private final float f14843n;

    /* renamed from: o, reason: collision with root package name */
    private final float f14844o;

    /* renamed from: p, reason: collision with root package name */
    private final com.google.common.collect.q<C0181a> f14845p;

    /* renamed from: q, reason: collision with root package name */
    private final p2.d f14846q;

    /* renamed from: r, reason: collision with root package name */
    private float f14847r;

    /* renamed from: s, reason: collision with root package name */
    private int f14848s;

    /* renamed from: t, reason: collision with root package name */
    private int f14849t;

    /* renamed from: u, reason: collision with root package name */
    private long f14850u;

    /* renamed from: v, reason: collision with root package name */
    private w1.n f14851v;

    /* renamed from: n2.a$a, reason: collision with other inner class name */
    public static final class C0181a {

        /* renamed from: a, reason: collision with root package name */
        public final long f14852a;

        /* renamed from: b, reason: collision with root package name */
        public final long f14853b;

        public C0181a(long j8, long j9) {
            this.f14852a = j8;
            this.f14853b = j9;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0181a)) {
                return false;
            }
            C0181a c0181a = (C0181a) obj;
            return this.f14852a == c0181a.f14852a && this.f14853b == c0181a.f14853b;
        }

        public int hashCode() {
            return (((int) this.f14852a) * 31) + ((int) this.f14853b);
        }
    }

    public static class b implements t.b {

        /* renamed from: a, reason: collision with root package name */
        private final int f14854a;

        /* renamed from: b, reason: collision with root package name */
        private final int f14855b;

        /* renamed from: c, reason: collision with root package name */
        private final int f14856c;

        /* renamed from: d, reason: collision with root package name */
        private final int f14857d;

        /* renamed from: e, reason: collision with root package name */
        private final int f14858e;

        /* renamed from: f, reason: collision with root package name */
        private final float f14859f;

        /* renamed from: g, reason: collision with root package name */
        private final float f14860g;

        /* renamed from: h, reason: collision with root package name */
        private final p2.d f14861h;

        public b() {
            this(10000, 25000, 25000, 0.7f);
        }

        public b(int i8, int i9, int i10, float f8) {
            this(i8, i9, i10, 1279, 719, f8, 0.75f, p2.d.f15806a);
        }

        public b(int i8, int i9, int i10, int i11, int i12, float f8, float f9, p2.d dVar) {
            this.f14854a = i8;
            this.f14855b = i9;
            this.f14856c = i10;
            this.f14857d = i11;
            this.f14858e = i12;
            this.f14859f = f8;
            this.f14860g = f9;
            this.f14861h = dVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // n2.t.b
        public final t[] a(t.a[] aVarArr, o2.f fVar, x.b bVar, r3 r3Var) {
            com.google.common.collect.q qVarB = a.B(aVarArr);
            t[] tVarArr = new t[aVarArr.length];
            for (int i8 = 0; i8 < aVarArr.length; i8++) {
                t.a aVar = aVarArr[i8];
                if (aVar != null) {
                    int[] iArr = aVar.f15007b;
                    if (iArr.length != 0) {
                        tVarArr[i8] = iArr.length == 1 ? new u(aVar.f15006a, iArr[0], aVar.f15008c) : b(aVar.f15006a, iArr, aVar.f15008c, fVar, (com.google.common.collect.q) qVarB.get(i8));
                    }
                }
            }
            return tVarArr;
        }

        protected a b(w0 w0Var, int[] iArr, int i8, o2.f fVar, com.google.common.collect.q<C0181a> qVar) {
            return new a(w0Var, iArr, i8, fVar, this.f14854a, this.f14855b, this.f14856c, this.f14857d, this.f14858e, this.f14859f, this.f14860g, qVar, this.f14861h);
        }
    }

    protected a(w0 w0Var, int[] iArr, int i8, o2.f fVar, long j8, long j9, long j10, int i9, int i10, float f8, float f9, List<C0181a> list, p2.d dVar) {
        o2.f fVar2;
        long j11;
        super(w0Var, iArr, i8);
        if (j10 < j8) {
            p2.r.i("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            fVar2 = fVar;
            j11 = j8;
        } else {
            fVar2 = fVar;
            j11 = j10;
        }
        this.f14837h = fVar2;
        this.f14838i = j8 * 1000;
        this.f14839j = j9 * 1000;
        this.f14840k = j11 * 1000;
        this.f14841l = i9;
        this.f14842m = i10;
        this.f14843n = f8;
        this.f14844o = f9;
        this.f14845p = com.google.common.collect.q.n(list);
        this.f14846q = dVar;
        this.f14847r = 1.0f;
        this.f14849t = 0;
        this.f14850u = -9223372036854775807L;
    }

    private int A(long j8, long j9) {
        long jC = C(j9);
        int i8 = 0;
        for (int i9 = 0; i9 < this.f14910b; i9++) {
            if (j8 == Long.MIN_VALUE || !j(i9, j8)) {
                r1 r1VarC = c(i9);
                if (z(r1VarC, r1VarC.f17534n, jC)) {
                    return i9;
                }
                i8 = i9;
            }
        }
        return i8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.common.collect.q<com.google.common.collect.q<C0181a>> B(t.a[] aVarArr) {
        q.a aVarL;
        ArrayList arrayList = new ArrayList();
        for (int i8 = 0; i8 < aVarArr.length; i8++) {
            if (aVarArr[i8] == null || aVarArr[i8].f15007b.length <= 1) {
                aVarL = null;
            } else {
                aVarL = com.google.common.collect.q.l();
                aVarL.a(new C0181a(0L, 0L));
            }
            arrayList.add(aVarL);
        }
        long[][] jArrG = G(aVarArr);
        int[] iArr = new int[jArrG.length];
        long[] jArr = new long[jArrG.length];
        for (int i9 = 0; i9 < jArrG.length; i9++) {
            jArr[i9] = jArrG[i9].length == 0 ? 0L : jArrG[i9][0];
        }
        y(arrayList, jArr);
        com.google.common.collect.q<Integer> qVarH = H(jArrG);
        for (int i10 = 0; i10 < qVarH.size(); i10++) {
            int iIntValue = qVarH.get(i10).intValue();
            int i11 = iArr[iIntValue] + 1;
            iArr[iIntValue] = i11;
            jArr[iIntValue] = jArrG[iIntValue][i11];
            y(arrayList, jArr);
        }
        for (int i12 = 0; i12 < aVarArr.length; i12++) {
            if (arrayList.get(i12) != null) {
                jArr[i12] = jArr[i12] * 2;
            }
        }
        y(arrayList, jArr);
        q.a aVarL2 = com.google.common.collect.q.l();
        for (int i13 = 0; i13 < arrayList.size(); i13++) {
            q.a aVar = (q.a) arrayList.get(i13);
            aVarL2.a(aVar == null ? com.google.common.collect.q.r() : aVar.h());
        }
        return aVarL2.h();
    }

    private long C(long j8) {
        long jI = I(j8);
        if (this.f14845p.isEmpty()) {
            return jI;
        }
        int i8 = 1;
        while (i8 < this.f14845p.size() - 1 && this.f14845p.get(i8).f14852a < jI) {
            i8++;
        }
        C0181a c0181a = this.f14845p.get(i8 - 1);
        C0181a c0181a2 = this.f14845p.get(i8);
        long j9 = c0181a.f14852a;
        float f8 = (jI - j9) / (c0181a2.f14852a - j9);
        return c0181a.f14853b + ((long) (f8 * (c0181a2.f14853b - r2)));
    }

    private long D(List<? extends w1.n> list) {
        if (list.isEmpty()) {
            return -9223372036854775807L;
        }
        w1.n nVar = (w1.n) com.google.common.collect.t.c(list);
        long j8 = nVar.f18262g;
        if (j8 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long j9 = nVar.f18263h;
        if (j9 != -9223372036854775807L) {
            return j9 - j8;
        }
        return -9223372036854775807L;
    }

    private long F(w1.o[] oVarArr, List<? extends w1.n> list) {
        int i8 = this.f14848s;
        if (i8 < oVarArr.length && oVarArr[i8].next()) {
            w1.o oVar = oVarArr[this.f14848s];
            return oVar.b() - oVar.a();
        }
        for (w1.o oVar2 : oVarArr) {
            if (oVar2.next()) {
                return oVar2.b() - oVar2.a();
            }
        }
        return D(list);
    }

    private static long[][] G(t.a[] aVarArr) {
        long[][] jArr = new long[aVarArr.length][];
        for (int i8 = 0; i8 < aVarArr.length; i8++) {
            t.a aVar = aVarArr[i8];
            if (aVar == null) {
                jArr[i8] = new long[0];
            } else {
                jArr[i8] = new long[aVar.f15007b.length];
                int i9 = 0;
                while (true) {
                    if (i9 >= aVar.f15007b.length) {
                        break;
                    }
                    jArr[i8][i9] = aVar.f15006a.b(r5[i9]).f17534n;
                    i9++;
                }
                Arrays.sort(jArr[i8]);
            }
        }
        return jArr;
    }

    private static com.google.common.collect.q<Integer> H(long[][] jArr) {
        com.google.common.collect.z zVarC = com.google.common.collect.b0.a().a().c();
        for (int i8 = 0; i8 < jArr.length; i8++) {
            if (jArr[i8].length > 1) {
                int length = jArr[i8].length;
                double[] dArr = new double[length];
                int i9 = 0;
                while (true) {
                    double dLog = 0.0d;
                    if (i9 >= jArr[i8].length) {
                        break;
                    }
                    if (jArr[i8][i9] != -1) {
                        dLog = Math.log(jArr[i8][i9]);
                    }
                    dArr[i9] = dLog;
                    i9++;
                }
                int i10 = length - 1;
                double d8 = dArr[i10] - dArr[0];
                int i11 = 0;
                while (i11 < i10) {
                    double d9 = dArr[i11];
                    i11++;
                    zVarC.put(Double.valueOf(d8 == 0.0d ? 1.0d : (((d9 + dArr[i11]) * 0.5d) - dArr[0]) / d8), Integer.valueOf(i8));
                }
            }
        }
        return com.google.common.collect.q.n(zVarC.values());
    }

    private long I(long j8) {
        long jG = (long) (this.f14837h.g() * this.f14843n);
        long jD = this.f14837h.d();
        if (jD == -9223372036854775807L || j8 == -9223372036854775807L) {
            return (long) (jG / this.f14847r);
        }
        float f8 = j8;
        return (long) ((jG * Math.max((f8 / this.f14847r) - jD, 0.0f)) / f8);
    }

    private long J(long j8, long j9) {
        if (j8 == -9223372036854775807L) {
            return this.f14838i;
        }
        if (j9 != -9223372036854775807L) {
            j8 -= j9;
        }
        return Math.min((long) (j8 * this.f14844o), this.f14838i);
    }

    private static void y(List<q.a<C0181a>> list, long[] jArr) {
        long j8 = 0;
        for (long j9 : jArr) {
            j8 += j9;
        }
        for (int i8 = 0; i8 < list.size(); i8++) {
            q.a<C0181a> aVar = list.get(i8);
            if (aVar != null) {
                aVar.a(new C0181a(j8, jArr[i8]));
            }
        }
    }

    protected long E() {
        return this.f14840k;
    }

    protected boolean K(long j8, List<? extends w1.n> list) {
        long j9 = this.f14850u;
        return j9 == -9223372036854775807L || j8 - j9 >= 1000 || !(list.isEmpty() || ((w1.n) com.google.common.collect.t.c(list)).equals(this.f14851v));
    }

    @Override // n2.c, n2.t
    public void f() {
        this.f14851v = null;
    }

    @Override // n2.t
    public int g() {
        return this.f14848s;
    }

    @Override // n2.c, n2.t
    public void l() {
        this.f14850u = -9223372036854775807L;
        this.f14851v = null;
    }

    @Override // n2.c, n2.t
    public int m(long j8, List<? extends w1.n> list) {
        int i8;
        int i9;
        long jA = this.f14846q.a();
        if (!K(jA, list)) {
            return list.size();
        }
        this.f14850u = jA;
        this.f14851v = list.isEmpty() ? null : (w1.n) com.google.common.collect.t.c(list);
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long jE0 = m0.e0(list.get(size - 1).f18262g - j8, this.f14847r);
        long jE = E();
        if (jE0 < jE) {
            return size;
        }
        r1 r1VarC = c(A(jA, D(list)));
        for (int i10 = 0; i10 < size; i10++) {
            w1.n nVar = list.get(i10);
            r1 r1Var = nVar.f18259d;
            if (m0.e0(nVar.f18262g - j8, this.f14847r) >= jE && r1Var.f17534n < r1VarC.f17534n && (i8 = r1Var.f17544x) != -1 && i8 <= this.f14842m && (i9 = r1Var.f17543w) != -1 && i9 <= this.f14841l && i8 < r1VarC.f17544x) {
                return i10;
            }
        }
        return size;
    }

    @Override // n2.t
    public void n(long j8, long j9, long j10, List<? extends w1.n> list, w1.o[] oVarArr) {
        long jA = this.f14846q.a();
        long jF = F(oVarArr, list);
        int i8 = this.f14849t;
        if (i8 == 0) {
            this.f14849t = 1;
            this.f14848s = A(jA, jF);
            return;
        }
        int i9 = this.f14848s;
        int iB = list.isEmpty() ? -1 : b(((w1.n) com.google.common.collect.t.c(list)).f18259d);
        if (iB != -1) {
            i8 = ((w1.n) com.google.common.collect.t.c(list)).f18260e;
            i9 = iB;
        }
        int iA = A(jA, jF);
        if (!j(i9, jA)) {
            r1 r1VarC = c(i9);
            r1 r1VarC2 = c(iA);
            long J = J(j10, jF);
            int i10 = r1VarC2.f17534n;
            int i11 = r1VarC.f17534n;
            if ((i10 > i11 && j9 < J) || (i10 < i11 && j9 >= this.f14839j)) {
                iA = i9;
            }
        }
        if (iA != i9) {
            i8 = 3;
        }
        this.f14849t = i8;
        this.f14848s = iA;
    }

    @Override // n2.t
    public int q() {
        return this.f14849t;
    }

    @Override // n2.c, n2.t
    public void r(float f8) {
        this.f14847r = f8;
    }

    @Override // n2.t
    public Object s() {
        return null;
    }

    protected boolean z(r1 r1Var, int i8, long j8) {
        return ((long) i8) <= j8;
    }
}
