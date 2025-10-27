package y1;

import android.net.Uri;
import com.google.common.collect.q;
import java.util.Collections;
import java.util.List;
import v0.r1;
import y1.k;

/* loaded from: classes.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    public final long f19076a;

    /* renamed from: b, reason: collision with root package name */
    public final r1 f19077b;

    /* renamed from: c, reason: collision with root package name */
    public final q<y1.b> f19078c;

    /* renamed from: d, reason: collision with root package name */
    public final long f19079d;

    /* renamed from: e, reason: collision with root package name */
    public final List<e> f19080e;

    /* renamed from: f, reason: collision with root package name */
    public final List<e> f19081f;

    /* renamed from: g, reason: collision with root package name */
    public final List<e> f19082g;

    /* renamed from: h, reason: collision with root package name */
    private final i f19083h;

    public static class b extends j implements x1.f {

        /* renamed from: i, reason: collision with root package name */
        final k.a f19084i;

        public b(long j8, r1 r1Var, List<y1.b> list, k.a aVar, List<e> list2, List<e> list3, List<e> list4) {
            super(j8, r1Var, list, aVar, list2, list3, list4);
            this.f19084i = aVar;
        }

        @Override // x1.f
        public long a(long j8, long j9) {
            return this.f19084i.h(j8, j9);
        }

        @Override // x1.f
        public long b(long j8) {
            return this.f19084i.j(j8);
        }

        @Override // x1.f
        public long c(long j8, long j9) {
            return this.f19084i.d(j8, j9);
        }

        @Override // x1.f
        public long d(long j8, long j9) {
            return this.f19084i.f(j8, j9);
        }

        @Override // x1.f
        public i e(long j8) {
            return this.f19084i.k(this, j8);
        }

        @Override // x1.f
        public long f(long j8, long j9) {
            return this.f19084i.i(j8, j9);
        }

        @Override // x1.f
        public boolean g() {
            return this.f19084i.l();
        }

        @Override // x1.f
        public long h() {
            return this.f19084i.e();
        }

        @Override // x1.f
        public long i(long j8) {
            return this.f19084i.g(j8);
        }

        @Override // x1.f
        public long j(long j8, long j9) {
            return this.f19084i.c(j8, j9);
        }

        @Override // y1.j
        public String k() {
            return null;
        }

        @Override // y1.j
        public x1.f l() {
            return this;
        }

        @Override // y1.j
        public i m() {
            return null;
        }
    }

    public static class c extends j {

        /* renamed from: i, reason: collision with root package name */
        public final Uri f19085i;

        /* renamed from: j, reason: collision with root package name */
        public final long f19086j;

        /* renamed from: k, reason: collision with root package name */
        private final String f19087k;

        /* renamed from: l, reason: collision with root package name */
        private final i f19088l;

        /* renamed from: m, reason: collision with root package name */
        private final m f19089m;

        public c(long j8, r1 r1Var, List<y1.b> list, k.e eVar, List<e> list2, List<e> list3, List<e> list4, String str, long j9) {
            super(j8, r1Var, list, eVar, list2, list3, list4);
            this.f19085i = Uri.parse(list.get(0).f19023a);
            i iVarC = eVar.c();
            this.f19088l = iVarC;
            this.f19087k = str;
            this.f19086j = j9;
            this.f19089m = iVarC != null ? null : new m(new i(null, 0L, j9));
        }

        @Override // y1.j
        public String k() {
            return this.f19087k;
        }

        @Override // y1.j
        public x1.f l() {
            return this.f19089m;
        }

        @Override // y1.j
        public i m() {
            return this.f19088l;
        }
    }

    private j(long j8, r1 r1Var, List<y1.b> list, k kVar, List<e> list2, List<e> list3, List<e> list4) {
        p2.a.a(!list.isEmpty());
        this.f19076a = j8;
        this.f19077b = r1Var;
        this.f19078c = q.n(list);
        this.f19080e = list2 == null ? Collections.emptyList() : Collections.unmodifiableList(list2);
        this.f19081f = list3;
        this.f19082g = list4;
        this.f19083h = kVar.a(this);
        this.f19079d = kVar.b();
    }

    public static j o(long j8, r1 r1Var, List<y1.b> list, k kVar, List<e> list2, List<e> list3, List<e> list4, String str) {
        if (kVar instanceof k.e) {
            return new c(j8, r1Var, list, (k.e) kVar, list2, list3, list4, str, -1L);
        }
        if (kVar instanceof k.a) {
            return new b(j8, r1Var, list, (k.a) kVar, list2, list3, list4);
        }
        throw new IllegalArgumentException("segmentBase must be of type SingleSegmentBase or MultiSegmentBase");
    }

    public abstract String k();

    public abstract x1.f l();

    public abstract i m();

    public i n() {
        return this.f19083h;
    }
}
