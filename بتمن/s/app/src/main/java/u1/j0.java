package u1;

import a1.b0;
import android.net.Uri;
import android.os.Handler;
import com.google.android.exoplayer2.drm.k;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import o2.h0;
import o2.i0;
import o2.p;
import u1.e0;
import u1.o0;
import u1.p;
import u1.u;
import v0.i3;
import v0.m2;
import v0.r1;
import v0.s1;

/* loaded from: classes.dex */
final class j0 implements u, a1.n, i0.b<a>, i0.f, o0.d {
    private static final Map<String, String> S = K();
    private static final r1 T = new r1.b().S("icy").e0("application/x-icy").E();
    private boolean A;
    private boolean B;
    private boolean C;
    private e D;
    private a1.b0 E;
    private boolean G;
    private boolean I;
    private boolean J;
    private int K;
    private long M;
    private boolean O;
    private int P;
    private boolean Q;
    private boolean R;

    /* renamed from: g, reason: collision with root package name */
    private final Uri f16790g;

    /* renamed from: h, reason: collision with root package name */
    private final o2.l f16791h;

    /* renamed from: i, reason: collision with root package name */
    private final com.google.android.exoplayer2.drm.l f16792i;

    /* renamed from: j, reason: collision with root package name */
    private final o2.h0 f16793j;

    /* renamed from: k, reason: collision with root package name */
    private final e0.a f16794k;

    /* renamed from: l, reason: collision with root package name */
    private final k.a f16795l;

    /* renamed from: m, reason: collision with root package name */
    private final b f16796m;

    /* renamed from: n, reason: collision with root package name */
    private final o2.b f16797n;

    /* renamed from: o, reason: collision with root package name */
    private final String f16798o;

    /* renamed from: p, reason: collision with root package name */
    private final long f16799p;

    /* renamed from: r, reason: collision with root package name */
    private final f0 f16801r;

    /* renamed from: w, reason: collision with root package name */
    private u.a f16806w;

    /* renamed from: x, reason: collision with root package name */
    private IcyHeaders f16807x;

    /* renamed from: q, reason: collision with root package name */
    private final o2.i0 f16800q = new o2.i0("ProgressiveMediaPeriod");

    /* renamed from: s, reason: collision with root package name */
    private final p2.g f16802s = new p2.g();

    /* renamed from: t, reason: collision with root package name */
    private final Runnable f16803t = new Runnable() { // from class: u1.g0
        @Override // java.lang.Runnable
        public final void run() {
            this.f16784g.S();
        }
    };

    /* renamed from: u, reason: collision with root package name */
    private final Runnable f16804u = new Runnable() { // from class: u1.h0
        @Override // java.lang.Runnable
        public final void run() {
            this.f16786g.Q();
        }
    };

    /* renamed from: v, reason: collision with root package name */
    private final Handler f16805v = p2.m0.w();

    /* renamed from: z, reason: collision with root package name */
    private d[] f16809z = new d[0];

    /* renamed from: y, reason: collision with root package name */
    private o0[] f16808y = new o0[0];
    private long N = -9223372036854775807L;
    private long L = -1;
    private long F = -9223372036854775807L;
    private int H = 1;

    final class a implements i0.e, p.a {

        /* renamed from: b, reason: collision with root package name */
        private final Uri f16811b;

        /* renamed from: c, reason: collision with root package name */
        private final o2.p0 f16812c;

        /* renamed from: d, reason: collision with root package name */
        private final f0 f16813d;

        /* renamed from: e, reason: collision with root package name */
        private final a1.n f16814e;

        /* renamed from: f, reason: collision with root package name */
        private final p2.g f16815f;

        /* renamed from: h, reason: collision with root package name */
        private volatile boolean f16817h;

        /* renamed from: j, reason: collision with root package name */
        private long f16819j;

        /* renamed from: m, reason: collision with root package name */
        private a1.e0 f16822m;

        /* renamed from: n, reason: collision with root package name */
        private boolean f16823n;

