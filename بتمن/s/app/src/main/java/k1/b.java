package k1;

import a1.b0;
import android.net.Uri;
import java.io.IOException;
import java.util.Map;
import k1.i0;

/* loaded from: classes.dex */
public final class b implements a1.l {

    /* renamed from: d, reason: collision with root package name */
    public static final a1.r f13584d = new a1.r() { // from class: k1.a
        @Override // a1.r
        public final a1.l[] a() {
            return b.e();
        }

        @Override // a1.r
        public /* synthetic */ a1.l[] b(Uri uri, Map map) {
            return a1.q.a(this, uri, map);
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private final c f13585a = new c();

    /* renamed from: b, reason: collision with root package name */
    private final p2.a0 f13586b = new p2.a0(2786);

    /* renamed from: c, reason: collision with root package name */
    private boolean f13587c;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ a1.l[] e() {
        return new a1.l[]{new b()};
    }

    @Override // a1.l
    public void a() {
    }

    @Override // a1.l
    public void c(long j8, long j9) {
        this.f13587c = false;
        this.f13585a.b();
    }

    @Override // a1.l
    public void d(a1.n nVar) {
        this.f13585a.e(nVar, new i0.d(0, 1));
        nVar.o();
        nVar.j(new b0.b(-9223372036854775807L));
    }

    @Override // a1.l
    public int f(a1.m mVar, a1.a0 a0Var) throws IOException {
        int i8 = mVar.read(this.f13586b.d(), 0, 2786);
        if (i8 == -1) {
            return -1;
        }
        this.f13586b.O(0);
        this.f13586b.N(i8);
        if (!this.f13587c) {
            this.f13585a.f(0L, 4);
            this.f13587c = true;
        }
        this.f13585a.c(this.f13586b);
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0040, code lost:
    
        if ((r4 - r3) < 8192) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0042, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0037, code lost:
    
        r8.k();
        r4 = r4 + 1;
     */
    @Override // a1.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean h(a1.m r8) throws java.io.IOException {
        /*
            r7 = this;
            p2.a0 r0 = new p2.a0
            r1 = 10
            r0.<init>(r1)
            r2 = 0
            r3 = 0
        L9:
            byte[] r4 = r0.d()
            r8.n(r4, r2, r1)
            r0.O(r2)
            int r4 = r0.F()
            r5 = 4801587(0x494433, float:6.728456E-39)
            if (r4 == r5) goto L5f
            r8.k()
            r8.f(r3)
            r4 = r3
        L23:
            r1 = 0
        L24:
            byte[] r5 = r0.d()
            r6 = 6
            r8.n(r5, r2, r6)
            r0.O(r2)
            int r5 = r0.I()
            r6 = 2935(0xb77, float:4.113E-42)
            if (r5 == r6) goto L47
            r8.k()
            int r4 = r4 + 1
            int r1 = r4 - r3
            r5 = 8192(0x2000, float:1.148E-41)
            if (r1 < r5) goto L43
            return r2
        L43:
            r8.f(r4)
            goto L23
        L47:
            r5 = 1
            int r1 = r1 + r5
            r6 = 4
            if (r1 < r6) goto L4d
            return r5
        L4d:
            byte[] r5 = r0.d()
            int r5 = x0.b.f(r5)
            r6 = -1
            if (r5 != r6) goto L59
            return r2
        L59:
            int r5 = r5 + (-6)
            r8.f(r5)
            goto L24
        L5f:
            r4 = 3
            r0.P(r4)
            int r4 = r0.B()
            int r5 = r4 + 10
            int r3 = r3 + r5
            r8.f(r4)
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: k1.b.h(a1.m):boolean");
    }
}
