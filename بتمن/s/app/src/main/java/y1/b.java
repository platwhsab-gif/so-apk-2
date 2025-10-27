package y1;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f19023a;

    /* renamed from: b, reason: collision with root package name */
    public final String f19024b;

    /* renamed from: c, reason: collision with root package name */
    public final int f19025c;

    /* renamed from: d, reason: collision with root package name */
    public final int f19026d;

    public b(String str, String str2, int i8, int i9) {
        this.f19023a = str;
        this.f19024b = str2;
        this.f19025c = i8;
        this.f19026d = i9;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f19025c == bVar.f19025c && this.f19026d == bVar.f19026d && s2.i.a(this.f19023a, bVar.f19023a) && s2.i.a(this.f19024b, bVar.f19024b);
    }

    public int hashCode() {
        return s2.i.b(this.f19023a, this.f19024b, Integer.valueOf(this.f19025c), Integer.valueOf(this.f19026d));
    }
}
