package v0;

import android.os.Bundle;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import v0.i;

/* loaded from: classes.dex */
public final class r1 implements i {
    private static final r1 M = new b().E();
    public static final i.a<r1> N = new i.a() { // from class: v0.q1
        @Override // v0.i.a
        public final i a(Bundle bundle) {
            return r1.e(bundle);
        }
    };
    public final float A;
    public final byte[] B;
    public final int C;
    public final q2.c D;
    public final int E;
    public final int F;
    public final int G;
    public final int H;
    public final int I;
    public final int J;
    public final int K;
    private int L;

    /* renamed from: g, reason: collision with root package name */
    public final String f17527g;

    /* renamed from: h, reason: collision with root package name */
    public final String f17528h;

    /* renamed from: i, reason: collision with root package name */
    public final String f17529i;

    /* renamed from: j, reason: collision with root package name */
    public final int f17530j;

    /* renamed from: k, reason: collision with root package name */
    public final int f17531k;

    /* renamed from: l, reason: collision with root package name */
    public final int f17532l;

    /* renamed from: m, reason: collision with root package name */
    public final int f17533m;

    /* renamed from: n, reason: collision with root package name */
    public final int f17534n;

    /* renamed from: o, reason: collision with root package name */
    public final String f17535o;

    /* renamed from: p, reason: collision with root package name */
    public final Metadata f17536p;

    /* renamed from: q, reason: collision with root package name */
    public final String f17537q;

    /* renamed from: r, reason: collision with root package name */
    public final String f17538r;

    /* renamed from: s, reason: collision with root package name */
    public final int f17539s;

    /* renamed from: t, reason: collision with root package name */
    public final List<byte[]> f17540t;

    /* renamed from: u, reason: collision with root package name */
    public final DrmInitData f17541u;

    /* renamed from: v, reason: collision with root package name */
    public final long f17542v;

    /* renamed from: w, reason: collision with root package name */
    public final int f17543w;

    /* renamed from: x, reason: collision with root package name */
    public final int f17544x;

    /* renamed from: y, reason: collision with root package name */
    public final float f17545y;

    /* renamed from: z, reason: collision with root package name */
    public final int f17546z;

    public static final class b {
        private int A;
        private int B;
        private int C;
        private int D;

        /* renamed from: a, reason: collision with root package name */
        private String f17547a;

        /* renamed from: b, reason: collision with root package name */
        private String f17548b;

        /* renamed from: c, reason: collision with root package name */
        private String f17549c;

        /* renamed from: d, reason: collision with root package name */
        private int f17550d;

        /* renamed from: e, reason: collision with root package name */
        private int f17551e;

        /* renamed from: f, reason: collision with root package name */
        private int f17552f;

        /* renamed from: g, reason: collision with root package name */
        private int f17553g;

        /* renamed from: h, reason: collision with root package name */
        private String f17554h;

        /* renamed from: i, reason: collision with root package name */
        private Metadata f17555i;

        /* renamed from: j, reason: collision with root package name */
        private String f17556j;

        /* renamed from: k, reason: collision with root package name */
        private String f17557k;

        /* renamed from: l, reason: collision with root package name */
        private int f17558l;

        /* renamed from: m, reason: collision with root package name */
        private List<byte[]> f17559m;

        /* renamed from: n, reason: collision with root package name */
        private DrmInitData f17560n;

        /* renamed from: o, reason: collision with root package name */
        private long f17561o;

        /* renamed from: p, reason: collision with root package name */
        private int f17562p;

        /* renamed from: q, reason: collision with root package name */
        private int f17563q;

        /* renamed from: r, reason: collision with root package name */
        private float f17564r;

        /* renamed from: s, reason: collision with root package name */
        private int f17565s;

        /* renamed from: t, reason: collision with root package name */
        private float f17566t;

        /* renamed from: u, reason: collision with root package name */
        private byte[] f17567u;

        /* renamed from: v, reason: collision with root package name */
        private int f17568v;

        /* renamed from: w, reason: collision with root package name */
        private q2.c f17569w;

        /* renamed from: x, reason: collision with root package name */
        private int f17570x;

        /* renamed from: y, reason: collision with root package name */
        private int f17571y;

        /* renamed from: z, reason: collision with root package name */
        private int f17572z;

        public b() {
            this.f17552f = -1;
            this.f17553g = -1;
            this.f17558l = -1;
            this.f17561o = Long.MAX_VALUE;
            this.f17562p = -1;
            this.f17563q = -1;
            this.f17564r = -1.0f;
            this.f17566t = 1.0f;
            this.f17568v = -1;
            this.f17570x = -1;
            this.f17571y = -1;
            this.f17572z = -1;
            this.C = -1;
            this.D = 0;
        }

