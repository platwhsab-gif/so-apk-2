package k1;

import k1.i0;
import p2.m0;

/* loaded from: classes.dex */
public final class c0 implements i0 {

    /* renamed from: a, reason: collision with root package name */
    private final b0 f13600a;

    /* renamed from: b, reason: collision with root package name */
    private final p2.a0 f13601b = new p2.a0(32);

    /* renamed from: c, reason: collision with root package name */
    private int f13602c;

    /* renamed from: d, reason: collision with root package name */
    private int f13603d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f13604e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f13605f;

    public c0(b0 b0Var) {
        this.f13600a = b0Var;
    }

    @Override // k1.i0
    public void a(p2.i0 i0Var, a1.n nVar, i0.d dVar) {
        this.f13600a.a(i0Var, nVar, dVar);
        this.f13605f = true;
    }

    @Override // k1.i0
    public void b() {
        this.f13605f = true;
    }

    @Override // k1.i0
    public void c(p2.a0 a0Var, int i8) {
        boolean z8 = (i8 & 1) != 0;
        int iE = z8 ? a0Var.e() + a0Var.C() : -1;
        if (this.f13605f) {
            if (!z8) {
                return;
            }
            this.f13605f = false;
            a0Var.O(iE);
            this.f13603d = 0;
        }
        while (a0Var.a() > 0) {
            int i9 = this.f13603d;
            if (i9 < 3) {
                if (i9 == 0) {
                    int iC = a0Var.C();
                    a0Var.O(a0Var.e() - 1);
                    if (iC == 255) {
                        this.f13605f = true;
                        return;
                    }
                }
                int iMin = Math.min(a0Var.a(), 3 - this.f13603d);
                a0Var.j(this.f13601b.d(), this.f13603d, iMin);
                int i10 = this.f13603d + iMin;
                this.f13603d = i10;
                if (i10 == 3) {
                    this.f13601b.O(0);
                    this.f13601b.N(3);
                    this.f13601b.P(1);
                    int iC2 = this.f13601b.C();
                    int iC3 = this.f13601b.C();
                    this.f13604e = (iC2 & 128) != 0;
                    this.f13602c = (((iC2 & 15) << 8) | iC3) + 3;
                    int iB = this.f13601b.b();
                    int i11 = this.f13602c;
                    if (iB < i11) {
                        this.f13601b.c(Math.min(4098, Math.max(i11, this.f13601b.b() * 2)));
                    }
                }
            } else {
                int iMin2 = Math.min(a0Var.a(), this.f13602c - this.f13603d);
                a0Var.j(this.f13601b.d(), this.f13603d, iMin2);
                int i12 = this.f13603d + iMin2;
                this.f13603d = i12;
                int i13 = this.f13602c;
                if (i12 != i13) {
                    continue;
                } else {
                    if (!this.f13604e) {
                        this.f13601b.N(i13);
                    } else {
                        if (m0.t(this.f13601b.d(), 0, this.f13602c, -1) != 0) {
                            this.f13605f = true;
                            return;
                        }
                        this.f13601b.N(this.f13602c - 4);
                    }
                    this.f13601b.O(0);
                    this.f13600a.c(this.f13601b);
                    this.f13603d = 0;
                }
            }
        }
    }
}
