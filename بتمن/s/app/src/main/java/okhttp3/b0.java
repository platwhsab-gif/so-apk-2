package okhttp3;

import java.io.Closeable;
import okhttp3.r;

/* loaded from: classes.dex */
public final class b0 implements Closeable {

    /* renamed from: g, reason: collision with root package name */
    final z f15465g;

    /* renamed from: h, reason: collision with root package name */
    final x f15466h;

    /* renamed from: i, reason: collision with root package name */
    final int f15467i;

    /* renamed from: j, reason: collision with root package name */
    final String f15468j;

    /* renamed from: k, reason: collision with root package name */
    final q f15469k;

    /* renamed from: l, reason: collision with root package name */
    final r f15470l;

    /* renamed from: m, reason: collision with root package name */
    final c0 f15471m;

    /* renamed from: n, reason: collision with root package name */
    final b0 f15472n;

    /* renamed from: o, reason: collision with root package name */
    final b0 f15473o;

    /* renamed from: p, reason: collision with root package name */
    final b0 f15474p;

    /* renamed from: q, reason: collision with root package name */
    final long f15475q;

    /* renamed from: r, reason: collision with root package name */
    final long f15476r;

    /* renamed from: s, reason: collision with root package name */
    private volatile c f15477s;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        z f15478a;

        /* renamed from: b, reason: collision with root package name */
        x f15479b;

        /* renamed from: c, reason: collision with root package name */
        int f15480c;

        /* renamed from: d, reason: collision with root package name */
        String f15481d;

        /* renamed from: e, reason: collision with root package name */
        q f15482e;

        /* renamed from: f, reason: collision with root package name */
        r.a f15483f;

        /* renamed from: g, reason: collision with root package name */
        c0 f15484g;

        /* renamed from: h, reason: collision with root package name */
        b0 f15485h;

        /* renamed from: i, reason: collision with root package name */
        b0 f15486i;

        /* renamed from: j, reason: collision with root package name */
        b0 f15487j;

        /* renamed from: k, reason: collision with root package name */
        long f15488k;

        /* renamed from: l, reason: collision with root package name */
        long f15489l;

        public a() {
            this.f15480c = -1;
            this.f15483f = new r.a();
        }

        a(b0 b0Var) {
            this.f15480c = -1;
            this.f15478a = b0Var.f15465g;
            this.f15479b = b0Var.f15466h;
            this.f15480c = b0Var.f15467i;
            this.f15481d = b0Var.f15468j;
            this.f15482e = b0Var.f15469k;
            this.f15483f = b0Var.f15470l.f();
            this.f15484g = b0Var.f15471m;
            this.f15485h = b0Var.f15472n;
            this.f15486i = b0Var.f15473o;
            this.f15487j = b0Var.f15474p;
            this.f15488k = b0Var.f15475q;
            this.f15489l = b0Var.f15476r;
        }

        private void e(b0 b0Var) {
            if (b0Var.f15471m != null) {
                throw new IllegalArgumentException("priorResponse.body != null");
            }
        }

        private void f(String str, b0 b0Var) {
            if (b0Var.f15471m != null) {
                throw new IllegalArgumentException(str + ".body != null");
            }
            if (b0Var.f15472n != null) {
                throw new IllegalArgumentException(str + ".networkResponse != null");
            }
            if (b0Var.f15473o != null) {
                throw new IllegalArgumentException(str + ".cacheResponse != null");
            }
            if (b0Var.f15474p == null) {
                return;
            }
            throw new IllegalArgumentException(str + ".priorResponse != null");
        }

        public a a(String str, String str2) {
            this.f15483f.a(str, str2);
            return this;
        }

        public a b(c0 c0Var) {
            this.f15484g = c0Var;
            return this;
        }

        public b0 c() {
            if (this.f15478a == null) {
                throw new IllegalStateException("request == null");
            }
            if (this.f15479b == null) {
                throw new IllegalStateException("protocol == null");
            }
            if (this.f15480c >= 0) {
                if (this.f15481d != null) {
                    return new b0(this);
                }
                throw new IllegalStateException("message == null");
            }
            throw new IllegalStateException("code < 0: " + this.f15480c);
        }

        public a d(b0 b0Var) {
            if (b0Var != null) {
                f("cacheResponse", b0Var);
            }
            this.f15486i = b0Var;
            return this;
        }

        public a g(int i8) {
            this.f15480c = i8;
            return this;
        }

        public a h(q qVar) {
            this.f15482e = qVar;
            return this;
        }

        public a i(String str, String str2) {
            this.f15483f.g(str, str2);
            return this;
        }

        public a j(r rVar) {
            this.f15483f = rVar.f();
            return this;
        }

        public a k(String str) {
            this.f15481d = str;
            return this;
        }

        public a l(b0 b0Var) {
            if (b0Var != null) {
                f("networkResponse", b0Var);
            }
            this.f15485h = b0Var;
            return this;
        }

        public a m(b0 b0Var) {
            if (b0Var != null) {
                e(b0Var);
            }
            this.f15487j = b0Var;
            return this;
        }

        public a n(x xVar) {
            this.f15479b = xVar;
            return this;
        }

        public a o(long j8) {
            this.f15489l = j8;
            return this;
        }

        public a p(z zVar) {
            this.f15478a = zVar;
            return this;
        }

        public a q(long j8) {
            this.f15488k = j8;
            return this;
        }
    }

    b0(a aVar) {
        this.f15465g = aVar.f15478a;
        this.f15466h = aVar.f15479b;
        this.f15467i = aVar.f15480c;
        this.f15468j = aVar.f15481d;
        this.f15469k = aVar.f15482e;
        this.f15470l = aVar.f15483f.e();
        this.f15471m = aVar.f15484g;
        this.f15472n = aVar.f15485h;
        this.f15473o = aVar.f15486i;
        this.f15474p = aVar.f15487j;
        this.f15475q = aVar.f15488k;
        this.f15476r = aVar.f15489l;
    }

    public long C() {
        return this.f15476r;
    }

    public z F() {
        return this.f15465g;
    }

    public long K() {
        return this.f15475q;
    }

    public c0 a() {
        return this.f15471m;
    }

    public c b() {
        c cVar = this.f15477s;
        if (cVar != null) {
            return cVar;
        }
        c cVarK = c.k(this.f15470l);
        this.f15477s = cVarK;
        return cVarK;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        c0 c0Var = this.f15471m;
        if (c0Var == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed");
        }
        c0Var.close();
    }

    public int e() {
        return this.f15467i;
    }

    public q f() {
        return this.f15469k;
    }

    public String h(String str) {
        return l(str, null);
    }

    public String l(String str, String str2) {
        String strC = this.f15470l.c(str);
        return strC != null ? strC : str2;
    }

    public r o() {
        return this.f15470l;
    }

    public boolean r() {
        int i8 = this.f15467i;
        return i8 >= 200 && i8 < 300;
    }

    public String t() {
        return this.f15468j;
    }

    public String toString() {
        return "Response{protocol=" + this.f15466h + ", code=" + this.f15467i + ", message=" + this.f15468j + ", url=" + this.f15465g.i() + '}';
    }

    public a u() {
        return new a(this);
    }

    public b0 y() {
        return this.f15474p;
    }
}
