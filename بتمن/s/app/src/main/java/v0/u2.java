package v0;

import android.os.Bundle;
import android.view.Surface;
import com.google.android.exoplayer2.metadata.Metadata;
import java.util.ArrayList;
import java.util.List;
import p2.l;
import v0.i;
import v0.u2;

/* loaded from: classes.dex */
public interface u2 {

    public static final class b implements i {

        /* renamed from: h, reason: collision with root package name */
        public static final b f17672h = new a().e();

        /* renamed from: i, reason: collision with root package name */
        public static final i.a<b> f17673i = new i.a() { // from class: v0.v2
            @Override // v0.i.a
            public final i a(Bundle bundle) {
                return u2.b.c(bundle);
            }
        };

        /* renamed from: g, reason: collision with root package name */
        private final p2.l f17674g;

        public static final class a {

            /* renamed from: b, reason: collision with root package name */
            private static final int[] f17675b = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31};

            /* renamed from: a, reason: collision with root package name */
            private final l.b f17676a = new l.b();

            public a a(int i8) {
                this.f17676a.a(i8);
                return this;
            }

            public a b(b bVar) {
                this.f17676a.b(bVar.f17674g);
                return this;
            }

            public a c(int... iArr) {
                this.f17676a.c(iArr);
                return this;
            }

            public a d(int i8, boolean z8) {
                this.f17676a.d(i8, z8);
                return this;
            }

            public b e() {
                return new b(this.f17676a.e());
            }
        }

        private b(p2.l lVar) {
            this.f17674g = lVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b c(Bundle bundle) {
            ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(d(0));
            if (integerArrayList == null) {
                return f17672h;
            }
            a aVar = new a();
            for (int i8 = 0; i8 < integerArrayList.size(); i8++) {
                aVar.a(integerArrayList.get(i8).intValue());
            }
            return aVar.e();
        }

        private static String d(int i8) {
            return Integer.toString(i8, 36);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                return this.f17674g.equals(((b) obj).f17674g);
            }
            return false;
        }

        public int hashCode() {
            return this.f17674g.hashCode();
        }
    }

    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        private final p2.l f17677a;

        public c(p2.l lVar) {
            this.f17677a = lVar;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof c) {
                return this.f17677a.equals(((c) obj).f17677a);
            }
            return false;
        }

        public int hashCode() {
            return this.f17677a.hashCode();
        }
    }

    public interface d {
        @Deprecated
        void A(boolean z8);

        void A0(int i8);

        @Deprecated
        void B(int i8);

        void D(boolean z8);

        @Deprecated
        void E();

        void H(float f8);

        void I(int i8);

        void J(x0.e eVar);

        void M(boolean z8);

        void N(w3 w3Var);

        void P(int i8, boolean z8);

        @Deprecated
        void Q(boolean z8, int i8);

        void T(p pVar);

        void X(q2 q2Var);

        void Y(u2 u2Var, c cVar);

        void Z();

        void b(boolean z8);

        void b0(r3 r3Var, int i8);

        void c0(boolean z8, int i8);

        void d0(e eVar, e eVar2, int i8);

        void e0(int i8, int i9);

        void f0(q2 q2Var);

        void h(q2.y yVar);

        void k(Metadata metadata);

        void l0(e2 e2Var);

        void m(d2.e eVar);

        void m0(z1 z1Var, int i8);

        void n0(b bVar);

        void o(t2 t2Var);

        void o0(boolean z8);

        @Deprecated
        void q(List<d2.b> list);

        void z(int i8);
    }

    public static final class e implements i {

        /* renamed from: q, reason: collision with root package name */
        public static final i.a<e> f17678q = new i.a() { // from class: v0.x2
            @Override // v0.i.a
            public final i a(Bundle bundle) {
                return u2.e.b(bundle);
            }
        };

        /* renamed from: g, reason: collision with root package name */
        public final Object f17679g;

        /* renamed from: h, reason: collision with root package name */
        @Deprecated
        public final int f17680h;

        /* renamed from: i, reason: collision with root package name */
        public final int f17681i;

        /* renamed from: j, reason: collision with root package name */
        public final z1 f17682j;

        /* renamed from: k, reason: collision with root package name */
        public final Object f17683k;

        /* renamed from: l, reason: collision with root package name */
        public final int f17684l;

        /* renamed from: m, reason: collision with root package name */
        public final long f17685m;

        /* renamed from: n, reason: collision with root package name */
        public final long f17686n;

        /* renamed from: o, reason: collision with root package name */
        public final int f17687o;

        /* renamed from: p, reason: collision with root package name */
        public final int f17688p;

        public e(Object obj, int i8, z1 z1Var, Object obj2, int i9, long j8, long j9, int i10, int i11) {
            this.f17679g = obj;
            this.f17680h = i8;
            this.f17681i = i8;
            this.f17682j = z1Var;
            this.f17683k = obj2;
            this.f17684l = i9;
            this.f17685m = j8;
            this.f17686n = j9;
            this.f17687o = i10;
            this.f17688p = i11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static e b(Bundle bundle) {
            int i8 = bundle.getInt(c(0), -1);
            Bundle bundle2 = bundle.getBundle(c(1));
            return new e(null, i8, bundle2 == null ? null : (z1) z1.f17742p.a(bundle2), null, bundle.getInt(c(2), -1), bundle.getLong(c(3), -9223372036854775807L), bundle.getLong(c(4), -9223372036854775807L), bundle.getInt(c(5), -1), bundle.getInt(c(6), -1));
        }

        private static String c(int i8) {
            return Integer.toString(i8, 36);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || e.class != obj.getClass()) {
                return false;
            }
            e eVar = (e) obj;
            return this.f17681i == eVar.f17681i && this.f17684l == eVar.f17684l && this.f17685m == eVar.f17685m && this.f17686n == eVar.f17686n && this.f17687o == eVar.f17687o && this.f17688p == eVar.f17688p && s2.i.a(this.f17679g, eVar.f17679g) && s2.i.a(this.f17683k, eVar.f17683k) && s2.i.a(this.f17682j, eVar.f17682j);
        }

        public int hashCode() {
            return s2.i.b(this.f17679g, Integer.valueOf(this.f17681i), this.f17682j, this.f17683k, Integer.valueOf(this.f17684l), Long.valueOf(this.f17685m), Long.valueOf(this.f17686n), Integer.valueOf(this.f17687o), Integer.valueOf(this.f17688p));
        }
    }

    r3 A();

    boolean B();

    void C(d dVar);

    void D();

    boolean E();

    int L0();

    void W(int i8);

    void a();

    void b(t2 t2Var);

    void e(float f8);

    void f(Surface surface);

    boolean g();

    long getCurrentPosition();

    long getDuration();

    long h();

    void i(int i8, long j8);

    boolean j();

    int k();

    boolean l();

    int m();

    q2 n();

    void n0(long j8);

    void o(boolean z8);

    long p();

    int q();

    long r();

    boolean s();

    void stop();

    w3 u();

    boolean v();

    int w();

    int x();

    boolean y();

    int z();
}
