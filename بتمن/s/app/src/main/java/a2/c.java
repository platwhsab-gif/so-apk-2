package a2;

import a2.g;
import a2.h;
import a2.j;
import a2.l;
import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import com.google.common.collect.t;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import o2.d0;
import o2.h0;
import o2.i0;
import o2.k0;
import p2.m0;
import u1.e0;
import u1.q;
import v0.m2;

/* loaded from: classes.dex */
public final class c implements l, i0.b<k0<i>> {

    /* renamed from: v, reason: collision with root package name */
    public static final l.a f213v = new l.a() { // from class: a2.b
        @Override // a2.l.a
        public final l a(z1.g gVar, h0 h0Var, k kVar) {
            return new c(gVar, h0Var, kVar);
        }
    };

    /* renamed from: g, reason: collision with root package name */
    private final z1.g f214g;

    /* renamed from: h, reason: collision with root package name */
    private final k f215h;

    /* renamed from: i, reason: collision with root package name */
    private final h0 f216i;

    /* renamed from: j, reason: collision with root package name */
    private final HashMap<Uri, C0005c> f217j;

    /* renamed from: k, reason: collision with root package name */
    private final CopyOnWriteArrayList<l.b> f218k;

    /* renamed from: l, reason: collision with root package name */
    private final double f219l;

    /* renamed from: m, reason: collision with root package name */
    private e0.a f220m;

    /* renamed from: n, reason: collision with root package name */
    private i0 f221n;

    /* renamed from: o, reason: collision with root package name */
    private Handler f222o;

    /* renamed from: p, reason: collision with root package name */
    private l.e f223p;

    /* renamed from: q, reason: collision with root package name */
    private h f224q;

    /* renamed from: r, reason: collision with root package name */
    private Uri f225r;

    /* renamed from: s, reason: collision with root package name */
    private g f226s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f227t;

    /* renamed from: u, reason: collision with root package name */
    private long f228u;

    private class b implements l.b {
        private b() {
        }

        @Override // a2.l.b
        public void d() {
            c.this.f218k.remove(this);
        }

        @Override // a2.l.b
        public boolean m(Uri uri, h0.c cVar, boolean z8) {
            C0005c c0005c;
            if (c.this.f226s == null) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                List<h.b> list = ((h) m0.j(c.this.f224q)).f289e;
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    C0005c c0005c2 = (C0005c) c.this.f217j.get(list.get(i9).f302a);
                    if (c0005c2 != null && jElapsedRealtime < c0005c2.f237n) {
                        i8++;
                    }
                }
                h0.b bVarD = c.this.f216i.d(new h0.a(1, 0, c.this.f224q.f289e.size(), i8), cVar);
                if (bVarD != null && bVarD.f15182a == 2 && (c0005c = (C0005c) c.this.f217j.get(uri)) != null) {
                    c0005c.h(bVarD.f15183b);
                }
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a2.c$c, reason: collision with other inner class name */
    final class C0005c implements i0.b<k0<i>> {

        /* renamed from: g, reason: collision with root package name */
        private final Uri f230g;

        /* renamed from: h, reason: collision with root package name */
        private final i0 f231h = new i0("DefaultHlsPlaylistTracker:MediaPlaylist");

        /* renamed from: i, reason: collision with root package name */
        private final o2.l f232i;

        /* renamed from: j, reason: collision with root package name */
        private g f233j;

        /* renamed from: k, reason: collision with root package name */
        private long f234k;

        /* renamed from: l, reason: collision with root package name */
        private long f235l;

        /* renamed from: m, reason: collision with root package name */
        private long f236m;

        /* renamed from: n, reason: collision with root package name */
        private long f237n;

        /* renamed from: o, reason: collision with root package name */
        private boolean f238o;

        /* renamed from: p, reason: collision with root package name */
        private IOException f239p;