        private b(r1 r1Var) {
            this.f17547a = r1Var.f17527g;
            this.f17548b = r1Var.f17528h;
            this.f17549c = r1Var.f17529i;
            this.f17550d = r1Var.f17530j;
            this.f17551e = r1Var.f17531k;
            this.f17552f = r1Var.f17532l;
            this.f17553g = r1Var.f17533m;
            this.f17554h = r1Var.f17535o;
            this.f17555i = r1Var.f17536p;
            this.f17556j = r1Var.f17537q;
            this.f17557k = r1Var.f17538r;
            this.f17558l = r1Var.f17539s;
            this.f17559m = r1Var.f17540t;
            this.f17560n = r1Var.f17541u;
            this.f17561o = r1Var.f17542v;
            this.f17562p = r1Var.f17543w;
            this.f17563q = r1Var.f17544x;
            this.f17564r = r1Var.f17545y;
            this.f17565s = r1Var.f17546z;
            this.f17566t = r1Var.A;
            this.f17567u = r1Var.B;
            this.f17568v = r1Var.C;
            this.f17569w = r1Var.D;
            this.f17570x = r1Var.E;
            this.f17571y = r1Var.F;
            this.f17572z = r1Var.G;
            this.A = r1Var.H;
            this.B = r1Var.I;
            this.C = r1Var.J;
            this.D = r1Var.K;
        }

        public r1 E() {
            return new r1(this);
        }

        public b F(int i8) {
            this.C = i8;
            return this;
        }

        public b G(int i8) {
            this.f17552f = i8;
            return this;
        }

        public b H(int i8) {
            this.f17570x = i8;
            return this;
        }

        public b I(String str) {
            this.f17554h = str;
            return this;
        }

        public b J(q2.c cVar) {
            this.f17569w = cVar;
            return this;
        }

        public b K(String str) {
            this.f17556j = str;
            return this;
        }

        public b L(int i8) {
            this.D = i8;
            return this;
        }

        public b M(DrmInitData drmInitData) {
            this.f17560n = drmInitData;
            return this;
        }

        public b N(int i8) {
            this.A = i8;
            return this;
        }

        public b O(int i8) {
            this.B = i8;
            return this;
        }

        public b P(float f8) {
            this.f17564r = f8;
            return this;
        }

        public b Q(int i8) {
            this.f17563q = i8;
            return this;
        }

        public b R(int i8) {
            this.f17547a = Integer.toString(i8);
            return this;
        }

        public b S(String str) {
            this.f17547a = str;
            return this;
        }

        public b T(List<byte[]> list) {
            this.f17559m = list;
            return this;
        }

        public b U(String str) {
            this.f17548b = str;
            return this;
        }

        public b V(String str) {
            this.f17549c = str;
            return this;
        }

        public b W(int i8) {
            this.f17558l = i8;
            return this;
        }

        public b X(Metadata metadata) {
            this.f17555i = metadata;
            return this;
        }

        public b Y(int i8) {
            this.f17572z = i8;
            return this;
        }

        public b Z(int i8) {
            this.f17553g = i8;
            return this;
        }

        public b a0(float f8) {
            this.f17566t = f8;
            return this;
        }

        public b b0(byte[] bArr) {
            this.f17567u = bArr;
            return this;
        }

        public b c0(int i8) {
            this.f17551e = i8;
            return this;
        }

        public b d0(int i8) {
            this.f17565s = i8;
            return this;
        }

        public b e0(String str) {
            this.f17557k = str;
            return this;
        }

        public b f0(int i8) {
            this.f17571y = i8;
            return this;
        }

        public b g0(int i8) {
            this.f17550d = i8;
            return this;
        }

        public b h0(int i8) {
            this.f17568v = i8;
            return this;
        }

        public b i0(long j8) {
            this.f17561o = j8;
            return this;
        }

        public b j0(int i8) {
            this.f17562p = i8;
            return this;
        }
    }

