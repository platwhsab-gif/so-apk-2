package v0;

import android.os.SystemClock;
import v0.z1;

/* loaded from: classes.dex */
public final class k implements w1 {

    /* renamed from: a, reason: collision with root package name */
    private final float f17331a;

    /* renamed from: b, reason: collision with root package name */
    private final float f17332b;

    /* renamed from: c, reason: collision with root package name */
    private final long f17333c;

    /* renamed from: d, reason: collision with root package name */
    private final float f17334d;

    /* renamed from: e, reason: collision with root package name */
    private final long f17335e;

    /* renamed from: f, reason: collision with root package name */
    private final long f17336f;

    /* renamed from: g, reason: collision with root package name */
    private final float f17337g;

    /* renamed from: h, reason: collision with root package name */
    private long f17338h;

    /* renamed from: i, reason: collision with root package name */
    private long f17339i;

    /* renamed from: j, reason: collision with root package name */
    private long f17340j;

    /* renamed from: k, reason: collision with root package name */
    private long f17341k;

    /* renamed from: l, reason: collision with root package name */
    private long f17342l;

    /* renamed from: m, reason: collision with root package name */
    private long f17343m;

    /* renamed from: n, reason: collision with root package name */
    private float f17344n;

    /* renamed from: o, reason: collision with root package name */
    private float f17345o;

    /* renamed from: p, reason: collision with root package name */
    private float f17346p;

    /* renamed from: q, reason: collision with root package name */
    private long f17347q;

    /* renamed from: r, reason: collision with root package name */
    private long f17348r;

    /* renamed from: s, reason: collision with root package name */
    private long f17349s;

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private float f17350a = 0.97f;

        /* renamed from: b, reason: collision with root package name */
        private float f17351b = 1.03f;

        /* renamed from: c, reason: collision with root package name */
        private long f17352c = 1000;

        /* renamed from: d, reason: collision with root package name */
        private float f17353d = 1.0E-7f;

        /* renamed from: e, reason: collision with root package name */
        private long f17354e = p2.m0.B0(20);

        /* renamed from: f, reason: collision with root package name */
        private long f17355f = p2.m0.B0(500);

        /* renamed from: g, reason: collision with root package name */
        private float f17356g = 0.999f;

        public k a() {
            return new k(this.f17350a, this.f17351b, this.f17352c, this.f17353d, this.f17354e, this.f17355f, this.f17356g);
        }

        public b b(float f8) {
            p2.a.a(f8 >= 1.0f);
            this.f17351b = f8;
            return this;
        }

        public b c(float f8) {
            p2.a.a(0.0f < f8 && f8 <= 1.0f);
            this.f17350a = f8;
            return this;
        }

        public b d(long j8) {
            p2.a.a(j8 > 0);
            this.f17354e = p2.m0.B0(j8);
            return this;
        }

        public b e(float f8) {
            p2.a.a(f8 >= 0.0f && f8 < 1.0f);
            this.f17356g = f8;
            return this;
        }

        public b f(long j8) {
            p2.a.a(j8 > 0);
            this.f17352c = j8;
            return this;
        }

        public b g(float f8) {
            p2.a.a(f8 > 0.0f);
            this.f17353d = f8 / 1000000.0f;
            return this;
        }

