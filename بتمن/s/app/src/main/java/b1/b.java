package b1;

import a1.a0;
import a1.b0;
import a1.e;
import a1.e0;
import a1.l;
import a1.m;
import a1.n;
import a1.q;
import a1.r;
import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.Map;
import p2.m0;
import v0.m2;
import v0.r1;

/* loaded from: classes.dex */
public final class b implements l {

    /* renamed from: r, reason: collision with root package name */
    private static final int[] f2924r;

    /* renamed from: u, reason: collision with root package name */
    private static final int f2927u;

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f2928a;

    /* renamed from: b, reason: collision with root package name */
    private final int f2929b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f2930c;

    /* renamed from: d, reason: collision with root package name */
    private long f2931d;

    /* renamed from: e, reason: collision with root package name */
    private int f2932e;

    /* renamed from: f, reason: collision with root package name */
    private int f2933f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f2934g;

    /* renamed from: h, reason: collision with root package name */
    private long f2935h;

    /* renamed from: i, reason: collision with root package name */
    private int f2936i;

    /* renamed from: j, reason: collision with root package name */
    private int f2937j;

    /* renamed from: k, reason: collision with root package name */
    private long f2938k;

    /* renamed from: l, reason: collision with root package name */
    private n f2939l;

    /* renamed from: m, reason: collision with root package name */
    private e0 f2940m;

    /* renamed from: n, reason: collision with root package name */
    private b0 f2941n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f2942o;

    /* renamed from: p, reason: collision with root package name */
    public static final r f2922p = new r() { // from class: b1.a
        @Override // a1.r
        public final l[] a() {
            return b.n();
        }

        @Override // a1.r
        public /* synthetic */ l[] b(Uri uri, Map map) {
            return q.a(this, uri, map);
        }
    };

    /* renamed from: q, reason: collision with root package name */
    private static final int[] f2923q = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* renamed from: s, reason: collision with root package name */
    private static final byte[] f2925s = m0.m0("#!AMR\n");

    /* renamed from: t, reason: collision with root package name */
    private static final byte[] f2926t = m0.m0("#!AMR-WB\n");

    static {
        int[] iArr = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        f2924r = iArr;
        f2927u = iArr[8];
    }

    public b() {
        this(0);
    }

    public b(int i8) {
        this.f2929b = (i8 & 2) != 0 ? i8 | 1 : i8;
        this.f2928a = new byte[1];
        this.f2936i = -1;
    }

    private void e() {
        p2.a.h(this.f2940m);
        m0.j(this.f2939l);
    }

    private static int g(int i8, long j8) {
        return (int) (((i8 * 8) * 1000000) / j8);
    }

    private b0 i(long j8, boolean z8) {
        return new e(j8, this.f2935h, g(this.f2936i, 20000L), this.f2936i, z8);
    }

    private int j(int i8) throws m2 {
        if (l(i8)) {
            return this.f2930c ? f2924r[i8] : f2923q[i8];
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Illegal AMR ");
        sb.append(this.f2930c ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i8);
        throw m2.a(sb.toString(), null);
    }

    private boolean k(int i8) {
        return !this.f2930c && (i8 < 12 || i8 > 14);
    }

    private boolean l(int i8) {
        return i8 >= 0 && i8 <= 15 && (m(i8) || k(i8));
    }

    private boolean m(int i8) {
        return this.f2930c && (i8 < 10 || i8 > 13);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ l[] n() {
        return new l[]{new b()};
    }

    private void o() {
        if (this.f2942o) {
            return;
        }
        this.f2942o = true;
        boolean z8 = this.f2930c;
        this.f2940m.b(new r1.b().e0(z8 ? "audio/amr-wb" : "audio/3gpp").W(f2927u).H(1).f0(z8 ? 16000 : 8000).E());
    }

    private void p(long j8, int i8) {
        b0 bVar;
        int i9;
        if (this.f2934g) {
            return;
        }
        int i10 = this.f2929b;
        if ((i10 & 1) == 0 || j8 == -1 || !((i9 = this.f2936i) == -1 || i9 == this.f2932e)) {
            bVar = new b0.b(-9223372036854775807L);
        } else if (this.f2937j < 20 && i8 != -1) {
            return;
        } else {
            bVar = i(j8, (i10 & 2) != 0);
        }
        this.f2941n = bVar;
        this.f2939l.j(bVar);
        this.f2934g = true;
    }

    private static boolean q(m mVar, byte[] bArr) throws IOException {
        mVar.k();
        byte[] bArr2 = new byte[bArr.length];
        mVar.n(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    private int r(m mVar) throws IOException {
        mVar.k();
        mVar.n(this.f2928a, 0, 1);
        byte b8 = this.f2928a[0];
        if ((b8 & 131) <= 0) {
            return j((b8 >> 3) & 15);
        }
        throw m2.a("Invalid padding bits for frame header " + ((int) b8), null);
    }

    private boolean s(m mVar) throws IOException {
        int length;
        byte[] bArr = f2925s;
        if (q(mVar, bArr)) {
            this.f2930c = false;
            length = bArr.length;
        } else {
            byte[] bArr2 = f2926t;
            if (!q(mVar, bArr2)) {
                return false;
            }
            this.f2930c = true;
            length = bArr2.length;
        }
        mVar.l(length);
        return true;
    }

    private int t(m mVar) throws IOException {
        if (this.f2933f == 0) {
            try {
                int iR = r(mVar);
                this.f2932e = iR;
                this.f2933f = iR;
                if (this.f2936i == -1) {
                    this.f2935h = mVar.getPosition();
                    this.f2936i = this.f2932e;
                }
                if (this.f2936i == this.f2932e) {
                    this.f2937j++;
                }
            } catch (EOFException unused) {
                return -1;
            }
        }
        int iC = this.f2940m.c(mVar, this.f2933f, true);
        if (iC == -1) {
            return -1;
        }
        int i8 = this.f2933f - iC;
        this.f2933f = i8;
        if (i8 > 0) {
            return 0;
        }
        this.f2940m.f(this.f2938k + this.f2931d, 1, this.f2932e, 0, null);
        this.f2931d += 20000;
        return 0;
    }

    @Override // a1.l
    public void a() {
    }

    @Override // a1.l
    public void c(long j8, long j9) {
        this.f2931d = 0L;
        this.f2932e = 0;
        this.f2933f = 0;
        if (j8 != 0) {
            b0 b0Var = this.f2941n;
            if (b0Var instanceof e) {
                this.f2938k = ((e) b0Var).c(j8);
                return;
            }
        }
        this.f2938k = 0L;
    }

    @Override // a1.l
    public void d(n nVar) {
        this.f2939l = nVar;
        this.f2940m = nVar.d(0, 1);
        nVar.o();
    }

    @Override // a1.l
    public int f(m mVar, a0 a0Var) throws IOException {
        e();
        if (mVar.getPosition() == 0 && !s(mVar)) {
            throw m2.a("Could not find AMR header.", null);
        }
        o();
        int iT = t(mVar);
        p(mVar.a(), iT);
        return iT;
    }

    @Override // a1.l
    public boolean h(m mVar) throws IOException {
        return s(mVar);
    }
}
