package com.google.android.exoplayer2.source.dash;

import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseIntArray;
import com.google.android.exoplayer2.drm.k;
import com.google.android.exoplayer2.drm.l;
import com.google.android.exoplayer2.source.dash.a;
import com.google.android.exoplayer2.source.dash.e;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import n2.t;
import o2.h0;
import o2.j0;
import p2.m0;
import u1.e0;
import u1.n;
import u1.p0;
import u1.q0;
import u1.u;
import u1.w0;
import u1.y0;
import v0.i3;
import v0.r1;
import w0.u1;
import w1.i;
import y1.f;
import y1.g;
import y1.j;

/* loaded from: classes.dex */
final class b implements u, q0.a<i<com.google.android.exoplayer2.source.dash.a>>, i.b<com.google.android.exoplayer2.source.dash.a> {
    private static final Pattern E = Pattern.compile("CC([1-4])=(.+)");
    private static final Pattern F = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
    private q0 A;
    private y1.c B;
    private int C;
    private List<f> D;

    /* renamed from: g, reason: collision with root package name */
    final int f4712g;

    /* renamed from: h, reason: collision with root package name */
    private final a.InterfaceC0073a f4713h;

    /* renamed from: i, reason: collision with root package name */
    private final o2.q0 f4714i;

    /* renamed from: j, reason: collision with root package name */
    private final l f4715j;

    /* renamed from: k, reason: collision with root package name */
    private final h0 f4716k;

    /* renamed from: l, reason: collision with root package name */
    private final x1.b f4717l;

    /* renamed from: m, reason: collision with root package name */
    private final long f4718m;

    /* renamed from: n, reason: collision with root package name */
    private final j0 f4719n;

    /* renamed from: o, reason: collision with root package name */
    private final o2.b f4720o;

    /* renamed from: p, reason: collision with root package name */
    private final y0 f4721p;

    /* renamed from: q, reason: collision with root package name */
    private final a[] f4722q;

    /* renamed from: r, reason: collision with root package name */
    private final u1.i f4723r;

    /* renamed from: s, reason: collision with root package name */
    private final e f4724s;

    /* renamed from: u, reason: collision with root package name */
    private final e0.a f4726u;

    /* renamed from: v, reason: collision with root package name */
    private final k.a f4727v;

    /* renamed from: w, reason: collision with root package name */
    private final u1 f4728w;

    /* renamed from: x, reason: collision with root package name */
    private u.a f4729x;

    /* renamed from: y, reason: collision with root package name */
    private i<com.google.android.exoplayer2.source.dash.a>[] f4730y = F(0);

    /* renamed from: z, reason: collision with root package name */
    private d[] f4731z = new d[0];

    /* renamed from: t, reason: collision with root package name */
    private final IdentityHashMap<i<com.google.android.exoplayer2.source.dash.a>, e.c> f4725t = new IdentityHashMap<>();

    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final int[] f4732a;

        /* renamed from: b, reason: collision with root package name */
        public final int f4733b;

        /* renamed from: c, reason: collision with root package name */
        public final int f4734c;

        /* renamed from: d, reason: collision with root package name */
        public final int f4735d;

        /* renamed from: e, reason: collision with root package name */
        public final int f4736e;

        /* renamed from: f, reason: collision with root package name */
        public final int f4737f;

        /* renamed from: g, reason: collision with root package name */
        public final int f4738g;

        private a(int i8, int i9, int[] iArr, int i10, int i11, int i12, int i13) {
            this.f4733b = i8;
            this.f4732a = iArr;
            this.f4734c = i9;
            this.f4736e = i10;
            this.f4737f = i11;
            this.f4738g = i12;
            this.f4735d = i13;
        }

        public static a a(int[] iArr, int i8) {
            return new a(3, 1, iArr, i8, -1, -1, -1);
        }

        public static a b(int[] iArr, int i8) {
            return new a(5, 1, iArr, i8, -1, -1, -1);
        }

        public static a c(int i8) {
            return new a(5, 2, new int[0], -1, -1, -1, i8);
        }

