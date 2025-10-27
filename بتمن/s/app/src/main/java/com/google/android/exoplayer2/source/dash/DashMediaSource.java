package com.google.android.exoplayer2.source.dash;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.source.dash.a;
import com.google.android.exoplayer2.source.dash.c;
import com.google.android.exoplayer2.source.dash.e;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.RoundingMode;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import o2.h0;
import o2.i0;
import o2.j0;
import o2.k0;
import o2.l;
import o2.q0;
import o2.y;
import p2.d0;
import p2.m0;
import p2.r;
import u1.e0;
import u1.i;
import u1.q;
import u1.t;
import u1.u;
import u1.x;
import v0.m2;
import v0.o1;
import v0.r3;
import v0.z1;
import y1.j;
import z0.o;

/* loaded from: classes.dex */
public final class DashMediaSource extends u1.a {
    private final SparseArray<com.google.android.exoplayer2.source.dash.b> A;
    private final Runnable B;
    private final Runnable C;
    private final e.b D;
    private final j0 E;
    private l F;
    private i0 G;
    private q0 H;
    private IOException I;
    private Handler J;
    private z1.g K;
    private Uri L;
    private Uri M;
    private y1.c N;
    private boolean O;
    private long P;
    private long Q;
    private long R;
    private int S;
    private long T;
    private int U;

    /* renamed from: n, reason: collision with root package name */
    private final z1 f4676n;

    /* renamed from: o, reason: collision with root package name */
    private final boolean f4677o;

    /* renamed from: p, reason: collision with root package name */
    private final l.a f4678p;

    /* renamed from: q, reason: collision with root package name */
    private final a.InterfaceC0073a f4679q;

    /* renamed from: r, reason: collision with root package name */
    private final i f4680r;

    /* renamed from: s, reason: collision with root package name */
    private final com.google.android.exoplayer2.drm.l f4681s;

    /* renamed from: t, reason: collision with root package name */
    private final h0 f4682t;

    /* renamed from: u, reason: collision with root package name */
    private final x1.b f4683u;

    /* renamed from: v, reason: collision with root package name */
    private final long f4684v;

    /* renamed from: w, reason: collision with root package name */
    private final e0.a f4685w;

    /* renamed from: x, reason: collision with root package name */
    private final k0.a<? extends y1.c> f4686x;

    /* renamed from: y, reason: collision with root package name */
    private final e f4687y;

    /* renamed from: z, reason: collision with root package name */
    private final Object f4688z;

    public static final class Factory implements x.a {

        /* renamed from: a, reason: collision with root package name */
        private final a.InterfaceC0073a f4689a;

        /* renamed from: b, reason: collision with root package name */
        private final l.a f4690b;

        /* renamed from: c, reason: collision with root package name */
        private o f4691c;

        /* renamed from: d, reason: collision with root package name */
        private i f4692d;

        /* renamed from: e, reason: collision with root package name */
        private h0 f4693e;

        /* renamed from: f, reason: collision with root package name */
        private long f4694f;

        /* renamed from: g, reason: collision with root package name */
        private k0.a<? extends y1.c> f4695g;

        public Factory(a.InterfaceC0073a interfaceC0073a, l.a aVar) {
            this.f4689a = (a.InterfaceC0073a) p2.a.e(interfaceC0073a);
            this.f4690b = aVar;
            this.f4691c = new com.google.android.exoplayer2.drm.i();
            this.f4693e = new y();
            this.f4694f = 30000L;
            this.f4692d = new u1.l();
        }

        public Factory(l.a aVar) {
            this(new c.a(aVar), aVar);
        }

        public DashMediaSource a(z1 z1Var) {
            p2.a.e(z1Var.f17744h);
            k0.a dVar = this.f4695g;
            if (dVar == null) {
                dVar = new y1.d();
            }
            List<StreamKey> list = z1Var.f17744h.f17812e;
            return new DashMediaSource(z1Var, null, this.f4690b, !list.isEmpty() ? new t1.b(dVar, list) : dVar, this.f4689a, this.f4692d, this.f4691c.a(z1Var), this.f4693e, this.f4694f, null);
        }
    }

