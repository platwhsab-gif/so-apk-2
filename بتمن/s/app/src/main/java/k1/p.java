package k1;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import k1.i0;
import p2.m0;
import p2.w;
import v0.r1;

/* loaded from: classes.dex */
public final class p implements m {

    /* renamed from: a, reason: collision with root package name */
    private final d0 f13784a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f13785b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f13786c;

    /* renamed from: g, reason: collision with root package name */
    private long f13790g;

    /* renamed from: i, reason: collision with root package name */
    private String f13792i;

    /* renamed from: j, reason: collision with root package name */
    private a1.e0 f13793j;

    /* renamed from: k, reason: collision with root package name */
    private b f13794k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f13795l;

    /* renamed from: n, reason: collision with root package name */
    private boolean f13797n;

    /* renamed from: h, reason: collision with root package name */
    private final boolean[] f13791h = new boolean[3];

    /* renamed from: d, reason: collision with root package name */
    private final u f13787d = new u(7, 128);

    /* renamed from: e, reason: collision with root package name */
    private final u f13788e = new u(8, 128);

    /* renamed from: f, reason: collision with root package name */
    private final u f13789f = new u(6, 128);

    /* renamed from: m, reason: collision with root package name */
    private long f13796m = -9223372036854775807L;

    /* renamed from: o, reason: collision with root package name */
    private final p2.a0 f13798o = new p2.a0();

    private static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final a1.e0 f13799a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean f13800b;

        /* renamed from: c, reason: collision with root package name */
        private final boolean f13801c;

        /* renamed from: d, reason: collision with root package name */
        private final SparseArray<w.c> f13802d = new SparseArray<>();

        /* renamed from: e, reason: collision with root package name */
        private final SparseArray<w.b> f13803e = new SparseArray<>();

        /* renamed from: f, reason: collision with root package name */
        private final p2.b0 f13804f;

        /* renamed from: g, reason: collision with root package name */
        private byte[] f13805g;

        /* renamed from: h, reason: collision with root package name */
        private int f13806h;

        /* renamed from: i, reason: collision with root package name */
        private int f13807i;

        /* renamed from: j, reason: collision with root package name */
        private long f13808j;

        /* renamed from: k, reason: collision with root package name */
        private boolean f13809k;

        /* renamed from: l, reason: collision with root package name */
        private long f13810l;

        /* renamed from: m, reason: collision with root package name */
        private a f13811m;

        /* renamed from: n, reason: collision with root package name */
        private a f13812n;

        /* renamed from: o, reason: collision with root package name */
        private boolean f13813o;

        /* renamed from: p, reason: collision with root package name */
        private long f13814p;

        /* renamed from: q, reason: collision with root package name */
        private long f13815q;

        /* renamed from: r, reason: collision with root package name */
        private boolean f13816r;

        private static final class a {

            /* renamed from: a, reason: collision with root package name */
            private boolean f13817a;

            /* renamed from: b, reason: collision with root package name */
            private boolean f13818b;

            /* renamed from: c, reason: collision with root package name */
            private w.c f13819c;

            /* renamed from: d, reason: collision with root package name */
            private int f13820d;

            /* renamed from: e, reason: collision with root package name */
            private int f13821e;

            /* renamed from: f, reason: collision with root package name */
            private int f13822f;

            /* renamed from: g, reason: collision with root package name */
            private int f13823g;

            /* renamed from: h, reason: collision with root package name */
            private boolean f13824h;

            /* renamed from: i, reason: collision with root package name */
            private boolean f13825i;

            /* renamed from: j, reason: collision with root package name */
            private boolean f13826j;

            /* renamed from: k, reason: collision with root package name */
            private boolean f13827k;

            /* renamed from: l, reason: collision with root package name */
            private int f13828l;

            /* renamed from: m, reason: collision with root package name */
            private int f13829m;

            /* renamed from: n, reason: collision with root package name */
            private int f13830n;

            /* renamed from: o, reason: collision with root package name */
            private int f13831o;

            /* renamed from: p, reason: collision with root package name */
            private int f13832p;

            private a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public boolean c(a aVar) {
                int i8;
                int i9;
                int i10;
                boolean z8;
                if (!this.f13817a) {
                    return false;
                }
                if (!aVar.f13817a) {
                    return true;
                }
                w.c cVar = (w.c) p2.a.h(this.f13819c);
                w.c cVar2 = (w.c) p2.a.h(aVar.f13819c);
                return (this.f13822f == aVar.f13822f && this.f13823g == aVar.f13823g && this.f13824h == aVar.f13824h && (!this.f13825i || !aVar.f13825i || this.f13826j == aVar.f13826j) && (((i8 = this.f13820d) == (i9 = aVar.f13820d) || (i8 != 0 && i9 != 0)) && (((i10 = cVar.f15928l) != 0 || cVar2.f15928l != 0 || (this.f13829m == aVar.f13829m && this.f13830n == aVar.f13830n)) && ((i10 != 1 || cVar2.f15928l != 1 || (this.f13831o == aVar.f13831o && this.f13832p == aVar.f13832p)) && (z8 = this.f13827k) == aVar.f13827k && (!z8 || this.f13828l == aVar.f13828l))))) ? false : true;
            }

