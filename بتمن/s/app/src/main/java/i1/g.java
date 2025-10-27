package i1;

import a1.b0;
import a1.e0;
import a1.x;
import android.net.Uri;
import android.util.Pair;
import android.util.SparseArray;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import i1.a;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import p2.a0;
import p2.i0;
import p2.m0;
import p2.w;
import v0.m2;
import v0.r1;

/* loaded from: classes.dex */
public class g implements a1.l {
    public static final a1.r I = new a1.r() { // from class: i1.e
        @Override // a1.r
        public final a1.l[] a() {
            return g.m();
        }

        @Override // a1.r
        public /* synthetic */ a1.l[] b(Uri uri, Map map) {
            return a1.q.a(this, uri, map);
        }
    };
    private static final byte[] J = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    private static final r1 K = new r1.b().e0("application/x-emsg").E();
    private int A;
    private int B;
    private int C;
    private boolean D;
    private a1.n E;
    private e0[] F;
    private e0[] G;
    private boolean H;

    /* renamed from: a, reason: collision with root package name */
    private final int f12098a;

    /* renamed from: b, reason: collision with root package name */
    private final o f12099b;

    /* renamed from: c, reason: collision with root package name */
    private final List<r1> f12100c;

    /* renamed from: d, reason: collision with root package name */
    private final SparseArray<b> f12101d;

    /* renamed from: e, reason: collision with root package name */
    private final a0 f12102e;

    /* renamed from: f, reason: collision with root package name */
    private final a0 f12103f;

    /* renamed from: g, reason: collision with root package name */
    private final a0 f12104g;

    /* renamed from: h, reason: collision with root package name */
    private final byte[] f12105h;

    /* renamed from: i, reason: collision with root package name */
    private final a0 f12106i;

    /* renamed from: j, reason: collision with root package name */
    private final i0 f12107j;

    /* renamed from: k, reason: collision with root package name */
    private final p1.b f12108k;

    /* renamed from: l, reason: collision with root package name */
    private final a0 f12109l;

    /* renamed from: m, reason: collision with root package name */
    private final ArrayDeque<a.C0127a> f12110m;

    /* renamed from: n, reason: collision with root package name */
    private final ArrayDeque<a> f12111n;

    /* renamed from: o, reason: collision with root package name */
    private final e0 f12112o;

    /* renamed from: p, reason: collision with root package name */
    private int f12113p;

    /* renamed from: q, reason: collision with root package name */
    private int f12114q;

    /* renamed from: r, reason: collision with root package name */
    private long f12115r;

    /* renamed from: s, reason: collision with root package name */
    private int f12116s;

    /* renamed from: t, reason: collision with root package name */
    private a0 f12117t;

    /* renamed from: u, reason: collision with root package name */
    private long f12118u;

    /* renamed from: v, reason: collision with root package name */
    private int f12119v;

    /* renamed from: w, reason: collision with root package name */
    private long f12120w;

    /* renamed from: x, reason: collision with root package name */
    private long f12121x;

    /* renamed from: y, reason: collision with root package name */
    private long f12122y;

    /* renamed from: z, reason: collision with root package name */
    private b f12123z;

    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final long f12124a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f12125b;

        /* renamed from: c, reason: collision with root package name */
        public final int f12126c;

