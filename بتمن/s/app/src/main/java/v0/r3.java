package v0;

import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Pair;
import com.google.common.collect.q;
import v0.i;
import v0.r3;
import v0.z1;
import v1.c;

/* loaded from: classes.dex */
public abstract class r3 implements i {

    /* renamed from: g, reason: collision with root package name */
    public static final r3 f17593g = new a();

    /* renamed from: h, reason: collision with root package name */
    public static final i.a<r3> f17594h = new i.a() { // from class: v0.q3
        @Override // v0.i.a
        public final i a(Bundle bundle) {
            return r3.b(bundle);
        }
    };

    class a extends r3 {
        a() {
        }

        @Override // v0.r3
        public int f(Object obj) {
            return -1;
        }

        @Override // v0.r3
        public b k(int i8, b bVar, boolean z8) {
            throw new IndexOutOfBoundsException();
        }

        @Override // v0.r3
        public int m() {
            return 0;
        }

        @Override // v0.r3
        public Object q(int i8) {
            throw new IndexOutOfBoundsException();
        }

        @Override // v0.r3
        public d s(int i8, d dVar, long j8) {
            throw new IndexOutOfBoundsException();
        }

        @Override // v0.r3
        public int t() {
            return 0;
        }
    }

    public static final class b implements i {

        /* renamed from: n, reason: collision with root package name */
        public static final i.a<b> f17595n = new i.a() { // from class: v0.s3
            @Override // v0.i.a
            public final i a(Bundle bundle) {
                return r3.b.c(bundle);
            }
        };

        /* renamed from: g, reason: collision with root package name */
        public Object f17596g;

        /* renamed from: h, reason: collision with root package name */
        public Object f17597h;

        /* renamed from: i, reason: collision with root package name */
        public int f17598i;

        /* renamed from: j, reason: collision with root package name */
        public long f17599j;

        /* renamed from: k, reason: collision with root package name */
        public long f17600k;

        /* renamed from: l, reason: collision with root package name */
        public boolean f17601l;

        /* renamed from: m, reason: collision with root package name */
        private v1.c f17602m = v1.c.f17848m;

        /* JADX INFO: Access modifiers changed from: private */
        public static b c(Bundle bundle) {
            int i8 = bundle.getInt(u(0), 0);
            long j8 = bundle.getLong(u(1), -9223372036854775807L);
            long j9 = bundle.getLong(u(2), 0L);
            boolean z8 = bundle.getBoolean(u(3));
            Bundle bundle2 = bundle.getBundle(u(4));
            v1.c cVar = bundle2 != null ? (v1.c) v1.c.f17850o.a(bundle2) : v1.c.f17848m;
            b bVar = new b();
            bVar.w(null, null, i8, j8, j9, cVar, z8);
            return bVar;
        }

        private static String u(int i8) {
            return Integer.toString(i8, 36);
        }

        public int d(int i8) {
            return this.f17602m.c(i8).f17859h;
        }

        public long e(int i8, int i9) {
            c.a aVarC = this.f17602m.c(i8);
            if (aVarC.f17859h != -1) {
                return aVarC.f17862k[i9];
            }
            return -9223372036854775807L;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !b.class.equals(obj.getClass())) {
                return false;
            }
            b bVar = (b) obj;
            return p2.m0.c(this.f17596g, bVar.f17596g) && p2.m0.c(this.f17597h, bVar.f17597h) && this.f17598i == bVar.f17598i && this.f17599j == bVar.f17599j && this.f17600k == bVar.f17600k && this.f17601l == bVar.f17601l && p2.m0.c(this.f17602m, bVar.f17602m);
        }

        public int f() {
            return this.f17602m.f17852h;
        }

        public int g(long j8) {
            return this.f17602m.d(j8, this.f17599j);
        }

        public int h(long j8) {
            return this.f17602m.e(j8, this.f17599j);
        }

