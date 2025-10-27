package k1;

import a1.b0;
import android.net.Uri;
import java.io.IOException;
import java.util.Map;
import k1.i0;

/* loaded from: classes.dex */
public final class e implements a1.l {

    /* renamed from: d, reason: collision with root package name */
    public static final a1.r f13609d = new a1.r() { // from class: k1.d
        @Override // a1.r
        public final a1.l[] a() {
            return e.e();
        }

        @Override // a1.r
        public /* synthetic */ a1.l[] b(Uri uri, Map map) {
            return a1.q.a(this, uri, map);
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private final f f13610a = new f();

    /* renamed from: b, reason: collision with root package name */
    private final p2.a0 f13611b = new p2.a0(16384);

    /* renamed from: c, reason: collision with root package name */
    private boolean f13612c;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ a1.l[] e() {
        return new a1.l[]{new e()};
    }

    @Override // a1.l
    public void a() {
    }

    @Override // a1.l
    public void c(long j8, long j9) {
        this.f13612c = false;
        this.f13610a.b();
    }

    @Override // a1.l
    public void d(a1.n nVar) {
        this.f13610a.e(nVar, new i0.d(0, 1));
        nVar.o();
        nVar.j(new b0.b(-9223372036854775807L));
    }

    @Override // a1.l
    public int f(a1.m mVar, a1.a0 a0Var) throws IOException {
        int i8 = mVar.read(this.f13611b.d(), 0, 16384);
        if (i8 == -1) {
            return -1;
        }
        this.f13611b.O(0);
        this.f13611b.N(i8);
        if (!this.f13612c) {
            this.f13610a.f(0L, 4);
            this.f13612c = true;
        }
        this.f13610a.c(this.f13611b);
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003d, code lost:
    
        r9.k();
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0046, code lost:
    
        if ((r4 - r3) < 8192) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0048, code lost:
    
        return false;
     */
    @Override // a1.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean h(a1.m r9) throws java.io.IOException {
        /*
            r8 = this;
            p2.a0 r0 = new p2.a0
            r1 = 10
            r0.<init>(r1)
            r2 = 0
            r3 = 0
        L9:
            byte[] r4 = r0.d()
            r9.n(r4, r2, r1)
            r0.O(r2)
            int r4 = r0.F()
            r5 = 4801587(0x494433, float:6.728456E-39)
            if (r4 == r5) goto L65
            r9.k()
            r9.f(r3)
            r4 = r3
        L23:
            r1 = 0
        L24:
            byte[] r5 = r0.d()
            r6 = 7
            r9.n(r5, r2, r6)
            r0.O(r2)
            int r5 = r0.I()
            r6 = 44096(0xac40, float:6.1792E-41)
            if (r5 == r6) goto L4d
            r6 = 44097(0xac41, float:6.1793E-41)
            if (r5 == r6) goto L4d
            r9.k()
            int r4 = r4 + 1
            int r1 = r4 - r3
            r5 = 8192(0x2000, float:1.148E-41)
            if (r1 < r5) goto L49
            return r2
        L49:
            r9.f(r4)
            goto L23
        L4d:
            r6 = 1
            int r1 = r1 + r6
            r7 = 4
            if (r1 < r7) goto L53
            return r6
        L53:
            byte[] r6 = r0.d()
            int r5 = x0.c.e(r6, r5)
            r6 = -1
            if (r5 != r6) goto L5f
            return r2
        L5f:
            int r5 = r5 + (-7)
            r9.f(r5)
            goto L24
        L65:
            r4 = 3
            r0.P(r4)
            int r4 = r0.B()
            int r5 = r4 + 10
            int r3 = r3 + r5
            r9.f(r4)
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: k1.e.h(a1.m):boolean");
    }
}
