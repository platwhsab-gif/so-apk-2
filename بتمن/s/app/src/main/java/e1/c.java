package e1;

import a1.b0;
import a1.l;
import a1.m;
import a1.n;
import a1.q;
import a1.r;
import android.net.Uri;
import java.io.IOException;
import java.util.Map;
import p2.a0;

/* loaded from: classes.dex */
public final class c implements l {

    /* renamed from: q, reason: collision with root package name */
    public static final r f11238q = new r() { // from class: e1.b
        @Override // a1.r
        public final l[] a() {
            return c.i();
        }

        @Override // a1.r
        public /* synthetic */ l[] b(Uri uri, Map map) {
            return q.a(this, uri, map);
        }
    };

    /* renamed from: f, reason: collision with root package name */
    private n f11244f;

    /* renamed from: h, reason: collision with root package name */
    private boolean f11246h;

    /* renamed from: i, reason: collision with root package name */
    private long f11247i;

    /* renamed from: j, reason: collision with root package name */
    private int f11248j;

    /* renamed from: k, reason: collision with root package name */
    private int f11249k;

    /* renamed from: l, reason: collision with root package name */
    private int f11250l;

    /* renamed from: m, reason: collision with root package name */
    private long f11251m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f11252n;

    /* renamed from: o, reason: collision with root package name */
    private a f11253o;

    /* renamed from: p, reason: collision with root package name */
    private f f11254p;

    /* renamed from: a, reason: collision with root package name */
    private final a0 f11239a = new a0(4);

    /* renamed from: b, reason: collision with root package name */
    private final a0 f11240b = new a0(9);

    /* renamed from: c, reason: collision with root package name */
    private final a0 f11241c = new a0(11);

    /* renamed from: d, reason: collision with root package name */
    private final a0 f11242d = new a0();

    /* renamed from: e, reason: collision with root package name */
    private final d f11243e = new d();

    /* renamed from: g, reason: collision with root package name */
    private int f11245g = 1;

    private void e() {
        if (this.f11252n) {
            return;
        }
        this.f11244f.j(new b0.b(-9223372036854775807L));
        this.f11252n = true;
    }