        public int hashCode() {
            Object obj = this.f17596g;
            int iHashCode = (217 + (obj == null ? 0 : obj.hashCode())) * 31;
            Object obj2 = this.f17597h;
            int iHashCode2 = (((iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.f17598i) * 31;
            long j8 = this.f17599j;
            int i8 = (iHashCode2 + ((int) (j8 ^ (j8 >>> 32)))) * 31;
            long j9 = this.f17600k;
            return ((((i8 + ((int) (j9 ^ (j9 >>> 32)))) * 31) + (this.f17601l ? 1 : 0)) * 31) + this.f17602m.hashCode();
        }

        public long i(int i8) {
            return this.f17602m.c(i8).f17858g;
        }

        public long j() {
            return this.f17602m.f17853i;
        }

        public int k(int i8, int i9) {
            c.a aVarC = this.f17602m.c(i8);
            if (aVarC.f17859h != -1) {
                return aVarC.f17861j[i9];
            }
            return 0;
        }

        public long l(int i8) {
            return this.f17602m.c(i8).f17863l;
        }

        public long m() {
            return this.f17599j;
        }

        public int n(int i8) {
            return this.f17602m.c(i8).e();
        }

        public int o(int i8, int i9) {
            return this.f17602m.c(i8).f(i9);
        }

        public long p() {
            return p2.m0.Y0(this.f17600k);
        }

        public long q() {
            return this.f17600k;
        }

        public int r() {
            return this.f17602m.f17855k;
        }

        public boolean s(int i8) {
            return !this.f17602m.c(i8).g();
        }

        public boolean t(int i8) {
            return this.f17602m.c(i8).f17864m;
        }

        public b v(Object obj, Object obj2, int i8, long j8, long j9) {
            return w(obj, obj2, i8, j8, j9, v1.c.f17848m, false);
        }

        public b w(Object obj, Object obj2, int i8, long j8, long j9, v1.c cVar, boolean z8) {
            this.f17596g = obj;
            this.f17597h = obj2;
            this.f17598i = i8;
            this.f17599j = j8;
            this.f17600k = j9;
            this.f17602m = cVar;
            this.f17601l = z8;
            return this;
        }
    }

    public static final class c extends r3 {

        /* renamed from: i, reason: collision with root package name */
        private final com.google.common.collect.q<d> f17603i;

        /* renamed from: j, reason: collision with root package name */
        private final com.google.common.collect.q<b> f17604j;

        /* renamed from: k, reason: collision with root package name */
        private final int[] f17605k;

        /* renamed from: l, reason: collision with root package name */
        private final int[] f17606l;

        public c(com.google.common.collect.q<d> qVar, com.google.common.collect.q<b> qVar2, int[] iArr) {
            p2.a.a(qVar.size() == iArr.length);
            this.f17603i = qVar;
            this.f17604j = qVar2;
            this.f17605k = iArr;
            this.f17606l = new int[iArr.length];
            for (int i8 = 0; i8 < iArr.length; i8++) {
                this.f17606l[iArr[i8]] = i8;
            }
        }

        @Override // v0.r3
        public int e(boolean z8) {
            if (u()) {
                return -1;
            }
            if (z8) {
                return this.f17605k[0];
            }
            return 0;
        }

        @Override // v0.r3
        public int f(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // v0.r3
        public int g(boolean z8) {
            if (u()) {
                return -1;
            }
            return z8 ? this.f17605k[t() - 1] : t() - 1;
        }

        @Override // v0.r3
        public int i(int i8, int i9, boolean z8) {
            if (i9 == 1) {
                return i8;
            }
            if (i8 != g(z8)) {
                return z8 ? this.f17605k[this.f17606l[i8] + 1] : i8 + 1;
            }
            if (i9 == 2) {
                return e(z8);
            }
            return -1;
        }

        @Override // v0.r3
        public b k(int i8, b bVar, boolean z8) {
            b bVar2 = this.f17604j.get(i8);
            bVar.w(bVar2.f17596g, bVar2.f17597h, bVar2.f17598i, bVar2.f17599j, bVar2.f17600k, bVar2.f17602m, bVar2.f17601l);
            return bVar;
        }

        @Override // v0.r3
        public int m() {
            return this.f17604j.size();
        }

        @Override // v0.r3
        public int p(int i8, int i9, boolean z8) {
            if (i9 == 1) {
                return i8;
            }
            if (i8 != e(z8)) {
                return z8 ? this.f17605k[this.f17606l[i8] - 1] : i8 - 1;
            }
            if (i9 == 2) {
                return g(z8);
            }
            return -1;
        }

        @Override // v0.r3
        public Object q(int i8) {
            throw new UnsupportedOperationException();
        }

        @Override // v0.r3
        public d s(int i8, d dVar, long j8) {
            d dVar2 = this.f17603i.get(i8);
            dVar.j(dVar2.f17610g, dVar2.f17612i, dVar2.f17613j, dVar2.f17614k, dVar2.f17615l, dVar2.f17616m, dVar2.f17617n, dVar2.f17618o, dVar2.f17620q, dVar2.f17622s, dVar2.f17623t, dVar2.f17624u, dVar2.f17625v, dVar2.f17626w);
            dVar.f17621r = dVar2.f17621r;
            return dVar;
        }

        @Override // v0.r3
        public int t() {
            return this.f17603i.size();
        }
    }

    public static final class d implements i {

        /* renamed from: h, reason: collision with root package name */
        @Deprecated
        public Object f17611h;

        /* renamed from: j, reason: collision with root package name */
        public Object f17613j;

        /* renamed from: k, reason: collision with root package name */
        public long f17614k;

        /* renamed from: l, reason: collision with root package name */
        public long f17615l;

        /* renamed from: m, reason: collision with root package name */
        public long f17616m;

        /* renamed from: n, reason: collision with root package name */
        public boolean f17617n;

        /* renamed from: o, reason: collision with root package name */
        public boolean f17618o;

        /* renamed from: p, reason: collision with root package name */
        @Deprecated
        public boolean f17619p;

        /* renamed from: q, reason: collision with root package name */
        public z1.g f17620q;

        /* renamed from: r, reason: collision with root package name */
        public boolean f17621r;

        /* renamed from: s, reason: collision with root package name */
        public long f17622s;

        /* renamed from: t, reason: collision with root package name */
        public long f17623t;

        /* renamed from: u, reason: collision with root package name */
        public int f17624u;

        /* renamed from: v, reason: collision with root package name */
        public int f17625v;

        /* renamed from: w, reason: collision with root package name */
        public long f17626w;

        /* renamed from: x, reason: collision with root package name */
        public static final Object f17607x = new Object();

        /* renamed from: y, reason: collision with root package name */
        private static final Object f17608y = new Object();

        /* renamed from: z, reason: collision with root package name */
        private static final z1 f17609z = new z1.c().c("com.google.android.exoplayer2.Timeline").f(Uri.EMPTY).a();
        public static final i.a<d> A = new i.a() { // from class: v0.t3
            @Override // v0.i.a
            public final i a(Bundle bundle) {
                return r3.d.b(bundle);
            }
        };

        /* renamed from: g, reason: collision with root package name */
        public Object f17610g = f17607x;

        /* renamed from: i, reason: collision with root package name */
        public z1 f17612i = f17609z;

        /* JADX INFO: Access modifiers changed from: private */
        public static d b(Bundle bundle) {
            Bundle bundle2 = bundle.getBundle(i(1));
            z1 z1Var = bundle2 != null ? (z1) z1.f17742p.a(bundle2) : null;
            long j8 = bundle.getLong(i(2), -9223372036854775807L);
            long j9 = bundle.getLong(i(3), -9223372036854775807L);
            long j10 = bundle.getLong(i(4), -9223372036854775807L);
            boolean z8 = bundle.getBoolean(i(5), false);
            boolean z9 = bundle.getBoolean(i(6), false);
            Bundle bundle3 = bundle.getBundle(i(7));
            z1.g gVar = bundle3 != null ? (z1.g) z1.g.f17797m.a(bundle3) : null;
            boolean z10 = bundle.getBoolean(i(8), false);
            long j11 = bundle.getLong(i(9), 0L);
            long j12 = bundle.getLong(i(10), -9223372036854775807L);
            int i8 = bundle.getInt(i(11), 0);
            int i9 = bundle.getInt(i(12), 0);
            long j13 = bundle.getLong(i(13), 0L);
            d dVar = new d();
            dVar.j(f17608y, z1Var, null, j8, j9, j10, z8, z9, gVar, j11, j12, i8, i9, j13);
            dVar.f17621r = z10;
            return dVar;
        }

        private static String i(int i8) {
            return Integer.toString(i8, 36);
        }

        public long c() {
            return p2.m0.a0(this.f17616m);
        }

        public long d() {
            return p2.m0.Y0(this.f17622s);
        }

        public long e() {
            return this.f17622s;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !d.class.equals(obj.getClass())) {
                return false;
            }
            d dVar = (d) obj;
            return p2.m0.c(this.f17610g, dVar.f17610g) && p2.m0.c(this.f17612i, dVar.f17612i) && p2.m0.c(this.f17613j, dVar.f17613j) && p2.m0.c(this.f17620q, dVar.f17620q) && this.f17614k == dVar.f17614k && this.f17615l == dVar.f17615l && this.f17616m == dVar.f17616m && this.f17617n == dVar.f17617n && this.f17618o == dVar.f17618o && this.f17621r == dVar.f17621r && this.f17622s == dVar.f17622s && this.f17623t == dVar.f17623t && this.f17624u == dVar.f17624u && this.f17625v == dVar.f17625v && this.f17626w == dVar.f17626w;
        }

        public long f() {
            return p2.m0.Y0(this.f17623t);
        }

        public long g() {
            return this.f17626w;
        }

        public boolean h() {
            p2.a.f(this.f17619p == (this.f17620q != null));
            return this.f17620q != null;
        }

        public int hashCode() {
            int iHashCode = (((217 + this.f17610g.hashCode()) * 31) + this.f17612i.hashCode()) * 31;
            Object obj = this.f17613j;
            int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
            z1.g gVar = this.f17620q;
            int iHashCode3 = (iHashCode2 + (gVar != null ? gVar.hashCode() : 0)) * 31;
            long j8 = this.f17614k;
            int i8 = (iHashCode3 + ((int) (j8 ^ (j8 >>> 32)))) * 31;
            long j9 = this.f17615l;
            int i9 = (i8 + ((int) (j9 ^ (j9 >>> 32)))) * 31;
            long j10 = this.f17616m;
            int i10 = (((((((i9 + ((int) (j10 ^ (j10 >>> 32)))) * 31) + (this.f17617n ? 1 : 0)) * 31) + (this.f17618o ? 1 : 0)) * 31) + (this.f17621r ? 1 : 0)) * 31;
            long j11 = this.f17622s;
            int i11 = (i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31;
            long j12 = this.f17623t;
            int i12 = (((((i11 + ((int) (j12 ^ (j12 >>> 32)))) * 31) + this.f17624u) * 31) + this.f17625v) * 31;
            long j13 = this.f17626w;
            return i12 + ((int) (j13 ^ (j13 >>> 32)));
        }

        public d j(Object obj, z1 z1Var, Object obj2, long j8, long j9, long j10, boolean z8, boolean z9, z1.g gVar, long j11, long j12, int i8, int i9, long j13) {
            z1.h hVar;
            this.f17610g = obj;
            this.f17612i = z1Var != null ? z1Var : f17609z;
            this.f17611h = (z1Var == null || (hVar = z1Var.f17744h) == null) ? null : hVar.f17816i;
            this.f17613j = obj2;
            this.f17614k = j8;
            this.f17615l = j9;
            this.f17616m = j10;
            this.f17617n = z8;
            this.f17618o = z9;
            this.f17619p = gVar != null;
            this.f17620q = gVar;
            this.f17622s = j11;
            this.f17623t = j12;
            this.f17624u = i8;
            this.f17625v = i9;
            this.f17626w = j13;
            this.f17621r = false;
            return this;
        }
    }

    protected r3() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r3 b(Bundle bundle) {
        com.google.common.collect.q qVarC = c(d.A, p2.b.a(bundle, w(0)));
        com.google.common.collect.q qVarC2 = c(b.f17595n, p2.b.a(bundle, w(1)));
        int[] intArray = bundle.getIntArray(w(2));
        if (intArray == null) {
            intArray = d(qVarC.size());
        }
        return new c(qVarC, qVarC2, intArray);
    }

    private static <T extends i> com.google.common.collect.q<T> c(i.a<T> aVar, IBinder iBinder) {
        if (iBinder == null) {
            return com.google.common.collect.q.r();
        }
        q.a aVar2 = new q.a();
        com.google.common.collect.q<Bundle> qVarA = h.a(iBinder);
        for (int i8 = 0; i8 < qVarA.size(); i8++) {
            aVar2.a(aVar.a(qVarA.get(i8)));
        }
        return aVar2.h();
    }

    private static int[] d(int i8) {
        int[] iArr = new int[i8];
        for (int i9 = 0; i9 < i8; i9++) {
            iArr[i9] = i9;
        }
        return iArr;
    }

    private static String w(int i8) {
        return Integer.toString(i8, 36);
    }

    public int e(boolean z8) {
        return u() ? -1 : 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r3)) {
            return false;
        }
        r3 r3Var = (r3) obj;
        if (r3Var.t() != t() || r3Var.m() != m()) {
            return false;
        }
        d dVar = new d();
        b bVar = new b();
        d dVar2 = new d();
        b bVar2 = new b();
        for (int i8 = 0; i8 < t(); i8++) {
            if (!r(i8, dVar).equals(r3Var.r(i8, dVar2))) {
                return false;
            }
        }
        for (int i9 = 0; i9 < m(); i9++) {
            if (!k(i9, bVar, true).equals(r3Var.k(i9, bVar2, true))) {
                return false;
            }
        }
        return true;
    }

