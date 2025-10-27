package v0;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Pair;
import com.google.android.exoplayer2.drm.j;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.common.collect.q;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import n2.c0;
import u1.u;
import u1.x;
import v0.d3;
import v0.l2;
import v0.m;
import v0.r3;
import v0.y2;
import v0.z1;

/* loaded from: classes.dex */
final class n1 implements Handler.Callback, u.a, c0.a, l2.d, m.a, y2.a {
    private final w1 A;
    private final long B;
    private i3 C;
    private r2 D;
    private e E;
    private boolean F;
    private boolean G;
    private boolean H;
    private boolean I;
    private boolean J;
    private int K;
    private boolean L;
    private boolean M;
    private boolean N;
    private boolean O;
    private int P;
    private h Q;
    private long R;
    private int S;
    private boolean T;
    private r U;
    private long V;
    private long W = -9223372036854775807L;

    /* renamed from: g, reason: collision with root package name */
    private final d3[] f17442g;

    /* renamed from: h, reason: collision with root package name */
    private final Set<d3> f17443h;

    /* renamed from: i, reason: collision with root package name */
    private final f3[] f17444i;

    /* renamed from: j, reason: collision with root package name */
    private final n2.c0 f17445j;

    /* renamed from: k, reason: collision with root package name */
    private final n2.d0 f17446k;

    /* renamed from: l, reason: collision with root package name */
    private final x1 f17447l;

    /* renamed from: m, reason: collision with root package name */
    private final o2.f f17448m;

    /* renamed from: n, reason: collision with root package name */
    private final p2.n f17449n;

    /* renamed from: o, reason: collision with root package name */
    private final HandlerThread f17450o;

    /* renamed from: p, reason: collision with root package name */
    private final Looper f17451p;

    /* renamed from: q, reason: collision with root package name */
    private final r3.d f17452q;

    /* renamed from: r, reason: collision with root package name */
    private final r3.b f17453r;

    /* renamed from: s, reason: collision with root package name */
    private final long f17454s;

    /* renamed from: t, reason: collision with root package name */
    private final boolean f17455t;

    /* renamed from: u, reason: collision with root package name */
    private final m f17456u;

    /* renamed from: v, reason: collision with root package name */
    private final ArrayList<d> f17457v;

    /* renamed from: w, reason: collision with root package name */
    private final p2.d f17458w;

    /* renamed from: x, reason: collision with root package name */
    private final f f17459x;

    /* renamed from: y, reason: collision with root package name */
    private final i2 f17460y;

    /* renamed from: z, reason: collision with root package name */
    private final l2 f17461z;

    class a implements d3.a {
        a() {
        }

        @Override // v0.d3.a
        public void a() {
            n1.this.N = true;
        }

        @Override // v0.d3.a
        public void b() {
            n1.this.f17449n.f(2);
        }
    }

    private static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final List<l2.c> f17463a;

        /* renamed from: b, reason: collision with root package name */
        private final u1.r0 f17464b;

        /* renamed from: c, reason: collision with root package name */
        private final int f17465c;

        /* renamed from: d, reason: collision with root package name */
        private final long f17466d;

        private b(List<l2.c> list, u1.r0 r0Var, int i8, long j8) {
            this.f17463a = list;
            this.f17464b = r0Var;
            this.f17465c = i8;
            this.f17466d = j8;
        }

