package i1;

import a1.b0;
import a1.e0;
import a1.f0;
import a1.x;
import android.net.Uri;
import android.util.Pair;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.MotionPhotoMetadata;
import i1.a;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p2.a0;
import p2.m0;
import p2.w;
import v0.m2;
import v0.r1;

/* loaded from: classes.dex */
public final class k implements a1.l, b0 {

    /* renamed from: y, reason: collision with root package name */
    public static final a1.r f12142y = new a1.r() { // from class: i1.i
        @Override // a1.r
        public final a1.l[] a() {
            return k.t();
        }

        @Override // a1.r
        public /* synthetic */ a1.l[] b(Uri uri, Map map) {
            return a1.q.a(this, uri, map);
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private final int f12143a;

    /* renamed from: b, reason: collision with root package name */
    private final a0 f12144b;

    /* renamed from: c, reason: collision with root package name */
    private final a0 f12145c;

    /* renamed from: d, reason: collision with root package name */
    private final a0 f12146d;

    /* renamed from: e, reason: collision with root package name */
    private final a0 f12147e;

    /* renamed from: f, reason: collision with root package name */
    private final ArrayDeque<a.C0127a> f12148f;

    /* renamed from: g, reason: collision with root package name */
    private final m f12149g;

    /* renamed from: h, reason: collision with root package name */
    private final List<Metadata.Entry> f12150h;

    /* renamed from: i, reason: collision with root package name */
    private int f12151i;

    /* renamed from: j, reason: collision with root package name */
    private int f12152j;

    /* renamed from: k, reason: collision with root package name */
    private long f12153k;

    /* renamed from: l, reason: collision with root package name */
    private int f12154l;

    /* renamed from: m, reason: collision with root package name */
    private a0 f12155m;

    /* renamed from: n, reason: collision with root package name */
    private int f12156n;

    /* renamed from: o, reason: collision with root package name */
    private int f12157o;

    /* renamed from: p, reason: collision with root package name */
    private int f12158p;

    /* renamed from: q, reason: collision with root package name */
    private int f12159q;

    /* renamed from: r, reason: collision with root package name */
    private a1.n f12160r;

    /* renamed from: s, reason: collision with root package name */
    private a[] f12161s;

    /* renamed from: t, reason: collision with root package name */
    private long[][] f12162t;

    /* renamed from: u, reason: collision with root package name */
    private int f12163u;

    /* renamed from: v, reason: collision with root package name */
    private long f12164v;

    /* renamed from: w, reason: collision with root package name */
    private int f12165w;

    /* renamed from: x, reason: collision with root package name */
    private MotionPhotoMetadata f12166x;

    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final o f12167a;

        /* renamed from: b, reason: collision with root package name */
        public final r f12168b;

        /* renamed from: c, reason: collision with root package name */
        public final e0 f12169c;

        /* renamed from: d, reason: collision with root package name */
        public final f0 f12170d;

        /* renamed from: e, reason: collision with root package name */
        public int f12171e;

        public a(o oVar, r rVar, e0 e0Var) {
            this.f12167a = oVar;
            this.f12168b = rVar;
            this.f12169c = e0Var;
            this.f12170d = "audio/true-hd".equals(oVar.f12189f.f17538r) ? new f0() : null;
        }
    }

    public k() {
        this(0);
    }

    public k(int i8) {
        this.f12143a = i8;
        this.f12151i = (i8 & 4) != 0 ? 3 : 0;
        this.f12149g = new m();
        this.f12150h = new ArrayList();
        this.f12147e = new a0(16);
        this.f12148f = new ArrayDeque<>();
        this.f12144b = new a0(w.f15900a);
        this.f12145c = new a0(4);
        this.f12146d = new a0();
        this.f12156n = -1;
        this.f12160r = a1.n.f182a;
        this.f12161s = new a[0];
    }

    private void A(long j8) {
        if (this.f12152j == 1836086884) {
            int i8 = this.f12154l;
            this.f12166x = new MotionPhotoMetadata(0L, j8, -9223372036854775807L, j8 + i8, this.f12153k - i8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0108  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean B(a1.m r9) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 273
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: i1.k.B(a1.m):boolean");
    }

    private boolean C(a1.m mVar, a1.a0 a0Var) throws IOException {
        boolean z8;
        long j8 = this.f12153k - this.f12154l;
        long position = mVar.getPosition() + j8;
        a0 a0Var2 = this.f12155m;
        if (a0Var2 != null) {
            mVar.readFully(a0Var2.d(), this.f12154l, (int) j8);
            if (this.f12152j == 1718909296) {
                this.f12165w = y(a0Var2);
            } else if (!this.f12148f.isEmpty()) {
                this.f12148f.peek().e(new a.b(this.f12152j, a0Var2));
            }
        } else {
            if (j8 >= 262144) {
                a0Var.f96a = mVar.getPosition() + j8;
                z8 = true;
                w(position);
                return (z8 || this.f12151i == 2) ? false : true;
            }
            mVar.l((int) j8);
        }
        z8 = false;
        w(position);
        if (z8) {
        }
    }

    private int D(a1.m mVar, a1.a0 a0Var) throws IOException {
        int i8;
        a1.a0 a0Var2;
        long position = mVar.getPosition();
        if (this.f12156n == -1) {
            int iR = r(position);
            this.f12156n = iR;
            if (iR == -1) {
                return -1;
            }
        }
        a aVar = this.f12161s[this.f12156n];
        e0 e0Var = aVar.f12169c;
        int i9 = aVar.f12171e;
        r rVar = aVar.f12168b;
        long j8 = rVar.f12220c[i9];
        int i10 = rVar.f12221d[i9];
        f0 f0Var = aVar.f12170d;
        long j9 = (j8 - position) + this.f12157o;
        if (j9 < 0) {
            i8 = 1;
            a0Var2 = a0Var;
        } else {
            if (j9 < 262144) {
                if (aVar.f12167a.f12190g == 1) {
                    j9 += 8;
                    i10 -= 8;
                }
                mVar.l((int) j9);
                o oVar = aVar.f12167a;
                if (oVar.f12193j == 0) {
                    if ("audio/ac4".equals(oVar.f12189f.f17538r)) {
                        if (this.f12158p == 0) {
                            x0.c.a(i10, this.f12146d);
                            e0Var.d(this.f12146d, 7);
                            this.f12158p += 7;
                        }
                        i10 += 7;
                    } else if (f0Var != null) {
                        f0Var.d(mVar);
                    }
                    while (true) {
                        int i11 = this.f12158p;
                        if (i11 >= i10) {
                            break;
                        }
                        int iC = e0Var.c(mVar, i10 - i11, false);
                        this.f12157o += iC;
                        this.f12158p += iC;
                        this.f12159q -= iC;
                    }
                } else {
                    byte[] bArrD = this.f12145c.d();
                    bArrD[0] = 0;
                    bArrD[1] = 0;
                    bArrD[2] = 0;
                    int i12 = aVar.f12167a.f12193j;
                    int i13 = 4 - i12;
                    while (this.f12158p < i10) {
                        int i14 = this.f12159q;
                        if (i14 == 0) {
                            mVar.readFully(bArrD, i13, i12);
                            this.f12157o += i12;
                            this.f12145c.O(0);
                            int iM = this.f12145c.m();
                            if (iM < 0) {
                                throw m2.a("Invalid NAL length", null);
                            }
                            this.f12159q = iM;
                            this.f12144b.O(0);
                            e0Var.d(this.f12144b, 4);
                            this.f12158p += 4;
                            i10 += i13;
                        } else {
                            int iC2 = e0Var.c(mVar, i14, false);
                            this.f12157o += iC2;
                            this.f12158p += iC2;
                            this.f12159q -= iC2;
                        }
                    }
                }
                int i15 = i10;
                r rVar2 = aVar.f12168b;
                long j10 = rVar2.f12223f[i9];
                int i16 = rVar2.f12224g[i9];
                if (f0Var != null) {
                    f0Var.c(e0Var, j10, i16, i15, 0, null);
                    if (i9 + 1 == aVar.f12168b.f12219b) {
                        f0Var.a(e0Var, null);
                    }
                } else {
                    e0Var.f(j10, i16, i15, 0, null);
                }
                aVar.f12171e++;
                this.f12156n = -1;
                this.f12157o = 0;
                this.f12158p = 0;
                this.f12159q = 0;
                return 0;
            }
            a0Var2 = a0Var;
            i8 = 1;
        }
        a0Var2.f96a = j8;
        return i8;
    }

    private int E(a1.m mVar, a1.a0 a0Var) throws IOException {
        int iC = this.f12149g.c(mVar, a0Var, this.f12150h);
        if (iC == 1 && a0Var.f96a == 0) {
            o();
        }
        return iC;
    }

    private static boolean F(int i8) {
        return i8 == 1836019574 || i8 == 1953653099 || i8 == 1835297121 || i8 == 1835626086 || i8 == 1937007212 || i8 == 1701082227 || i8 == 1835365473;
    }

    private static boolean G(int i8) {
        return i8 == 1835296868 || i8 == 1836476516 || i8 == 1751411826 || i8 == 1937011556 || i8 == 1937011827 || i8 == 1937011571 || i8 == 1668576371 || i8 == 1701606260 || i8 == 1937011555 || i8 == 1937011578 || i8 == 1937013298 || i8 == 1937007471 || i8 == 1668232756 || i8 == 1953196132 || i8 == 1718909296 || i8 == 1969517665 || i8 == 1801812339 || i8 == 1768715124;
    }

    private void H(a aVar, long j8) {
        r rVar = aVar.f12168b;
        int iA = rVar.a(j8);
        if (iA == -1) {
            iA = rVar.b(j8);
        }
        aVar.f12171e = iA;
    }

    private static int m(int i8) {
        if (i8 != 1751476579) {
            return i8 != 1903435808 ? 0 : 1;
        }
        return 2;
    }

    private static long[][] n(a[] aVarArr) {
        long[][] jArr = new long[aVarArr.length][];
        int[] iArr = new int[aVarArr.length];
        long[] jArr2 = new long[aVarArr.length];
        boolean[] zArr = new boolean[aVarArr.length];
        for (int i8 = 0; i8 < aVarArr.length; i8++) {
            jArr[i8] = new long[aVarArr[i8].f12168b.f12219b];
            jArr2[i8] = aVarArr[i8].f12168b.f12223f[0];
        }
        long j8 = 0;
        int i9 = 0;
        while (i9 < aVarArr.length) {
            long j9 = Long.MAX_VALUE;
            int i10 = -1;
            for (int i11 = 0; i11 < aVarArr.length; i11++) {
                if (!zArr[i11] && jArr2[i11] <= j9) {
                    j9 = jArr2[i11];
                    i10 = i11;
                }
            }
            int i12 = iArr[i10];
            jArr[i10][i12] = j8;
            j8 += aVarArr[i10].f12168b.f12221d[i12];
            int i13 = i12 + 1;
            iArr[i10] = i13;
            if (i13 < jArr[i10].length) {
                jArr2[i10] = aVarArr[i10].f12168b.f12223f[i13];
            } else {
                zArr[i10] = true;
                i9++;
            }
        }
        return jArr;
    }

    private void o() {
        this.f12151i = 0;
        this.f12154l = 0;
    }

    private static int q(r rVar, long j8) {
        int iA = rVar.a(j8);
        return iA == -1 ? rVar.b(j8) : iA;
    }

    private int r(long j8) {
        int i8 = -1;
        int i9 = -1;
        int i10 = 0;
        long j9 = Long.MAX_VALUE;
        boolean z8 = true;
        long j10 = Long.MAX_VALUE;
        boolean z9 = true;
        long j11 = Long.MAX_VALUE;
        while (true) {
            a[] aVarArr = this.f12161s;
            if (i10 >= aVarArr.length) {
                break;
            }
            a aVar = aVarArr[i10];
            int i11 = aVar.f12171e;
            r rVar = aVar.f12168b;
            if (i11 != rVar.f12219b) {
                long j12 = rVar.f12220c[i11];
                long j13 = ((long[][]) m0.j(this.f12162t))[i10][i11];
                long j14 = j12 - j8;
                boolean z10 = j14 < 0 || j14 >= 262144;
                if ((!z10 && z9) || (z10 == z9 && j14 < j11)) {
                    z9 = z10;
                    j11 = j14;
                    i9 = i10;
                    j10 = j13;
                }
                if (j13 < j9) {
                    z8 = z10;
                    i8 = i10;
                    j9 = j13;
                }
            }
            i10++;
        }
        return (j9 == Long.MAX_VALUE || !z8 || j10 < j9 + 10485760) ? i9 : i8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ o s(o oVar) {
        return oVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ a1.l[] t() {
        return new a1.l[]{new k()};
    }

    private static long u(r rVar, long j8, long j9) {
        int iQ = q(rVar, j8);
        return iQ == -1 ? j9 : Math.min(rVar.f12220c[iQ], j9);
    }

    private void v(a1.m mVar) throws IOException {
        this.f12146d.K(8);
        mVar.n(this.f12146d.d(), 0, 8);
        b.e(this.f12146d);
        mVar.l(this.f12146d.e());
        mVar.k();
    }

    private void w(long j8) throws m2 {
        while (!this.f12148f.isEmpty() && this.f12148f.peek().f12053b == j8) {
            a.C0127a c0127aPop = this.f12148f.pop();
            if (c0127aPop.f12052a == 1836019574) {
                z(c0127aPop);
                this.f12148f.clear();
                this.f12151i = 2;
            } else if (!this.f12148f.isEmpty()) {
                this.f12148f.peek().d(c0127aPop);
            }
        }
        if (this.f12151i != 2) {
            o();
        }
    }

    private void x() {
        if (this.f12165w != 2 || (this.f12143a & 2) == 0) {
            return;
        }
        this.f12160r.d(0, 4).b(new r1.b().X(this.f12166x == null ? null : new Metadata(this.f12166x)).E());
        this.f12160r.o();
        this.f12160r.j(new b0.b(-9223372036854775807L));
    }

    private static int y(a0 a0Var) {
        a0Var.O(8);
        int iM = m(a0Var.m());
        if (iM != 0) {
            return iM;
        }
        a0Var.P(4);
        while (a0Var.a() > 0) {
            int iM2 = m(a0Var.m());
            if (iM2 != 0) {
                return iM2;
            }
        }
        return 0;
    }

    private void z(a.C0127a c0127a) throws m2 {
        Metadata metadata;
        Metadata metadata2;
        List<r> list;
        int i8;
        int i9;
        ArrayList arrayList = new ArrayList();
        boolean z8 = this.f12165w == 1;
        x xVar = new x();
        a.b bVarG = c0127a.g(1969517665);
        if (bVarG != null) {
            Pair<Metadata, Metadata> pairB = b.B(bVarG);
            Metadata metadata3 = (Metadata) pairB.first;
            Metadata metadata4 = (Metadata) pairB.second;
            if (metadata3 != null) {
                xVar.c(metadata3);
            }
            metadata = metadata4;
            metadata2 = metadata3;
        } else {
            metadata = null;
            metadata2 = null;
        }
        a.C0127a c0127aF = c0127a.f(1835365473);
        long j8 = -9223372036854775807L;
        Metadata metadataN = c0127aF != null ? b.n(c0127aF) : null;
        List<r> listA = b.A(c0127a, xVar, -9223372036854775807L, null, (this.f12143a & 1) != 0, z8, new s2.f() { // from class: i1.j
            @Override // s2.f
            public final Object apply(Object obj) {
                return k.s((o) obj);
            }
        });
        int size = listA.size();
        long j9 = -9223372036854775807L;
        int i10 = 0;
        int size2 = -1;
        while (i10 < size) {
            r rVar = listA.get(i10);
            if (rVar.f12219b == 0) {
                list = listA;
                i8 = size;
            } else {
                o oVar = rVar.f12218a;
                list = listA;
                i8 = size;
                long j10 = oVar.f12188e;
                if (j10 == j8) {
                    j10 = rVar.f12225h;
                }
                long jMax = Math.max(j9, j10);
                a aVar = new a(oVar, rVar, this.f12160r.d(i10, oVar.f12185b));
                int i11 = "audio/true-hd".equals(oVar.f12189f.f17538r) ? rVar.f12222e * 16 : rVar.f12222e + 30;
                r1.b bVarB = oVar.f12189f.b();
                bVarB.W(i11);
                if (oVar.f12185b == 2 && j10 > 0 && (i9 = rVar.f12219b) > 1) {
                    bVarB.P(i9 / (j10 / 1000000.0f));
                }
                h.k(oVar.f12185b, xVar, bVarB);
                int i12 = oVar.f12185b;
                Metadata[] metadataArr = new Metadata[2];
                metadataArr[0] = metadata;
                metadataArr[1] = this.f12150h.isEmpty() ? null : new Metadata(this.f12150h);
                h.l(i12, metadata2, metadataN, bVarB, metadataArr);
                aVar.f12169c.b(bVarB.E());
                if (oVar.f12185b == 2 && size2 == -1) {
                    size2 = arrayList.size();
                }
                arrayList.add(aVar);
                j9 = jMax;
            }
            i10++;
            listA = list;
            size = i8;
            j8 = -9223372036854775807L;
        }
        this.f12163u = size2;
        this.f12164v = j9;
        a[] aVarArr = (a[]) arrayList.toArray(new a[0]);
        this.f12161s = aVarArr;
        this.f12162t = n(aVarArr);
        this.f12160r.o();
        this.f12160r.j(this);
    }

    @Override // a1.l
    public void a() {
    }

    @Override // a1.l
    public void c(long j8, long j9) {
        this.f12148f.clear();
        this.f12154l = 0;
        this.f12156n = -1;
        this.f12157o = 0;
        this.f12158p = 0;
        this.f12159q = 0;
        if (j8 == 0) {
            if (this.f12151i != 3) {
                o();
                return;
            } else {
                this.f12149g.g();
                this.f12150h.clear();
                return;
            }
        }
        for (a aVar : this.f12161s) {
            H(aVar, j9);
            f0 f0Var = aVar.f12170d;
            if (f0Var != null) {
                f0Var.b();
            }
        }
    }

    @Override // a1.l
    public void d(a1.n nVar) {
        this.f12160r = nVar;
    }

    @Override // a1.l
    public int f(a1.m mVar, a1.a0 a0Var) throws IOException {
        while (true) {
            int i8 = this.f12151i;
            if (i8 != 0) {
                if (i8 != 1) {
                    if (i8 == 2) {
                        return D(mVar, a0Var);
                    }
                    if (i8 == 3) {
                        return E(mVar, a0Var);
                    }
                    throw new IllegalStateException();
                }
                if (C(mVar, a0Var)) {
                    return 1;
                }
            } else if (!B(mVar)) {
                return -1;
            }
        }
    }

    @Override // a1.b0
    public boolean g() {
        return true;
    }

    @Override // a1.l
    public boolean h(a1.m mVar) throws IOException {
        return n.d(mVar, (this.f12143a & 2) != 0);
    }

    @Override // a1.b0
    public b0.a i(long j8) {
        return p(j8, -1);
    }

    @Override // a1.b0
    public long j() {
        return this.f12164v;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public a1.b0.a p(long r17, int r19) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r3 = r19
            i1.k$a[] r4 = r0.f12161s
            int r5 = r4.length
            if (r5 != 0) goto L13
            a1.b0$a r1 = new a1.b0$a
            a1.c0 r2 = a1.c0.f101c
            r1.<init>(r2)
            return r1
        L13:
            r5 = -1
            r7 = -1
            if (r3 == r7) goto L1a
            r8 = r3
            goto L1c
        L1a:
            int r8 = r0.f12163u
        L1c:
            r9 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r8 == r7) goto L58
            r4 = r4[r8]
            i1.r r4 = r4.f12168b
            int r8 = q(r4, r1)
            if (r8 != r7) goto L35
            a1.b0$a r1 = new a1.b0$a
            a1.c0 r2 = a1.c0.f101c
            r1.<init>(r2)
            return r1
        L35:
            long[] r11 = r4.f12223f
            r12 = r11[r8]
            long[] r11 = r4.f12220c
            r14 = r11[r8]
            int r11 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r11 >= 0) goto L5e
            int r11 = r4.f12219b
            int r11 = r11 + (-1)
            if (r8 >= r11) goto L5e
            int r1 = r4.b(r1)
            if (r1 == r7) goto L5e
            if (r1 == r8) goto L5e
            long[] r2 = r4.f12223f
            r5 = r2[r1]
            long[] r2 = r4.f12220c
            r1 = r2[r1]
            goto L60
        L58:
            r14 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r12 = r1
        L5e:
            r1 = r5
            r5 = r9
        L60:
            if (r3 != r7) goto L7f
            r3 = 0
        L63:
            i1.k$a[] r4 = r0.f12161s
            int r7 = r4.length
            if (r3 >= r7) goto L7f
            int r7 = r0.f12163u
            if (r3 == r7) goto L7c
            r4 = r4[r3]
            i1.r r4 = r4.f12168b
            long r14 = u(r4, r12, r14)
            int r7 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r7 == 0) goto L7c
            long r1 = u(r4, r5, r1)
        L7c:
            int r3 = r3 + 1
            goto L63
        L7f:
            a1.c0 r3 = new a1.c0
            r3.<init>(r12, r14)
            int r4 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r4 != 0) goto L8e
            a1.b0$a r1 = new a1.b0$a
            r1.<init>(r3)
            return r1
        L8e:
            a1.c0 r4 = new a1.c0
            r4.<init>(r5, r1)
            a1.b0$a r1 = new a1.b0$a
            r1.<init>(r3, r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: i1.k.p(long, int):a1.b0$a");
    }
}