        public C0005c(Uri uri) {
            this.f230g = uri;
            this.f232i = c.this.f214g.a(4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean h(long j8) {
            this.f237n = SystemClock.elapsedRealtime() + j8;
            return this.f230g.equals(c.this.f225r) && !c.this.L();
        }

        private Uri i() {
            g gVar = this.f233j;
            if (gVar != null) {
                g.f fVar = gVar.f263v;
                if (fVar.f282a != -9223372036854775807L || fVar.f286e) {
                    Uri.Builder builderBuildUpon = this.f230g.buildUpon();
                    g gVar2 = this.f233j;
                    if (gVar2.f263v.f286e) {
                        builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(gVar2.f252k + gVar2.f259r.size()));
                        g gVar3 = this.f233j;
                        if (gVar3.f255n != -9223372036854775807L) {
                            List<g.b> list = gVar3.f260s;
                            int size = list.size();
                            if (!list.isEmpty() && ((g.b) t.c(list)).f265s) {
                                size--;
                            }
                            builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                        }
                    }
                    g.f fVar2 = this.f233j.f263v;
                    if (fVar2.f282a != -9223372036854775807L) {
                        builderBuildUpon.appendQueryParameter("_HLS_skip", fVar2.f283b ? "v2" : "YES");
                    }
                    return builderBuildUpon.build();
                }
            }
            return this.f230g;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void l(Uri uri) {
            this.f238o = false;
            o(uri);
        }

        private void o(Uri uri) {
            k0 k0Var = new k0(this.f232i, uri, 4, c.this.f215h.a(c.this.f224q, this.f233j));
            c.this.f220m.z(new q(k0Var.f15212a, k0Var.f15213b, this.f231h.n(k0Var, this, c.this.f216i.c(k0Var.f15214c))), k0Var.f15214c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void p(final Uri uri) {
            this.f237n = 0L;
            if (this.f238o || this.f231h.j() || this.f231h.i()) {
                return;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime >= this.f236m) {
                o(uri);
            } else {
                this.f238o = true;
                c.this.f222o.postDelayed(new Runnable() { // from class: a2.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f241g.l(uri);
                    }
                }, this.f236m - jElapsedRealtime);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void w(g gVar, q qVar) {
            IOException dVar;
            boolean z8;
            g gVar2 = this.f233j;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.f234k = jElapsedRealtime;
            g gVarG = c.this.G(gVar2, gVar);
            this.f233j = gVarG;
            if (gVarG != gVar2) {
                this.f239p = null;
                this.f235l = jElapsedRealtime;
                c.this.R(this.f230g, gVarG);
            } else if (!gVarG.f256o) {
                long size = gVar.f252k + gVar.f259r.size();
                g gVar3 = this.f233j;
                if (size < gVar3.f252k) {
                    dVar = new l.c(this.f230g);
                    z8 = true;
                } else {
                    double d8 = jElapsedRealtime - this.f235l;
                    double dY0 = m0.Y0(gVar3.f254m);
                    double d9 = c.this.f219l;
                    Double.isNaN(dY0);
                    dVar = d8 > dY0 * d9 ? new l.d(this.f230g) : null;
                    z8 = false;
                }
                if (dVar != null) {
                    this.f239p = dVar;
                    c.this.N(this.f230g, new h0.c(qVar, new u1.t(4), dVar, 1), z8);
                }
            }
            long j8 = 0;
            g gVar4 = this.f233j;
            if (!gVar4.f263v.f286e) {
                j8 = gVar4.f254m;
                if (gVar4 == gVar2) {
                    j8 /= 2;
                }
            }
            this.f236m = jElapsedRealtime + m0.Y0(j8);
            if (!(this.f233j.f255n != -9223372036854775807L || this.f230g.equals(c.this.f225r)) || this.f233j.f256o) {
                return;
            }
            p(i());
        }

        public g j() {
            return this.f233j;
        }

        public boolean k() {
            int i8;
            if (this.f233j == null) {
                return false;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long jMax = Math.max(30000L, m0.Y0(this.f233j.f262u));
            g gVar = this.f233j;
            return gVar.f256o || (i8 = gVar.f245d) == 2 || i8 == 1 || this.f234k + jMax > jElapsedRealtime;
        }

        public void n() {
            p(this.f230g);
        }

        public void q() throws IOException {
            this.f231h.b();
            IOException iOException = this.f239p;
            if (iOException != null) {
                throw iOException;
            }
        }

        @Override // o2.i0.b
        /* renamed from: s, reason: merged with bridge method [inline-methods] */
        public void r(k0<i> k0Var, long j8, long j9, boolean z8) {
            q qVar = new q(k0Var.f15212a, k0Var.f15213b, k0Var.f(), k0Var.d(), j8, j9, k0Var.b());
            c.this.f216i.b(k0Var.f15212a);
            c.this.f220m.q(qVar, 4);
        }

        @Override // o2.i0.b
        /* renamed from: u, reason: merged with bridge method [inline-methods] */
        public void m(k0<i> k0Var, long j8, long j9) {
            i iVarE = k0Var.e();
            q qVar = new q(k0Var.f15212a, k0Var.f15213b, k0Var.f(), k0Var.d(), j8, j9, k0Var.b());
            if (iVarE instanceof g) {
                w((g) iVarE, qVar);
                c.this.f220m.t(qVar, 4);
            } else {
                this.f239p = m2.c("Loaded playlist has unexpected type.", null);
                c.this.f220m.x(qVar, 4, this.f239p, true);
            }
            c.this.f216i.b(k0Var.f15212a);
        }

        @Override // o2.i0.b
        /* renamed from: v, reason: merged with bridge method [inline-methods] */
        public i0.c t(k0<i> k0Var, long j8, long j9, IOException iOException, int i8) {
            i0.c cVarH;
            q qVar = new q(k0Var.f15212a, k0Var.f15213b, k0Var.f(), k0Var.d(), j8, j9, k0Var.b());
            boolean z8 = iOException instanceof j.a;
            if ((k0Var.f().getQueryParameter("_HLS_msn") != null) || z8) {
                int i9 = iOException instanceof d0 ? ((d0) iOException).f15152j : Integer.MAX_VALUE;
                if (z8 || i9 == 400 || i9 == 503) {
                    this.f236m = SystemClock.elapsedRealtime();
                    n();
                    ((e0.a) m0.j(c.this.f220m)).x(qVar, k0Var.f15214c, iOException, true);
                    return i0.f15190f;
                }
            }
            h0.c cVar = new h0.c(qVar, new u1.t(k0Var.f15214c), iOException, i8);
            if (c.this.N(this.f230g, cVar, false)) {
                long jA = c.this.f216i.a(cVar);
                cVarH = jA != -9223372036854775807L ? i0.h(false, jA) : i0.f15191g;
            } else {
                cVarH = i0.f15190f;
            }
            boolean zC = true ^ cVarH.c();
            c.this.f220m.x(qVar, k0Var.f15214c, iOException, zC);
            if (zC) {
                c.this.f216i.b(k0Var.f15212a);
            }
            return cVarH;
        }

        public void x() {
            this.f231h.l();
        }
    }

    public c(z1.g gVar, h0 h0Var, k kVar) {
        this(gVar, h0Var, kVar, 3.5d);
    }

    public c(z1.g gVar, h0 h0Var, k kVar, double d8) {
        this.f214g = gVar;
        this.f215h = kVar;
        this.f216i = h0Var;
        this.f219l = d8;
        this.f218k = new CopyOnWriteArrayList<>();
        this.f217j = new HashMap<>();
        this.f228u = -9223372036854775807L;
    }

    private void E(List<Uri> list) {
        int size = list.size();
        for (int i8 = 0; i8 < size; i8++) {
            Uri uri = list.get(i8);
            this.f217j.put(uri, new C0005c(uri));
        }
    }

    private static g.d F(g gVar, g gVar2) {
        int i8 = (int) (gVar2.f252k - gVar.f252k);
        List<g.d> list = gVar.f259r;
        if (i8 < list.size()) {
            return list.get(i8);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public g G(g gVar, g gVar2) {
        return !gVar2.f(gVar) ? gVar2.f256o ? gVar.d() : gVar : gVar2.c(I(gVar, gVar2), H(gVar, gVar2));
    }

    private int H(g gVar, g gVar2) {
        g.d dVarF;
        if (gVar2.f250i) {
            return gVar2.f251j;
        }
        g gVar3 = this.f226s;
        int i8 = gVar3 != null ? gVar3.f251j : 0;
        return (gVar == null || (dVarF = F(gVar, gVar2)) == null) ? i8 : (gVar.f251j + dVarF.f274j) - gVar2.f259r.get(0).f274j;
    }

    private long I(g gVar, g gVar2) {
        if (gVar2.f257p) {
            return gVar2.f249h;
        }
        g gVar3 = this.f226s;
        long j8 = gVar3 != null ? gVar3.f249h : 0L;
        if (gVar == null) {
            return j8;
        }
        int size = gVar.f259r.size();
        g.d dVarF = F(gVar, gVar2);
        return dVarF != null ? gVar.f249h + dVarF.f275k : ((long) size) == gVar2.f252k - gVar.f252k ? gVar.e() : j8;
    }

    private Uri J(Uri uri) {
        g.c cVar;
        g gVar = this.f226s;
        if (gVar == null || !gVar.f263v.f286e || (cVar = gVar.f261t.get(uri)) == null) {
            return uri;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(cVar.f267b));
        int i8 = cVar.f268c;
        if (i8 != -1) {
            builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(i8));
        }
        return builderBuildUpon.build();
    }

    private boolean K(Uri uri) {
        List<h.b> list = this.f224q.f289e;
        for (int i8 = 0; i8 < list.size(); i8++) {
            if (uri.equals(list.get(i8).f302a)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean L() {
        List<h.b> list = this.f224q.f289e;
        int size = list.size();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        for (int i8 = 0; i8 < size; i8++) {
            C0005c c0005c = (C0005c) p2.a.e(this.f217j.get(list.get(i8).f302a));
            if (jElapsedRealtime > c0005c.f237n) {
                Uri uri = c0005c.f230g;
                this.f225r = uri;
                c0005c.p(J(uri));
                return true;
            }
        }
        return false;
    }

    private void M(Uri uri) {
        if (uri.equals(this.f225r) || !K(uri)) {
            return;
        }
        g gVar = this.f226s;
        if (gVar == null || !gVar.f256o) {
            this.f225r = uri;
            C0005c c0005c = this.f217j.get(uri);
            g gVar2 = c0005c.f233j;
            if (gVar2 == null || !gVar2.f256o) {
                c0005c.p(J(uri));
            } else {
                this.f226s = gVar2;
                this.f223p.q(gVar2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean N(Uri uri, h0.c cVar, boolean z8) {
        Iterator<l.b> it = this.f218k.iterator();
        boolean z9 = false;
        while (it.hasNext()) {
            z9 |= !it.next().m(uri, cVar, z8);
        }
        return z9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R(Uri uri, g gVar) {
        if (uri.equals(this.f225r)) {
            if (this.f226s == null) {
                this.f227t = !gVar.f256o;
                this.f228u = gVar.f249h;
            }
            this.f226s = gVar;
            this.f223p.q(gVar);
        }
        Iterator<l.b> it = this.f218k.iterator();
        while (it.hasNext()) {
            it.next().d();
        }
    }

    @Override // o2.i0.b
    /* renamed from: O, reason: merged with bridge method [inline-methods] */
    public void r(k0<i> k0Var, long j8, long j9, boolean z8) {
        q qVar = new q(k0Var.f15212a, k0Var.f15213b, k0Var.f(), k0Var.d(), j8, j9, k0Var.b());
        this.f216i.b(k0Var.f15212a);
        this.f220m.q(qVar, 4);
    }

    @Override // o2.i0.b
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public void m(k0<i> k0Var, long j8, long j9) {
        i iVarE = k0Var.e();
        boolean z8 = iVarE instanceof g;
        h hVarE = z8 ? h.e(iVarE.f308a) : (h) iVarE;
        this.f224q = hVarE;
        this.f225r = hVarE.f289e.get(0).f302a;
        this.f218k.add(new b());
        E(hVarE.f288d);
        q qVar = new q(k0Var.f15212a, k0Var.f15213b, k0Var.f(), k0Var.d(), j8, j9, k0Var.b());
        C0005c c0005c = this.f217j.get(this.f225r);
        if (z8) {
            c0005c.w((g) iVarE, qVar);
        } else {
            c0005c.n();
        }
        this.f216i.b(k0Var.f15212a);
        this.f220m.t(qVar, 4);
    }

    @Override // o2.i0.b
    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public i0.c t(k0<i> k0Var, long j8, long j9, IOException iOException, int i8) {
        q qVar = new q(k0Var.f15212a, k0Var.f15213b, k0Var.f(), k0Var.d(), j8, j9, k0Var.b());
        long jA = this.f216i.a(new h0.c(qVar, new u1.t(k0Var.f15214c), iOException, i8));
        boolean z8 = jA == -9223372036854775807L;
        this.f220m.x(qVar, k0Var.f15214c, iOException, z8);
        if (z8) {
            this.f216i.b(k0Var.f15212a);
        }
        return z8 ? i0.f15191g : i0.h(false, jA);
    }

    @Override // a2.l
    public void a(Uri uri, e0.a aVar, l.e eVar) {
        this.f222o = m0.w();
        this.f220m = aVar;
        this.f223p = eVar;
        k0 k0Var = new k0(this.f214g.a(4), uri, 4, this.f215h.b());
        p2.a.f(this.f221n == null);
        i0 i0Var = new i0("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        this.f221n = i0Var;
        aVar.z(new q(k0Var.f15212a, k0Var.f15213b, i0Var.n(k0Var, this, this.f216i.c(k0Var.f15214c))), k0Var.f15214c);
    }

    @Override // a2.l
    public boolean b(Uri uri) {
        return this.f217j.get(uri).k();
    }

    @Override // a2.l
    public void c(Uri uri) throws IOException {
        this.f217j.get(uri).q();
    }

    @Override // a2.l
    public void d(l.b bVar) {
        this.f218k.remove(bVar);
    }

    @Override // a2.l
    public long e() {
        return this.f228u;
    }

    @Override // a2.l
    public void f(l.b bVar) {
        p2.a.e(bVar);
        this.f218k.add(bVar);
    }

    @Override // a2.l
    public boolean g() {
        return this.f227t;
    }

    @Override // a2.l
    public h h() {
        return this.f224q;
    }

    @Override // a2.l
    public boolean i(Uri uri, long j8) {
        if (this.f217j.get(uri) != null) {
            return !r2.h(j8);
        }
        return false;
    }

    @Override // a2.l
    public void j() throws IOException {
        i0 i0Var = this.f221n;
        if (i0Var != null) {
            i0Var.b();
        }
        Uri uri = this.f225r;
        if (uri != null) {
            c(uri);
        }
    }

    @Override // a2.l
    public void k(Uri uri) {
        this.f217j.get(uri).n();
    }

    @Override // a2.l
    public g l(Uri uri, boolean z8) {
        g gVarJ = this.f217j.get(uri).j();
        if (gVarJ != null && z8) {
            M(uri);
        }
        return gVarJ;
    }

    @Override // a2.l
    public void stop() {
        this.f225r = null;
        this.f226s = null;
        this.f224q = null;
        this.f228u = -9223372036854775807L;
        this.f221n.l();
        this.f221n = null;
        Iterator<C0005c> it = this.f217j.values().iterator();
        while (it.hasNext()) {
            it.next().x();
        }
        this.f222o.removeCallbacksAndMessages(null);
        this.f222o = null;
        this.f217j.clear();
    }
}
