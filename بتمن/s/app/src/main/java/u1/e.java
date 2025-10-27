package u1;

import java.io.IOException;
import java.util.ArrayList;
import u1.x;
import v0.r3;
import v0.z1;

/* loaded from: classes.dex */
public final class e extends g<Void> {
    private long A;
    private long B;

    /* renamed from: q, reason: collision with root package name */
    private final x f16751q;

    /* renamed from: r, reason: collision with root package name */
    private final long f16752r;

    /* renamed from: s, reason: collision with root package name */
    private final long f16753s;

    /* renamed from: t, reason: collision with root package name */
    private final boolean f16754t;

    /* renamed from: u, reason: collision with root package name */
    private final boolean f16755u;

    /* renamed from: v, reason: collision with root package name */
    private final boolean f16756v;

    /* renamed from: w, reason: collision with root package name */
    private final ArrayList<d> f16757w;

    /* renamed from: x, reason: collision with root package name */
    private final r3.d f16758x;

    /* renamed from: y, reason: collision with root package name */
    private a f16759y;

    /* renamed from: z, reason: collision with root package name */
    private b f16760z;

    private static final class a extends o {

        /* renamed from: j, reason: collision with root package name */
        private final long f16761j;

        /* renamed from: k, reason: collision with root package name */
        private final long f16762k;

        /* renamed from: l, reason: collision with root package name */
        private final long f16763l;

        /* renamed from: m, reason: collision with root package name */
        private final boolean f16764m;

        public a(r3 r3Var, long j8, long j9) throws b {
            super(r3Var);
            boolean z8 = false;
            if (r3Var.m() != 1) {
                throw new b(0);
            }
            r3.d dVarR = r3Var.r(0, new r3.d());
            long jMax = Math.max(0L, j8);
            if (!dVarR.f17621r && jMax != 0 && !dVarR.f17617n) {
                throw new b(1);
            }
            long jMax2 = j9 == Long.MIN_VALUE ? dVarR.f17623t : Math.max(0L, j9);
            long j10 = dVarR.f17623t;
            if (j10 != -9223372036854775807L) {
                jMax2 = jMax2 > j10 ? j10 : jMax2;
                if (jMax > jMax2) {
                    throw new b(2);
                }
            }
            this.f16761j = jMax;
            this.f16762k = jMax2;
            this.f16763l = jMax2 == -9223372036854775807L ? -9223372036854775807L : jMax2 - jMax;
            if (dVarR.f17618o && (jMax2 == -9223372036854775807L || (j10 != -9223372036854775807L && jMax2 == j10))) {
                z8 = true;
            }
            this.f16764m = z8;
        }

        @Override // u1.o, v0.r3
        public r3.b k(int i8, r3.b bVar, boolean z8) {
            this.f16905i.k(0, bVar, z8);
            long jQ = bVar.q() - this.f16761j;
            long j8 = this.f16763l;
            return bVar.v(bVar.f17596g, bVar.f17597h, 0, j8 == -9223372036854775807L ? -9223372036854775807L : j8 - jQ, jQ);
        }

        @Override // u1.o, v0.r3
        public r3.d s(int i8, r3.d dVar, long j8) {
            this.f16905i.s(0, dVar, 0L);
            long j9 = dVar.f17626w;
            long j10 = this.f16761j;
            dVar.f17626w = j9 + j10;
            dVar.f17623t = this.f16763l;
            dVar.f17618o = this.f16764m;
            long j11 = dVar.f17622s;
            if (j11 != -9223372036854775807L) {
                long jMax = Math.max(j11, j10);
                dVar.f17622s = jMax;
                long j12 = this.f16762k;
                if (j12 != -9223372036854775807L) {
                    jMax = Math.min(jMax, j12);
                }
                dVar.f17622s = jMax;
                dVar.f17622s = jMax - this.f16761j;
            }
            long jY0 = p2.m0.Y0(this.f16761j);
            long j13 = dVar.f17614k;
            if (j13 != -9223372036854775807L) {
                dVar.f17614k = j13 + jY0;
            }
            long j14 = dVar.f17615l;
            if (j14 != -9223372036854775807L) {
                dVar.f17615l = j14 + jY0;
            }
            return dVar;
        }
    }

