package z1;

import a1.d0;
import a1.e0;
import android.net.Uri;
import android.os.Handler;
import android.util.SparseIntArray;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.k;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import com.google.common.collect.q;
import com.google.common.collect.t;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import n2.b0;
import o2.h0;
import o2.i0;
import p2.a0;
import p2.m0;
import p2.v;
import u1.e0;
import u1.o0;
import u1.p0;
import u1.q0;
import u1.w0;
import u1.y0;
import v0.i3;
import v0.m2;
import v0.r1;
import v0.s1;
import z1.f;

/* loaded from: classes.dex */
final class p implements i0.b<w1.f>, i0.f, q0, a1.n, o0.d {

    /* renamed from: e0, reason: collision with root package name */
    private static final Set<Integer> f19306e0 = Collections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    private w1.f A;
    private d[] B;
    private Set<Integer> D;
    private SparseIntArray E;
    private e0 F;
    private int G;
    private int H;
    private boolean I;
    private boolean J;
    private int K;
    private r1 L;
    private r1 M;
    private boolean N;
    private y0 O;
    private Set<w0> P;
    private int[] Q;
    private int R;
    private boolean S;
    private boolean[] T;
    private boolean[] U;
    private long V;
    private long W;
    private boolean X;
    private boolean Y;
    private boolean Z;

    /* renamed from: a0, reason: collision with root package name */
    private boolean f19307a0;

    /* renamed from: b0, reason: collision with root package name */
    private long f19308b0;

    /* renamed from: c0, reason: collision with root package name */
    private DrmInitData f19309c0;

    /* renamed from: d0, reason: collision with root package name */
    private i f19310d0;

    /* renamed from: g, reason: collision with root package name */
    private final String f19311g;

    /* renamed from: h, reason: collision with root package name */
    private final int f19312h;

    /* renamed from: i, reason: collision with root package name */
    private final b f19313i;

    /* renamed from: j, reason: collision with root package name */
    private final f f19314j;

    /* renamed from: k, reason: collision with root package name */
    private final o2.b f19315k;

    /* renamed from: l, reason: collision with root package name */
    private final r1 f19316l;

    /* renamed from: m, reason: collision with root package name */
    private final com.google.android.exoplayer2.drm.l f19317m;

    /* renamed from: n, reason: collision with root package name */
    private final k.a f19318n;

    /* renamed from: o, reason: collision with root package name */
    private final h0 f19319o;

    /* renamed from: q, reason: collision with root package name */
    private final e0.a f19321q;

    /* renamed from: r, reason: collision with root package name */
    private final int f19322r;

    /* renamed from: t, reason: collision with root package name */
    private final ArrayList<i> f19324t;

    /* renamed from: u, reason: collision with root package name */
    private final List<i> f19325u;

    /* renamed from: v, reason: collision with root package name */
    private final Runnable f19326v;

    /* renamed from: w, reason: collision with root package name */
    private final Runnable f19327w;

    /* renamed from: x, reason: collision with root package name */
    private final Handler f19328x;

    /* renamed from: y, reason: collision with root package name */
    private final ArrayList<l> f19329y;

    /* renamed from: z, reason: collision with root package name */
    private final Map<String, DrmInitData> f19330z;

    /* renamed from: p, reason: collision with root package name */
    private final i0 f19320p = new i0("Loader:HlsSampleStreamWrapper");

    /* renamed from: s, reason: collision with root package name */
    private final f.b f19323s = new f.b();
    private int[] C = new int[0];

    public interface b extends q0.a<p> {
        void b();

        void r(Uri uri);
    }

    private static class c implements a1.e0 {

        /* renamed from: g, reason: collision with root package name */
        private static final r1 f19331g = new r1.b().e0("application/id3").E();

        /* renamed from: h, reason: collision with root package name */
        private static final r1 f19332h = new r1.b().e0("application/x-emsg").E();

        /* renamed from: a, reason: collision with root package name */
        private final p1.a f19333a = new p1.a();

        /* renamed from: b, reason: collision with root package name */
        private final a1.e0 f19334b;

        /* renamed from: c, reason: collision with root package name */
        private final r1 f19335c;

        /* renamed from: d, reason: collision with root package name */
        private r1 f19336d;

        /* renamed from: e, reason: collision with root package name */
        private byte[] f19337e;

        /* renamed from: f, reason: collision with root package name */
        private int f19338f;

        public c(a1.e0 e0Var, int i8) {
            r1 r1Var;
            this.f19334b = e0Var;
            if (i8 == 1) {
                r1Var = f19331g;
            } else {
                if (i8 != 3) {
                    throw new IllegalArgumentException("Unknown metadataType: " + i8);
                }
                r1Var = f19332h;
            }
            this.f19335c = r1Var;
            this.f19337e = new byte[0];
            this.f19338f = 0;
        }

