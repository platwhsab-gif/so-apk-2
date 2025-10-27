package z1;

import java.io.IOException;
import u1.p0;
import v0.s1;

/* loaded from: classes.dex */
final class l implements p0 {

    /* renamed from: g, reason: collision with root package name */
    private final int f19300g;

    /* renamed from: h, reason: collision with root package name */
    private final p f19301h;

    /* renamed from: i, reason: collision with root package name */
    private int f19302i = -1;

    public l(p pVar, int i8) {
        this.f19301h = pVar;
        this.f19300g = i8;
    }

    private boolean c() {
        int i8 = this.f19302i;
        return (i8 == -1 || i8 == -3 || i8 == -2) ? false : true;
    }

    @Override // u1.p0
    public boolean F() {
        return this.f19302i == -3 || (c() && this.f19301h.Q(this.f19302i));
    }

    public void a() {
        p2.a.a(this.f19302i == -1);
        this.f19302i = this.f19301h.y(this.f19300g);
    }

    @Override // u1.p0
    public void b() throws IOException {
        int i8 = this.f19302i;
        if (i8 == -2) {
            throw new q(this.f19301h.q().b(this.f19300g).b(0).f17538r);
        }
        if (i8 == -1) {
            this.f19301h.U();
        } else if (i8 != -3) {
            this.f19301h.V(i8);
        }
    }

    @Override // u1.p0
    public int d(long j8) {
        if (c()) {
            return this.f19301h.o0(this.f19302i, j8);
        }
        return 0;
    }

    public void e() {
        if (this.f19302i != -1) {
            this.f19301h.p0(this.f19300g);
            this.f19302i = -1;
        }
    }

    @Override // u1.p0
    public int j(s1 s1Var, y0.g gVar, int i8) {
        if (this.f19302i == -3) {
            gVar.j(4);
            return -4;
        }
        if (c()) {
            return this.f19301h.e0(this.f19302i, s1Var, gVar, i8);
        }
        return -3;
    }
}
