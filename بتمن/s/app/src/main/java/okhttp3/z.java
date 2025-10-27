package okhttp3;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import okhttp3.r;

/* loaded from: classes.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    final s f15766a;

    /* renamed from: b, reason: collision with root package name */
    final String f15767b;

    /* renamed from: c, reason: collision with root package name */
    final r f15768c;

    /* renamed from: d, reason: collision with root package name */
    final a0 f15769d;

    /* renamed from: e, reason: collision with root package name */
    final Map<Class<?>, Object> f15770e;

    /* renamed from: f, reason: collision with root package name */
    private volatile c f15771f;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        s f15772a;

        /* renamed from: b, reason: collision with root package name */
        String f15773b;

        /* renamed from: c, reason: collision with root package name */
        r.a f15774c;

        /* renamed from: d, reason: collision with root package name */
        a0 f15775d;

        /* renamed from: e, reason: collision with root package name */
        Map<Class<?>, Object> f15776e;

        public a() {
            this.f15776e = Collections.emptyMap();
            this.f15773b = "GET";
            this.f15774c = new r.a();
        }

        a(z zVar) {
            this.f15776e = Collections.emptyMap();
            this.f15772a = zVar.f15766a;
            this.f15773b = zVar.f15767b;
            this.f15775d = zVar.f15769d;
            this.f15776e = zVar.f15770e.isEmpty() ? Collections.emptyMap() : new LinkedHashMap<>(zVar.f15770e);
            this.f15774c = zVar.f15768c.f();
        }

        public a a(String str, String str2) {
            this.f15774c.a(str, str2);
            return this;
        }

        public z b() {
            if (this.f15772a != null) {
                return new z(this);
            }
            throw new IllegalStateException("url == null");
        }

        public a c(String str, String str2) {
            this.f15774c.g(str, str2);
            return this;
        }

        public a d(r rVar) {
            this.f15774c = rVar.f();
            return this;
        }

        public a e(String str, a0 a0Var) {
            if (str == null) {
                throw new NullPointerException("method == null");
            }
            if (str.length() == 0) {
                throw new IllegalArgumentException("method.length() == 0");
            }
            if (a0Var != null && !o7.f.b(str)) {
                throw new IllegalArgumentException("method " + str + " must not have a request body.");
            }
            if (a0Var != null || !o7.f.e(str)) {
                this.f15773b = str;
                this.f15775d = a0Var;
                return this;
            }
            throw new IllegalArgumentException("method " + str + " must have a request body.");
        }

        public a f(String str) {
            this.f15774c.f(str);
            return this;
        }

        public <T> a g(Class<? super T> cls, T t8) {
            if (cls == null) {
                throw new NullPointerException("type == null");
            }
            if (t8 == null) {
                this.f15776e.remove(cls);
            } else {
                if (this.f15776e.isEmpty()) {
                    this.f15776e = new LinkedHashMap();
                }
                this.f15776e.put(cls, cls.cast(t8));
            }
            return this;
        }

        public a h(String str) {
            StringBuilder sb;
            int i8;
            if (str == null) {
                throw new NullPointerException("url == null");
            }
            if (!str.regionMatches(true, 0, "ws:", 0, 3)) {
                if (str.regionMatches(true, 0, "wss:", 0, 4)) {
                    sb = new StringBuilder();
                    sb.append("https:");
                    i8 = 4;
                }
                return i(s.l(str));
            }
            sb = new StringBuilder();
            sb.append("http:");
            i8 = 3;
            sb.append(str.substring(i8));
            str = sb.toString();
            return i(s.l(str));
        }

        public a i(s sVar) {
            if (sVar == null) {
                throw new NullPointerException("url == null");
            }
            this.f15772a = sVar;
            return this;
        }
    }

    z(a aVar) {
        this.f15766a = aVar.f15772a;
        this.f15767b = aVar.f15773b;
        this.f15768c = aVar.f15774c.e();
        this.f15769d = aVar.f15775d;
        this.f15770e = l7.c.u(aVar.f15776e);
    }

    public a0 a() {
        return this.f15769d;
    }

    public c b() {
        c cVar = this.f15771f;
        if (cVar != null) {
            return cVar;
        }
        c cVarK = c.k(this.f15768c);
        this.f15771f = cVarK;
        return cVarK;
    }

    public String c(String str) {
        return this.f15768c.c(str);
    }

    public r d() {
        return this.f15768c;
    }

    public boolean e() {
        return this.f15766a.n();
    }

    public String f() {
        return this.f15767b;
    }

    public a g() {
        return new a(this);
    }

    public <T> T h(Class<? extends T> cls) {
        return cls.cast(this.f15770e.get(cls));
    }

    public s i() {
        return this.f15766a;
    }

    public String toString() {
        return "Request{method=" + this.f15767b + ", url=" + this.f15766a + ", tags=" + this.f15770e + '}';
    }
}