        /* renamed from: g, reason: collision with root package name */
        private final a1.a0 f16816g = new a1.a0();

        /* renamed from: i, reason: collision with root package name */
        private boolean f16818i = true;

        /* renamed from: l, reason: collision with root package name */
        private long f16821l = -1;

        /* renamed from: a, reason: collision with root package name */
        private final long f16810a = q.a();

        /* renamed from: k, reason: collision with root package name */
        private o2.p f16820k = j(0);

        public a(Uri uri, o2.l lVar, f0 f0Var, a1.n nVar, p2.g gVar) {
            this.f16811b = uri;
            this.f16812c = new o2.p0(lVar);
            this.f16813d = f0Var;
            this.f16814e = nVar;
            this.f16815f = gVar;
        }

        private o2.p j(long j8) {
            return new p.b().i(this.f16811b).h(j8).f(j0.this.f16798o).b(6).e(j0.S).a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void k(long j8, long j9) {
            this.f16816g.f96a = j8;
            this.f16819j = j9;
            this.f16818i = true;
            this.f16823n = false;
        }

        @Override // o2.i0.e
        public void a() throws IOException {
            int iB = 0;
            while (iB == 0 && !this.f16817h) {
                try {
                    long j8 = this.f16816g.f96a;
                    o2.p pVarJ = j(j8);
                    this.f16820k = pVarJ;
                    long j9 = this.f16812c.j(pVarJ);
                    this.f16821l = j9;
                    if (j9 != -1) {
                        this.f16821l = j9 + j8;
                    }
                    j0.this.f16807x = IcyHeaders.a(this.f16812c.i());
                    o2.i pVar = this.f16812c;
                    if (j0.this.f16807x != null && j0.this.f16807x.f4576l != -1) {
                        pVar = new p(this.f16812c, j0.this.f16807x.f4576l, this);
                        a1.e0 e0VarN = j0.this.N();
                        this.f16822m = e0VarN;
                        e0VarN.b(j0.T);
                    }
                    long jE = j8;
                    this.f16813d.d(pVar, this.f16811b, this.f16812c.i(), j8, this.f16821l, this.f16814e);
                    if (j0.this.f16807x != null) {
                        this.f16813d.f();
                    }
                    if (this.f16818i) {
                        this.f16813d.c(jE, this.f16819j);
                        this.f16818i = false;
                    }
                    while (true) {
                        long j10 = jE;
                        while (iB == 0 && !this.f16817h) {
                            try {
                                this.f16815f.a();
                                iB = this.f16813d.b(this.f16816g);
                                jE = this.f16813d.e();
                                if (jE > j0.this.f16799p + j10) {
                                    break;
                                }
                            } catch (InterruptedException unused) {
                                throw new InterruptedIOException();
                            }
                        }
                        this.f16815f.c();
                        j0.this.f16805v.post(j0.this.f16804u);
                    }
                    if (iB == 1) {
                        iB = 0;
                    } else if (this.f16813d.e() != -1) {
                        this.f16816g.f96a = this.f16813d.e();
                    }
                    o2.o.a(this.f16812c);
                } catch (Throwable th) {
                    if (iB != 1 && this.f16813d.e() != -1) {
                        this.f16816g.f96a = this.f16813d.e();
                    }
                    o2.o.a(this.f16812c);
                    throw th;
                }
            }
        }

        @Override // u1.p.a
        public void b(p2.a0 a0Var) {
            long jMax = !this.f16823n ? this.f16819j : Math.max(j0.this.M(), this.f16819j);
            int iA = a0Var.a();
            a1.e0 e0Var = (a1.e0) p2.a.e(this.f16822m);
            e0Var.d(a0Var, iA);
            e0Var.f(jMax, 1, iA, 0, null);
            this.f16823n = true;
        }

        @Override // o2.i0.e
        public void c() {
            this.f16817h = true;
        }
    }

    interface b {
        void e(long j8, boolean z8, boolean z9);
    }

    private final class c implements p0 {

