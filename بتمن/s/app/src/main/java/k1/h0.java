package k1;

import a1.b0;
import android.net.Uri;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import k1.i0;
import p2.m0;
import v0.m2;

/* loaded from: classes.dex */
public final class h0 implements a1.l {

    /* renamed from: t, reason: collision with root package name */
    public static final a1.r f13654t = new a1.r() { // from class: k1.g0
        @Override // a1.r
        public final a1.l[] a() {
            return h0.x();
        }

        @Override // a1.r
        public /* synthetic */ a1.l[] b(Uri uri, Map map) {
            return a1.q.a(this, uri, map);
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private final int f13655a;

    /* renamed from: b, reason: collision with root package name */
    private final int f13656b;

    /* renamed from: c, reason: collision with root package name */
    private final List<p2.i0> f13657c;

    /* renamed from: d, reason: collision with root package name */
    private final p2.a0 f13658d;

    /* renamed from: e, reason: collision with root package name */
    private final SparseIntArray f13659e;

    /* renamed from: f, reason: collision with root package name */
    private final i0.c f13660f;

    /* renamed from: g, reason: collision with root package name */
    private final SparseArray<i0> f13661g;

    /* renamed from: h, reason: collision with root package name */
    private final SparseBooleanArray f13662h;

    /* renamed from: i, reason: collision with root package name */
    private final SparseBooleanArray f13663i;

    /* renamed from: j, reason: collision with root package name */
    private final f0 f13664j;

    /* renamed from: k, reason: collision with root package name */
    private e0 f13665k;

    /* renamed from: l, reason: collision with root package name */
    private a1.n f13666l;

    /* renamed from: m, reason: collision with root package name */
    private int f13667m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f13668n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f13669o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f13670p;

    /* renamed from: q, reason: collision with root package name */
    private i0 f13671q;

    /* renamed from: r, reason: collision with root package name */
    private int f13672r;

    /* renamed from: s, reason: collision with root package name */
    private int f13673s;

    private class a implements b0 {

        /* renamed from: a, reason: collision with root package name */
        private final p2.z f13674a = new p2.z(new byte[4]);

        public a() {
        }

        @Override // k1.b0
        public void a(p2.i0 i0Var, a1.n nVar, i0.d dVar) {
        }

        @Override // k1.b0
        public void c(p2.a0 a0Var) {
            if (a0Var.C() == 0 && (a0Var.C() & 128) != 0) {
                a0Var.P(6);
                int iA = a0Var.a() / 4;
                for (int i8 = 0; i8 < iA; i8++) {
                    a0Var.i(this.f13674a, 4);
                    int iH = this.f13674a.h(16);
                    this.f13674a.r(3);
                    if (iH == 0) {
                        this.f13674a.r(13);
                    } else {
                        int iH2 = this.f13674a.h(13);
                        if (h0.this.f13661g.get(iH2) == null) {
                            h0.this.f13661g.put(iH2, new c0(h0.this.new b(iH2)));
                            h0.l(h0.this);
                        }
                    }
                }
                if (h0.this.f13655a != 2) {
                    h0.this.f13661g.remove(0);
                }
            }
        }
    }

    private class b implements b0 {

        /* renamed from: a, reason: collision with root package name */
        private final p2.z f13676a = new p2.z(new byte[5]);

        /* renamed from: b, reason: collision with root package name */
        private final SparseArray<i0> f13677b = new SparseArray<>();

        /* renamed from: c, reason: collision with root package name */
        private final SparseIntArray f13678c = new SparseIntArray();

        /* renamed from: d, reason: collision with root package name */
        private final int f13679d;

        public b(int i8) {
            this.f13679d = i8;
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x0046  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0058  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x005f  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private k1.i0.b b(p2.a0 r14, int r15) {
            /*
                r13 = this;
                int r0 = r14.e()
                int r15 = r15 + r0
                r1 = 0
                r2 = -1
                r2 = r1
                r3 = -1
            L9:
                int r4 = r14.e()
                if (r4 >= r15) goto Lc0
                int r4 = r14.C()
                int r5 = r14.C()
                int r6 = r14.e()
                int r6 = r6 + r5
                if (r6 <= r15) goto L20
                goto Lc0
            L20:
                r5 = 5
                r7 = 89
                r8 = 172(0xac, float:2.41E-43)
                r9 = 135(0x87, float:1.89E-43)
                r10 = 129(0x81, float:1.81E-43)
                if (r4 != r5) goto L54
                long r4 = r14.E()
                r11 = 1094921523(0x41432d33, double:5.409631094E-315)
                int r7 = (r4 > r11 ? 1 : (r4 == r11 ? 0 : -1))
                if (r7 != 0) goto L37
                goto L58
            L37:
                r10 = 1161904947(0x45414333, double:5.74057318E-315)
                int r7 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
                if (r7 != 0) goto L3f
                goto L5f
            L3f:
                r9 = 1094921524(0x41432d34, double:5.4096311E-315)
                int r7 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
                if (r7 != 0) goto L4a
            L46:
                r3 = 172(0xac, float:2.41E-43)
                goto Lb6
            L4a:
                r7 = 1212503619(0x48455643, double:5.990563836E-315)
                int r9 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
                if (r9 != 0) goto Lb6
                r3 = 36
                goto Lb6
            L54:
                r5 = 106(0x6a, float:1.49E-43)
                if (r4 != r5) goto L5b
            L58:
                r3 = 129(0x81, float:1.81E-43)
                goto Lb6
            L5b:
                r5 = 122(0x7a, float:1.71E-43)
                if (r4 != r5) goto L62
            L5f:
                r3 = 135(0x87, float:1.89E-43)
                goto Lb6
            L62:
                r5 = 127(0x7f, float:1.78E-43)
                if (r4 != r5) goto L6f
                int r4 = r14.C()
                r5 = 21
                if (r4 != r5) goto Lb6
                goto L46
            L6f:
                r5 = 123(0x7b, float:1.72E-43)
                if (r4 != r5) goto L76
                r3 = 138(0x8a, float:1.93E-43)
                goto Lb6
            L76:
                r5 = 10
                r8 = 3
                if (r4 != r5) goto L84
                java.lang.String r1 = r14.z(r8)
                java.lang.String r1 = r1.trim()
                goto Lb6
            L84:
                if (r4 != r7) goto Lb0
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
            L8b:
                int r3 = r14.e()
                if (r3 >= r6) goto Lad
                java.lang.String r3 = r14.z(r8)
                java.lang.String r3 = r3.trim()
                int r4 = r14.C()
                r5 = 4
                byte[] r9 = new byte[r5]
                r10 = 0
                r14.j(r9, r10, r5)
                k1.i0$a r5 = new k1.i0$a
                r5.<init>(r3, r4, r9)
                r2.add(r5)
                goto L8b
            Lad:
                r3 = 89
                goto Lb6
            Lb0:
                r5 = 111(0x6f, float:1.56E-43)
                if (r4 != r5) goto Lb6
                r3 = 257(0x101, float:3.6E-43)
            Lb6:
                int r4 = r14.e()
                int r6 = r6 - r4
                r14.P(r6)
                goto L9
            Lc0:
                r14.O(r15)
                k1.i0$b r4 = new k1.i0$b
                byte[] r14 = r14.d()
                byte[] r14 = java.util.Arrays.copyOfRange(r14, r0, r15)
                r4.<init>(r3, r1, r2, r14)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: k1.h0.b.b(p2.a0, int):k1.i0$b");
        }

        @Override // k1.b0
        public void a(p2.i0 i0Var, a1.n nVar, i0.d dVar) {
        }

        @Override // k1.b0
        public void c(p2.a0 a0Var) {
            p2.i0 i0Var;
            if (a0Var.C() != 2) {
                return;
            }
            if (h0.this.f13655a == 1 || h0.this.f13655a == 2 || h0.this.f13667m == 1) {
                i0Var = (p2.i0) h0.this.f13657c.get(0);
            } else {
                i0Var = new p2.i0(((p2.i0) h0.this.f13657c.get(0)).c());
                h0.this.f13657c.add(i0Var);
            }
            if ((a0Var.C() & 128) == 0) {
                return;
            }
            a0Var.P(1);
            int I = a0Var.I();
            int i8 = 3;
            a0Var.P(3);
            a0Var.i(this.f13676a, 2);
            this.f13676a.r(3);
            int i9 = 13;
            h0.this.f13673s = this.f13676a.h(13);
            a0Var.i(this.f13676a, 2);
            int i10 = 4;
            this.f13676a.r(4);
            a0Var.P(this.f13676a.h(12));
            if (h0.this.f13655a == 2 && h0.this.f13671q == null) {
                i0.b bVar = new i0.b(21, null, null, m0.f15864f);
                h0 h0Var = h0.this;
                h0Var.f13671q = h0Var.f13660f.a(21, bVar);
                if (h0.this.f13671q != null) {
                    h0.this.f13671q.a(i0Var, h0.this.f13666l, new i0.d(I, 21, 8192));
                }
            }
            this.f13677b.clear();
            this.f13678c.clear();
            int iA = a0Var.a();
            while (iA > 0) {
                a0Var.i(this.f13676a, 5);
                int iH = this.f13676a.h(8);
                this.f13676a.r(i8);
                int iH2 = this.f13676a.h(i9);
                this.f13676a.r(i10);
                int iH3 = this.f13676a.h(12);
                i0.b bVarB = b(a0Var, iH3);
                if (iH == 6 || iH == 5) {
                    iH = bVarB.f13706a;
                }
                iA -= iH3 + 5;
                int i11 = h0.this.f13655a == 2 ? iH : iH2;
                if (!h0.this.f13662h.get(i11)) {
                    i0 i0VarA = (h0.this.f13655a == 2 && iH == 21) ? h0.this.f13671q : h0.this.f13660f.a(iH, bVarB);
                    if (h0.this.f13655a != 2 || iH2 < this.f13678c.get(i11, 8192)) {
                        this.f13678c.put(i11, iH2);
                        this.f13677b.put(i11, i0VarA);
                    }
                }
                i8 = 3;
                i10 = 4;
                i9 = 13;
            }
            int size = this.f13678c.size();
            for (int i12 = 0; i12 < size; i12++) {
                int iKeyAt = this.f13678c.keyAt(i12);
                int iValueAt = this.f13678c.valueAt(i12);
                h0.this.f13662h.put(iKeyAt, true);
                h0.this.f13663i.put(iValueAt, true);
                i0 i0VarValueAt = this.f13677b.valueAt(i12);
                if (i0VarValueAt != null) {
                    if (i0VarValueAt != h0.this.f13671q) {
                        i0VarValueAt.a(i0Var, h0.this.f13666l, new i0.d(I, iKeyAt, 8192));
                    }
                    h0.this.f13661g.put(iValueAt, i0VarValueAt);
                }
            }
            if (h0.this.f13655a != 2) {
                h0.this.f13661g.remove(this.f13679d);
                h0 h0Var2 = h0.this;
                h0Var2.f13667m = h0Var2.f13655a == 1 ? 0 : h0.this.f13667m - 1;
                if (h0.this.f13667m != 0) {
                    return;
                } else {
                    h0.this.f13666l.o();
                }
            } else {
                if (h0.this.f13668n) {
                    return;
                }
                h0.this.f13666l.o();
                h0.this.f13667m = 0;
            }
            h0.this.f13668n = true;
        }
    }

    public h0() {
        this(0);
    }

    public h0(int i8) {
        this(1, i8, 112800);
    }

    public h0(int i8, int i9, int i10) {
        this(i8, new p2.i0(0L), new j(i9), i10);
    }

    public h0(int i8, p2.i0 i0Var, i0.c cVar) {
        this(i8, i0Var, cVar, 112800);
    }

    public h0(int i8, p2.i0 i0Var, i0.c cVar, int i9) {
        this.f13660f = (i0.c) p2.a.e(cVar);
        this.f13656b = i9;
        this.f13655a = i8;
        if (i8 == 1 || i8 == 2) {
            this.f13657c = Collections.singletonList(i0Var);
        } else {
            ArrayList arrayList = new ArrayList();
            this.f13657c = arrayList;
            arrayList.add(i0Var);
        }
        this.f13658d = new p2.a0(new byte[9400], 0);
        this.f13662h = new SparseBooleanArray();
        this.f13663i = new SparseBooleanArray();
        this.f13661g = new SparseArray<>();
        this.f13659e = new SparseIntArray();
        this.f13664j = new f0(i9);
        this.f13666l = a1.n.f182a;
        this.f13673s = -1;
        z();
    }

    private boolean A(int i8) {
        return this.f13655a == 2 || this.f13668n || !this.f13663i.get(i8, false);
    }

    static /* synthetic */ int l(h0 h0Var) {
        int i8 = h0Var.f13667m;
        h0Var.f13667m = i8 + 1;
        return i8;
    }

    private boolean v(a1.m mVar) throws IOException {
        byte[] bArrD = this.f13658d.d();
        if (9400 - this.f13658d.e() < 188) {
            int iA = this.f13658d.a();
            if (iA > 0) {
                System.arraycopy(bArrD, this.f13658d.e(), bArrD, 0, iA);
            }
            this.f13658d.M(bArrD, iA);
        }
        while (this.f13658d.a() < 188) {
            int iF = this.f13658d.f();
            int i8 = mVar.read(bArrD, iF, 9400 - iF);
            if (i8 == -1) {
                return false;
            }
            this.f13658d.N(iF + i8);
        }
        return true;
    }

    private int w() throws m2 {
        int iE = this.f13658d.e();
        int iF = this.f13658d.f();
        int iA = j0.a(this.f13658d.d(), iE, iF);
        this.f13658d.O(iA);
        int i8 = iA + 188;
        if (i8 > iF) {
            int i9 = this.f13672r + (iA - iE);
            this.f13672r = i9;
            if (this.f13655a == 2 && i9 > 376) {
                throw m2.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
            }
        } else {
            this.f13672r = 0;
        }
        return i8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ a1.l[] x() {
        return new a1.l[]{new h0()};
    }

    private void y(long j8) {
        a1.n nVar;
        a1.b0 bVar;
        if (this.f13669o) {
            return;
        }
        this.f13669o = true;
        if (this.f13664j.b() != -9223372036854775807L) {
            e0 e0Var = new e0(this.f13664j.c(), this.f13664j.b(), j8, this.f13673s, this.f13656b);
            this.f13665k = e0Var;
            nVar = this.f13666l;
            bVar = e0Var.b();
        } else {
            nVar = this.f13666l;
            bVar = new b0.b(this.f13664j.b());
        }
        nVar.j(bVar);
    }

    private void z() {
        this.f13662h.clear();
        this.f13661g.clear();
        SparseArray<i0> sparseArrayB = this.f13660f.b();
        int size = sparseArrayB.size();
        for (int i8 = 0; i8 < size; i8++) {
            this.f13661g.put(sparseArrayB.keyAt(i8), sparseArrayB.valueAt(i8));
        }
        this.f13661g.put(0, new c0(new a()));
        this.f13671q = null;
    }

    @Override // a1.l
    public void a() {
    }

    @Override // a1.l
    public void c(long j8, long j9) {
        e0 e0Var;
        p2.a.f(this.f13655a != 2);
        int size = this.f13657c.size();
        for (int i8 = 0; i8 < size; i8++) {
            p2.i0 i0Var = this.f13657c.get(i8);
            boolean z8 = i0Var.e() == -9223372036854775807L;
            if (!z8) {
                long jC = i0Var.c();
                z8 = (jC == -9223372036854775807L || jC == 0 || jC == j9) ? false : true;
            }
            if (z8) {
                i0Var.g(j9);
            }
        }
        if (j9 != 0 && (e0Var = this.f13665k) != null) {
            e0Var.h(j9);
        }
        this.f13658d.K(0);
        this.f13659e.clear();
        for (int i9 = 0; i9 < this.f13661g.size(); i9++) {
            this.f13661g.valueAt(i9).b();
        }
        this.f13672r = 0;
    }

    @Override // a1.l
    public void d(a1.n nVar) {
        this.f13666l = nVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ef  */
    @Override // a1.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int f(a1.m r17, a1.a0 r18) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 274
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k1.h0.f(a1.m, a1.a0):int");
    }

    @Override // a1.l
    public boolean h(a1.m mVar) throws IOException {
        boolean z8;
        byte[] bArrD = this.f13658d.d();
        mVar.n(bArrD, 0, 940);
        for (int i8 = 0; i8 < 188; i8++) {
            int i9 = 0;
            while (true) {
                if (i9 >= 5) {
                    z8 = true;
                    break;
                }
                if (bArrD[(i9 * 188) + i8] != 71) {
                    z8 = false;
                    break;
                }
                i9++;
            }
            if (z8) {
                mVar.l(i8);
                return true;
            }
        }
        return false;
    }
}