    private long g() {
        if (this.f11246h) {
            return this.f11247i + this.f11251m;
        }
        if (this.f11243e.d() == -9223372036854775807L) {
            return 0L;
        }
        return this.f11251m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ l[] i() {
        return new l[]{new c()};
    }

    private a0 j(m mVar) throws IOException {
        if (this.f11250l > this.f11242d.b()) {
            a0 a0Var = this.f11242d;
            a0Var.M(new byte[Math.max(a0Var.b() * 2, this.f11250l)], 0);
        } else {
            this.f11242d.O(0);
        }
        this.f11242d.N(this.f11250l);
        mVar.readFully(this.f11242d.d(), 0, this.f11250l);
        return this.f11242d;
    }

    private boolean k(m mVar) throws IOException {
        if (!mVar.b(this.f11240b.d(), 0, 9, true)) {
            return false;
        }
        this.f11240b.O(0);
        this.f11240b.P(4);
        int iC = this.f11240b.C();
        boolean z8 = (iC & 4) != 0;
        boolean z9 = (iC & 1) != 0;
        if (z8 && this.f11253o == null) {
            this.f11253o = new a(this.f11244f.d(8, 1));
        }
        if (z9 && this.f11254p == null) {
            this.f11254p = new f(this.f11244f.d(9, 2));
        }
        this.f11244f.o();
        this.f11248j = (this.f11240b.m() - 9) + 4;
        this.f11245g = 2;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0071 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean l(a1.m r10) throws java.io.IOException {
        /*
            r9 = this;
            long r0 = r9.g()
            int r2 = r9.f11249k
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5 = 0
            r6 = 1
            r7 = 8
            if (r2 != r7) goto L24
            e1.a r7 = r9.f11253o
            if (r7 == 0) goto L24
            r9.e()
            e1.a r2 = r9.f11253o
        L1a:
            p2.a0 r10 = r9.j(r10)
            boolean r5 = r2.a(r10, r0)
        L22:
            r10 = 1
            goto L6d
        L24:
            r7 = 9
            if (r2 != r7) goto L32
            e1.f r7 = r9.f11254p
            if (r7 == 0) goto L32
            r9.e()
            e1.f r2 = r9.f11254p
            goto L1a
        L32:
            r7 = 18
            if (r2 != r7) goto L67
            boolean r2 = r9.f11252n
            if (r2 != 0) goto L67
            e1.d r2 = r9.f11243e
            p2.a0 r10 = r9.j(r10)
            boolean r5 = r2.a(r10, r0)
            e1.d r10 = r9.f11243e
            long r0 = r10.d()
            int r10 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r10 == 0) goto L22
            a1.n r10 = r9.f11244f
            a1.z r2 = new a1.z
            e1.d r7 = r9.f11243e
            long[] r7 = r7.e()
            e1.d r8 = r9.f11243e
            long[] r8 = r8.f()
            r2.<init>(r7, r8, r0)
            r10.j(r2)
            r9.f11252n = r6
            goto L22
        L67:
            int r0 = r9.f11250l
            r10.l(r0)
            r10 = 0
        L6d:
            boolean r0 = r9.f11246h
            if (r0 != 0) goto L87
            if (r5 == 0) goto L87
            r9.f11246h = r6
            e1.d r0 = r9.f11243e
            long r0 = r0.d()
            int r2 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r2 != 0) goto L83
            long r0 = r9.f11251m
            long r0 = -r0
            goto L85
        L83:
            r0 = 0
        L85:
            r9.f11247i = r0
        L87:
            r0 = 4
            r9.f11248j = r0
            r0 = 2
            r9.f11245g = r0
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: e1.c.l(a1.m):boolean");
    }

    private boolean m(m mVar) throws IOException {
        if (!mVar.b(this.f11241c.d(), 0, 11, true)) {
            return false;
        }
        this.f11241c.O(0);
        this.f11249k = this.f11241c.C();
        this.f11250l = this.f11241c.F();
        this.f11251m = this.f11241c.F();
        this.f11251m = ((this.f11241c.C() << 24) | this.f11251m) * 1000;
        this.f11241c.P(3);
        this.f11245g = 4;
        return true;
    }

    private void n(m mVar) throws IOException {
        mVar.l(this.f11248j);
        this.f11248j = 0;
        this.f11245g = 3;
    }

    @Override // a1.l
    public void a() {
    }

    @Override // a1.l
    public void c(long j8, long j9) {
        if (j8 == 0) {
            this.f11245g = 1;
            this.f11246h = false;
        } else {
            this.f11245g = 3;
        }
        this.f11248j = 0;
    }

    @Override // a1.l
    public void d(n nVar) {
        this.f11244f = nVar;
    }

    @Override // a1.l
    public int f(m mVar, a1.a0 a0Var) throws IOException {
        p2.a.h(this.f11244f);
        while (true) {
            int i8 = this.f11245g;
            if (i8 != 1) {
                if (i8 == 2) {
                    n(mVar);
                } else if (i8 != 3) {
                    if (i8 != 4) {
                        throw new IllegalStateException();
                    }
                    if (l(mVar)) {
                        return 0;
                    }
                } else if (!m(mVar)) {
                    return -1;
                }
            } else if (!k(mVar)) {
                return -1;
            }
        }
    }

    @Override // a1.l
    public boolean h(m mVar) throws IOException {
        mVar.n(this.f11239a.d(), 0, 3);
        this.f11239a.O(0);
        if (this.f11239a.F() != 4607062) {
            return false;
        }
        mVar.n(this.f11239a.d(), 0, 2);
        this.f11239a.O(0);
        if ((this.f11239a.I() & 250) != 0) {
            return false;
        }
        mVar.n(this.f11239a.d(), 0, 4);
        this.f11239a.O(0);
        int iM = this.f11239a.m();
        mVar.k();
        mVar.f(iM);
        mVar.n(this.f11239a.d(), 0, 4);
        this.f11239a.O(0);
        return this.f11239a.m() == 0;
    }
}
