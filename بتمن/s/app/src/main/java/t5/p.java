package t5;

import android.content.Context;
import android.net.Uri;
import android.view.Surface;
import com.google.android.exoplayer2.metadata.Metadata;
import i5.d;
import io.flutter.view.d;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import o2.t;
import o2.v;
import q2.y;
import v0.e2;
import v0.q2;
import v0.r1;
import v0.r3;
import v0.t;
import v0.t2;
import v0.u2;
import v0.w2;
import v0.w3;
import v0.z1;
import x0.e;

/* loaded from: classes.dex */
final class p {

    /* renamed from: a, reason: collision with root package name */
    private v0.t f16638a;

    /* renamed from: b, reason: collision with root package name */
    private Surface f16639b;

    /* renamed from: c, reason: collision with root package name */
    private final d.c f16640c;

    /* renamed from: d, reason: collision with root package name */
    private o f16641d;

    /* renamed from: e, reason: collision with root package name */
    private final i5.d f16642e;

    /* renamed from: f, reason: collision with root package name */
    boolean f16643f = false;

    /* renamed from: g, reason: collision with root package name */
    private final q f16644g;

    class a implements d.InterfaceC0132d {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ o f16645g;

        a(o oVar) {
            this.f16645g = oVar;
        }

        @Override // i5.d.InterfaceC0132d
        public void a(Object obj, d.b bVar) {
            this.f16645g.f(bVar);
        }

        @Override // i5.d.InterfaceC0132d
        public void b(Object obj) {
            this.f16645g.f(null);
        }
    }

    class b implements u2.d {

        /* renamed from: g, reason: collision with root package name */
        private boolean f16647g = false;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ o f16648h;

        b(o oVar) {
            this.f16648h = oVar;
        }

        @Override // v0.u2.d
        public /* synthetic */ void A(boolean z8) {
            w2.j(this, z8);
        }

        @Override // v0.u2.d
        public /* synthetic */ void A0(int i8) {
            w2.v(this, i8);
        }

        @Override // v0.u2.d
        public /* synthetic */ void B(int i8) {
            w2.s(this, i8);
        }

        @Override // v0.u2.d
        public /* synthetic */ void D(boolean z8) {
            w2.h(this, z8);
        }

        @Override // v0.u2.d
        public /* synthetic */ void E() {
            w2.w(this);
        }

        public void F(boolean z8) {
            if (this.f16647g != z8) {
                this.f16647g = z8;
                HashMap map = new HashMap();
                map.put("event", this.f16647g ? "bufferingStart" : "bufferingEnd");
                this.f16648h.a(map);
            }
        }

        @Override // v0.u2.d
        public /* synthetic */ void H(float f8) {
            w2.D(this, f8);
        }

        @Override // v0.u2.d
        public void I(int i8) {
            if (i8 == 2) {
                F(true);
                p.this.h();
            } else if (i8 == 3) {
                p pVar = p.this;
                if (!pVar.f16643f) {
                    pVar.f16643f = true;
                    pVar.i();
                }
            } else if (i8 == 4) {
                HashMap map = new HashMap();
                map.put("event", "completed");
                this.f16648h.a(map);
            }
            if (i8 != 2) {
                F(false);
            }
        }

        @Override // v0.u2.d
        public /* synthetic */ void J(x0.e eVar) {
            w2.a(this, eVar);
        }

        @Override // v0.u2.d
        public /* synthetic */ void M(boolean z8) {
            w2.x(this, z8);
        }

        @Override // v0.u2.d
        public /* synthetic */ void N(w3 w3Var) {
            w2.B(this, w3Var);
        }

        @Override // v0.u2.d
        public /* synthetic */ void P(int i8, boolean z8) {
            w2.f(this, i8, z8);
        }

        @Override // v0.u2.d
        public /* synthetic */ void Q(boolean z8, int i8) {
            w2.r(this, z8, i8);
        }

        @Override // v0.u2.d
        public /* synthetic */ void T(v0.p pVar) {
            w2.e(this, pVar);
        }

        @Override // v0.u2.d
        public void X(q2 q2Var) {
            F(false);
            o oVar = this.f16648h;
            if (oVar != null) {
                oVar.b("VideoError", "Video player had error " + q2Var, null);
            }
        }

        @Override // v0.u2.d
        public /* synthetic */ void Y(u2 u2Var, u2.c cVar) {
            w2.g(this, u2Var, cVar);
        }

        @Override // v0.u2.d
        public /* synthetic */ void Z() {
            w2.u(this);
        }

        @Override // v0.u2.d
        public /* synthetic */ void b(boolean z8) {
            w2.y(this, z8);
        }

        @Override // v0.u2.d
        public /* synthetic */ void b0(r3 r3Var, int i8) {
            w2.A(this, r3Var, i8);
        }

