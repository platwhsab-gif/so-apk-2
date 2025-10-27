package q2;

import java.util.Arrays;

/* loaded from: classes.dex */
final class e {

    /* renamed from: c, reason: collision with root package name */
    private boolean f15997c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f15998d;

    /* renamed from: f, reason: collision with root package name */
    private int f16000f;

    /* renamed from: a, reason: collision with root package name */
    private a f15995a = new a();

    /* renamed from: b, reason: collision with root package name */
    private a f15996b = new a();

    /* renamed from: e, reason: collision with root package name */
    private long f15999e = -9223372036854775807L;

    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        private long f16001a;

        /* renamed from: b, reason: collision with root package name */
        private long f16002b;

        /* renamed from: c, reason: collision with root package name */
        private long f16003c;

        /* renamed from: d, reason: collision with root package name */
        private long f16004d;

        /* renamed from: e, reason: collision with root package name */
        private long f16005e;

        /* renamed from: f, reason: collision with root package name */
        private long f16006f;

        /* renamed from: g, reason: collision with root package name */
        private final boolean[] f16007g = new boolean[15];

        /* renamed from: h, reason: collision with root package name */
        private int f16008h;

        private static int c(long j8) {
            return (int) (j8 % 15);
        }

        public long a() {
            long j8 = this.f16005e;
            if (j8 == 0) {
                return 0L;
            }
            return this.f16006f / j8;
        }

        public long b() {
            return this.f16006f;
        }

        public boolean d() {
            long j8 = this.f16004d;
            if (j8 == 0) {
                return false;
            }
            return this.f16007g[c(j8 - 1)];
        }

        public boolean e() {
            return this.f16004d > 15 && this.f16008h == 0;
        }

        public void f(long j8) {
            int i8;
            long j9 = this.f16004d;
            if (j9 == 0) {
                this.f16001a = j8;
            } else if (j9 == 1) {
                long j10 = j8 - this.f16001a;
                this.f16002b = j10;
                this.f16006f = j10;
                this.f16005e = 1L;
            } else {
                long j11 = j8 - this.f16003c;
                int iC = c(j9);
                if (Math.abs(j11 - this.f16002b) <= 1000000) {
                    this.f16005e++;
                    this.f16006f += j11;
                    boolean[] zArr = this.f16007g;
                    if (zArr[iC]) {
                        zArr[iC] = false;
                        i8 = this.f16008h - 1;
                        this.f16008h = i8;
                    }
                } else {
                    boolean[] zArr2 = this.f16007g;
                    if (!zArr2[iC]) {
                        zArr2[iC] = true;
                        i8 = this.f16008h + 1;
                        this.f16008h = i8;
                    }
                }
            }
            this.f16004d++;
            this.f16003c = j8;
        }

        public void g() {
            this.f16004d = 0L;
            this.f16005e = 0L;
            this.f16006f = 0L;
            this.f16008h = 0;
            Arrays.fill(this.f16007g, false);
        }
    }

    public long a() {
        if (e()) {
            return this.f15995a.a();
        }
        return -9223372036854775807L;
    }

    public float b() {
        if (!e()) {
            return -1.0f;
        }
        double dA = this.f15995a.a();
        Double.isNaN(dA);
        return (float) (1.0E9d / dA);
    }

    public int c() {
        return this.f16000f;
    }

    public long d() {
        if (e()) {
            return this.f15995a.b();
        }
        return -9223372036854775807L;
    }

    public boolean e() {
        return this.f15995a.e();
    }

    public void f(long j8) {
        this.f15995a.f(j8);
        if (this.f15995a.e() && !this.f15998d) {
            this.f15997c = false;
        } else if (this.f15999e != -9223372036854775807L) {
            if (!this.f15997c || this.f15996b.d()) {
                this.f15996b.g();
                this.f15996b.f(this.f15999e);
            }
            this.f15997c = true;
            this.f15996b.f(j8);
        }
        if (this.f15997c && this.f15996b.e()) {
            a aVar = this.f15995a;
            this.f15995a = this.f15996b;
            this.f15996b = aVar;
            this.f15997c = false;
            this.f15998d = false;
        }
        this.f15999e = j8;
        this.f16000f = this.f15995a.e() ? 0 : this.f16000f + 1;
    }

    public void g() {
        this.f15995a.g();
        this.f15996b.g();
        this.f15997c = false;
        this.f15999e = -9223372036854775807L;
        this.f16000f = 0;
    }
}
