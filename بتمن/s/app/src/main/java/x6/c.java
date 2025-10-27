package x6;

/* loaded from: classes.dex */
public final class c extends x6.a {

    /* renamed from: k, reason: collision with root package name */
    public static final a f18754k = new a(null);

    /* renamed from: l, reason: collision with root package name */
    private static final c f18755l = new c(1, 0);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.e eVar) {
            this();
        }

        public final c a() {
            return c.f18755l;
        }
    }

    public c(int i8, int i9) {
        super(i8, i9, 1);
    }

    @Override // x6.a
    public boolean equals(Object obj) {
        if (obj instanceof c) {
            if (!isEmpty() || !((c) obj).isEmpty()) {
                c cVar = (c) obj;
                if (a() != cVar.a() || b() != cVar.b()) {
                }
            }
            return true;
        }
        return false;
    }

    public Integer g() {
        return Integer.valueOf(b());
    }

    @Override // x6.a
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (a() * 31) + b();
    }

    public Integer i() {
        return Integer.valueOf(a());
    }

    @Override // x6.a
    public boolean isEmpty() {
        return a() > b();
    }

    @Override // x6.a
    public String toString() {
        return a() + ".." + b();
    }
}