        @Override // v0.u2.d
        public /* synthetic */ void c0(boolean z8, int i8) {
            w2.n(this, z8, i8);
        }

        @Override // v0.u2.d
        public /* synthetic */ void d0(u2.e eVar, u2.e eVar2, int i8) {
            w2.t(this, eVar, eVar2, i8);
        }

        @Override // v0.u2.d
        public /* synthetic */ void e0(int i8, int i9) {
            w2.z(this, i8, i9);
        }

        @Override // v0.u2.d
        public /* synthetic */ void f0(q2 q2Var) {
            w2.q(this, q2Var);
        }

        @Override // v0.u2.d
        public /* synthetic */ void h(y yVar) {
            w2.C(this, yVar);
        }

        @Override // v0.u2.d, n1.e
        public /* synthetic */ void k(Metadata metadata) {
            w2.m(this, metadata);
        }

        @Override // v0.u2.d
        public /* synthetic */ void l0(e2 e2Var) {
            w2.l(this, e2Var);
        }

        @Override // v0.u2.d
        public /* synthetic */ void m(d2.e eVar) {
            w2.c(this, eVar);
        }

        @Override // v0.u2.d
        public /* synthetic */ void m0(z1 z1Var, int i8) {
            w2.k(this, z1Var, i8);
        }

        @Override // v0.u2.d
        public /* synthetic */ void n0(u2.b bVar) {
            w2.b(this, bVar);
        }

        @Override // v0.u2.d
        public /* synthetic */ void o(t2 t2Var) {
            w2.o(this, t2Var);
        }

        @Override // v0.u2.d
        public /* synthetic */ void o0(boolean z8) {
            w2.i(this, z8);
        }

        @Override // v0.u2.d
        public /* synthetic */ void q(List list) {
            w2.d(this, list);
        }

