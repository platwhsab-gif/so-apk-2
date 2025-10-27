package okhttp3;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class p extends a0 {

    /* renamed from: c, reason: collision with root package name */
    private static final u f15656c = u.b("application/x-www-form-urlencoded");

    /* renamed from: a, reason: collision with root package name */
    private final List<String> f15657a;

    /* renamed from: b, reason: collision with root package name */
    private final List<String> f15658b;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final List<String> f15659a;

        /* renamed from: b, reason: collision with root package name */
        private final List<String> f15660b;

        /* renamed from: c, reason: collision with root package name */
        private final Charset f15661c;

        public a() {
            this(null);
        }

        public a(Charset charset) {
            this.f15659a = new ArrayList();
            this.f15660b = new ArrayList();
            this.f15661c = charset;
        }

        public a a(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("name == null");
            }
            if (str2 == null) {
                throw new NullPointerException("value == null");
            }
            this.f15659a.add(s.c(str, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, true, this.f15661c));
            this.f15660b.add(s.c(str2, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, true, this.f15661c));
            return this;
        }

        public a b(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("name == null");
            }
            if (str2 == null) {
                throw new NullPointerException("value == null");
            }
            this.f15659a.add(s.c(str, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, true, this.f15661c));
            this.f15660b.add(s.c(str2, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, true, this.f15661c));
            return this;
        }

        public p c() {
            return new p(this.f15659a, this.f15660b);
        }
    }

    p(List<String> list, List<String> list2) {
        this.f15657a = l7.c.s(list);
        this.f15658b = l7.c.s(list2);
    }

    private long g(v7.d dVar, boolean z8) {
        v7.c cVar = z8 ? new v7.c() : dVar.c();
        int size = this.f15657a.size();
        for (int i8 = 0; i8 < size; i8++) {
            if (i8 > 0) {
                cVar.n(38);
            }
            cVar.v(this.f15657a.get(i8));
            cVar.n(61);
            cVar.v(this.f15658b.get(i8));
        }
        if (!z8) {
            return 0L;
        }
        long jD0 = cVar.d0();
        cVar.f();
        return jD0;
    }

    @Override // okhttp3.a0
    public long a() {
        return g(null, true);
    }

    @Override // okhttp3.a0
    public u b() {
        return f15656c;
    }

    @Override // okhttp3.a0
    public void f(v7.d dVar) throws IOException {
        g(dVar, false);
    }
}
