package u1;

/* loaded from: classes.dex */
public class v {

    /* renamed from: a, reason: collision with root package name */
    public final Object f17013a;

    /* renamed from: b, reason: collision with root package name */
    public final int f17014b;

    /* renamed from: c, reason: collision with root package name */
    public final int f17015c;

    /* renamed from: d, reason: collision with root package name */
    public final long f17016d;

    /* renamed from: e, reason: collision with root package name */
    public final int f17017e;

    public v(Object obj) {
        this(obj, -1L);
    }

    public v(Object obj, int i8, int i9, long j8) {
        this(obj, i8, i9, j8, -1);
    }

    private v(Object obj, int i8, int i9, long j8, int i10) {
        this.f17013a = obj;
        this.f17014b = i8;
        this.f17015c = i9;
        this.f17016d = j8;
        this.f17017e = i10;
    }

    public v(Object obj, long j8) {
        this(obj, -1, -1, j8, -1);
    }

    public v(Object obj, long j8, int i8) {
        this(obj, -1, -1, j8, i8);
    }

    protected v(v vVar) {
        this.f17013a = vVar.f17013a;
        this.f17014b = vVar.f17014b;
        this.f17015c = vVar.f17015c;
        this.f17016d = vVar.f17016d;
        this.f17017e = vVar.f17017e;
    }

    public v a(Object obj) {
        return this.f17013a.equals(obj) ? this : new v(obj, this.f17014b, this.f17015c, this.f17016d, this.f17017e);
    }

    public boolean b() {
        return this.f17014b != -1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f17013a.equals(vVar.f17013a) && this.f17014b == vVar.f17014b && this.f17015c == vVar.f17015c && this.f17016d == vVar.f17016d && this.f17017e == vVar.f17017e;
    }

    public int hashCode() {
        return ((((((((527 + this.f17013a.hashCode()) * 31) + this.f17014b) * 31) + this.f17015c) * 31) + ((int) this.f17016d)) * 31) + this.f17017e;
    }
}
