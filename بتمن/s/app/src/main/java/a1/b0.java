package a1;

/* loaded from: classes.dex */
public interface b0 {

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final c0 f97a;

        /* renamed from: b, reason: collision with root package name */
        public final c0 f98b;

        public a(c0 c0Var) {
            this(c0Var, c0Var);
        }

        public a(c0 c0Var, c0 c0Var2) {
            this.f97a = (c0) p2.a.e(c0Var);
            this.f98b = (c0) p2.a.e(c0Var2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f97a.equals(aVar.f97a) && this.f98b.equals(aVar.f98b);
        }

        public int hashCode() {
            return (this.f97a.hashCode() * 31) + this.f98b.hashCode();
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("[");
            sb.append(this.f97a);
            if (this.f97a.equals(this.f98b)) {
                str = "";
            } else {
                str = ", " + this.f98b;
            }
            sb.append(str);
            sb.append("]");
            return sb.toString();
        }
    }

    public static class b implements b0 {

        /* renamed from: a, reason: collision with root package name */
        private final long f99a;

        /* renamed from: b, reason: collision with root package name */
        private final a f100b;

        public b(long j8) {
            this(j8, 0L);
        }

        public b(long j8, long j9) {
            this.f99a = j8;
            this.f100b = new a(j9 == 0 ? c0.f101c : new c0(0L, j9));
        }

        @Override // a1.b0
        public boolean g() {
            return false;
        }

        @Override // a1.b0
        public a i(long j8) {
            return this.f100b;
        }

        @Override // a1.b0
        public long j() {
            return this.f99a;
        }
    }

    boolean g();

    a i(long j8);

    long j();
}