    private r1(b bVar) {
        this.f17527g = bVar.f17547a;
        this.f17528h = bVar.f17548b;
        this.f17529i = p2.m0.D0(bVar.f17549c);
        this.f17530j = bVar.f17550d;
        this.f17531k = bVar.f17551e;
        int i8 = bVar.f17552f;
        this.f17532l = i8;
        int i9 = bVar.f17553g;
        this.f17533m = i9;
        this.f17534n = i9 != -1 ? i9 : i8;
        this.f17535o = bVar.f17554h;
        this.f17536p = bVar.f17555i;
        this.f17537q = bVar.f17556j;
        this.f17538r = bVar.f17557k;
        this.f17539s = bVar.f17558l;
        this.f17540t = bVar.f17559m == null ? Collections.emptyList() : bVar.f17559m;
        DrmInitData drmInitData = bVar.f17560n;
        this.f17541u = drmInitData;
        this.f17542v = bVar.f17561o;
        this.f17543w = bVar.f17562p;
        this.f17544x = bVar.f17563q;
        this.f17545y = bVar.f17564r;
        this.f17546z = bVar.f17565s == -1 ? 0 : bVar.f17565s;
        this.A = bVar.f17566t == -1.0f ? 1.0f : bVar.f17566t;
        this.B = bVar.f17567u;
        this.C = bVar.f17568v;
        this.D = bVar.f17569w;
        this.E = bVar.f17570x;
        this.F = bVar.f17571y;
        this.G = bVar.f17572z;
        this.H = bVar.A == -1 ? 0 : bVar.A;
        this.I = bVar.B != -1 ? bVar.B : 0;
        this.J = bVar.C;
        this.K = (bVar.D != 0 || drmInitData == null) ? bVar.D : 1;
    }