        private boolean g(EventMessage eventMessage) {
            r1 r1VarF = eventMessage.f();
            return r1VarF != null && m0.c(this.f19335c.f17538r, r1VarF.f17538r);
        }

        private void h(int i8) {
            byte[] bArr = this.f19337e;
            if (bArr.length < i8) {
                this.f19337e = Arrays.copyOf(bArr, i8 + (i8 / 2));
            }
        }

        private a0 i(int i8, int i9) {
            int i10 = this.f19338f - i9;
            a0 a0Var = new a0(Arrays.copyOfRange(this.f19337e, i10 - i8, i10));
            byte[] bArr = this.f19337e;
            System.arraycopy(bArr, i10, bArr, 0, i9);
            this.f19338f = i9;
            return a0Var;
        }

        @Override // a1.e0
        public void a(a0 a0Var, int i8, int i9) {
            h(this.f19338f + i8);
            a0Var.j(this.f19337e, this.f19338f, i8);
            this.f19338f += i8;
        }

        @Override // a1.e0
        public void b(r1 r1Var) {
            this.f19336d = r1Var;
            this.f19334b.b(this.f19335c);
        }

        @Override // a1.e0
        public /* synthetic */ int c(o2.i iVar, int i8, boolean z8) {
            return d0.a(this, iVar, i8, z8);
        }

        @Override // a1.e0
        public /* synthetic */ void d(a0 a0Var, int i8) {
            d0.b(this, a0Var, i8);
        }

        @Override // a1.e0
        public int e(o2.i iVar, int i8, boolean z8, int i9) throws IOException {
            h(this.f19338f + i8);
            int i10 = iVar.read(this.f19337e, this.f19338f, i8);
            if (i10 != -1) {
                this.f19338f += i10;
                return i10;
            }
            if (z8) {
                return -1;
            }
            throw new EOFException();
        }

        @Override // a1.e0
        public void f(long j8, int i8, int i9, int i10, e0.a aVar) {
            p2.a.e(this.f19336d);
            a0 a0VarI = i(i9, i10);
            if (!m0.c(this.f19336d.f17538r, this.f19335c.f17538r)) {
                if (!"application/x-emsg".equals(this.f19336d.f17538r)) {
                    p2.r.i("HlsSampleStreamWrapper", "Ignoring sample for unsupported format: " + this.f19336d.f17538r);
                    return;
                }
                EventMessage eventMessageC = this.f19333a.c(a0VarI);
                if (!g(eventMessageC)) {
                    p2.r.i("HlsSampleStreamWrapper", String.format("Ignoring EMSG. Expected it to contain wrapped %s but actual wrapped format: %s", this.f19335c.f17538r, eventMessageC.f()));
                    return;
                }
                a0VarI = new a0((byte[]) p2.a.e(eventMessageC.o()));
            }
            int iA = a0VarI.a();
            this.f19334b.d(a0VarI, iA);
            this.f19334b.f(j8, i8, iA, i10, aVar);
        }
    }

    private static final class d extends o0 {
        private final Map<String, DrmInitData> H;
        private DrmInitData I;

        private d(o2.b bVar, com.google.android.exoplayer2.drm.l lVar, k.a aVar, Map<String, DrmInitData> map) {
            super(bVar, lVar, aVar);
            this.H = map;
        }

        private Metadata h0(Metadata metadata) {
            if (metadata == null) {
                return null;
            }
            int iD = metadata.d();
            int i8 = 0;
            int i9 = 0;
            while (true) {
                if (i9 >= iD) {
                    i9 = -1;
                    break;
                }
                Metadata.Entry entryC = metadata.c(i9);
                if ((entryC instanceof PrivFrame) && "com.apple.streaming.transportStreamTimestamp".equals(((PrivFrame) entryC).f4612h)) {
                    break;
                }
                i9++;
            }
            if (i9 == -1) {
                return metadata;
            }
            if (iD == 1) {
                return null;
            }
            Metadata.Entry[] entryArr = new Metadata.Entry[iD - 1];
            while (i8 < iD) {
                if (i8 != i9) {
                    entryArr[i8 < i9 ? i8 : i8 - 1] = metadata.c(i8);
                }
                i8++;
            }
            return new Metadata(entryArr);
        }

        @Override // u1.o0, a1.e0
        public void f(long j8, int i8, int i9, int i10, e0.a aVar) {
            super.f(j8, i8, i9, i10, aVar);
        }

        public void i0(DrmInitData drmInitData) {
            this.I = drmInitData;
            I();
        }

        public void j0(i iVar) {
            f0(iVar.f19264k);
        }

