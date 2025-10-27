package p2;

/* loaded from: classes.dex */
public final class i0 {

    /* renamed from: a, reason: collision with root package name */
    private long f15838a;

    /* renamed from: b, reason: collision with root package name */
    private long f15839b;

    /* renamed from: c, reason: collision with root package name */
    private long f15840c;

    /* renamed from: d, reason: collision with root package name */
    private final ThreadLocal<Long> f15841d = new ThreadLocal<>();

    public i0(long j8) {
        g(j8);
    }

    public static long f(long j8) {
        return (j8 * 1000000) / 90000;
    }

    public static long i(long j8) {
        return (j8 * 90000) / 1000000;
    }

    public static long j(long j8) {
        return i(j8) % 8589934592L;
    }

    public synchronized long a(long j8) {
        if (j8 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        if (this.f15839b == -9223372036854775807L) {
            long jLongValue = this.f15838a;
            if (jLongValue == 9223372036854775806L) {
                jLongValue = ((Long) a.e(this.f15841d.get())).longValue();
            }
            this.f15839b = jLongValue - j8;
            notifyAll();
        }
        this.f15840c = j8;
        return j8 + this.f15839b;
    }

    public synchronized long b(long j8) {
        if (j8 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long j9 = this.f15840c;
        if (j9 != -9223372036854775807L) {
            long jI = i(j9);
            long j10 = (4294967296L + jI) / 8589934592L;
            long j11 = ((j10 - 1) * 8589934592L) + j8;
            j8 += j10 * 8589934592L;
            if (Math.abs(j11 - jI) < Math.abs(j8 - jI)) {
                j8 = j11;
            }
        }
        return a(f(j8));
    }

    public synchronized long c() {
        long j8;
        j8 = this.f15838a;
        if (j8 == Long.MAX_VALUE || j8 == 9223372036854775806L) {
            j8 = -9223372036854775807L;
        }
        return j8;
    }

    public synchronized long d() {
        long j8;
        j8 = this.f15840c;
        return j8 != -9223372036854775807L ? j8 + this.f15839b : c();
    }

    public synchronized long e() {
        return this.f15839b;
    }

    public synchronized void g(long j8) {
        this.f15838a = j8;
        this.f15839b = j8 == Long.MAX_VALUE ? 0L : -9223372036854775807L;
        this.f15840c = -9223372036854775807L;
    }

    public synchronized void h(boolean z8, long j8) throws InterruptedException {
        a.f(this.f15838a == 9223372036854775806L);
        if (this.f15839b != -9223372036854775807L) {
            return;
        }
        if (z8) {
            this.f15841d.set(Long.valueOf(j8));
        } else {
            while (this.f15839b == -9223372036854775807L) {
                wait();
            }
        }
    }
}
