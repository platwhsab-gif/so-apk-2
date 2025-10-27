package u1;

import a1.e0;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.j;
import com.google.android.exoplayer2.drm.k;
import com.google.android.exoplayer2.drm.l;
import java.io.IOException;
import u1.o0;
import v0.r1;
import v0.s1;

/* loaded from: classes.dex */
public class o0 implements a1.e0 {
    private r1 A;
    private r1 B;
    private int C;
    private boolean D;
    private boolean E;
    private long F;
    private boolean G;

    /* renamed from: a, reason: collision with root package name */
    private final m0 f16906a;

    /* renamed from: d, reason: collision with root package name */
    private final com.google.android.exoplayer2.drm.l f16909d;

    /* renamed from: e, reason: collision with root package name */
    private final k.a f16910e;

    /* renamed from: f, reason: collision with root package name */
    private d f16911f;

    /* renamed from: g, reason: collision with root package name */
    private r1 f16912g;

    /* renamed from: h, reason: collision with root package name */
    private com.google.android.exoplayer2.drm.j f16913h;

    /* renamed from: p, reason: collision with root package name */
    private int f16921p;

    /* renamed from: q, reason: collision with root package name */
    private int f16922q;

    /* renamed from: r, reason: collision with root package name */
    private int f16923r;

    /* renamed from: s, reason: collision with root package name */
    private int f16924s;

    /* renamed from: w, reason: collision with root package name */
    private boolean f16928w;

    /* renamed from: z, reason: collision with root package name */
    private boolean f16931z;

    /* renamed from: b, reason: collision with root package name */
    private final b f16907b = new b();

    /* renamed from: i, reason: collision with root package name */
    private int f16914i = 1000;

    /* renamed from: j, reason: collision with root package name */
    private int[] f16915j = new int[1000];

    /* renamed from: k, reason: collision with root package name */
    private long[] f16916k = new long[1000];

    /* renamed from: n, reason: collision with root package name */
    private long[] f16919n = new long[1000];

    /* renamed from: m, reason: collision with root package name */
    private int[] f16918m = new int[1000];

    /* renamed from: l, reason: collision with root package name */
    private int[] f16917l = new int[1000];

    /* renamed from: o, reason: collision with root package name */
    private e0.a[] f16920o = new e0.a[1000];

    /* renamed from: c, reason: collision with root package name */
    private final u0<c> f16908c = new u0<>(new p2.h() { // from class: u1.n0
        @Override // p2.h
        public final void accept(Object obj) {
            o0.L((o0.c) obj);
        }
    });

    /* renamed from: t, reason: collision with root package name */
    private long f16925t = Long.MIN_VALUE;

    /* renamed from: u, reason: collision with root package name */
    private long f16926u = Long.MIN_VALUE;

    /* renamed from: v, reason: collision with root package name */
    private long f16927v = Long.MIN_VALUE;

    /* renamed from: y, reason: collision with root package name */
    private boolean f16930y = true;

    /* renamed from: x, reason: collision with root package name */
    private boolean f16929x = true;

    static final class b {

        /* renamed from: a, reason: collision with root package name */
        public int f16932a;

        /* renamed from: b, reason: collision with root package name */
        public long f16933b;

        /* renamed from: c, reason: collision with root package name */
        public e0.a f16934c;

        b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class c {

        /* renamed from: a, reason: collision with root package name */
        public final r1 f16935a;

        /* renamed from: b, reason: collision with root package name */
        public final l.b f16936b;

        private c(r1 r1Var, l.b bVar) {
            this.f16935a = r1Var;
            this.f16936b = bVar;
        }
    }

    public interface d {
        void b(r1 r1Var);
    }

    protected o0(o2.b bVar, com.google.android.exoplayer2.drm.l lVar, k.a aVar) {
        this.f16909d = lVar;
        this.f16910e = aVar;
        this.f16906a = new m0(bVar);
    }

