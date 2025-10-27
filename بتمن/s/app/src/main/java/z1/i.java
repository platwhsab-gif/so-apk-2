package z1;

import a2.g;
import android.net.Uri;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import o2.p;
import p2.a0;
import p2.i0;
import p2.k0;
import v0.r1;
import w0.u1;
import z1.f;

/* loaded from: classes.dex */
final class i extends w1.n {
    private static final AtomicInteger M = new AtomicInteger();
    private final boolean A;
    private final boolean B;
    private final u1 C;
    private j D;
    private p E;
    private int F;
    private boolean G;
    private volatile boolean H;
    private boolean I;
    private com.google.common.collect.q<Integer> J;
    private boolean K;
    private boolean L;

    /* renamed from: k, reason: collision with root package name */
    public final int f19264k;

    /* renamed from: l, reason: collision with root package name */
    public final int f19265l;

    /* renamed from: m, reason: collision with root package name */
    public final Uri f19266m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f19267n;

    /* renamed from: o, reason: collision with root package name */
    public final int f19268o;

    /* renamed from: p, reason: collision with root package name */
    private final o2.l f19269p;

    /* renamed from: q, reason: collision with root package name */
    private final o2.p f19270q;

    /* renamed from: r, reason: collision with root package name */
    private final j f19271r;

    /* renamed from: s, reason: collision with root package name */
    private final boolean f19272s;

    /* renamed from: t, reason: collision with root package name */
    private final boolean f19273t;

    /* renamed from: u, reason: collision with root package name */
    private final i0 f19274u;

    /* renamed from: v, reason: collision with root package name */
    private final h f19275v;

    /* renamed from: w, reason: collision with root package name */
    private final List<r1> f19276w;

    /* renamed from: x, reason: collision with root package name */
    private final DrmInitData f19277x;

    /* renamed from: y, reason: collision with root package name */
    private final r1.b f19278y;

    /* renamed from: z, reason: collision with root package name */
    private final a0 f19279z;

    private i(h hVar, o2.l lVar, o2.p pVar, r1 r1Var, boolean z8, o2.l lVar2, o2.p pVar2, boolean z9, Uri uri, List<r1> list, int i8, Object obj, long j8, long j9, long j10, int i9, boolean z10, int i10, boolean z11, boolean z12, i0 i0Var, DrmInitData drmInitData, j jVar, r1.b bVar, a0 a0Var, boolean z13, u1 u1Var) {
        super(lVar, pVar, r1Var, i8, obj, j8, j9, j10);
        this.A = z8;
        this.f19268o = i9;
        this.L = z10;
        this.f19265l = i10;
        this.f19270q = pVar2;
        this.f19269p = lVar2;
        this.G = pVar2 != null;
        this.B = z9;
        this.f19266m = uri;
        this.f19272s = z12;
        this.f19274u = i0Var;
        this.f19273t = z11;
        this.f19275v = hVar;
        this.f19276w = list;
        this.f19277x = drmInitData;
        this.f19271r = jVar;
        this.f19278y = bVar;
        this.f19279z = a0Var;
        this.f19267n = z13;
        this.C = u1Var;
        this.J = com.google.common.collect.q.r();
        this.f19264k = M.getAndIncrement();
    }

