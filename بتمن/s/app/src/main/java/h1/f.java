package h1;

import a1.k;
import a1.l;
import a1.m;
import a1.n;
import a1.q;
import a1.r;
import a1.x;
import a1.y;
import android.net.Uri;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import h1.g;
import java.io.EOFException;
import java.io.IOException;
import java.util.Map;
import p2.a0;
import p2.m0;
import r1.b;
import v0.m2;
import v0.r1;
import x0.e0;

/* loaded from: classes.dex */
public final class f implements l {

    /* renamed from: u, reason: collision with root package name */
    public static final r f11923u = new r() { // from class: h1.d
        @Override // a1.r
        public final l[] a() {
            return f.p();
        }

        @Override // a1.r
        public /* synthetic */ l[] b(Uri uri, Map map) {
            return q.a(this, uri, map);
        }
    };

    /* renamed from: v, reason: collision with root package name */
    private static final b.a f11924v = new b.a() { // from class: h1.e
        @Override // r1.b.a
        public final boolean a(int i8, int i9, int i10, int i11, int i12) {
            return f.q(i8, i9, i10, i11, i12);
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private final int f11925a;

    /* renamed from: b, reason: collision with root package name */
    private final long f11926b;

    /* renamed from: c, reason: collision with root package name */
    private final a0 f11927c;

    /* renamed from: d, reason: collision with root package name */
    private final e0.a f11928d;

    /* renamed from: e, reason: collision with root package name */
    private final x f11929e;

    /* renamed from: f, reason: collision with root package name */
    private final y f11930f;

    /* renamed from: g, reason: collision with root package name */
    private final a1.e0 f11931g;

    /* renamed from: h, reason: collision with root package name */
    private n f11932h;

    /* renamed from: i, reason: collision with root package name */
    private a1.e0 f11933i;

    /* renamed from: j, reason: collision with root package name */
    private a1.e0 f11934j;

    /* renamed from: k, reason: collision with root package name */
    private int f11935k;

    /* renamed from: l, reason: collision with root package name */
    private Metadata f11936l;

    /* renamed from: m, reason: collision with root package name */
    private long f11937m;

    /* renamed from: n, reason: collision with root package name */
    private long f11938n;

    /* renamed from: o, reason: collision with root package name */
    private long f11939o;

    /* renamed from: p, reason: collision with root package name */
    private int f11940p;

    /* renamed from: q, reason: collision with root package name */
    private g f11941q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f11942r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f11943s;

    /* renamed from: t, reason: collision with root package name */
    private long f11944t;

    public f() {
        this(0);
    }

    public f(int i8) {
        this(i8, -9223372036854775807L);
    }

    public f(int i8, long j8) {
        this.f11925a = (i8 & 2) != 0 ? i8 | 1 : i8;
        this.f11926b = j8;
        this.f11927c = new a0(10);
        this.f11928d = new e0.a();
        this.f11929e = new x();
        this.f11937m = -9223372036854775807L;
        this.f11930f = new y();
        k kVar = new k();
        this.f11931g = kVar;
        this.f11934j = kVar;
    }

    private void g() {
        p2.a.h(this.f11933i);
        m0.j(this.f11932h);
    }

    private g i(m mVar) throws IOException {
        long jM;
        long j8;
        long j9;
        long jE;
        g gVarS = s(mVar);
        c cVarR = r(this.f11936l, mVar.getPosition());
        if (this.f11942r) {
            return new g.a();
        }
        if ((this.f11925a & 4) != 0) {
            if (cVarR != null) {
                j9 = cVarR.j();
                jE = cVarR.e();
            } else if (gVarS != null) {
                j9 = gVarS.j();
                jE = gVarS.e();
            } else {
                jM = m(this.f11936l);
                j8 = -1;
                gVarS = new b(jM, mVar.getPosition(), j8);
            }
            j8 = jE;
            jM = j9;
            gVarS = new b(jM, mVar.getPosition(), j8);
        } else if (cVarR != null) {
            gVarS = cVarR;
        } else if (gVarS == null) {
            gVarS = null;
        }
        if (gVarS == null || !(gVarS.g() || (this.f11925a & 1) == 0)) {
            return l(mVar, (this.f11925a & 2) != 0);
        }
        return gVarS;
    }

    private long j(long j8) {
        return this.f11937m + ((j8 * 1000000) / this.f11928d.f18466d);
    }

    private g l(m mVar, boolean z8) throws IOException {
        mVar.n(this.f11927c.d(), 0, 4);
        this.f11927c.O(0);
        this.f11928d.a(this.f11927c.m());
        return new a(mVar.a(), mVar.getPosition(), this.f11928d, z8);
    }

    private static long m(Metadata metadata) {
        if (metadata == null) {
            return -9223372036854775807L;
        }
        int iD = metadata.d();
        for (int i8 = 0; i8 < iD; i8++) {
            Metadata.Entry entryC = metadata.c(i8);
            if (entryC instanceof TextInformationFrame) {
                TextInformationFrame textInformationFrame = (TextInformationFrame) entryC;
                if (textInformationFrame.f4603g.equals("TLEN")) {
                    return m0.B0(Long.parseLong(textInformationFrame.f4615i));
                }
            }
        }
        return -9223372036854775807L;
    }

    private static int n(a0 a0Var, int i8) {
        if (a0Var.f() >= i8 + 4) {
            a0Var.O(i8);
            int iM = a0Var.m();
            if (iM == 1483304551 || iM == 1231971951) {
                return iM;
            }
        }
        if (a0Var.f() < 40) {
            return 0;
        }
        a0Var.O(36);
        return a0Var.m() == 1447187017 ? 1447187017 : 0;
    }

    private static boolean o(int i8, long j8) {
        return ((long) (i8 & (-128000))) == (j8 & (-128000));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ l[] p() {
        return new l[]{new f()};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean q(int i8, int i9, int i10, int i11, int i12) {
        return (i9 == 67 && i10 == 79 && i11 == 77 && (i12 == 77 || i8 == 2)) || (i9 == 77 && i10 == 76 && i11 == 76 && (i12 == 84 || i8 == 2));
    }

    private static c r(Metadata metadata, long j8) {
        if (metadata == null) {
            return null;
        }
        int iD = metadata.d();
        for (int i8 = 0; i8 < iD; i8++) {
            Metadata.Entry entryC = metadata.c(i8);
            if (entryC instanceof MlltFrame) {
                return c.a(j8, (MlltFrame) entryC, m(metadata));
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private h1.g s(a1.m r11) throws java.io.IOException {
        /*
            r10 = this;
            p2.a0 r5 = new p2.a0
            x0.e0$a r0 = r10.f11928d
            int r0 = r0.f18465c
            r5.<init>(r0)
            byte[] r0 = r5.d()
            x0.e0$a r1 = r10.f11928d
            int r1 = r1.f18465c
            r6 = 0
            r11.n(r0, r6, r1)
            x0.e0$a r0 = r10.f11928d
            int r1 = r0.f18463a
            r2 = 1
            r1 = r1 & r2
            r3 = 21
            int r0 = r0.f18467e
            if (r1 == 0) goto L28
            if (r0 == r2) goto L2a
            r3 = 36
            r7 = 36
            goto L31
        L28:
            if (r0 == r2) goto L2d
        L2a:
            r7 = 21
            goto L31
        L2d:
            r3 = 13
            r7 = 13
        L31:
            int r8 = n(r5, r7)
            r0 = 1483304551(0x58696e67, float:1.02664153E15)
            r9 = 1231971951(0x496e666f, float:976486.94)
            if (r8 == r0) goto L60
            if (r8 != r9) goto L40
            goto L60
        L40:
            r0 = 1447187017(0x56425249, float:5.3414667E13)
            if (r8 != r0) goto L5b
            long r0 = r11.a()
            long r2 = r11.getPosition()
            x0.e0$a r4 = r10.f11928d
            h1.h r0 = h1.h.a(r0, r2, r4, r5)
            x0.e0$a r1 = r10.f11928d
            int r1 = r1.f18465c
            r11.l(r1)
            goto Lb0
        L5b:
            r0 = 0
            r11.k()
            goto Lb0
        L60:
            long r0 = r11.a()
            long r2 = r11.getPosition()
            x0.e0$a r4 = r10.f11928d
            h1.i r0 = h1.i.a(r0, r2, r4, r5)
            if (r0 == 0) goto L9a
            a1.x r1 = r10.f11929e
            boolean r1 = r1.a()
            if (r1 != 0) goto L9a
            r11.k()
            int r7 = r7 + 141
            r11.f(r7)
            p2.a0 r1 = r10.f11927c
            byte[] r1 = r1.d()
            r2 = 3
            r11.n(r1, r6, r2)
            p2.a0 r1 = r10.f11927c
            r1.O(r6)
            a1.x r1 = r10.f11929e
            p2.a0 r2 = r10.f11927c
            int r2 = r2.F()
            r1.d(r2)
        L9a:
            x0.e0$a r1 = r10.f11928d
            int r1 = r1.f18465c
            r11.l(r1)
            if (r0 == 0) goto Lb0
            boolean r1 = r0.g()
            if (r1 != 0) goto Lb0
            if (r8 != r9) goto Lb0
            h1.g r11 = r10.l(r11, r6)
            return r11
        Lb0:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: h1.f.s(a1.m):h1.g");
    }

    private boolean t(m mVar) throws IOException {
        g gVar = this.f11941q;
        if (gVar != null) {
            long jE = gVar.e();
            if (jE != -1 && mVar.e() > jE - 4) {
                return true;
            }
        }
        try {
            return !mVar.d(this.f11927c.d(), 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    private int u(m mVar) throws IOException {
        if (this.f11935k == 0) {
            try {
                w(mVar, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.f11941q == null) {
            g gVarI = i(mVar);
            this.f11941q = gVarI;
            this.f11932h.j(gVarI);
            this.f11934j.b(new r1.b().e0(this.f11928d.f18464b).W(4096).H(this.f11928d.f18467e).f0(this.f11928d.f18466d).N(this.f11929e.f205a).O(this.f11929e.f206b).X((this.f11925a & 8) != 0 ? null : this.f11936l).E());
            this.f11939o = mVar.getPosition();
        } else if (this.f11939o != 0) {
            long position = mVar.getPosition();
            long j8 = this.f11939o;
            if (position < j8) {
                mVar.l((int) (j8 - position));
            }
        }
        return v(mVar);
    }

    private int v(m mVar) throws IOException {
        if (this.f11940p == 0) {
            mVar.k();
            if (t(mVar)) {
                return -1;
            }
            this.f11927c.O(0);
            int iM = this.f11927c.m();
            if (!o(iM, this.f11935k) || e0.j(iM) == -1) {
                mVar.l(1);
                this.f11935k = 0;
                return 0;
            }
            this.f11928d.a(iM);
            if (this.f11937m == -9223372036854775807L) {
                this.f11937m = this.f11941q.b(mVar.getPosition());
                if (this.f11926b != -9223372036854775807L) {
                    this.f11937m += this.f11926b - this.f11941q.b(0L);
                }
            }
            this.f11940p = this.f11928d.f18465c;
            g gVar = this.f11941q;
            if (gVar instanceof b) {
                b bVar = (b) gVar;
                bVar.c(j(this.f11938n + r0.f18469g), mVar.getPosition() + this.f11928d.f18465c);
                if (this.f11943s && bVar.a(this.f11944t)) {
                    this.f11943s = false;
                    this.f11934j = this.f11933i;
                }
            }
        }
        int iC = this.f11934j.c(mVar, this.f11940p, true);
        if (iC == -1) {
            return -1;
        }
        int i8 = this.f11940p - iC;
        this.f11940p = i8;
        if (i8 > 0) {
            return 0;
        }
        this.f11934j.f(j(this.f11938n), 1, this.f11928d.f18465c, 0, null);
        this.f11938n += this.f11928d.f18469g;
        this.f11940p = 0;
        return 0;
    }

    private boolean w(m mVar, boolean z8) throws IOException {
        int i8;
        int iE;
        int iJ;
        int i9 = z8 ? 32768 : 131072;
        mVar.k();
        if (mVar.getPosition() == 0) {
            Metadata metadataA = this.f11930f.a(mVar, (this.f11925a & 8) == 0 ? null : f11924v);
            this.f11936l = metadataA;
            if (metadataA != null) {
                this.f11929e.c(metadataA);
            }
            iE = (int) mVar.e();
            if (!z8) {
                mVar.l(iE);
            }
            i8 = 0;
        } else {
            i8 = 0;
            iE = 0;
        }
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (!t(mVar)) {
                this.f11927c.O(0);
                int iM = this.f11927c.m();
                if ((i8 == 0 || o(iM, i8)) && (iJ = e0.j(iM)) != -1) {
                    i10++;
                    if (i10 != 1) {
                        if (i10 == 4) {
                            break;
                        }
                    } else {
                        this.f11928d.a(iM);
                        i8 = iM;
                    }
                    mVar.f(iJ - 4);
                } else {
                    int i12 = i11 + 1;
                    if (i11 == i9) {
                        if (z8) {
                            return false;
                        }
                        throw m2.a("Searched too many bytes.", null);
                    }
                    if (z8) {
                        mVar.k();
                        mVar.f(iE + i12);
                    } else {
                        mVar.l(1);
                    }
                    i11 = i12;
                    i8 = 0;
                    i10 = 0;
                }
            } else if (i10 <= 0) {
                throw new EOFException();
            }
        }
        if (z8) {
            mVar.l(iE + i11);
        } else {
            mVar.k();
        }
        this.f11935k = i8;
        return true;
    }

    @Override // a1.l
    public void a() {
    }

    @Override // a1.l
    public void c(long j8, long j9) {
        this.f11935k = 0;
        this.f11937m = -9223372036854775807L;
        this.f11938n = 0L;
        this.f11940p = 0;
        this.f11944t = j9;
        g gVar = this.f11941q;
        if (!(gVar instanceof b) || ((b) gVar).a(j9)) {
            return;
        }
        this.f11943s = true;
        this.f11934j = this.f11931g;
    }

    @Override // a1.l
    public void d(n nVar) {
        this.f11932h = nVar;
        a1.e0 e0VarD = nVar.d(0, 1);
        this.f11933i = e0VarD;
        this.f11934j = e0VarD;
        this.f11932h.o();
    }

    @Override // a1.l
    public int f(m mVar, a1.a0 a0Var) throws IOException {
        g();
        int iU = u(mVar);
        if (iU == -1 && (this.f11941q instanceof b)) {
            long j8 = j(this.f11938n);
            if (this.f11941q.j() != j8) {
                ((b) this.f11941q).d(j8);
                this.f11932h.j(this.f11941q);
            }
        }
        return iU;
    }

    @Override // a1.l
    public boolean h(m mVar) throws IOException {
        return w(mVar, true);
    }

    public void k() {
        this.f11942r = true;
    }
}