            public void b() {
                this.f13818b = false;
                this.f13817a = false;
            }

            public boolean d() {
                int i8;
                return this.f13818b && ((i8 = this.f13821e) == 7 || i8 == 2);
            }

            public void e(w.c cVar, int i8, int i9, int i10, int i11, boolean z8, boolean z9, boolean z10, boolean z11, int i12, int i13, int i14, int i15, int i16) {
                this.f13819c = cVar;
                this.f13820d = i8;
                this.f13821e = i9;
                this.f13822f = i10;
                this.f13823g = i11;
                this.f13824h = z8;
                this.f13825i = z9;
                this.f13826j = z10;
                this.f13827k = z11;
                this.f13828l = i12;
                this.f13829m = i13;
                this.f13830n = i14;
                this.f13831o = i15;
                this.f13832p = i16;
                this.f13817a = true;
                this.f13818b = true;
            }

            public void f(int i8) {
                this.f13821e = i8;
                this.f13818b = true;
            }
        }

        public b(a1.e0 e0Var, boolean z8, boolean z9) {
            this.f13799a = e0Var;
            this.f13800b = z8;
            this.f13801c = z9;
            this.f13811m = new a();
            this.f13812n = new a();
            byte[] bArr = new byte[128];
            this.f13805g = bArr;
            this.f13804f = new p2.b0(bArr, 0, 0);
            g();
        }

        private void d(int i8) {
            long j8 = this.f13815q;
            if (j8 == -9223372036854775807L) {
                return;
            }
            boolean z8 = this.f13816r;
            this.f13799a.f(j8, z8 ? 1 : 0, (int) (this.f13808j - this.f13814p), i8, null);
        }

