package k1;

import a1.b0;
import android.net.Uri;
import android.util.SparseArray;
import java.io.IOException;
import java.util.Map;
import v0.m2;

/* loaded from: classes.dex */
public final class a0 implements a1.l {

    /* renamed from: l, reason: collision with root package name */
    public static final a1.r f13564l = new a1.r() { // from class: k1.z
        @Override // a1.r
        public final a1.l[] a() {
            return a0.e();
        }

        @Override // a1.r
        public /* synthetic */ a1.l[] b(Uri uri, Map map) {
            return a1.q.a(this, uri, map);
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private final p2.i0 f13565a;

    /* renamed from: b, reason: collision with root package name */
    private final SparseArray<a> f13566b;

    /* renamed from: c, reason: collision with root package name */
    private final p2.a0 f13567c;

    /* renamed from: d, reason: collision with root package name */
    private final y f13568d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f13569e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f13570f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f13571g;

    /* renamed from: h, reason: collision with root package name */
    private long f13572h;

    /* renamed from: i, reason: collision with root package name */
    private x f13573i;

    /* renamed from: j, reason: collision with root package name */
    private a1.n f13574j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f13575k;

    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final m f13576a;

        /* renamed from: b, reason: collision with root package name */
        private final p2.i0 f13577b;

        /* renamed from: c, reason: collision with root package name */
        private final p2.z f13578c = new p2.z(new byte[64]);

        /* renamed from: d, reason: collision with root package name */
        private boolean f13579d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f13580e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f13581f;

        /* renamed from: g, reason: collision with root package name */
        private int f13582g;

        /* renamed from: h, reason: collision with root package name */
        private long f13583h;

        public a(m mVar, p2.i0 i0Var) {
            this.f13576a = mVar;
            this.f13577b = i0Var;
        }

        private void b() {
            this.f13578c.r(8);
            this.f13579d = this.f13578c.g();
            this.f13580e = this.f13578c.g();
            this.f13578c.r(6);
            this.f13582g = this.f13578c.h(8);
        }

        private void c() {
            this.f13583h = 0L;
            if (this.f13579d) {
                this.f13578c.r(4);
                this.f13578c.r(1);
                this.f13578c.r(1);
                long jH = (this.f13578c.h(3) << 30) | (this.f13578c.h(15) << 15) | this.f13578c.h(15);
                this.f13578c.r(1);
                if (!this.f13581f && this.f13580e) {
                    this.f13578c.r(4);
                    this.f13578c.r(1);
                    this.f13578c.r(1);
                    this.f13578c.r(1);
                    this.f13577b.b((this.f13578c.h(3) << 30) | (this.f13578c.h(15) << 15) | this.f13578c.h(15));
                    this.f13581f = true;
                }
                this.f13583h = this.f13577b.b(jH);
            }
        }

        public void a(p2.a0 a0Var) throws m2 {
            a0Var.j(this.f13578c.f15940a, 0, 3);
            this.f13578c.p(0);
            b();
            a0Var.j(this.f13578c.f15940a, 0, this.f13582g);
            this.f13578c.p(0);
            c();
            this.f13576a.f(this.f13583h, 4);
            this.f13576a.c(a0Var);
            this.f13576a.d();
        }

        public void d() {
            this.f13581f = false;
            this.f13576a.b();
        }
    }

    public a0() {
        this(new p2.i0(0L));
    }

    public a0(p2.i0 i0Var) {
        this.f13565a = i0Var;
        this.f13567c = new p2.a0(4096);
        this.f13566b = new SparseArray<>();
        this.f13568d = new y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ a1.l[] e() {
        return new a1.l[]{new a0()};
    }

    private void g(long j8) {
        a1.n nVar;
        a1.b0 bVar;
        if (this.f13575k) {
            return;
        }
        this.f13575k = true;
        if (this.f13568d.c() != -9223372036854775807L) {
            x xVar = new x(this.f13568d.d(), this.f13568d.c(), j8);
            this.f13573i = xVar;
            nVar = this.f13574j;
            bVar = xVar.b();
        } else {
            nVar = this.f13574j;
            bVar = new b0.b(this.f13568d.c());
        }
        nVar.j(bVar);
    }

    @Override // a1.l
    public void a() {
    }

    @Override // a1.l
    public void c(long j8, long j9) {
        boolean z8 = this.f13565a.e() == -9223372036854775807L;
        if (!z8) {
            long jC = this.f13565a.c();
            z8 = (jC == -9223372036854775807L || jC == 0 || jC == j9) ? false : true;
        }
        if (z8) {
            this.f13565a.g(j9);
        }
        x xVar = this.f13573i;
        if (xVar != null) {
            xVar.h(j9);
        }
        for (int i8 = 0; i8 < this.f13566b.size(); i8++) {
            this.f13566b.valueAt(i8).d();
        }
    }

    @Override // a1.l
    public void d(a1.n nVar) {
        this.f13574j = nVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00fa  */
    @Override // a1.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int f(a1.m r11, a1.a0 r12) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 367
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k1.a0.f(a1.m, a1.a0):int");
    }

    @Override // a1.l
    public boolean h(a1.m mVar) throws IOException {
        byte[] bArr = new byte[14];
        mVar.n(bArr, 0, 14);
        if (442 != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        mVar.f(bArr[13] & 7);
        mVar.n(bArr, 0, 3);
        return 1 == ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255));
    }
}