    private static <T> T d(T t8, T t9) {
        return t8 != null ? t8 : t9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r1 e(Bundle bundle) {
        b bVar = new b();
        p2.c.a(bundle);
        int i8 = 0;
        String string = bundle.getString(h(0));
        r1 r1Var = M;
        bVar.S((String) d(string, r1Var.f17527g)).U((String) d(bundle.getString(h(1)), r1Var.f17528h)).V((String) d(bundle.getString(h(2)), r1Var.f17529i)).g0(bundle.getInt(h(3), r1Var.f17530j)).c0(bundle.getInt(h(4), r1Var.f17531k)).G(bundle.getInt(h(5), r1Var.f17532l)).Z(bundle.getInt(h(6), r1Var.f17533m)).I((String) d(bundle.getString(h(7)), r1Var.f17535o)).X((Metadata) d((Metadata) bundle.getParcelable(h(8)), r1Var.f17536p)).K((String) d(bundle.getString(h(9)), r1Var.f17537q)).e0((String) d(bundle.getString(h(10)), r1Var.f17538r)).W(bundle.getInt(h(11), r1Var.f17539s));
        ArrayList arrayList = new ArrayList();
        while (true) {
            byte[] byteArray = bundle.getByteArray(i(i8));
            if (byteArray == null) {
                break;
            }
            arrayList.add(byteArray);
            i8++;
        }
        b bVarM = bVar.T(arrayList).M((DrmInitData) bundle.getParcelable(h(13)));
        String strH = h(14);
        r1 r1Var2 = M;
        bVarM.i0(bundle.getLong(strH, r1Var2.f17542v)).j0(bundle.getInt(h(15), r1Var2.f17543w)).Q(bundle.getInt(h(16), r1Var2.f17544x)).P(bundle.getFloat(h(17), r1Var2.f17545y)).d0(bundle.getInt(h(18), r1Var2.f17546z)).a0(bundle.getFloat(h(19), r1Var2.A)).b0(bundle.getByteArray(h(20))).h0(bundle.getInt(h(21), r1Var2.C));
        Bundle bundle2 = bundle.getBundle(h(22));
        if (bundle2 != null) {
            bVar.J((q2.c) q2.c.f15986l.a(bundle2));
        }
        bVar.H(bundle.getInt(h(23), r1Var2.E)).f0(bundle.getInt(h(24), r1Var2.F)).Y(bundle.getInt(h(25), r1Var2.G)).N(bundle.getInt(h(26), r1Var2.H)).O(bundle.getInt(h(27), r1Var2.I)).F(bundle.getInt(h(28), r1Var2.J)).L(bundle.getInt(h(29), r1Var2.K));
        return bVar.E();
    }

    private static String h(int i8) {
        return Integer.toString(i8, 36);
    }

    private static String i(int i8) {
        return h(12) + "_" + Integer.toString(i8, 36);
    }

    public b b() {
        return new b();
    }

    public r1 c(int i8) {
        return b().L(i8).E();
    }

    public boolean equals(Object obj) {
        int i8;
        if (this == obj) {
            return true;
        }
        if (obj == null || r1.class != obj.getClass()) {
            return false;
        }
        r1 r1Var = (r1) obj;
        int i9 = this.L;
        return (i9 == 0 || (i8 = r1Var.L) == 0 || i9 == i8) && this.f17530j == r1Var.f17530j && this.f17531k == r1Var.f17531k && this.f17532l == r1Var.f17532l && this.f17533m == r1Var.f17533m && this.f17539s == r1Var.f17539s && this.f17542v == r1Var.f17542v && this.f17543w == r1Var.f17543w && this.f17544x == r1Var.f17544x && this.f17546z == r1Var.f17546z && this.C == r1Var.C && this.E == r1Var.E && this.F == r1Var.F && this.G == r1Var.G && this.H == r1Var.H && this.I == r1Var.I && this.J == r1Var.J && this.K == r1Var.K && Float.compare(this.f17545y, r1Var.f17545y) == 0 && Float.compare(this.A, r1Var.A) == 0 && p2.m0.c(this.f17527g, r1Var.f17527g) && p2.m0.c(this.f17528h, r1Var.f17528h) && p2.m0.c(this.f17535o, r1Var.f17535o) && p2.m0.c(this.f17537q, r1Var.f17537q) && p2.m0.c(this.f17538r, r1Var.f17538r) && p2.m0.c(this.f17529i, r1Var.f17529i) && Arrays.equals(this.B, r1Var.B) && p2.m0.c(this.f17536p, r1Var.f17536p) && p2.m0.c(this.D, r1Var.D) && p2.m0.c(this.f17541u, r1Var.f17541u) && g(r1Var);
    }

    public int f() {
        int i8;
        int i9 = this.f17543w;
        if (i9 == -1 || (i8 = this.f17544x) == -1) {
            return -1;
        }
        return i9 * i8;
    }

    public boolean g(r1 r1Var) {
        if (this.f17540t.size() != r1Var.f17540t.size()) {
            return false;
        }
        for (int i8 = 0; i8 < this.f17540t.size(); i8++) {
            if (!Arrays.equals(this.f17540t.get(i8), r1Var.f17540t.get(i8))) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        if (this.L == 0) {
            String str = this.f17527g;
            int iHashCode = (527 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f17528h;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.f17529i;
            int iHashCode3 = (((((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.f17530j) * 31) + this.f17531k) * 31) + this.f17532l) * 31) + this.f17533m) * 31;
            String str4 = this.f17535o;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            Metadata metadata = this.f17536p;
            int iHashCode5 = (iHashCode4 + (metadata == null ? 0 : metadata.hashCode())) * 31;
            String str5 = this.f17537q;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.f17538r;
            this.L = ((((((((((((((((((((((((((((((iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.f17539s) * 31) + ((int) this.f17542v)) * 31) + this.f17543w) * 31) + this.f17544x) * 31) + Float.floatToIntBits(this.f17545y)) * 31) + this.f17546z) * 31) + Float.floatToIntBits(this.A)) * 31) + this.C) * 31) + this.E) * 31) + this.F) * 31) + this.G) * 31) + this.H) * 31) + this.I) * 31) + this.J) * 31) + this.K;
        }
        return this.L;
    }

    public r1 j(r1 r1Var) {
        String str;
        if (this == r1Var) {
            return this;
        }
        int iK = p2.v.k(this.f17538r);
        String str2 = r1Var.f17527g;
        String str3 = r1Var.f17528h;
        if (str3 == null) {
            str3 = this.f17528h;
        }
        String str4 = this.f17529i;
        if ((iK == 3 || iK == 1) && (str = r1Var.f17529i) != null) {
            str4 = str;
        }
        int i8 = this.f17532l;
        if (i8 == -1) {
            i8 = r1Var.f17532l;
        }
        int i9 = this.f17533m;
        if (i9 == -1) {
            i9 = r1Var.f17533m;
        }
        String str5 = this.f17535o;
        if (str5 == null) {
            String strL = p2.m0.L(r1Var.f17535o, iK);
            if (p2.m0.S0(strL).length == 1) {
                str5 = strL;
            }
        }
        Metadata metadata = this.f17536p;
        Metadata metadataB = metadata == null ? r1Var.f17536p : metadata.b(r1Var.f17536p);
        float f8 = this.f17545y;
        if (f8 == -1.0f && iK == 2) {
            f8 = r1Var.f17545y;
        }
        return b().S(str2).U(str3).V(str4).g0(this.f17530j | r1Var.f17530j).c0(this.f17531k | r1Var.f17531k).G(i8).Z(i9).I(str5).X(metadataB).M(DrmInitData.d(r1Var.f17541u, this.f17541u)).P(f8).E();
    }

    public String toString() {
        return "Format(" + this.f17527g + ", " + this.f17528h + ", " + this.f17537q + ", " + this.f17538r + ", " + this.f17535o + ", " + this.f17534n + ", " + this.f17529i + ", [" + this.f17543w + ", " + this.f17544x + ", " + this.f17545y + "], [" + this.E + ", " + this.F + "])";
    }
}