    public static final class b extends IOException {

        /* renamed from: g, reason: collision with root package name */
        public final int f16765g;

        public b(int i8) {
            super("Illegal clipping: " + a(i8));
            this.f16765g = i8;
        }

        private static String a(int i8) {
            return i8 != 0 ? i8 != 1 ? i8 != 2 ? "unknown" : "start exceeds end" : "not seekable to start" : "invalid period count";
        }
    }

    public e(x xVar, long j8, long j9) {
        this(xVar, j8, j9, true, false, false);
    }

    public e(x xVar, long j8, long j9, boolean z8, boolean z9, boolean z10) {
        p2.a.a(j8 >= 0);
        this.f16751q = (x) p2.a.e(xVar);
        this.f16752r = j8;
        this.f16753s = j9;
        this.f16754t = z8;
        this.f16755u = z9;
        this.f16756v = z10;
        this.f16757w = new ArrayList<>();
        this.f16758x = new r3.d();
    }

    private void Q(r3 r3Var) {
        long j8;
        long j9;
        r3Var.r(0, this.f16758x);
        long jG = this.f16758x.g();
        if (this.f16759y == null || this.f16757w.isEmpty() || this.f16755u) {
            long j10 = this.f16752r;
            long j11 = this.f16753s;
            if (this.f16756v) {
                long jE = this.f16758x.e();
                j10 += jE;
                j11 += jE;
            }
            this.A = jG + j10;
            this.B = this.f16753s != Long.MIN_VALUE ? jG + j11 : Long.MIN_VALUE;
            int size = this.f16757w.size();
            for (int i8 = 0; i8 < size; i8++) {
                this.f16757w.get(i8).w(this.A, this.B);
            }
            j8 = j10;
            j9 = j11;
        } else {
            long j12 = this.A - jG;
            j9 = this.f16753s != Long.MIN_VALUE ? this.B - jG : Long.MIN_VALUE;
            j8 = j12;
        }
        try {
            a aVar = new a(r3Var, j8, j9);
            this.f16759y = aVar;
            D(aVar);
        } catch (b e8) {
            this.f16760z = e8;
            for (int i9 = 0; i9 < this.f16757w.size(); i9++) {
                this.f16757w.get(i9).t(this.f16760z);
            }
        }
    }

    @Override // u1.g, u1.a
    protected void C(o2.q0 q0Var) {
        super.C(q0Var);
        N(null, this.f16751q);
    }

    @Override // u1.g, u1.a
    protected void E() {
        super.E();
        this.f16760z = null;
        this.f16759y = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // u1.g
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public void L(Void r12, x xVar, r3 r3Var) {
        if (this.f16760z != null) {
            return;
        }
        Q(r3Var);
    }

    @Override // u1.x
    public z1 g() {
        return this.f16751q.g();
    }

    @Override // u1.x
    public void j(u uVar) {
        p2.a.f(this.f16757w.remove(uVar));
        this.f16751q.j(((d) uVar).f16737g);
        if (!this.f16757w.isEmpty() || this.f16755u) {
            return;
        }
        Q(((a) p2.a.e(this.f16759y)).f16905i);
    }

    @Override // u1.g, u1.x
    public void l() throws IOException {
        b bVar = this.f16760z;
        if (bVar != null) {
            throw bVar;
        }
        super.l();
    }

    @Override // u1.x
    public u p(x.b bVar, o2.b bVar2, long j8) {
        d dVar = new d(this.f16751q.p(bVar, bVar2, j8), this.f16754t, this.A, this.B);
        this.f16757w.add(dVar);
        return dVar;
    }
}
