package k1;

import java.util.Collections;
import java.util.List;
import k1.i0;
import v0.r1;

/* loaded from: classes.dex */
public final class l implements m {

    /* renamed from: a, reason: collision with root package name */
    private final List<i0.a> f13730a;

    /* renamed from: b, reason: collision with root package name */
    private final a1.e0[] f13731b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f13732c;

    /* renamed from: d, reason: collision with root package name */
    private int f13733d;

    /* renamed from: e, reason: collision with root package name */
    private int f13734e;

    /* renamed from: f, reason: collision with root package name */
    private long f13735f = -9223372036854775807L;

    public l(List<i0.a> list) {
        this.f13730a = list;
        this.f13731b = new a1.e0[list.size()];
    }

    private boolean a(p2.a0 a0Var, int i8) {
        if (a0Var.a() == 0) {
            return false;
        }
        if (a0Var.C() != i8) {
            this.f13732c = false;
        }
        this.f13733d--;
        return this.f13732c;
    }

    @Override // k1.m
    public void b() {
        this.f13732c = false;
        this.f13735f = -9223372036854775807L;
    }

    @Override // k1.m
    public void c(p2.a0 a0Var) {
        if (this.f13732c) {
            if (this.f13733d != 2 || a(a0Var, 32)) {
                if (this.f13733d != 1 || a(a0Var, 0)) {
                    int iE = a0Var.e();
                    int iA = a0Var.a();
                    for (a1.e0 e0Var : this.f13731b) {
                        a0Var.O(iE);
                        e0Var.d(a0Var, iA);
                    }
                    this.f13734e += iA;
                }
            }
        }
    }

    @Override // k1.m
    public void d() {
        if (this.f13732c) {
            if (this.f13735f != -9223372036854775807L) {
                for (a1.e0 e0Var : this.f13731b) {
                    e0Var.f(this.f13735f, 1, this.f13734e, 0, null);
                }
            }
            this.f13732c = false;
        }
    }

    @Override // k1.m
    public void e(a1.n nVar, i0.d dVar) {
        for (int i8 = 0; i8 < this.f13731b.length; i8++) {
            i0.a aVar = this.f13730a.get(i8);
            dVar.a();
            a1.e0 e0VarD = nVar.d(dVar.c(), 3);
            e0VarD.b(new r1.b().S(dVar.b()).e0("application/dvbsubs").T(Collections.singletonList(aVar.f13705c)).V(aVar.f13703a).E());
            this.f13731b[i8] = e0VarD;
        }
    }

    @Override // k1.m
    public void f(long j8, int i8) {
        if ((i8 & 4) == 0) {
            return;
        }
        this.f13732c = true;
        if (j8 != -9223372036854775807L) {
            this.f13735f = j8;
        }
        this.f13734e = 0;
        this.f13733d = 2;
    }
}