        /* renamed from: g, reason: collision with root package name */
        private final int f16825g;

        public c(int i8) {
            this.f16825g = i8;
        }

        @Override // u1.p0
        public boolean F() {
            return j0.this.P(this.f16825g);
        }

        @Override // u1.p0
        public void b() throws IOException {
            j0.this.W(this.f16825g);
        }

        @Override // u1.p0
        public int d(long j8) {
            return j0.this.f0(this.f16825g, j8);
        }

        @Override // u1.p0
        public int j(s1 s1Var, y0.g gVar, int i8) {
            return j0.this.b0(this.f16825g, s1Var, gVar, i8);
        }
    }

    private static final class d {

        /* renamed from: a, reason: collision with root package name */
        public final int f16827a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f16828b;

        public d(int i8, boolean z8) {
            this.f16827a = i8;
            this.f16828b = z8;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || d.class != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            return this.f16827a == dVar.f16827a && this.f16828b == dVar.f16828b;
        }

        public int hashCode() {
            return (this.f16827a * 31) + (this.f16828b ? 1 : 0);
        }
    }

    private static final class e {

        /* renamed from: a, reason: collision with root package name */
        public final y0 f16829a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean[] f16830b;

        /* renamed from: c, reason: collision with root package name */
        public final boolean[] f16831c;

        /* renamed from: d, reason: collision with root package name */
        public final boolean[] f16832d;

        public e(y0 y0Var, boolean[] zArr) {
            this.f16829a = y0Var;
            this.f16830b = zArr;
            int i8 = y0Var.f17032g;
            this.f16831c = new boolean[i8];
            this.f16832d = new boolean[i8];
        }
    }

    public j0(Uri uri, o2.l lVar, f0 f0Var, com.google.android.exoplayer2.drm.l lVar2, k.a aVar, o2.h0 h0Var, e0.a aVar2, b bVar, o2.b bVar2, String str, int i8) {
        this.f16790g = uri;
        this.f16791h = lVar;
        this.f16792i = lVar2;
        this.f16795l = aVar;
        this.f16793j = h0Var;
        this.f16794k = aVar2;
        this.f16796m = bVar;
        this.f16797n = bVar2;
        this.f16798o = str;
        this.f16799p = i8;
        this.f16801r = f0Var;
    }

    private void H() {
        p2.a.f(this.B);
        p2.a.e(this.D);
        p2.a.e(this.E);
    }

    private boolean I(a aVar, int i8) {
        a1.b0 b0Var;
        if (this.L != -1 || ((b0Var = this.E) != null && b0Var.j() != -9223372036854775807L)) {
            this.P = i8;
            return true;
        }
        if (this.B && !h0()) {
            this.O = true;
            return false;
        }
        this.J = this.B;
        this.M = 0L;
        this.P = 0;
        for (o0 o0Var : this.f16808y) {
            o0Var.V();
        }
        aVar.k(0L, 0L);
        return true;
    }

    private void J(a aVar) {
        if (this.L == -1) {
            this.L = aVar.f16821l;
        }
    }

    private static Map<String, String> K() {
        HashMap map = new HashMap();
        map.put("Icy-MetaData", "1");
        return Collections.unmodifiableMap(map);
    }