        /* JADX WARN: Removed duplicated region for block: B:53:0x00ff  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x0102  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x0106  */
        /* JADX WARN: Removed duplicated region for block: B:60:0x0118  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x011e  */
        /* JADX WARN: Removed duplicated region for block: B:74:0x014e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void a(byte[] r24, int r25, int r26) {
            /*
                Method dump skipped, instructions count: 408
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: k1.p.b.a(byte[], int, int):void");
        }

        public boolean b(long j8, int i8, boolean z8, boolean z9) {
            boolean z10 = false;
            if (this.f13807i == 9 || (this.f13801c && this.f13812n.c(this.f13811m))) {
                if (z8 && this.f13813o) {
                    d(i8 + ((int) (j8 - this.f13808j)));
                }
                this.f13814p = this.f13808j;
                this.f13815q = this.f13810l;
                this.f13816r = false;
                this.f13813o = true;
            }
            if (this.f13800b) {
                z9 = this.f13812n.d();
            }
            boolean z11 = this.f13816r;
            int i9 = this.f13807i;
            if (i9 == 5 || (z9 && i9 == 1)) {
                z10 = true;
            }
            boolean z12 = z11 | z10;
            this.f13816r = z12;
            return z12;
        }

        public boolean c() {
            return this.f13801c;
        }

        public void e(w.b bVar) {
            this.f13803e.append(bVar.f15914a, bVar);
        }

        public void f(w.c cVar) {
            this.f13802d.append(cVar.f15920d, cVar);
        }

        public void g() {
            this.f13809k = false;
            this.f13813o = false;
            this.f13812n.b();
        }

        public void h(long j8, int i8, long j9) {
            this.f13807i = i8;
            this.f13810l = j9;
            this.f13808j = j8;
            if (!this.f13800b || i8 != 1) {
                if (!this.f13801c) {
                    return;
                }
                if (i8 != 5 && i8 != 1 && i8 != 2) {
                    return;
                }
            }
            a aVar = this.f13811m;
            this.f13811m = this.f13812n;
            this.f13812n = aVar;
            aVar.b();
            this.f13806h = 0;
            this.f13809k = true;
        }
    }

    public p(d0 d0Var, boolean z8, boolean z9) {
        this.f13784a = d0Var;
        this.f13785b = z8;
        this.f13786c = z9;
    }

    private void a() {
        p2.a.h(this.f13793j);
        m0.j(this.f13794k);
    }

    private void g(long j8, int i8, int i9, long j9) {
        u uVar;
        if (!this.f13795l || this.f13794k.c()) {
            this.f13787d.b(i9);
            this.f13788e.b(i9);
            if (this.f13795l) {
                if (this.f13787d.c()) {
                    u uVar2 = this.f13787d;
                    this.f13794k.f(p2.w.l(uVar2.f13902d, 3, uVar2.f13903e));
                    uVar = this.f13787d;
                } else if (this.f13788e.c()) {
                    u uVar3 = this.f13788e;
                    this.f13794k.e(p2.w.j(uVar3.f13902d, 3, uVar3.f13903e));
                    uVar = this.f13788e;
                }
            } else if (this.f13787d.c() && this.f13788e.c()) {
                ArrayList arrayList = new ArrayList();
                u uVar4 = this.f13787d;
                arrayList.add(Arrays.copyOf(uVar4.f13902d, uVar4.f13903e));
                u uVar5 = this.f13788e;
                arrayList.add(Arrays.copyOf(uVar5.f13902d, uVar5.f13903e));
                u uVar6 = this.f13787d;
                w.c cVarL = p2.w.l(uVar6.f13902d, 3, uVar6.f13903e);
                u uVar7 = this.f13788e;
                w.b bVarJ = p2.w.j(uVar7.f13902d, 3, uVar7.f13903e);
                this.f13793j.b(new r1.b().S(this.f13792i).e0("video/avc").I(p2.e.a(cVarL.f15917a, cVarL.f15918b, cVarL.f15919c)).j0(cVarL.f15922f).Q(cVarL.f15923g).a0(cVarL.f15924h).T(arrayList).E());
                this.f13795l = true;
                this.f13794k.f(cVarL);
                this.f13794k.e(bVarJ);
                this.f13787d.d();
                uVar = this.f13788e;
            }
            uVar.d();
        }
        if (this.f13789f.b(i9)) {
            u uVar8 = this.f13789f;
            this.f13798o.M(this.f13789f.f13902d, p2.w.q(uVar8.f13902d, uVar8.f13903e));
            this.f13798o.O(4);
            this.f13784a.a(j9, this.f13798o);
        }
        if (this.f13794k.b(j8, i8, this.f13795l, this.f13797n)) {
            this.f13797n = false;
        }
    }

    private void h(byte[] bArr, int i8, int i9) {
        if (!this.f13795l || this.f13794k.c()) {
            this.f13787d.a(bArr, i8, i9);
            this.f13788e.a(bArr, i8, i9);
        }
        this.f13789f.a(bArr, i8, i9);
        this.f13794k.a(bArr, i8, i9);
    }

    private void i(long j8, int i8, long j9) {
        if (!this.f13795l || this.f13794k.c()) {
            this.f13787d.e(i8);
            this.f13788e.e(i8);
        }
        this.f13789f.e(i8);
        this.f13794k.h(j8, i8, j9);
    }

    @Override // k1.m
    public void b() {
        this.f13790g = 0L;
        this.f13797n = false;
        this.f13796m = -9223372036854775807L;
        p2.w.a(this.f13791h);
        this.f13787d.d();
        this.f13788e.d();
        this.f13789f.d();
        b bVar = this.f13794k;
        if (bVar != null) {
            bVar.g();
        }
    }

    @Override // k1.m
    public void c(p2.a0 a0Var) {
        a();
        int iE = a0Var.e();
        int iF = a0Var.f();
        byte[] bArrD = a0Var.d();
        this.f13790g += a0Var.a();
        this.f13793j.d(a0Var, a0Var.a());
        while (true) {
            int iC = p2.w.c(bArrD, iE, iF, this.f13791h);
            if (iC == iF) {
                h(bArrD, iE, iF);
                return;
            }
            int iF2 = p2.w.f(bArrD, iC);
            int i8 = iC - iE;
            if (i8 > 0) {
                h(bArrD, iE, iC);
            }
            int i9 = iF - iC;
            long j8 = this.f13790g - i9;
            g(j8, i9, i8 < 0 ? -i8 : 0, this.f13796m);
            i(j8, iF2, this.f13796m);
            iE = iC + 3;
        }
    }

    @Override // k1.m
    public void d() {
    }

    @Override // k1.m
    public void e(a1.n nVar, i0.d dVar) {
        dVar.a();
        this.f13792i = dVar.b();
        a1.e0 e0VarD = nVar.d(dVar.c(), 2);
        this.f13793j = e0VarD;
        this.f13794k = new b(e0VarD, this.f13785b, this.f13786c);
        this.f13784a.b(nVar, dVar);
    }

    @Override // k1.m
    public void f(long j8, int i8) {
        if (j8 != -9223372036854775807L) {
            this.f13796m = j8;
        }
        this.f13797n |= (i8 & 2) != 0;
    }
}
