package x0;

import p2.m0;
import x0.z;

/* loaded from: classes.dex */
public class a0 implements z.d {

    /* renamed from: b, reason: collision with root package name */
    protected final int f18406b;

    /* renamed from: c, reason: collision with root package name */
    protected final int f18407c;

    /* renamed from: d, reason: collision with root package name */
    protected final int f18408d;

    /* renamed from: e, reason: collision with root package name */
    protected final int f18409e;

    /* renamed from: f, reason: collision with root package name */
    protected final int f18410f;

    /* renamed from: g, reason: collision with root package name */
    public final int f18411g;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private int f18412a = 250000;

        /* renamed from: b, reason: collision with root package name */
        private int f18413b = 750000;

        /* renamed from: c, reason: collision with root package name */
        private int f18414c = 4;

        /* renamed from: d, reason: collision with root package name */
        private int f18415d = 250000;

        /* renamed from: e, reason: collision with root package name */
        private int f18416e = 50000000;

        /* renamed from: f, reason: collision with root package name */
        private int f18417f = 2;

        public a0 g() {
            return new a0(this);
        }
    }

    protected a0(a aVar) {
        this.f18406b = aVar.f18412a;
        this.f18407c = aVar.f18413b;
        this.f18408d = aVar.f18414c;
        this.f18409e = aVar.f18415d;
        this.f18410f = aVar.f18416e;
        this.f18411g = aVar.f18417f;
    }

    protected static int b(int i8, int i9, int i10) {
        return u2.d.d(((i8 * i9) * i10) / 1000000);
    }

    protected static int d(int i8) {
        switch (i8) {
            case 5:
                return 80000;
            case 6:
            case 18:
                return 768000;
            case 7:
                return 192000;
            case 8:
                return 2250000;
            case 9:
                return 40000;
            case 10:
                return 100000;
            case 11:
                return 16000;
            case 12:
                return 7000;
            case 13:
            default:
                throw new IllegalArgumentException();
            case 14:
                return 3062500;
            case 15:
                return 8000;
            case 16:
                return 256000;
            case 17:
                return 336000;
        }
    }

    @Override // x0.z.d
    public int a(int i8, int i9, int i10, int i11, int i12, double d8) {
        Double.isNaN(c(i8, i9, i10, i11, i12));
        return (((Math.max(i8, (int) (r2 * d8)) + i11) - 1) / i11) * i11;
    }

    protected int c(int i8, int i9, int i10, int i11, int i12) {
        if (i10 == 0) {
            return g(i8, i12, i11);
        }
        if (i10 == 1) {
            return e(i9);
        }
        if (i10 == 2) {
            return f(i9);
        }
        throw new IllegalArgumentException();
    }

    protected int e(int i8) {
        return u2.d.d((this.f18410f * d(i8)) / 1000000);
    }

    protected int f(int i8) {
        int i9 = this.f18409e;
        if (i8 == 5) {
            i9 *= this.f18411g;
        }
        return u2.d.d((i9 * d(i8)) / 1000000);
    }

    protected int g(int i8, int i9, int i10) {
        return m0.q(i8 * this.f18408d, b(this.f18406b, i9, i10), b(this.f18407c, i9, i10));
    }
}
