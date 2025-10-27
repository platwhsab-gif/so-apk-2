package k1;

import a1.b0;
import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.util.Map;
import k1.i0;
import v0.m2;

/* loaded from: classes.dex */
public final class h implements a1.l {

    /* renamed from: m, reason: collision with root package name */
    public static final a1.r f13641m = new a1.r() { // from class: k1.g
        @Override // a1.r
        public final a1.l[] a() {
            return h.j();
        }

        @Override // a1.r
        public /* synthetic */ a1.l[] b(Uri uri, Map map) {
            return a1.q.a(this, uri, map);
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private final int f13642a;

    /* renamed from: b, reason: collision with root package name */
    private final i f13643b;

    /* renamed from: c, reason: collision with root package name */
    private final p2.a0 f13644c;

    /* renamed from: d, reason: collision with root package name */
    private final p2.a0 f13645d;

    /* renamed from: e, reason: collision with root package name */
    private final p2.z f13646e;

    /* renamed from: f, reason: collision with root package name */
    private a1.n f13647f;

    /* renamed from: g, reason: collision with root package name */
    private long f13648g;

    /* renamed from: h, reason: collision with root package name */
    private long f13649h;

    /* renamed from: i, reason: collision with root package name */
    private int f13650i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f13651j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f13652k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f13653l;

    public h() {
        this(0);
    }

    public h(int i8) {
        this.f13642a = (i8 & 2) != 0 ? i8 | 1 : i8;
        this.f13643b = new i(true);
        this.f13644c = new p2.a0(2048);
        this.f13650i = -1;
        this.f13649h = -1L;
        p2.a0 a0Var = new p2.a0(10);
        this.f13645d = a0Var;
        this.f13646e = new p2.z(a0Var.d());
    }

    private void e(a1.m mVar) throws IOException {
        int iH;
        if (this.f13651j) {
            return;
        }
        this.f13650i = -1;
        mVar.k();
        long j8 = 0;
        if (mVar.getPosition() == 0) {
            l(mVar);
        }
        int i8 = 0;
        int i9 = 0;
        do {
            try {
                if (!mVar.d(this.f13645d.d(), 0, 2, true)) {
                    break;
                }
                this.f13645d.O(0);
                if (!i.m(this.f13645d.I())) {
                    break;
                }
                if (!mVar.d(this.f13645d.d(), 0, 4, true)) {
                    break;
                }
                this.f13646e.p(14);
                iH = this.f13646e.h(13);
                if (iH <= 6) {
                    this.f13651j = true;
                    throw m2.a("Malformed ADTS stream", null);
                }
                j8 += iH;
                i9++;
                if (i9 == 1000) {
                    break;
                }
            } catch (EOFException unused) {
            }
        } while (mVar.m(iH - 6, true));
        i8 = i9;
        mVar.k();
        if (i8 > 0) {
            this.f13650i = (int) (j8 / i8);
        } else {
            this.f13650i = -1;
        }
        this.f13651j = true;
    }

    private static int g(int i8, long j8) {
        return (int) (((i8 * 8) * 1000000) / j8);
    }

    private a1.b0 i(long j8, boolean z8) {
        return new a1.e(j8, this.f13649h, g(this.f13650i, this.f13643b.k()), this.f13650i, z8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ a1.l[] j() {
        return new a1.l[]{new h()};
    }

    private void k(long j8, boolean z8) {
        if (this.f13653l) {
            return;
        }
        boolean z9 = (this.f13642a & 1) != 0 && this.f13650i > 0;
        if (z9 && this.f13643b.k() == -9223372036854775807L && !z8) {
            return;
        }
        if (!z9 || this.f13643b.k() == -9223372036854775807L) {
            this.f13647f.j(new b0.b(-9223372036854775807L));
        } else {
            this.f13647f.j(i(j8, (this.f13642a & 2) != 0));
        }
        this.f13653l = true;
    }

    private int l(a1.m mVar) throws IOException {
        int i8 = 0;
        while (true) {
            mVar.n(this.f13645d.d(), 0, 10);
            this.f13645d.O(0);
            if (this.f13645d.F() != 4801587) {
                break;
            }
            this.f13645d.P(3);
            int iB = this.f13645d.B();
            i8 += iB + 10;
            mVar.f(iB);
        }
        mVar.k();
        mVar.f(i8);
        if (this.f13649h == -1) {
            this.f13649h = i8;
        }
        return i8;
    }

    @Override // a1.l
    public void a() {
    }

    @Override // a1.l
    public void c(long j8, long j9) {
        this.f13652k = false;
        this.f13643b.b();
        this.f13648g = j9;
    }

    @Override // a1.l
    public void d(a1.n nVar) {
        this.f13647f = nVar;
        this.f13643b.e(nVar, new i0.d(0, 1));
        nVar.o();
    }

    @Override // a1.l
    public int f(a1.m mVar, a1.a0 a0Var) throws IOException {
        p2.a.h(this.f13647f);
        long jA = mVar.a();
        int i8 = this.f13642a;
        if (((i8 & 2) == 0 && ((i8 & 1) == 0 || jA == -1)) ? false : true) {
            e(mVar);
        }
        int i9 = mVar.read(this.f13644c.d(), 0, 2048);
        boolean z8 = i9 == -1;
        k(jA, z8);
        if (z8) {
            return -1;
        }
        this.f13644c.O(0);
        this.f13644c.N(i9);
        if (!this.f13652k) {
            this.f13643b.f(this.f13648g, 4);
            this.f13652k = true;
        }
        this.f13643b.c(this.f13644c);
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0023  */
    @Override // a1.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean h(a1.m r9) throws java.io.IOException {
        /*
            r8 = this;
            int r0 = r8.l(r9)
            r1 = 0
            r3 = r0
            r2 = 0
            r4 = 0
        L8:
            p2.a0 r5 = r8.f13645d
            byte[] r5 = r5.d()
            r6 = 2
            r9.n(r5, r1, r6)
            p2.a0 r5 = r8.f13645d
            r5.O(r1)
            p2.a0 r5 = r8.f13645d
            int r5 = r5.I()
            boolean r5 = k1.i.m(r5)
            if (r5 != 0) goto L2e
        L23:
            int r3 = r3 + 1
            r9.k()
            r9.f(r3)
            r2 = 0
            r4 = 0
            goto L5a
        L2e:
            r5 = 1
            int r2 = r2 + r5
            r6 = 4
            if (r2 < r6) goto L38
            r7 = 188(0xbc, float:2.63E-43)
            if (r4 <= r7) goto L38
            return r5
        L38:
            p2.a0 r5 = r8.f13645d
            byte[] r5 = r5.d()
            r9.n(r5, r1, r6)
            p2.z r5 = r8.f13646e
            r6 = 14
            r5.p(r6)
            p2.z r5 = r8.f13646e
            r6 = 13
            int r5 = r5.h(r6)
            r6 = 6
            if (r5 > r6) goto L54
            goto L23
        L54:
            int r6 = r5 + (-6)
            r9.f(r6)
            int r4 = r4 + r5
        L5a:
            int r5 = r3 - r0
            r6 = 8192(0x2000, float:1.148E-41)
            if (r5 < r6) goto L8
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: k1.h.h(a1.m):boolean");
    }
}
