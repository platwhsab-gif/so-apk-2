package c4;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public Long f3170a;

    /* renamed from: b, reason: collision with root package name */
    public Long f3171b;

    /* renamed from: c, reason: collision with root package name */
    public Long f3172c;

    /* renamed from: d, reason: collision with root package name */
    Long f3173d;

    /* renamed from: e, reason: collision with root package name */
    Integer f3174e;

    /* renamed from: f, reason: collision with root package name */
    Boolean f3175f;

    /* renamed from: g, reason: collision with root package name */
    public Boolean f3176g;

    /* renamed from: h, reason: collision with root package name */
    public Boolean f3177h;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public d f3178a = new d();

        private a b(Integer num) {
            this.f3178a.f3174e = num;
            return this;
        }

        private a f(Boolean bool) {
            this.f3178a.f3175f = bool;
            return this;
        }

        private a h(Boolean bool) {
            this.f3178a.f3176g = bool;
            return this;
        }

        private a j(Long l8) {
            this.f3178a.f3173d = l8;
            return this;
        }

        public final a a(Boolean bool) {
            this.f3178a.f3177h = bool;
            return this;
        }

        public final a c(Long l8) {
            this.f3178a.f3170a = l8;
            return this;
        }

        public final void d() {
            if (this.f3178a.f3170a == null) {
                c(30L);
            }
            if (this.f3178a.f3171b == null) {
                g(0L);
            }
            if (this.f3178a.f3172c == null) {
                i(0L);
            }
            if (this.f3178a.f3173d == null) {
                j(0L);
            }
            if (this.f3178a.f3174e == null) {
                b(3);
            }
            if (this.f3178a.f3175f == null) {
                f(Boolean.FALSE);
            }
            if (this.f3178a.f3176g == null) {
                h(Boolean.FALSE);
            }
            if (this.f3178a.f3177h == null) {
                a(Boolean.TRUE);
            }
        }

        public final void e(d dVar) {
            Long l8 = dVar.f3170a;
            if (l8 != null) {
                c(l8);
            }
            Long l9 = dVar.f3171b;
            if (l9 != null) {
                g(l9);
            }
            Long l10 = dVar.f3172c;
            if (l10 != null) {
                i(l10);
            }
            Long l11 = dVar.f3173d;
            if (l11 != null) {
                j(l11);
            }
            Integer num = dVar.f3174e;
            if (num != null) {
                b(num);
            }
            Boolean bool = dVar.f3175f;
            if (bool != null) {
                f(bool);
            }
            Boolean bool2 = dVar.f3176g;
            if (bool2 != null) {
                h(bool2);
            }
            Boolean bool3 = dVar.f3177h;
            if (bool3 != null) {
                a(bool3);
            }
        }

        public final a g(Long l8) {
            this.f3178a.f3171b = l8;
            return this;
        }

        public final a i(Long l8) {
            this.f3178a.f3172c = l8;
            return this;
        }
    }
}