        public b h(long j8) {
            p2.a.a(j8 >= 0);
            this.f17355f = p2.m0.B0(j8);
            return this;
        }
    }

    private k(float f8, float f9, long j8, float f10, long j9, long j10, float f11) {
        this.f17331a = f8;
        this.f17332b = f9;
        this.f17333c = j8;
        this.f17334d = f10;
        this.f17335e = j9;
        this.f17336f = j10;
        this.f17337g = f11;
        this.f17338h = -9223372036854775807L;
        this.f17339i = -9223372036854775807L;
        this.f17341k = -9223372036854775807L;
        this.f17342l = -9223372036854775807L;
        this.f17345o = f8;
        this.f17344n = f9;
        this.f17346p = 1.0f;
        this.f17347q = -9223372036854775807L;
        this.f17340j = -9223372036854775807L;
        this.f17343m = -9223372036854775807L;
        this.f17348r = -9223372036854775807L;
        this.f17349s = -9223372036854775807L;
    }

    private void f(long j8) {
        long j9 = this.f17348r + (this.f17349s * 3);
        if (this.f17343m > j9) {
            float fB0 = p2.m0.B0(this.f17333c);
            this.f17343m = u2.f.c(j9, this.f17340j, this.f17343m - (((long) ((this.f17346p - 1.0f) * fB0)) + ((long) ((this.f17344n - 1.0f) * fB0))));
            return;
        }
        long jR = p2.m0.r(j8 - ((long) (Math.max(0.0f, this.f17346p - 1.0f) / this.f17334d)), this.f17343m, j9);
        this.f17343m = jR;
        long j10 = this.f17342l;
        if (j10 == -9223372036854775807L || jR <= j10) {
            return;
        }
        this.f17343m = j10;
    }

    private void g() {
        long j8 = this.f17338h;
        if (j8 != -9223372036854775807L) {
            long j9 = this.f17339i;
            if (j9 != -9223372036854775807L) {
                j8 = j9;
            }
            long j10 = this.f17341k;
            if (j10 != -9223372036854775807L && j8 < j10) {
                j8 = j10;
            }
            long j11 = this.f17342l;
            if (j11 != -9223372036854775807L && j8 > j11) {
                j8 = j11;
            }
        } else {
            j8 = -9223372036854775807L;
        }
        if (this.f17340j == j8) {
            return;
        }
        this.f17340j = j8;
        this.f17343m = j8;
        this.f17348r = -9223372036854775807L;
        this.f17349s = -9223372036854775807L;
        this.f17347q = -9223372036854775807L;
    }

    private static long h(long j8, long j9, float f8) {
        return (long) ((j8 * f8) + ((1.0f - f8) * j9));
    }

    private void i(long j8, long j9) {
        long jH;
        long j10 = j8 - j9;
        long j11 = this.f17348r;
        if (j11 == -9223372036854775807L) {
            this.f17348r = j10;
            jH = 0;
        } else {
            long jMax = Math.max(j10, h(j11, j10, this.f17337g));
            this.f17348r = jMax;
            jH = h(this.f17349s, Math.abs(j10 - jMax), this.f17337g);
        }
        this.f17349s = jH;
    }

    @Override // v0.w1
    public float a(long j8, long j9) {
        if (this.f17338h == -9223372036854775807L) {
            return 1.0f;
        }
        i(j8, j9);
        if (this.f17347q != -9223372036854775807L && SystemClock.elapsedRealtime() - this.f17347q < this.f17333c) {
            return this.f17346p;
        }
        this.f17347q = SystemClock.elapsedRealtime();
        f(j8);
        long j10 = j8 - this.f17343m;
        if (Math.abs(j10) < this.f17335e) {
            this.f17346p = 1.0f;
        } else {
            this.f17346p = p2.m0.p((this.f17334d * j10) + 1.0f, this.f17345o, this.f17344n);
        }
        return this.f17346p;
    }

    @Override // v0.w1
    public long b() {
        return this.f17343m;
    }

    @Override // v0.w1
    public void c() {
        long j8 = this.f17343m;
        if (j8 == -9223372036854775807L) {
            return;
        }
        long j9 = j8 + this.f17336f;
        this.f17343m = j9;
        long j10 = this.f17342l;
        if (j10 != -9223372036854775807L && j9 > j10) {
            this.f17343m = j10;
        }
        this.f17347q = -9223372036854775807L;
    }

    @Override // v0.w1
    public void d(long j8) {
        this.f17339i = j8;
        g();
    }

    @Override // v0.w1
    public void e(z1.g gVar) {
        this.f17338h = p2.m0.B0(gVar.f17798g);
        this.f17341k = p2.m0.B0(gVar.f17799h);
        this.f17342l = p2.m0.B0(gVar.f17800i);
        float f8 = gVar.f17801j;
        if (f8 == -3.4028235E38f) {
            f8 = this.f17331a;
        }
        this.f17345o = f8;
        float f9 = gVar.f17802k;
        if (f9 == -3.4028235E38f) {
            f9 = this.f17332b;
        }
        this.f17344n = f9;
        if (f8 == 1.0f && f9 == 1.0f) {
            this.f17338h = -9223372036854775807L;
        }
        g();
    }
}