    private int L() {
        int iG = 0;
        for (o0 o0Var : this.f16808y) {
            iG += o0Var.G();
        }
        return iG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long M() {
        long jMax = Long.MIN_VALUE;
        for (o0 o0Var : this.f16808y) {
            jMax = Math.max(jMax, o0Var.z());
        }
        return jMax;
    }

    private boolean O() {
        return this.N != -9223372036854775807L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q() {
        if (this.R) {
            return;
        }
        ((u.a) p2.a.e(this.f16806w)).h(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S() {
        if (this.R || this.B || !this.A || this.E == null) {
            return;
        }
        for (o0 o0Var : this.f16808y) {
            if (o0Var.F() == null) {
                return;
            }
        }
        this.f16802s.c();
        int length = this.f16808y.length;
        w0[] w0VarArr = new w0[length];
        boolean[] zArr = new boolean[length];
        for (int i8 = 0; i8 < length; i8++) {
            r1 r1VarE = (r1) p2.a.e(this.f16808y[i8].F());
            String str = r1VarE.f17538r;
            boolean zO = p2.v.o(str);
            boolean z8 = zO || p2.v.s(str);
            zArr[i8] = z8;
            this.C = z8 | this.C;
            IcyHeaders icyHeaders = this.f16807x;
            if (icyHeaders != null) {
                if (zO || this.f16809z[i8].f16828b) {
                    Metadata metadata = r1VarE.f17536p;
                    r1VarE = r1VarE.b().X(metadata == null ? new Metadata(icyHeaders) : metadata.a(icyHeaders)).E();
                }
                if (zO && r1VarE.f17532l == -1 && r1VarE.f17533m == -1 && icyHeaders.f4571g != -1) {
                    r1VarE = r1VarE.b().G(icyHeaders.f4571g).E();
                }
            }
            w0VarArr[i8] = new w0(Integer.toString(i8), r1VarE.c(this.f16792i.d(r1VarE)));
        }
        this.D = new e(new y0(w0VarArr), zArr);
        this.B = true;
        ((u.a) p2.a.e(this.f16806w)).j(this);
    }

    private void T(int i8) {
        H();
        e eVar = this.D;
        boolean[] zArr = eVar.f16832d;
        if (zArr[i8]) {
            return;
        }
        r1 r1VarB = eVar.f16829a.b(i8).b(0);
        this.f16794k.i(p2.v.k(r1VarB.f17538r), r1VarB, 0, null, this.M);
        zArr[i8] = true;
    }

    private void U(int i8) {
        H();
        boolean[] zArr = this.D.f16830b;
        if (this.O && zArr[i8]) {
            if (this.f16808y[i8].K(false)) {
                return;
            }
            this.N = 0L;
            this.O = false;
            this.J = true;
            this.M = 0L;
            this.P = 0;
            for (o0 o0Var : this.f16808y) {
                o0Var.V();
            }
            ((u.a) p2.a.e(this.f16806w)).h(this);
        }
    }

    private a1.e0 a0(d dVar) {
        int length = this.f16808y.length;
        for (int i8 = 0; i8 < length; i8++) {
            if (dVar.equals(this.f16809z[i8])) {
                return this.f16808y[i8];
            }
        }
        o0 o0VarK = o0.k(this.f16797n, this.f16792i, this.f16795l);
        o0VarK.d0(this);
        int i9 = length + 1;
        d[] dVarArr = (d[]) Arrays.copyOf(this.f16809z, i9);
        dVarArr[length] = dVar;
        this.f16809z = (d[]) p2.m0.k(dVarArr);
        o0[] o0VarArr = (o0[]) Arrays.copyOf(this.f16808y, i9);
        o0VarArr[length] = o0VarK;
        this.f16808y = (o0[]) p2.m0.k(o0VarArr);
        return o0VarK;
    }

    private boolean d0(boolean[] zArr, long j8) {
        int length = this.f16808y.length;
        for (int i8 = 0; i8 < length; i8++) {
            if (!this.f16808y[i8].Z(j8, false) && (zArr[i8] || !this.C)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e0, reason: merged with bridge method [inline-methods] */
    public void R(a1.b0 b0Var) {
        this.E = this.f16807x == null ? b0Var : new b0.b(-9223372036854775807L);
        this.F = b0Var.j();
        boolean z8 = this.L == -1 && b0Var.j() == -9223372036854775807L;
        this.G = z8;
        this.H = z8 ? 7 : 1;
        this.f16796m.e(this.F, b0Var.g(), this.G);
        if (this.B) {
            return;
        }
        S();
    }

    private void g0() {
        a aVar = new a(this.f16790g, this.f16791h, this.f16801r, this, this.f16802s);
        if (this.B) {
            p2.a.f(O());
            long j8 = this.F;
            if (j8 != -9223372036854775807L && this.N > j8) {
                this.Q = true;
                this.N = -9223372036854775807L;
                return;
            }
            aVar.k(((a1.b0) p2.a.e(this.E)).i(this.N).f97a.f103b, this.N);
            for (o0 o0Var : this.f16808y) {
                o0Var.b0(this.N);
            }
            this.N = -9223372036854775807L;
        }
        this.P = L();
        this.f16794k.A(new q(aVar.f16810a, aVar.f16820k, this.f16800q.n(aVar, this, this.f16793j.c(this.H))), 1, -1, null, 0, null, aVar.f16819j, this.F);
    }

    private boolean h0() {
        return this.J || O();
    }

    a1.e0 N() {
        return a0(new d(0, true));
    }

    boolean P(int i8) {
        return !h0() && this.f16808y[i8].K(this.Q);
    }

    void V() throws IOException {
        this.f16800q.k(this.f16793j.c(this.H));
    }

    void W(int i8) throws IOException {
        this.f16808y[i8].N();
        V();
    }

    @Override // o2.i0.b
    /* renamed from: X, reason: merged with bridge method [inline-methods] */
    public void r(a aVar, long j8, long j9, boolean z8) {
        o2.p0 p0Var = aVar.f16812c;
        q qVar = new q(aVar.f16810a, aVar.f16820k, p0Var.p(), p0Var.q(), j8, j9, p0Var.o());
        this.f16793j.b(aVar.f16810a);
        this.f16794k.r(qVar, 1, -1, null, 0, null, aVar.f16819j, this.F);
        if (z8) {
            return;
        }
        J(aVar);
        for (o0 o0Var : this.f16808y) {
            o0Var.V();
        }
        if (this.K > 0) {
            ((u.a) p2.a.e(this.f16806w)).h(this);
        }
    }

    @Override // o2.i0.b
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public void m(a aVar, long j8, long j9) {
        a1.b0 b0Var;
        if (this.F == -9223372036854775807L && (b0Var = this.E) != null) {
            boolean zG = b0Var.g();
            long jM = M();
            long j10 = jM == Long.MIN_VALUE ? 0L : jM + 10000;
            this.F = j10;
            this.f16796m.e(j10, zG, this.G);
        }
        o2.p0 p0Var = aVar.f16812c;
        q qVar = new q(aVar.f16810a, aVar.f16820k, p0Var.p(), p0Var.q(), j8, j9, p0Var.o());
        this.f16793j.b(aVar.f16810a);
        this.f16794k.u(qVar, 1, -1, null, 0, null, aVar.f16819j, this.F);
        J(aVar);
        this.Q = true;
        ((u.a) p2.a.e(this.f16806w)).h(this);
    }

    @Override // o2.i0.b
    /* renamed from: Z, reason: merged with bridge method [inline-methods] */
    public i0.c t(a aVar, long j8, long j9, IOException iOException, int i8) {
        boolean z8;
        a aVar2;
        i0.c cVarH;
        J(aVar);
        o2.p0 p0Var = aVar.f16812c;
        q qVar = new q(aVar.f16810a, aVar.f16820k, p0Var.p(), p0Var.q(), j8, j9, p0Var.o());
        long jA = this.f16793j.a(new h0.c(qVar, new t(1, -1, null, 0, null, p2.m0.Y0(aVar.f16819j), p2.m0.Y0(this.F)), iOException, i8));
        if (jA == -9223372036854775807L) {
            cVarH = o2.i0.f15191g;
        } else {
            int iL = L();
            if (iL > this.P) {
                aVar2 = aVar;
                z8 = true;
            } else {
                z8 = false;
                aVar2 = aVar;
            }
            cVarH = I(aVar2, iL) ? o2.i0.h(z8, jA) : o2.i0.f15190f;
        }
        boolean z9 = !cVarH.c();
        this.f16794k.w(qVar, 1, -1, null, 0, null, aVar.f16819j, this.F, iOException, z9);
        if (z9) {
            this.f16793j.b(aVar.f16810a);
        }
        return cVarH;
    }

    @Override // u1.u, u1.q0
    public long a() {
        if (this.K == 0) {
            return Long.MIN_VALUE;
        }
        return e();
    }

    @Override // u1.o0.d
    public void b(r1 r1Var) {
        this.f16805v.post(this.f16803t);
    }

    int b0(int i8, s1 s1Var, y0.g gVar, int i9) {
        if (h0()) {
            return -3;
        }
        T(i8);
        int iS = this.f16808y[i8].S(s1Var, gVar, i9, this.Q);
        if (iS == -3) {
            U(i8);
        }
        return iS;
    }

    @Override // u1.u, u1.q0
    public boolean c(long j8) {
        if (this.Q || this.f16800q.i() || this.O) {
            return false;
        }
        if (this.B && this.K == 0) {
            return false;
        }
        boolean zE = this.f16802s.e();
        if (this.f16800q.j()) {
            return zE;
        }
        g0();
        return true;
    }

    public void c0() {
        if (this.B) {
            for (o0 o0Var : this.f16808y) {
                o0Var.R();
            }
        }
        this.f16800q.m(this);
        this.f16805v.removeCallbacksAndMessages(null);
        this.f16806w = null;
        this.R = true;
    }

    @Override // a1.n
    public a1.e0 d(int i8, int i9) {
        return a0(new d(i8, false));
    }

    @Override // u1.u, u1.q0
    public long e() {
        long jM;
        H();
        boolean[] zArr = this.D.f16830b;
        if (this.Q) {
            return Long.MIN_VALUE;
        }
        if (O()) {
            return this.N;
        }
        if (this.C) {
            int length = this.f16808y.length;
            jM = Long.MAX_VALUE;
            for (int i8 = 0; i8 < length; i8++) {
                if (zArr[i8] && !this.f16808y[i8].J()) {
                    jM = Math.min(jM, this.f16808y[i8].z());
                }
            }
        } else {
            jM = Long.MAX_VALUE;
        }
        if (jM == Long.MAX_VALUE) {
            jM = M();
        }
        return jM == Long.MIN_VALUE ? this.M : jM;
    }

    @Override // u1.u
    public long f(long j8, i3 i3Var) {
        H();
        if (!this.E.g()) {
            return 0L;
        }
        b0.a aVarI = this.E.i(j8);
        return i3Var.a(j8, aVarI.f97a.f102a, aVarI.f98b.f102a);
    }

    int f0(int i8, long j8) {
        if (h0()) {
            return 0;
        }
        T(i8);
        o0 o0Var = this.f16808y[i8];
        int iE = o0Var.E(j8, this.Q);
        o0Var.e0(iE);
        if (iE == 0) {
            U(i8);
        }
        return iE;
    }

    @Override // u1.u, u1.q0
    public void g(long j8) {
    }

    @Override // o2.i0.f
    public void h() {
        for (o0 o0Var : this.f16808y) {
            o0Var.T();
        }
        this.f16801r.a();
    }

    @Override // u1.u
    public void i(u.a aVar, long j8) {
        this.f16806w = aVar;
        this.f16802s.e();
        g0();
    }

    @Override // a1.n
    public void j(final a1.b0 b0Var) {
        this.f16805v.post(new Runnable() { // from class: u1.i0
            @Override // java.lang.Runnable
            public final void run() {
                this.f16787g.R(b0Var);
            }
        });
    }

    @Override // u1.u
    public void k() throws IOException {
        V();
        if (this.Q && !this.B) {
            throw m2.a("Loading finished before preparation is complete.", null);
        }
    }

    @Override // u1.u
    public long l(long j8) {
        H();
        boolean[] zArr = this.D.f16830b;
        if (!this.E.g()) {
            j8 = 0;
        }
        int i8 = 0;
        this.J = false;
        this.M = j8;
        if (O()) {
            this.N = j8;
            return j8;
        }
        if (this.H != 7 && d0(zArr, j8)) {
            return j8;
        }
        this.O = false;
        this.N = j8;
        this.Q = false;
        if (this.f16800q.j()) {
            o0[] o0VarArr = this.f16808y;
            int length = o0VarArr.length;
            while (i8 < length) {
                o0VarArr[i8].r();
                i8++;
            }
            this.f16800q.f();
        } else {
            this.f16800q.g();
            o0[] o0VarArr2 = this.f16808y;
            int length2 = o0VarArr2.length;
            while (i8 < length2) {
                o0VarArr2[i8].V();
                i8++;
            }
        }
        return j8;
    }

    @Override // u1.u, u1.q0
    public boolean n() {
        return this.f16800q.j() && this.f16802s.d();
    }

    @Override // a1.n
    public void o() {
        this.A = true;
        this.f16805v.post(this.f16803t);
    }

    @Override // u1.u
    public long p() {
        if (!this.J) {
            return -9223372036854775807L;
        }
        if (!this.Q && L() <= this.P) {
            return -9223372036854775807L;
        }
        this.J = false;
        return this.M;
    }

    @Override // u1.u
    public y0 q() {
        H();
        return this.D.f16829a;
    }

    @Override // u1.u
    public void s(long j8, boolean z8) {
        H();
        if (O()) {
            return;
        }
        boolean[] zArr = this.D.f16831c;
        int length = this.f16808y.length;
        for (int i8 = 0; i8 < length; i8++) {
            this.f16808y[i8].q(j8, z8, zArr[i8]);
        }
    }

    @Override // u1.u
    public long u(n2.t[] tVarArr, boolean[] zArr, p0[] p0VarArr, boolean[] zArr2, long j8) {
        H();
        e eVar = this.D;
        y0 y0Var = eVar.f16829a;
        boolean[] zArr3 = eVar.f16831c;
        int i8 = this.K;
        int i9 = 0;
        for (int i10 = 0; i10 < tVarArr.length; i10++) {
            if (p0VarArr[i10] != null && (tVarArr[i10] == null || !zArr[i10])) {
                int i11 = ((c) p0VarArr[i10]).f16825g;
                p2.a.f(zArr3[i11]);
                this.K--;
                zArr3[i11] = false;
                p0VarArr[i10] = null;
            }
        }
        boolean z8 = !this.I ? j8 == 0 : i8 != 0;
        for (int i12 = 0; i12 < tVarArr.length; i12++) {
            if (p0VarArr[i12] == null && tVarArr[i12] != null) {
                n2.t tVar = tVarArr[i12];
                p2.a.f(tVar.length() == 1);
                p2.a.f(tVar.d(0) == 0);
                int iC = y0Var.c(tVar.a());
                p2.a.f(!zArr3[iC]);
                this.K++;
                zArr3[iC] = true;
                p0VarArr[i12] = new c(iC);
                zArr2[i12] = true;
                if (!z8) {
                    o0 o0Var = this.f16808y[iC];
                    z8 = (o0Var.Z(j8, true) || o0Var.C() == 0) ? false : true;
                }
            }
        }
        if (this.K == 0) {
            this.O = false;
            this.J = false;
            if (this.f16800q.j()) {
                o0[] o0VarArr = this.f16808y;
                int length = o0VarArr.length;
                while (i9 < length) {
                    o0VarArr[i9].r();
                    i9++;
                }
                this.f16800q.f();
            } else {
                o0[] o0VarArr2 = this.f16808y;
                int length2 = o0VarArr2.length;
                while (i9 < length2) {
                    o0VarArr2[i9].V();
                    i9++;
                }
            }
        } else if (z8) {
            j8 = l(j8);
            while (i9 < p0VarArr.length) {
                if (p0VarArr[i9] != null) {
                    zArr2[i9] = true;
                }
                i9++;
            }
        }
        this.I = true;
        return j8;
    }
}
