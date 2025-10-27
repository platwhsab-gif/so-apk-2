package n2;

import android.content.Context;
import android.graphics.Point;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.Spatializer;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.google.common.collect.h0;
import com.google.common.collect.q;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import n2.a;
import n2.a0;
import n2.m;
import n2.t;
import n2.v;
import p2.m0;
import u1.w0;
import u1.x;
import u1.y0;
import v0.e3;
import v0.g3;
import v0.i;
import v0.r1;
import v0.r3;

/* loaded from: classes.dex */
public class m extends v {

    /* renamed from: k, reason: collision with root package name */
    private static final h0<Integer> f14936k = h0.a(new Comparator() { // from class: n2.e
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return m.M((Integer) obj, (Integer) obj2);
        }
    });

    /* renamed from: l, reason: collision with root package name */
    private static final h0<Integer> f14937l = h0.a(new Comparator() { // from class: n2.d
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return m.N((Integer) obj, (Integer) obj2);
        }
    });

    /* renamed from: d, reason: collision with root package name */
    private final Object f14938d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f14939e;

    /* renamed from: f, reason: collision with root package name */
    private final t.b f14940f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f14941g;

    /* renamed from: h, reason: collision with root package name */
    private d f14942h;

    /* renamed from: i, reason: collision with root package name */
    private f f14943i;

    /* renamed from: j, reason: collision with root package name */
    private x0.e f14944j;

    /* JADX INFO: Access modifiers changed from: private */
    static final class b extends h<b> implements Comparable<b> {
        private final boolean A;
        private final boolean B;

        /* renamed from: k, reason: collision with root package name */
        private final int f14945k;

        /* renamed from: l, reason: collision with root package name */
        private final boolean f14946l;

        /* renamed from: m, reason: collision with root package name */
        private final String f14947m;

        /* renamed from: n, reason: collision with root package name */
        private final d f14948n;

        /* renamed from: o, reason: collision with root package name */
        private final boolean f14949o;

        /* renamed from: p, reason: collision with root package name */
        private final int f14950p;

        /* renamed from: q, reason: collision with root package name */
        private final int f14951q;

        /* renamed from: r, reason: collision with root package name */
        private final int f14952r;

        /* renamed from: s, reason: collision with root package name */
        private final boolean f14953s;

        /* renamed from: t, reason: collision with root package name */
        private final int f14954t;

        /* renamed from: u, reason: collision with root package name */
        private final int f14955u;

        /* renamed from: v, reason: collision with root package name */
        private final boolean f14956v;

        /* renamed from: w, reason: collision with root package name */
        private final int f14957w;

        /* renamed from: x, reason: collision with root package name */
        private final int f14958x;

        /* renamed from: y, reason: collision with root package name */
        private final int f14959y;

        /* renamed from: z, reason: collision with root package name */
        private final int f14960z;

        public b(int i8, w0 w0Var, int i9, d dVar, int i10, boolean z8, s2.k<r1> kVar) {
            int i11;
            int iB;
            int iB2;
            super(i8, w0Var, i9);
            this.f14948n = dVar;
            this.f14947m = m.Q(this.f14986j.f17529i);
            this.f14949o = m.I(i10, false);
            int i12 = 0;
            while (true) {
                i11 = Integer.MAX_VALUE;
                if (i12 >= dVar.f14875t.size()) {
                    i12 = Integer.MAX_VALUE;
                    iB = 0;
                    break;
                } else {
                    iB = m.B(this.f14986j, dVar.f14875t.get(i12), false);
                    if (iB > 0) {
                        break;
                    } else {
                        i12++;
                    }
                }
            }
            this.f14951q = i12;
            this.f14950p = iB;
            this.f14952r = m.E(this.f14986j.f17531k, dVar.f14876u);
            r1 r1Var = this.f14986j;
            int i13 = r1Var.f17531k;
            this.f14953s = i13 == 0 || (i13 & 1) != 0;
            this.f14956v = (r1Var.f17530j & 1) != 0;
            int i14 = r1Var.E;
            this.f14957w = i14;
            this.f14958x = r1Var.F;
            int i15 = r1Var.f17534n;
            this.f14959y = i15;
            this.f14946l = (i15 == -1 || i15 <= dVar.f14878w) && (i14 == -1 || i14 <= dVar.f14877v) && kVar.apply(r1Var);
            String[] strArrG0 = m0.g0();
            int i16 = 0;
            while (true) {
                if (i16 >= strArrG0.length) {
                    i16 = Integer.MAX_VALUE;
                    iB2 = 0;
                    break;
                } else {
                    iB2 = m.B(this.f14986j, strArrG0[i16], false);
                    if (iB2 > 0) {
                        break;
                    } else {
                        i16++;
                    }
                }
            }
            this.f14954t = i16;
            this.f14955u = iB2;
            int i17 = 0;
            while (true) {
                if (i17 < dVar.f14879x.size()) {
                    String str = this.f14986j.f17538r;
                    if (str != null && str.equals(dVar.f14879x.get(i17))) {
                        i11 = i17;
                        break;
                    }
                    i17++;
                } else {
                    break;
                }
            }
            this.f14960z = i11;
            this.A = e3.e(i10) == 128;
            this.B = e3.g(i10) == 64;
            this.f14945k = k(i10, z8);
        }

        public static int f(List<b> list, List<b> list2) {
            return ((b) Collections.max(list)).compareTo((b) Collections.max(list2));
        }

        public static com.google.common.collect.q<b> j(int i8, w0 w0Var, d dVar, int[] iArr, boolean z8, s2.k<r1> kVar) {
            q.a aVarL = com.google.common.collect.q.l();
            for (int i9 = 0; i9 < w0Var.f17020g; i9++) {
                aVarL.a(new b(i8, w0Var, i9, dVar, iArr[i9], z8, kVar));
            }
            return aVarL.h();
        }

        private int k(int i8, boolean z8) {
            if (!m.I(i8, this.f14948n.T)) {
                return 0;
            }
            if (!this.f14946l && !this.f14948n.N) {
                return 0;
            }
            if (m.I(i8, false) && this.f14946l && this.f14986j.f17534n != -1) {
                d dVar = this.f14948n;
                if (!dVar.D && !dVar.C && (dVar.V || !z8)) {
                    return 2;
                }
            }
            return 1;
        }

        @Override // n2.m.h
        public int a() {
            return this.f14945k;
        }

        @Override // java.lang.Comparable
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            h0 h0VarD = (this.f14946l && this.f14949o) ? m.f14936k : m.f14936k.d();
            com.google.common.collect.k kVarF = com.google.common.collect.k.j().g(this.f14949o, bVar.f14949o).f(Integer.valueOf(this.f14951q), Integer.valueOf(bVar.f14951q), h0.b().d()).d(this.f14950p, bVar.f14950p).d(this.f14952r, bVar.f14952r).g(this.f14956v, bVar.f14956v).g(this.f14953s, bVar.f14953s).f(Integer.valueOf(this.f14954t), Integer.valueOf(bVar.f14954t), h0.b().d()).d(this.f14955u, bVar.f14955u).g(this.f14946l, bVar.f14946l).f(Integer.valueOf(this.f14960z), Integer.valueOf(bVar.f14960z), h0.b().d()).f(Integer.valueOf(this.f14959y), Integer.valueOf(bVar.f14959y), this.f14948n.C ? m.f14936k.d() : m.f14937l).g(this.A, bVar.A).g(this.B, bVar.B).f(Integer.valueOf(this.f14957w), Integer.valueOf(bVar.f14957w), h0VarD).f(Integer.valueOf(this.f14958x), Integer.valueOf(bVar.f14958x), h0VarD);
            Integer numValueOf = Integer.valueOf(this.f14959y);
            Integer numValueOf2 = Integer.valueOf(bVar.f14959y);
            if (!m0.c(this.f14947m, bVar.f14947m)) {
                h0VarD = m.f14937l;
            }
            return kVarF.f(numValueOf, numValueOf2, h0VarD).i();
        }

        @Override // n2.m.h
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public boolean c(b bVar) {
            int i8;
            String str;
            int i9;
            d dVar = this.f14948n;
            if ((dVar.Q || ((i9 = this.f14986j.E) != -1 && i9 == bVar.f14986j.E)) && (dVar.O || ((str = this.f14986j.f17538r) != null && TextUtils.equals(str, bVar.f14986j.f17538r)))) {
                d dVar2 = this.f14948n;
                if ((dVar2.P || ((i8 = this.f14986j.F) != -1 && i8 == bVar.f14986j.F)) && (dVar2.R || (this.A == bVar.A && this.B == bVar.B))) {
                    return true;
                }
            }
            return false;
        }
    }

    private static final class c implements Comparable<c> {

        /* renamed from: g, reason: collision with root package name */
        private final boolean f14961g;

        /* renamed from: h, reason: collision with root package name */
        private final boolean f14962h;

        public c(r1 r1Var, int i8) {
            this.f14961g = (r1Var.f17530j & 1) != 0;
            this.f14962h = m.I(i8, false);
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            return com.google.common.collect.k.j().g(this.f14962h, cVar.f14962h).g(this.f14961g, cVar.f14961g).i();
        }
    }

    public static final class d extends a0 {
        public static final d Y;

        @Deprecated
        public static final d Z;

        /* renamed from: a0, reason: collision with root package name */
        public static final i.a<d> f14963a0;
        public final boolean J;
        public final boolean K;
        public final boolean L;
        public final boolean M;
        public final boolean N;
        public final boolean O;
        public final boolean P;
        public final boolean Q;
        public final boolean R;
        public final boolean S;
        public final boolean T;
        public final boolean U;
        public final boolean V;
        private final SparseArray<Map<y0, e>> W;
        private final SparseBooleanArray X;

        public static final class a extends a0.a {
            private boolean A;
            private boolean B;
            private boolean C;
            private boolean D;
            private boolean E;
            private boolean F;
            private boolean G;
            private boolean H;
            private boolean I;
            private boolean J;
            private boolean K;
            private boolean L;
            private boolean M;
            private final SparseArray<Map<y0, e>> N;
            private final SparseBooleanArray O;

            @Deprecated
            public a() {
                this.N = new SparseArray<>();
                this.O = new SparseBooleanArray();
                Z();
            }

            public a(Context context) {
                super(context);
                this.N = new SparseArray<>();
                this.O = new SparseBooleanArray();
                Z();
            }

            private a(Bundle bundle) {
                super(bundle);
                Z();
                d dVar = d.Y;
                n0(bundle.getBoolean(a0.b(1000), dVar.J));
                i0(bundle.getBoolean(a0.b(1001), dVar.K));
                j0(bundle.getBoolean(a0.b(1002), dVar.L));
                h0(bundle.getBoolean(a0.b(1014), dVar.M));
                l0(bundle.getBoolean(a0.b(1003), dVar.N));
                e0(bundle.getBoolean(a0.b(1004), dVar.O));
                f0(bundle.getBoolean(a0.b(1005), dVar.P));
                c0(bundle.getBoolean(a0.b(1006), dVar.Q));
                d0(bundle.getBoolean(a0.b(1015), dVar.R));
                k0(bundle.getBoolean(a0.b(1016), dVar.S));
                m0(bundle.getBoolean(a0.b(1007), dVar.T));
                r0(bundle.getBoolean(a0.b(1008), dVar.U));
                g0(bundle.getBoolean(a0.b(1009), dVar.V));
                this.N = new SparseArray<>();
                q0(bundle);
                this.O = a0(bundle.getIntArray(a0.b(1013)));
            }

            private a(d dVar) {
                super(dVar);
                this.A = dVar.J;
                this.B = dVar.K;
                this.C = dVar.L;
                this.D = dVar.M;
                this.E = dVar.N;
                this.F = dVar.O;
                this.G = dVar.P;
                this.H = dVar.Q;
                this.I = dVar.R;
                this.J = dVar.S;
                this.K = dVar.T;
                this.L = dVar.U;
                this.M = dVar.V;
                this.N = Y(dVar.W);
                this.O = dVar.X.clone();
            }

            private static SparseArray<Map<y0, e>> Y(SparseArray<Map<y0, e>> sparseArray) {
                SparseArray<Map<y0, e>> sparseArray2 = new SparseArray<>();
                for (int i8 = 0; i8 < sparseArray.size(); i8++) {
                    sparseArray2.put(sparseArray.keyAt(i8), new HashMap(sparseArray.valueAt(i8)));
                }
                return sparseArray2;
            }

            private void Z() {
                this.A = true;
                this.B = false;
                this.C = true;
                this.D = false;
                this.E = true;
                this.F = false;
                this.G = false;
                this.H = false;
                this.I = false;
                this.J = true;
                this.K = true;
                this.L = false;
                this.M = true;
            }

            private SparseBooleanArray a0(int[] iArr) {
                if (iArr == null) {
                    return new SparseBooleanArray();
                }
                SparseBooleanArray sparseBooleanArray = new SparseBooleanArray(iArr.length);
                for (int i8 : iArr) {
                    sparseBooleanArray.append(i8, true);
                }
                return sparseBooleanArray;
            }

            /* JADX WARN: Multi-variable type inference failed */
            private void q0(Bundle bundle) {
                int[] intArray = bundle.getIntArray(a0.b(1010));
                ArrayList parcelableArrayList = bundle.getParcelableArrayList(a0.b(1011));
                com.google.common.collect.q qVarR = parcelableArrayList == null ? com.google.common.collect.q.r() : p2.c.b(y0.f17031k, parcelableArrayList);
                SparseArray sparseParcelableArray = bundle.getSparseParcelableArray(a0.b(1012));
                SparseArray sparseArray = sparseParcelableArray == null ? new SparseArray() : p2.c.c(e.f14964k, sparseParcelableArray);
                if (intArray == null || intArray.length != qVarR.size()) {
                    return;
                }
                for (int i8 = 0; i8 < intArray.length; i8++) {
                    p0(intArray[i8], (y0) qVarR.get(i8), (e) sparseArray.get(i8));
                }
            }

            @Override // n2.a0.a
            /* renamed from: X, reason: merged with bridge method [inline-methods] */
            public d A() {
                return new d(this);
            }

            protected a b0(a0 a0Var) {
                super.D(a0Var);
                return this;
            }

            public a c0(boolean z8) {
                this.H = z8;
                return this;
            }

            public a d0(boolean z8) {
                this.I = z8;
                return this;
            }

            public a e0(boolean z8) {
                this.F = z8;
                return this;
            }

            public a f0(boolean z8) {
                this.G = z8;
                return this;
            }

            public a g0(boolean z8) {
                this.M = z8;
                return this;
            }

            public a h0(boolean z8) {
                this.D = z8;
                return this;
            }

            public a i0(boolean z8) {
                this.B = z8;
                return this;
            }

            public a j0(boolean z8) {
                this.C = z8;
                return this;
            }

            public a k0(boolean z8) {
                this.J = z8;
                return this;
            }

            public a l0(boolean z8) {
                this.E = z8;
                return this;
            }

            public a m0(boolean z8) {
                this.K = z8;
                return this;
            }

            public a n0(boolean z8) {
                this.A = z8;
                return this;
            }

            @Override // n2.a0.a
            /* renamed from: o0, reason: merged with bridge method [inline-methods] */
            public a E(Context context) {
                super.E(context);
                return this;
            }

            @Deprecated
            public a p0(int i8, y0 y0Var, e eVar) {
                Map<y0, e> map = this.N.get(i8);
                if (map == null) {
                    map = new HashMap<>();
                    this.N.put(i8, map);
                }
                if (map.containsKey(y0Var) && m0.c(map.get(y0Var), eVar)) {
                    return this;
                }
                map.put(y0Var, eVar);
                return this;
            }

            public a r0(boolean z8) {
                this.L = z8;
                return this;
            }

            @Override // n2.a0.a
            /* renamed from: s0, reason: merged with bridge method [inline-methods] */
            public a G(int i8, int i9, boolean z8) {
                super.G(i8, i9, z8);
                return this;
            }

            @Override // n2.a0.a
            /* renamed from: t0, reason: merged with bridge method [inline-methods] */
            public a H(Context context, boolean z8) {
                super.H(context, z8);
                return this;
            }
        }

        static {
            d dVarA = new a().A();
            Y = dVarA;
            Z = dVarA;
            f14963a0 = new i.a() { // from class: n2.n
                @Override // v0.i.a
                public final v0.i a(Bundle bundle) {
                    return m.d.n(bundle);
                }
            };
        }

        private d(a aVar) {
            super(aVar);
            this.J = aVar.A;
            this.K = aVar.B;
            this.L = aVar.C;
            this.M = aVar.D;
            this.N = aVar.E;
            this.O = aVar.F;
            this.P = aVar.G;
            this.Q = aVar.H;
            this.R = aVar.I;
            this.S = aVar.J;
            this.T = aVar.K;
            this.U = aVar.L;
            this.V = aVar.M;
            this.W = aVar.N;
            this.X = aVar.O;
        }

        private static boolean f(SparseBooleanArray sparseBooleanArray, SparseBooleanArray sparseBooleanArray2) {
            int size = sparseBooleanArray.size();
            if (sparseBooleanArray2.size() != size) {
                return false;
            }
            for (int i8 = 0; i8 < size; i8++) {
                if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i8)) < 0) {
                    return false;
                }
            }
            return true;
        }

        private static boolean g(SparseArray<Map<y0, e>> sparseArray, SparseArray<Map<y0, e>> sparseArray2) {
            int size = sparseArray.size();
            if (sparseArray2.size() != size) {
                return false;
            }
            for (int i8 = 0; i8 < size; i8++) {
                int iIndexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i8));
                if (iIndexOfKey < 0 || !h(sparseArray.valueAt(i8), sparseArray2.valueAt(iIndexOfKey))) {
                    return false;
                }
            }
            return true;
        }

        private static boolean h(Map<y0, e> map, Map<y0, e> map2) {
            if (map2.size() != map.size()) {
                return false;
            }
            for (Map.Entry<y0, e> entry : map.entrySet()) {
                y0 key = entry.getKey();
                if (!map2.containsKey(key) || !m0.c(entry.getValue(), map2.get(key))) {
                    return false;
                }
            }
            return true;
        }

        public static d j(Context context) {
            return new a(context).A();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ d n(Bundle bundle) {
            return new a(bundle).A();
        }

        @Override // n2.a0
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || d.class != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            return super.equals(dVar) && this.J == dVar.J && this.K == dVar.K && this.L == dVar.L && this.M == dVar.M && this.N == dVar.N && this.O == dVar.O && this.P == dVar.P && this.Q == dVar.Q && this.R == dVar.R && this.S == dVar.S && this.T == dVar.T && this.U == dVar.U && this.V == dVar.V && f(this.X, dVar.X) && g(this.W, dVar.W);
        }

        @Override // n2.a0
        public int hashCode() {
            return ((((((((((((((((((((((((((super.hashCode() + 31) * 31) + (this.J ? 1 : 0)) * 31) + (this.K ? 1 : 0)) * 31) + (this.L ? 1 : 0)) * 31) + (this.M ? 1 : 0)) * 31) + (this.N ? 1 : 0)) * 31) + (this.O ? 1 : 0)) * 31) + (this.P ? 1 : 0)) * 31) + (this.Q ? 1 : 0)) * 31) + (this.R ? 1 : 0)) * 31) + (this.S ? 1 : 0)) * 31) + (this.T ? 1 : 0)) * 31) + (this.U ? 1 : 0)) * 31) + (this.V ? 1 : 0);
        }

        public a i() {
            return new a();
        }

        public boolean k(int i8) {
            return this.X.get(i8);
        }

        @Deprecated
        public e l(int i8, y0 y0Var) {
            Map<y0, e> map = this.W.get(i8);
            if (map != null) {
                return map.get(y0Var);
            }
            return null;
        }

        @Deprecated
        public boolean m(int i8, y0 y0Var) {
            Map<y0, e> map = this.W.get(i8);
            return map != null && map.containsKey(y0Var);
        }
    }

    public static final class e implements v0.i {

        /* renamed from: k, reason: collision with root package name */
        public static final i.a<e> f14964k = new i.a() { // from class: n2.o
            @Override // v0.i.a
            public final v0.i a(Bundle bundle) {
                return m.e.c(bundle);
            }
        };

        /* renamed from: g, reason: collision with root package name */
        public final int f14965g;

        /* renamed from: h, reason: collision with root package name */
        public final int[] f14966h;

        /* renamed from: i, reason: collision with root package name */
        public final int f14967i;

        /* renamed from: j, reason: collision with root package name */
        public final int f14968j;

        public e(int i8, int[] iArr, int i9) {
            this.f14965g = i8;
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            this.f14966h = iArrCopyOf;
            this.f14967i = iArr.length;
            this.f14968j = i9;
            Arrays.sort(iArrCopyOf);
        }

        private static String b(int i8) {
            return Integer.toString(i8, 36);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ e c(Bundle bundle) {
            boolean z8 = false;
            int i8 = bundle.getInt(b(0), -1);
            int[] intArray = bundle.getIntArray(b(1));
            int i9 = bundle.getInt(b(2), -1);
            if (i8 >= 0 && i9 >= 0) {
                z8 = true;
            }
            p2.a.a(z8);
            p2.a.e(intArray);
            return new e(i8, intArray, i9);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || e.class != obj.getClass()) {
                return false;
            }
            e eVar = (e) obj;
            return this.f14965g == eVar.f14965g && Arrays.equals(this.f14966h, eVar.f14966h) && this.f14968j == eVar.f14968j;
        }

        public int hashCode() {
            return (((this.f14965g * 31) + Arrays.hashCode(this.f14966h)) * 31) + this.f14968j;
        }
    }

    private static class f {

        /* renamed from: a, reason: collision with root package name */
        private final Spatializer f14969a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean f14970b;

        /* renamed from: c, reason: collision with root package name */
        private Handler f14971c;

        /* renamed from: d, reason: collision with root package name */
        private Spatializer.OnSpatializerStateChangedListener f14972d;

        class a implements Spatializer.OnSpatializerStateChangedListener {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ m f14973a;

            a(f fVar, m mVar) {
                this.f14973a = mVar;
            }

            @Override // android.media.Spatializer.OnSpatializerStateChangedListener
            public void onSpatializerAvailableChanged(Spatializer spatializer, boolean z8) {
                this.f14973a.P();
            }

            @Override // android.media.Spatializer.OnSpatializerStateChangedListener
            public void onSpatializerEnabledChanged(Spatializer spatializer, boolean z8) {
                this.f14973a.P();
            }
        }

        private f(Spatializer spatializer) {
            this.f14969a = spatializer;
            this.f14970b = spatializer.getImmersiveAudioLevel() != 0;
        }

        public static f g(Context context) {
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            if (audioManager == null) {
                return null;
            }
            return new f(audioManager.getSpatializer());
        }

        public boolean a(x0.e eVar, r1 r1Var) throws IllegalArgumentException {
            AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(m0.G(("audio/eac3-joc".equals(r1Var.f17538r) && r1Var.E == 16) ? 12 : r1Var.E));
            int i8 = r1Var.F;
            if (i8 != -1) {
                channelMask.setSampleRate(i8);
            }
            return this.f14969a.canBeSpatialized(eVar.b().f18450a, channelMask.build());
        }

        public void b(m mVar, Looper looper) {
            if (this.f14972d == null && this.f14971c == null) {
                this.f14972d = new a(this, mVar);
                Handler handler = new Handler(looper);
                this.f14971c = handler;
                this.f14969a.addOnSpatializerStateChangedListener(new p(handler), this.f14972d);
            }
        }

        public boolean c() {
            return this.f14969a.isAvailable();
        }

        public boolean d() {
            return this.f14969a.isEnabled();
        }

        public boolean e() {
            return this.f14970b;
        }

        public void f() {
            Spatializer.OnSpatializerStateChangedListener onSpatializerStateChangedListener = this.f14972d;
            if (onSpatializerStateChangedListener == null || this.f14971c == null) {
                return;
            }
            this.f14969a.removeOnSpatializerStateChangedListener(onSpatializerStateChangedListener);
            ((Handler) m0.j(this.f14971c)).removeCallbacksAndMessages(null);
            this.f14971c = null;
            this.f14972d = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class g extends h<g> implements Comparable<g> {

        /* renamed from: k, reason: collision with root package name */
        private final int f14974k;

        /* renamed from: l, reason: collision with root package name */
        private final boolean f14975l;

        /* renamed from: m, reason: collision with root package name */
        private final boolean f14976m;

        /* renamed from: n, reason: collision with root package name */
        private final boolean f14977n;

        /* renamed from: o, reason: collision with root package name */
        private final int f14978o;

        /* renamed from: p, reason: collision with root package name */
        private final int f14979p;

        /* renamed from: q, reason: collision with root package name */
        private final int f14980q;

        /* renamed from: r, reason: collision with root package name */
        private final int f14981r;

        /* renamed from: s, reason: collision with root package name */
        private final boolean f14982s;

        public g(int i8, w0 w0Var, int i9, d dVar, int i10, String str) {
            int iB;
            super(i8, w0Var, i9);
            int i11 = 0;
            this.f14975l = m.I(i10, false);
            int i12 = this.f14986j.f17530j & (dVar.A ^ (-1));
            this.f14976m = (i12 & 1) != 0;
            this.f14977n = (i12 & 2) != 0;
            int i13 = Integer.MAX_VALUE;
            com.google.common.collect.q<String> qVarS = dVar.f14880y.isEmpty() ? com.google.common.collect.q.s("") : dVar.f14880y;
            int i14 = 0;
            while (true) {
                if (i14 >= qVarS.size()) {
                    iB = 0;
                    break;
                }
                iB = m.B(this.f14986j, qVarS.get(i14), dVar.B);
                if (iB > 0) {
                    i13 = i14;
                    break;
                }
                i14++;
            }
            this.f14978o = i13;
            this.f14979p = iB;
            int iE = m.E(this.f14986j.f17531k, dVar.f14881z);
            this.f14980q = iE;
            this.f14982s = (this.f14986j.f17531k & 1088) != 0;
            int iB2 = m.B(this.f14986j, str, m.Q(str) == null);
            this.f14981r = iB2;
            boolean z8 = iB > 0 || (dVar.f14880y.isEmpty() && iE > 0) || this.f14976m || (this.f14977n && iB2 > 0);
            if (m.I(i10, dVar.T) && z8) {
                i11 = 1;
            }
            this.f14974k = i11;
        }

        public static int f(List<g> list, List<g> list2) {
            return list.get(0).compareTo(list2.get(0));
        }

        public static com.google.common.collect.q<g> j(int i8, w0 w0Var, d dVar, int[] iArr, String str) {
            q.a aVarL = com.google.common.collect.q.l();
            for (int i9 = 0; i9 < w0Var.f17020g; i9++) {
                aVarL.a(new g(i8, w0Var, i9, dVar, iArr[i9], str));
            }
            return aVarL.h();
        }

        @Override // n2.m.h
        public int a() {
            return this.f14974k;
        }

        @Override // java.lang.Comparable
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public int compareTo(g gVar) {
            com.google.common.collect.k kVarD = com.google.common.collect.k.j().g(this.f14975l, gVar.f14975l).f(Integer.valueOf(this.f14978o), Integer.valueOf(gVar.f14978o), h0.b().d()).d(this.f14979p, gVar.f14979p).d(this.f14980q, gVar.f14980q).g(this.f14976m, gVar.f14976m).f(Boolean.valueOf(this.f14977n), Boolean.valueOf(gVar.f14977n), this.f14979p == 0 ? h0.b() : h0.b().d()).d(this.f14981r, gVar.f14981r);
            if (this.f14980q == 0) {
                kVarD = kVarD.h(this.f14982s, gVar.f14982s);
            }
            return kVarD.i();
        }

        @Override // n2.m.h
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public boolean c(g gVar) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static abstract class h<T extends h<T>> {

        /* renamed from: g, reason: collision with root package name */
        public final int f14983g;

        /* renamed from: h, reason: collision with root package name */
        public final w0 f14984h;

        /* renamed from: i, reason: collision with root package name */
        public final int f14985i;

        /* renamed from: j, reason: collision with root package name */
        public final r1 f14986j;

        public interface a<T extends h<T>> {
            List<T> a(int i8, w0 w0Var, int[] iArr);
        }

        public h(int i8, w0 w0Var, int i9) {
            this.f14983g = i8;
            this.f14984h = w0Var;
            this.f14985i = i9;
            this.f14986j = w0Var.b(i9);
        }

        public abstract int a();

        public abstract boolean c(T t8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class i extends h<i> {

        /* renamed from: k, reason: collision with root package name */
        private final boolean f14987k;

        /* renamed from: l, reason: collision with root package name */
        private final d f14988l;

        /* renamed from: m, reason: collision with root package name */
        private final boolean f14989m;

        /* renamed from: n, reason: collision with root package name */
        private final boolean f14990n;

        /* renamed from: o, reason: collision with root package name */
        private final int f14991o;

        /* renamed from: p, reason: collision with root package name */
        private final int f14992p;

        /* renamed from: q, reason: collision with root package name */
        private final int f14993q;

        /* renamed from: r, reason: collision with root package name */
        private final int f14994r;

        /* renamed from: s, reason: collision with root package name */
        private final boolean f14995s;

        /* renamed from: t, reason: collision with root package name */
        private final boolean f14996t;

        /* renamed from: u, reason: collision with root package name */
        private final int f14997u;

        /* renamed from: v, reason: collision with root package name */
        private final boolean f14998v;

        /* renamed from: w, reason: collision with root package name */
        private final boolean f14999w;

        /* renamed from: x, reason: collision with root package name */
        private final int f15000x;

        /* JADX WARN: Removed duplicated region for block: B:31:0x004b  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x0079  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public i(int r5, u1.w0 r6, int r7, n2.m.d r8, int r9, int r10, boolean r11) {
            /*
                Method dump skipped, instructions count: 248
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: n2.m.i.<init>(int, u1.w0, int, n2.m$d, int, int, boolean):void");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int j(i iVar, i iVar2) {
            com.google.common.collect.k kVarG = com.google.common.collect.k.j().g(iVar.f14990n, iVar2.f14990n).d(iVar.f14994r, iVar2.f14994r).g(iVar.f14995s, iVar2.f14995s).g(iVar.f14987k, iVar2.f14987k).g(iVar.f14989m, iVar2.f14989m).f(Integer.valueOf(iVar.f14993q), Integer.valueOf(iVar2.f14993q), h0.b().d()).g(iVar.f14998v, iVar2.f14998v).g(iVar.f14999w, iVar2.f14999w);
            if (iVar.f14998v && iVar.f14999w) {
                kVarG = kVarG.d(iVar.f15000x, iVar2.f15000x);
            }
            return kVarG.i();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int k(i iVar, i iVar2) {
            h0 h0VarD = (iVar.f14987k && iVar.f14990n) ? m.f14936k : m.f14936k.d();
            return com.google.common.collect.k.j().f(Integer.valueOf(iVar.f14991o), Integer.valueOf(iVar2.f14991o), iVar.f14988l.C ? m.f14936k.d() : m.f14937l).f(Integer.valueOf(iVar.f14992p), Integer.valueOf(iVar2.f14992p), h0VarD).f(Integer.valueOf(iVar.f14991o), Integer.valueOf(iVar2.f14991o), h0VarD).i();
        }

        public static int m(List<i> list, List<i> list2) {
            return com.google.common.collect.k.j().f((i) Collections.max(list, new Comparator() { // from class: n2.q
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return m.i.j((m.i) obj, (m.i) obj2);
                }
            }), (i) Collections.max(list2, new Comparator() { // from class: n2.q
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return m.i.j((m.i) obj, (m.i) obj2);
                }
            }), new Comparator() { // from class: n2.q
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return m.i.j((m.i) obj, (m.i) obj2);
                }
            }).d(list.size(), list2.size()).f((i) Collections.max(list, new Comparator() { // from class: n2.r
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return m.i.k((m.i) obj, (m.i) obj2);
                }
            }), (i) Collections.max(list2, new Comparator() { // from class: n2.r
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return m.i.k((m.i) obj, (m.i) obj2);
                }
            }), new Comparator() { // from class: n2.r
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return m.i.k((m.i) obj, (m.i) obj2);
                }
            }).i();
        }

        public static com.google.common.collect.q<i> n(int i8, w0 w0Var, d dVar, int[] iArr, int i9) {
            int iC = m.C(w0Var, dVar.f14870o, dVar.f14871p, dVar.f14872q);
            q.a aVarL = com.google.common.collect.q.l();
            for (int i10 = 0; i10 < w0Var.f17020g; i10++) {
                int iF = w0Var.b(i10).f();
                aVarL.a(new i(i8, w0Var, i10, dVar, iArr[i10], i9, iC == Integer.MAX_VALUE || (iF != -1 && iF <= iC)));
            }
            return aVarL.h();
        }

        private int o(int i8, int i9) {
            if ((this.f14986j.f17531k & 16384) != 0 || !m.I(i8, this.f14988l.T)) {
                return 0;
            }
            if (!this.f14987k && !this.f14988l.J) {
                return 0;
            }
            if (m.I(i8, false) && this.f14989m && this.f14987k && this.f14986j.f17534n != -1) {
                d dVar = this.f14988l;
                if (!dVar.D && !dVar.C && (i8 & i9) != 0) {
                    return 2;
                }
            }
            return 1;
        }

        @Override // n2.m.h
        public int a() {
            return this.f14997u;
        }

        @Override // n2.m.h
        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public boolean c(i iVar) {
            return (this.f14996t || m0.c(this.f14986j.f17538r, iVar.f14986j.f17538r)) && (this.f14988l.M || (this.f14998v == iVar.f14998v && this.f14999w == iVar.f14999w));
        }
    }

    public m(Context context) {
        this(context, new a.b());
    }

    public m(Context context, a0 a0Var, t.b bVar) {
        this(a0Var, bVar, context);
    }

    public m(Context context, t.b bVar) {
        this(context, d.j(context), bVar);
    }

    private m(a0 a0Var, t.b bVar, Context context) {
        d dVarA;
        this.f14938d = new Object();
        this.f14939e = context != null ? context.getApplicationContext() : null;
        this.f14940f = bVar;
        if (a0Var instanceof d) {
            dVarA = (d) a0Var;
        } else {
            dVarA = (context == null ? d.Y : d.j(context)).i().b0(a0Var).A();
        }
        this.f14942h = dVarA;
        this.f14944j = x0.e.f18442m;
        boolean z8 = context != null && m0.w0(context);
        this.f14941g = z8;
        if (!z8 && context != null && m0.f15859a >= 32) {
            this.f14943i = f.g(context);
        }
        if (this.f14942h.S && context == null) {
            p2.r.i("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    private static void A(y0 y0Var, a0 a0Var, Map<Integer, y> map) {
        y yVar;
        for (int i8 = 0; i8 < y0Var.f17032g; i8++) {
            y yVar2 = a0Var.E.get(y0Var.b(i8));
            if (yVar2 != null && ((yVar = map.get(Integer.valueOf(yVar2.b()))) == null || (yVar.f15022h.isEmpty() && !yVar2.f15022h.isEmpty()))) {
                map.put(Integer.valueOf(yVar2.b()), yVar2);
            }
        }
    }

    protected static int B(r1 r1Var, String str, boolean z8) {
        if (!TextUtils.isEmpty(str) && str.equals(r1Var.f17529i)) {
            return 4;
        }
        String strQ = Q(str);
        String strQ2 = Q(r1Var.f17529i);
        if (strQ2 == null || strQ == null) {
            return (z8 && strQ2 == null) ? 1 : 0;
        }
        if (strQ2.startsWith(strQ) || strQ.startsWith(strQ2)) {
            return 3;
        }
        return m0.R0(strQ2, "-")[0].equals(m0.R0(strQ, "-")[0]) ? 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int C(w0 w0Var, int i8, int i9, boolean z8) {
        int i10;
        int i11 = Integer.MAX_VALUE;
        if (i8 != Integer.MAX_VALUE && i9 != Integer.MAX_VALUE) {
            for (int i12 = 0; i12 < w0Var.f17020g; i12++) {
                r1 r1VarB = w0Var.b(i12);
                int i13 = r1VarB.f17543w;
                if (i13 > 0 && (i10 = r1VarB.f17544x) > 0) {
                    Point pointD = D(z8, i8, i9, i13, i10);
                    int i14 = r1VarB.f17543w;
                    int i15 = r1VarB.f17544x;
                    int i16 = i14 * i15;
                    if (i14 >= ((int) (pointD.x * 0.98f)) && i15 >= ((int) (pointD.y * 0.98f)) && i16 < i11) {
                        i11 = i16;
                    }
                }
            }
        }
        return i11;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.graphics.Point D(boolean r3, int r4, int r5, int r6, int r7) {
        /*
            if (r3 == 0) goto L10
            r3 = 1
            r0 = 0
            if (r6 <= r7) goto L8
            r1 = 1
            goto L9
        L8:
            r1 = 0
        L9:
            if (r4 <= r5) goto Lc
            goto Ld
        Lc:
            r3 = 0
        Ld:
            if (r1 == r3) goto L10
            goto L13
        L10:
            r2 = r5
            r5 = r4
            r4 = r2
        L13:
            int r3 = r6 * r4
            int r0 = r7 * r5
            if (r3 < r0) goto L23
            android.graphics.Point r3 = new android.graphics.Point
            int r4 = p2.m0.l(r0, r6)
            r3.<init>(r5, r4)
            return r3
        L23:
            android.graphics.Point r5 = new android.graphics.Point
            int r3 = p2.m0.l(r3, r7)
            r5.<init>(r3, r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: n2.m.D(boolean, int, int, int, int):android.graphics.Point");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int E(int i8, int i9) {
        if (i8 == 0 || i8 != i9) {
            return Integer.bitCount(i8 & i9);
        }
        return Integer.MAX_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int F(String str) {
        if (str == null) {
            return 0;
        }
        switch (str) {
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean G(r1 r1Var) {
        boolean z8;
        f fVar;
        f fVar2;
        synchronized (this.f14938d) {
            z8 = !this.f14942h.S || this.f14941g || r1Var.E <= 2 || (H(r1Var) && (m0.f15859a < 32 || (fVar2 = this.f14943i) == null || !fVar2.e())) || (m0.f15859a >= 32 && (fVar = this.f14943i) != null && fVar.e() && this.f14943i.c() && this.f14943i.d() && this.f14943i.a(this.f14944j, r1Var));
        }
        return z8;
    }

    private static boolean H(r1 r1Var) {
        String str = r1Var.f17538r;
        if (str == null) {
            return false;
        }
        str.hashCode();
        switch (str) {
        }
        return false;
    }

    protected static boolean I(int i8, boolean z8) {
        int iF = e3.f(i8);
        return iF == 4 || (z8 && iF == 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List J(d dVar, boolean z8, int i8, w0 w0Var, int[] iArr) {
        return b.j(i8, w0Var, dVar, iArr, z8, new s2.k() { // from class: n2.l
            @Override // s2.k
            public final boolean apply(Object obj) {
                return this.f14935g.G((r1) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List K(d dVar, String str, int i8, w0 w0Var, int[] iArr) {
        return g.j(i8, w0Var, dVar, iArr, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List L(d dVar, int[] iArr, int i8, w0 w0Var, int[] iArr2) {
        return i.n(i8, w0Var, dVar, iArr2, iArr[i8]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int M(Integer num, Integer num2) {
        if (num.intValue() == -1) {
            return num2.intValue() == -1 ? 0 : -1;
        }
        if (num2.intValue() == -1) {
            return 1;
        }
        return num.intValue() - num2.intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int N(Integer num, Integer num2) {
        return 0;
    }

    private static void O(v.a aVar, int[][][] iArr, g3[] g3VarArr, t[] tVarArr) {
        boolean z8;
        boolean z9 = false;
        int i8 = -1;
        int i9 = -1;
        for (int i10 = 0; i10 < aVar.d(); i10++) {
            int iE = aVar.e(i10);
            t tVar = tVarArr[i10];
            if ((iE == 1 || iE == 2) && tVar != null && R(iArr[i10], aVar.f(i10), tVar)) {
                if (iE == 1) {
                    if (i9 != -1) {
                        z8 = false;
                        break;
                    }
                    i9 = i10;
                } else {
                    if (i8 != -1) {
                        z8 = false;
                        break;
                    }
                    i8 = i10;
                }
            }
        }
        z8 = true;
        if (i9 != -1 && i8 != -1) {
            z9 = true;
        }
        if (z8 && z9) {
            g3 g3Var = new g3(true);
            g3VarArr[i9] = g3Var;
            g3VarArr[i8] = g3Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P() {
        boolean z8;
        f fVar;
        synchronized (this.f14938d) {
            z8 = this.f14942h.S && !this.f14941g && m0.f15859a >= 32 && (fVar = this.f14943i) != null && fVar.e();
        }
        if (z8) {
            c();
        }
    }

    protected static String Q(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    private static boolean R(int[][] iArr, y0 y0Var, t tVar) {
        if (tVar == null) {
            return false;
        }
        int iC = y0Var.c(tVar.a());
        for (int i8 = 0; i8 < tVar.length(); i8++) {
            if (e3.h(iArr[iC][tVar.d(i8)]) != 32) {
                return false;
            }
        }
        return true;
    }

    private <T extends h<T>> Pair<t.a, Integer> W(int i8, v.a aVar, int[][][] iArr, h.a<T> aVar2, Comparator<List<T>> comparator) {
        int i9;
        RandomAccess randomAccessS;
        v.a aVar3 = aVar;
        ArrayList arrayList = new ArrayList();
        int iD = aVar.d();
        int i10 = 0;
        while (i10 < iD) {
            if (i8 == aVar3.e(i10)) {
                y0 y0VarF = aVar3.f(i10);
                for (int i11 = 0; i11 < y0VarF.f17032g; i11++) {
                    w0 w0VarB = y0VarF.b(i11);
                    List<T> listA = aVar2.a(i10, w0VarB, iArr[i10][i11]);
                    boolean[] zArr = new boolean[w0VarB.f17020g];
                    int i12 = 0;
                    while (i12 < w0VarB.f17020g) {
                        T t8 = listA.get(i12);
                        int iA = t8.a();
                        if (zArr[i12] || iA == 0) {
                            i9 = iD;
                        } else {
                            if (iA == 1) {
                                randomAccessS = com.google.common.collect.q.s(t8);
                                i9 = iD;
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(t8);
                                int i13 = i12 + 1;
                                while (i13 < w0VarB.f17020g) {
                                    T t9 = listA.get(i13);
                                    int i14 = iD;
                                    if (t9.a() == 2 && t8.c(t9)) {
                                        arrayList2.add(t9);
                                        zArr[i13] = true;
                                    }
                                    i13++;
                                    iD = i14;
                                }
                                i9 = iD;
                                randomAccessS = arrayList2;
                            }
                            arrayList.add(randomAccessS);
                        }
                        i12++;
                        iD = i9;
                    }
                }
            }
            i10++;
            aVar3 = aVar;
            iD = iD;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i15 = 0; i15 < list.size(); i15++) {
            iArr2[i15] = ((h) list.get(i15)).f14985i;
        }
        h hVar = (h) list.get(0);
        return Pair.create(new t.a(hVar.f14984h, iArr2), Integer.valueOf(hVar.f14983g));
    }

    private static void y(v.a aVar, d dVar, t.a[] aVarArr) {
        int iD = aVar.d();
        for (int i8 = 0; i8 < iD; i8++) {
            y0 y0VarF = aVar.f(i8);
            if (dVar.m(i8, y0VarF)) {
                e eVarL = dVar.l(i8, y0VarF);
                aVarArr[i8] = (eVarL == null || eVarL.f14966h.length == 0) ? null : new t.a(y0VarF.b(eVarL.f14965g), eVarL.f14966h, eVarL.f14968j);
            }
        }
    }

    private static void z(v.a aVar, a0 a0Var, t.a[] aVarArr) {
        int iD = aVar.d();
        HashMap map = new HashMap();
        for (int i8 = 0; i8 < iD; i8++) {
            A(aVar.f(i8), a0Var, map);
        }
        A(aVar.h(), a0Var, map);
        for (int i9 = 0; i9 < iD; i9++) {
            y yVar = (y) map.get(Integer.valueOf(aVar.e(i9)));
            if (yVar != null) {
                aVarArr[i9] = (yVar.f15022h.isEmpty() || aVar.f(i9).c(yVar.f15021g) == -1) ? null : new t.a(yVar.f15021g, u2.d.k(yVar.f15022h));
            }
        }
    }

    protected t.a[] S(v.a aVar, int[][][] iArr, int[] iArr2, d dVar) throws v0.r {
        String str;
        int iD = aVar.d();
        t.a[] aVarArr = new t.a[iD];
        Pair<t.a, Integer> pairX = X(aVar, iArr, iArr2, dVar);
        if (pairX != null) {
            aVarArr[((Integer) pairX.second).intValue()] = (t.a) pairX.first;
        }
        Pair<t.a, Integer> pairT = T(aVar, iArr, iArr2, dVar);
        if (pairT != null) {
            aVarArr[((Integer) pairT.second).intValue()] = (t.a) pairT.first;
        }
        if (pairT == null) {
            str = null;
        } else {
            Object obj = pairT.first;
            str = ((t.a) obj).f15006a.b(((t.a) obj).f15007b[0]).f17529i;
        }
        Pair<t.a, Integer> pairV = V(aVar, iArr, dVar, str);
        if (pairV != null) {
            aVarArr[((Integer) pairV.second).intValue()] = (t.a) pairV.first;
        }
        for (int i8 = 0; i8 < iD; i8++) {
            int iE = aVar.e(i8);
            if (iE != 2 && iE != 1 && iE != 3) {
                aVarArr[i8] = U(iE, aVar.f(i8), iArr[i8], dVar);
            }
        }
        return aVarArr;
    }

    protected Pair<t.a, Integer> T(v.a aVar, int[][][] iArr, int[] iArr2, final d dVar) throws v0.r {
        final boolean z8 = false;
        int i8 = 0;
        while (true) {
            if (i8 < aVar.d()) {
                if (2 == aVar.e(i8) && aVar.f(i8).f17032g > 0) {
                    z8 = true;
                    break;
                }
                i8++;
            } else {
                break;
            }
        }
        return W(1, aVar, iArr, new h.a() { // from class: n2.k
            @Override // n2.m.h.a
            public final List a(int i9, w0 w0Var, int[] iArr3) {
                return this.f14932a.J(dVar, z8, i9, w0Var, iArr3);
            }
        }, new Comparator() { // from class: n2.f
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return m.b.f((List) obj, (List) obj2);
            }
        });
    }

    protected t.a U(int i8, y0 y0Var, int[][] iArr, d dVar) throws v0.r {
        w0 w0Var = null;
        c cVar = null;
        int i9 = 0;
        for (int i10 = 0; i10 < y0Var.f17032g; i10++) {
            w0 w0VarB = y0Var.b(i10);
            int[] iArr2 = iArr[i10];
            for (int i11 = 0; i11 < w0VarB.f17020g; i11++) {
                if (I(iArr2[i11], dVar.T)) {
                    c cVar2 = new c(w0VarB.b(i11), iArr2[i11]);
                    if (cVar == null || cVar2.compareTo(cVar) > 0) {
                        w0Var = w0VarB;
                        i9 = i11;
                        cVar = cVar2;
                    }
                }
            }
        }
        if (w0Var == null) {
            return null;
        }
        return new t.a(w0Var, i9);
    }

    protected Pair<t.a, Integer> V(v.a aVar, int[][][] iArr, final d dVar, final String str) throws v0.r {
        return W(3, aVar, iArr, new h.a() { // from class: n2.i
            @Override // n2.m.h.a
            public final List a(int i8, w0 w0Var, int[] iArr2) {
                return m.K(dVar, str, i8, w0Var, iArr2);
            }
        }, new Comparator() { // from class: n2.g
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return m.g.f((List) obj, (List) obj2);
            }
        });
    }

    protected Pair<t.a, Integer> X(v.a aVar, int[][][] iArr, final int[] iArr2, final d dVar) throws v0.r {
        return W(2, aVar, iArr, new h.a() { // from class: n2.j
            @Override // n2.m.h.a
            public final List a(int i8, w0 w0Var, int[] iArr3) {
                return m.L(dVar, iArr2, i8, w0Var, iArr3);
            }
        }, new Comparator() { // from class: n2.h
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return m.i.m((List) obj, (List) obj2);
            }
        });
    }

    @Override // n2.c0
    public boolean d() {
        return true;
    }

    @Override // n2.c0
    public void f() {
        f fVar;
        synchronized (this.f14938d) {
            if (m0.f15859a >= 32 && (fVar = this.f14943i) != null) {
                fVar.f();
            }
        }
        super.f();
    }

    @Override // n2.c0
    public void h(x0.e eVar) {
        boolean z8;
        synchronized (this.f14938d) {
            z8 = !this.f14944j.equals(eVar);
            this.f14944j = eVar;
        }
        if (z8) {
            P();
        }
    }

    @Override // n2.v
    protected final Pair<g3[], t[]> l(v.a aVar, int[][][] iArr, int[] iArr2, x.b bVar, r3 r3Var) throws v0.r {
        d dVar;
        f fVar;
        synchronized (this.f14938d) {
            dVar = this.f14942h;
            if (dVar.S && m0.f15859a >= 32 && (fVar = this.f14943i) != null) {
                fVar.b(this, (Looper) p2.a.h(Looper.myLooper()));
            }
        }
        int iD = aVar.d();
        t.a[] aVarArrS = S(aVar, iArr, iArr2, dVar);
        z(aVar, dVar, aVarArrS);
        y(aVar, dVar, aVarArrS);
        for (int i8 = 0; i8 < iD; i8++) {
            int iE = aVar.e(i8);
            if (dVar.k(i8) || dVar.F.contains(Integer.valueOf(iE))) {
                aVarArrS[i8] = null;
            }
        }
        t[] tVarArrA = this.f14940f.a(aVarArrS, a(), bVar, r3Var);
        g3[] g3VarArr = new g3[iD];
        for (int i9 = 0; i9 < iD; i9++) {
            boolean z8 = true;
            if ((dVar.k(i9) || dVar.F.contains(Integer.valueOf(aVar.e(i9)))) || (aVar.e(i9) != -2 && tVarArrA[i9] == null)) {
                z8 = false;
            }
            g3VarArr[i9] = z8 ? g3.f17290b : null;
        }
        if (dVar.U) {
            O(aVar, iArr, g3VarArr, tVarArrA);
        }
        return Pair.create(g3VarArr, tVarArrA);
    }
}