    private long B(int i8) {
        long jMax = Long.MIN_VALUE;
        if (i8 == 0) {
            return Long.MIN_VALUE;
        }
        int iD = D(i8 - 1);
        for (int i9 = 0; i9 < i8; i9++) {
            jMax = Math.max(jMax, this.f16919n[iD]);
            if ((this.f16918m[iD] & 1) != 0) {
                break;
            }
            iD--;
            if (iD == -1) {
                iD = this.f16914i - 1;
            }
        }
        return jMax;
    }

    private int D(int i8) {
        int i9 = this.f16923r + i8;
        int i10 = this.f16914i;
        return i9 < i10 ? i9 : i9 - i10;
    }

    private boolean H() {
        return this.f16924s != this.f16921p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void L(c cVar) {
        cVar.f16936b.a();
    }

    private boolean M(int i8) {
        com.google.android.exoplayer2.drm.j jVar = this.f16913h;
        return jVar == null || jVar.getState() == 4 || ((this.f16918m[i8] & 1073741824) == 0 && this.f16913h.d());
    }

    private void O(r1 r1Var, s1 s1Var) {
        r1 r1Var2 = this.f16912g;
        boolean z8 = r1Var2 == null;
        DrmInitData drmInitData = z8 ? null : r1Var2.f17541u;
        this.f16912g = r1Var;
        DrmInitData drmInitData2 = r1Var.f17541u;
        com.google.android.exoplayer2.drm.l lVar = this.f16909d;
        s1Var.f17629b = lVar != null ? r1Var.c(lVar.d(r1Var)) : r1Var;
        s1Var.f17628a = this.f16913h;
        if (this.f16909d == null) {
            return;
        }
        if (z8 || !p2.m0.c(drmInitData, drmInitData2)) {
            com.google.android.exoplayer2.drm.j jVar = this.f16913h;
            com.google.android.exoplayer2.drm.j jVarC = this.f16909d.c(this.f16910e, r1Var);
            this.f16913h = jVarC;
            s1Var.f17628a = jVarC;
            if (jVar != null) {
                jVar.b(this.f16910e);
            }
        }
    }

    private synchronized int P(s1 s1Var, y0.g gVar, boolean z8, boolean z9, b bVar) {
        gVar.f18989j = false;
        if (!H()) {
            if (!z9 && !this.f16928w) {
                r1 r1Var = this.B;
                if (r1Var == null || (!z8 && r1Var == this.f16912g)) {
                    return -3;
                }
                O((r1) p2.a.e(r1Var), s1Var);
                return -5;
            }
            gVar.t(4);
            return -4;
        }
        r1 r1Var2 = this.f16908c.e(C()).f16935a;
        if (!z8 && r1Var2 == this.f16912g) {
            int iD = D(this.f16924s);
            if (!M(iD)) {
                gVar.f18989j = true;
                return -3;
            }
            gVar.t(this.f16918m[iD]);
            long j8 = this.f16919n[iD];
            gVar.f18990k = j8;
            if (j8 < this.f16925t) {
                gVar.j(Integer.MIN_VALUE);
            }
            bVar.f16932a = this.f16917l[iD];
            bVar.f16933b = this.f16916k[iD];
            bVar.f16934c = this.f16920o[iD];
            return -4;
        }
        O(r1Var2, s1Var);
        return -5;
    }

    private void U() {
        com.google.android.exoplayer2.drm.j jVar = this.f16913h;
        if (jVar != null) {
            jVar.b(this.f16910e);
            this.f16913h = null;
            this.f16912g = null;
        }
    }

    private synchronized void X() {
        this.f16924s = 0;
        this.f16906a.o();
    }

    private synchronized boolean c0(r1 r1Var) {
        this.f16930y = false;
        if (p2.m0.c(r1Var, this.B)) {
            return false;
        }
        if (!this.f16908c.g() && this.f16908c.f().f16935a.equals(r1Var)) {
            r1Var = this.f16908c.f().f16935a;
        }
        this.B = r1Var;
        r1 r1Var2 = this.B;
        this.D = p2.v.a(r1Var2.f17538r, r1Var2.f17535o);
        this.E = false;
        return true;
    }

    private synchronized boolean h(long j8) {
        if (this.f16921p == 0) {
            return j8 > this.f16926u;
        }
        if (A() >= j8) {
            return false;
        }
        t(this.f16922q + j(j8));
        return true;
    }

    private synchronized void i(long j8, int i8, long j9, int i9, e0.a aVar) {
        int i10 = this.f16921p;
        if (i10 > 0) {
            int iD = D(i10 - 1);
            p2.a.a(this.f16916k[iD] + ((long) this.f16917l[iD]) <= j9);
        }
        this.f16928w = (536870912 & i8) != 0;
        this.f16927v = Math.max(this.f16927v, j8);
        int iD2 = D(this.f16921p);
        this.f16919n[iD2] = j8;
        this.f16916k[iD2] = j9;
        this.f16917l[iD2] = i9;
        this.f16918m[iD2] = i8;
        this.f16920o[iD2] = aVar;
        this.f16915j[iD2] = this.C;
        if (this.f16908c.g() || !this.f16908c.f().f16935a.equals(this.B)) {
            com.google.android.exoplayer2.drm.l lVar = this.f16909d;
            this.f16908c.a(G(), new c((r1) p2.a.e(this.B), lVar != null ? lVar.b(this.f16910e, this.B) : l.b.f4528a));
        }
        int i11 = this.f16921p + 1;
        this.f16921p = i11;
        int i12 = this.f16914i;
        if (i11 == i12) {
            int i13 = i12 + 1000;
            int[] iArr = new int[i13];
            long[] jArr = new long[i13];
            long[] jArr2 = new long[i13];
            int[] iArr2 = new int[i13];
            int[] iArr3 = new int[i13];
            e0.a[] aVarArr = new e0.a[i13];
            int i14 = this.f16923r;
            int i15 = i12 - i14;
            System.arraycopy(this.f16916k, i14, jArr, 0, i15);
            System.arraycopy(this.f16919n, this.f16923r, jArr2, 0, i15);
            System.arraycopy(this.f16918m, this.f16923r, iArr2, 0, i15);
            System.arraycopy(this.f16917l, this.f16923r, iArr3, 0, i15);
            System.arraycopy(this.f16920o, this.f16923r, aVarArr, 0, i15);
            System.arraycopy(this.f16915j, this.f16923r, iArr, 0, i15);
            int i16 = this.f16923r;
            System.arraycopy(this.f16916k, 0, jArr, i15, i16);
            System.arraycopy(this.f16919n, 0, jArr2, i15, i16);
            System.arraycopy(this.f16918m, 0, iArr2, i15, i16);
            System.arraycopy(this.f16917l, 0, iArr3, i15, i16);
            System.arraycopy(this.f16920o, 0, aVarArr, i15, i16);
            System.arraycopy(this.f16915j, 0, iArr, i15, i16);
            this.f16916k = jArr;
            this.f16919n = jArr2;
            this.f16918m = iArr2;
            this.f16917l = iArr3;
            this.f16920o = aVarArr;
            this.f16915j = iArr;
            this.f16923r = 0;
            this.f16914i = i13;
        }
    }

    private int j(long j8) {
        int i8 = this.f16921p;
        int iD = D(i8 - 1);
        while (i8 > this.f16924s && this.f16919n[iD] >= j8) {
            i8--;
            iD--;
            if (iD == -1) {
                iD = this.f16914i - 1;
            }
        }
        return i8;
    }

    public static o0 k(o2.b bVar, com.google.android.exoplayer2.drm.l lVar, k.a aVar) {
        return new o0(bVar, (com.google.android.exoplayer2.drm.l) p2.a.e(lVar), (k.a) p2.a.e(aVar));
    }

    public static o0 l(o2.b bVar) {
        return new o0(bVar, null, null);
    }

    private synchronized long m(long j8, boolean z8, boolean z9) {
        int i8;
        int i9 = this.f16921p;
        if (i9 != 0) {
            long[] jArr = this.f16919n;
            int i10 = this.f16923r;
            if (j8 >= jArr[i10]) {
                if (z9 && (i8 = this.f16924s) != i9) {
                    i9 = i8 + 1;
                }
                int iV = v(i10, i9, j8, z8);
                if (iV == -1) {
                    return -1L;
                }
                return p(iV);
            }
        }
        return -1L;
    }

    private synchronized long n() {
        int i8 = this.f16921p;
        if (i8 == 0) {
            return -1L;
        }
        return p(i8);
    }

    private long p(int i8) {
        this.f16926u = Math.max(this.f16926u, B(i8));
        this.f16921p -= i8;
        int i9 = this.f16922q + i8;
        this.f16922q = i9;
        int i10 = this.f16923r + i8;
        this.f16923r = i10;
        int i11 = this.f16914i;
        if (i10 >= i11) {
            this.f16923r = i10 - i11;
        }
        int i12 = this.f16924s - i8;
        this.f16924s = i12;
        if (i12 < 0) {
            this.f16924s = 0;
        }
        this.f16908c.d(i9);
        if (this.f16921p != 0) {
            return this.f16916k[this.f16923r];
        }
        int i13 = this.f16923r;
        if (i13 == 0) {
            i13 = this.f16914i;
        }
        return this.f16916k[i13 - 1] + this.f16917l[r6];
    }

    private long t(int i8) {
        int iG = G() - i8;
        boolean z8 = false;
        p2.a.a(iG >= 0 && iG <= this.f16921p - this.f16924s);
        int i9 = this.f16921p - iG;
        this.f16921p = i9;
        this.f16927v = Math.max(this.f16926u, B(i9));
        if (iG == 0 && this.f16928w) {
            z8 = true;
        }
        this.f16928w = z8;
        this.f16908c.c(i8);
        int i10 = this.f16921p;
        if (i10 == 0) {
            return 0L;
        }
        return this.f16916k[D(i10 - 1)] + this.f16917l[r9];
    }

    private int v(int i8, int i9, long j8, boolean z8) {
        int i10 = -1;
        for (int i11 = 0; i11 < i9; i11++) {
            long[] jArr = this.f16919n;
            if (jArr[i8] > j8) {
                return i10;
            }
            if (!z8 || (this.f16918m[i8] & 1) != 0) {
                if (jArr[i8] == j8) {
                    return i11;
                }
                i10 = i11;
            }
            i8++;
            if (i8 == this.f16914i) {
                i8 = 0;
            }
        }
        return i10;
    }

    public final synchronized long A() {
        return Math.max(this.f16926u, B(this.f16924s));
    }

    public final int C() {
        return this.f16922q + this.f16924s;
    }

    public final synchronized int E(long j8, boolean z8) {
        int iD = D(this.f16924s);
        if (H() && j8 >= this.f16919n[iD]) {
            if (j8 > this.f16927v && z8) {
                return this.f16921p - this.f16924s;
            }
            int iV = v(iD, this.f16921p - this.f16924s, j8, true);
            if (iV == -1) {
                return 0;
            }
            return iV;
        }
        return 0;
    }

    public final synchronized r1 F() {
        return this.f16930y ? null : this.B;
    }

    public final int G() {
        return this.f16922q + this.f16921p;
    }

    protected final void I() {
        this.f16931z = true;
    }

    public final synchronized boolean J() {
        return this.f16928w;
    }

    public synchronized boolean K(boolean z8) {
        r1 r1Var;
        boolean z9 = true;
        if (H()) {
            if (this.f16908c.e(C()).f16935a != this.f16912g) {
                return true;
            }
            return M(D(this.f16924s));
        }
        if (!z8 && !this.f16928w && ((r1Var = this.B) == null || r1Var == this.f16912g)) {
            z9 = false;
        }
        return z9;
    }

    public void N() throws IOException {
        com.google.android.exoplayer2.drm.j jVar = this.f16913h;
        if (jVar != null && jVar.getState() == 1) {
            throw ((j.a) p2.a.e(this.f16913h.g()));
        }
    }

    public final synchronized int Q() {
        return H() ? this.f16915j[D(this.f16924s)] : this.C;
    }

    public void R() {
        r();
        U();
    }

    public int S(s1 s1Var, y0.g gVar, int i8, boolean z8) {
        int iP = P(s1Var, gVar, (i8 & 2) != 0, z8, this.f16907b);
        if (iP == -4 && !gVar.q()) {
            boolean z9 = (i8 & 1) != 0;
            if ((i8 & 4) == 0) {
                m0 m0Var = this.f16906a;
                b bVar = this.f16907b;
                if (z9) {
                    m0Var.f(gVar, bVar);
                } else {
                    m0Var.m(gVar, bVar);
                }
            }
            if (!z9) {
                this.f16924s++;
            }
        }
        return iP;
    }

    public void T() {
        W(true);
        U();
    }

    public final void V() {
        W(false);
    }

    public void W(boolean z8) {
        this.f16906a.n();
        this.f16921p = 0;
        this.f16922q = 0;
        this.f16923r = 0;
        this.f16924s = 0;
        this.f16929x = true;
        this.f16925t = Long.MIN_VALUE;
        this.f16926u = Long.MIN_VALUE;
        this.f16927v = Long.MIN_VALUE;
        this.f16928w = false;
        this.f16908c.b();
        if (z8) {
            this.A = null;
            this.B = null;
            this.f16930y = true;
        }
    }

    public final synchronized boolean Y(int i8) {
        boolean z8;
        X();
        int i9 = this.f16922q;
        if (i8 < i9 || i8 > this.f16921p + i9) {
            z8 = false;
        } else {
            this.f16925t = Long.MIN_VALUE;
            this.f16924s = i8 - i9;
            z8 = true;
        }
        return z8;
    }

    public final synchronized boolean Z(long j8, boolean z8) {
        X();
        int iD = D(this.f16924s);
        if (H() && j8 >= this.f16919n[iD] && (j8 <= this.f16927v || z8)) {
            int iV = v(iD, this.f16921p - this.f16924s, j8, true);
            if (iV == -1) {
                return false;
            }
            this.f16925t = j8;
            this.f16924s += iV;
            return true;
        }
        return false;
    }

    @Override // a1.e0
    public final void a(p2.a0 a0Var, int i8, int i9) {
        this.f16906a.q(a0Var, i8);
    }

    public final void a0(long j8) {
        if (this.F != j8) {
            this.F = j8;
            I();
        }
    }

    @Override // a1.e0
    public final void b(r1 r1Var) {
        r1 r1VarW = w(r1Var);
        this.f16931z = false;
        this.A = r1Var;
        boolean zC0 = c0(r1VarW);
        d dVar = this.f16911f;
        if (dVar == null || !zC0) {
            return;
        }
        dVar.b(r1VarW);
    }

    public final void b0(long j8) {
        this.f16925t = j8;
    }

    @Override // a1.e0
    public /* synthetic */ int c(o2.i iVar, int i8, boolean z8) {
        return a1.d0.a(this, iVar, i8, z8);
    }

    @Override // a1.e0
    public /* synthetic */ void d(p2.a0 a0Var, int i8) {
        a1.d0.b(this, a0Var, i8);
    }

    public final void d0(d dVar) {
        this.f16911f = dVar;
    }

    @Override // a1.e0
    public final int e(o2.i iVar, int i8, boolean z8, int i9) throws IOException {
        return this.f16906a.p(iVar, i8, z8);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized void e0(int r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            if (r3 < 0) goto Le
            int r0 = r2.f16924s     // Catch: java.lang.Throwable -> Lc
            int r0 = r0 + r3
            int r1 = r2.f16921p     // Catch: java.lang.Throwable -> Lc
            if (r0 > r1) goto Le
            r0 = 1
            goto Lf
        Lc:
            r3 = move-exception
            goto L19
        Le:
            r0 = 0
        Lf:
            p2.a.a(r0)     // Catch: java.lang.Throwable -> Lc
            int r0 = r2.f16924s     // Catch: java.lang.Throwable -> Lc
            int r0 = r0 + r3
            r2.f16924s = r0     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r2)
            return
        L19:
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: u1.o0.e0(int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0054  */
    @Override // a1.e0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f(long r12, int r14, int r15, int r16, a1.e0.a r17) {
        /*
            r11 = this;
            r8 = r11
            boolean r0 = r8.f16931z
            if (r0 == 0) goto L10
            v0.r1 r0 = r8.A
            java.lang.Object r0 = p2.a.h(r0)
            v0.r1 r0 = (v0.r1) r0
            r11.b(r0)
        L10:
            r0 = r14 & 1
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L18
            r3 = 1
            goto L19
        L18:
            r3 = 0
        L19:
            boolean r4 = r8.f16929x
            if (r4 == 0) goto L22
            if (r3 != 0) goto L20
            return
        L20:
            r8.f16929x = r1
        L22:
            long r4 = r8.F
            long r4 = r4 + r12
            boolean r6 = r8.D
            if (r6 == 0) goto L54
            long r6 = r8.f16925t
            int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r9 >= 0) goto L30
            return
        L30:
            if (r0 != 0) goto L54
            boolean r0 = r8.E
            if (r0 != 0) goto L50
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r6 = "Overriding unexpected non-sync sample for format: "
            r0.append(r6)
            v0.r1 r6 = r8.B
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            java.lang.String r6 = "SampleQueue"
            p2.r.i(r6, r0)
            r8.E = r2
        L50:
            r0 = r14 | 1
            r6 = r0
            goto L55
        L54:
            r6 = r14
        L55:
            boolean r0 = r8.G
            if (r0 == 0) goto L66
            if (r3 == 0) goto L65
            boolean r0 = r11.h(r4)
            if (r0 != 0) goto L62
            goto L65
        L62:
            r8.G = r1
            goto L66
        L65:
            return
        L66:
            u1.m0 r0 = r8.f16906a
            long r0 = r0.e()
            r7 = r15
            long r2 = (long) r7
            long r0 = r0 - r2
            r2 = r16
            long r2 = (long) r2
            long r9 = r0 - r2
            r0 = r11
            r1 = r4
            r3 = r6
            r4 = r9
            r6 = r15
            r7 = r17
            r0.i(r1, r3, r4, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: u1.o0.f(long, int, int, int, a1.e0$a):void");
    }

    public final void f0(int i8) {
        this.C = i8;
    }

    public final void g0() {
        this.G = true;
    }

    public synchronized long o() {
        int i8 = this.f16924s;
        if (i8 == 0) {
            return -1L;
        }
        return p(i8);
    }

    public final void q(long j8, boolean z8, boolean z9) {
        this.f16906a.b(m(j8, z8, z9));
    }

    public final void r() {
        this.f16906a.b(n());
    }

    public final void s() {
        this.f16906a.b(o());
    }

    public final void u(int i8) {
        this.f16906a.c(t(i8));
    }

    protected r1 w(r1 r1Var) {
        return (this.F == 0 || r1Var.f17542v == Long.MAX_VALUE) ? r1Var : r1Var.b().i0(r1Var.f17542v + this.F).E();
    }

    public final int x() {
        return this.f16922q;
    }

    public final synchronized long y() {
        return this.f16921p == 0 ? Long.MIN_VALUE : this.f16919n[this.f16923r];
    }

    public final synchronized long z() {
        return this.f16927v;
    }
}