        public a(long j8, boolean z8, int i8) {
            this.f12124a = j8;
            this.f12125b = z8;
            this.f12126c = i8;
        }
    }

    private static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final e0 f12127a;

        /* renamed from: d, reason: collision with root package name */
        public r f12130d;

        /* renamed from: e, reason: collision with root package name */
        public c f12131e;

        /* renamed from: f, reason: collision with root package name */
        public int f12132f;

        /* renamed from: g, reason: collision with root package name */
        public int f12133g;

        /* renamed from: h, reason: collision with root package name */
        public int f12134h;

        /* renamed from: i, reason: collision with root package name */
        public int f12135i;

        /* renamed from: l, reason: collision with root package name */
        private boolean f12138l;

        /* renamed from: b, reason: collision with root package name */
        public final q f12128b = new q();

        /* renamed from: c, reason: collision with root package name */
        public final a0 f12129c = new a0();

        /* renamed from: j, reason: collision with root package name */
        private final a0 f12136j = new a0(1);

        /* renamed from: k, reason: collision with root package name */
        private final a0 f12137k = new a0();

        public b(e0 e0Var, r rVar, c cVar) {
            this.f12127a = e0Var;
            this.f12130d = rVar;
            this.f12131e = cVar;
            j(rVar, cVar);
        }

        public int c() {
            int i8 = !this.f12138l ? this.f12130d.f12224g[this.f12132f] : this.f12128b.f12210k[this.f12132f] ? 1 : 0;
            return g() != null ? i8 | 1073741824 : i8;
        }

        public long d() {
            return !this.f12138l ? this.f12130d.f12220c[this.f12132f] : this.f12128b.f12206g[this.f12134h];
        }

        public long e() {
            return !this.f12138l ? this.f12130d.f12223f[this.f12132f] : this.f12128b.c(this.f12132f);
        }

        public int f() {
            return !this.f12138l ? this.f12130d.f12221d[this.f12132f] : this.f12128b.f12208i[this.f12132f];
        }

        public p g() {
            if (!this.f12138l) {
                return null;
            }
            int i8 = ((c) m0.j(this.f12128b.f12200a)).f12086a;
            p pVarA = this.f12128b.f12213n;
            if (pVarA == null) {
                pVarA = this.f12130d.f12218a.a(i8);
            }
            if (pVarA == null || !pVarA.f12195a) {
                return null;
            }
            return pVarA;
        }

        public boolean h() {
            this.f12132f++;
            if (!this.f12138l) {
                return false;
            }
            int i8 = this.f12133g + 1;
            this.f12133g = i8;
            int[] iArr = this.f12128b.f12207h;
            int i9 = this.f12134h;
            if (i8 != iArr[i9]) {
                return true;
            }
            this.f12134h = i9 + 1;
            this.f12133g = 0;
            return false;
        }

        public int i(int i8, int i9) {
            a0 a0Var;
            p pVarG = g();
            if (pVarG == null) {
                return 0;
            }
            int length = pVarG.f12198d;
            if (length != 0) {
                a0Var = this.f12128b.f12214o;
            } else {
                byte[] bArr = (byte[]) m0.j(pVarG.f12199e);
                this.f12137k.M(bArr, bArr.length);
                a0 a0Var2 = this.f12137k;
                length = bArr.length;
                a0Var = a0Var2;
            }
            boolean zG = this.f12128b.g(this.f12132f);
            boolean z8 = zG || i9 != 0;
            this.f12136j.d()[0] = (byte) ((z8 ? 128 : 0) | length);
            this.f12136j.O(0);
            this.f12127a.a(this.f12136j, 1, 1);
            this.f12127a.a(a0Var, length, 1);
            if (!z8) {
                return length + 1;
            }
            if (!zG) {
                this.f12129c.K(8);
                byte[] bArrD = this.f12129c.d();
                bArrD[0] = 0;
                bArrD[1] = 1;
                bArrD[2] = (byte) ((i9 >> 8) & 255);
                bArrD[3] = (byte) (i9 & 255);
                bArrD[4] = (byte) ((i8 >> 24) & 255);
                bArrD[5] = (byte) ((i8 >> 16) & 255);
                bArrD[6] = (byte) ((i8 >> 8) & 255);
                bArrD[7] = (byte) (i8 & 255);
                this.f12127a.a(this.f12129c, 8, 1);
                return length + 1 + 8;
            }
            a0 a0Var3 = this.f12128b.f12214o;
            int I = a0Var3.I();
            a0Var3.P(-2);
            int i10 = (I * 6) + 2;
            if (i9 != 0) {
                this.f12129c.K(i10);
                byte[] bArrD2 = this.f12129c.d();
                a0Var3.j(bArrD2, 0, i10);
                int i11 = (((bArrD2[2] & 255) << 8) | (bArrD2[3] & 255)) + i9;
                bArrD2[2] = (byte) ((i11 >> 8) & 255);
                bArrD2[3] = (byte) (i11 & 255);
                a0Var3 = this.f12129c;
            }
            this.f12127a.a(a0Var3, i10, 1);
            return length + 1 + i10;
        }

        public void j(r rVar, c cVar) {
            this.f12130d = rVar;
            this.f12131e = cVar;
            this.f12127a.b(rVar.f12218a.f12189f);
            k();
        }

        public void k() {
            this.f12128b.f();
            this.f12132f = 0;
            this.f12134h = 0;
            this.f12133g = 0;
            this.f12135i = 0;
            this.f12138l = false;
        }

        public void l(long j8) {
            int i8 = this.f12132f;
            while (true) {
                q qVar = this.f12128b;
                if (i8 >= qVar.f12205f || qVar.c(i8) >= j8) {
                    return;
                }
                if (this.f12128b.f12210k[i8]) {
                    this.f12135i = i8;
                }
                i8++;
            }
        }

        public void m() {
            p pVarG = g();
            if (pVarG == null) {
                return;
            }
            a0 a0Var = this.f12128b.f12214o;
            int i8 = pVarG.f12198d;
            if (i8 != 0) {
                a0Var.P(i8);
            }
            if (this.f12128b.g(this.f12132f)) {
                a0Var.P(a0Var.I() * 6);
            }
        }

        public void n(DrmInitData drmInitData) {
            p pVarA = this.f12130d.f12218a.a(((c) m0.j(this.f12128b.f12200a)).f12086a);
            this.f12127a.b(this.f12130d.f12218a.f12189f.b().M(drmInitData.c(pVarA != null ? pVarA.f12196b : null)).E());
        }
    }

    public g() {
        this(0);
    }

    public g(int i8) {
        this(i8, null);
    }

    public g(int i8, i0 i0Var) {
        this(i8, i0Var, null, Collections.emptyList());
    }

    public g(int i8, i0 i0Var, o oVar) {
        this(i8, i0Var, oVar, Collections.emptyList());
    }

    public g(int i8, i0 i0Var, o oVar, List<r1> list) {
        this(i8, i0Var, oVar, list, null);
    }

    public g(int i8, i0 i0Var, o oVar, List<r1> list, e0 e0Var) {
        this.f12098a = i8;
        this.f12107j = i0Var;
        this.f12099b = oVar;
        this.f12100c = Collections.unmodifiableList(list);
        this.f12112o = e0Var;
        this.f12108k = new p1.b();
        this.f12109l = new a0(16);
        this.f12102e = new a0(w.f15900a);
        this.f12103f = new a0(5);
        this.f12104g = new a0();
        byte[] bArr = new byte[16];
        this.f12105h = bArr;
        this.f12106i = new a0(bArr);
        this.f12110m = new ArrayDeque<>();
        this.f12111n = new ArrayDeque<>();
        this.f12101d = new SparseArray<>();
        this.f12121x = -9223372036854775807L;
        this.f12120w = -9223372036854775807L;
        this.f12122y = -9223372036854775807L;
        this.E = a1.n.f182a;
        this.F = new e0[0];
        this.G = new e0[0];
    }

    private static void A(a0 a0Var, q qVar) throws m2 {
        z(a0Var, 0, qVar);
    }

    private static Pair<Long, a1.d> B(a0 a0Var, long j8) throws m2 {
        long jH;
        long jH2;
        a0Var.O(8);
        int iC = i1.a.c(a0Var.m());
        a0Var.P(4);
        long jE = a0Var.E();
        if (iC == 0) {
            jH = a0Var.E();
            jH2 = a0Var.E();
        } else {
            jH = a0Var.H();
            jH2 = a0Var.H();
        }
        long j9 = jH;
        long j10 = j8 + jH2;
        long jN0 = m0.N0(j9, 1000000L, jE);
        a0Var.P(2);
        int I2 = a0Var.I();
        int[] iArr = new int[I2];
        long[] jArr = new long[I2];
        long[] jArr2 = new long[I2];
        long[] jArr3 = new long[I2];
        long j11 = j9;
        long j12 = jN0;
        int i8 = 0;
        while (i8 < I2) {
            int iM = a0Var.m();
            if ((iM & Integer.MIN_VALUE) != 0) {
                throw m2.a("Unhandled indirect reference", null);
            }
            long jE2 = a0Var.E();
            iArr[i8] = iM & Integer.MAX_VALUE;
            jArr[i8] = j10;
            jArr3[i8] = j12;
            long j13 = j11 + jE2;
            long[] jArr4 = jArr2;
            long[] jArr5 = jArr3;
            int i9 = I2;
            long jN02 = m0.N0(j13, 1000000L, jE);
            jArr4[i8] = jN02 - jArr5[i8];
            a0Var.P(4);
            j10 += r1[i8];
            i8++;
            iArr = iArr;
            jArr3 = jArr5;
            jArr2 = jArr4;
            jArr = jArr;
            I2 = i9;
            j11 = j13;
            j12 = jN02;
        }
        return Pair.create(Long.valueOf(jN0), new a1.d(iArr, jArr, jArr2, jArr3));
    }

    private static long C(a0 a0Var) {
        a0Var.O(8);
        return i1.a.c(a0Var.m()) == 1 ? a0Var.H() : a0Var.E();
    }

    private static b D(a0 a0Var, SparseArray<b> sparseArray, boolean z8) {
        a0Var.O(8);
        int iB = i1.a.b(a0Var.m());
        b bVarValueAt = z8 ? sparseArray.valueAt(0) : sparseArray.get(a0Var.m());
        if (bVarValueAt == null) {
            return null;
        }
        if ((iB & 1) != 0) {
            long jH = a0Var.H();
            q qVar = bVarValueAt.f12128b;
            qVar.f12202c = jH;
            qVar.f12203d = jH;
        }
        c cVar = bVarValueAt.f12131e;
        bVarValueAt.f12128b.f12200a = new c((iB & 2) != 0 ? a0Var.m() - 1 : cVar.f12086a, (iB & 8) != 0 ? a0Var.m() : cVar.f12087b, (iB & 16) != 0 ? a0Var.m() : cVar.f12088c, (iB & 32) != 0 ? a0Var.m() : cVar.f12089d);
        return bVarValueAt;
    }

    private static void E(a.C0127a c0127a, SparseArray<b> sparseArray, boolean z8, int i8, byte[] bArr) throws m2 {
        b bVarD = D(((a.b) p2.a.e(c0127a.g(1952868452))).f12056b, sparseArray, z8);
        if (bVarD == null) {
            return;
        }
        q qVar = bVarD.f12128b;
        long j8 = qVar.f12216q;
        boolean z9 = qVar.f12217r;
        bVarD.k();
        bVarD.f12138l = true;
        a.b bVarG = c0127a.g(1952867444);
        if (bVarG == null || (i8 & 2) != 0) {
            qVar.f12216q = j8;
            qVar.f12217r = z9;
        } else {
            qVar.f12216q = C(bVarG.f12056b);
            qVar.f12217r = true;
        }
        H(c0127a, bVarD, i8);
        p pVarA = bVarD.f12130d.f12218a.a(((c) p2.a.e(qVar.f12200a)).f12086a);
        a.b bVarG2 = c0127a.g(1935763834);
        if (bVarG2 != null) {
            x((p) p2.a.e(pVarA), bVarG2.f12056b, qVar);
        }
        a.b bVarG3 = c0127a.g(1935763823);
        if (bVarG3 != null) {
            w(bVarG3.f12056b, qVar);
        }
        a.b bVarG4 = c0127a.g(1936027235);
        if (bVarG4 != null) {
            A(bVarG4.f12056b, qVar);
        }
        y(c0127a, pVarA != null ? pVarA.f12196b : null, qVar);
        int size = c0127a.f12054c.size();
        for (int i9 = 0; i9 < size; i9++) {
            a.b bVar = c0127a.f12054c.get(i9);
            if (bVar.f12052a == 1970628964) {
                I(bVar.f12056b, qVar, bArr);
            }
        }
    }

    private static Pair<Integer, c> F(a0 a0Var) {
        a0Var.O(12);
        return Pair.create(Integer.valueOf(a0Var.m()), new c(a0Var.m() - 1, a0Var.m(), a0Var.m(), a0Var.m()));
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int G(i1.g.b r34, int r35, int r36, p2.a0 r37, int r38) throws v0.m2 {
        /*
            Method dump skipped, instructions count: 322
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: i1.g.G(i1.g$b, int, int, p2.a0, int):int");
    }

    private static void H(a.C0127a c0127a, b bVar, int i8) throws m2 {
        List<a.b> list = c0127a.f12054c;
        int size = list.size();
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            a.b bVar2 = list.get(i11);
            if (bVar2.f12052a == 1953658222) {
                a0 a0Var = bVar2.f12056b;
                a0Var.O(12);
                int iG = a0Var.G();
                if (iG > 0) {
                    i10 += iG;
                    i9++;
                }
            }
        }
        bVar.f12134h = 0;
        bVar.f12133g = 0;
        bVar.f12132f = 0;
        bVar.f12128b.e(i9, i10);
        int i12 = 0;
        int iG2 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            a.b bVar3 = list.get(i13);
            if (bVar3.f12052a == 1953658222) {
                iG2 = G(bVar, i12, i8, bVar3.f12056b, iG2);
                i12++;
            }
        }
    }

    private static void I(a0 a0Var, q qVar, byte[] bArr) throws m2 {
        a0Var.O(8);
        a0Var.j(bArr, 0, 16);
        if (Arrays.equals(bArr, J)) {
            z(a0Var, 16, qVar);
        }
    }

    private void J(long j8) throws m2 {
        while (!this.f12110m.isEmpty() && this.f12110m.peek().f12053b == j8) {
            o(this.f12110m.pop());
        }
        g();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0152  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean K(a1.m r12) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 347
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: i1.g.K(a1.m):boolean");
    }

    private void L(a1.m mVar) throws IOException {
        int i8 = ((int) this.f12115r) - this.f12116s;
        a0 a0Var = this.f12117t;
        if (a0Var != null) {
            mVar.readFully(a0Var.d(), 8, i8);
            q(new a.b(this.f12114q, a0Var), mVar.getPosition());
        } else {
            mVar.l(i8);
        }
        J(mVar.getPosition());
    }

    private void M(a1.m mVar) throws IOException {
        int size = this.f12101d.size();
        long j8 = Long.MAX_VALUE;
        b bVarValueAt = null;
        for (int i8 = 0; i8 < size; i8++) {
            q qVar = this.f12101d.valueAt(i8).f12128b;
            if (qVar.f12215p) {
                long j9 = qVar.f12203d;
                if (j9 < j8) {
                    bVarValueAt = this.f12101d.valueAt(i8);
                    j8 = j9;
                }
            }
        }
        if (bVarValueAt == null) {
            this.f12113p = 3;
            return;
        }
        int position = (int) (j8 - mVar.getPosition());
        if (position < 0) {
            throw m2.a("Offset to encryption data was negative.", null);
        }
        mVar.l(position);
        bVarValueAt.f12128b.a(mVar);
    }

    private boolean N(a1.m mVar) throws IOException {
        int iC;
        int i8;
        b bVarK = this.f12123z;
        Throwable th = null;
        if (bVarK == null) {
            bVarK = k(this.f12101d);
            if (bVarK == null) {
                int position = (int) (this.f12118u - mVar.getPosition());
                if (position < 0) {
                    throw m2.a("Offset to end of mdat was negative.", null);
                }
                mVar.l(position);
                g();
                return false;
            }
            int iD = (int) (bVarK.d() - mVar.getPosition());
            if (iD < 0) {
                p2.r.i("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                iD = 0;
            }
            mVar.l(iD);
            this.f12123z = bVarK;
        }
        int i9 = 4;
        int i10 = 1;
        if (this.f12113p == 3) {
            int iF = bVarK.f();
            this.A = iF;
            if (bVarK.f12132f < bVarK.f12135i) {
                mVar.l(iF);
                bVarK.m();
                if (!bVarK.h()) {
                    this.f12123z = null;
                }
                this.f12113p = 3;
                return true;
            }
            if (bVarK.f12130d.f12218a.f12190g == 1) {
                this.A = iF - 8;
                mVar.l(8);
            }
            if ("audio/ac4".equals(bVarK.f12130d.f12218a.f12189f.f17538r)) {
                this.B = bVarK.i(this.A, 7);
                x0.c.a(this.A, this.f12106i);
                bVarK.f12127a.d(this.f12106i, 7);
                i8 = this.B + 7;
            } else {
                i8 = bVarK.i(this.A, 0);
            }
            this.B = i8;
            this.A += this.B;
            this.f12113p = 4;
            this.C = 0;
        }
        o oVar = bVarK.f12130d.f12218a;
        e0 e0Var = bVarK.f12127a;
        long jE = bVarK.e();
        i0 i0Var = this.f12107j;
        if (i0Var != null) {
            jE = i0Var.a(jE);
        }
        long j8 = jE;
        if (oVar.f12193j == 0) {
            while (true) {
                int i11 = this.B;
                int i12 = this.A;
                if (i11 >= i12) {
                    break;
                }
                this.B += e0Var.c(mVar, i12 - i11, false);
            }
        } else {
            byte[] bArrD = this.f12103f.d();
            bArrD[0] = 0;
            bArrD[1] = 0;
            bArrD[2] = 0;
            int i13 = oVar.f12193j;
            int i14 = i13 + 1;
            int i15 = 4 - i13;
            while (this.B < this.A) {
                int i16 = this.C;
                if (i16 == 0) {
                    mVar.readFully(bArrD, i15, i14);
                    this.f12103f.O(0);
                    int iM = this.f12103f.m();
                    if (iM < i10) {
                        throw m2.a("Invalid NAL length", th);
                    }
                    this.C = iM - 1;
                    this.f12102e.O(0);
                    e0Var.d(this.f12102e, i9);
                    e0Var.d(this.f12103f, i10);
                    this.D = this.G.length > 0 && w.g(oVar.f12189f.f17538r, bArrD[i9]);
                    this.B += 5;
                    this.A += i15;
                } else {
                    if (this.D) {
                        this.f12104g.K(i16);
                        mVar.readFully(this.f12104g.d(), 0, this.C);
                        e0Var.d(this.f12104g, this.C);
                        iC = this.C;
                        int iQ = w.q(this.f12104g.d(), this.f12104g.f());
                        this.f12104g.O("video/hevc".equals(oVar.f12189f.f17538r) ? 1 : 0);
                        this.f12104g.N(iQ);
                        a1.c.a(j8, this.f12104g, this.G);
                    } else {
                        iC = e0Var.c(mVar, i16, false);
                    }
                    this.B += iC;
                    this.C -= iC;
                    th = null;
                    i9 = 4;
                    i10 = 1;
                }
            }
        }
        int iC2 = bVarK.c();
        p pVarG = bVarK.g();
        e0Var.f(j8, iC2, this.A, 0, pVarG != null ? pVarG.f12197c : null);
        t(j8);
        if (!bVarK.h()) {
            this.f12123z = null;
        }
        this.f12113p = 3;
        return true;
    }

    private static boolean O(int i8) {
        return i8 == 1836019574 || i8 == 1953653099 || i8 == 1835297121 || i8 == 1835626086 || i8 == 1937007212 || i8 == 1836019558 || i8 == 1953653094 || i8 == 1836475768 || i8 == 1701082227;
    }

    private static boolean P(int i8) {
        return i8 == 1751411826 || i8 == 1835296868 || i8 == 1836476516 || i8 == 1936286840 || i8 == 1937011556 || i8 == 1937011827 || i8 == 1668576371 || i8 == 1937011555 || i8 == 1937011578 || i8 == 1937013298 || i8 == 1937007471 || i8 == 1668232756 || i8 == 1937011571 || i8 == 1952867444 || i8 == 1952868452 || i8 == 1953196132 || i8 == 1953654136 || i8 == 1953658222 || i8 == 1886614376 || i8 == 1935763834 || i8 == 1935763823 || i8 == 1936027235 || i8 == 1970628964 || i8 == 1935828848 || i8 == 1936158820 || i8 == 1701606260 || i8 == 1835362404 || i8 == 1701671783;
    }

    private static int e(int i8) throws m2 {
        if (i8 >= 0) {
            return i8;
        }
        throw m2.a("Unexpected negative value: " + i8, null);
    }

    private void g() {
        this.f12113p = 0;
        this.f12116s = 0;
    }

    private c i(SparseArray<c> sparseArray, int i8) {
        return (c) (sparseArray.size() == 1 ? sparseArray.valueAt(0) : p2.a.e(sparseArray.get(i8)));
    }

    private static DrmInitData j(List<a.b> list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i8 = 0; i8 < size; i8++) {
            a.b bVar = list.get(i8);
            if (bVar.f12052a == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArrD = bVar.f12056b.d();
                UUID uuidF = l.f(bArrD);
                if (uuidF == null) {
                    p2.r.i("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new DrmInitData.SchemeData(uuidF, "video/mp4", bArrD));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new DrmInitData(arrayList);
    }

    private static b k(SparseArray<b> sparseArray) {
        int size = sparseArray.size();
        b bVar = null;
        long j8 = Long.MAX_VALUE;
        for (int i8 = 0; i8 < size; i8++) {
            b bVarValueAt = sparseArray.valueAt(i8);
            if ((bVarValueAt.f12138l || bVarValueAt.f12132f != bVarValueAt.f12130d.f12219b) && (!bVarValueAt.f12138l || bVarValueAt.f12134h != bVarValueAt.f12128b.f12204e)) {
                long jD = bVarValueAt.d();
                if (jD < j8) {
                    bVar = bVarValueAt;
                    j8 = jD;
                }
            }
        }
        return bVar;
    }

    private void l() {
        int i8;
        e0[] e0VarArr = new e0[2];
        this.F = e0VarArr;
        e0 e0Var = this.f12112o;
        int i9 = 0;
        if (e0Var != null) {
            e0VarArr[0] = e0Var;
            i8 = 1;
        } else {
            i8 = 0;
        }
        int i10 = 100;
        if ((this.f12098a & 4) != 0) {
            e0VarArr[i8] = this.E.d(100, 5);
            i8++;
            i10 = 101;
        }
        e0[] e0VarArr2 = (e0[]) m0.G0(this.F, i8);
        this.F = e0VarArr2;
        for (e0 e0Var2 : e0VarArr2) {
            e0Var2.b(K);
        }
        this.G = new e0[this.f12100c.size()];
        while (i9 < this.G.length) {
            e0 e0VarD = this.E.d(i10, 3);
            e0VarD.b(this.f12100c.get(i9));
            this.G[i9] = e0VarD;
            i9++;
            i10++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ a1.l[] m() {
        return new a1.l[]{new g()};
    }

    private void o(a.C0127a c0127a) throws m2 {
        int i8 = c0127a.f12052a;
        if (i8 == 1836019574) {
            s(c0127a);
        } else if (i8 == 1836019558) {
            r(c0127a);
        } else {
            if (this.f12110m.isEmpty()) {
                return;
            }
            this.f12110m.peek().d(c0127a);
        }
    }

    private void p(a0 a0Var) {
        long jN0;
        String str;
        long jN02;
        String str2;
        long jE;
        long jA;
        if (this.F.length == 0) {
            return;
        }
        a0Var.O(8);
        int iC = i1.a.c(a0Var.m());
        if (iC == 0) {
            String str3 = (String) p2.a.e(a0Var.w());
            String str4 = (String) p2.a.e(a0Var.w());
            long jE2 = a0Var.E();
            jN0 = m0.N0(a0Var.E(), 1000000L, jE2);
            long j8 = this.f12122y;
            long j9 = j8 != -9223372036854775807L ? j8 + jN0 : -9223372036854775807L;
            str = str3;
            jN02 = m0.N0(a0Var.E(), 1000L, jE2);
            str2 = str4;
            jE = a0Var.E();
            jA = j9;
        } else {
            if (iC != 1) {
                p2.r.i("FragmentedMp4Extractor", "Skipping unsupported emsg version: " + iC);
                return;
            }
            long jE3 = a0Var.E();
            jA = m0.N0(a0Var.H(), 1000000L, jE3);
            long jN03 = m0.N0(a0Var.E(), 1000L, jE3);
            long jE4 = a0Var.E();
            str = (String) p2.a.e(a0Var.w());
            jN02 = jN03;
            jE = jE4;
            str2 = (String) p2.a.e(a0Var.w());
            jN0 = -9223372036854775807L;
        }
        byte[] bArr = new byte[a0Var.a()];
        a0Var.j(bArr, 0, a0Var.a());
        a0 a0Var2 = new a0(this.f12108k.a(new EventMessage(str, str2, jN02, jE, bArr)));
        int iA = a0Var2.a();
        for (e0 e0Var : this.F) {
            a0Var2.O(0);
            e0Var.d(a0Var2, iA);
        }
        if (jA == -9223372036854775807L) {
            this.f12111n.addLast(new a(jN0, true, iA));
        } else {
            if (this.f12111n.isEmpty()) {
                i0 i0Var = this.f12107j;
                if (i0Var != null) {
                    jA = i0Var.a(jA);
                }
                for (e0 e0Var2 : this.F) {
                    e0Var2.f(jA, 1, iA, 0, null);
                }
                return;
            }
            this.f12111n.addLast(new a(jA, false, iA));
        }
        this.f12119v += iA;
    }

    private void q(a.b bVar, long j8) throws m2 {
        if (!this.f12110m.isEmpty()) {
            this.f12110m.peek().e(bVar);
            return;
        }
        int i8 = bVar.f12052a;
        if (i8 != 1936286840) {
            if (i8 == 1701671783) {
                p(bVar.f12056b);
            }
        } else {
            Pair<Long, a1.d> pairB = B(bVar.f12056b, j8);
            this.f12122y = ((Long) pairB.first).longValue();
            this.E.j((b0) pairB.second);
            this.H = true;
        }
    }

    private void r(a.C0127a c0127a) throws m2 {
        v(c0127a, this.f12101d, this.f12099b != null, this.f12098a, this.f12105h);
        DrmInitData drmInitDataJ = j(c0127a.f12054c);
        if (drmInitDataJ != null) {
            int size = this.f12101d.size();
            for (int i8 = 0; i8 < size; i8++) {
                this.f12101d.valueAt(i8).n(drmInitDataJ);
            }
        }
        if (this.f12120w != -9223372036854775807L) {
            int size2 = this.f12101d.size();
            for (int i9 = 0; i9 < size2; i9++) {
                this.f12101d.valueAt(i9).l(this.f12120w);
            }
            this.f12120w = -9223372036854775807L;
        }
    }

    private void s(a.C0127a c0127a) throws m2 {
        int i8 = 0;
        p2.a.g(this.f12099b == null, "Unexpected moov box.");
        DrmInitData drmInitDataJ = j(c0127a.f12054c);
        a.C0127a c0127a2 = (a.C0127a) p2.a.e(c0127a.f(1836475768));
        SparseArray<c> sparseArray = new SparseArray<>();
        int size = c0127a2.f12054c.size();
        long jU = -9223372036854775807L;
        for (int i9 = 0; i9 < size; i9++) {
            a.b bVar = c0127a2.f12054c.get(i9);
            int i10 = bVar.f12052a;
            if (i10 == 1953654136) {
                Pair<Integer, c> pairF = F(bVar.f12056b);
                sparseArray.put(((Integer) pairF.first).intValue(), (c) pairF.second);
            } else if (i10 == 1835362404) {
                jU = u(bVar.f12056b);
            }
        }
        List<r> listA = i1.b.A(c0127a, new x(), jU, drmInitDataJ, (this.f12098a & 16) != 0, false, new s2.f() { // from class: i1.f
            @Override // s2.f
            public final Object apply(Object obj) {
                return this.f12097g.n((o) obj);
            }
        });
        int size2 = listA.size();
        if (this.f12101d.size() != 0) {
            p2.a.f(this.f12101d.size() == size2);
            while (i8 < size2) {
                r rVar = listA.get(i8);
                o oVar = rVar.f12218a;
                this.f12101d.get(oVar.f12184a).j(rVar, i(sparseArray, oVar.f12184a));
                i8++;
            }
            return;
        }
        while (i8 < size2) {
            r rVar2 = listA.get(i8);
            o oVar2 = rVar2.f12218a;
            this.f12101d.put(oVar2.f12184a, new b(this.E.d(i8, oVar2.f12185b), rVar2, i(sparseArray, oVar2.f12184a)));
            this.f12121x = Math.max(this.f12121x, oVar2.f12188e);
            i8++;
        }
        this.E.o();
    }

    private void t(long j8) {
        while (!this.f12111n.isEmpty()) {
            a aVarRemoveFirst = this.f12111n.removeFirst();
            this.f12119v -= aVarRemoveFirst.f12126c;
            long jA = aVarRemoveFirst.f12124a;
            if (aVarRemoveFirst.f12125b) {
                jA += j8;
            }
            i0 i0Var = this.f12107j;
            if (i0Var != null) {
                jA = i0Var.a(jA);
            }
            for (e0 e0Var : this.F) {
                e0Var.f(jA, 1, aVarRemoveFirst.f12126c, this.f12119v, null);
            }
        }
    }

    private static long u(a0 a0Var) {
        a0Var.O(8);
        return i1.a.c(a0Var.m()) == 0 ? a0Var.E() : a0Var.H();
    }

    private static void v(a.C0127a c0127a, SparseArray<b> sparseArray, boolean z8, int i8, byte[] bArr) throws m2 {
        int size = c0127a.f12055d.size();
        for (int i9 = 0; i9 < size; i9++) {
            a.C0127a c0127a2 = c0127a.f12055d.get(i9);
            if (c0127a2.f12052a == 1953653094) {
                E(c0127a2, sparseArray, z8, i8, bArr);
            }
        }
    }

    private static void w(a0 a0Var, q qVar) throws m2 {
        a0Var.O(8);
        int iM = a0Var.m();
        if ((i1.a.b(iM) & 1) == 1) {
            a0Var.P(8);
        }
        int iG = a0Var.G();
        if (iG == 1) {
            qVar.f12203d += i1.a.c(iM) == 0 ? a0Var.E() : a0Var.H();
        } else {
            throw m2.a("Unexpected saio entry count: " + iG, null);
        }
    }

    private static void x(p pVar, a0 a0Var, q qVar) throws m2 {
        int i8;
        int i9 = pVar.f12198d;
        a0Var.O(8);
        if ((i1.a.b(a0Var.m()) & 1) == 1) {
            a0Var.P(8);
        }
        int iC = a0Var.C();
        int iG = a0Var.G();
        if (iG > qVar.f12205f) {
            throw m2.a("Saiz sample count " + iG + " is greater than fragment sample count" + qVar.f12205f, null);
        }
        if (iC == 0) {
            boolean[] zArr = qVar.f12212m;
            i8 = 0;
            for (int i10 = 0; i10 < iG; i10++) {
                int iC2 = a0Var.C();
                i8 += iC2;
                zArr[i10] = iC2 > i9;
            }
        } else {
            i8 = (iC * iG) + 0;
            Arrays.fill(qVar.f12212m, 0, iG, iC > i9);
        }
        Arrays.fill(qVar.f12212m, iG, qVar.f12205f, false);
        if (i8 > 0) {
            qVar.d(i8);
        }
    }

    private static void y(a.C0127a c0127a, String str, q qVar) throws m2 {
        byte[] bArr = null;
        a0 a0Var = null;
        a0 a0Var2 = null;
        for (int i8 = 0; i8 < c0127a.f12054c.size(); i8++) {
            a.b bVar = c0127a.f12054c.get(i8);
            a0 a0Var3 = bVar.f12056b;
            int i9 = bVar.f12052a;
            if (i9 == 1935828848) {
                a0Var3.O(12);
                if (a0Var3.m() == 1936025959) {
                    a0Var = a0Var3;
                }
            } else if (i9 == 1936158820) {
                a0Var3.O(12);
                if (a0Var3.m() == 1936025959) {
                    a0Var2 = a0Var3;
                }
            }
        }
        if (a0Var == null || a0Var2 == null) {
            return;
        }
        a0Var.O(8);
        int iC = i1.a.c(a0Var.m());
        a0Var.P(4);
        if (iC == 1) {
            a0Var.P(4);
        }
        if (a0Var.m() != 1) {
            throw m2.d("Entry count in sbgp != 1 (unsupported).");
        }
        a0Var2.O(8);
        int iC2 = i1.a.c(a0Var2.m());
        a0Var2.P(4);
        if (iC2 == 1) {
            if (a0Var2.E() == 0) {
                throw m2.d("Variable length description in sgpd found (unsupported)");
            }
        } else if (iC2 >= 2) {
            a0Var2.P(4);
        }
        if (a0Var2.E() != 1) {
            throw m2.d("Entry count in sgpd != 1 (unsupported).");
        }
        a0Var2.P(1);
        int iC3 = a0Var2.C();
        int i10 = (iC3 & 240) >> 4;
        int i11 = iC3 & 15;
        boolean z8 = a0Var2.C() == 1;
        if (z8) {
            int iC4 = a0Var2.C();
            byte[] bArr2 = new byte[16];
            a0Var2.j(bArr2, 0, 16);
            if (iC4 == 0) {
                int iC5 = a0Var2.C();
                bArr = new byte[iC5];
                a0Var2.j(bArr, 0, iC5);
            }
            qVar.f12211l = true;
            qVar.f12213n = new p(z8, str, iC4, bArr2, i10, i11, bArr);
        }
    }

    private static void z(a0 a0Var, int i8, q qVar) throws m2 {
        a0Var.O(i8 + 8);
        int iB = i1.a.b(a0Var.m());
        if ((iB & 1) != 0) {
            throw m2.d("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z8 = (iB & 2) != 0;
        int iG = a0Var.G();
        if (iG == 0) {
            Arrays.fill(qVar.f12212m, 0, qVar.f12205f, false);
            return;
        }
        if (iG == qVar.f12205f) {
            Arrays.fill(qVar.f12212m, 0, iG, z8);
            qVar.d(a0Var.a());
            qVar.b(a0Var);
        } else {
            throw m2.a("Senc sample count " + iG + " is different from fragment sample count" + qVar.f12205f, null);
        }
    }

    @Override // a1.l
    public void a() {
    }

    @Override // a1.l
    public void c(long j8, long j9) {
        int size = this.f12101d.size();
        for (int i8 = 0; i8 < size; i8++) {
            this.f12101d.valueAt(i8).k();
        }
        this.f12111n.clear();
        this.f12119v = 0;
        this.f12120w = j9;
        this.f12110m.clear();
        g();
    }

    @Override // a1.l
    public void d(a1.n nVar) {
        this.E = nVar;
        g();
        l();
        o oVar = this.f12099b;
        if (oVar != null) {
            this.f12101d.put(0, new b(nVar.d(0, oVar.f12185b), new r(this.f12099b, new long[0], new int[0], 0, new long[0], new int[0], 0L), new c(0, 0, 0, 0)));
            this.E.o();
        }
    }

    @Override // a1.l
    public int f(a1.m mVar, a1.a0 a0Var) throws IOException {
        while (true) {
            int i8 = this.f12113p;
            if (i8 != 0) {
                if (i8 == 1) {
                    L(mVar);
                } else if (i8 == 2) {
                    M(mVar);
                } else if (N(mVar)) {
                    return 0;
                }
            } else if (!K(mVar)) {
                return -1;
            }
        }
    }

    @Override // a1.l
    public boolean h(a1.m mVar) throws IOException {
        return n.b(mVar);
    }

    protected o n(o oVar) {
        return oVar;
    }
}
