package i1;

import java.io.IOException;
import p2.a0;

/* loaded from: classes.dex */
final class q {

    /* renamed from: a, reason: collision with root package name */
    public c f12200a;

    /* renamed from: b, reason: collision with root package name */
    public long f12201b;

    /* renamed from: c, reason: collision with root package name */
    public long f12202c;

    /* renamed from: d, reason: collision with root package name */
    public long f12203d;

    /* renamed from: e, reason: collision with root package name */
    public int f12204e;

    /* renamed from: f, reason: collision with root package name */
    public int f12205f;

    /* renamed from: l, reason: collision with root package name */
    public boolean f12211l;

    /* renamed from: n, reason: collision with root package name */
    public p f12213n;

    /* renamed from: p, reason: collision with root package name */
    public boolean f12215p;

    /* renamed from: q, reason: collision with root package name */
    public long f12216q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f12217r;

    /* renamed from: g, reason: collision with root package name */
    public long[] f12206g = new long[0];

    /* renamed from: h, reason: collision with root package name */
    public int[] f12207h = new int[0];

    /* renamed from: i, reason: collision with root package name */
    public int[] f12208i = new int[0];

    /* renamed from: j, reason: collision with root package name */
    public long[] f12209j = new long[0];

    /* renamed from: k, reason: collision with root package name */
    public boolean[] f12210k = new boolean[0];

    /* renamed from: m, reason: collision with root package name */
    public boolean[] f12212m = new boolean[0];

    /* renamed from: o, reason: collision with root package name */
    public final a0 f12214o = new a0();

    public void a(a1.m mVar) throws IOException {
        mVar.readFully(this.f12214o.d(), 0, this.f12214o.f());
        this.f12214o.O(0);
        this.f12215p = false;
    }

    public void b(a0 a0Var) {
        a0Var.j(this.f12214o.d(), 0, this.f12214o.f());
        this.f12214o.O(0);
        this.f12215p = false;
    }

    public long c(int i8) {
        return this.f12209j[i8];
    }

    public void d(int i8) {
        this.f12214o.K(i8);
        this.f12211l = true;
        this.f12215p = true;
    }

    public void e(int i8, int i9) {
        this.f12204e = i8;
        this.f12205f = i9;
        if (this.f12207h.length < i8) {
            this.f12206g = new long[i8];
            this.f12207h = new int[i8];
        }
        if (this.f12208i.length < i9) {
            int i10 = (i9 * 125) / 100;
            this.f12208i = new int[i10];
            this.f12209j = new long[i10];
            this.f12210k = new boolean[i10];
            this.f12212m = new boolean[i10];
        }
    }

    public void f() {
        this.f12204e = 0;
        this.f12216q = 0L;
        this.f12217r = false;
        this.f12211l = false;
        this.f12215p = false;
        this.f12213n = null;
    }

    public boolean g(int i8) {
        return this.f12211l && this.f12212m[i8];
    }
}
