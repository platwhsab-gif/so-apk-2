package y1;

import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.List;
import p2.m0;
import v0.r1;

/* loaded from: classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    final i f19090a;

    /* renamed from: b, reason: collision with root package name */
    final long f19091b;

    /* renamed from: c, reason: collision with root package name */
    final long f19092c;

    public static abstract class a extends k {

        /* renamed from: d, reason: collision with root package name */
        final long f19093d;

        /* renamed from: e, reason: collision with root package name */
        final long f19094e;

        /* renamed from: f, reason: collision with root package name */
        final List<d> f19095f;

        /* renamed from: g, reason: collision with root package name */
        private final long f19096g;

        /* renamed from: h, reason: collision with root package name */
        private final long f19097h;

        /* renamed from: i, reason: collision with root package name */
        final long f19098i;

        public a(i iVar, long j8, long j9, long j10, long j11, List<d> list, long j12, long j13, long j14) {
            super(iVar, j8, j9);
            this.f19093d = j10;
            this.f19094e = j11;
            this.f19095f = list;
            this.f19098i = j12;
            this.f19096g = j13;
            this.f19097h = j14;
        }

        public long c(long j8, long j9) {
            long jG = g(j8);
            return jG != -1 ? jG : (int) (i((j9 - this.f19097h) + this.f19098i, j8) - d(j8, j9));
        }

        public long d(long j8, long j9) {
            if (g(j8) == -1) {
                long j10 = this.f19096g;
                if (j10 != -9223372036854775807L) {
                    return Math.max(e(), i((j9 - this.f19097h) - j10, j8));
                }
            }
            return e();
        }

        public long e() {
            return this.f19093d;
        }

        public long f(long j8, long j9) {
            if (this.f19095f != null) {
                return -9223372036854775807L;
            }
            long jD = d(j8, j9) + c(j8, j9);
            return (j(jD) + h(jD, j8)) - this.f19098i;
        }

        public abstract long g(long j8);

        public final long h(long j8, long j9) {
            List<d> list = this.f19095f;
            if (list != null) {
                return (list.get((int) (j8 - this.f19093d)).f19104b * 1000000) / this.f19091b;
            }
            long jG = g(j9);
            return (jG == -1 || j8 != (e() + jG) - 1) ? (this.f19094e * 1000000) / this.f19091b : j9 - j(j8);
        }

        public long i(long j8, long j9) {
            long jE = e();
            long jG = g(j9);
            if (jG == 0) {
                return jE;
            }
            if (this.f19095f == null) {
                long j10 = this.f19093d + (j8 / ((this.f19094e * 1000000) / this.f19091b));
                return j10 < jE ? jE : jG == -1 ? j10 : Math.min(j10, (jE + jG) - 1);
            }
            long j11 = (jG + jE) - 1;
            long j12 = jE;
            while (j12 <= j11) {
                long j13 = ((j11 - j12) / 2) + j12;
                long j14 = j(j13);
                if (j14 < j8) {
                    j12 = j13 + 1;
                } else {
                    if (j14 <= j8) {
                        return j13;
                    }
                    j11 = j13 - 1;
                }
            }
            return j12 == jE ? j12 : j11;
        }

        public final long j(long j8) {
            List<d> list = this.f19095f;
            return m0.N0(list != null ? list.get((int) (j8 - this.f19093d)).f19103a - this.f19092c : (j8 - this.f19093d) * this.f19094e, 1000000L, this.f19091b);
        }

        public abstract i k(j jVar, long j8);

        public boolean l() {
            return this.f19095f != null;
        }
    }

    public static final class b extends a {

        /* renamed from: j, reason: collision with root package name */
        final List<i> f19099j;

        public b(i iVar, long j8, long j9, long j10, long j11, List<d> list, long j12, List<i> list2, long j13, long j14) {
            super(iVar, j8, j9, j10, j11, list, j12, j13, j14);
            this.f19099j = list2;
        }

        @Override // y1.k.a
        public long g(long j8) {
            return this.f19099j.size();
        }

        @Override // y1.k.a
        public i k(j jVar, long j8) {
            return this.f19099j.get((int) (j8 - this.f19093d));
        }

        @Override // y1.k.a
        public boolean l() {
            return true;
        }
    }

    public static final class c extends a {

        /* renamed from: j, reason: collision with root package name */
        final n f19100j;

        /* renamed from: k, reason: collision with root package name */
        final n f19101k;

        /* renamed from: l, reason: collision with root package name */
        final long f19102l;

        public c(i iVar, long j8, long j9, long j10, long j11, long j12, List<d> list, long j13, n nVar, n nVar2, long j14, long j15) {
            super(iVar, j8, j9, j10, j12, list, j13, j14, j15);
            this.f19100j = nVar;
            this.f19101k = nVar2;
            this.f19102l = j11;
        }

        @Override // y1.k
        public i a(j jVar) {
            n nVar = this.f19100j;
            if (nVar == null) {
                return super.a(jVar);
            }
            r1 r1Var = jVar.f19077b;
            return new i(nVar.a(r1Var.f17527g, 0L, r1Var.f17534n, 0L), 0L, -1L);
        }

        @Override // y1.k.a
        public long g(long j8) {
            if (this.f19095f != null) {
                return r0.size();
            }
            long j9 = this.f19102l;
            if (j9 != -1) {
                return (j9 - this.f19093d) + 1;
            }
            if (j8 != -9223372036854775807L) {
                return t2.a.a(BigInteger.valueOf(j8).multiply(BigInteger.valueOf(this.f19091b)), BigInteger.valueOf(this.f19094e).multiply(BigInteger.valueOf(1000000L)), RoundingMode.CEILING).longValue();
            }
            return -1L;
        }

        @Override // y1.k.a
        public i k(j jVar, long j8) {
            List<d> list = this.f19095f;
            long j9 = list != null ? list.get((int) (j8 - this.f19093d)).f19103a : (j8 - this.f19093d) * this.f19094e;
            n nVar = this.f19101k;
            r1 r1Var = jVar.f19077b;
            return new i(nVar.a(r1Var.f17527g, j8, r1Var.f17534n, j9), 0L, -1L);
        }
    }

    public static final class d {

        /* renamed from: a, reason: collision with root package name */
        final long f19103a;

        /* renamed from: b, reason: collision with root package name */
        final long f19104b;

        public d(long j8, long j9) {
            this.f19103a = j8;
            this.f19104b = j9;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || d.class != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            return this.f19103a == dVar.f19103a && this.f19104b == dVar.f19104b;
        }

        public int hashCode() {
            return (((int) this.f19103a) * 31) + ((int) this.f19104b);
        }
    }

    public static class e extends k {

        /* renamed from: d, reason: collision with root package name */
        final long f19105d;

        /* renamed from: e, reason: collision with root package name */
        final long f19106e;

        public e() {
            this(null, 1L, 0L, 0L, 0L);
        }

        public e(i iVar, long j8, long j9, long j10, long j11) {
            super(iVar, j8, j9);
            this.f19105d = j10;
            this.f19106e = j11;
        }

        public i c() {
            long j8 = this.f19106e;
            if (j8 <= 0) {
                return null;
            }
            return new i(null, this.f19105d, j8);
        }
    }

    public k(i iVar, long j8, long j9) {
        this.f19090a = iVar;
        this.f19091b = j8;
        this.f19092c = j9;
    }

    public i a(j jVar) {
        return this.f19090a;
    }

    public long b() {
        return m0.N0(this.f19092c, 1000000L, this.f19091b);
    }
}