    private static o2.l i(o2.l lVar, byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return lVar;
        }
        p2.a.e(bArr2);
        return new a(lVar, bArr, bArr2);
    }

    public static i j(h hVar, o2.l lVar, r1 r1Var, long j8, a2.g gVar, f.e eVar, Uri uri, List<r1> list, int i8, Object obj, boolean z8, r rVar, i iVar, byte[] bArr, byte[] bArr2, boolean z9, u1 u1Var) {
        boolean z10;
        o2.l lVarI;
        o2.p pVar;
        boolean z11;
        r1.b bVar;
        a0 a0Var;
        j jVar;
        g.e eVar2 = eVar.f19259a;
        o2.p pVarA = new p.b().i(k0.e(gVar.f308a, eVar2.f271g)).h(eVar2.f279o).g(eVar2.f280p).b(eVar.f19262d ? 8 : 0).a();
        boolean z12 = bArr != null;
        o2.l lVarI2 = i(lVar, bArr, z12 ? l((String) p2.a.e(eVar2.f278n)) : null);
        g.d dVar = eVar2.f272h;
        if (dVar != null) {
            boolean z13 = bArr2 != null;
            byte[] bArrL = z13 ? l((String) p2.a.e(dVar.f278n)) : null;
            z10 = z12;
            pVar = new o2.p(k0.e(gVar.f308a, dVar.f271g), dVar.f279o, dVar.f280p);
            lVarI = i(lVar, bArr2, bArrL);
            z11 = z13;
        } else {
            z10 = z12;
            lVarI = null;
            pVar = null;
            z11 = false;
        }
        long j9 = j8 + eVar2.f275k;
        long j10 = j9 + eVar2.f273i;
        int i9 = gVar.f251j + eVar2.f274j;
        if (iVar != null) {
            o2.p pVar2 = iVar.f19270q;
            boolean z14 = pVar == pVar2 || (pVar != null && pVar2 != null && pVar.f15246a.equals(pVar2.f15246a) && pVar.f15252g == iVar.f19270q.f15252g);
            boolean z15 = uri.equals(iVar.f19266m) && iVar.I;
            bVar = iVar.f19278y;
            a0Var = iVar.f19279z;
            jVar = (z14 && z15 && !iVar.K && iVar.f19265l == i9) ? iVar.D : null;
        } else {
            bVar = new r1.b();
            a0Var = new a0(10);
            jVar = null;
        }
        return new i(hVar, lVarI2, pVarA, r1Var, z10, lVarI, pVar, z11, uri, list, i8, obj, j9, j10, eVar.f19260b, eVar.f19261c, !eVar.f19262d, i9, eVar2.f281q, z8, rVar.a(i9), eVar2.f276l, jVar, bVar, a0Var, z9, u1Var);
    }

    private void k(o2.l lVar, o2.p pVar, boolean z8, boolean z9) throws IOException {
        o2.p pVarE;
        long position;
        long j8;
        if (z8) {
            z = this.F != 0;
            pVarE = pVar;
        } else {
            pVarE = pVar.e(this.F);
        }
        try {
            a1.f fVarU = u(lVar, pVarE, z9);
            if (z) {
                fVarU.l(this.F);
            }
            while (!this.H && this.D.b(fVarU)) {
                try {
                    try {
                    } catch (EOFException e8) {
                        if ((this.f18259d.f17531k & 16384) == 0) {
                            throw e8;
                        }
                        this.D.a();
                        position = fVarU.getPosition();
                        j8 = pVar.f15252g;
                    }
                } catch (Throwable th) {
                    this.F = (int) (fVarU.getPosition() - pVar.f15252g);
                    throw th;
                }
            }
            position = fVarU.getPosition();
            j8 = pVar.f15252g;
            this.F = (int) (position - j8);
        } finally {
            o2.o.a(lVar);
        }
    }

    private static byte[] l(String str) {
        if (s2.b.e(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    private static boolean p(f.e eVar, a2.g gVar) {
        g.e eVar2 = eVar.f19259a;
        return eVar2 instanceof g.b ? ((g.b) eVar2).f264r || (eVar.f19261c == 0 && gVar.f310c) : gVar.f310c;
    }

    private void r() throws IOException {
        k(this.f18264i, this.f18257b, this.A, true);
    }

    private void s() throws IOException {
        if (this.G) {
            p2.a.e(this.f19269p);
            p2.a.e(this.f19270q);
            k(this.f19269p, this.f19270q, this.B, false);
            this.F = 0;
            this.G = false;
        }
    }

    private long t(a1.m mVar) throws IOException {
        mVar.k();
        try {
            this.f19279z.K(10);
            mVar.n(this.f19279z.d(), 0, 10);
        } catch (EOFException unused) {
        }
        if (this.f19279z.F() != 4801587) {
            return -9223372036854775807L;
        }
        this.f19279z.P(3);
        int iB = this.f19279z.B();
        int i8 = iB + 10;
        if (i8 > this.f19279z.b()) {
            byte[] bArrD = this.f19279z.d();
            this.f19279z.K(i8);
            System.arraycopy(bArrD, 0, this.f19279z.d(), 0, 10);
        }
        mVar.n(this.f19279z.d(), 10, iB);
        Metadata metadataE = this.f19278y.e(this.f19279z.d(), iB);
        if (metadataE == null) {
            return -9223372036854775807L;
        }
        int iD = metadataE.d();
        for (int i9 = 0; i9 < iD; i9++) {
            Metadata.Entry entryC = metadataE.c(i9);
            if (entryC instanceof PrivFrame) {
                PrivFrame privFrame = (PrivFrame) entryC;
                if ("com.apple.streaming.transportStreamTimestamp".equals(privFrame.f4612h)) {
                    System.arraycopy(privFrame.f4613i, 0, this.f19279z.d(), 0, 8);
                    this.f19279z.O(0);
                    this.f19279z.N(8);
                    return this.f19279z.v() & 8589934591L;
                }
            }
        }
        return -9223372036854775807L;
    }

    private a1.f u(o2.l lVar, o2.p pVar, boolean z8) throws IOException {
        p pVar2;
        long jB;
        long j8 = lVar.j(pVar);
        if (z8) {
            try {
                this.f19274u.h(this.f19272s, this.f18262g);
            } catch (InterruptedException unused) {
                throw new InterruptedIOException();
            }
        }
        a1.f fVar = new a1.f(lVar, pVar.f15252g, j8);
        if (this.D == null) {
            long jT = t(fVar);
            fVar.k();
            j jVar = this.f19271r;
            j jVarF = jVar != null ? jVar.f() : this.f19275v.a(pVar.f15246a, this.f18259d, this.f19276w, this.f19274u, lVar.i(), fVar, this.C);
            this.D = jVarF;
            if (jVarF.c()) {
                pVar2 = this.E;
                jB = jT != -9223372036854775807L ? this.f19274u.b(jT) : this.f18262g;
            } else {
                pVar2 = this.E;
                jB = 0;
            }
            pVar2.n0(jB);
            this.E.Z();
            this.D.d(this.E);
        }
        this.E.k0(this.f19277x);
        return fVar;
    }

    public static boolean w(i iVar, Uri uri, a2.g gVar, f.e eVar, long j8) {
        if (iVar == null) {
            return false;
        }
        if (uri.equals(iVar.f19266m) && iVar.I) {
            return false;
        }
        return !p(eVar, gVar) || j8 + eVar.f19259a.f275k < iVar.f18263h;
    }

    @Override // o2.i0.e
    public void a() throws IOException {
        j jVar;
        p2.a.e(this.E);
        if (this.D == null && (jVar = this.f19271r) != null && jVar.e()) {
            this.D = this.f19271r;
            this.G = false;
        }
        s();
        if (this.H) {
            return;
        }
        if (!this.f19273t) {
            r();
        }
        this.I = !this.H;
    }

    @Override // o2.i0.e
    public void c() {
        this.H = true;
    }

    @Override // w1.n
    public boolean h() {
        return this.I;
    }

    public int m(int i8) {
        p2.a.f(!this.f19267n);
        if (i8 >= this.J.size()) {
            return 0;
        }
        return this.J.get(i8).intValue();
    }

    public void n(p pVar, com.google.common.collect.q<Integer> qVar) {
        this.E = pVar;
        this.J = qVar;
    }

    public void o() {
        this.K = true;
    }

    public boolean q() {
        return this.L;
    }

    public void v() {
        this.L = true;
    }
}
