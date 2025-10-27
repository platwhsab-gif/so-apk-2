package androidx.appcompat.widget;

/* loaded from: classes.dex */
class o0 {

    /* renamed from: a, reason: collision with root package name */
    private int f1454a = 0;

    /* renamed from: b, reason: collision with root package name */
    private int f1455b = 0;

    /* renamed from: c, reason: collision with root package name */
    private int f1456c = Integer.MIN_VALUE;

    /* renamed from: d, reason: collision with root package name */
    private int f1457d = Integer.MIN_VALUE;

    /* renamed from: e, reason: collision with root package name */
    private int f1458e = 0;

    /* renamed from: f, reason: collision with root package name */
    private int f1459f = 0;

    /* renamed from: g, reason: collision with root package name */
    private boolean f1460g = false;

    /* renamed from: h, reason: collision with root package name */
    private boolean f1461h = false;

    o0() {
    }

    public int a() {
        return this.f1460g ? this.f1454a : this.f1455b;
    }

    public int b() {
        return this.f1454a;
    }

    public int c() {
        return this.f1455b;
    }

    public int d() {
        return this.f1460g ? this.f1455b : this.f1454a;
    }

    public void e(int i8, int i9) {
        this.f1461h = false;
        if (i8 != Integer.MIN_VALUE) {
            this.f1458e = i8;
            this.f1454a = i8;
        }
        if (i9 != Integer.MIN_VALUE) {
            this.f1459f = i9;
            this.f1455b = i9;
        }
    }

    public void f(boolean z8) {
        int i8;
        if (z8 == this.f1460g) {
            return;
        }
        this.f1460g = z8;
        if (this.f1461h) {
            if (z8) {
                int i9 = this.f1457d;
                if (i9 == Integer.MIN_VALUE) {
                    i9 = this.f1458e;
                }
                this.f1454a = i9;
                i8 = this.f1456c;
                if (i8 == Integer.MIN_VALUE) {
                }
            } else {
                int i10 = this.f1456c;
                if (i10 == Integer.MIN_VALUE) {
                    i10 = this.f1458e;
                }
                this.f1454a = i10;
                i8 = this.f1457d;
                if (i8 == Integer.MIN_VALUE) {
                }
            }
            this.f1455b = i8;
        }
        this.f1454a = this.f1458e;
        i8 = this.f1459f;
        this.f1455b = i8;
    }

    public void g(int i8, int i9) {
        this.f1456c = i8;
        this.f1457d = i9;
        this.f1461h = true;
        if (this.f1460g) {
            if (i9 != Integer.MIN_VALUE) {
                this.f1454a = i9;
            }
            if (i8 != Integer.MIN_VALUE) {
                this.f1455b = i8;
                return;
            }
            return;
        }
        if (i8 != Integer.MIN_VALUE) {
            this.f1454a = i8;
        }
        if (i9 != Integer.MIN_VALUE) {
            this.f1455b = i9;
        }
    }
}
