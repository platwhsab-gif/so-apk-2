package j1;

import a1.b0;
import a1.m;
import a1.s;
import a1.t;
import a1.u;
import a1.v;
import j1.i;
import java.util.Arrays;
import p2.a0;
import p2.m0;

/* loaded from: classes.dex */
final class b extends i {

    /* renamed from: n, reason: collision with root package name */
    private v f13426n;

    /* renamed from: o, reason: collision with root package name */
    private a f13427o;

    private static final class a implements g {

        /* renamed from: a, reason: collision with root package name */
        private v f13428a;

        /* renamed from: b, reason: collision with root package name */
        private v.a f13429b;

        /* renamed from: c, reason: collision with root package name */
        private long f13430c = -1;

        /* renamed from: d, reason: collision with root package name */
        private long f13431d = -1;

        public a(v vVar, v.a aVar) {
            this.f13428a = vVar;
            this.f13429b = aVar;
        }

        @Override // j1.g
        public b0 a() {
            p2.a.f(this.f13430c != -1);
            return new u(this.f13428a, this.f13430c);
        }

        @Override // j1.g
        public long b(m mVar) {
            long j8 = this.f13431d;
            if (j8 < 0) {
                return -1L;
            }
            long j9 = -(j8 + 2);
            this.f13431d = -1L;
            return j9;
        }

        @Override // j1.g
        public void c(long j8) {
            long[] jArr = this.f13429b.f201a;
            this.f13431d = jArr[m0.i(jArr, j8, true, true)];
        }

        public void d(long j8) {
            this.f13430c = j8;
        }
    }

    b() {
    }

    private int n(a0 a0Var) {
        int i8 = (a0Var.d()[2] & 255) >> 4;
        if (i8 == 6 || i8 == 7) {
            a0Var.P(4);
            a0Var.J();
        }
        int iJ = s.j(a0Var, i8);
        a0Var.O(0);
        return iJ;
    }

    private static boolean o(byte[] bArr) {
        return bArr[0] == -1;
    }

    public static boolean p(a0 a0Var) {
        return a0Var.a() >= 5 && a0Var.C() == 127 && a0Var.E() == 1179402563;
    }

    @Override // j1.i
    protected long f(a0 a0Var) {
        if (o(a0Var.d())) {
            return n(a0Var);
        }
        return -1L;
    }

    @Override // j1.i
    protected boolean i(a0 a0Var, long j8, i.b bVar) {
        byte[] bArrD = a0Var.d();
        v vVar = this.f13426n;
        if (vVar == null) {
            v vVar2 = new v(bArrD, 17);
            this.f13426n = vVar2;
            bVar.f13469a = vVar2.g(Arrays.copyOfRange(bArrD, 9, a0Var.f()), null);
            return true;
        }
        if ((bArrD[0] & 127) == 3) {
            v.a aVarG = t.g(a0Var);
            v vVarB = vVar.b(aVarG);
            this.f13426n = vVarB;
            this.f13427o = new a(vVarB, aVarG);
            return true;
        }
        if (!o(bArrD)) {
            return true;
        }
        a aVar = this.f13427o;
        if (aVar != null) {
            aVar.d(j8);
            bVar.f13470b = this.f13427o;
        }
        p2.a.e(bVar.f13469a);
        return false;
    }

    @Override // j1.i
    protected void l(boolean z8) {
        super.l(z8);
        if (z8) {
            this.f13426n = null;
            this.f13427o = null;
        }
    }
}