        @Override // u1.o0
        public r1 w(r1 r1Var) {
            DrmInitData drmInitData;
            DrmInitData drmInitData2 = this.I;
            if (drmInitData2 == null) {
                drmInitData2 = r1Var.f17541u;
            }
            if (drmInitData2 != null && (drmInitData = this.H.get(drmInitData2.f4429i)) != null) {
                drmInitData2 = drmInitData;
            }
            Metadata metadataH0 = h0(r1Var.f17536p);
            if (drmInitData2 != r1Var.f17541u || metadataH0 != r1Var.f17536p) {
                r1Var = r1Var.b().M(drmInitData2).X(metadataH0).E();
            }
            return super.w(r1Var);
        }
    }

    public p(String str, int i8, b bVar, f fVar, Map<String, DrmInitData> map, o2.b bVar2, long j8, r1 r1Var, com.google.android.exoplayer2.drm.l lVar, k.a aVar, h0 h0Var, e0.a aVar2, int i9) {
        this.f19311g = str;
        this.f19312h = i8;
        this.f19313i = bVar;
        this.f19314j = fVar;
        this.f19330z = map;
        this.f19315k = bVar2;
        this.f19316l = r1Var;
        this.f19317m = lVar;
        this.f19318n = aVar;
        this.f19319o = h0Var;
        this.f19321q = aVar2;
        this.f19322r = i9;
        Set<Integer> set = f19306e0;
        this.D = new HashSet(set.size());
        this.E = new SparseIntArray(set.size());
        this.B = new d[0];
        this.U = new boolean[0];
        this.T = new boolean[0];
        ArrayList<i> arrayList = new ArrayList<>();
        this.f19324t = arrayList;
        this.f19325u = Collections.unmodifiableList(arrayList);
        this.f19329y = new ArrayList<>();
        this.f19326v = new Runnable() { // from class: z1.o
            @Override // java.lang.Runnable
            public final void run() {
                this.f19305g.T();
            }
        };
        this.f19327w = new Runnable() { // from class: z1.n
            @Override // java.lang.Runnable
            public final void run() {
                this.f19304g.c0();
            }
        };
        this.f19328x = m0.w();
        this.V = j8;
        this.W = j8;
    }

    private boolean A(int i8) {
        for (int i9 = i8; i9 < this.f19324t.size(); i9++) {
            if (this.f19324t.get(i9).f19267n) {
                return false;
            }
        }
        i iVar = this.f19324t.get(i8);
        for (int i10 = 0; i10 < this.B.length; i10++) {
            if (this.B[i10].C() > iVar.m(i10)) {
                return false;
            }
        }
        return true;
    }

    private static a1.k C(int i8, int i9) {
        p2.r.i("HlsSampleStreamWrapper", "Unmapped track with id " + i8 + " of type " + i9);
        return new a1.k();
    }

    private o0 D(int i8, int i9) {
        int length = this.B.length;
        boolean z8 = true;
        if (i9 != 1 && i9 != 2) {
            z8 = false;
        }
        d dVar = new d(this.f19315k, this.f19317m, this.f19318n, this.f19330z);
        dVar.b0(this.V);
        if (z8) {
            dVar.i0(this.f19309c0);
        }
        dVar.a0(this.f19308b0);
        i iVar = this.f19310d0;
        if (iVar != null) {
            dVar.j0(iVar);
        }
        dVar.d0(this);
        int i10 = length + 1;
        int[] iArrCopyOf = Arrays.copyOf(this.C, i10);
        this.C = iArrCopyOf;
        iArrCopyOf[length] = i8;
        this.B = (d[]) m0.E0(this.B, dVar);
        boolean[] zArrCopyOf = Arrays.copyOf(this.U, i10);
        this.U = zArrCopyOf;
        zArrCopyOf[length] = z8;
        this.S = zArrCopyOf[length] | this.S;
        this.D.add(Integer.valueOf(i9));
        this.E.append(i9, length);
        if (M(i9) > M(this.G)) {
            this.H = length;
            this.G = i9;
        }
        this.T = Arrays.copyOf(this.T, i10);
        return dVar;
    }

    private y0 E(w0[] w0VarArr) {
        for (int i8 = 0; i8 < w0VarArr.length; i8++) {
            w0 w0Var = w0VarArr[i8];
            r1[] r1VarArr = new r1[w0Var.f17020g];
            for (int i9 = 0; i9 < w0Var.f17020g; i9++) {
                r1 r1VarB = w0Var.b(i9);
                r1VarArr[i9] = r1VarB.c(this.f19317m.d(r1VarB));
            }
            w0VarArr[i8] = new w0(w0Var.f17021h, r1VarArr);
        }
        return new y0(w0VarArr);
    }

