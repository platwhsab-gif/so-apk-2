package e1;

import a1.e0;
import e1.e;
import p2.a0;
import p2.w;
import v0.m2;
import v0.r1;

/* loaded from: classes.dex */
final class f extends e {

    /* renamed from: b, reason: collision with root package name */
    private final a0 f11259b;

    /* renamed from: c, reason: collision with root package name */
    private final a0 f11260c;

    /* renamed from: d, reason: collision with root package name */
    private int f11261d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f11262e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f11263f;

    /* renamed from: g, reason: collision with root package name */
    private int f11264g;

    public f(e0 e0Var) {
        super(e0Var);
        this.f11259b = new a0(w.f15900a);
        this.f11260c = new a0(4);
    }

    @Override // e1.e
    protected boolean b(a0 a0Var) throws e.a {
        int iC = a0Var.C();
        int i8 = (iC >> 4) & 15;
        int i9 = iC & 15;
        if (i9 == 7) {
            this.f11264g = i8;
            return i8 != 5;
        }
        throw new e.a("Video format not supported: " + i9);
    }

    @Override // e1.e
    protected boolean c(a0 a0Var, long j8) throws m2 {
        int iC = a0Var.C();
        long jN = j8 + (a0Var.n() * 1000);
        if (iC == 0 && !this.f11262e) {
            a0 a0Var2 = new a0(new byte[a0Var.a()]);
            a0Var.j(a0Var2.d(), 0, a0Var.a());
            q2.a aVarB = q2.a.b(a0Var2);
            this.f11261d = aVarB.f15980b;
            this.f11258a.b(new r1.b().e0("video/avc").I(aVarB.f15984f).j0(aVarB.f15981c).Q(aVarB.f15982d).a0(aVarB.f15983e).T(aVarB.f15979a).E());
            this.f11262e = true;
            return false;
        }
        if (iC != 1 || !this.f11262e) {
            return false;
        }
        int i8 = this.f11264g == 1 ? 1 : 0;
        if (!this.f11263f && i8 == 0) {
            return false;
        }
        byte[] bArrD = this.f11260c.d();
        bArrD[0] = 0;
        bArrD[1] = 0;
        bArrD[2] = 0;
        int i9 = 4 - this.f11261d;
        int i10 = 0;
        while (a0Var.a() > 0) {
            a0Var.j(this.f11260c.d(), i9, this.f11261d);
            this.f11260c.O(0);
            int iG = this.f11260c.G();
            this.f11259b.O(0);
            this.f11258a.d(this.f11259b, 4);
            this.f11258a.d(a0Var, iG);
            i10 = i10 + 4 + iG;
        }
        this.f11258a.f(jN, i8, i10, 0, null);
        this.f11263f = true;
        return true;
    }
}
