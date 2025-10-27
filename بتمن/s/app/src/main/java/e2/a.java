package e2;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import d2.b;
import d2.h;
import d2.j;
import d2.l;
import d2.m;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p2.a0;
import p2.m0;
import p2.r;

/* loaded from: classes.dex */
public final class a extends f {

    /* renamed from: h, reason: collision with root package name */
    private final int f11268h;

    /* renamed from: i, reason: collision with root package name */
    private final int f11269i;

    /* renamed from: j, reason: collision with root package name */
    private final int f11270j;

    /* renamed from: k, reason: collision with root package name */
    private final long f11271k;

    /* renamed from: n, reason: collision with root package name */
    private List<d2.b> f11274n;

    /* renamed from: o, reason: collision with root package name */
    private List<d2.b> f11275o;

    /* renamed from: p, reason: collision with root package name */
    private int f11276p;

    /* renamed from: q, reason: collision with root package name */
    private int f11277q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f11278r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f11279s;

    /* renamed from: t, reason: collision with root package name */
    private byte f11280t;

    /* renamed from: u, reason: collision with root package name */
    private byte f11281u;

    /* renamed from: w, reason: collision with root package name */
    private boolean f11283w;

    /* renamed from: x, reason: collision with root package name */
    private long f11284x;

    /* renamed from: y, reason: collision with root package name */
    private static final int[] f11265y = {11, 1, 3, 12, 14, 5, 7, 9};

