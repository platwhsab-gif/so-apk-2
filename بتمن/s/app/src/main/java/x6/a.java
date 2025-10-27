package x6;

import l6.v;

/* loaded from: classes.dex */
public class a implements Iterable<Integer> {

    /* renamed from: j, reason: collision with root package name */
    public static final C0227a f18746j = new C0227a(null);

    /* renamed from: g, reason: collision with root package name */
    private final int f18747g;

    /* renamed from: h, reason: collision with root package name */
    private final int f18748h;

    /* renamed from: i, reason: collision with root package name */
    private final int f18749i;

    /* renamed from: x6.a$a, reason: collision with other inner class name */
    public static final class C0227a {
        private C0227a() {
        }

        public /* synthetic */ C0227a(kotlin.jvm.internal.e eVar) {
            this();
        }

        public final a a(int i8, int i9, int i10) {
            return new a(i8, i9, i10);
        }
    }

    public a(int i8, int i9, int i10) {
        if (i10 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i10 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f18747g = i8;
        this.f18748h = p6.c.b(i8, i9, i10);
        this.f18749i = i10;
    }

    public final int a() {
        return this.f18747g;
    }

    public final int b() {
        return this.f18748h;
    }

    public final int c() {
        return this.f18749i;
    }

    @Override // java.lang.Iterable
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public v iterator() {
        return new b(this.f18747g, this.f18748h, this.f18749i);
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            if (!isEmpty() || !((a) obj).isEmpty()) {
                a aVar = (a) obj;
                if (this.f18747g != aVar.f18747g || this.f18748h != aVar.f18748h || this.f18749i != aVar.f18749i) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f18747g * 31) + this.f18748h) * 31) + this.f18749i;
    }

    public boolean isEmpty() {
        if (this.f18749i > 0) {
            if (this.f18747g > this.f18748h) {
                return true;
            }
        } else if (this.f18747g < this.f18748h) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb;
        int i8;
        if (this.f18749i > 0) {
            sb = new StringBuilder();
            sb.append(this.f18747g);
            sb.append("..");
            sb.append(this.f18748h);
            sb.append(" step ");
            i8 = this.f18749i;
        } else {
            sb = new StringBuilder();
            sb.append(this.f18747g);
            sb.append(" downTo ");
            sb.append(this.f18748h);
            sb.append(" step ");
            i8 = -this.f18749i;
        }
        sb.append(i8);
        return sb.toString();
    }
}
