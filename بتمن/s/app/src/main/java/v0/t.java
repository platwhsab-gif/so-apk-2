package v0;

import android.content.Context;
import android.os.Looper;
import u1.x;
import v0.k;
import v0.t;

/* loaded from: classes.dex */
public interface t extends u2 {

    public interface a {
        void G(boolean z8);

        void z(boolean z8);
    }

    public static final class b {
        boolean A;
        boolean B;

        /* renamed from: a, reason: collision with root package name */
        final Context f17632a;

        /* renamed from: b, reason: collision with root package name */
        p2.d f17633b;

        /* renamed from: c, reason: collision with root package name */
        long f17634c;

        /* renamed from: d, reason: collision with root package name */
        s2.o<h3> f17635d;

        /* renamed from: e, reason: collision with root package name */
        s2.o<x.a> f17636e;

        /* renamed from: f, reason: collision with root package name */
        s2.o<n2.c0> f17637f;

        /* renamed from: g, reason: collision with root package name */
        s2.o<x1> f17638g;

        /* renamed from: h, reason: collision with root package name */
        s2.o<o2.f> f17639h;

        /* renamed from: i, reason: collision with root package name */
        s2.f<p2.d, w0.a> f17640i;

        /* renamed from: j, reason: collision with root package name */
        Looper f17641j;

        /* renamed from: k, reason: collision with root package name */
        p2.c0 f17642k;

        /* renamed from: l, reason: collision with root package name */
        x0.e f17643l;

        /* renamed from: m, reason: collision with root package name */
        boolean f17644m;

        /* renamed from: n, reason: collision with root package name */
        int f17645n;

        /* renamed from: o, reason: collision with root package name */
        boolean f17646o;

        /* renamed from: p, reason: collision with root package name */
        boolean f17647p;

        /* renamed from: q, reason: collision with root package name */
        int f17648q;

        /* renamed from: r, reason: collision with root package name */
        int f17649r;

        /* renamed from: s, reason: collision with root package name */
        boolean f17650s;

        /* renamed from: t, reason: collision with root package name */
        i3 f17651t;

        /* renamed from: u, reason: collision with root package name */
        long f17652u;

        /* renamed from: v, reason: collision with root package name */
        long f17653v;

        /* renamed from: w, reason: collision with root package name */
        w1 f17654w;

        /* renamed from: x, reason: collision with root package name */
        long f17655x;

        /* renamed from: y, reason: collision with root package name */
        long f17656y;

        /* renamed from: z, reason: collision with root package name */
        boolean f17657z;

        public b(final Context context) {
            this(context, new s2.o() { // from class: v0.w
                @Override // s2.o
                public final Object get() {
                    return t.b.h(context);
                }
            }, new s2.o() { // from class: v0.y
                @Override // s2.o
                public final Object get() {
                    return t.b.i(context);
                }
            });
        }

        private b(final Context context, s2.o<h3> oVar, s2.o<x.a> oVar2) {
            this(context, oVar, oVar2, new s2.o() { // from class: v0.x
                @Override // s2.o
                public final Object get() {
                    return t.b.j(context);
                }
            }, new s2.o() { // from class: v0.a0
                @Override // s2.o
                public final Object get() {
                    return new l();
                }
            }, new s2.o() { // from class: v0.v
                @Override // s2.o
                public final Object get() {
                    return o2.s.n(context);
                }
            }, new s2.f() { // from class: v0.u
                @Override // s2.f
                public final Object apply(Object obj) {
                    return new w0.p1((p2.d) obj);
                }
            });
        }

        private b(Context context, s2.o<h3> oVar, s2.o<x.a> oVar2, s2.o<n2.c0> oVar3, s2.o<x1> oVar4, s2.o<o2.f> oVar5, s2.f<p2.d, w0.a> fVar) {
            this.f17632a = context;
            this.f17635d = oVar;
            this.f17636e = oVar2;
            this.f17637f = oVar3;
            this.f17638g = oVar4;
            this.f17639h = oVar5;
            this.f17640i = fVar;
            this.f17641j = p2.m0.Q();
            this.f17643l = x0.e.f18442m;
            this.f17645n = 0;
            this.f17648q = 1;
            this.f17649r = 0;
            this.f17650s = true;
            this.f17651t = i3.f17317g;
            this.f17652u = 5000L;
            this.f17653v = 15000L;
            this.f17654w = new k.b().a();
            this.f17633b = p2.d.f15806a;
            this.f17655x = 500L;
            this.f17656y = 2000L;
            this.A = true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ h3 h(Context context) {
            return new n(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ x.a i(Context context) {
            return new u1.m(context, new a1.i());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ n2.c0 j(Context context) {
            return new n2.m(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ x1 l(x1 x1Var) {
            return x1Var;
        }

        public t f() {
            p2.a.f(!this.B);
            this.B = true;
            return new b1(this, null);
        }

        j3 g() {
            p2.a.f(!this.B);
            this.B = true;
            return new j3(this);
        }

        public b m(w1 w1Var) {
            p2.a.f(!this.B);
            this.f17654w = w1Var;
            return this;
        }

        public b n(final x1 x1Var) {
            p2.a.f(!this.B);
            this.f17638g = new s2.o() { // from class: v0.z
                @Override // s2.o
                public final Object get() {
                    return t.b.l(x1Var);
                }
            };
            return this;
        }
    }

    void c(u1.x xVar);

    void d(x0.e eVar, boolean z8);

    r1 t();
}