    /* renamed from: z, reason: collision with root package name */
    private static final int[] f11266z = {0, 4, 8, 12, 16, 20, 24, 28};
    private static final int[] A = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};
    private static final int[] B = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 231, 247, 209, 241, 9632};
    private static final int[] C = {174, 176, 189, 191, 8482, 162, 163, 9834, 224, 32, 232, 226, 234, 238, 244, 251};
    private static final int[] D = {193, 201, 211, 218, 220, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, 192, 194, 199, 200, 202, 203, 235, 206, 207, 239, 212, 217, 249, 219, 171, 187};
    private static final int[] E = {195, 227, 205, 204, 236, 210, 242, 213, 245, 123, 125, 92, 94, 95, 124, 126, 196, 228, 214, 246, 223, 165, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};
    private static final boolean[] F = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};

    /* renamed from: g, reason: collision with root package name */
    private final a0 f11267g = new a0();

    /* renamed from: l, reason: collision with root package name */
    private final ArrayList<C0104a> f11272l = new ArrayList<>();

    /* renamed from: m, reason: collision with root package name */
    private C0104a f11273m = new C0104a(0, 4);

    /* renamed from: v, reason: collision with root package name */
    private int f11282v = 0;

    /* renamed from: e2.a$a, reason: collision with other inner class name */
    private static final class C0104a {

        /* renamed from: a, reason: collision with root package name */
        private final List<C0105a> f11285a = new ArrayList();

        /* renamed from: b, reason: collision with root package name */
        private final List<SpannableString> f11286b = new ArrayList();

        /* renamed from: c, reason: collision with root package name */
        private final StringBuilder f11287c = new StringBuilder();

        /* renamed from: d, reason: collision with root package name */
        private int f11288d;

        /* renamed from: e, reason: collision with root package name */
        private int f11289e;

        /* renamed from: f, reason: collision with root package name */
        private int f11290f;

        /* renamed from: g, reason: collision with root package name */
        private int f11291g;

        /* renamed from: h, reason: collision with root package name */
        private int f11292h;

        /* renamed from: e2.a$a$a, reason: collision with other inner class name */
        private static class C0105a {

            /* renamed from: a, reason: collision with root package name */
            public final int f11293a;

            /* renamed from: b, reason: collision with root package name */
            public final boolean f11294b;

            /* renamed from: c, reason: collision with root package name */
            public int f11295c;

            public C0105a(int i8, boolean z8, int i9) {
                this.f11293a = i8;
                this.f11294b = z8;
                this.f11295c = i9;
            }
        }

        public C0104a(int i8, int i9) {
            j(i8);
            this.f11292h = i9;
        }

        private SpannableString h() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f11287c);
            int length = spannableStringBuilder.length();
            int i8 = 0;
            int i9 = -1;
            int i10 = -1;
            int i11 = 0;
            int i12 = -1;
            int i13 = -1;
            boolean z8 = false;
            while (i8 < this.f11285a.size()) {
                C0105a c0105a = this.f11285a.get(i8);
                boolean z9 = c0105a.f11294b;
                int i14 = c0105a.f11293a;
                if (i14 != 8) {
                    boolean z10 = i14 == 7;
                    if (i14 != 7) {
                        i13 = a.A[i14];
                    }
                    z8 = z10;
                }
                int i15 = c0105a.f11295c;
                i8++;
                if (i15 != (i8 < this.f11285a.size() ? this.f11285a.get(i8).f11295c : length)) {
                    if (i9 != -1 && !z9) {
                        q(spannableStringBuilder, i9, i15);
                        i9 = -1;
                    } else if (i9 == -1 && z9) {
                        i9 = i15;
                    }
                    if (i10 != -1 && !z8) {
                        o(spannableStringBuilder, i10, i15);
                        i10 = -1;
                    } else if (i10 == -1 && z8) {
                        i10 = i15;
                    }
                    if (i13 != i12) {
                        n(spannableStringBuilder, i11, i15, i12);
                        i12 = i13;
                        i11 = i15;
                    }
                }
            }
            if (i9 != -1 && i9 != length) {
                q(spannableStringBuilder, i9, length);
            }
            if (i10 != -1 && i10 != length) {
                o(spannableStringBuilder, i10, length);
            }
            if (i11 != length) {
                n(spannableStringBuilder, i11, length, i12);
            }
            return new SpannableString(spannableStringBuilder);
        }

        private static void n(SpannableStringBuilder spannableStringBuilder, int i8, int i9, int i10) {
            if (i10 == -1) {
                return;
            }
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i10), i8, i9, 33);
        }

        private static void o(SpannableStringBuilder spannableStringBuilder, int i8, int i9) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i8, i9, 33);
        }

        private static void q(SpannableStringBuilder spannableStringBuilder, int i8, int i9) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i8, i9, 33);
        }

        public void e(char c8) {
            if (this.f11287c.length() < 32) {
                this.f11287c.append(c8);
            }
        }

        public void f() {
            int length = this.f11287c.length();
            if (length > 0) {
                this.f11287c.delete(length - 1, length);
                for (int size = this.f11285a.size() - 1; size >= 0; size--) {
                    C0105a c0105a = this.f11285a.get(size);
                    int i8 = c0105a.f11295c;
                    if (i8 != length) {
                        return;
                    }
                    c0105a.f11295c = i8 - 1;
                }
            }
        }

        public d2.b g(int i8) {
            float f8;
            int i9 = this.f11289e + this.f11290f;
            int i10 = 32 - i9;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i11 = 0; i11 < this.f11286b.size(); i11++) {
                spannableStringBuilder.append(m0.X0(this.f11286b.get(i11), i10));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append(m0.X0(h(), i10));
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int length = i10 - spannableStringBuilder.length();
            int i12 = i9 - length;
            if (i8 == Integer.MIN_VALUE) {
                i8 = (this.f11291g != 2 || (Math.abs(i12) >= 3 && length >= 0)) ? (this.f11291g != 2 || i12 <= 0) ? 0 : 2 : 1;
            }
            if (i8 != 1) {
                if (i8 == 2) {
                    i9 = 32 - length;
                }
                f8 = ((i9 / 32.0f) * 0.8f) + 0.1f;
            } else {
                f8 = 0.5f;
            }
            int i13 = this.f11288d;
            if (i13 > 7) {
                i13 = (i13 - 15) - 2;
            } else if (this.f11291g == 1) {
                i13 -= this.f11292h - 1;
            }
            return new b.C0099b().o(spannableStringBuilder).p(Layout.Alignment.ALIGN_NORMAL).h(i13, 1).k(f8).l(i8).a();
        }

        public boolean i() {
            return this.f11285a.isEmpty() && this.f11286b.isEmpty() && this.f11287c.length() == 0;
        }

        public void j(int i8) {
            this.f11291g = i8;
            this.f11285a.clear();
            this.f11286b.clear();
            this.f11287c.setLength(0);
            this.f11288d = 15;
            this.f11289e = 0;
            this.f11290f = 0;
        }

        public void k() {
            this.f11286b.add(h());
            this.f11287c.setLength(0);
            this.f11285a.clear();
            int iMin = Math.min(this.f11292h, this.f11288d);
            while (this.f11286b.size() >= iMin) {
                this.f11286b.remove(0);
            }
        }

        public void l(int i8) {
            this.f11291g = i8;
        }

        public void m(int i8) {
            this.f11292h = i8;
        }

        public void p(int i8, boolean z8) {
            this.f11285a.add(new C0105a(i8, z8, this.f11287c.length()));
        }
    }

    public a(String str, int i8, long j8) {
        this.f11271k = j8 > 0 ? j8 * 1000 : -9223372036854775807L;
        this.f11268h = "application/x-mp4-cea-608".equals(str) ? 2 : 3;
        if (i8 == 1) {
            this.f11270j = 0;
            this.f11269i = 0;
        } else if (i8 != 2) {
            if (i8 == 3) {
                this.f11270j = 0;
            } else if (i8 != 4) {
                r.i("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
                this.f11270j = 0;
                this.f11269i = 0;
            } else {
                this.f11270j = 1;
            }
            this.f11269i = 1;
        } else {
            this.f11270j = 1;
            this.f11269i = 0;
        }
        N(0);
        M();
        this.f11283w = true;
        this.f11284x = -9223372036854775807L;
    }

    private static boolean A(byte b8) {
        return (b8 & 224) == 0;
    }

    private static boolean B(byte b8, byte b9) {
        return (b8 & 246) == 18 && (b9 & 224) == 32;
    }

    private static boolean C(byte b8, byte b9) {
        return (b8 & 247) == 17 && (b9 & 240) == 32;
    }

    private static boolean D(byte b8, byte b9) {
        return (b8 & 246) == 20 && (b9 & 240) == 32;
    }

    private static boolean E(byte b8, byte b9) {
        return (b8 & 240) == 16 && (b9 & 192) == 64;
    }

    private static boolean F(byte b8) {
        return (b8 & 240) == 16;
    }

    private boolean G(boolean z8, byte b8, byte b9) {
        if (!z8 || !F(b8)) {
            this.f11279s = false;
        } else {
            if (this.f11279s && this.f11280t == b8 && this.f11281u == b9) {
                this.f11279s = false;
                return true;
            }
            this.f11279s = true;
            this.f11280t = b8;
            this.f11281u = b9;
        }
        return false;
    }

    private static boolean H(byte b8) {
        return (b8 & 247) == 20;
    }

    private static boolean I(byte b8, byte b9) {
        return (b8 & 247) == 17 && (b9 & 240) == 48;
    }

    private static boolean J(byte b8, byte b9) {
        return (b8 & 247) == 23 && b9 >= 33 && b9 <= 35;
    }

    private static boolean K(byte b8) {
        return 1 <= b8 && b8 <= 15;
    }

    private void L(byte b8, byte b9) {
        if (!K(b8)) {
            if (H(b8)) {
                if (b9 != 32 && b9 != 47) {
                    switch (b9) {
                        default:
                            switch (b9) {
                            }
                            return;
                        case 37:
                        case 38:
                        case 39:
                            this.f11283w = true;
                            return;
                    }
                }
                this.f11283w = true;
                return;
            }
            return;
        }
        this.f11283w = false;
    }

    private void M() {
        this.f11273m.j(this.f11276p);
        this.f11272l.clear();
        this.f11272l.add(this.f11273m);
    }

    private void N(int i8) {
        int i9 = this.f11276p;
        if (i9 == i8) {
            return;
        }
        this.f11276p = i8;
        if (i8 == 3) {
            for (int i10 = 0; i10 < this.f11272l.size(); i10++) {
                this.f11272l.get(i10).l(i8);
            }
            return;
        }
        M();
        if (i9 == 3 || i8 == 1 || i8 == 0) {
            this.f11274n = Collections.emptyList();
        }
    }

    private void O(int i8) {
        this.f11277q = i8;
        this.f11273m.m(i8);
    }

    private boolean P() {
        return (this.f11271k == -9223372036854775807L || this.f11284x == -9223372036854775807L || k() - this.f11284x < this.f11271k) ? false : true;
    }

    private boolean Q(byte b8) {
        if (A(b8)) {
            this.f11282v = r(b8);
        }
        return this.f11282v == this.f11270j;
    }

    private static char q(byte b8) {
        return (char) B[(b8 & 127) - 32];
    }

    private static int r(byte b8) {
        return (b8 >> 3) & 1;
    }

    private List<d2.b> s() {
        int size = this.f11272l.size();
        ArrayList arrayList = new ArrayList(size);
        int iMin = 2;
        for (int i8 = 0; i8 < size; i8++) {
            d2.b bVarG = this.f11272l.get(i8).g(Integer.MIN_VALUE);
            arrayList.add(bVarG);
            if (bVarG != null) {
                iMin = Math.min(iMin, bVarG.f11138o);
            }
        }
        ArrayList arrayList2 = new ArrayList(size);
        for (int i9 = 0; i9 < size; i9++) {
            d2.b bVar = (d2.b) arrayList.get(i9);
            if (bVar != null) {
                if (bVar.f11138o != iMin) {
                    bVar = (d2.b) p2.a.e(this.f11272l.get(i9).g(iMin));
                }
                arrayList2.add(bVar);
            }
        }
        return arrayList2;
    }

    private static char t(byte b8) {
        return (char) D[b8 & 31];
    }

    private static char u(byte b8) {
        return (char) E[b8 & 31];
    }

    private static char v(byte b8, byte b9) {
        return (b8 & 1) == 0 ? t(b9) : u(b9);
    }

    private static char w(byte b8) {
        return (char) C[b8 & 15];
    }

    private void x(byte b8) {
        this.f11273m.e(' ');
        this.f11273m.p((b8 >> 1) & 7, (b8 & 1) == 1);
    }

    private void y(byte b8) {
        if (b8 == 32) {
            N(2);
            return;
        }
        if (b8 == 41) {
            N(3);
            return;
        }
        switch (b8) {
            case 37:
                N(1);
                O(2);
                break;
            case 38:
                N(1);
                O(3);
                break;
            case 39:
                N(1);
                O(4);
                break;
            default:
                int i8 = this.f11276p;
                if (i8 != 0) {
                    if (b8 == 33) {
                        this.f11273m.f();
                        break;
                    } else {
                        switch (b8) {
                            case 44:
                                this.f11274n = Collections.emptyList();
                                int i9 = this.f11276p;
                                if (i9 != 1 && i9 != 3) {
                                }
                                break;
                            case 45:
                                if (i8 == 1 && !this.f11273m.i()) {
                                    this.f11273m.k();
                                    break;
                                }
                                break;
                            case 47:
                                this.f11274n = s();
                                break;
                        }
                        M();
                        break;
                    }
                }
                break;
        }
    }

    private void z(byte b8, byte b9) {
        int i8 = f11265y[b8 & 7];
        if ((b9 & 32) != 0) {
            i8++;
        }
        if (i8 != this.f11273m.f11288d) {
            if (this.f11276p != 1 && !this.f11273m.i()) {
                C0104a c0104a = new C0104a(this.f11276p, this.f11277q);
                this.f11273m = c0104a;
                this.f11272l.add(c0104a);
            }
            this.f11273m.f11288d = i8;
        }
        boolean z8 = (b9 & 16) == 16;
        boolean z9 = (b9 & 1) == 1;
        int i9 = (b9 >> 1) & 7;
        this.f11273m.p(z8 ? 8 : i9, z9);
        if (z8) {
            this.f11273m.f11289e = f11266z[i9];
        }
    }

    @Override // e2.f, y0.d
    public void a() {
    }

    @Override // e2.f, d2.i
    public /* bridge */ /* synthetic */ void b(long j8) {
        super.b(j8);
    }

    @Override // e2.f
    protected h f() {
        List<d2.b> list = this.f11274n;
        this.f11275o = list;
        return new g((List) p2.a.e(list));
    }

    @Override // e2.f, y0.d
    public void flush() {
        super.flush();
        this.f11274n = null;
        this.f11275o = null;
        N(0);
        O(4);
        M();
        this.f11278r = false;
        this.f11279s = false;
        this.f11280t = (byte) 0;
        this.f11281u = (byte) 0;
        this.f11282v = 0;
        this.f11283w = true;
        this.f11284x = -9223372036854775807L;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0064  */
    @Override // e2.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void g(d2.l r10) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e2.a.g(d2.l):void");
    }

    @Override // e2.f
    /* renamed from: h */
    public /* bridge */ /* synthetic */ l d() throws j {
        return super.d();
    }

    @Override // e2.f, y0.d
    /* renamed from: i */
    public m c() throws j {
        m mVarJ;
        m mVarC = super.c();
        if (mVarC != null) {
            return mVarC;
        }
        if (!P() || (mVarJ = j()) == null) {
            return null;
        }
        this.f11274n = Collections.emptyList();
        this.f11284x = -9223372036854775807L;
        mVarJ.v(k(), f(), Long.MAX_VALUE);
        return mVarJ;
    }

    @Override // e2.f
    protected boolean l() {
        return this.f11274n != this.f11275o;
    }

    @Override // e2.f
    /* renamed from: m */
    public /* bridge */ /* synthetic */ void e(l lVar) throws j {
        super.e(lVar);
    }
}