    public abstract int f(Object obj);

    public int g(boolean z8) {
        if (u()) {
            return -1;
        }
        return t() - 1;
    }

    public final int h(int i8, b bVar, d dVar, int i9, boolean z8) {
        int i10 = j(i8, bVar).f17598i;
        if (r(i10, dVar).f17625v != i8) {
            return i8 + 1;
        }
        int i11 = i(i10, i9, z8);
        if (i11 == -1) {
            return -1;
        }
        return r(i11, dVar).f17624u;
    }

    public int hashCode() {
        int i8;
        d dVar = new d();
        b bVar = new b();
        int iT = 217 + t();
        int i9 = 0;
        while (true) {
            i8 = iT * 31;
            if (i9 >= t()) {
                break;
            }
            iT = i8 + r(i9, dVar).hashCode();
            i9++;
        }
        int iM = i8 + m();
        for (int i10 = 0; i10 < m(); i10++) {
            iM = (iM * 31) + k(i10, bVar, true).hashCode();
        }
        return iM;
    }

    public int i(int i8, int i9, boolean z8) {
        if (i9 == 0) {
            if (i8 == g(z8)) {
                return -1;
            }
            return i8 + 1;
        }
        if (i9 == 1) {
            return i8;
        }
        if (i9 == 2) {
            return i8 == g(z8) ? e(z8) : i8 + 1;
        }
        throw new IllegalStateException();
    }