    class a implements d0.b {
        a() {
        }

        @Override // p2.d0.b
        public void a(IOException iOException) {
            DashMediaSource.this.a0(iOException);
        }

        @Override // p2.d0.b
        public void b() {
            DashMediaSource.this.b0(d0.h());
        }
    }

    private static final class b extends r3 {

        /* renamed from: i, reason: collision with root package name */
        private final long f4697i;

        /* renamed from: j, reason: collision with root package name */
        private final long f4698j;

        /* renamed from: k, reason: collision with root package name */
        private final long f4699k;

        /* renamed from: l, reason: collision with root package name */
        private final int f4700l;

        /* renamed from: m, reason: collision with root package name */
        private final long f4701m;

        /* renamed from: n, reason: collision with root package name */
        private final long f4702n;

        /* renamed from: o, reason: collision with root package name */
        private final long f4703o;

        /* renamed from: p, reason: collision with root package name */
        private final y1.c f4704p;

        /* renamed from: q, reason: collision with root package name */
        private final z1 f4705q;

        /* renamed from: r, reason: collision with root package name */
        private final z1.g f4706r;

        public b(long j8, long j9, long j10, int i8, long j11, long j12, long j13, y1.c cVar, z1 z1Var, z1.g gVar) {
            p2.a.f(cVar.f19030d == (gVar != null));
            this.f4697i = j8;
            this.f4698j = j9;
            this.f4699k = j10;
            this.f4700l = i8;
            this.f4701m = j11;
            this.f4702n = j12;
            this.f4703o = j13;
            this.f4704p = cVar;
            this.f4705q = z1Var;
            this.f4706r = gVar;
        }

        private long x(long j8) {
            x1.f fVarL;
            long j9 = this.f4703o;
            if (!y(this.f4704p)) {
                return j9;
            }
            if (j8 > 0) {
                j9 += j8;
                if (j9 > this.f4702n) {
                    return -9223372036854775807L;
                }
            }
            long j10 = this.f4701m + j9;
            long jG = this.f4704p.g(0);
            int i8 = 0;
            while (i8 < this.f4704p.e() - 1 && j10 >= jG) {
                j10 -= jG;
                i8++;
                jG = this.f4704p.g(i8);
            }
            y1.g gVarD = this.f4704p.d(i8);
            int iA = gVarD.a(2);
            return (iA == -1 || (fVarL = gVarD.f19064c.get(iA).f19019c.get(0).l()) == null || fVarL.i(jG) == 0) ? j9 : (j9 + fVarL.b(fVarL.f(j10, jG))) - j10;
        }

        private static boolean y(y1.c cVar) {
            return cVar.f19030d && cVar.f19031e != -9223372036854775807L && cVar.f19028b == -9223372036854775807L;
        }

        @Override // v0.r3
        public int f(Object obj) {
            int iIntValue;
            if ((obj instanceof Integer) && (iIntValue = ((Integer) obj).intValue() - this.f4700l) >= 0 && iIntValue < m()) {
                return iIntValue;
            }
            return -1;
        }

        @Override // v0.r3
        public r3.b k(int i8, r3.b bVar, boolean z8) {
            p2.a.c(i8, 0, m());
            return bVar.v(z8 ? this.f4704p.d(i8).f19062a : null, z8 ? Integer.valueOf(this.f4700l + i8) : null, 0, this.f4704p.g(i8), m0.B0(this.f4704p.d(i8).f19063b - this.f4704p.d(0).f19063b) - this.f4701m);
        }

        @Override // v0.r3
        public int m() {
            return this.f4704p.e();
        }

        @Override // v0.r3
        public Object q(int i8) {
            p2.a.c(i8, 0, m());
            return Integer.valueOf(this.f4700l + i8);
        }

