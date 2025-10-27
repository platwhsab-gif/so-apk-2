package a1;

/* loaded from: classes.dex */
public final class c0 {

    /* renamed from: c, reason: collision with root package name */
    public static final c0 f101c = new c0(0, 0);

    /* renamed from: a, reason: collision with root package name */
    public final long f102a;

    /* renamed from: b, reason: collision with root package name */
    public final long f103b;

    public c0(long j8, long j9) {
        this.f102a = j8;
        this.f103b = j9;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c0.class != obj.getClass()) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return this.f102a == c0Var.f102a && this.f103b == c0Var.f103b;
    }

    public int hashCode() {
        return (((int) this.f102a) * 31) + ((int) this.f103b);
    }

    public String toString() {
        return "[timeUs=" + this.f102a + ", position=" + this.f103b + "]";
    }
}