    public final b j(int i8, b bVar) {
        return k(i8, bVar, false);
    }

    public abstract b k(int i8, b bVar, boolean z8);

    public b l(Object obj, b bVar) {
        return k(f(obj), bVar, true);
    }

    public abstract int m();

    public final Pair<Object, Long> n(d dVar, b bVar, int i8, long j8) {
        return (Pair) p2.a.e(o(dVar, bVar, i8, j8, 0L));
    }

    public final Pair<Object, Long> o(d dVar, b bVar, int i8, long j8, long j9) {
        p2.a.c(i8, 0, t());
        s(i8, dVar, j9);
        if (j8 == -9223372036854775807L) {
            j8 = dVar.e();
            if (j8 == -9223372036854775807L) {
                return null;
            }
        }
        int i9 = dVar.f17624u;
        j(i9, bVar);
        while (i9 < dVar.f17625v && bVar.f17600k != j8) {
            int i10 = i9 + 1;
            if (j(i10, bVar).f17600k > j8) {
                break;
            }
            i9 = i10;
        }
        k(i9, bVar, true);
        long jMin = j8 - bVar.f17600k;
        long j10 = bVar.f17599j;
        if (j10 != -9223372036854775807L) {
            jMin = Math.min(jMin, j10 - 1);
        }
        return Pair.create(p2.a.e(bVar.f17597h), Long.valueOf(Math.max(0L, jMin)));
    }

    public int p(int i8, int i9, boolean z8) {
        if (i9 == 0) {
            if (i8 == e(z8)) {
                return -1;
            }
            return i8 - 1;
        }
        if (i9 == 1) {
            return i8;
        }
        if (i9 == 2) {
            return i8 == e(z8) ? g(z8) : i8 - 1;
        }
        throw new IllegalStateException();
    }

    public abstract Object q(int i8);

    public final d r(int i8, d dVar) {
        return s(i8, dVar, 0L);
    }

    public abstract d s(int i8, d dVar, long j8);

    public abstract int t();

    public final boolean u() {
        return t() == 0;
    }

    public final boolean v(int i8, b bVar, d dVar, int i9, boolean z8) {
        return h(i8, bVar, dVar, i9, z8) == -1;
    }
}