        @Override // v0.r3
        public r3.d s(int i8, r3.d dVar, long j8) {
            p2.a.c(i8, 0, 1);
            long jX = x(j8);
            Object obj = r3.d.f17607x;
            z1 z1Var = this.f4705q;
            y1.c cVar = this.f4704p;
            return dVar.j(obj, z1Var, cVar, this.f4697i, this.f4698j, this.f4699k, true, y(cVar), this.f4706r, jX, this.f4702n, 0, m() - 1, this.f4701m);
        }

        @Override // v0.r3
        public int t() {
            return 1;
        }
    }

    private final class c implements e.b {
        private c() {
        }

        /* synthetic */ c(DashMediaSource dashMediaSource, a aVar) {
            this();
        }

        @Override // com.google.android.exoplayer2.source.dash.e.b
        public void a() {
            DashMediaSource.this.U();
        }

        @Override // com.google.android.exoplayer2.source.dash.e.b
        public void b(long j8) {
            DashMediaSource.this.T(j8);
        }
    }

    static final class d implements k0.a<Long> {

        /* renamed from: a, reason: collision with root package name */
        private static final Pattern f4708a = Pattern.compile("(.+?)(Z|((\\+|-|−)(\\d\\d)(:?(\\d\\d))?))");

        d() {
        }

