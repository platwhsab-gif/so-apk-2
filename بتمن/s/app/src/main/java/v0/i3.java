package v0;

/* loaded from: classes.dex */
public final class i3 {

    /* renamed from: c, reason: collision with root package name */
    public static final i3 f17313c;

    /* renamed from: d, reason: collision with root package name */
    public static final i3 f17314d;

    /* renamed from: e, reason: collision with root package name */
    public static final i3 f17315e;

    /* renamed from: f, reason: collision with root package name */
    public static final i3 f17316f;

    /* renamed from: g, reason: collision with root package name */
    public static final i3 f17317g;

    /* renamed from: a, reason: collision with root package name */
    public final long f17318a;

    /* renamed from: b, reason: collision with root package name */
    public final long f17319b;

    static {
        i3 i3Var = new i3(0L, 0L);
        f17313c = i3Var;
        f17314d = new i3(Long.MAX_VALUE, Long.MAX_VALUE);
        f17315e = new i3(Long.MAX_VALUE, 0L);
        f17316f = new i3(0L, Long.MAX_VALUE);
        f17317g = i3Var;
    }

    public i3(long j8, long j9) {
        p2.a.a(j8 >= 0);
        p2.a.a(j9 >= 0);
        this.f17318a = j8;
        this.f17319b = j9;
    }

    public long a(long j8, long j9, long j10) {
        long j11 = this.f17318a;
        if (j11 == 0 && this.f17319b == 0) {
            return j8;
        }
        long jT0 = p2.m0.T0(j8, j11, Long.MIN_VALUE);
        long jB = p2.m0.b(j8, this.f17319b, Long.MAX_VALUE);
        boolean z8 = jT0 <= j9 && j9 <= jB;
        boolean z9 = jT0 <= j10 && j10 <= jB;
        return (z8 && z9) ? Math.abs(j9 - j8) <= Math.abs(j10 - j8) ? j9 : j10 : z8 ? j9 : z9 ? j10 : jT0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i3.class != obj.getClass()) {
            return false;
        }
        i3 i3Var = (i3) obj;
        return this.f17318a == i3Var.f17318a && this.f17319b == i3Var.f17319b;
    }

    public int hashCode() {
        return (((int) this.f17318a) * 31) + ((int) this.f17319b);
    }
}
