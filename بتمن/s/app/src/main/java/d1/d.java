package d1;

import a1.b0;
import a1.e0;
import a1.l;
import a1.m;
import a1.n;
import a1.q;
import a1.r;
import a1.s;
import a1.t;
import a1.u;
import a1.v;
import android.net.Uri;
import com.google.android.exoplayer2.metadata.Metadata;
import java.io.IOException;
import java.util.Map;
import p2.a0;
import p2.m0;

/* loaded from: classes.dex */
public final class d implements l {

    /* renamed from: o, reason: collision with root package name */
    public static final r f11112o = new r() { // from class: d1.c
        @Override // a1.r
        public final l[] a() {
            return d.k();
        }

        @Override // a1.r
        public /* synthetic */ l[] b(Uri uri, Map map) {
            return q.a(this, uri, map);
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f11113a;

    /* renamed from: b, reason: collision with root package name */
    private final a0 f11114b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f11115c;

    /* renamed from: d, reason: collision with root package name */
    private final s.a f11116d;

    /* renamed from: e, reason: collision with root package name */
    private n f11117e;

    /* renamed from: f, reason: collision with root package name */
    private e0 f11118f;

    /* renamed from: g, reason: collision with root package name */
    private int f11119g;

    /* renamed from: h, reason: collision with root package name */
    private Metadata f11120h;

    /* renamed from: i, reason: collision with root package name */
    private v f11121i;

    /* renamed from: j, reason: collision with root package name */
    private int f11122j;

    /* renamed from: k, reason: collision with root package name */
    private int f11123k;

    /* renamed from: l, reason: collision with root package name */
    private b f11124l;

    /* renamed from: m, reason: collision with root package name */
    private int f11125m;

    /* renamed from: n, reason: collision with root package name */
    private long f11126n;

    public d() {
        this(0);
    }

    public d(int i8) {
        this.f11113a = new byte[42];
        this.f11114b = new a0(new byte[32768], 0);
        this.f11115c = (i8 & 1) != 0;
        this.f11116d = new s.a();
        this.f11119g = 0;
    }

    private long e(a0 a0Var, boolean z8) {
        boolean zD;
        p2.a.e(this.f11121i);
        int iE = a0Var.e();
        while (true) {
            if (iE > a0Var.f() - 16) {
                if (!z8) {
                    a0Var.O(iE);
                    return -1L;
                }
                while (iE <= a0Var.f() - this.f11122j) {
                    a0Var.O(iE);
                    try {
                        zD = s.d(a0Var, this.f11121i, this.f11123k, this.f11116d);
                    } catch (IndexOutOfBoundsException unused) {
                        zD = false;
                    }
                    if (!(a0Var.e() <= a0Var.f() ? zD : false)) {
                        iE++;
                    }
                }
                a0Var.O(a0Var.f());
                return -1L;
            }
            a0Var.O(iE);
            if (s.d(a0Var, this.f11121i, this.f11123k, this.f11116d)) {
                break;
            }
            iE++;
        }
        a0Var.O(iE);
        return this.f11116d.f185a;
    }

    private void g(m mVar) throws IOException {
        this.f11123k = t.b(mVar);
        ((n) m0.j(this.f11117e)).j(i(mVar.getPosition(), mVar.a()));
        this.f11119g = 5;
    }

    private b0 i(long j8, long j9) {
        p2.a.e(this.f11121i);
        v vVar = this.f11121i;
        if (vVar.f199k != null) {
            return new u(vVar, j8);
        }
        if (j9 == -1 || vVar.f198j <= 0) {
            return new b0.b(vVar.f());
        }
        b bVar = new b(vVar, this.f11123k, j8, j9);
        this.f11124l = bVar;
        return bVar.b();
    }

    private void j(m mVar) throws IOException {
        byte[] bArr = this.f11113a;
        mVar.n(bArr, 0, bArr.length);
        mVar.k();
        this.f11119g = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ l[] k() {
        return new l[]{new d()};
    }

    private void l() {
        ((e0) m0.j(this.f11118f)).f((this.f11126n * 1000000) / ((v) m0.j(this.f11121i)).f193e, 1, this.f11125m, 0, null);
    }

    private int m(m mVar, a1.a0 a0Var) throws IOException {
        boolean z8;
        p2.a.e(this.f11118f);
        p2.a.e(this.f11121i);
        b bVar = this.f11124l;
        if (bVar != null && bVar.d()) {
            return this.f11124l.c(mVar, a0Var);
        }
        if (this.f11126n == -1) {
            this.f11126n = s.i(mVar, this.f11121i);
            return 0;
        }
        int iF = this.f11114b.f();
        if (iF < 32768) {
            int i8 = mVar.read(this.f11114b.d(), iF, 32768 - iF);
            z8 = i8 == -1;
            if (!z8) {
                this.f11114b.N(iF + i8);
            } else if (this.f11114b.a() == 0) {
                l();
                return -1;
            }
        } else {
            z8 = false;
        }
        int iE = this.f11114b.e();
        int i9 = this.f11125m;
        int i10 = this.f11122j;
        if (i9 < i10) {
            a0 a0Var2 = this.f11114b;
            a0Var2.P(Math.min(i10 - i9, a0Var2.a()));
        }
        long jE = e(this.f11114b, z8);
        int iE2 = this.f11114b.e() - iE;
        this.f11114b.O(iE);
        this.f11118f.d(this.f11114b, iE2);
        this.f11125m += iE2;
        if (jE != -1) {
            l();
            this.f11125m = 0;
            this.f11126n = jE;
        }
        if (this.f11114b.a() < 16) {
            int iA = this.f11114b.a();
            System.arraycopy(this.f11114b.d(), this.f11114b.e(), this.f11114b.d(), 0, iA);
            this.f11114b.O(0);
            this.f11114b.N(iA);
        }
        return 0;
    }

    private void n(m mVar) throws IOException {
        this.f11120h = t.d(mVar, !this.f11115c);
        this.f11119g = 1;
    }

    private void o(m mVar) throws IOException {
        t.a aVar = new t.a(this.f11121i);
        boolean zE = false;
        while (!zE) {
            zE = t.e(mVar, aVar);
            this.f11121i = (v) m0.j(aVar.f186a);
        }
        p2.a.e(this.f11121i);
        this.f11122j = Math.max(this.f11121i.f191c, 6);
        ((e0) m0.j(this.f11118f)).b(this.f11121i.g(this.f11113a, this.f11120h));
        this.f11119g = 4;
    }

    private void p(m mVar) throws IOException {
        t.i(mVar);
        this.f11119g = 3;
    }

    @Override // a1.l
    public void a() {
    }

    @Override // a1.l
    public void c(long j8, long j9) {
        if (j8 == 0) {
            this.f11119g = 0;
        } else {
            b bVar = this.f11124l;
            if (bVar != null) {
                bVar.h(j9);
            }
        }
        this.f11126n = j9 != 0 ? -1L : 0L;
        this.f11125m = 0;
        this.f11114b.K(0);
    }

    @Override // a1.l
    public void d(n nVar) {
        this.f11117e = nVar;
        this.f11118f = nVar.d(0, 1);
        nVar.o();
    }

    @Override // a1.l
    public int f(m mVar, a1.a0 a0Var) throws IOException {
        int i8 = this.f11119g;
        if (i8 == 0) {
            n(mVar);
            return 0;
        }
        if (i8 == 1) {
            j(mVar);
            return 0;
        }
        if (i8 == 2) {
            p(mVar);
            return 0;
        }
        if (i8 == 3) {
            o(mVar);
            return 0;
        }
        if (i8 == 4) {
            g(mVar);
            return 0;
        }
        if (i8 == 5) {
            return m(mVar, a0Var);
        }
        throw new IllegalStateException();
    }

    @Override // a1.l
    public boolean h(m mVar) throws IOException {
        t.c(mVar, false);
        return t.a(mVar);
    }
}
