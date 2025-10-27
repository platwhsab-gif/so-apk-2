package q4;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private int f16147a;

    /* renamed from: b, reason: collision with root package name */
    private int f16148b;

    /* renamed from: c, reason: collision with root package name */
    private int f16149c;

    public b(int i8, int i9, int i10) {
        this.f16147a = i8;
        this.f16148b = i9;
        this.f16149c = i10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f16147a == bVar.f16147a && this.f16148b == bVar.f16148b && this.f16149c == bVar.f16149c;
    }

    public int hashCode() {
        return (((this.f16147a * 31) + this.f16148b) * 31) + this.f16149c;
    }
}