        /* synthetic */ b(List list, u1.r0 r0Var, int i8, long j8, a aVar) {
            this(list, r0Var, i8, j8);
        }
    }

    private static class c {

        /* renamed from: a, reason: collision with root package name */
        public final int f17467a;

        /* renamed from: b, reason: collision with root package name */
        public final int f17468b;

        /* renamed from: c, reason: collision with root package name */
        public final int f17469c;

        /* renamed from: d, reason: collision with root package name */
        public final u1.r0 f17470d;
    }

    private static final class d implements Comparable<d> {

        /* renamed from: g, reason: collision with root package name */
        public final y2 f17471g;

        /* renamed from: h, reason: collision with root package name */
        public int f17472h;

        /* renamed from: i, reason: collision with root package name */
        public long f17473i;

        /* renamed from: j, reason: collision with root package name */
        public Object f17474j;

        public d(y2 y2Var) {
            this.f17471g = y2Var;
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            Object obj = this.f17474j;
            if ((obj == null) != (dVar.f17474j == null)) {
                return obj != null ? -1 : 1;
            }
            if (obj == null) {
                return 0;
            }
            int i8 = this.f17472h - dVar.f17472h;
            return i8 != 0 ? i8 : p2.m0.o(this.f17473i, dVar.f17473i);
        }

        public void c(int i8, long j8, Object obj) {
            this.f17472h = i8;
            this.f17473i = j8;
            this.f17474j = obj;
        }
    }

    public static final class e {

        /* renamed from: a, reason: collision with root package name */
        private boolean f17475a;

        /* renamed from: b, reason: collision with root package name */
        public r2 f17476b;

        /* renamed from: c, reason: collision with root package name */
        public int f17477c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f17478d;

        /* renamed from: e, reason: collision with root package name */
        public int f17479e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f17480f;

        /* renamed from: g, reason: collision with root package name */
        public int f17481g;

        public e(r2 r2Var) {
            this.f17476b = r2Var;
        }

        public void b(int i8) {
            this.f17475a |= i8 > 0;
            this.f17477c += i8;
        }

        public void c(int i8) {
            this.f17475a = true;
            this.f17480f = true;
            this.f17481g = i8;
        }

        public void d(r2 r2Var) {
            this.f17475a |= this.f17476b != r2Var;
            this.f17476b = r2Var;
        }

        public void e(int i8) {
            if (this.f17478d && this.f17479e != 5) {
                p2.a.a(i8 == 5);
                return;
            }
            this.f17475a = true;
            this.f17478d = true;
            this.f17479e = i8;
        }
    }

    public interface f {
        void a(e eVar);
    }

    private static final class g {

        /* renamed from: a, reason: collision with root package name */
        public final x.b f17482a;

        /* renamed from: b, reason: collision with root package name */
        public final long f17483b;

        /* renamed from: c, reason: collision with root package name */
        public final long f17484c;

        /* renamed from: d, reason: collision with root package name */
        public final boolean f17485d;

        /* renamed from: e, reason: collision with root package name */
        public final boolean f17486e;

        /* renamed from: f, reason: collision with root package name */
        public final boolean f17487f;

        public g(x.b bVar, long j8, long j9, boolean z8, boolean z9, boolean z10) {
            this.f17482a = bVar;
            this.f17483b = j8;
            this.f17484c = j9;
            this.f17485d = z8;
            this.f17486e = z9;
            this.f17487f = z10;
        }
    }

    private static final class h {

        /* renamed from: a, reason: collision with root package name */
        public final r3 f17488a;

        /* renamed from: b, reason: collision with root package name */
        public final int f17489b;

        /* renamed from: c, reason: collision with root package name */
        public final long f17490c;

        public h(r3 r3Var, int i8, long j8) {
            this.f17488a = r3Var;
            this.f17489b = i8;
            this.f17490c = j8;
        }
    }

    public n1(d3[] d3VarArr, n2.c0 c0Var, n2.d0 d0Var, x1 x1Var, o2.f fVar, int i8, boolean z8, w0.a aVar, i3 i3Var, w1 w1Var, long j8, boolean z9, Looper looper, p2.d dVar, f fVar2, w0.u1 u1Var) {
        this.f17459x = fVar2;
        this.f17442g = d3VarArr;
        this.f17445j = c0Var;
        this.f17446k = d0Var;
        this.f17447l = x1Var;
        this.f17448m = fVar;
        this.K = i8;
        this.L = z8;
        this.C = i3Var;
        this.A = w1Var;
        this.B = j8;
        this.V = j8;
        this.G = z9;
        this.f17458w = dVar;
        this.f17454s = x1Var.e();
        this.f17455t = x1Var.c();
        r2 r2VarK = r2.k(d0Var);
        this.D = r2VarK;
        this.E = new e(r2VarK);
        this.f17444i = new f3[d3VarArr.length];
        for (int i9 = 0; i9 < d3VarArr.length; i9++) {
            d3VarArr[i9].u(i9, u1Var);
            this.f17444i[i9] = d3VarArr[i9].l();
        }
        this.f17456u = new m(this, dVar);
        this.f17457v = new ArrayList<>();
        this.f17443h = com.google.common.collect.p0.h();
        this.f17452q = new r3.d();
        this.f17453r = new r3.b();
        c0Var.b(this, fVar);
        this.T = true;
        Handler handler = new Handler(looper);
        this.f17460y = new i2(aVar, handler);
        this.f17461z = new l2(this, aVar, handler, u1Var);
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
        this.f17450o = handlerThread;
        handlerThread.start();
        Looper looper2 = handlerThread.getLooper();
        this.f17451p = looper2;
        this.f17449n = dVar.c(looper2, this);
    }

    private long A() {
        f2 f2VarQ = this.f17460y.q();
        if (f2VarQ == null) {
            return 0L;
        }
        long jL = f2VarQ.l();
        if (!f2VarQ.f17267d) {
            return jL;
        }
        int i8 = 0;
        while (true) {
            d3[] d3VarArr = this.f17442g;
            if (i8 >= d3VarArr.length) {
                return jL;
            }
            if (R(d3VarArr[i8]) && this.f17442g[i8].s() == f2VarQ.f17266c[i8]) {
                long jV = this.f17442g[i8].v();
                if (jV == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                jL = Math.max(jV, jL);
            }
            i8++;
        }
    }

    static Object A0(r3.d dVar, r3.b bVar, int i8, boolean z8, Object obj, r3 r3Var, r3 r3Var2) {
        int iF = r3Var.f(obj);
        int iM = r3Var.m();
        int iH = iF;
        int iF2 = -1;
        for (int i9 = 0; i9 < iM && iF2 == -1; i9++) {
            iH = r3Var.h(iH, bVar, dVar, i8, z8);
            if (iH == -1) {
                break;
            }
            iF2 = r3Var2.f(r3Var.q(iH));
        }
        if (iF2 == -1) {
            return null;
        }
        return r3Var2.q(iF2);
    }

    private Pair<x.b, Long> B(r3 r3Var) {
        if (r3Var.u()) {
            return Pair.create(r2.l(), 0L);
        }
        Pair<Object, Long> pairN = r3Var.n(this.f17452q, this.f17453r, r3Var.e(this.L), -9223372036854775807L);
        x.b bVarB = this.f17460y.B(r3Var, pairN.first, 0L);
        long jLongValue = ((Long) pairN.second).longValue();
        if (bVarB.b()) {
            r3Var.l(bVarB.f17013a, this.f17453r);
            jLongValue = bVarB.f17015c == this.f17453r.n(bVarB.f17014b) ? this.f17453r.j() : 0L;
        }
        return Pair.create(bVarB, Long.valueOf(jLongValue));
    }

    private void B0(long j8, long j9) {
        this.f17449n.i(2);
        this.f17449n.h(2, j8 + j9);
    }

    private long D() {
        return E(this.D.f17590q);
    }

    private void D0(boolean z8) throws r {
        x.b bVar = this.f17460y.p().f17269f.f17281a;
        long jG0 = G0(bVar, this.D.f17592s, true, false);
        if (jG0 != this.D.f17592s) {
            r2 r2Var = this.D;
            this.D = M(bVar, jG0, r2Var.f17576c, r2Var.f17577d, z8, 5);
        }
    }

    private long E(long j8) {
        f2 f2VarJ = this.f17460y.j();
        if (f2VarJ == null) {
            return 0L;
        }
        return Math.max(0L, j8 - f2VarJ.y(this.R));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00ab A[Catch: all -> 0x0147, TryCatch #1 {all -> 0x0147, blocks: (B:22:0x00a1, B:24:0x00ab, B:27:0x00b1, B:29:0x00b7, B:30:0x00ba, B:32:0x00c0, B:34:0x00ca, B:36:0x00d2, B:40:0x00da, B:42:0x00e4, B:44:0x00f4, B:48:0x00fe, B:52:0x0110, B:56:0x0119), top: B:75:0x00a1 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void E0(v0.n1.h r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 346
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v0.n1.E0(v0.n1$h):void");
    }

    private void F(u1.u uVar) {
        if (this.f17460y.v(uVar)) {
            this.f17460y.y(this.R);
            W();
        }
    }

    private long F0(x.b bVar, long j8, boolean z8) throws r {
        return G0(bVar, j8, this.f17460y.p() != this.f17460y.q(), z8);
    }

    private void G(IOException iOException, int i8) {
        r rVarH = r.h(iOException, i8);
        f2 f2VarP = this.f17460y.p();
        if (f2VarP != null) {
            rVarH = rVarH.f(f2VarP.f17269f.f17281a);
        }
        p2.r.d("ExoPlayerImplInternal", "Playback error", rVarH);
        j1(false, false);
        this.D = this.D.f(rVarH);
    }

    private long G0(x.b bVar, long j8, boolean z8, boolean z9) throws r {
        k1();
        this.I = false;
        if (z9 || this.D.f17578e == 3) {
            b1(2);
        }
        f2 f2VarP = this.f17460y.p();
        f2 f2VarJ = f2VarP;
        while (f2VarJ != null && !bVar.equals(f2VarJ.f17269f.f17281a)) {
            f2VarJ = f2VarJ.j();
        }
        if (z8 || f2VarP != f2VarJ || (f2VarJ != null && f2VarJ.z(j8) < 0)) {
            for (d3 d3Var : this.f17442g) {
                n(d3Var);
            }
            if (f2VarJ != null) {
                while (this.f17460y.p() != f2VarJ) {
                    this.f17460y.b();
                }
                this.f17460y.z(f2VarJ);
                f2VarJ.x(1000000000000L);
                s();
            }
        }
        i2 i2Var = this.f17460y;
        if (f2VarJ != null) {
            i2Var.z(f2VarJ);
            if (!f2VarJ.f17267d) {
                f2VarJ.f17269f = f2VarJ.f17269f.b(j8);
            } else if (f2VarJ.f17268e) {
                long jL = f2VarJ.f17264a.l(j8);
                f2VarJ.f17264a.s(jL - this.f17454s, this.f17455t);
                j8 = jL;
            }
            u0(j8);
            W();
        } else {
            i2Var.f();
            u0(j8);
        }
        H(false);
        this.f17449n.f(2);
        return j8;
    }

    private void H(boolean z8) {
        f2 f2VarJ = this.f17460y.j();
        x.b bVar = f2VarJ == null ? this.D.f17575b : f2VarJ.f17269f.f17281a;
        boolean z9 = !this.D.f17584k.equals(bVar);
        if (z9) {
            this.D = this.D.b(bVar);
        }
        r2 r2Var = this.D;
        r2Var.f17590q = f2VarJ == null ? r2Var.f17592s : f2VarJ.i();
        this.D.f17591r = D();
        if ((z9 || z8) && f2VarJ != null && f2VarJ.f17267d) {
            m1(f2VarJ.n(), f2VarJ.o());
        }
    }

    private void H0(y2 y2Var) throws r {
        if (y2Var.f() == -9223372036854775807L) {
            I0(y2Var);
            return;
        }
        if (this.D.f17574a.u()) {
            this.f17457v.add(new d(y2Var));
            return;
        }
        d dVar = new d(y2Var);
        r3 r3Var = this.D.f17574a;
        if (!w0(dVar, r3Var, r3Var, this.K, this.L, this.f17452q, this.f17453r)) {
            y2Var.k(false);
        } else {
            this.f17457v.add(dVar);
            Collections.sort(this.f17457v);
        }
    }

    private void I(r3 r3Var, boolean z8) throws Throwable {
        boolean z9;
        g gVarY0 = y0(r3Var, this.D, this.Q, this.f17460y, this.K, this.L, this.f17452q, this.f17453r);
        x.b bVar = gVarY0.f17482a;
        long j8 = gVarY0.f17484c;
        boolean z10 = gVarY0.f17485d;
        long jF0 = gVarY0.f17483b;
        boolean z11 = (this.D.f17575b.equals(bVar) && jF0 == this.D.f17592s) ? false : true;
        h hVar = null;
        try {
            if (gVarY0.f17486e) {
                if (this.D.f17578e != 1) {
                    b1(4);
                }
                s0(false, false, false, true);
            }
            try {
                if (z11) {
                    z9 = false;
                    if (!r3Var.u()) {
                        for (f2 f2VarP = this.f17460y.p(); f2VarP != null; f2VarP = f2VarP.j()) {
                            if (f2VarP.f17269f.f17281a.equals(bVar)) {
                                f2VarP.f17269f = this.f17460y.r(r3Var, f2VarP.f17269f);
                                f2VarP.A();
                            }
                        }
                        jF0 = F0(bVar, jF0, z10);
                    }
                } else {
                    z9 = false;
                    if (!this.f17460y.F(r3Var, this.R, A())) {
                        D0(false);
                    }
                }
                r2 r2Var = this.D;
                p1(r3Var, bVar, r2Var.f17574a, r2Var.f17575b, gVarY0.f17487f ? jF0 : -9223372036854775807L);
                if (z11 || j8 != this.D.f17576c) {
                    r2 r2Var2 = this.D;
                    Object obj = r2Var2.f17575b.f17013a;
                    r3 r3Var2 = r2Var2.f17574a;
                    this.D = M(bVar, jF0, j8, this.D.f17577d, z11 && z8 && !r3Var2.u() && !r3Var2.l(obj, this.f17453r).f17601l, r3Var.f(obj) == -1 ? 4 : 3);
                }
                t0();
                x0(r3Var, this.D.f17574a);
                this.D = this.D.j(r3Var);
                if (!r3Var.u()) {
                    this.Q = null;
                }
                H(z9);
            } catch (Throwable th) {
                th = th;
                hVar = null;
                r2 r2Var3 = this.D;
                h hVar2 = hVar;
                p1(r3Var, bVar, r2Var3.f17574a, r2Var3.f17575b, gVarY0.f17487f ? jF0 : -9223372036854775807L);
                if (z11 || j8 != this.D.f17576c) {
                    r2 r2Var4 = this.D;
                    Object obj2 = r2Var4.f17575b.f17013a;
                    r3 r3Var3 = r2Var4.f17574a;
                    this.D = M(bVar, jF0, j8, this.D.f17577d, z11 && z8 && !r3Var3.u() && !r3Var3.l(obj2, this.f17453r).f17601l, r3Var.f(obj2) == -1 ? 4 : 3);
                }
                t0();
                x0(r3Var, this.D.f17574a);
                this.D = this.D.j(r3Var);
                if (!r3Var.u()) {
                    this.Q = hVar2;
                }
                H(false);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private void I0(y2 y2Var) throws r {
        if (y2Var.c() != this.f17451p) {
            this.f17449n.j(15, y2Var).a();
            return;
        }
        m(y2Var);
        int i8 = this.D.f17578e;
        if (i8 == 3 || i8 == 2) {
            this.f17449n.f(2);
        }
    }

    private void J(u1.u uVar) throws r {
        if (this.f17460y.v(uVar)) {
            f2 f2VarJ = this.f17460y.j();
            f2VarJ.p(this.f17456u.g().f17662g, this.D.f17574a);
            m1(f2VarJ.n(), f2VarJ.o());
            if (f2VarJ == this.f17460y.p()) {
                u0(f2VarJ.f17269f.f17282b);
                s();
                r2 r2Var = this.D;
                x.b bVar = r2Var.f17575b;
                long j8 = f2VarJ.f17269f.f17282b;
                this.D = M(bVar, j8, r2Var.f17576c, j8, false, 5);
            }
            W();
        }
    }

    private void J0(final y2 y2Var) {
        Looper looperC = y2Var.c();
        if (looperC.getThread().isAlive()) {
            this.f17458w.c(looperC, null).c(new Runnable() { // from class: v0.l1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f17384g.V(y2Var);
                }
            });
        } else {
            p2.r.i("TAG", "Trying to send message on a dead thread.");
            y2Var.k(false);
        }
    }

    private void K(t2 t2Var, float f8, boolean z8, boolean z9) throws r {
        if (z8) {
            if (z9) {
                this.E.b(1);
            }
            this.D = this.D.g(t2Var);
        }
        q1(t2Var.f17662g);
        for (d3 d3Var : this.f17442g) {
            if (d3Var != null) {
                d3Var.n(f8, t2Var.f17662g);
            }
        }
    }

    private void K0(long j8) {
        for (d3 d3Var : this.f17442g) {
            if (d3Var.s() != null) {
                L0(d3Var, j8);
            }
        }
    }

    private void L(t2 t2Var, boolean z8) throws r {
        K(t2Var, t2Var.f17662g, true, z8);
    }

    private void L0(d3 d3Var, long j8) {
        d3Var.k();
        if (d3Var instanceof d2.o) {
            ((d2.o) d3Var).a0(j8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private r2 M(x.b bVar, long j8, long j9, long j10, boolean z8, int i8) {
        List listR;
        u1.y0 y0Var;
        n2.d0 d0Var;
        this.T = (!this.T && j8 == this.D.f17592s && bVar.equals(this.D.f17575b)) ? false : true;
        t0();
        r2 r2Var = this.D;
        u1.y0 y0Var2 = r2Var.f17581h;
        n2.d0 d0Var2 = r2Var.f17582i;
        List list = r2Var.f17583j;
        if (this.f17461z.s()) {
            f2 f2VarP = this.f17460y.p();
            u1.y0 y0VarN = f2VarP == null ? u1.y0.f17030j : f2VarP.n();
            n2.d0 d0VarO = f2VarP == null ? this.f17446k : f2VarP.o();
            List listW = w(d0VarO.f14921c);
            if (f2VarP != null) {
                g2 g2Var = f2VarP.f17269f;
                if (g2Var.f17283c != j9) {
                    f2VarP.f17269f = g2Var.a(j9);
                }
            }
            y0Var = y0VarN;
            d0Var = d0VarO;
            listR = listW;
        } else if (bVar.equals(this.D.f17575b)) {
            listR = list;
            y0Var = y0Var2;
            d0Var = d0Var2;
        } else {
            y0Var = u1.y0.f17030j;
            d0Var = this.f17446k;
            listR = com.google.common.collect.q.r();
        }
        if (z8) {
            this.E.e(i8);
        }
        return this.D.c(bVar, j8, j9, j10, D(), y0Var, d0Var, listR);
    }

    private void M0(boolean z8, AtomicBoolean atomicBoolean) {
        if (this.M != z8) {
            this.M = z8;
            if (!z8) {
                for (d3 d3Var : this.f17442g) {
                    if (!R(d3Var) && this.f17443h.remove(d3Var)) {
                        d3Var.c();
                    }
                }
            }
        }
        if (atomicBoolean != null) {
            synchronized (this) {
                atomicBoolean.set(true);
                notifyAll();
            }
        }
    }

    private boolean N(d3 d3Var, f2 f2Var) {
        f2 f2VarJ = f2Var.j();
        return f2Var.f17269f.f17286f && f2VarJ.f17267d && ((d3Var instanceof d2.o) || (d3Var instanceof com.google.android.exoplayer2.metadata.a) || d3Var.v() >= f2VarJ.m());
    }

    private void N0(b bVar) throws Throwable {
        this.E.b(1);
        if (bVar.f17465c != -1) {
            this.Q = new h(new z2(bVar.f17463a, bVar.f17464b), bVar.f17465c, bVar.f17466d);
        }
        I(this.f17461z.C(bVar.f17463a, bVar.f17464b), false);
    }

    private boolean O() {
        f2 f2VarQ = this.f17460y.q();
        if (!f2VarQ.f17267d) {
            return false;
        }
        int i8 = 0;
        while (true) {
            d3[] d3VarArr = this.f17442g;
            if (i8 >= d3VarArr.length) {
                return true;
            }
            d3 d3Var = d3VarArr[i8];
            u1.p0 p0Var = f2VarQ.f17266c[i8];
            if (d3Var.s() != p0Var || (p0Var != null && !d3Var.j() && !N(d3Var, f2VarQ))) {
                break;
            }
            i8++;
        }
        return false;
    }

    private static boolean P(boolean z8, x.b bVar, long j8, x.b bVar2, r3.b bVar3, long j9) {
        if (!z8 && j8 == j9 && bVar.f17013a.equals(bVar2.f17013a)) {
            return (bVar.b() && bVar3.t(bVar.f17014b)) ? (bVar3.k(bVar.f17014b, bVar.f17015c) == 4 || bVar3.k(bVar.f17014b, bVar.f17015c) == 2) ? false : true : bVar2.b() && bVar3.t(bVar2.f17014b);
        }
        return false;
    }

    private void P0(boolean z8) {
        if (z8 == this.O) {
            return;
        }
        this.O = z8;
        r2 r2Var = this.D;
        int i8 = r2Var.f17578e;
        if (z8 || i8 == 4 || i8 == 1) {
            this.D = r2Var.d(z8);
        } else {
            this.f17449n.f(2);
        }
    }

    private boolean Q() {
        f2 f2VarJ = this.f17460y.j();
        return (f2VarJ == null || f2VarJ.k() == Long.MIN_VALUE) ? false : true;
    }

    private void Q0(boolean z8) throws r {
        this.G = z8;
        t0();
        if (!this.H || this.f17460y.q() == this.f17460y.p()) {
            return;
        }
        D0(true);
        H(false);
    }

    private static boolean R(d3 d3Var) {
        return d3Var.getState() != 0;
    }

    private boolean S() {
        f2 f2VarP = this.f17460y.p();
        long j8 = f2VarP.f17269f.f17285e;
        return f2VarP.f17267d && (j8 == -9223372036854775807L || this.D.f17592s < j8 || !e1());
    }

    private void S0(boolean z8, int i8, boolean z9, int i9) throws r {
        this.E.b(z9 ? 1 : 0);
        this.E.c(i9);
        this.D = this.D.e(z8, i8);
        this.I = false;
        h0(z8);
        if (!e1()) {
            k1();
            o1();
            return;
        }
        int i10 = this.D.f17578e;
        if (i10 == 3) {
            h1();
        } else if (i10 != 2) {
            return;
        }
        this.f17449n.f(2);
    }

    private static boolean T(r2 r2Var, r3.b bVar) {
        x.b bVar2 = r2Var.f17575b;
        r3 r3Var = r2Var.f17574a;
        return r3Var.u() || r3Var.l(bVar2.f17013a, bVar).f17601l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean U() {
        return Boolean.valueOf(this.F);
    }

    private void U0(t2 t2Var) throws r {
        this.f17456u.b(t2Var);
        L(this.f17456u.g(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V(y2 y2Var) {
        try {
            m(y2Var);
        } catch (r e8) {
            p2.r.d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e8);
            throw new RuntimeException(e8);
        }
    }

    private void W() {
        boolean zD1 = d1();
        this.J = zD1;
        if (zD1) {
            this.f17460y.j().d(this.R);
        }
        l1();
    }

    private void W0(int i8) throws r {
        this.K = i8;
        if (!this.f17460y.G(this.D.f17574a, i8)) {
            D0(true);
        }
        H(false);
    }

    private void X() {
        this.E.d(this.D);
        if (this.E.f17475a) {
            this.f17459x.a(this.E);
            this.E = new e(this.D);
        }
    }

    private void X0(i3 i3Var) {
        this.C = i3Var;
    }

    private boolean Y(long j8, long j9) {
        if (this.O && this.N) {
            return false;
        }
        B0(j8, j9);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0037, code lost:
    
        if (r1 > 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0039, code lost:
    
        r3 = r7.f17457v.get(r1 - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0044, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0045, code lost:
    
        if (r3 == null) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0047, code lost:
    
        r4 = r3.f17472h;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0049, code lost:
    
        if (r4 > r0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004b, code lost:
    
        if (r4 != r0) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0051, code lost:
    
        if (r3.f17473i <= r8) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        r1 = r1 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0055, code lost:
    
        if (r1 <= 0) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005e, code lost:
    
        if (r1 >= r7.f17457v.size()) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0060, code lost:
    
        r3 = r7.f17457v.get(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0069, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006a, code lost:
    
        if (r3 == null) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006e, code lost:
    
        if (r3.f17474j == null) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0070, code lost:
    
        r4 = r3.f17472h;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0072, code lost:
    
        if (r4 < r0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0074, code lost:
    
        if (r4 != r0) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007a, code lost:
    
        if (r3.f17473i > r8) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007c, code lost:
    
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0084, code lost:
    
        if (r1 >= r7.f17457v.size()) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0087, code lost:
    
        if (r3 == null) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008b, code lost:
    
        if (r3.f17474j == null) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x008f, code lost:
    
        if (r3.f17472h != r0) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0091, code lost:
    
        r4 = r3.f17473i;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0095, code lost:
    
        if (r4 <= r8) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0099, code lost:
    
        if (r4 > r10) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x009b, code lost:
    
        I0(r3.f17471g);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a6, code lost:
    
        if (r3.f17471g.b() != false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ae, code lost:
    
        if (r3.f17471g.j() == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b1, code lost:
    
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00b4, code lost:
    
        r7.f17457v.remove(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00bf, code lost:
    
        if (r1 >= r7.f17457v.size()) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00c1, code lost:
    
        r3 = r7.f17457v.get(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00ca, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00cc, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00d3, code lost:
    
        if (r3.f17471g.b() != false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00dd, code lost:
    
        r7.f17457v.remove(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00e2, code lost:
    
        throw r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00e3, code lost:
    
        r7.S = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00e5, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0045, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x006a, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0055 -> B:12:0x0039). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0084 -> B:25:0x0060). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void Z(long r8, long r10) throws v0.r {
        /*
            Method dump skipped, instructions count: 230
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v0.n1.Z(long, long):void");
    }

    private void Z0(boolean z8) throws r {
        this.L = z8;
        if (!this.f17460y.H(this.D.f17574a, z8)) {
            D0(true);
        }
        H(false);
    }

    private void a0() throws r {
        g2 g2VarO;
        this.f17460y.y(this.R);
        if (this.f17460y.D() && (g2VarO = this.f17460y.o(this.R, this.D)) != null) {
            f2 f2VarG = this.f17460y.g(this.f17444i, this.f17445j, this.f17447l.i(), this.f17461z, g2VarO, this.f17446k);
            f2VarG.f17264a.i(this, g2VarO.f17282b);
            if (this.f17460y.p() == f2VarG) {
                u0(g2VarO.f17282b);
            }
            H(false);
        }
        if (!this.J) {
            W();
        } else {
            this.J = Q();
            l1();
        }
    }

    private void a1(u1.r0 r0Var) throws Throwable {
        this.E.b(1);
        I(this.f17461z.D(r0Var), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void b0() throws v0.r {
        /*
            r14 = this;
            r0 = 0
            r1 = 1
            r2 = 0
        L3:
            boolean r3 = r14.c1()
            if (r3 == 0) goto L61
            if (r2 == 0) goto Le
            r14.X()
        Le:
            v0.i2 r2 = r14.f17460y
            v0.f2 r2 = r2.b()
            java.lang.Object r2 = p2.a.e(r2)
            v0.f2 r2 = (v0.f2) r2
            v0.r2 r3 = r14.D
            u1.x$b r3 = r3.f17575b
            java.lang.Object r3 = r3.f17013a
            v0.g2 r4 = r2.f17269f
            u1.x$b r4 = r4.f17281a
            java.lang.Object r4 = r4.f17013a
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L45
            v0.r2 r3 = r14.D
            u1.x$b r3 = r3.f17575b
            int r4 = r3.f17014b
            r5 = -1
            if (r4 != r5) goto L45
            v0.g2 r4 = r2.f17269f
            u1.x$b r4 = r4.f17281a
            int r6 = r4.f17014b
            if (r6 != r5) goto L45
            int r3 = r3.f17017e
            int r4 = r4.f17017e
            if (r3 == r4) goto L45
            r3 = 1
            goto L46
        L45:
            r3 = 0
        L46:
            v0.g2 r2 = r2.f17269f
            u1.x$b r5 = r2.f17281a
            long r10 = r2.f17282b
            long r8 = r2.f17283c
            r12 = r3 ^ 1
            r13 = 0
            r4 = r14
            r6 = r10
            v0.r2 r2 = r4.M(r5, r6, r8, r10, r12, r13)
            r14.D = r2
            r14.t0()
            r14.o1()
            r2 = 1
            goto L3
        L61:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: v0.n1.b0():void");
    }

    private void b1(int i8) {
        r2 r2Var = this.D;
        if (r2Var.f17578e != i8) {
            if (i8 != 2) {
                this.W = -9223372036854775807L;
            }
            this.D = r2Var.h(i8);
        }
    }

    private void c0() {
        f2 f2VarQ = this.f17460y.q();
        if (f2VarQ == null) {
            return;
        }
        int i8 = 0;
        if (f2VarQ.j() != null && !this.H) {
            if (O()) {
                if (f2VarQ.j().f17267d || this.R >= f2VarQ.j().m()) {
                    n2.d0 d0VarO = f2VarQ.o();
                    f2 f2VarC = this.f17460y.c();
                    n2.d0 d0VarO2 = f2VarC.o();
                    r3 r3Var = this.D.f17574a;
                    p1(r3Var, f2VarC.f17269f.f17281a, r3Var, f2VarQ.f17269f.f17281a, -9223372036854775807L);
                    if (f2VarC.f17267d && f2VarC.f17264a.p() != -9223372036854775807L) {
                        K0(f2VarC.m());
                        return;
                    }
                    for (int i9 = 0; i9 < this.f17442g.length; i9++) {
                        boolean zC = d0VarO.c(i9);
                        boolean zC2 = d0VarO2.c(i9);
                        if (zC && !this.f17442g[i9].x()) {
                            boolean z8 = this.f17444i[i9].h() == -2;
                            g3 g3Var = d0VarO.f14920b[i9];
                            g3 g3Var2 = d0VarO2.f14920b[i9];
                            if (!zC2 || !g3Var2.equals(g3Var) || z8) {
                                L0(this.f17442g[i9], f2VarC.m());
                            }
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (!f2VarQ.f17269f.f17289i && !this.H) {
            return;
        }
        while (true) {
            d3[] d3VarArr = this.f17442g;
            if (i8 >= d3VarArr.length) {
                return;
            }
            d3 d3Var = d3VarArr[i8];
            u1.p0 p0Var = f2VarQ.f17266c[i8];
            if (p0Var != null && d3Var.s() == p0Var && d3Var.j()) {
                long j8 = f2VarQ.f17269f.f17285e;
                L0(d3Var, (j8 == -9223372036854775807L || j8 == Long.MIN_VALUE) ? -9223372036854775807L : f2VarQ.l() + f2VarQ.f17269f.f17285e);
            }
            i8++;
        }
    }

    private boolean c1() {
        f2 f2VarP;
        f2 f2VarJ;
        return e1() && !this.H && (f2VarP = this.f17460y.p()) != null && (f2VarJ = f2VarP.j()) != null && this.R >= f2VarJ.m() && f2VarJ.f17270g;
    }

    private void d0() throws r {
        f2 f2VarQ = this.f17460y.q();
        if (f2VarQ == null || this.f17460y.p() == f2VarQ || f2VarQ.f17270g || !q0()) {
            return;
        }
        s();
    }

    private boolean d1() {
        if (!Q()) {
            return false;
        }
        f2 f2VarJ = this.f17460y.j();
        return this.f17447l.h(f2VarJ == this.f17460y.p() ? f2VarJ.y(this.R) : f2VarJ.y(this.R) - f2VarJ.f17269f.f17282b, E(f2VarJ.k()), this.f17456u.g().f17662g);
    }

    private void e0() throws Throwable {
        I(this.f17461z.i(), true);
    }

    private boolean e1() {
        r2 r2Var = this.D;
        return r2Var.f17585l && r2Var.f17586m == 0;
    }

    private void f0(c cVar) throws Throwable {
        this.E.b(1);
        I(this.f17461z.v(cVar.f17467a, cVar.f17468b, cVar.f17469c, cVar.f17470d), false);
    }

    private boolean f1(boolean z8) {
        if (this.P == 0) {
            return S();
        }
        if (!z8) {
            return false;
        }
        r2 r2Var = this.D;
        if (!r2Var.f17580g) {
            return true;
        }
        long jB = g1(r2Var.f17574a, this.f17460y.p().f17269f.f17281a) ? this.A.b() : -9223372036854775807L;
        f2 f2VarJ = this.f17460y.j();
        return (f2VarJ.q() && f2VarJ.f17269f.f17289i) || (f2VarJ.f17269f.f17281a.b() && !f2VarJ.f17267d) || this.f17447l.g(D(), this.f17456u.g().f17662g, this.I, jB);
    }

    private void g0() {
        for (f2 f2VarP = this.f17460y.p(); f2VarP != null; f2VarP = f2VarP.j()) {
            for (n2.t tVar : f2VarP.o().f14921c) {
                if (tVar != null) {
                    tVar.t();
                }
            }
        }
    }

    private boolean g1(r3 r3Var, x.b bVar) {
        if (bVar.b() || r3Var.u()) {
            return false;
        }
        r3Var.r(r3Var.l(bVar.f17013a, this.f17453r).f17598i, this.f17452q);
        if (!this.f17452q.h()) {
            return false;
        }
        r3.d dVar = this.f17452q;
        return dVar.f17618o && dVar.f17615l != -9223372036854775807L;
    }

    private void h0(boolean z8) {
        for (f2 f2VarP = this.f17460y.p(); f2VarP != null; f2VarP = f2VarP.j()) {
            for (n2.t tVar : f2VarP.o().f14921c) {
                if (tVar != null) {
                    tVar.k(z8);
                }
            }
        }
    }

    private void h1() throws r {
        this.I = false;
        this.f17456u.f();
        for (d3 d3Var : this.f17442g) {
            if (R(d3Var)) {
                d3Var.start();
            }
        }
    }

    private void i0() {
        for (f2 f2VarP = this.f17460y.p(); f2VarP != null; f2VarP = f2VarP.j()) {
            for (n2.t tVar : f2VarP.o().f14921c) {
                if (tVar != null) {
                    tVar.u();
                }
            }
        }
    }

    private void j1(boolean z8, boolean z9) {
        s0(z8 || !this.M, false, true, false);
        this.E.b(z9 ? 1 : 0);
        this.f17447l.j();
        b1(1);
    }

    private void k(b bVar, int i8) throws Throwable {
        this.E.b(1);
        l2 l2Var = this.f17461z;
        if (i8 == -1) {
            i8 = l2Var.q();
        }
        I(l2Var.f(i8, bVar.f17463a, bVar.f17464b), false);
    }

    private void k1() throws r {
        this.f17456u.h();
        for (d3 d3Var : this.f17442g) {
            if (R(d3Var)) {
                u(d3Var);
            }
        }
    }

    private void l() throws r {
        D0(true);
    }

    private void l0() {
        this.E.b(1);
        s0(false, false, false, true);
        this.f17447l.b();
        b1(this.D.f17574a.u() ? 4 : 2);
        this.f17461z.w(this.f17448m.f());
        this.f17449n.f(2);
    }

    private void l1() {
        f2 f2VarJ = this.f17460y.j();
        boolean z8 = this.J || (f2VarJ != null && f2VarJ.f17264a.n());
        r2 r2Var = this.D;
        if (z8 != r2Var.f17580g) {
            this.D = r2Var.a(z8);
        }
    }

    private void m(y2 y2Var) throws r {
        if (y2Var.j()) {
            return;
        }
        try {
            y2Var.g().r(y2Var.i(), y2Var.e());
        } finally {
            y2Var.k(true);
        }
    }

    private void m1(u1.y0 y0Var, n2.d0 d0Var) {
        this.f17447l.d(this.f17442g, y0Var, d0Var.f14921c);
    }

    private void n(d3 d3Var) throws r {
        if (R(d3Var)) {
            this.f17456u.a(d3Var);
            u(d3Var);
            d3Var.f();
            this.P--;
        }
    }

    private void n0() {
        s0(true, false, true, false);
        this.f17447l.f();
        b1(1);
        this.f17450o.quit();
        synchronized (this) {
            this.F = true;
            notifyAll();
        }
    }

    private void n1() throws r, IOException {
        if (this.D.f17574a.u() || !this.f17461z.s()) {
            return;
        }
        a0();
        c0();
        d0();
        b0();
    }

    private void o0(int i8, int i9, u1.r0 r0Var) throws Throwable {
        this.E.b(1);
        I(this.f17461z.A(i8, i9, r0Var), false);
    }

    private void o1() throws r {
        f2 f2VarP = this.f17460y.p();
        if (f2VarP == null) {
            return;
        }
        long jP = f2VarP.f17267d ? f2VarP.f17264a.p() : -9223372036854775807L;
        if (jP != -9223372036854775807L) {
            u0(jP);
            if (jP != this.D.f17592s) {
                r2 r2Var = this.D;
                this.D = M(r2Var.f17575b, jP, r2Var.f17576c, jP, true, 5);
            }
        } else {
            long jI = this.f17456u.i(f2VarP != this.f17460y.q());
            this.R = jI;
            long jY = f2VarP.y(jI);
            Z(this.D.f17592s, jY);
            this.D.f17592s = jY;
        }
        this.D.f17590q = this.f17460y.j().i();
        this.D.f17591r = D();
        r2 r2Var2 = this.D;
        if (r2Var2.f17585l && r2Var2.f17578e == 3 && g1(r2Var2.f17574a, r2Var2.f17575b) && this.D.f17587n.f17662g == 1.0f) {
            float fA = this.A.a(x(), D());
            if (this.f17456u.g().f17662g != fA) {
                this.f17456u.b(this.D.f17587n.e(fA));
                K(this.D.f17587n, this.f17456u.g().f17662g, false, false);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01c1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0138  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void p() throws v0.r, java.io.IOException {
        /*
            Method dump skipped, instructions count: 497
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v0.n1.p():void");
    }

    private void p1(r3 r3Var, x.b bVar, r3 r3Var2, x.b bVar2, long j8) {
        if (!g1(r3Var, bVar)) {
            t2 t2Var = bVar.b() ? t2.f17660j : this.D.f17587n;
            if (this.f17456u.g().equals(t2Var)) {
                return;
            }
            this.f17456u.b(t2Var);
            return;
        }
        r3Var.r(r3Var.l(bVar.f17013a, this.f17453r).f17598i, this.f17452q);
        this.A.e((z1.g) p2.m0.j(this.f17452q.f17620q));
        if (j8 != -9223372036854775807L) {
            this.A.d(z(r3Var, bVar.f17013a, j8));
            return;
        }
        if (p2.m0.c(r3Var2.u() ? null : r3Var2.r(r3Var2.l(bVar2.f17013a, this.f17453r).f17598i, this.f17452q).f17610g, this.f17452q.f17610g)) {
            return;
        }
        this.A.d(-9223372036854775807L);
    }

    private void q(int i8, boolean z8) throws r {
        d3 d3Var = this.f17442g[i8];
        if (R(d3Var)) {
            return;
        }
        f2 f2VarQ = this.f17460y.q();
        boolean z9 = f2VarQ == this.f17460y.p();
        n2.d0 d0VarO = f2VarQ.o();
        g3 g3Var = d0VarO.f14920b[i8];
        r1[] r1VarArrY = y(d0VarO.f14921c[i8]);
        boolean z10 = e1() && this.D.f17578e == 3;
        boolean z11 = !z8 && z10;
        this.P++;
        this.f17443h.add(d3Var);
        d3Var.i(g3Var, r1VarArrY, f2VarQ.f17266c[i8], this.R, z11, z9, f2VarQ.m(), f2VarQ.l());
        d3Var.r(11, new a());
        this.f17456u.c(d3Var);
        if (z10) {
            d3Var.start();
        }
    }

    private boolean q0() throws r {
        f2 f2VarQ = this.f17460y.q();
        n2.d0 d0VarO = f2VarQ.o();
        int i8 = 0;
        boolean z8 = false;
        while (true) {
            d3[] d3VarArr = this.f17442g;
            if (i8 >= d3VarArr.length) {
                return !z8;
            }
            d3 d3Var = d3VarArr[i8];
            if (R(d3Var)) {
                boolean z9 = d3Var.s() != f2VarQ.f17266c[i8];
                if (!d0VarO.c(i8) || z9) {
                    if (!d3Var.x()) {
                        d3Var.o(y(d0VarO.f14921c[i8]), f2VarQ.f17266c[i8], f2VarQ.m(), f2VarQ.l());
                    } else if (d3Var.d()) {
                        n(d3Var);
                    } else {
                        z8 = true;
                    }
                }
            }
            i8++;
        }
    }

    private void q1(float f8) {
        for (f2 f2VarP = this.f17460y.p(); f2VarP != null; f2VarP = f2VarP.j()) {
            for (n2.t tVar : f2VarP.o().f14921c) {
                if (tVar != null) {
                    tVar.r(f8);
                }
            }
        }
    }

    private void r0() throws r {
        float f8 = this.f17456u.g().f17662g;
        f2 f2VarQ = this.f17460y.q();
        boolean z8 = true;
        for (f2 f2VarP = this.f17460y.p(); f2VarP != null && f2VarP.f17267d; f2VarP = f2VarP.j()) {
            n2.d0 d0VarV = f2VarP.v(f8, this.D.f17574a);
            if (!d0VarV.a(f2VarP.o())) {
                i2 i2Var = this.f17460y;
                if (z8) {
                    f2 f2VarP2 = i2Var.p();
                    boolean z9 = this.f17460y.z(f2VarP2);
                    boolean[] zArr = new boolean[this.f17442g.length];
                    long jB = f2VarP2.b(d0VarV, this.D.f17592s, z9, zArr);
                    r2 r2Var = this.D;
                    boolean z10 = (r2Var.f17578e == 4 || jB == r2Var.f17592s) ? false : true;
                    r2 r2Var2 = this.D;
                    this.D = M(r2Var2.f17575b, jB, r2Var2.f17576c, r2Var2.f17577d, z10, 5);
                    if (z10) {
                        u0(jB);
                    }
                    boolean[] zArr2 = new boolean[this.f17442g.length];
                    int i8 = 0;
                    while (true) {
                        d3[] d3VarArr = this.f17442g;
                        if (i8 >= d3VarArr.length) {
                            break;
                        }
                        d3 d3Var = d3VarArr[i8];
                        zArr2[i8] = R(d3Var);
                        u1.p0 p0Var = f2VarP2.f17266c[i8];
                        if (zArr2[i8]) {
                            if (p0Var != d3Var.s()) {
                                n(d3Var);
                            } else if (zArr[i8]) {
                                d3Var.w(this.R);
                            }
                        }
                        i8++;
                    }
                    t(zArr2);
                } else {
                    i2Var.z(f2VarP);
                    if (f2VarP.f17267d) {
                        f2VarP.a(d0VarV, Math.max(f2VarP.f17269f.f17282b, f2VarP.y(this.R)), false);
                    }
                }
                H(true);
                if (this.D.f17578e != 4) {
                    W();
                    o1();
                    this.f17449n.f(2);
                    return;
                }
                return;
            }
            if (f2VarP == f2VarQ) {
                z8 = false;
            }
        }
    }

    private synchronized void r1(s2.o<Boolean> oVar, long j8) {
        long jA = this.f17458w.a() + j8;
        boolean z8 = false;
        while (!oVar.get().booleanValue() && j8 > 0) {
            try {
                this.f17458w.d();
                wait(j8);
            } catch (InterruptedException unused) {
                z8 = true;
            }
            j8 = jA - this.f17458w.a();
        }
        if (z8) {
            Thread.currentThread().interrupt();
        }
    }

    private void s() throws r {
        t(new boolean[this.f17442g.length]);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00a6 A[PHI: r4 r5 r7
  0x00a6: PHI (r4v3 u1.x$b) = (r4v2 u1.x$b), (r4v8 u1.x$b) binds: [B:30:0x0079, B:32:0x009e] A[DONT_GENERATE, DONT_INLINE]
  0x00a6: PHI (r5v2 long) = (r5v1 long), (r5v4 long) binds: [B:30:0x0079, B:32:0x009e] A[DONT_GENERATE, DONT_INLINE]
  0x00a6: PHI (r7v3 long) = (r7v2 long), (r7v5 long) binds: [B:30:0x0079, B:32:0x009e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void s0(boolean r30, boolean r31, boolean r32, boolean r33) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v0.n1.s0(boolean, boolean, boolean, boolean):void");
    }

    private void t(boolean[] zArr) throws r {
        f2 f2VarQ = this.f17460y.q();
        n2.d0 d0VarO = f2VarQ.o();
        for (int i8 = 0; i8 < this.f17442g.length; i8++) {
            if (!d0VarO.c(i8) && this.f17443h.remove(this.f17442g[i8])) {
                this.f17442g[i8].c();
            }
        }
        for (int i9 = 0; i9 < this.f17442g.length; i9++) {
            if (d0VarO.c(i9)) {
                q(i9, zArr[i9]);
            }
        }
        f2VarQ.f17270g = true;
    }

    private void t0() {
        f2 f2VarP = this.f17460y.p();
        this.H = f2VarP != null && f2VarP.f17269f.f17288h && this.G;
    }

    private void u(d3 d3Var) throws r {
        if (d3Var.getState() == 2) {
            d3Var.stop();
        }
    }

    private void u0(long j8) throws r {
        f2 f2VarP = this.f17460y.p();
        long jZ = f2VarP == null ? j8 + 1000000000000L : f2VarP.z(j8);
        this.R = jZ;
        this.f17456u.d(jZ);
        for (d3 d3Var : this.f17442g) {
            if (R(d3Var)) {
                d3Var.w(this.R);
            }
        }
        g0();
    }

    private static void v0(r3 r3Var, d dVar, r3.d dVar2, r3.b bVar) {
        int i8 = r3Var.r(r3Var.l(dVar.f17474j, bVar).f17598i, dVar2).f17625v;
        Object obj = r3Var.k(i8, bVar, true).f17597h;
        long j8 = bVar.f17599j;
        dVar.c(i8, j8 != -9223372036854775807L ? j8 - 1 : Long.MAX_VALUE, obj);
    }

    private com.google.common.collect.q<Metadata> w(n2.t[] tVarArr) {
        q.a aVar = new q.a();
        boolean z8 = false;
        for (n2.t tVar : tVarArr) {
            if (tVar != null) {
                Metadata metadata = tVar.c(0).f17536p;
                if (metadata == null) {
                    aVar.a(new Metadata(new Metadata.Entry[0]));
                } else {
                    aVar.a(metadata);
                    z8 = true;
                }
            }
        }
        return z8 ? aVar.h() : com.google.common.collect.q.r();
    }

    private static boolean w0(d dVar, r3 r3Var, r3 r3Var2, int i8, boolean z8, r3.d dVar2, r3.b bVar) {
        Object obj = dVar.f17474j;
        if (obj == null) {
            Pair<Object, Long> pairZ0 = z0(r3Var, new h(dVar.f17471g.h(), dVar.f17471g.d(), dVar.f17471g.f() == Long.MIN_VALUE ? -9223372036854775807L : p2.m0.B0(dVar.f17471g.f())), false, i8, z8, dVar2, bVar);
            if (pairZ0 == null) {
                return false;
            }
            dVar.c(r3Var.f(pairZ0.first), ((Long) pairZ0.second).longValue(), pairZ0.first);
            if (dVar.f17471g.f() == Long.MIN_VALUE) {
                v0(r3Var, dVar, dVar2, bVar);
            }
            return true;
        }
        int iF = r3Var.f(obj);
        if (iF == -1) {
            return false;
        }
        if (dVar.f17471g.f() == Long.MIN_VALUE) {
            v0(r3Var, dVar, dVar2, bVar);
            return true;
        }
        dVar.f17472h = iF;
        r3Var2.l(dVar.f17474j, bVar);
        if (bVar.f17601l && r3Var2.r(bVar.f17598i, dVar2).f17624u == r3Var2.f(dVar.f17474j)) {
            Pair<Object, Long> pairN = r3Var.n(dVar2, bVar, r3Var.l(dVar.f17474j, bVar).f17598i, dVar.f17473i + bVar.q());
            dVar.c(r3Var.f(pairN.first), ((Long) pairN.second).longValue(), pairN.first);
        }
        return true;
    }

    private long x() {
        r2 r2Var = this.D;
        return z(r2Var.f17574a, r2Var.f17575b.f17013a, r2Var.f17592s);
    }

    private void x0(r3 r3Var, r3 r3Var2) {
        if (r3Var.u() && r3Var2.u()) {
            return;
        }
        for (int size = this.f17457v.size() - 1; size >= 0; size--) {
            if (!w0(this.f17457v.get(size), r3Var, r3Var2, this.K, this.L, this.f17452q, this.f17453r)) {
                this.f17457v.get(size).f17471g.k(false);
                this.f17457v.remove(size);
            }
        }
        Collections.sort(this.f17457v);
    }

    private static r1[] y(n2.t tVar) {
        int length = tVar != null ? tVar.length() : 0;
        r1[] r1VarArr = new r1[length];
        for (int i8 = 0; i8 < length; i8++) {
            r1VarArr[i8] = tVar.c(i8);
        }
        return r1VarArr;
    }

    private static g y0(r3 r3Var, r2 r2Var, h hVar, i2 i2Var, int i8, boolean z8, r3.d dVar, r3.b bVar) {
        int i9;
        x.b bVar2;
        long jLongValue;
        int i10;
        boolean z9;
        boolean z10;
        boolean z11;
        int iE;
        int iE2;
        boolean z12;
        i2 i2Var2;
        long j8;
        int i11;
        boolean z13;
        int iE3;
        boolean z14;
        boolean z15;
        if (r3Var.u()) {
            return new g(r2.l(), 0L, -9223372036854775807L, false, true, false);
        }
        x.b bVar3 = r2Var.f17575b;
        Object obj = bVar3.f17013a;
        boolean zT = T(r2Var, bVar);
        long j9 = (r2Var.f17575b.b() || zT) ? r2Var.f17576c : r2Var.f17592s;
        if (hVar != null) {
            i9 = -1;
            Pair<Object, Long> pairZ0 = z0(r3Var, hVar, true, i8, z8, dVar, bVar);
            if (pairZ0 == null) {
                iE3 = r3Var.e(z8);
                jLongValue = j9;
                z13 = false;
                z14 = false;
                z15 = true;
            } else {
                if (hVar.f17490c == -9223372036854775807L) {
                    iE3 = r3Var.l(pairZ0.first, bVar).f17598i;
                    jLongValue = j9;
                    z13 = false;
                } else {
                    obj = pairZ0.first;
                    jLongValue = ((Long) pairZ0.second).longValue();
                    z13 = true;
                    iE3 = -1;
                }
                z14 = r2Var.f17578e == 4;
                z15 = false;
            }
            z11 = z13;
            z9 = z14;
            z10 = z15;
            i10 = iE3;
            bVar2 = bVar3;
        } else {
            i9 = -1;
            if (r2Var.f17574a.u()) {
                iE = r3Var.e(z8);
            } else if (r3Var.f(obj) == -1) {
                Object objA0 = A0(dVar, bVar, i8, z8, obj, r2Var.f17574a, r3Var);
                if (objA0 == null) {
                    iE2 = r3Var.e(z8);
                    z12 = true;
                } else {
                    iE2 = r3Var.l(objA0, bVar).f17598i;
                    z12 = false;
                }
                i10 = iE2;
                z10 = z12;
                jLongValue = j9;
                bVar2 = bVar3;
                z9 = false;
                z11 = false;
            } else if (j9 == -9223372036854775807L) {
                iE = r3Var.l(obj, bVar).f17598i;
            } else if (zT) {
                bVar2 = bVar3;
                r2Var.f17574a.l(bVar2.f17013a, bVar);
                if (r2Var.f17574a.r(bVar.f17598i, dVar).f17624u == r2Var.f17574a.f(bVar2.f17013a)) {
                    Pair<Object, Long> pairN = r3Var.n(dVar, bVar, r3Var.l(obj, bVar).f17598i, j9 + bVar.q());
                    obj = pairN.first;
                    jLongValue = ((Long) pairN.second).longValue();
                } else {
                    jLongValue = j9;
                }
                i10 = -1;
                z9 = false;
                z10 = false;
                z11 = true;
            } else {
                bVar2 = bVar3;
                jLongValue = j9;
                i10 = -1;
                z9 = false;
                z10 = false;
                z11 = false;
            }
            i10 = iE;
            jLongValue = j9;
            bVar2 = bVar3;
            z9 = false;
            z10 = false;
            z11 = false;
        }
        if (i10 != i9) {
            Pair<Object, Long> pairN2 = r3Var.n(dVar, bVar, i10, -9223372036854775807L);
            obj = pairN2.first;
            jLongValue = ((Long) pairN2.second).longValue();
            i2Var2 = i2Var;
            j8 = -9223372036854775807L;
        } else {
            i2Var2 = i2Var;
            j8 = jLongValue;
        }
        x.b bVarB = i2Var2.B(r3Var, obj, jLongValue);
        int i12 = bVarB.f17017e;
        boolean z16 = bVar2.f17013a.equals(obj) && !bVar2.b() && !bVarB.b() && (i12 == i9 || ((i11 = bVar2.f17017e) != i9 && i12 >= i11));
        x.b bVar4 = bVar2;
        boolean zP = P(zT, bVar2, j9, bVarB, r3Var.l(obj, bVar), j8);
        if (z16 || zP) {
            bVarB = bVar4;
        }
        if (bVarB.b()) {
            if (bVarB.equals(bVar4)) {
                jLongValue = r2Var.f17592s;
            } else {
                r3Var.l(bVarB.f17013a, bVar);
                jLongValue = bVarB.f17015c == bVar.n(bVarB.f17014b) ? bVar.j() : 0L;
            }
        }
        return new g(bVarB, jLongValue, j8, z9, z10, z11);
    }

    private long z(r3 r3Var, Object obj, long j8) {
        r3Var.r(r3Var.l(obj, this.f17453r).f17598i, this.f17452q);
        r3.d dVar = this.f17452q;
        if (dVar.f17615l != -9223372036854775807L && dVar.h()) {
            r3.d dVar2 = this.f17452q;
            if (dVar2.f17618o) {
                return p2.m0.B0(dVar2.c() - this.f17452q.f17615l) - (j8 + this.f17453r.q());
            }
        }
        return -9223372036854775807L;
    }

    private static Pair<Object, Long> z0(r3 r3Var, h hVar, boolean z8, int i8, boolean z9, r3.d dVar, r3.b bVar) {
        Pair<Object, Long> pairN;
        Object objA0;
        r3 r3Var2 = hVar.f17488a;
        if (r3Var.u()) {
            return null;
        }
        r3 r3Var3 = r3Var2.u() ? r3Var : r3Var2;
        try {
            pairN = r3Var3.n(dVar, bVar, hVar.f17489b, hVar.f17490c);
        } catch (IndexOutOfBoundsException unused) {
        }
        if (r3Var.equals(r3Var3)) {
            return pairN;
        }
        if (r3Var.f(pairN.first) != -1) {
            return (r3Var3.l(pairN.first, bVar).f17601l && r3Var3.r(bVar.f17598i, dVar).f17624u == r3Var3.f(pairN.first)) ? r3Var.n(dVar, bVar, r3Var.l(pairN.first, bVar).f17598i, hVar.f17490c) : pairN;
        }
        if (z8 && (objA0 = A0(dVar, bVar, i8, z9, pairN.first, r3Var3, r3Var)) != null) {
            return r3Var.n(dVar, bVar, r3Var.l(objA0, bVar).f17598i, -9223372036854775807L);
        }
        return null;
    }

    public Looper C() {
        return this.f17451p;
    }

    public void C0(r3 r3Var, int i8, long j8) {
        this.f17449n.j(3, new h(r3Var, i8, j8)).a();
    }

    public void O0(List<l2.c> list, int i8, long j8, u1.r0 r0Var) {
        this.f17449n.j(17, new b(list, r0Var, i8, j8, null)).a();
    }

    public void R0(boolean z8, int i8) {
        this.f17449n.a(1, z8 ? 1 : 0, i8).a();
    }

    public void T0(t2 t2Var) {
        this.f17449n.j(4, t2Var).a();
    }

    public void V0(int i8) {
        this.f17449n.a(11, i8, 0).a();
    }

    public void Y0(boolean z8) {
        this.f17449n.a(12, z8 ? 1 : 0, 0).a();
    }

    @Override // v0.y2.a
    public synchronized void a(y2 y2Var) {
        if (!this.F && this.f17450o.isAlive()) {
            this.f17449n.j(14, y2Var).a();
            return;
        }
        p2.r.i("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        y2Var.k(false);
    }

    @Override // n2.c0.a
    public void c() {
        this.f17449n.f(10);
    }

    @Override // v0.l2.d
    public void d() {
        this.f17449n.f(22);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) throws Throwable {
        f2 f2VarQ;
        int i8;
        IOException iOException;
        try {
            switch (message.what) {
                case 0:
                    l0();
                    break;
                case 1:
                    S0(message.arg1 != 0, message.arg2, true, 1);
                    break;
                case 2:
                    p();
                    break;
                case 3:
                    E0((h) message.obj);
                    break;
                case 4:
                    U0((t2) message.obj);
                    break;
                case 5:
                    X0((i3) message.obj);
                    break;
                case 6:
                    j1(false, true);
                    break;
                case 7:
                    n0();
                    return true;
                case 8:
                    J((u1.u) message.obj);
                    break;
                case 9:
                    F((u1.u) message.obj);
                    break;
                case 10:
                    r0();
                    break;
                case 11:
                    W0(message.arg1);
                    break;
                case 12:
                    Z0(message.arg1 != 0);
                    break;
                case 13:
                    M0(message.arg1 != 0, (AtomicBoolean) message.obj);
                    break;
                case 14:
                    H0((y2) message.obj);
                    break;
                case 15:
                    J0((y2) message.obj);
                    break;
                case 16:
                    L((t2) message.obj, false);
                    break;
                case 17:
                    N0((b) message.obj);
                    break;
                case 18:
                    k((b) message.obj, message.arg1);
                    break;
                case 19:
                    f0((c) message.obj);
                    break;
                case 20:
                    o0(message.arg1, message.arg2, (u1.r0) message.obj);
                    break;
                case 21:
                    a1((u1.r0) message.obj);
                    break;
                case 22:
                    e0();
                    break;
                case 23:
                    Q0(message.arg1 != 0);
                    break;
                case 24:
                    P0(message.arg1 == 1);
                    break;
                case 25:
                    l();
                    break;
                default:
                    return false;
            }
        } catch (j.a e8) {
            i8 = e8.f4520g;
            iOException = e8;
            G(iOException, i8);
        } catch (u1.b e9) {
            i8 = 1002;
            iOException = e9;
            G(iOException, i8);
        } catch (IOException e10) {
            i8 = 2000;
            iOException = e10;
            G(iOException, i8);
        } catch (RuntimeException e11) {
            e = r.j(e11, ((e11 instanceof IllegalStateException) || (e11 instanceof IllegalArgumentException)) ? 1004 : 1000);
            p2.r.d("ExoPlayerImplInternal", "Playback error", e);
            j1(true, false);
            this.D = this.D.f(e);
        } catch (o2.m e12) {
            i8 = e12.f15225g;
            iOException = e12;
            G(iOException, i8);
        } catch (m2 e13) {
            int i9 = e13.f17422h;
            if (i9 == 1) {
                i = e13.f17421g ? 3001 : 3003;
            } else if (i9 == 4) {
                i = e13.f17421g ? 3002 : 3004;
            }
            G(e13, i);
        } catch (r e14) {
            e = e14;
            if (e.f17519j == 1 && (f2VarQ = this.f17460y.q()) != null) {
                e = e.f(f2VarQ.f17269f.f17281a);
            }
            if (e.f17525p && this.U == null) {
                p2.r.j("ExoPlayerImplInternal", "Recoverable renderer error", e);
                this.U = e;
                p2.n nVar = this.f17449n;
                nVar.b(nVar.j(25, e));
            } else {
                r rVar = this.U;
                if (rVar != null) {
                    e = rVar;
                }
                p2.r.d("ExoPlayerImplInternal", "Playback error", e);
                j1(true, false);
                this.D = this.D.f(e);
            }
        }
        X();
        return true;
    }

    public void i1() {
        this.f17449n.d(6).a();
    }

    @Override // u1.u.a
    public void j(u1.u uVar) {
        this.f17449n.j(8, uVar).a();
    }

    @Override // u1.q0.a
    /* renamed from: j0, reason: merged with bridge method [inline-methods] */
    public void h(u1.u uVar) {
        this.f17449n.j(9, uVar).a();
    }

    public void k0() {
        this.f17449n.d(0).a();
    }

    public synchronized boolean m0() {
        if (!this.F && this.f17450o.isAlive()) {
            this.f17449n.f(7);
            r1(new s2.o() { // from class: v0.m1
                @Override // s2.o
                public final Object get() {
                    return this.f17420g.U();
                }
            }, this.B);
            return this.F;
        }
        return true;
    }

    @Override // v0.m.a
    public void o(t2 t2Var) {
        this.f17449n.j(16, t2Var).a();
    }

    public void p0(int i8, int i9, u1.r0 r0Var) {
        this.f17449n.g(20, i8, i9, r0Var).a();
    }

    public void v(long j8) {
        this.V = j8;
    }
}