        @Override // v0.u2.d
        public /* synthetic */ void z(int i8) {
            w2.p(this, i8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    p(Context context, i5.d dVar, d.c cVar, String str, String str2, Map<String, String> map, q qVar) {
        t.a aVar;
        this.f16642e = dVar;
        this.f16640c = cVar;
        this.f16644g = qVar;
        v0.t tVarF = new t.b(context).f();
        Uri uri = Uri.parse(str);
        if (d(uri)) {
            v.b bVarC = new v.b().e("ExoPlayer").c(true);
            aVar = bVarC;
            if (map != null) {
                aVar = bVarC;
                if (!map.isEmpty()) {
                    bVarC.d(map);
                    aVar = bVarC;
                }
            }
        } else {
            aVar = new t.a(context);
        }
        tVarF.c(a(uri, aVar, str2, context));
        tVarF.D();
        m(tVarF, new o());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private u1.x a(android.net.Uri r7, o2.l.a r8, java.lang.String r9, android.content.Context r10) {
        /*
            r6 = this;
            r0 = 4
            r1 = 0
            r2 = -1
            r3 = 2
            r4 = 1
            if (r9 != 0) goto Lc
            int r1 = p2.m0.n0(r7)
            goto L4a
        Lc:
            int r5 = r9.hashCode()
            switch(r5) {
                case 3680: goto L36;
                case 103407: goto L2b;
                case 3075986: goto L20;
                case 106069776: goto L15;
                default: goto L13;
            }
        L13:
            r9 = -1
            goto L40
        L15:
            java.lang.String r5 = "other"
            boolean r9 = r9.equals(r5)
            if (r9 != 0) goto L1e
            goto L13
        L1e:
            r9 = 3
            goto L40
        L20:
            java.lang.String r5 = "dash"
            boolean r9 = r9.equals(r5)
            if (r9 != 0) goto L29
            goto L13
        L29:
            r9 = 2
            goto L40
        L2b:
            java.lang.String r5 = "hls"
            boolean r9 = r9.equals(r5)
            if (r9 != 0) goto L34
            goto L13
        L34:
            r9 = 1
            goto L40
        L36:
            java.lang.String r5 = "ss"
            boolean r9 = r9.equals(r5)
            if (r9 != 0) goto L3f
            goto L13
        L3f:
            r9 = 0
        L40:
            switch(r9) {
                case 0: goto L49;
                case 1: goto L47;
                case 2: goto L4a;
                case 3: goto L45;
                default: goto L43;
            }
        L43:
            r1 = -1
            goto L4a
        L45:
            r1 = 4
            goto L4a
        L47:
            r1 = 2
            goto L4a
        L49:
            r1 = 1
        L4a:
            if (r1 == 0) goto L9d
            if (r1 == r4) goto L85
            if (r1 == r3) goto L77
            if (r1 != r0) goto L60
            u1.k0$b r9 = new u1.k0$b
            r9.<init>(r8)
            v0.z1 r7 = v0.z1.d(r7)
            u1.k0 r7 = r9.b(r7)
            return r7
        L60:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "Unsupported type: "
            r8.append(r9)
            r8.append(r1)
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        L77:
            com.google.android.exoplayer2.source.hls.HlsMediaSource$Factory r9 = new com.google.android.exoplayer2.source.hls.HlsMediaSource$Factory
            r9.<init>(r8)
            v0.z1 r7 = v0.z1.d(r7)
            com.google.android.exoplayer2.source.hls.HlsMediaSource r7 = r9.a(r7)
            return r7
        L85:
            com.google.android.exoplayer2.source.smoothstreaming.SsMediaSource$Factory r9 = new com.google.android.exoplayer2.source.smoothstreaming.SsMediaSource$Factory
            com.google.android.exoplayer2.source.smoothstreaming.a$a r0 = new com.google.android.exoplayer2.source.smoothstreaming.a$a
            r0.<init>(r8)
            o2.t$a r1 = new o2.t$a
            r1.<init>(r10, r8)
            r9.<init>(r0, r1)
            v0.z1 r7 = v0.z1.d(r7)
            com.google.android.exoplayer2.source.smoothstreaming.SsMediaSource r7 = r9.a(r7)
            return r7
        L9d:
            com.google.android.exoplayer2.source.dash.DashMediaSource$Factory r9 = new com.google.android.exoplayer2.source.dash.DashMediaSource$Factory
            com.google.android.exoplayer2.source.dash.c$a r0 = new com.google.android.exoplayer2.source.dash.c$a
            r0.<init>(r8)
            o2.t$a r1 = new o2.t$a
            r1.<init>(r10, r8)
            r9.<init>(r0, r1)
            v0.z1 r7 = v0.z1.d(r7)
            com.google.android.exoplayer2.source.dash.DashMediaSource r7 = r9.a(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: t5.p.a(android.net.Uri, o2.l$a, java.lang.String, android.content.Context):u1.x");
    }

    private static boolean d(Uri uri) {
        if (uri == null || uri.getScheme() == null) {
            return false;
        }
        String scheme = uri.getScheme();
        return scheme.equals("http") || scheme.equals("https");
    }

    private static void j(v0.t tVar, boolean z8) {
        tVar.d(new e.C0223e().c(3).a(), !z8);
    }

    private void m(v0.t tVar, o oVar) {
        this.f16638a = tVar;
        this.f16641d = oVar;
        this.f16642e.d(new a(oVar));
        Surface surface = new Surface(this.f16640c.c());
        this.f16639b = surface;
        tVar.f(surface);
        j(tVar, this.f16644g.f16650a);
        tVar.C(new b(oVar));
    }

    void b() {
        if (this.f16643f) {
            this.f16638a.stop();
        }
        this.f16640c.a();
        this.f16642e.d(null);
        Surface surface = this.f16639b;
        if (surface != null) {
            surface.release();
        }
        v0.t tVar = this.f16638a;
        if (tVar != null) {
            tVar.a();
        }
    }

    long c() {
        return this.f16638a.getCurrentPosition();
    }

    void e() {
        this.f16638a.o(false);
    }

    void f() {
        this.f16638a.o(true);
    }

    void g(int i8) {
        this.f16638a.n0(i8);
    }

    void h() {
        HashMap map = new HashMap();
        map.put("event", "bufferingUpdate");
        map.put("values", Collections.singletonList(Arrays.asList(0, Long.valueOf(this.f16638a.r()))));
        this.f16641d.a(map);
    }

    void i() {
        if (this.f16643f) {
            HashMap map = new HashMap();
            map.put("event", "initialized");
            map.put("duration", Long.valueOf(this.f16638a.getDuration()));
            if (this.f16638a.t() != null) {
                r1 r1VarT = this.f16638a.t();
                int i8 = r1VarT.f17543w;
                int i9 = r1VarT.f17544x;
                int i10 = r1VarT.f17546z;
                if (i10 == 90 || i10 == 270) {
                    i8 = this.f16638a.t().f17544x;
                    i9 = this.f16638a.t().f17543w;
                }
                map.put("width", Integer.valueOf(i8));
                map.put("height", Integer.valueOf(i9));
                if (i10 == 180) {
                    map.put("rotationCorrection", Integer.valueOf(i10));
                }
            }
            this.f16641d.a(map);
        }
    }

    void k(boolean z8) {
        this.f16638a.W(z8 ? 2 : 0);
    }

    void l(double d8) {
        this.f16638a.b(new t2((float) d8));
    }

    void n(double d8) {
        this.f16638a.e((float) Math.max(0.0d, Math.min(1.0d, d8)));
    }
}