    private static r1 F(r1 r1Var, r1 r1Var2, boolean z8) {
        String strD;
        String strG;
        if (r1Var == null) {
            return r1Var2;
        }
        int iK = v.k(r1Var2.f17538r);
        if (m0.K(r1Var.f17535o, iK) == 1) {
            strD = m0.L(r1Var.f17535o, iK);
            strG = v.g(strD);
        } else {
            strD = v.d(r1Var.f17535o, r1Var2.f17538r);
            strG = r1Var2.f17538r;
        }
        r1.b bVarI = r1Var2.b().S(r1Var.f17527g).U(r1Var.f17528h).V(r1Var.f17529i).g0(r1Var.f17530j).c0(r1Var.f17531k).G(z8 ? r1Var.f17532l : -1).Z(z8 ? r1Var.f17533m : -1).I(strD);
        if (iK == 2) {
            bVarI.j0(r1Var.f17543w).Q(r1Var.f17544x).P(r1Var.f17545y);
        }
        if (strG != null) {
            bVarI.e0(strG);
        }
        int i8 = r1Var.E;
        if (i8 != -1 && iK == 1) {
            bVarI.H(i8);
        }
        Metadata metadataB = r1Var.f17536p;
        if (metadataB != null) {
            Metadata metadata = r1Var2.f17536p;
            if (metadata != null) {
                metadataB = metadata.b(metadataB);
            }
            bVarI.X(metadataB);
        }
        return bVarI.E();
    }

    private void G(int i8) {
        p2.a.f(!this.f19320p.j());
        while (true) {
            if (i8 >= this.f19324t.size()) {
                i8 = -1;
                break;
            } else if (A(i8)) {
                break;
            } else {
                i8++;
            }
        }
        if (i8 == -1) {
            return;
        }
        long j8 = K().f18263h;
        i iVarH = H(i8);
        if (this.f19324t.isEmpty()) {
            this.W = this.V;
        } else {
            ((i) t.c(this.f19324t)).o();
        }
        this.Z = false;
        this.f19321q.D(this.G, iVarH.f18262g, j8);
    }

    private i H(int i8) {
        i iVar = this.f19324t.get(i8);
        ArrayList<i> arrayList = this.f19324t;
        m0.M0(arrayList, i8, arrayList.size());
        for (int i9 = 0; i9 < this.B.length; i9++) {
            this.B[i9].u(iVar.m(i9));
        }
        return iVar;
    }

    private boolean I(i iVar) {
        int i8 = iVar.f19264k;
        int length = this.B.length;
        for (int i9 = 0; i9 < length; i9++) {
            if (this.T[i9] && this.B[i9].Q() == i8) {
                return false;
            }
        }
        return true;
    }

    private static boolean J(r1 r1Var, r1 r1Var2) {
        String str = r1Var.f17538r;
        String str2 = r1Var2.f17538r;
        int iK = v.k(str);
        if (iK != 3) {
            return iK == v.k(str2);
        }
        if (m0.c(str, str2)) {
            return !("application/cea-608".equals(str) || "application/cea-708".equals(str)) || r1Var.J == r1Var2.J;
        }
        return false;
    }

    private i K() {
        return this.f19324t.get(r0.size() - 1);
    }

    private a1.e0 L(int i8, int i9) {
        p2.a.a(f19306e0.contains(Integer.valueOf(i9)));
        int i10 = this.E.get(i9, -1);
        if (i10 == -1) {
            return null;
        }
        if (this.D.add(Integer.valueOf(i9))) {
            this.C[i10] = i8;
        }
        return this.C[i10] == i8 ? this.B[i10] : C(i8, i9);
    }

    private static int M(int i8) {
        if (i8 == 1) {
            return 2;
        }
        if (i8 != 2) {
            return i8 != 3 ? 0 : 1;
        }
        return 3;
    }

    private void N(i iVar) {
        this.f19310d0 = iVar;
        this.L = iVar.f18259d;
        this.W = -9223372036854775807L;
        this.f19324t.add(iVar);
        q.a aVarL = com.google.common.collect.q.l();
        for (d dVar : this.B) {
            aVarL.a(Integer.valueOf(dVar.G()));
        }
        iVar.n(this, aVarL.h());
        for (d dVar2 : this.B) {
            dVar2.j0(iVar);
            if (iVar.f19267n) {
                dVar2.g0();
            }
        }
    }

    private static boolean O(w1.f fVar) {
        return fVar instanceof i;
    }

    private boolean P() {
        return this.W != -9223372036854775807L;
    }

