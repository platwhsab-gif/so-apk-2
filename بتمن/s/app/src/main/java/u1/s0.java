package u1;

import android.net.Uri;
import java.util.ArrayList;
import u1.u;
import u1.x;
import v0.i3;
import v0.r1;
import v0.s1;
import v0.z1;

/* loaded from: classes.dex */
public final class s0 extends u1.a {

    /* renamed from: p, reason: collision with root package name */
    private static final r1 f16975p;

    /* renamed from: q, reason: collision with root package name */
    private static final z1 f16976q;

    /* renamed from: r, reason: collision with root package name */
    private static final byte[] f16977r;

    /* renamed from: n, reason: collision with root package name */
    private final long f16978n;

    /* renamed from: o, reason: collision with root package name */
    private final z1 f16979o;

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private long f16980a;

        /* renamed from: b, reason: collision with root package name */
        private Object f16981b;

        public s0 a() {
            p2.a.f(this.f16980a > 0);
            return new s0(this.f16980a, s0.f16976q.b().e(this.f16981b).a());
        }

        public b b(long j8) {
            this.f16980a = j8;
            return this;
        }

        public b c(Object obj) {
            this.f16981b = obj;
            return this;
        }
    }

    private static final class c implements u {

        /* renamed from: i, reason: collision with root package name */
        private static final y0 f16982i = new y0(new w0(s0.f16975p));

        /* renamed from: g, reason: collision with root package name */
        private final long f16983g;

        /* renamed from: h, reason: collision with root package name */
        private final ArrayList<p0> f16984h = new ArrayList<>();

        public c(long j8) {
            this.f16983g = j8;
        }

        private long b(long j8) {
            return p2.m0.r(j8, 0L, this.f16983g);
        }

        @Override // u1.u, u1.q0
        public long a() {
            return Long.MIN_VALUE;
        }

        @Override // u1.u, u1.q0
        public boolean c(long j8) {
            return false;
        }

        @Override // u1.u, u1.q0
        public long e() {
            return Long.MIN_VALUE;
        }

        @Override // u1.u
        public long f(long j8, i3 i3Var) {
            return b(j8);
        }

        @Override // u1.u, u1.q0
        public void g(long j8) {
        }

        @Override // u1.u
        public void i(u.a aVar, long j8) {
            aVar.j(this);
        }

        @Override // u1.u
        public void k() {
        }

        @Override // u1.u
        public long l(long j8) {
            long jB = b(j8);
            for (int i8 = 0; i8 < this.f16984h.size(); i8++) {
                ((d) this.f16984h.get(i8)).a(jB);
            }
            return jB;
        }

        @Override // u1.u, u1.q0
        public boolean n() {
            return false;
        }

        @Override // u1.u
        public long p() {
            return -9223372036854775807L;
        }

        @Override // u1.u
        public y0 q() {
            return f16982i;
        }

        @Override // u1.u
        public void s(long j8, boolean z8) {
        }

        @Override // u1.u
        public long u(n2.t[] tVarArr, boolean[] zArr, p0[] p0VarArr, boolean[] zArr2, long j8) {
            long jB = b(j8);
            for (int i8 = 0; i8 < tVarArr.length; i8++) {
                if (p0VarArr[i8] != null && (tVarArr[i8] == null || !zArr[i8])) {
                    this.f16984h.remove(p0VarArr[i8]);
                    p0VarArr[i8] = null;
                }
                if (p0VarArr[i8] == null && tVarArr[i8] != null) {
                    d dVar = new d(this.f16983g);
                    dVar.a(jB);
                    this.f16984h.add(dVar);
                    p0VarArr[i8] = dVar;
                    zArr2[i8] = true;
                }
            }
            return jB;
        }
    }

    private static final class d implements p0 {

        /* renamed from: g, reason: collision with root package name */
        private final long f16985g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f16986h;

        /* renamed from: i, reason: collision with root package name */
        private long f16987i;

        public d(long j8) {
            this.f16985g = s0.K(j8);
            a(0L);
        }

        @Override // u1.p0
        public boolean F() {
            return true;
        }

        public void a(long j8) {
            this.f16987i = p2.m0.r(s0.K(j8), 0L, this.f16985g);
        }

        @Override // u1.p0
        public void b() {
        }

        @Override // u1.p0
        public int d(long j8) {
            long j9 = this.f16987i;
            a(j8);
            return (int) ((this.f16987i - j9) / s0.f16977r.length);
        }

        @Override // u1.p0
        public int j(s1 s1Var, y0.g gVar, int i8) {
            if (!this.f16986h || (i8 & 2) != 0) {
                s1Var.f17629b = s0.f16975p;
                this.f16986h = true;
                return -5;
            }
            long j8 = this.f16985g;
            long j9 = this.f16987i;
            long j10 = j8 - j9;
            if (j10 == 0) {
                gVar.j(4);
                return -4;
            }
            gVar.f18990k = s0.L(j9);
            gVar.j(1);
            int iMin = (int) Math.min(s0.f16977r.length, j10);
            if ((i8 & 4) == 0) {
                gVar.v(iMin);
                gVar.f18988i.put(s0.f16977r, 0, iMin);
            }
            if ((i8 & 1) == 0) {
                this.f16987i += iMin;
            }
            return -4;
        }
    }

    static {
        r1 r1VarE = new r1.b().e0("audio/raw").H(2).f0(44100).Y(2).E();
        f16975p = r1VarE;
        f16976q = new z1.c().c("SilenceMediaSource").f(Uri.EMPTY).d(r1VarE.f17538r).a();
        f16977r = new byte[p2.m0.d0(2, 2) * 1024];
    }

    private s0(long j8, z1 z1Var) {
        p2.a.a(j8 >= 0);
        this.f16978n = j8;
        this.f16979o = z1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long K(long j8) {
        return p2.m0.d0(2, 2) * ((j8 * 44100) / 1000000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long L(long j8) {
        return ((j8 / p2.m0.d0(2, 2)) * 1000000) / 44100;
    }

    @Override // u1.a
    protected void C(o2.q0 q0Var) {
        D(new t0(this.f16978n, true, false, false, null, this.f16979o));
    }

    @Override // u1.a
    protected void E() {
    }

    @Override // u1.x
    public z1 g() {
        return this.f16979o;
    }

    @Override // u1.x
    public void j(u uVar) {
    }

    @Override // u1.x
    public void l() {
    }

    @Override // u1.x
    public u p(x.b bVar, o2.b bVar2, long j8) {
        return new c(this.f16978n);
    }
}
