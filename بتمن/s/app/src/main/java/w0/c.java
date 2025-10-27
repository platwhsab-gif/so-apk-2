package w0;

import android.util.SparseArray;
import com.google.android.exoplayer2.metadata.Metadata;
import java.io.IOException;
import java.util.List;
import u1.x;
import v0.e2;
import v0.q2;
import v0.r3;
import v0.t2;
import v0.u2;
import v0.w3;
import v0.z1;

/* loaded from: classes.dex */
public interface c {

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final long f18014a;

        /* renamed from: b, reason: collision with root package name */
        public final r3 f18015b;

        /* renamed from: c, reason: collision with root package name */
        public final int f18016c;

        /* renamed from: d, reason: collision with root package name */
        public final x.b f18017d;

        /* renamed from: e, reason: collision with root package name */
        public final long f18018e;

        /* renamed from: f, reason: collision with root package name */
        public final r3 f18019f;

        /* renamed from: g, reason: collision with root package name */
        public final int f18020g;

        /* renamed from: h, reason: collision with root package name */
        public final x.b f18021h;

        /* renamed from: i, reason: collision with root package name */
        public final long f18022i;

        /* renamed from: j, reason: collision with root package name */
        public final long f18023j;

        public a(long j8, r3 r3Var, int i8, x.b bVar, long j9, r3 r3Var2, int i9, x.b bVar2, long j10, long j11) {
            this.f18014a = j8;
            this.f18015b = r3Var;
            this.f18016c = i8;
            this.f18017d = bVar;
            this.f18018e = j9;
            this.f18019f = r3Var2;
            this.f18020g = i9;
            this.f18021h = bVar2;
            this.f18022i = j10;
            this.f18023j = j11;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f18014a == aVar.f18014a && this.f18016c == aVar.f18016c && this.f18018e == aVar.f18018e && this.f18020g == aVar.f18020g && this.f18022i == aVar.f18022i && this.f18023j == aVar.f18023j && s2.i.a(this.f18015b, aVar.f18015b) && s2.i.a(this.f18017d, aVar.f18017d) && s2.i.a(this.f18019f, aVar.f18019f) && s2.i.a(this.f18021h, aVar.f18021h);
        }

        public int hashCode() {
            return s2.i.b(Long.valueOf(this.f18014a), this.f18015b, Integer.valueOf(this.f18016c), this.f18017d, Long.valueOf(this.f18018e), this.f18019f, Integer.valueOf(this.f18020g), this.f18021h, Long.valueOf(this.f18022i), Long.valueOf(this.f18023j));
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final p2.l f18024a;

        /* renamed from: b, reason: collision with root package name */
        private final SparseArray<a> f18025b;

        public b(p2.l lVar, SparseArray<a> sparseArray) {
            this.f18024a = lVar;
            SparseArray<a> sparseArray2 = new SparseArray<>(lVar.c());
            for (int i8 = 0; i8 < lVar.c(); i8++) {
                int iB = lVar.b(i8);
                sparseArray2.append(iB, (a) p2.a.e(sparseArray.get(iB)));
            }
            this.f18025b = sparseArray2;
        }

        public boolean a(int i8) {
            return this.f18024a.a(i8);
        }

        public int b(int i8) {
            return this.f18024a.b(i8);
        }

        public a c(int i8) {
            return (a) p2.a.e(this.f18025b.get(i8));
        }

        public int d() {
            return this.f18024a.c();
        }
    }

    void A(a aVar, int i8);

    void B(a aVar, y0.e eVar);

    void C(a aVar, int i8, int i9);

    void E(a aVar, q2 q2Var);

    void F(a aVar, Metadata metadata);

    @Deprecated
    void G(a aVar, int i8, y0.e eVar);

    void H(a aVar, float f8);

    void I(a aVar, boolean z8);

    void J(a aVar, int i8);

    void K(a aVar, long j8);

    void L(a aVar, z1 z1Var, int i8);

    void M(a aVar, x0.e eVar);

    @Deprecated
    void N(a aVar);

    @Deprecated
    void O(a aVar, int i8, int i9, int i10, float f8);

    void P(a aVar);

    void Q(a aVar, y0.e eVar);

    void R(a aVar);

    @Deprecated
    void S(a aVar, int i8, y0.e eVar);

    void T(a aVar, u2.e eVar, u2.e eVar2, int i8);

    void U(a aVar, Exception exc);

    void V(a aVar, u1.q qVar, u1.t tVar);

    void W(a aVar, String str, long j8, long j9);

    void X(a aVar);

    @Deprecated
    void Y(a aVar, v0.r1 r1Var);

    void Z(a aVar, int i8);

    void a(a aVar, Object obj, long j8);

    void b(a aVar, w3 w3Var);

    void b0(a aVar, y0.e eVar);

    @Deprecated
    void c(a aVar, String str, long j8);

    @Deprecated
    void c0(a aVar);

    void d(a aVar, boolean z8);

    void d0(a aVar, int i8, long j8);

    void e(a aVar, Exception exc);

    @Deprecated
    void e0(a aVar, int i8, v0.r1 r1Var);

    void f(a aVar, q2 q2Var);

    void f0(a aVar, boolean z8, int i8);

    @Deprecated
    void g(a aVar);

    void g0(a aVar, u2.b bVar);

    @Deprecated
    void h(a aVar, List<d2.b> list);

    void h0(a aVar, int i8, long j8, long j9);

    void i(a aVar, Exception exc);

    void i0(a aVar, u1.q qVar, u1.t tVar);

    void j(a aVar, String str);

    void j0(a aVar);

    @Deprecated
    void k(a aVar, boolean z8, int i8);

    void k0(u2 u2Var, b bVar);

    void l(a aVar, e2 e2Var);

    @Deprecated
    void l0(a aVar, int i8);

    void m(a aVar, u1.q qVar, u1.t tVar, IOException iOException, boolean z8);

    void m0(a aVar, u1.t tVar);

    void n(a aVar, t2 t2Var);

    void n0(a aVar, y0.e eVar);

    void o(a aVar, int i8, long j8, long j9);

    void o0(a aVar);

    void p(a aVar, v0.r1 r1Var, y0.i iVar);

    @Deprecated
    void p0(a aVar, int i8, String str, long j8);

    void q(a aVar, boolean z8);

    void q0(a aVar, int i8);

    void r(a aVar, d2.e eVar);

    @Deprecated
    void r0(a aVar, boolean z8);

    @Deprecated
    void s(a aVar, String str, long j8);

    void t(a aVar, v0.r1 r1Var, y0.i iVar);

    void t0(a aVar, u1.q qVar, u1.t tVar);

    void u(a aVar, long j8, int i8);

    @Deprecated
    void u0(a aVar, v0.r1 r1Var);

    void v(a aVar, u1.t tVar);

    void v0(a aVar, boolean z8);

    void w(a aVar, v0.p pVar);

    void w0(a aVar, String str, long j8, long j9);

    void x0(a aVar, Exception exc);

    void y(a aVar, int i8);

    void y0(a aVar, q2.y yVar);

    void z(a aVar, String str);

    void z0(a aVar, int i8, boolean z8);
}