        @Override // o2.k0.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Long a(Uri uri, InputStream inputStream) throws IOException, NumberFormatException {
            String line = new BufferedReader(new InputStreamReader(inputStream, s2.d.f16430c)).readLine();
            try {
                Matcher matcher = f4708a.matcher(line);
                if (!matcher.matches()) {
                    throw m2.c("Couldn't parse timestamp: " + line, null);
                }
                String strGroup = matcher.group(1);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                long time = simpleDateFormat.parse(strGroup).getTime();
                if (!"Z".equals(matcher.group(2))) {
                    long j8 = "+".equals(matcher.group(4)) ? 1L : -1L;
                    long j9 = Long.parseLong(matcher.group(5));
                    String strGroup2 = matcher.group(7);
                    time -= j8 * ((((j9 * 60) + (TextUtils.isEmpty(strGroup2) ? 0L : Long.parseLong(strGroup2))) * 60) * 1000);
                }
                return Long.valueOf(time);
            } catch (ParseException e8) {
                throw m2.c(null, e8);
            }
        }
    }

    private final class e implements i0.b<k0<y1.c>> {
        private e() {
        }

        /* synthetic */ e(DashMediaSource dashMediaSource, a aVar) {
            this();
        }

        @Override // o2.i0.b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void r(k0<y1.c> k0Var, long j8, long j9, boolean z8) {
            DashMediaSource.this.V(k0Var, j8, j9);
        }

        @Override // o2.i0.b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void m(k0<y1.c> k0Var, long j8, long j9) {
            DashMediaSource.this.W(k0Var, j8, j9);
        }

        @Override // o2.i0.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public i0.c t(k0<y1.c> k0Var, long j8, long j9, IOException iOException, int i8) {
            return DashMediaSource.this.X(k0Var, j8, j9, iOException, i8);
        }
    }

    final class f implements j0 {
        f() {
        }

        private void a() throws IOException {
            if (DashMediaSource.this.I != null) {
                throw DashMediaSource.this.I;
            }
        }

        @Override // o2.j0
        public void b() throws IOException {
            DashMediaSource.this.G.b();
            a();
        }
    }

    private final class g implements i0.b<k0<Long>> {
        private g() {
        }

        /* synthetic */ g(DashMediaSource dashMediaSource, a aVar) {
            this();
        }

        @Override // o2.i0.b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void r(k0<Long> k0Var, long j8, long j9, boolean z8) {
            DashMediaSource.this.V(k0Var, j8, j9);
        }

        @Override // o2.i0.b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void m(k0<Long> k0Var, long j8, long j9) {
            DashMediaSource.this.Y(k0Var, j8, j9);
        }

        @Override // o2.i0.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public i0.c t(k0<Long> k0Var, long j8, long j9, IOException iOException, int i8) {
            return DashMediaSource.this.Z(k0Var, j8, j9, iOException);
        }
    }

    private static final class h implements k0.a<Long> {
        private h() {
        }

        /* synthetic */ h(a aVar) {
            this();
        }

        @Override // o2.k0.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Long a(Uri uri, InputStream inputStream) throws IOException {
            return Long.valueOf(m0.I0(new BufferedReader(new InputStreamReader(inputStream)).readLine()));
        }
    }

    static {
        o1.a("goog.exo.dash");
    }

    private DashMediaSource(z1 z1Var, y1.c cVar, l.a aVar, k0.a<? extends y1.c> aVar2, a.InterfaceC0073a interfaceC0073a, i iVar, com.google.android.exoplayer2.drm.l lVar, h0 h0Var, long j8) {
        this.f4676n = z1Var;
        this.K = z1Var.f17746j;
        this.L = ((z1.h) p2.a.e(z1Var.f17744h)).f17808a;
        this.M = z1Var.f17744h.f17808a;
        this.N = cVar;
        this.f4678p = aVar;
        this.f4686x = aVar2;
        this.f4679q = interfaceC0073a;
        this.f4681s = lVar;
        this.f4682t = h0Var;
        this.f4684v = j8;
        this.f4680r = iVar;
        this.f4683u = new x1.b();
        boolean z8 = cVar != null;
        this.f4677o = z8;
        a aVar3 = null;
        this.f4685w = w(null);
        this.f4688z = new Object();
        this.A = new SparseArray<>();
        this.D = new c(this, aVar3);
        this.T = -9223372036854775807L;
        this.R = -9223372036854775807L;
        if (!z8) {
            this.f4687y = new e(this, aVar3);
            this.E = new f();
            this.B = new Runnable() { // from class: x1.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18690g.i0();
                }
            };
            this.C = new Runnable() { // from class: x1.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18691g.R();
                }
            };
            return;
        }
        p2.a.f(true ^ cVar.f19030d);
        this.f4687y = null;
        this.B = null;
        this.C = null;
        this.E = new j0.a();
    }

    /* synthetic */ DashMediaSource(z1 z1Var, y1.c cVar, l.a aVar, k0.a aVar2, a.InterfaceC0073a interfaceC0073a, i iVar, com.google.android.exoplayer2.drm.l lVar, h0 h0Var, long j8, a aVar3) {
        this(z1Var, cVar, aVar, aVar2, interfaceC0073a, iVar, lVar, h0Var, j8);
    }

    private static long L(y1.g gVar, long j8, long j9) {
        long jB0 = m0.B0(gVar.f19063b);
        boolean zP = P(gVar);
        long jMin = Long.MAX_VALUE;
        for (int i8 = 0; i8 < gVar.f19064c.size(); i8++) {
            y1.a aVar = gVar.f19064c.get(i8);
            List<j> list = aVar.f19019c;
            if ((!zP || aVar.f19018b != 3) && !list.isEmpty()) {
                x1.f fVarL = list.get(0).l();
                if (fVarL == null) {
                    return jB0 + j8;
                }
                long j10 = fVarL.j(j8, j9);
                if (j10 == 0) {
                    return jB0;
                }
                long jC = (fVarL.c(j8, j9) + j10) - 1;
                jMin = Math.min(jMin, fVarL.a(jC, j8) + fVarL.b(jC) + jB0);
            }
        }
        return jMin;
    }

    private static long M(y1.g gVar, long j8, long j9) {
        long jB0 = m0.B0(gVar.f19063b);
        boolean zP = P(gVar);
        long jMax = jB0;
        for (int i8 = 0; i8 < gVar.f19064c.size(); i8++) {
            y1.a aVar = gVar.f19064c.get(i8);
            List<j> list = aVar.f19019c;
            if ((!zP || aVar.f19018b != 3) && !list.isEmpty()) {
                x1.f fVarL = list.get(0).l();
                if (fVarL == null || fVarL.j(j8, j9) == 0) {
                    return jB0;
                }
                jMax = Math.max(jMax, fVarL.b(fVarL.c(j8, j9)) + jB0);
            }
        }
        return jMax;
    }

    private static long N(y1.c cVar, long j8) {
        x1.f fVarL;
        int iE = cVar.e() - 1;
        y1.g gVarD = cVar.d(iE);
        long jB0 = m0.B0(gVarD.f19063b);
        long jG = cVar.g(iE);
        long jB02 = m0.B0(j8);
        long jB03 = m0.B0(cVar.f19027a);
        long jB04 = m0.B0(5000L);
        for (int i8 = 0; i8 < gVarD.f19064c.size(); i8++) {
            List<j> list = gVarD.f19064c.get(i8).f19019c;
            if (!list.isEmpty() && (fVarL = list.get(0).l()) != null) {
                long jD = ((jB03 + jB0) + fVarL.d(jG, jB02)) - jB02;
                if (jD < jB04 - 100000 || (jD > jB04 && jD < jB04 + 100000)) {
                    jB04 = jD;
                }
            }
        }
        return t2.b.a(jB04, 1000L, RoundingMode.CEILING);
    }

    private long O() {
        return Math.min((this.S - 1) * 1000, 5000);
    }

    private static boolean P(y1.g gVar) {
        for (int i8 = 0; i8 < gVar.f19064c.size(); i8++) {
            int i9 = gVar.f19064c.get(i8).f19018b;
            if (i9 == 1 || i9 == 2) {
                return true;
            }
        }
        return false;
    }

    private static boolean Q(y1.g gVar) {
        for (int i8 = 0; i8 < gVar.f19064c.size(); i8++) {
            x1.f fVarL = gVar.f19064c.get(i8).f19019c.get(0).l();
            if (fVarL == null || fVarL.g()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R() {
        c0(false);
    }

    private void S() {
        d0.j(this.G, new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0(IOException iOException) {
        r.d("DashMediaSource", "Failed to resolve time offset.", iOException);
        c0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b0(long j8) {
        this.R = j8;
        c0(true);
    }

    private void c0(boolean z8) {
        long j8;
        y1.g gVar;
        long j9;
        for (int i8 = 0; i8 < this.A.size(); i8++) {
            int iKeyAt = this.A.keyAt(i8);
            if (iKeyAt >= this.U) {
                this.A.valueAt(i8).M(this.N, iKeyAt - this.U);
            }
        }
        y1.g gVarD = this.N.d(0);
        int iE = this.N.e() - 1;
        y1.g gVarD2 = this.N.d(iE);
        long jG = this.N.g(iE);
        long jB0 = m0.B0(m0.a0(this.R));
        long jM = M(gVarD, this.N.g(0), jB0);
        long jL = L(gVarD2, jG, jB0);
        boolean z9 = this.N.f19030d && !Q(gVarD2);
        if (z9) {
            long j10 = this.N.f19032f;
            if (j10 != -9223372036854775807L) {
                jM = Math.max(jM, jL - m0.B0(j10));
            }
        }
        long j11 = jL - jM;
        y1.c cVar = this.N;
        if (cVar.f19030d) {
            p2.a.f(cVar.f19027a != -9223372036854775807L);
            long jB02 = (jB0 - m0.B0(this.N.f19027a)) - jM;
            j0(jB02, j11);
            long jY0 = this.N.f19027a + m0.Y0(jM);
            long jB03 = jB02 - m0.B0(this.K.f17798g);
            long jMin = Math.min(5000000L, j11 / 2);
            if (jB03 < jMin) {
                j9 = jMin;
                j8 = jY0;
            } else {
                j8 = jY0;
                j9 = jB03;
            }
            gVar = gVarD;
        } else {
            j8 = -9223372036854775807L;
            gVar = gVarD;
            j9 = 0;
        }
        long jB04 = jM - m0.B0(gVar.f19063b);
        y1.c cVar2 = this.N;
        D(new b(cVar2.f19027a, j8, this.R, this.U, jB04, j11, j9, cVar2, this.f4676n, cVar2.f19030d ? this.K : null));
        if (this.f4677o) {
            return;
        }
        this.J.removeCallbacks(this.C);
        if (z9) {
            this.J.postDelayed(this.C, N(this.N, m0.a0(this.R)));
        }
        if (this.O) {
            i0();
            return;
        }
        if (z8) {
            y1.c cVar3 = this.N;
            if (cVar3.f19030d) {
                long j12 = cVar3.f19031e;
                if (j12 != -9223372036854775807L) {
                    if (j12 == 0) {
                        j12 = 5000;
                    }
                    g0(Math.max(0L, (this.P + j12) - SystemClock.elapsedRealtime()));
                }
            }
        }
    }

    private void d0(y1.o oVar) {
        k0.a<Long> dVar;
        String str = oVar.f19117a;
        if (m0.c(str, "urn:mpeg:dash:utc:direct:2014") || m0.c(str, "urn:mpeg:dash:utc:direct:2012")) {
            e0(oVar);
            return;
        }
        if (m0.c(str, "urn:mpeg:dash:utc:http-iso:2014") || m0.c(str, "urn:mpeg:dash:utc:http-iso:2012")) {
            dVar = new d();
        } else {
            if (!m0.c(str, "urn:mpeg:dash:utc:http-xsdate:2014") && !m0.c(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
                if (m0.c(str, "urn:mpeg:dash:utc:ntp:2014") || m0.c(str, "urn:mpeg:dash:utc:ntp:2012")) {
                    S();
                    return;
                } else {
                    a0(new IOException("Unsupported UTC timing scheme"));
                    return;
                }
            }
            dVar = new h(null);
        }
        f0(oVar, dVar);
    }

    private void e0(y1.o oVar) {
        try {
            b0(m0.I0(oVar.f19118b) - this.Q);
        } catch (m2 e8) {
            a0(e8);
        }
    }

    private void f0(y1.o oVar, k0.a<Long> aVar) {
        h0(new k0(this.F, Uri.parse(oVar.f19118b), 5, aVar), new g(this, null), 1);
    }

    private void g0(long j8) {
        this.J.postDelayed(this.B, j8);
    }

    private <T> void h0(k0<T> k0Var, i0.b<k0<T>> bVar, int i8) {
        this.f4685w.z(new q(k0Var.f15212a, k0Var.f15213b, this.G.n(k0Var, bVar, i8)), k0Var.f15214c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i0() {
        Uri uri;
        this.J.removeCallbacks(this.B);
        if (this.G.i()) {
            return;
        }
        if (this.G.j()) {
            this.O = true;
            return;
        }
        synchronized (this.f4688z) {
            uri = this.L;
        }
        this.O = false;
        h0(new k0(this.F, uri, 4, this.f4686x), this.f4687y, this.f4682t.c(4));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0052 A[PHI: r1
  0x0052: PHI (r1v37 long) = (r1v12 long), (r1v15 long) binds: [B:20:0x0050, B:25:0x0061] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0015 A[PHI: r1
  0x0015: PHI (r1v41 long) = (r1v2 long), (r1v5 long) binds: [B:3:0x0013, B:8:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void j0(long r18, long r20) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.dash.DashMediaSource.j0(long, long):void");
    }

    @Override // u1.a
    protected void C(q0 q0Var) {
        this.H = q0Var;
        this.f4681s.D();
        this.f4681s.e(Looper.myLooper(), A());
        if (this.f4677o) {
            c0(false);
            return;
        }
        this.F = this.f4678p.a();
        this.G = new i0("DashMediaSource");
        this.J = m0.w();
        i0();
    }

    @Override // u1.a
    protected void E() {
        this.O = false;
        this.F = null;
        i0 i0Var = this.G;
        if (i0Var != null) {
            i0Var.l();
            this.G = null;
        }
        this.P = 0L;
        this.Q = 0L;
        this.N = this.f4677o ? this.N : null;
        this.L = this.M;
        this.I = null;
        Handler handler = this.J;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.J = null;
        }
        this.R = -9223372036854775807L;
        this.S = 0;
        this.T = -9223372036854775807L;
        this.U = 0;
        this.A.clear();
        this.f4683u.i();
        this.f4681s.a();
    }

    void T(long j8) {
        long j9 = this.T;
        if (j9 == -9223372036854775807L || j9 < j8) {
            this.T = j8;
        }
    }

    void U() {
        this.J.removeCallbacks(this.C);
        i0();
    }

    void V(k0<?> k0Var, long j8, long j9) {
        q qVar = new q(k0Var.f15212a, k0Var.f15213b, k0Var.f(), k0Var.d(), j8, j9, k0Var.b());
        this.f4682t.b(k0Var.f15212a);
        this.f4685w.q(qVar, k0Var.f15214c);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void W(o2.k0<y1.c> r19, long r20, long r22) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.dash.DashMediaSource.W(o2.k0, long, long):void");
    }

    i0.c X(k0<y1.c> k0Var, long j8, long j9, IOException iOException, int i8) {
        q qVar = new q(k0Var.f15212a, k0Var.f15213b, k0Var.f(), k0Var.d(), j8, j9, k0Var.b());
        long jA = this.f4682t.a(new h0.c(qVar, new t(k0Var.f15214c), iOException, i8));
        i0.c cVarH = jA == -9223372036854775807L ? i0.f15191g : i0.h(false, jA);
        boolean z8 = !cVarH.c();
        this.f4685w.x(qVar, k0Var.f15214c, iOException, z8);
        if (z8) {
            this.f4682t.b(k0Var.f15212a);
        }
        return cVarH;
    }

    void Y(k0<Long> k0Var, long j8, long j9) {
        q qVar = new q(k0Var.f15212a, k0Var.f15213b, k0Var.f(), k0Var.d(), j8, j9, k0Var.b());
        this.f4682t.b(k0Var.f15212a);
        this.f4685w.t(qVar, k0Var.f15214c);
        b0(k0Var.e().longValue() - j8);
    }

    i0.c Z(k0<Long> k0Var, long j8, long j9, IOException iOException) {
        this.f4685w.x(new q(k0Var.f15212a, k0Var.f15213b, k0Var.f(), k0Var.d(), j8, j9, k0Var.b()), k0Var.f15214c, iOException, true);
        this.f4682t.b(k0Var.f15212a);
        a0(iOException);
        return i0.f15190f;
    }

    @Override // u1.x
    public z1 g() {
        return this.f4676n;
    }

    @Override // u1.x
    public void j(u uVar) {
        com.google.android.exoplayer2.source.dash.b bVar = (com.google.android.exoplayer2.source.dash.b) uVar;
        bVar.I();
        this.A.remove(bVar.f4712g);
    }

    @Override // u1.x
    public void l() throws IOException {
        this.E.b();
    }

    @Override // u1.x
    public u p(x.b bVar, o2.b bVar2, long j8) {
        int iIntValue = ((Integer) bVar.f17013a).intValue() - this.U;
        e0.a aVarX = x(bVar, this.N.d(iIntValue).f19063b);
        com.google.android.exoplayer2.source.dash.b bVar3 = new com.google.android.exoplayer2.source.dash.b(iIntValue + this.U, this.N, this.f4683u, iIntValue, this.f4679q, this.H, this.f4681s, u(bVar), this.f4682t, aVarX, this.R, this.E, bVar2, this.f4680r, this.D, A());
        this.A.put(bVar3.f4712g, bVar3);
        return bVar3;
    }
}
