package v0;

import android.content.Context;
import android.view.Surface;
import v0.t;
import v0.u2;

@Deprecated
/* loaded from: classes.dex */
public class j3 extends e implements t {

    /* renamed from: b, reason: collision with root package name */
    private final b1 f17328b;

    /* renamed from: c, reason: collision with root package name */
    private final p2.g f17329c;

    @Deprecated
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final t.b f17330a;

        @Deprecated
        public a(Context context) {
            this.f17330a = new t.b(context);
        }

        @Deprecated
        public j3 a() {
            return this.f17330a.g();
        }

        @Deprecated
        public a b(w1 w1Var) {
            this.f17330a.m(w1Var);
            return this;
        }

        @Deprecated
        public a c(x1 x1Var) {
            this.f17330a.n(x1Var);
            return this;
        }
    }

    j3(t.b bVar) {
        p2.g gVar = new p2.g();
        this.f17329c = gVar;
        try {
            this.f17328b = new b1(bVar, this);
            gVar.e();
        } catch (Throwable th) {
            this.f17329c.e();
            throw th;
        }
    }

    private void P() {
        this.f17329c.b();
    }

    @Override // v0.u2
    public r3 A() {
        P();
        return this.f17328b.A();
    }

    @Override // v0.u2
    public boolean B() {
        P();
        return this.f17328b.B();
    }

    @Override // v0.u2
    public void C(u2.d dVar) {
        P();
        this.f17328b.C(dVar);
    }

    @Override // v0.u2
    public void D() {
        P();
        this.f17328b.D();
    }

    @Override // v0.u2
    public int L0() {
        P();
        return this.f17328b.L0();
    }

    public int Q() {
        P();
        return this.f17328b.d1();
    }

    public t2 R() {
        P();
        return this.f17328b.j1();
    }

    @Override // v0.u2
    /* renamed from: S, reason: merged with bridge method [inline-methods] */
    public r n() {
        P();
        return this.f17328b.n();
    }

    public void T(boolean z8) {
        P();
        this.f17328b.c2(z8);
    }

    public void U(boolean z8) {
        P();
        this.f17328b.d2(z8);
    }

    @Override // v0.u2
    public void W(int i8) {
        P();
        this.f17328b.W(i8);
    }

    @Override // v0.u2
    public void a() {
        P();
        this.f17328b.a();
    }

    @Override // v0.u2
    public void b(t2 t2Var) {
        P();
        this.f17328b.b(t2Var);
    }

    @Override // v0.t
    public void c(u1.x xVar) {
        P();
        this.f17328b.c(xVar);
    }

    @Override // v0.t
    public void d(x0.e eVar, boolean z8) {
        P();
        this.f17328b.d(eVar, z8);
    }

    @Override // v0.u2
    public void e(float f8) {
        P();
        this.f17328b.e(f8);
    }

    @Override // v0.u2
    public void f(Surface surface) {
        P();
        this.f17328b.f(surface);
    }

    @Override // v0.u2
    public boolean g() {
        P();
        return this.f17328b.g();
    }

    @Override // v0.u2
    public long getCurrentPosition() {
        P();
        return this.f17328b.getCurrentPosition();
    }

    @Override // v0.u2
    public long getDuration() {
        P();
        return this.f17328b.getDuration();
    }

    @Override // v0.u2
    public long h() {
        P();
        return this.f17328b.h();
    }

    @Override // v0.u2
    public void i(int i8, long j8) {
        P();
        this.f17328b.i(i8, j8);
    }

    @Override // v0.u2
    public boolean j() {
        P();
        return this.f17328b.j();
    }

    @Override // v0.u2
    public int k() {
        P();
        return this.f17328b.k();
    }

    @Override // v0.u2
    public int m() {
        P();
        return this.f17328b.m();
    }

    @Override // v0.u2
    public void o(boolean z8) {
        P();
        this.f17328b.o(z8);
    }

    @Override // v0.u2
    public long p() {
        P();
        return this.f17328b.p();
    }

    @Override // v0.u2
    public int q() {
        P();
        return this.f17328b.q();
    }

    @Override // v0.u2
    public long r() {
        P();
        return this.f17328b.r();
    }

    @Override // v0.u2
    public void stop() {
        P();
        this.f17328b.stop();
    }

    @Override // v0.t
    public r1 t() {
        P();
        return this.f17328b.t();
    }

    @Override // v0.u2
    public w3 u() {
        P();
        return this.f17328b.u();
    }

    @Override // v0.u2
    public int w() {
        P();
        return this.f17328b.w();
    }

    @Override // v0.u2
    public int x() {
        P();
        return this.f17328b.x();
    }

    @Override // v0.u2
    public int z() {
        P();
        return this.f17328b.z();
    }
}
