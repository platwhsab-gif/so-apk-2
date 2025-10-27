package w;

/* loaded from: classes.dex */
public class d<F, S> {

    /* renamed from: a, reason: collision with root package name */
    public final F f17999a;

    /* renamed from: b, reason: collision with root package name */
    public final S f18000b;

    public d(F f8, S s8) {
        this.f17999a = f8;
        this.f18000b = s8;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return c.a(dVar.f17999a, this.f17999a) && c.a(dVar.f18000b, this.f18000b);
    }

    public int hashCode() {
        F f8 = this.f17999a;
        int iHashCode = f8 == null ? 0 : f8.hashCode();
        S s8 = this.f18000b;
        return iHashCode ^ (s8 != null ? s8.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.f17999a + " " + this.f18000b + "}";
    }
}