    private void S() {
        int i8 = this.O.f17032g;
        int[] iArr = new int[i8];
        this.Q = iArr;
        Arrays.fill(iArr, -1);
        for (int i9 = 0; i9 < i8; i9++) {
            int i10 = 0;
            while (true) {
                d[] dVarArr = this.B;
                if (i10 >= dVarArr.length) {
                    break;
                }
                if (J((r1) p2.a.h(dVarArr[i10].F()), this.O.b(i9).b(0))) {
                    this.Q[i9] = i10;
                    break;
                }
                i10++;
            }
        }
        Iterator<l> it = this.f19329y.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T() {
        if (!this.N && this.Q == null && this.I) {
            for (d dVar : this.B) {
                if (dVar.F() == null) {
                    return;
                }
            }
            if (this.O != null) {
                S();
                return;
            }
            z();
            l0();
            this.f19313i.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c0() {
        this.I = true;
        T();
    }

    private void g0() {
        for (d dVar : this.B) {
            dVar.W(this.X);
        }
        this.X = false;
    }

    private boolean h0(long j8) {
        int length = this.B.length;
        for (int i8 = 0; i8 < length; i8++) {
            if (!this.B[i8].Z(j8, false) && (this.U[i8] || !this.S)) {
                return false;
            }
        }
        return true;
    }

    private void l0() {
        this.J = true;
    }

    private void q0(p0[] p0VarArr) {
        this.f19329y.clear();
        for (p0 p0Var : p0VarArr) {
            if (p0Var != null) {
                this.f19329y.add((l) p0Var);
            }
        }
    }

    private void x() {
        p2.a.f(this.J);
        p2.a.e(this.O);
        p2.a.e(this.P);
    }

    private void z() {
        r1 r1Var;
        int length = this.B.length;
        int i8 = 0;
        int i9 = -2;
        int i10 = -1;
        while (true) {
            if (i8 >= length) {
                break;
            }
            String str = ((r1) p2.a.h(this.B[i8].F())).f17538r;
            int i11 = v.s(str) ? 2 : v.o(str) ? 1 : v.r(str) ? 3 : -2;
            if (M(i11) > M(i9)) {
                i10 = i8;
                i9 = i11;
            } else if (i11 == i9 && i10 != -1) {
                i10 = -1;
            }
            i8++;
        }
        w0 w0VarJ = this.f19314j.j();
        int i12 = w0VarJ.f17020g;
        this.R = -1;
        this.Q = new int[length];
        for (int i13 = 0; i13 < length; i13++) {
            this.Q[i13] = i13;
        }
        w0[] w0VarArr = new w0[length];
        int i14 = 0;
        while (i14 < length) {
            r1 r1Var2 = (r1) p2.a.h(this.B[i14].F());
            if (i14 == i10) {
                r1[] r1VarArr = new r1[i12];
                for (int i15 = 0; i15 < i12; i15++) {
                    r1 r1VarB = w0VarJ.b(i15);
                    if (i9 == 1 && (r1Var = this.f19316l) != null) {
                        r1VarB = r1VarB.j(r1Var);
                    }
                    r1VarArr[i15] = i12 == 1 ? r1Var2.j(r1VarB) : F(r1VarB, r1Var2, true);
                }
                w0VarArr[i14] = new w0(this.f19311g, r1VarArr);
                this.R = i14;
            } else {
                r1 r1Var3 = (i9 == 2 && v.o(r1Var2.f17538r)) ? this.f19316l : null;
                StringBuilder sb = new StringBuilder();
                sb.append(this.f19311g);
                sb.append(":muxed:");
                sb.append(i14 < i10 ? i14 : i14 - 1);
                w0VarArr[i14] = new w0(sb.toString(), F(r1Var3, r1Var2, false));
            }
            i14++;
        }
        this.O = E(w0VarArr);
        p2.a.f(this.P == null);
        this.P = Collections.emptySet();
    }

    public void B() {
        if (this.J) {
            return;
        }
        c(this.V);
    }

    public boolean Q(int i8) {
        return !P() && this.B[i8].K(this.Z);
    }

    public boolean R() {
        return this.G == 2;
    }

    public void U() throws IOException {
        this.f19320p.b();
        this.f19314j.n();
    }

    public void V(int i8) throws IOException {
        U();
        this.B[i8].N();
    }

    @Override // o2.i0.b
    /* renamed from: W, reason: merged with bridge method [inline-methods] */
    public void r(w1.f fVar, long j8, long j9, boolean z8) {
        this.A = null;
        u1.q qVar = new u1.q(fVar.f18256a, fVar.f18257b, fVar.f(), fVar.e(), j8, j9, fVar.b());
        this.f19319o.b(fVar.f18256a);
        this.f19321q.r(qVar, fVar.f18258c, this.f19312h, fVar.f18259d, fVar.f18260e, fVar.f18261f, fVar.f18262g, fVar.f18263h);
        if (z8) {
            return;
        }
        if (P() || this.K == 0) {
            g0();
        }
        if (this.K > 0) {
            this.f19313i.h(this);
        }
    }

    @Override // o2.i0.b
    /* renamed from: X, reason: merged with bridge method [inline-methods] */
    public void m(w1.f fVar, long j8, long j9) {
        this.A = null;
        this.f19314j.p(fVar);
        u1.q qVar = new u1.q(fVar.f18256a, fVar.f18257b, fVar.f(), fVar.e(), j8, j9, fVar.b());
        this.f19319o.b(fVar.f18256a);
        this.f19321q.u(qVar, fVar.f18258c, this.f19312h, fVar.f18259d, fVar.f18260e, fVar.f18261f, fVar.f18262g, fVar.f18263h);
        if (this.J) {
            this.f19313i.h(this);
        } else {
            c(this.V);
        }
    }

    @Override // o2.i0.b
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public i0.c t(w1.f fVar, long j8, long j9, IOException iOException, int i8) {
        i0.c cVarH;
        int i9;
        boolean zO = O(fVar);
        if (zO && !((i) fVar).q() && (iOException instanceof o2.d0) && ((i9 = ((o2.d0) iOException).f15152j) == 410 || i9 == 404)) {
            return i0.f15188d;
        }
        long jB = fVar.b();
        u1.q qVar = new u1.q(fVar.f18256a, fVar.f18257b, fVar.f(), fVar.e(), j8, j9, jB);
        h0.c cVar = new h0.c(qVar, new u1.t(fVar.f18258c, this.f19312h, fVar.f18259d, fVar.f18260e, fVar.f18261f, m0.Y0(fVar.f18262g), m0.Y0(fVar.f18263h)), iOException, i8);
        h0.b bVarD = this.f19319o.d(b0.c(this.f19314j.k()), cVar);
        boolean zM = (bVarD == null || bVarD.f15182a != 2) ? false : this.f19314j.m(fVar, bVarD.f15183b);
        if (zM) {
            if (zO && jB == 0) {
                ArrayList<i> arrayList = this.f19324t;
                p2.a.f(arrayList.remove(arrayList.size() - 1) == fVar);
                if (this.f19324t.isEmpty()) {
                    this.W = this.V;
                } else {
                    ((i) t.c(this.f19324t)).o();
                }
            }
            cVarH = i0.f15190f;
        } else {
            long jA = this.f19319o.a(cVar);
            cVarH = jA != -9223372036854775807L ? i0.h(false, jA) : i0.f15191g;
        }
        i0.c cVar2 = cVarH;
        boolean z8 = !cVar2.c();
        this.f19321q.w(qVar, fVar.f18258c, this.f19312h, fVar.f18259d, fVar.f18260e, fVar.f18261f, fVar.f18262g, fVar.f18263h, iOException, z8);
        if (z8) {
            this.A = null;
            this.f19319o.b(fVar.f18256a);
        }
        if (zM) {
            if (this.J) {
                this.f19313i.h(this);
            } else {
                c(this.V);
            }
        }
        return cVar2;
    }

    public void Z() {
        this.D.clear();
    }

    @Override // u1.q0
    public long a() {
        if (P()) {
            return this.W;
        }
        if (this.Z) {
            return Long.MIN_VALUE;
        }
        return K().f18263h;
    }

    public boolean a0(Uri uri, h0.c cVar, boolean z8) {
        h0.b bVarD;
        if (!this.f19314j.o(uri)) {
            return true;
        }
        long j8 = (z8 || (bVarD = this.f19319o.d(b0.c(this.f19314j.k()), cVar)) == null || bVarD.f15182a != 2) ? -9223372036854775807L : bVarD.f15183b;
        return this.f19314j.q(uri, j8) && j8 != -9223372036854775807L;
    }

    @Override // u1.o0.d
    public void b(r1 r1Var) {
        this.f19328x.post(this.f19326v);
    }

    public void b0() {
        if (this.f19324t.isEmpty()) {
            return;
        }
        i iVar = (i) t.c(this.f19324t);
        int iC = this.f19314j.c(iVar);
        if (iC == 1) {
            iVar.v();
        } else if (iC == 2 && !this.Z && this.f19320p.j()) {
            this.f19320p.f();
        }
    }

    @Override // u1.q0
    public boolean c(long j8) {
        List<i> listEmptyList;
        long jMax;
        if (this.Z || this.f19320p.j() || this.f19320p.i()) {
            return false;
        }
        if (P()) {
            listEmptyList = Collections.emptyList();
            jMax = this.W;
            for (d dVar : this.B) {
                dVar.b0(this.W);
            }
        } else {
            listEmptyList = this.f19325u;
            i iVarK = K();
            jMax = iVarK.h() ? iVarK.f18263h : Math.max(this.V, iVarK.f18262g);
        }
        List<i> list = listEmptyList;
        long j9 = jMax;
        this.f19323s.a();
        this.f19314j.e(j8, j9, list, this.J || !list.isEmpty(), this.f19323s);
        f.b bVar = this.f19323s;
        boolean z8 = bVar.f19253b;
        w1.f fVar = bVar.f19252a;
        Uri uri = bVar.f19254c;
        if (z8) {
            this.W = -9223372036854775807L;
            this.Z = true;
            return true;
        }
        if (fVar == null) {
            if (uri != null) {
                this.f19313i.r(uri);
            }
            return false;
        }
        if (O(fVar)) {
            N((i) fVar);
        }
        this.A = fVar;
        this.f19321q.A(new u1.q(fVar.f18256a, fVar.f18257b, this.f19320p.n(fVar, this, this.f19319o.c(fVar.f18258c))), fVar.f18258c, this.f19312h, fVar.f18259d, fVar.f18260e, fVar.f18261f, fVar.f18262g, fVar.f18263h);
        return true;
    }

    @Override // a1.n
    public a1.e0 d(int i8, int i9) {
        a1.e0 e0VarD;
        if (!f19306e0.contains(Integer.valueOf(i9))) {
            int i10 = 0;
            while (true) {
                a1.e0[] e0VarArr = this.B;
                if (i10 >= e0VarArr.length) {
                    e0VarD = null;
                    break;
                }
                if (this.C[i10] == i8) {
                    e0VarD = e0VarArr[i10];
                    break;
                }
                i10++;
            }
        } else {
            e0VarD = L(i8, i9);
        }
        if (e0VarD == null) {
            if (this.f19307a0) {
                return C(i8, i9);
            }
            e0VarD = D(i8, i9);
        }
        if (i9 != 5) {
            return e0VarD;
        }
        if (this.F == null) {
            this.F = new c(e0VarD, this.f19322r);
        }
        return this.F;
    }

    public void d0(w0[] w0VarArr, int i8, int... iArr) {
        this.O = E(w0VarArr);
        this.P = new HashSet();
        for (int i9 : iArr) {
            this.P.add(this.O.b(i9));
        }
        this.R = i8;
        Handler handler = this.f19328x;
        final b bVar = this.f19313i;
        bVar.getClass();
        handler.post(new Runnable() { // from class: z1.m
            @Override // java.lang.Runnable
            public final void run() {
                bVar.b();
            }
        });
        l0();
    }

    /*  JADX ERROR: NullPointerException in pass: LoopRegionVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.use(jadx.core.dex.instructions.args.RegisterArg)" because "ssaVar" is null
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:493)
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:496)
        */
    @Override // u1.q0
    public long e() {
        /*
            r7 = this;
            boolean r0 = r7.Z
            if (r0 == 0) goto L7
            r0 = -9223372036854775808
            return r0
        L7:
            boolean r0 = r7.P()
            if (r0 == 0) goto L10
            long r0 = r7.W
            return r0
        L10:
            long r0 = r7.V
            z1.i r2 = r7.K()
            boolean r3 = r2.h()
            if (r3 == 0) goto L1d
            goto L36
        L1d:
            java.util.ArrayList<z1.i> r2 = r7.f19324t
            int r2 = r2.size()
            r3 = 1
            if (r2 <= r3) goto L35
            java.util.ArrayList<z1.i> r2 = r7.f19324t
            int r3 = r2.size()
            int r3 = r3 + (-2)
            java.lang.Object r2 = r2.get(r3)
            z1.i r2 = (z1.i) r2
            goto L36
        L35:
            r2 = 0
        L36:
            if (r2 == 0) goto L3e
            long r2 = r2.f18263h
            long r0 = java.lang.Math.max(r0, r2)
        L3e:
            boolean r2 = r7.I
            if (r2 == 0) goto L55
            z1.p$d[] r2 = r7.B
            int r3 = r2.length
            r4 = 0
        L46:
            if (r4 >= r3) goto L55
            r5 = r2[r4]
            long r5 = r5.z()
            long r0 = java.lang.Math.max(r0, r5)
            int r4 = r4 + 1
            goto L46
        L55:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: z1.p.e():long");
    }

    public int e0(int i8, s1 s1Var, y0.g gVar, int i9) {
        if (P()) {
            return -3;
        }
        int i10 = 0;
        if (!this.f19324t.isEmpty()) {
            int i11 = 0;
            while (i11 < this.f19324t.size() - 1 && I(this.f19324t.get(i11))) {
                i11++;
            }
            m0.M0(this.f19324t, 0, i11);
            i iVar = this.f19324t.get(0);
            r1 r1Var = iVar.f18259d;
            if (!r1Var.equals(this.M)) {
                this.f19321q.i(this.f19312h, r1Var, iVar.f18260e, iVar.f18261f, iVar.f18262g);
            }
            this.M = r1Var;
        }
        if (!this.f19324t.isEmpty() && !this.f19324t.get(0).q()) {
            return -3;
        }
        int iS = this.B[i8].S(s1Var, gVar, i9, this.Z);
        if (iS == -5) {
            r1 r1VarJ = (r1) p2.a.e(s1Var.f17629b);
            if (i8 == this.H) {
                int iQ = this.B[i8].Q();
                while (i10 < this.f19324t.size() && this.f19324t.get(i10).f19264k != iQ) {
                    i10++;
                }
                r1VarJ = r1VarJ.j(i10 < this.f19324t.size() ? this.f19324t.get(i10).f18259d : (r1) p2.a.e(this.L));
            }
            s1Var.f17629b = r1VarJ;
        }
        return iS;
    }

    public long f(long j8, i3 i3Var) {
        return this.f19314j.b(j8, i3Var);
    }

    public void f0() {
        if (this.J) {
            for (d dVar : this.B) {
                dVar.R();
            }
        }
        this.f19320p.m(this);
        this.f19328x.removeCallbacksAndMessages(null);
        this.N = true;
        this.f19329y.clear();
    }

    @Override // u1.q0
    public void g(long j8) {
        if (this.f19320p.i() || P()) {
            return;
        }
        if (this.f19320p.j()) {
            p2.a.e(this.A);
            if (this.f19314j.v(j8, this.A, this.f19325u)) {
                this.f19320p.f();
                return;
            }
            return;
        }
        int size = this.f19325u.size();
        while (size > 0 && this.f19314j.c(this.f19325u.get(size - 1)) == 2) {
            size--;
        }
        if (size < this.f19325u.size()) {
            G(size);
        }
        int iH = this.f19314j.h(j8, this.f19325u);
        if (iH < this.f19324t.size()) {
            G(iH);
        }
    }

    @Override // o2.i0.f
    public void h() {
        for (d dVar : this.B) {
            dVar.T();
        }
    }

    public boolean i0(long j8, boolean z8) {
        this.V = j8;
        if (P()) {
            this.W = j8;
            return true;
        }
        if (this.I && !z8 && h0(j8)) {
            return false;
        }
        this.W = j8;
        this.Z = false;
        this.f19324t.clear();
        if (this.f19320p.j()) {
            if (this.I) {
                for (d dVar : this.B) {
                    dVar.r();
                }
            }
            this.f19320p.f();
        } else {
            this.f19320p.g();
            g0();
        }
        return true;
    }

    @Override // a1.n
    public void j(a1.b0 b0Var) {
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0131  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean j0(n2.t[] r20, boolean[] r21, u1.p0[] r22, boolean[] r23, long r24, boolean r26) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: z1.p.j0(n2.t[], boolean[], u1.p0[], boolean[], long, boolean):boolean");
    }

    public void k() throws IOException {
        U();
        if (this.Z && !this.J) {
            throw m2.a("Loading finished before preparation is complete.", null);
        }
    }

    public void k0(DrmInitData drmInitData) {
        if (m0.c(this.f19309c0, drmInitData)) {
            return;
        }
        this.f19309c0 = drmInitData;
        int i8 = 0;
        while (true) {
            d[] dVarArr = this.B;
            if (i8 >= dVarArr.length) {
                return;
            }
            if (this.U[i8]) {
                dVarArr[i8].i0(drmInitData);
            }
            i8++;
        }
    }

    public void m0(boolean z8) {
        this.f19314j.t(z8);
    }

    @Override // u1.q0
    public boolean n() {
        return this.f19320p.j();
    }

    public void n0(long j8) {
        if (this.f19308b0 != j8) {
            this.f19308b0 = j8;
            for (d dVar : this.B) {
                dVar.a0(j8);
            }
        }
    }

    @Override // a1.n
    public void o() {
        this.f19307a0 = true;
        this.f19328x.post(this.f19327w);
    }

    public int o0(int i8, long j8) {
        if (P()) {
            return 0;
        }
        d dVar = this.B[i8];
        int iE = dVar.E(j8, this.Z);
        i iVar = (i) t.d(this.f19324t, null);
        if (iVar != null && !iVar.q()) {
            iE = Math.min(iE, iVar.m(i8) - dVar.C());
        }
        dVar.e0(iE);
        return iE;
    }

    public void p0(int i8) {
        x();
        p2.a.e(this.Q);
        int i9 = this.Q[i8];
        p2.a.f(this.T[i9]);
        this.T[i9] = false;
    }

    public y0 q() {
        x();
        return this.O;
    }

    public void s(long j8, boolean z8) {
        if (!this.I || P()) {
            return;
        }
        int length = this.B.length;
        for (int i8 = 0; i8 < length; i8++) {
            this.B[i8].q(j8, z8, this.T[i8]);
        }
    }

    public int y(int i8) {
        x();
        p2.a.e(this.Q);
        int i9 = this.Q[i8];
        if (i9 == -1) {
            return this.P.contains(this.O.b(i8)) ? -3 : -2;
        }
        boolean[] zArr = this.T;
        if (zArr[i9]) {
            return -2;
        }
        zArr[i9] = true;
        return i9;
    }
}
