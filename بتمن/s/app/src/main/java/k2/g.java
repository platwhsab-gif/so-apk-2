package k2;

import android.text.Layout;

/* loaded from: classes.dex */
final class g {

    /* renamed from: a, reason: collision with root package name */
    private String f13978a;

    /* renamed from: b, reason: collision with root package name */
    private int f13979b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f13980c;

    /* renamed from: d, reason: collision with root package name */
    private int f13981d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f13982e;

    /* renamed from: k, reason: collision with root package name */
    private float f13988k;

    /* renamed from: l, reason: collision with root package name */
    private String f13989l;

    /* renamed from: o, reason: collision with root package name */
    private Layout.Alignment f13992o;

    /* renamed from: p, reason: collision with root package name */
    private Layout.Alignment f13993p;

    /* renamed from: r, reason: collision with root package name */
    private b f13995r;

    /* renamed from: f, reason: collision with root package name */
    private int f13983f = -1;

    /* renamed from: g, reason: collision with root package name */
    private int f13984g = -1;

    /* renamed from: h, reason: collision with root package name */
    private int f13985h = -1;

    /* renamed from: i, reason: collision with root package name */
    private int f13986i = -1;

    /* renamed from: j, reason: collision with root package name */
    private int f13987j = -1;

    /* renamed from: m, reason: collision with root package name */
    private int f13990m = -1;

    /* renamed from: n, reason: collision with root package name */
    private int f13991n = -1;

    /* renamed from: q, reason: collision with root package name */
    private int f13994q = -1;

    /* renamed from: s, reason: collision with root package name */
    private float f13996s = Float.MAX_VALUE;

    private g r(g gVar, boolean z8) {
        int i8;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (gVar != null) {
            if (!this.f13980c && gVar.f13980c) {
                w(gVar.f13979b);
            }
            if (this.f13985h == -1) {
                this.f13985h = gVar.f13985h;
            }
            if (this.f13986i == -1) {
                this.f13986i = gVar.f13986i;
            }
            if (this.f13978a == null && (str = gVar.f13978a) != null) {
                this.f13978a = str;
            }
            if (this.f13983f == -1) {
                this.f13983f = gVar.f13983f;
            }
            if (this.f13984g == -1) {
                this.f13984g = gVar.f13984g;
            }
            if (this.f13991n == -1) {
                this.f13991n = gVar.f13991n;
            }
            if (this.f13992o == null && (alignment2 = gVar.f13992o) != null) {
                this.f13992o = alignment2;
            }
            if (this.f13993p == null && (alignment = gVar.f13993p) != null) {
                this.f13993p = alignment;
            }
            if (this.f13994q == -1) {
                this.f13994q = gVar.f13994q;
            }
            if (this.f13987j == -1) {
                this.f13987j = gVar.f13987j;
                this.f13988k = gVar.f13988k;
            }
            if (this.f13995r == null) {
                this.f13995r = gVar.f13995r;
            }
            if (this.f13996s == Float.MAX_VALUE) {
                this.f13996s = gVar.f13996s;
            }
            if (z8 && !this.f13982e && gVar.f13982e) {
                u(gVar.f13981d);
            }
            if (z8 && this.f13990m == -1 && (i8 = gVar.f13990m) != -1) {
                this.f13990m = i8;
            }
        }
        return this;
    }

    public g A(String str) {
        this.f13989l = str;
        return this;
    }

    public g B(boolean z8) {
        this.f13986i = z8 ? 1 : 0;
        return this;
    }

    public g C(boolean z8) {
        this.f13983f = z8 ? 1 : 0;
        return this;
    }

    public g D(Layout.Alignment alignment) {
        this.f13993p = alignment;
        return this;
    }

    public g E(int i8) {
        this.f13991n = i8;
        return this;
    }

    public g F(int i8) {
        this.f13990m = i8;
        return this;
    }

    public g G(float f8) {
        this.f13996s = f8;
        return this;
    }

    public g H(Layout.Alignment alignment) {
        this.f13992o = alignment;
        return this;
    }

    public g I(boolean z8) {
        this.f13994q = z8 ? 1 : 0;
        return this;
    }

    public g J(b bVar) {
        this.f13995r = bVar;
        return this;
    }

    public g K(boolean z8) {
        this.f13984g = z8 ? 1 : 0;
        return this;
    }

    public g a(g gVar) {
        return r(gVar, true);
    }

    public int b() {
        if (this.f13982e) {
            return this.f13981d;
        }
        throw new IllegalStateException("Background color has not been defined.");
    }

    public int c() {
        if (this.f13980c) {
            return this.f13979b;
        }
        throw new IllegalStateException("Font color has not been defined.");
    }

    public String d() {
        return this.f13978a;
    }

    public float e() {
        return this.f13988k;
    }

    public int f() {
        return this.f13987j;
    }

    public String g() {
        return this.f13989l;
    }

    public Layout.Alignment h() {
        return this.f13993p;
    }

    public int i() {
        return this.f13991n;
    }

    public int j() {
        return this.f13990m;
    }

    public float k() {
        return this.f13996s;
    }

    public int l() {
        int i8 = this.f13985h;
        if (i8 == -1 && this.f13986i == -1) {
            return -1;
        }
        return (i8 == 1 ? 1 : 0) | (this.f13986i == 1 ? 2 : 0);
    }

    public Layout.Alignment m() {
        return this.f13992o;
    }

    public boolean n() {
        return this.f13994q == 1;
    }

    public b o() {
        return this.f13995r;
    }

    public boolean p() {
        return this.f13982e;
    }

    public boolean q() {
        return this.f13980c;
    }

    public boolean s() {
        return this.f13983f == 1;
    }

    public boolean t() {
        return this.f13984g == 1;
    }

    public g u(int i8) {
        this.f13981d = i8;
        this.f13982e = true;
        return this;
    }

    public g v(boolean z8) {
        this.f13985h = z8 ? 1 : 0;
        return this;
    }

    public g w(int i8) {
        this.f13979b = i8;
        this.f13980c = true;
        return this;
    }

    public g x(String str) {
        this.f13978a = str;
        return this;
    }

    public g y(float f8) {
        this.f13988k = f8;
        return this;
    }

    public g z(int i8) {
        this.f13987j = i8;
        return this;
    }
}