        public static a d(int i8, int[] iArr, int i9, int i10, int i11) {
            return new a(i8, 0, iArr, i9, i10, i11, -1);
        }
    }

    public b(int i8, y1.c cVar, x1.b bVar, int i9, a.InterfaceC0073a interfaceC0073a, o2.q0 q0Var, l lVar, k.a aVar, h0 h0Var, e0.a aVar2, long j8, j0 j0Var, o2.b bVar2, u1.i iVar, e.b bVar3, u1 u1Var) {
        this.f4712g = i8;
        this.B = cVar;
        this.f4717l = bVar;
        this.C = i9;
        this.f4713h = interfaceC0073a;
        this.f4714i = q0Var;
        this.f4715j = lVar;
        this.f4727v = aVar;
        this.f4716k = h0Var;
        this.f4726u = aVar2;
        this.f4718m = j8;
        this.f4719n = j0Var;
        this.f4720o = bVar2;
        this.f4723r = iVar;
        this.f4728w = u1Var;
        this.f4724s = new e(cVar, bVar3, bVar2);
        this.A = iVar.a(this.f4730y);
        g gVarD = cVar.d(i9);
        List<f> list = gVarD.f19065d;
        this.D = list;
        Pair<y0, a[]> pairV = v(lVar, gVarD.f19064c, list);
        this.f4721p = (y0) pairV.first;
        this.f4722q = (a[]) pairV.second;
    }

    private static int[][] A(List<y1.a> list) {
        int iMin;
        y1.e eVarW;
        int size = list.size();
        SparseIntArray sparseIntArray = new SparseIntArray(size);
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i8 = 0; i8 < size; i8++) {
            sparseIntArray.put(list.get(i8).f19017a, i8);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i8));
            arrayList.add(arrayList2);
            sparseArray.put(i8, arrayList2);
        }
        for (int i9 = 0; i9 < size; i9++) {
            y1.a aVar = list.get(i9);
            y1.e eVarY = y(aVar.f19021e);
            if (eVarY == null) {
                eVarY = y(aVar.f19022f);
            }
            if (eVarY == null || (iMin = sparseIntArray.get(Integer.parseInt(eVarY.f19055b), -1)) == -1) {
                iMin = i9;
            }
            if (iMin == i9 && (eVarW = w(aVar.f19022f)) != null) {
                for (String str : m0.Q0(eVarW.f19055b, ",")) {
                    int i10 = sparseIntArray.get(Integer.parseInt(str), -1);
                    if (i10 != -1) {
                        iMin = Math.min(iMin, i10);
                    }
                }
            }
            if (iMin != i9) {
                List list2 = (List) sparseArray.get(i9);
                List list3 = (List) sparseArray.get(iMin);
                list3.addAll(list2);
                sparseArray.put(i9, list3);
                arrayList.remove(list2);
            }
        }
        int size2 = arrayList.size();
        int[][] iArr = new int[size2][];
        for (int i11 = 0; i11 < size2; i11++) {
            iArr[i11] = u2.d.k((Collection) arrayList.get(i11));
            Arrays.sort(iArr[i11]);
        }
        return iArr;
    }

    private int B(int i8, int[] iArr) {
        int i9 = iArr[i8];
        if (i9 == -1) {
            return -1;
        }
        int i10 = this.f4722q[i9].f4736e;
        for (int i11 = 0; i11 < iArr.length; i11++) {
            int i12 = iArr[i11];
            if (i12 == i10 && this.f4722q[i12].f4734c == 0) {
                return i11;
            }
        }
        return -1;
    }

    private int[] C(t[] tVarArr) {
        int[] iArr = new int[tVarArr.length];
        for (int i8 = 0; i8 < tVarArr.length; i8++) {
            if (tVarArr[i8] != null) {
                iArr[i8] = this.f4721p.c(tVarArr[i8].a());
            } else {
                iArr[i8] = -1;
            }
        }
        return iArr;
    }

    private static boolean D(List<y1.a> list, int[] iArr) {
        for (int i8 : iArr) {
            List<j> list2 = list.get(i8).f19019c;
            for (int i9 = 0; i9 < list2.size(); i9++) {
                if (!list2.get(i9).f19080e.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    private static int E(int i8, List<y1.a> list, int[][] iArr, boolean[] zArr, r1[][] r1VarArr) {
        int i9 = 0;
        for (int i10 = 0; i10 < i8; i10++) {
            if (D(list, iArr[i10])) {
                zArr[i10] = true;
                i9++;
            }
            r1VarArr[i10] = z(list, iArr[i10]);
            if (r1VarArr[i10].length != 0) {
                i9++;
            }
        }
        return i9;
    }

    private static i<com.google.android.exoplayer2.source.dash.a>[] F(int i8) {
        return new i[i8];
    }

    private static r1[] H(y1.e eVar, Pattern pattern, r1 r1Var) throws NumberFormatException {
        String str = eVar.f19055b;
        if (str == null) {
            return new r1[]{r1Var};
        }
        String[] strArrQ0 = m0.Q0(str, ";");
        r1[] r1VarArr = new r1[strArrQ0.length];
        for (int i8 = 0; i8 < strArrQ0.length; i8++) {
            Matcher matcher = pattern.matcher(strArrQ0[i8]);
            if (!matcher.matches()) {
                return new r1[]{r1Var};
            }
            int i9 = Integer.parseInt(matcher.group(1));
            r1VarArr[i8] = r1Var.b().S(r1Var.f17527g + ":" + i9).F(i9).V(matcher.group(2)).E();
        }
        return r1VarArr;
    }

    private void J(t[] tVarArr, boolean[] zArr, p0[] p0VarArr) {
        for (int i8 = 0; i8 < tVarArr.length; i8++) {
            if (tVarArr[i8] == null || !zArr[i8]) {
                if (p0VarArr[i8] instanceof i) {
                    ((i) p0VarArr[i8]).Q(this);
                } else if (p0VarArr[i8] instanceof i.a) {
                    ((i.a) p0VarArr[i8]).c();
                }
                p0VarArr[i8] = null;
            }
        }
    }

    private void K(t[] tVarArr, p0[] p0VarArr, int[] iArr) {
        for (int i8 = 0; i8 < tVarArr.length; i8++) {
            if ((p0VarArr[i8] instanceof n) || (p0VarArr[i8] instanceof i.a)) {
                int iB = B(i8, iArr);
                if (!(iB == -1 ? p0VarArr[i8] instanceof n : (p0VarArr[i8] instanceof i.a) && ((i.a) p0VarArr[i8]).f18287g == p0VarArr[iB])) {
                    if (p0VarArr[i8] instanceof i.a) {
                        ((i.a) p0VarArr[i8]).c();
                    }
                    p0VarArr[i8] = null;
                }
            }
        }
    }

    private void L(t[] tVarArr, p0[] p0VarArr, boolean[] zArr, long j8, int[] iArr) {
        for (int i8 = 0; i8 < tVarArr.length; i8++) {
            t tVar = tVarArr[i8];
            if (tVar != null) {
                if (p0VarArr[i8] == null) {
                    zArr[i8] = true;
                    a aVar = this.f4722q[iArr[i8]];
                    int i9 = aVar.f4734c;
                    if (i9 == 0) {
                        p0VarArr[i8] = t(aVar, tVar, j8);
                    } else if (i9 == 2) {
                        p0VarArr[i8] = new d(this.D.get(aVar.f4735d), tVar.a().b(0), this.B.f19030d);
                    }
                } else if (p0VarArr[i8] instanceof i) {
                    ((com.google.android.exoplayer2.source.dash.a) ((i) p0VarArr[i8]).D()).c(tVar);
                }
            }
        }
        for (int i10 = 0; i10 < tVarArr.length; i10++) {
            if (p0VarArr[i10] == null && tVarArr[i10] != null) {
                a aVar2 = this.f4722q[iArr[i10]];
                if (aVar2.f4734c == 1) {
                    int iB = B(i10, iArr);
                    if (iB == -1) {
                        p0VarArr[i10] = new n();
                    } else {
                        p0VarArr[i10] = ((i) p0VarArr[iB]).T(j8, aVar2.f4733b);
                    }
                }
            }
        }
    }

    private static void m(List<f> list, w0[] w0VarArr, a[] aVarArr, int i8) {
        int i9 = 0;
        while (i9 < list.size()) {
            f fVar = list.get(i9);
            w0VarArr[i8] = new w0(fVar.a() + ":" + i9, new r1.b().S(fVar.a()).e0("application/x-emsg").E());
            aVarArr[i8] = a.c(i9);
            i9++;
            i8++;
        }
    }

    private static int o(l lVar, List<y1.a> list, int[][] iArr, int i8, boolean[] zArr, r1[][] r1VarArr, w0[] w0VarArr, a[] aVarArr) {
        int i9;
        int i10;
        int i11 = 0;
        int i12 = 0;
        while (i11 < i8) {
            int[] iArr2 = iArr[i11];
            ArrayList arrayList = new ArrayList();
            for (int i13 : iArr2) {
                arrayList.addAll(list.get(i13).f19019c);
            }
            int size = arrayList.size();
            r1[] r1VarArr2 = new r1[size];
            for (int i14 = 0; i14 < size; i14++) {
                r1 r1Var = ((j) arrayList.get(i14)).f19077b;
                r1VarArr2[i14] = r1Var.c(lVar.d(r1Var));
            }
            y1.a aVar = list.get(iArr2[0]);
            int i15 = aVar.f19017a;
            String string = i15 != -1 ? Integer.toString(i15) : "unset:" + i11;
            int i16 = i12 + 1;
            if (zArr[i11]) {
                i9 = i16 + 1;
            } else {
                i9 = i16;
                i16 = -1;
            }
            if (r1VarArr[i11].length != 0) {
                i10 = i9 + 1;
            } else {
                i10 = i9;
                i9 = -1;
            }
            w0VarArr[i12] = new w0(string, r1VarArr2);
            aVarArr[i12] = a.d(aVar.f19018b, iArr2, i12, i16, i9);
            if (i16 != -1) {
                String str = string + ":emsg";
                w0VarArr[i16] = new w0(str, new r1.b().S(str).e0("application/x-emsg").E());
                aVarArr[i16] = a.b(iArr2, i12);
            }
            if (i9 != -1) {
                w0VarArr[i9] = new w0(string + ":cc", r1VarArr[i11]);
                aVarArr[i9] = a.a(iArr2, i12);
            }
            i11++;
            i12 = i10;
        }
        return i12;
    }

    private i<com.google.android.exoplayer2.source.dash.a> t(a aVar, t tVar, long j8) {
        w0 w0VarB;
        int i8;
        w0 w0VarB2;
        int i9;
        int i10 = aVar.f4737f;
        boolean z8 = i10 != -1;
        e.c cVarK = null;
        if (z8) {
            w0VarB = this.f4721p.b(i10);
            i8 = 1;
        } else {
            w0VarB = null;
            i8 = 0;
        }
        int i11 = aVar.f4738g;
        boolean z9 = i11 != -1;
        if (z9) {
            w0VarB2 = this.f4721p.b(i11);
            i8 += w0VarB2.f17020g;
        } else {
            w0VarB2 = null;
        }
        r1[] r1VarArr = new r1[i8];
        int[] iArr = new int[i8];
        if (z8) {
            r1VarArr[0] = w0VarB.b(0);
            iArr[0] = 5;
            i9 = 1;
        } else {
            i9 = 0;
        }
        ArrayList arrayList = new ArrayList();
        if (z9) {
            for (int i12 = 0; i12 < w0VarB2.f17020g; i12++) {
                r1VarArr[i9] = w0VarB2.b(i12);
                iArr[i9] = 3;
                arrayList.add(r1VarArr[i9]);
                i9++;
            }
        }
        if (this.B.f19030d && z8) {
            cVarK = this.f4724s.k();
        }
        e.c cVar = cVarK;
        i<com.google.android.exoplayer2.source.dash.a> iVar = new i<>(aVar.f4733b, iArr, r1VarArr, this.f4713h.a(this.f4719n, this.B, this.f4717l, this.C, aVar.f4732a, tVar, aVar.f4733b, this.f4718m, z8, arrayList, cVar, this.f4714i, this.f4728w), this, this.f4720o, j8, this.f4715j, this.f4727v, this.f4716k, this.f4726u);
        synchronized (this) {
            this.f4725t.put(iVar, cVar);
        }
        return iVar;
    }

    private static Pair<y0, a[]> v(l lVar, List<y1.a> list, List<f> list2) {
        int[][] iArrA = A(list);
        int length = iArrA.length;
        boolean[] zArr = new boolean[length];
        r1[][] r1VarArr = new r1[length][];
        int iE = E(length, list, iArrA, zArr, r1VarArr) + length + list2.size();
        w0[] w0VarArr = new w0[iE];
        a[] aVarArr = new a[iE];
        m(list2, w0VarArr, aVarArr, o(lVar, list, iArrA, length, zArr, r1VarArr, w0VarArr, aVarArr));
        return Pair.create(new y0(w0VarArr), aVarArr);
    }

    private static y1.e w(List<y1.e> list) {
        return x(list, "urn:mpeg:dash:adaptation-set-switching:2016");
    }

    private static y1.e x(List<y1.e> list, String str) {
        for (int i8 = 0; i8 < list.size(); i8++) {
            y1.e eVar = list.get(i8);
            if (str.equals(eVar.f19054a)) {
                return eVar;
            }
        }
        return null;
    }

    private static y1.e y(List<y1.e> list) {
        return x(list, "http://dashif.org/guidelines/trickmode");
    }

    private static r1[] z(List<y1.a> list, int[] iArr) {
        r1 r1VarE;
        Pattern pattern;
        for (int i8 : iArr) {
            y1.a aVar = list.get(i8);
            List<y1.e> list2 = list.get(i8).f19020d;
            for (int i9 = 0; i9 < list2.size(); i9++) {
                y1.e eVar = list2.get(i9);
                if ("urn:scte:dash:cc:cea-608:2015".equals(eVar.f19054a)) {
                    r1VarE = new r1.b().e0("application/cea-608").S(aVar.f19017a + ":cea608").E();
                    pattern = E;
                } else if ("urn:scte:dash:cc:cea-708:2015".equals(eVar.f19054a)) {
                    r1VarE = new r1.b().e0("application/cea-708").S(aVar.f19017a + ":cea708").E();
                    pattern = F;
                }
                return H(eVar, pattern, r1VarE);
            }
        }
        return new r1[0];
    }

    @Override // u1.q0.a
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public void h(i<com.google.android.exoplayer2.source.dash.a> iVar) {
        this.f4729x.h(this);
    }

    public void I() {
        this.f4724s.o();
        for (i<com.google.android.exoplayer2.source.dash.a> iVar : this.f4730y) {
            iVar.Q(this);
        }
        this.f4729x = null;
    }

    public void M(y1.c cVar, int i8) {
        this.B = cVar;
        this.C = i8;
        this.f4724s.q(cVar);
        i<com.google.android.exoplayer2.source.dash.a>[] iVarArr = this.f4730y;
        if (iVarArr != null) {
            for (i<com.google.android.exoplayer2.source.dash.a> iVar : iVarArr) {
                ((com.google.android.exoplayer2.source.dash.a) iVar.D()).i(cVar, i8);
            }
            this.f4729x.h(this);
        }
        this.D = cVar.d(i8).f19065d;
        for (d dVar : this.f4731z) {
            Iterator<f> it = this.D.iterator();
            while (true) {
                if (it.hasNext()) {
                    f next = it.next();
                    if (next.a().equals(dVar.a())) {
                        dVar.e(next, cVar.f19030d && i8 == cVar.e() - 1);
                    }
                }
            }
        }
    }

    @Override // u1.u, u1.q0
    public long a() {
        return this.A.a();
    }

    @Override // u1.u, u1.q0
    public boolean c(long j8) {
        return this.A.c(j8);
    }

    @Override // w1.i.b
    public synchronized void d(i<com.google.android.exoplayer2.source.dash.a> iVar) {
        e.c cVarRemove = this.f4725t.remove(iVar);
        if (cVarRemove != null) {
            cVarRemove.n();
        }
    }

    @Override // u1.u, u1.q0
    public long e() {
        return this.A.e();
    }

    @Override // u1.u
    public long f(long j8, i3 i3Var) {
        for (i<com.google.android.exoplayer2.source.dash.a> iVar : this.f4730y) {
            if (iVar.f18267g == 2) {
                return iVar.f(j8, i3Var);
            }
        }
        return j8;
    }

    @Override // u1.u, u1.q0
    public void g(long j8) {
        this.A.g(j8);
    }

    @Override // u1.u
    public void i(u.a aVar, long j8) {
        this.f4729x = aVar;
        aVar.j(this);
    }

    @Override // u1.u
    public void k() throws IOException {
        this.f4719n.b();
    }

    @Override // u1.u
    public long l(long j8) {
        for (i<com.google.android.exoplayer2.source.dash.a> iVar : this.f4730y) {
            iVar.S(j8);
        }
        for (d dVar : this.f4731z) {
            dVar.c(j8);
        }
        return j8;
    }

    @Override // u1.u, u1.q0
    public boolean n() {
        return this.A.n();
    }

    @Override // u1.u
    public long p() {
        return -9223372036854775807L;
    }

    @Override // u1.u
    public y0 q() {
        return this.f4721p;
    }

    @Override // u1.u
    public void s(long j8, boolean z8) {
        for (i<com.google.android.exoplayer2.source.dash.a> iVar : this.f4730y) {
            iVar.s(j8, z8);
        }
    }

    @Override // u1.u
    public long u(t[] tVarArr, boolean[] zArr, p0[] p0VarArr, boolean[] zArr2, long j8) {
        int[] iArrC = C(tVarArr);
        J(tVarArr, zArr, p0VarArr);
        K(tVarArr, p0VarArr, iArrC);
        L(tVarArr, p0VarArr, zArr2, j8, iArrC);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (p0 p0Var : p0VarArr) {
            if (p0Var instanceof i) {
                arrayList.add((i) p0Var);
            } else if (p0Var instanceof d) {
                arrayList2.add((d) p0Var);
            }
        }
        i<com.google.android.exoplayer2.source.dash.a>[] iVarArrF = F(arrayList.size());
        this.f4730y = iVarArrF;
        arrayList.toArray(iVarArrF);
        d[] dVarArr = new d[arrayList2.size()];
        this.f4731z = dVarArr;
        arrayList2.toArray(dVarArr);
        this.A = this.f4723r.a(this.f4730y);
        return j8;
    }
}
