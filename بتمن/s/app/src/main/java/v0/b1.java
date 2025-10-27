package v0;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.AudioTrack;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import com.google.android.exoplayer2.metadata.Metadata;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;
import p2.q;
import r2.f;
import u1.r0;
import u1.x;
import v0.b;
import v0.d;
import v0.l2;
import v0.m3;
import v0.n1;
import v0.r3;
import v0.t;
import v0.u2;
import v0.y2;

/* loaded from: classes.dex */
final class b1 extends v0.e implements t {
    private final v0.d A;
    private final m3 B;
    private final x3 C;
    private final y3 D;
    private final long E;
    private int F;
    private boolean G;
    private int H;
    private int I;
    private boolean J;
    private int K;
    private i3 L;
    private u1.r0 M;
    private boolean N;
    private u2.b O;
    private e2 P;
    private e2 Q;
    private r1 R;
    private r1 S;
    private AudioTrack T;
    private Object U;
    private Surface V;
    private SurfaceHolder W;
    private r2.f X;
    private boolean Y;
    private TextureView Z;

    /* renamed from: a0, reason: collision with root package name */
    private int f17123a0;

    /* renamed from: b, reason: collision with root package name */
    final n2.d0 f17124b;

    /* renamed from: b0, reason: collision with root package name */
    private int f17125b0;

    /* renamed from: c, reason: collision with root package name */
    final u2.b f17126c;

    /* renamed from: c0, reason: collision with root package name */
    private int f17127c0;

    /* renamed from: d, reason: collision with root package name */
    private final p2.g f17128d;

    /* renamed from: d0, reason: collision with root package name */
    private int f17129d0;

    /* renamed from: e, reason: collision with root package name */
    private final Context f17130e;

    /* renamed from: e0, reason: collision with root package name */
    private y0.e f17131e0;

    /* renamed from: f, reason: collision with root package name */
    private final u2 f17132f;

    /* renamed from: f0, reason: collision with root package name */
    private y0.e f17133f0;

    /* renamed from: g, reason: collision with root package name */
    private final d3[] f17134g;

    /* renamed from: g0, reason: collision with root package name */
    private int f17135g0;

    /* renamed from: h, reason: collision with root package name */
    private final n2.c0 f17136h;

    /* renamed from: h0, reason: collision with root package name */
    private x0.e f17137h0;

    /* renamed from: i, reason: collision with root package name */
    private final p2.n f17138i;

    /* renamed from: i0, reason: collision with root package name */
    private float f17139i0;

    /* renamed from: j, reason: collision with root package name */
    private final n1.f f17140j;

    /* renamed from: j0, reason: collision with root package name */
    private boolean f17141j0;

    /* renamed from: k, reason: collision with root package name */
    private final n1 f17142k;

    /* renamed from: k0, reason: collision with root package name */
    private d2.e f17143k0;

    /* renamed from: l, reason: collision with root package name */
    private final p2.q<u2.d> f17144l;

    /* renamed from: l0, reason: collision with root package name */
    private boolean f17145l0;

    /* renamed from: m, reason: collision with root package name */
    private final CopyOnWriteArraySet<t.a> f17146m;

    /* renamed from: m0, reason: collision with root package name */
    private boolean f17147m0;

    /* renamed from: n, reason: collision with root package name */
    private final r3.b f17148n;

    /* renamed from: n0, reason: collision with root package name */
    private p2.c0 f17149n0;

    /* renamed from: o, reason: collision with root package name */
    private final List<e> f17150o;

    /* renamed from: o0, reason: collision with root package name */
    private boolean f17151o0;

    /* renamed from: p, reason: collision with root package name */
    private final boolean f17152p;

    /* renamed from: p0, reason: collision with root package name */
    private boolean f17153p0;

    /* renamed from: q, reason: collision with root package name */
    private final x.a f17154q;

    /* renamed from: q0, reason: collision with root package name */
    private p f17155q0;

    /* renamed from: r, reason: collision with root package name */
    private final w0.a f17156r;

    /* renamed from: r0, reason: collision with root package name */
    private q2.y f17157r0;

    /* renamed from: s, reason: collision with root package name */
    private final Looper f17158s;

    /* renamed from: s0, reason: collision with root package name */
    private e2 f17159s0;

    /* renamed from: t, reason: collision with root package name */
    private final o2.f f17160t;

    /* renamed from: t0, reason: collision with root package name */
    private r2 f17161t0;

    /* renamed from: u, reason: collision with root package name */
    private final long f17162u;

    /* renamed from: u0, reason: collision with root package name */
    private int f17163u0;

    /* renamed from: v, reason: collision with root package name */
    private final long f17164v;

    /* renamed from: v0, reason: collision with root package name */
    private int f17165v0;

    /* renamed from: w, reason: collision with root package name */
    private final p2.d f17166w;

    /* renamed from: w0, reason: collision with root package name */
    private long f17167w0;

    /* renamed from: x, reason: collision with root package name */
    private final c f17168x;

    /* renamed from: y, reason: collision with root package name */
    private final d f17169y;

    /* renamed from: z, reason: collision with root package name */
    private final v0.b f17170z;

    private static final class b {
        public static w0.u1 a(Context context, b1 b1Var, boolean z8) {
            w0.s1 s1VarB0 = w0.s1.B0(context);
            if (s1VarB0 == null) {
                p2.r.i("ExoPlayerImpl", "MediaMetricsService unavailable.");
                return new w0.u1(LogSessionId.LOG_SESSION_ID_NONE);
            }
            if (z8) {
                b1Var.T0(s1VarB0);
            }
            return new w0.u1(s1VarB0.I0());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class c implements q2.w, x0.s, d2.n, n1.e, SurfaceHolder.Callback, TextureView.SurfaceTextureListener, f.a, d.b, b.InterfaceC0214b, m3.b, t.a {
        private c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void R(u2.d dVar) {
            dVar.l0(b1.this.P);
        }

        @Override // v0.d.b
        public void A(float f8) {
            b1.this.Y1();
        }

        @Override // v0.d.b
        public void B(int i8) {
            boolean zJ = b1.this.j();
            b1.this.j2(zJ, i8, b1.i1(zJ, i8));
        }

        @Override // q2.w
        public /* synthetic */ void C(r1 r1Var) {
            q2.l.a(this, r1Var);
        }

        @Override // r2.f.a
        public void D(Surface surface) {
            b1.this.f2(null);
        }

        @Override // v0.m3.b
        public void E(final int i8, final boolean z8) {
            b1.this.f17144l.k(30, new q.a() { // from class: v0.c1
                @Override // p2.q.a
                public final void invoke(Object obj) {
                    ((u2.d) obj).P(i8, z8);
                }
            });
        }

        @Override // x0.s
        public /* synthetic */ void F(r1 r1Var) {
            x0.h.a(this, r1Var);
        }

        @Override // v0.t.a
        public /* synthetic */ void G(boolean z8) {
            s.a(this, z8);
        }

        @Override // v0.m3.b
        public void a(int i8) {
            final p pVarX0 = b1.X0(b1.this.B);
            if (pVarX0.equals(b1.this.f17155q0)) {
                return;
            }
            b1.this.f17155q0 = pVarX0;
            b1.this.f17144l.k(29, new q.a() { // from class: v0.h1
                @Override // p2.q.a
                public final void invoke(Object obj) {
                    ((u2.d) obj).T(pVarX0);
                }
            });
        }

        @Override // x0.s
        public void b(final boolean z8) {
            if (b1.this.f17141j0 == z8) {
                return;
            }
            b1.this.f17141j0 = z8;
            b1.this.f17144l.k(23, new q.a() { // from class: v0.j1
                @Override // p2.q.a
                public final void invoke(Object obj) {
                    ((u2.d) obj).b(z8);
                }
            });
        }

        @Override // x0.s
        public void c(Exception exc) {
            b1.this.f17156r.c(exc);
        }

        @Override // q2.w
        public void d(String str) {
            b1.this.f17156r.d(str);
        }

        @Override // q2.w
        public void e(String str, long j8, long j9) {
            b1.this.f17156r.e(str, j8, j9);
        }

        @Override // x0.s
        public void f(y0.e eVar) {
            b1.this.f17156r.f(eVar);
            b1.this.S = null;
            b1.this.f17133f0 = null;
        }

        @Override // x0.s
        public void g(y0.e eVar) {
            b1.this.f17133f0 = eVar;
            b1.this.f17156r.g(eVar);
        }

        @Override // q2.w
        public void h(final q2.y yVar) {
            b1.this.f17157r0 = yVar;
            b1.this.f17144l.k(25, new q.a() { // from class: v0.g1
                @Override // p2.q.a
                public final void invoke(Object obj) {
                    ((u2.d) obj).h(yVar);
                }
            });
        }

        @Override // x0.s
        public void i(String str) {
            b1.this.f17156r.i(str);
        }

        @Override // x0.s
        public void j(String str, long j8, long j9) {
            b1.this.f17156r.j(str, j8, j9);
        }

        @Override // n1.e
        public void k(final Metadata metadata) {
            b1 b1Var = b1.this;
            b1Var.f17159s0 = b1Var.f17159s0.b().I(metadata).F();
            e2 e2VarW0 = b1.this.W0();
            if (!e2VarW0.equals(b1.this.P)) {
                b1.this.P = e2VarW0;
                b1.this.f17144l.i(14, new q.a() { // from class: v0.i1
                    @Override // p2.q.a
                    public final void invoke(Object obj) {
                        this.f17299a.R((u2.d) obj);
                    }
                });
            }
            b1.this.f17144l.i(28, new q.a() { // from class: v0.d1
                @Override // p2.q.a
                public final void invoke(Object obj) {
                    ((u2.d) obj).k(metadata);
                }
            });
            b1.this.f17144l.f();
        }

        @Override // q2.w
        public void l(y0.e eVar) {
            b1.this.f17156r.l(eVar);
            b1.this.R = null;
            b1.this.f17131e0 = null;
        }

        @Override // d2.n
        public void m(final d2.e eVar) {
            b1.this.f17143k0 = eVar;
            b1.this.f17144l.k(27, new q.a() { // from class: v0.e1
                @Override // p2.q.a
                public final void invoke(Object obj) {
                    ((u2.d) obj).m(eVar);
                }
            });
        }

        @Override // q2.w
        public void n(int i8, long j8) {
            b1.this.f17156r.n(i8, j8);
        }

        @Override // v0.b.InterfaceC0214b
        public void o() {
            b1.this.j2(false, -1, 3);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i8, int i9) {
            b1.this.e2(surfaceTexture);
            b1.this.S1(i8, i9);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            b1.this.f2(null);
            b1.this.S1(0, 0);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i8, int i9) {
            b1.this.S1(i8, i9);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // q2.w
        public void p(Object obj, long j8) {
            b1.this.f17156r.p(obj, j8);
            if (b1.this.U == obj) {
                b1.this.f17144l.k(26, new q.a() { // from class: v0.k1
                    @Override // p2.q.a
                    public final void invoke(Object obj2) {
                        ((u2.d) obj2).Z();
                    }
                });
            }
        }

        @Override // d2.n
        public void q(final List<d2.b> list) {
            b1.this.f17144l.k(27, new q.a() { // from class: v0.f1
                @Override // p2.q.a
                public final void invoke(Object obj) {
                    ((u2.d) obj).q(list);
                }
            });
        }

        @Override // q2.w
        public void r(r1 r1Var, y0.i iVar) {
            b1.this.R = r1Var;
            b1.this.f17156r.r(r1Var, iVar);
        }

        @Override // x0.s
        public void s(long j8) {
            b1.this.f17156r.s(j8);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i8, int i9, int i10) {
            b1.this.S1(i9, i10);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            if (b1.this.Y) {
                b1.this.f2(surfaceHolder.getSurface());
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            if (b1.this.Y) {
                b1.this.f2(null);
            }
            b1.this.S1(0, 0);
        }

        @Override // x0.s
        public void t(r1 r1Var, y0.i iVar) {
            b1.this.S = r1Var;
            b1.this.f17156r.t(r1Var, iVar);
        }

        @Override // x0.s
        public void u(Exception exc) {
            b1.this.f17156r.u(exc);
        }

        @Override // q2.w
        public void v(Exception exc) {
            b1.this.f17156r.v(exc);
        }

        @Override // q2.w
        public void w(y0.e eVar) {
            b1.this.f17131e0 = eVar;
            b1.this.f17156r.w(eVar);
        }

        @Override // x0.s
        public void x(int i8, long j8, long j9) {
            b1.this.f17156r.x(i8, j8, j9);
        }

        @Override // q2.w
        public void y(long j8, int i8) {
            b1.this.f17156r.y(j8, i8);
        }

        @Override // v0.t.a
        public void z(boolean z8) {
            b1.this.m2();
        }
    }

    private static final class d implements q2.i, r2.a, y2.b {

        /* renamed from: g, reason: collision with root package name */
        private q2.i f17172g;

        /* renamed from: h, reason: collision with root package name */
        private r2.a f17173h;

        /* renamed from: i, reason: collision with root package name */
        private q2.i f17174i;

        /* renamed from: j, reason: collision with root package name */
        private r2.a f17175j;

        private d() {
        }

        @Override // r2.a
        public void a(long j8, float[] fArr) {
            r2.a aVar = this.f17175j;
            if (aVar != null) {
                aVar.a(j8, fArr);
            }
            r2.a aVar2 = this.f17173h;
            if (aVar2 != null) {
                aVar2.a(j8, fArr);
            }
        }

        @Override // r2.a
        public void b() {
            r2.a aVar = this.f17175j;
            if (aVar != null) {
                aVar.b();
            }
            r2.a aVar2 = this.f17173h;
            if (aVar2 != null) {
                aVar2.b();
            }
        }

        @Override // q2.i
        public void g(long j8, long j9, r1 r1Var, MediaFormat mediaFormat) {
            q2.i iVar = this.f17174i;
            if (iVar != null) {
                iVar.g(j8, j9, r1Var, mediaFormat);
            }
            q2.i iVar2 = this.f17172g;
            if (iVar2 != null) {
                iVar2.g(j8, j9, r1Var, mediaFormat);
            }
        }

        @Override // v0.y2.b
        public void r(int i8, Object obj) {
            r2.a cameraMotionListener;
            if (i8 == 7) {
                this.f17172g = (q2.i) obj;
                return;
            }
            if (i8 == 8) {
                this.f17173h = (r2.a) obj;
                return;
            }
            if (i8 != 10000) {
                return;
            }
            r2.f fVar = (r2.f) obj;
            if (fVar == null) {
                cameraMotionListener = null;
                this.f17174i = null;
            } else {
                this.f17174i = fVar.getVideoFrameMetadataListener();
                cameraMotionListener = fVar.getCameraMotionListener();
            }
            this.f17175j = cameraMotionListener;
        }
    }

    private static final class e implements j2 {

        /* renamed from: a, reason: collision with root package name */
        private final Object f17176a;

        /* renamed from: b, reason: collision with root package name */
        private r3 f17177b;

        public e(Object obj, r3 r3Var) {
            this.f17176a = obj;
            this.f17177b = r3Var;
        }

        @Override // v0.j2
        public Object a() {
            return this.f17176a;
        }

        @Override // v0.j2
        public r3 b() {
            return this.f17177b;
        }
    }

    static {
        o1.a("goog.exo.exoplayer");
    }

    @SuppressLint({"HandlerLeak"})
    public b1(t.b bVar, u2 u2Var) throws Throwable {
        b1 b1Var;
        Context applicationContext;
        w0.a aVarApply;
        c cVar;
        d dVar;
        Handler handler;
        n2.c0 c0Var;
        o2.f fVar;
        Looper looper;
        int i8;
        n1 n1Var;
        p2.g gVar = new p2.g();
        this.f17128d = gVar;
        try {
            p2.r.f("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [ExoPlayerLib/2.18.0] [" + p2.m0.f15863e + "]");
            applicationContext = bVar.f17632a.getApplicationContext();
            this.f17130e = applicationContext;
            aVarApply = bVar.f17640i.apply(bVar.f17633b);
            this.f17156r = aVarApply;
            this.f17149n0 = bVar.f17642k;
            this.f17137h0 = bVar.f17643l;
            this.f17123a0 = bVar.f17648q;
            this.f17125b0 = bVar.f17649r;
            this.f17141j0 = bVar.f17647p;
            this.E = bVar.f17656y;
            cVar = new c();
            this.f17168x = cVar;
            dVar = new d();
            this.f17169y = dVar;
            handler = new Handler(bVar.f17641j);
            d3[] d3VarArrA = bVar.f17635d.get().a(handler, cVar, cVar, cVar, cVar);
            this.f17134g = d3VarArrA;
            p2.a.f(d3VarArrA.length > 0);
            c0Var = bVar.f17637f.get();
            this.f17136h = c0Var;
            this.f17154q = bVar.f17636e.get();
            fVar = bVar.f17639h.get();
            this.f17160t = fVar;
            this.f17152p = bVar.f17650s;
            this.L = bVar.f17651t;
            this.f17162u = bVar.f17652u;
            this.f17164v = bVar.f17653v;
            this.N = bVar.f17657z;
            looper = bVar.f17641j;
            this.f17158s = looper;
            p2.d dVar2 = bVar.f17633b;
            this.f17166w = dVar2;
            u2 u2Var2 = u2Var == null ? this : u2Var;
            this.f17132f = u2Var2;
            this.f17144l = new p2.q<>(looper, dVar2, new q.b() { // from class: v0.r0
                @Override // p2.q.b
                public final void a(Object obj, p2.l lVar) {
                    this.f17526a.s1((u2.d) obj, lVar);
                }
            });
            this.f17146m = new CopyOnWriteArraySet<>();
            this.f17150o = new ArrayList();
            this.M = new r0.a(0);
            n2.d0 d0Var = new n2.d0(new g3[d3VarArrA.length], new n2.t[d3VarArrA.length], w3.f17701h, null);
            this.f17124b = d0Var;
            this.f17148n = new r3.b();
            u2.b bVarE = new u2.b.a().c(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 20, 30, 21, 22, 23, 24, 25, 26, 27, 28, 31).d(29, c0Var.d()).e();
            this.f17126c = bVarE;
            this.O = new u2.b.a().b(bVarE).a(4).a(10).e();
            this.f17138i = dVar2.c(looper, null);
            n1.f fVar2 = new n1.f() { // from class: v0.s0
                @Override // v0.n1.f
                public final void a(n1.e eVar) {
                    this.f17627a.u1(eVar);
                }
            };
            this.f17140j = fVar2;
            this.f17161t0 = r2.k(d0Var);
            aVarApply.V(u2Var2, looper);
            i8 = p2.m0.f15859a;
            try {
                n1Var = new n1(d3VarArrA, c0Var, d0Var, bVar.f17638g.get(), fVar, this.F, this.G, aVarApply, this.L, bVar.f17654w, bVar.f17655x, this.N, looper, dVar2, fVar2, i8 < 31 ? new w0.u1() : b.a(applicationContext, this, bVar.A));
                b1Var = this;
            } catch (Throwable th) {
                th = th;
                b1Var = this;
            }
        } catch (Throwable th2) {
            th = th2;
            b1Var = this;
        }
        try {
            b1Var.f17142k = n1Var;
            b1Var.f17139i0 = 1.0f;
            b1Var.F = 0;
            e2 e2Var = e2.M;
            b1Var.P = e2Var;
            b1Var.Q = e2Var;
            b1Var.f17159s0 = e2Var;
            b1Var.f17163u0 = -1;
            b1Var.f17135g0 = i8 < 21 ? b1Var.p1(0) : p2.m0.F(applicationContext);
            b1Var.f17143k0 = d2.e.f11165h;
            b1Var.f17145l0 = true;
            b1Var.C(aVarApply);
            fVar.b(new Handler(looper), aVarApply);
            b1Var.U0(cVar);
            long j8 = bVar.f17634c;
            if (j8 > 0) {
                n1Var.v(j8);
            }
            v0.b bVar2 = new v0.b(bVar.f17632a, handler, cVar);
            b1Var.f17170z = bVar2;
            bVar2.b(bVar.f17646o);
            v0.d dVar3 = new v0.d(bVar.f17632a, handler, cVar);
            b1Var.A = dVar3;
            dVar3.m(bVar.f17644m ? b1Var.f17137h0 : null);
            m3 m3Var = new m3(bVar.f17632a, handler, cVar);
            b1Var.B = m3Var;
            m3Var.h(p2.m0.f0(b1Var.f17137h0.f18446i));
            x3 x3Var = new x3(bVar.f17632a);
            b1Var.C = x3Var;
            x3Var.a(bVar.f17645n != 0);
            y3 y3Var = new y3(bVar.f17632a);
            b1Var.D = y3Var;
            y3Var.a(bVar.f17645n == 2);
            b1Var.f17155q0 = X0(m3Var);
            b1Var.f17157r0 = q2.y.f16102k;
            c0Var.h(b1Var.f17137h0);
            b1Var.X1(1, 10, Integer.valueOf(b1Var.f17135g0));
            b1Var.X1(2, 10, Integer.valueOf(b1Var.f17135g0));
            b1Var.X1(1, 3, b1Var.f17137h0);
            b1Var.X1(2, 4, Integer.valueOf(b1Var.f17123a0));
            b1Var.X1(2, 5, Integer.valueOf(b1Var.f17125b0));
            b1Var.X1(1, 9, Boolean.valueOf(b1Var.f17141j0));
            b1Var.X1(2, 7, dVar);
            b1Var.X1(6, 8, dVar);
            gVar.e();
        } catch (Throwable th3) {
            th = th3;
            b1Var.f17128d.e();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B1(u2.d dVar) {
        dVar.n0(this.O);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void C1(r2 r2Var, int i8, u2.d dVar) {
        dVar.b0(r2Var.f17574a, i8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void D1(int i8, u2.e eVar, u2.e eVar2, u2.d dVar) {
        dVar.B(i8);
        dVar.d0(eVar, eVar2, i8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void F1(r2 r2Var, u2.d dVar) {
        dVar.f0(r2Var.f17579f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void G1(r2 r2Var, u2.d dVar) {
        dVar.X(r2Var.f17579f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void H1(r2 r2Var, u2.d dVar) {
        dVar.N(r2Var.f17582i.f14922d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void J1(r2 r2Var, u2.d dVar) {
        dVar.A(r2Var.f17580g);
        dVar.D(r2Var.f17580g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void K1(r2 r2Var, u2.d dVar) {
        dVar.Q(r2Var.f17585l, r2Var.f17578e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void L1(r2 r2Var, u2.d dVar) {
        dVar.I(r2Var.f17578e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void M1(r2 r2Var, int i8, u2.d dVar) {
        dVar.c0(r2Var.f17585l, i8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void N1(r2 r2Var, u2.d dVar) {
        dVar.z(r2Var.f17586m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void O1(r2 r2Var, u2.d dVar) {
        dVar.o0(q1(r2Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void P1(r2 r2Var, u2.d dVar) {
        dVar.o(r2Var.f17587n);
    }

    private r2 Q1(r2 r2Var, r3 r3Var, Pair<Object, Long> pair) {
        long jE;
        p2.a.a(r3Var.u() || pair != null);
        r3 r3Var2 = r2Var.f17574a;
        r2 r2VarJ = r2Var.j(r3Var);
        if (r3Var.u()) {
            x.b bVarL = r2.l();
            long jB0 = p2.m0.B0(this.f17167w0);
            r2 r2VarB = r2VarJ.c(bVarL, jB0, jB0, jB0, 0L, u1.y0.f17030j, this.f17124b, com.google.common.collect.q.r()).b(bVarL);
            r2VarB.f17590q = r2VarB.f17592s;
            return r2VarB;
        }
        Object obj = r2VarJ.f17575b.f17013a;
        boolean z8 = !obj.equals(((Pair) p2.m0.j(pair)).first);
        x.b bVar = z8 ? new x.b(pair.first) : r2VarJ.f17575b;
        long jLongValue = ((Long) pair.second).longValue();
        long jB02 = p2.m0.B0(p());
        if (!r3Var2.u()) {
            jB02 -= r3Var2.l(obj, this.f17148n).q();
        }
        if (z8 || jLongValue < jB02) {
            p2.a.f(!bVar.b());
            r2 r2VarB2 = r2VarJ.c(bVar, jLongValue, jLongValue, jLongValue, 0L, z8 ? u1.y0.f17030j : r2VarJ.f17581h, z8 ? this.f17124b : r2VarJ.f17582i, z8 ? com.google.common.collect.q.r() : r2VarJ.f17583j).b(bVar);
            r2VarB2.f17590q = jLongValue;
            return r2VarB2;
        }
        if (jLongValue == jB02) {
            int iF = r3Var.f(r2VarJ.f17584k.f17013a);
            if (iF == -1 || r3Var.j(iF, this.f17148n).f17598i != r3Var.l(bVar.f17013a, this.f17148n).f17598i) {
                r3Var.l(bVar.f17013a, this.f17148n);
                jE = bVar.b() ? this.f17148n.e(bVar.f17014b, bVar.f17015c) : this.f17148n.f17599j;
                r2VarJ = r2VarJ.c(bVar, r2VarJ.f17592s, r2VarJ.f17592s, r2VarJ.f17577d, jE - r2VarJ.f17592s, r2VarJ.f17581h, r2VarJ.f17582i, r2VarJ.f17583j).b(bVar);
            }
            return r2VarJ;
        }
        p2.a.f(!bVar.b());
        long jMax = Math.max(0L, r2VarJ.f17591r - (jLongValue - jB02));
        jE = r2VarJ.f17590q;
        if (r2VarJ.f17584k.equals(r2VarJ.f17575b)) {
            jE = jLongValue + jMax;
        }
        r2VarJ = r2VarJ.c(bVar, jLongValue, jLongValue, jLongValue, jMax, r2VarJ.f17581h, r2VarJ.f17582i, r2VarJ.f17583j);
        r2VarJ.f17590q = jE;
        return r2VarJ;
    }

    private Pair<Object, Long> R1(r3 r3Var, int i8, long j8) {
        if (r3Var.u()) {
            this.f17163u0 = i8;
            if (j8 == -9223372036854775807L) {
                j8 = 0;
            }
            this.f17167w0 = j8;
            this.f17165v0 = 0;
            return null;
        }
        if (i8 == -1 || i8 >= r3Var.t()) {
            i8 = r3Var.e(this.G);
            j8 = r3Var.r(i8, this.f17200a).d();
        }
        return r3Var.n(this.f17200a, this.f17148n, i8, p2.m0.B0(j8));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S1(final int i8, final int i9) {
        if (i8 == this.f17127c0 && i9 == this.f17129d0) {
            return;
        }
        this.f17127c0 = i8;
        this.f17129d0 = i9;
        this.f17144l.k(24, new q.a() { // from class: v0.u0
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((u2.d) obj).e0(i8, i9);
            }
        });
    }

    private long T1(r3 r3Var, x.b bVar, long j8) {
        r3Var.l(bVar.f17013a, this.f17148n);
        return j8 + this.f17148n.q();
    }

    private r2 U1(int i8, int i9) {
        boolean z8 = false;
        p2.a.a(i8 >= 0 && i9 >= i8 && i9 <= this.f17150o.size());
        int iX = x();
        r3 r3VarA = A();
        int size = this.f17150o.size();
        this.H++;
        V1(i8, i9);
        r3 r3VarY0 = Y0();
        r2 r2VarQ1 = Q1(this.f17161t0, r3VarY0, h1(r3VarA, r3VarY0));
        int i10 = r2VarQ1.f17578e;
        if (i10 != 1 && i10 != 4 && i8 < i9 && i9 == size && iX >= r2VarQ1.f17574a.t()) {
            z8 = true;
        }
        if (z8) {
            r2VarQ1 = r2VarQ1.h(4);
        }
        this.f17142k.p0(i8, i9, this.M);
        return r2VarQ1;
    }

    private List<l2.c> V0(int i8, List<u1.x> list) {
        ArrayList arrayList = new ArrayList();
        for (int i9 = 0; i9 < list.size(); i9++) {
            l2.c cVar = new l2.c(list.get(i9), this.f17152p);
            arrayList.add(cVar);
            this.f17150o.add(i9 + i8, new e(cVar.f17406b, cVar.f17405a.T()));
        }
        this.M = this.M.f(i8, arrayList.size());
        return arrayList;
    }

    private void V1(int i8, int i9) {
        for (int i10 = i9 - 1; i10 >= i8; i10--) {
            this.f17150o.remove(i10);
        }
        this.M = this.M.b(i8, i9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public e2 W0() {
        r3 r3VarA = A();
        if (r3VarA.u()) {
            return this.f17159s0;
        }
        return this.f17159s0.b().H(r3VarA.r(x(), this.f17200a).f17612i.f17747k).F();
    }

    private void W1() {
        if (this.X != null) {
            Z0(this.f17169y).n(10000).m(null).l();
            this.X.d(this.f17168x);
            this.X = null;
        }
        TextureView textureView = this.Z;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.f17168x) {
                p2.r.i("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.Z.setSurfaceTextureListener(null);
            }
            this.Z = null;
        }
        SurfaceHolder surfaceHolder = this.W;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.f17168x);
            this.W = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static p X0(m3 m3Var) {
        return new p(0, m3Var.d(), m3Var.c());
    }

    private void X1(int i8, int i9, Object obj) {
        for (d3 d3Var : this.f17134g) {
            if (d3Var.h() == i8) {
                Z0(d3Var).n(i9).m(obj).l();
            }
        }
    }

    private r3 Y0() {
        return new z2(this.f17150o, this.M);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y1() {
        X1(1, 2, Float.valueOf(this.f17139i0 * this.A.g()));
    }

    private y2 Z0(y2.b bVar) {
        int iG1 = g1();
        n1 n1Var = this.f17142k;
        return new y2(n1Var, bVar, this.f17161t0.f17574a, iG1 == -1 ? 0 : iG1, this.f17166w, n1Var.C());
    }

    private Pair<Boolean, Integer> a1(r2 r2Var, r2 r2Var2, boolean z8, int i8, boolean z9) {
        r3 r3Var = r2Var2.f17574a;
        r3 r3Var2 = r2Var.f17574a;
        if (r3Var2.u() && r3Var.u()) {
            return new Pair<>(Boolean.FALSE, -1);
        }
        int i9 = 3;
        if (r3Var2.u() != r3Var.u()) {
            return new Pair<>(Boolean.TRUE, 3);
        }
        if (r3Var.r(r3Var.l(r2Var2.f17575b.f17013a, this.f17148n).f17598i, this.f17200a).f17610g.equals(r3Var2.r(r3Var2.l(r2Var.f17575b.f17013a, this.f17148n).f17598i, this.f17200a).f17610g)) {
            return (z8 && i8 == 0 && r2Var2.f17575b.f17016d < r2Var.f17575b.f17016d) ? new Pair<>(Boolean.TRUE, 0) : new Pair<>(Boolean.FALSE, -1);
        }
        if (z8 && i8 == 0) {
            i9 = 1;
        } else if (z8 && i8 == 1) {
            i9 = 2;
        } else if (!z9) {
            throw new IllegalStateException();
        }
        return new Pair<>(Boolean.TRUE, Integer.valueOf(i9));
    }

    private void b2(List<u1.x> list, int i8, long j8, boolean z8) {
        int iE;
        long j9;
        int iG1 = g1();
        long currentPosition = getCurrentPosition();
        this.H++;
        if (!this.f17150o.isEmpty()) {
            V1(0, this.f17150o.size());
        }
        List<l2.c> listV0 = V0(0, list);
        r3 r3VarY0 = Y0();
        if (!r3VarY0.u() && i8 >= r3VarY0.t()) {
            throw new v1(r3VarY0, i8, j8);
        }
        if (z8) {
            j9 = -9223372036854775807L;
            iE = r3VarY0.e(this.G);
        } else if (i8 == -1) {
            iE = iG1;
            j9 = currentPosition;
        } else {
            iE = i8;
            j9 = j8;
        }
        r2 r2VarQ1 = Q1(this.f17161t0, r3VarY0, R1(r3VarY0, iE, j9));
        int i9 = r2VarQ1.f17578e;
        if (iE != -1 && i9 != 1) {
            i9 = (r3VarY0.u() || iE >= r3VarY0.t()) ? 4 : 2;
        }
        r2 r2VarH = r2VarQ1.h(i9);
        this.f17142k.O0(listV0, iE, p2.m0.B0(j9), this.M);
        k2(r2VarH, 0, 1, false, (this.f17161t0.f17575b.f17013a.equals(r2VarH.f17575b.f17013a) || this.f17161t0.f17574a.u()) ? false : true, 4, f1(r2VarH), -1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e2(SurfaceTexture surfaceTexture) {
        Surface surface = new Surface(surfaceTexture);
        f2(surface);
        this.V = surface;
    }

    private long f1(r2 r2Var) {
        return r2Var.f17574a.u() ? p2.m0.B0(this.f17167w0) : r2Var.f17575b.b() ? r2Var.f17592s : T1(r2Var.f17574a, r2Var.f17575b, r2Var.f17592s);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f2(Object obj) {
        boolean z8;
        ArrayList arrayList = new ArrayList();
        d3[] d3VarArr = this.f17134g;
        int length = d3VarArr.length;
        int i8 = 0;
        while (true) {
            z8 = true;
            if (i8 >= length) {
                break;
            }
            d3 d3Var = d3VarArr[i8];
            if (d3Var.h() == 2) {
                arrayList.add(Z0(d3Var).n(1).m(obj).l());
            }
            i8++;
        }
        Object obj2 = this.U;
        if (obj2 == null || obj2 == obj) {
            z8 = false;
        } else {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((y2) it.next()).a(this.E);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
            }
            z8 = false;
            Object obj3 = this.U;
            Surface surface = this.V;
            if (obj3 == surface) {
                surface.release();
                this.V = null;
            }
        }
        this.U = obj;
        if (z8) {
            h2(false, r.j(new p1(3), 1003));
        }
    }

    private int g1() {
        if (this.f17161t0.f17574a.u()) {
            return this.f17163u0;
        }
        r2 r2Var = this.f17161t0;
        return r2Var.f17574a.l(r2Var.f17575b.f17013a, this.f17148n).f17598i;
    }

    private Pair<Object, Long> h1(r3 r3Var, r3 r3Var2) {
        long jP = p();
        if (r3Var.u() || r3Var2.u()) {
            boolean z8 = !r3Var.u() && r3Var2.u();
            int iG1 = z8 ? -1 : g1();
            if (z8) {
                jP = -9223372036854775807L;
            }
            return R1(r3Var2, iG1, jP);
        }
        Pair<Object, Long> pairN = r3Var.n(this.f17200a, this.f17148n, x(), p2.m0.B0(jP));
        Object obj = ((Pair) p2.m0.j(pairN)).first;
        if (r3Var2.f(obj) != -1) {
            return pairN;
        }
        Object objA0 = n1.A0(this.f17200a, this.f17148n, this.F, this.G, obj, r3Var, r3Var2);
        if (objA0 == null) {
            return R1(r3Var2, -1, -9223372036854775807L);
        }
        r3Var2.l(objA0, this.f17148n);
        int i8 = this.f17148n.f17598i;
        return R1(r3Var2, i8, r3Var2.r(i8, this.f17200a).d());
    }

    private void h2(boolean z8, r rVar) {
        r2 r2VarB;
        if (z8) {
            r2VarB = U1(0, this.f17150o.size()).f(null);
        } else {
            r2 r2Var = this.f17161t0;
            r2VarB = r2Var.b(r2Var.f17575b);
            r2VarB.f17590q = r2VarB.f17592s;
            r2VarB.f17591r = 0L;
        }
        r2 r2VarH = r2VarB.h(1);
        if (rVar != null) {
            r2VarH = r2VarH.f(rVar);
        }
        r2 r2Var2 = r2VarH;
        this.H++;
        this.f17142k.i1();
        k2(r2Var2, 0, 1, false, r2Var2.f17574a.u() && !this.f17161t0.f17574a.u(), 4, f1(r2Var2), -1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int i1(boolean z8, int i8) {
        return (!z8 || i8 == 1) ? 1 : 2;
    }

    private void i2() {
        u2.b bVar = this.O;
        u2.b bVarH = p2.m0.H(this.f17132f, this.f17126c);
        this.O = bVarH;
        if (bVarH.equals(bVar)) {
            return;
        }
        this.f17144l.i(13, new q.a() { // from class: v0.w0
            @Override // p2.q.a
            public final void invoke(Object obj) {
                this.f17700a.B1((u2.d) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j2(boolean z8, int i8, int i9) {
        int i10 = 0;
        boolean z9 = z8 && i8 != -1;
        if (z9 && i8 != 1) {
            i10 = 1;
        }
        r2 r2Var = this.f17161t0;
        if (r2Var.f17585l == z9 && r2Var.f17586m == i10) {
            return;
        }
        this.H++;
        r2 r2VarE = r2Var.e(z9, i10);
        this.f17142k.R0(z9, i10);
        k2(r2VarE, 0, i9, false, false, 5, -9223372036854775807L, -1);
    }

    private void k2(final r2 r2Var, final int i8, final int i9, boolean z8, boolean z9, final int i10, long j8, int i11) {
        r2 r2Var2 = this.f17161t0;
        this.f17161t0 = r2Var;
        Pair<Boolean, Integer> pairA1 = a1(r2Var, r2Var2, z9, i10, !r2Var2.f17574a.equals(r2Var.f17574a));
        boolean zBooleanValue = ((Boolean) pairA1.first).booleanValue();
        final int iIntValue = ((Integer) pairA1.second).intValue();
        e2 e2VarW0 = this.P;
        if (zBooleanValue) {
            z1Var = r2Var.f17574a.u() ? null : r2Var.f17574a.r(r2Var.f17574a.l(r2Var.f17575b.f17013a, this.f17148n).f17598i, this.f17200a).f17612i;
            this.f17159s0 = e2.M;
        }
        if (zBooleanValue || !r2Var2.f17583j.equals(r2Var.f17583j)) {
            this.f17159s0 = this.f17159s0.b().J(r2Var.f17583j).F();
            e2VarW0 = W0();
        }
        boolean z10 = !e2VarW0.equals(this.P);
        this.P = e2VarW0;
        boolean z11 = r2Var2.f17585l != r2Var.f17585l;
        boolean z12 = r2Var2.f17578e != r2Var.f17578e;
        if (z12 || z11) {
            m2();
        }
        boolean z13 = r2Var2.f17580g;
        boolean z14 = r2Var.f17580g;
        boolean z15 = z13 != z14;
        if (z15) {
            l2(z14);
        }
        if (!r2Var2.f17574a.equals(r2Var.f17574a)) {
            this.f17144l.i(0, new q.a() { // from class: v0.j0
                @Override // p2.q.a
                public final void invoke(Object obj) {
                    b1.C1(r2Var, i8, (u2.d) obj);
                }
            });
        }
        if (z9) {
            final u2.e eVarM1 = m1(i10, r2Var2, i11);
            final u2.e eVarL1 = l1(j8);
            this.f17144l.i(11, new q.a() { // from class: v0.v0
                @Override // p2.q.a
                public final void invoke(Object obj) {
                    b1.D1(i10, eVarM1, eVarL1, (u2.d) obj);
                }
            });
        }
        if (zBooleanValue) {
            this.f17144l.i(1, new q.a() { // from class: v0.x0
                @Override // p2.q.a
                public final void invoke(Object obj) {
                    ((u2.d) obj).m0(z1Var, iIntValue);
                }
            });
        }
        if (r2Var2.f17579f != r2Var.f17579f) {
            this.f17144l.i(10, new q.a() { // from class: v0.z0
                @Override // p2.q.a
                public final void invoke(Object obj) {
                    b1.F1(r2Var, (u2.d) obj);
                }
            });
            if (r2Var.f17579f != null) {
                this.f17144l.i(10, new q.a() { // from class: v0.g0
                    @Override // p2.q.a
                    public final void invoke(Object obj) {
                        b1.G1(r2Var, (u2.d) obj);
                    }
                });
            }
        }
        n2.d0 d0Var = r2Var2.f17582i;
        n2.d0 d0Var2 = r2Var.f17582i;
        if (d0Var != d0Var2) {
            this.f17136h.e(d0Var2.f14923e);
            this.f17144l.i(2, new q.a() { // from class: v0.c0
                @Override // p2.q.a
                public final void invoke(Object obj) {
                    b1.H1(r2Var, (u2.d) obj);
                }
            });
        }
        if (z10) {
            final e2 e2Var = this.P;
            this.f17144l.i(14, new q.a() { // from class: v0.y0
                @Override // p2.q.a
                public final void invoke(Object obj) {
                    ((u2.d) obj).l0(e2Var);
                }
            });
        }
        if (z15) {
            this.f17144l.i(3, new q.a() { // from class: v0.i0
                @Override // p2.q.a
                public final void invoke(Object obj) {
                    b1.J1(r2Var, (u2.d) obj);
                }
            });
        }
        if (z12 || z11) {
            this.f17144l.i(-1, new q.a() { // from class: v0.h0
                @Override // p2.q.a
                public final void invoke(Object obj) {
                    b1.K1(r2Var, (u2.d) obj);
                }
            });
        }
        if (z12) {
            this.f17144l.i(4, new q.a() { // from class: v0.a1
                @Override // p2.q.a
                public final void invoke(Object obj) {
                    b1.L1(r2Var, (u2.d) obj);
                }
            });
        }
        if (z11) {
            this.f17144l.i(5, new q.a() { // from class: v0.k0
                @Override // p2.q.a
                public final void invoke(Object obj) {
                    b1.M1(r2Var, i9, (u2.d) obj);
                }
            });
        }
        if (r2Var2.f17586m != r2Var.f17586m) {
            this.f17144l.i(6, new q.a() { // from class: v0.d0
                @Override // p2.q.a
                public final void invoke(Object obj) {
                    b1.N1(r2Var, (u2.d) obj);
                }
            });
        }
        if (q1(r2Var2) != q1(r2Var)) {
            this.f17144l.i(7, new q.a() { // from class: v0.f0
                @Override // p2.q.a
                public final void invoke(Object obj) {
                    b1.O1(r2Var, (u2.d) obj);
                }
            });
        }
        if (!r2Var2.f17587n.equals(r2Var.f17587n)) {
            this.f17144l.i(12, new q.a() { // from class: v0.e0
                @Override // p2.q.a
                public final void invoke(Object obj) {
                    b1.P1(r2Var, (u2.d) obj);
                }
            });
        }
        if (z8) {
            this.f17144l.i(-1, new q.a() { // from class: v0.q0
                @Override // p2.q.a
                public final void invoke(Object obj) {
                    ((u2.d) obj).E();
                }
            });
        }
        i2();
        this.f17144l.f();
        if (r2Var2.f17588o != r2Var.f17588o) {
            Iterator<t.a> it = this.f17146m.iterator();
            while (it.hasNext()) {
                it.next().G(r2Var.f17588o);
            }
        }
        if (r2Var2.f17589p != r2Var.f17589p) {
            Iterator<t.a> it2 = this.f17146m.iterator();
            while (it2.hasNext()) {
                it2.next().z(r2Var.f17589p);
            }
        }
    }

    private u2.e l1(long j8) {
        z1 z1Var;
        Object obj;
        int iF;
        int iX = x();
        Object obj2 = null;
        if (this.f17161t0.f17574a.u()) {
            z1Var = null;
            obj = null;
            iF = -1;
        } else {
            r2 r2Var = this.f17161t0;
            Object obj3 = r2Var.f17575b.f17013a;
            r2Var.f17574a.l(obj3, this.f17148n);
            iF = this.f17161t0.f17574a.f(obj3);
            obj = obj3;
            obj2 = this.f17161t0.f17574a.r(iX, this.f17200a).f17610g;
            z1Var = this.f17200a.f17612i;
        }
        long jY0 = p2.m0.Y0(j8);
        long jY02 = this.f17161t0.f17575b.b() ? p2.m0.Y0(n1(this.f17161t0)) : jY0;
        x.b bVar = this.f17161t0.f17575b;
        return new u2.e(obj2, iX, z1Var, obj, iF, jY0, jY02, bVar.f17014b, bVar.f17015c);
    }

    private void l2(boolean z8) {
        p2.c0 c0Var = this.f17149n0;
        if (c0Var != null) {
            if (z8 && !this.f17151o0) {
                c0Var.a(0);
                this.f17151o0 = true;
            } else {
                if (z8 || !this.f17151o0) {
                    return;
                }
                c0Var.b(0);
                this.f17151o0 = false;
            }
        }
    }

    private u2.e m1(int i8, r2 r2Var, int i9) {
        int i10;
        Object obj;
        z1 z1Var;
        Object obj2;
        int iF;
        long jN1;
        long jN12;
        r3.b bVar = new r3.b();
        if (r2Var.f17574a.u()) {
            i10 = i9;
            obj = null;
            z1Var = null;
            obj2 = null;
            iF = -1;
        } else {
            Object obj3 = r2Var.f17575b.f17013a;
            r2Var.f17574a.l(obj3, bVar);
            int i11 = bVar.f17598i;
            i10 = i11;
            obj2 = obj3;
            iF = r2Var.f17574a.f(obj3);
            obj = r2Var.f17574a.r(i11, this.f17200a).f17610g;
            z1Var = this.f17200a.f17612i;
        }
        boolean zB = r2Var.f17575b.b();
        if (i8 == 0) {
            if (zB) {
                x.b bVar2 = r2Var.f17575b;
                jN1 = bVar.e(bVar2.f17014b, bVar2.f17015c);
                jN12 = n1(r2Var);
            } else if (r2Var.f17575b.f17017e != -1) {
                jN1 = n1(this.f17161t0);
                jN12 = jN1;
            } else {
                jN12 = bVar.f17600k + bVar.f17599j;
                jN1 = jN12;
            }
        } else if (zB) {
            jN1 = r2Var.f17592s;
            jN12 = n1(r2Var);
        } else {
            jN1 = bVar.f17600k + r2Var.f17592s;
            jN12 = jN1;
        }
        long jY0 = p2.m0.Y0(jN1);
        long jY02 = p2.m0.Y0(jN12);
        x.b bVar3 = r2Var.f17575b;
        return new u2.e(obj, i10, z1Var, obj2, iF, jY0, jY02, bVar3.f17014b, bVar3.f17015c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m2() {
        int iQ = q();
        if (iQ != 1) {
            if (iQ == 2 || iQ == 3) {
                this.C.b(j() && !b1());
                this.D.b(j());
                return;
            } else if (iQ != 4) {
                throw new IllegalStateException();
            }
        }
        this.C.b(false);
        this.D.b(false);
    }

    private static long n1(r2 r2Var) {
        r3.d dVar = new r3.d();
        r3.b bVar = new r3.b();
        r2Var.f17574a.l(r2Var.f17575b.f17013a, bVar);
        return r2Var.f17576c == -9223372036854775807L ? r2Var.f17574a.r(bVar.f17598i, dVar).e() : bVar.q() + r2Var.f17576c;
    }

    private void n2() {
        this.f17128d.b();
        if (Thread.currentThread() != c1().getThread()) {
            String strC = p2.m0.C("Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://exoplayer.dev/issues/player-accessed-on-wrong-thread", Thread.currentThread().getName(), c1().getThread().getName());
            if (this.f17145l0) {
                throw new IllegalStateException(strC);
            }
            p2.r.j("ExoPlayerImpl", strC, this.f17147m0 ? null : new IllegalStateException());
            this.f17147m0 = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o1, reason: merged with bridge method [inline-methods] */
    public void t1(n1.e eVar) {
        long j8;
        boolean z8;
        long jT1;
        int i8 = this.H - eVar.f17477c;
        this.H = i8;
        boolean z9 = true;
        if (eVar.f17478d) {
            this.I = eVar.f17479e;
            this.J = true;
        }
        if (eVar.f17480f) {
            this.K = eVar.f17481g;
        }
        if (i8 == 0) {
            r3 r3Var = eVar.f17476b.f17574a;
            if (!this.f17161t0.f17574a.u() && r3Var.u()) {
                this.f17163u0 = -1;
                this.f17167w0 = 0L;
                this.f17165v0 = 0;
            }
            if (!r3Var.u()) {
                List<r3> listJ = ((z2) r3Var).J();
                p2.a.f(listJ.size() == this.f17150o.size());
                for (int i9 = 0; i9 < listJ.size(); i9++) {
                    this.f17150o.get(i9).f17177b = listJ.get(i9);
                }
            }
            if (this.J) {
                if (eVar.f17476b.f17575b.equals(this.f17161t0.f17575b) && eVar.f17476b.f17577d == this.f17161t0.f17592s) {
                    z9 = false;
                }
                if (z9) {
                    if (r3Var.u() || eVar.f17476b.f17575b.b()) {
                        jT1 = eVar.f17476b.f17577d;
                    } else {
                        r2 r2Var = eVar.f17476b;
                        jT1 = T1(r3Var, r2Var.f17575b, r2Var.f17577d);
                    }
                    j8 = jT1;
                } else {
                    j8 = -9223372036854775807L;
                }
                z8 = z9;
            } else {
                j8 = -9223372036854775807L;
                z8 = false;
            }
            this.J = false;
            k2(eVar.f17476b, 1, this.K, false, z8, this.I, j8, -1);
        }
    }

    private int p1(int i8) {
        AudioTrack audioTrack = this.T;
        if (audioTrack != null && audioTrack.getAudioSessionId() != i8) {
            this.T.release();
            this.T = null;
        }
        if (this.T == null) {
            this.T = new AudioTrack(3, 4000, 4, 2, 2, 0, i8);
        }
        return this.T.getAudioSessionId();
    }

    private static boolean q1(r2 r2Var) {
        return r2Var.f17578e == 3 && r2Var.f17585l && r2Var.f17586m == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s1(u2.d dVar, p2.l lVar) {
        dVar.Y(this.f17132f, new u2.c(lVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u1(final n1.e eVar) {
        this.f17138i.c(new Runnable() { // from class: v0.b0
            @Override // java.lang.Runnable
            public final void run() {
                this.f17121g.t1(eVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void v1(u2.d dVar) {
        dVar.X(r.j(new p1(1), 1003));
    }

    @Override // v0.u2
    public r3 A() {
        n2();
        return this.f17161t0.f17574a;
    }

    @Override // v0.u2
    public boolean B() {
        n2();
        return this.G;
    }

    @Override // v0.u2
    public void C(u2.d dVar) {
        p2.a.e(dVar);
        this.f17144l.c(dVar);
    }

    @Override // v0.u2
    public void D() {
        n2();
        boolean zJ = j();
        int iP = this.A.p(zJ, 2);
        j2(zJ, iP, i1(zJ, iP));
        r2 r2Var = this.f17161t0;
        if (r2Var.f17578e != 1) {
            return;
        }
        r2 r2VarF = r2Var.f(null);
        r2 r2VarH = r2VarF.h(r2VarF.f17574a.u() ? 4 : 2);
        this.H++;
        this.f17142k.k0();
        k2(r2VarH, 1, 1, false, false, 5, -9223372036854775807L, -1);
    }

    @Override // v0.u2
    public int L0() {
        n2();
        return this.F;
    }

    public void T0(w0.c cVar) {
        p2.a.e(cVar);
        this.f17156r.U(cVar);
    }

    public void U0(t.a aVar) {
        this.f17146m.add(aVar);
    }

    @Override // v0.u2
    public void W(final int i8) {
        n2();
        if (this.F != i8) {
            this.F = i8;
            this.f17142k.V0(i8);
            this.f17144l.i(8, new q.a() { // from class: v0.t0
                @Override // p2.q.a
                public final void invoke(Object obj) {
                    ((u2.d) obj).A0(i8);
                }
            });
            i2();
            this.f17144l.f();
        }
    }

    public void Z1(List<u1.x> list) {
        n2();
        a2(list, true);
    }

    @Override // v0.u2
    public void a() {
        AudioTrack audioTrack;
        p2.r.f("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [ExoPlayerLib/2.18.0] [" + p2.m0.f15863e + "] [" + o1.b() + "]");
        n2();
        if (p2.m0.f15859a < 21 && (audioTrack = this.T) != null) {
            audioTrack.release();
            this.T = null;
        }
        this.f17170z.b(false);
        this.B.g();
        this.C.b(false);
        this.D.b(false);
        this.A.i();
        if (!this.f17142k.m0()) {
            this.f17144l.k(10, new q.a() { // from class: v0.p0
                @Override // p2.q.a
                public final void invoke(Object obj) {
                    b1.v1((u2.d) obj);
                }
            });
        }
        this.f17144l.j();
        this.f17138i.k(null);
        this.f17160t.e(this.f17156r);
        r2 r2VarH = this.f17161t0.h(1);
        this.f17161t0 = r2VarH;
        r2 r2VarB = r2VarH.b(r2VarH.f17575b);
        this.f17161t0 = r2VarB;
        r2VarB.f17590q = r2VarB.f17592s;
        this.f17161t0.f17591r = 0L;
        this.f17156r.a();
        this.f17136h.f();
        W1();
        Surface surface = this.V;
        if (surface != null) {
            surface.release();
            this.V = null;
        }
        if (this.f17151o0) {
            ((p2.c0) p2.a.e(this.f17149n0)).b(0);
            this.f17151o0 = false;
        }
        this.f17143k0 = d2.e.f11165h;
        this.f17153p0 = true;
    }

    public void a2(List<u1.x> list, boolean z8) {
        n2();
        b2(list, -1, -9223372036854775807L, z8);
    }

    @Override // v0.u2
    public void b(t2 t2Var) {
        n2();
        if (t2Var == null) {
            t2Var = t2.f17660j;
        }
        if (this.f17161t0.f17587n.equals(t2Var)) {
            return;
        }
        r2 r2VarG = this.f17161t0.g(t2Var);
        this.H++;
        this.f17142k.T0(t2Var);
        k2(r2VarG, 0, 1, false, false, 5, -9223372036854775807L, -1);
    }

    public boolean b1() {
        n2();
        return this.f17161t0.f17589p;
    }

    @Override // v0.t
    public void c(u1.x xVar) {
        n2();
        Z1(Collections.singletonList(xVar));
    }

    public Looper c1() {
        return this.f17158s;
    }

    public void c2(final boolean z8) {
        n2();
        if (this.G != z8) {
            this.G = z8;
            this.f17142k.Y0(z8);
            this.f17144l.i(9, new q.a() { // from class: v0.n0
                @Override // p2.q.a
                public final void invoke(Object obj) {
                    ((u2.d) obj).M(z8);
                }
            });
            i2();
            this.f17144l.f();
        }
    }

    @Override // v0.t
    public void d(final x0.e eVar, boolean z8) {
        n2();
        if (this.f17153p0) {
            return;
        }
        if (!p2.m0.c(this.f17137h0, eVar)) {
            this.f17137h0 = eVar;
            X1(1, 3, eVar);
            this.B.h(p2.m0.f0(eVar.f18446i));
            this.f17144l.i(20, new q.a() { // from class: v0.l0
                @Override // p2.q.a
                public final void invoke(Object obj) {
                    ((u2.d) obj).J(eVar);
                }
            });
        }
        this.A.m(z8 ? eVar : null);
        this.f17136h.h(eVar);
        boolean zJ = j();
        int iP = this.A.p(zJ, q());
        j2(zJ, iP, i1(zJ, iP));
        this.f17144l.f();
    }

    public int d1() {
        n2();
        return this.f17135g0;
    }

    public void d2(final boolean z8) {
        n2();
        if (this.f17141j0 == z8) {
            return;
        }
        this.f17141j0 = z8;
        X1(1, 9, Boolean.valueOf(z8));
        this.f17144l.k(23, new q.a() { // from class: v0.o0
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((u2.d) obj).b(z8);
            }
        });
    }

    @Override // v0.u2
    public void e(float f8) {
        n2();
        final float fP = p2.m0.p(f8, 0.0f, 1.0f);
        if (this.f17139i0 == fP) {
            return;
        }
        this.f17139i0 = fP;
        Y1();
        this.f17144l.k(22, new q.a() { // from class: v0.m0
            @Override // p2.q.a
            public final void invoke(Object obj) {
                ((u2.d) obj).H(fP);
            }
        });
    }

    public long e1() {
        n2();
        if (this.f17161t0.f17574a.u()) {
            return this.f17167w0;
        }
        r2 r2Var = this.f17161t0;
        if (r2Var.f17584k.f17016d != r2Var.f17575b.f17016d) {
            return r2Var.f17574a.r(x(), this.f17200a).f();
        }
        long j8 = r2Var.f17590q;
        if (this.f17161t0.f17584k.b()) {
            r2 r2Var2 = this.f17161t0;
            r3.b bVarL = r2Var2.f17574a.l(r2Var2.f17584k.f17013a, this.f17148n);
            long jI = bVarL.i(this.f17161t0.f17584k.f17014b);
            j8 = jI == Long.MIN_VALUE ? bVarL.f17599j : jI;
        }
        r2 r2Var3 = this.f17161t0;
        return p2.m0.Y0(T1(r2Var3.f17574a, r2Var3.f17584k, j8));
    }

    @Override // v0.u2
    public void f(Surface surface) {
        n2();
        W1();
        f2(surface);
        int i8 = surface == null ? 0 : -1;
        S1(i8, i8);
    }

    @Override // v0.u2
    public boolean g() {
        n2();
        return this.f17161t0.f17575b.b();
    }

    public void g2(boolean z8) {
        n2();
        this.A.p(j(), 1);
        h2(z8, null);
        this.f17143k0 = d2.e.f11165h;
    }

    @Override // v0.u2
    public long getCurrentPosition() {
        n2();
        return p2.m0.Y0(f1(this.f17161t0));
    }

    @Override // v0.u2
    public long getDuration() {
        n2();
        if (!g()) {
            return F();
        }
        r2 r2Var = this.f17161t0;
        x.b bVar = r2Var.f17575b;
        r2Var.f17574a.l(bVar.f17013a, this.f17148n);
        return p2.m0.Y0(this.f17148n.e(bVar.f17014b, bVar.f17015c));
    }

    @Override // v0.u2
    public long h() {
        n2();
        return p2.m0.Y0(this.f17161t0.f17591r);
    }

    @Override // v0.u2
    public void i(int i8, long j8) {
        n2();
        this.f17156r.L();
        r3 r3Var = this.f17161t0.f17574a;
        if (i8 < 0 || (!r3Var.u() && i8 >= r3Var.t())) {
            throw new v1(r3Var, i8, j8);
        }
        this.H++;
        if (g()) {
            p2.r.i("ExoPlayerImpl", "seekTo ignored because an ad is playing");
            n1.e eVar = new n1.e(this.f17161t0);
            eVar.b(1);
            this.f17140j.a(eVar);
            return;
        }
        int i9 = q() != 1 ? 2 : 1;
        int iX = x();
        r2 r2VarQ1 = Q1(this.f17161t0.h(i9), r3Var, R1(r3Var, i8, j8));
        this.f17142k.C0(r3Var, i8, p2.m0.B0(j8));
        k2(r2VarQ1, 0, 1, true, true, 1, f1(r2VarQ1), iX);
    }

    @Override // v0.u2
    public boolean j() {
        n2();
        return this.f17161t0.f17585l;
    }

    public t2 j1() {
        n2();
        return this.f17161t0.f17587n;
    }

    @Override // v0.u2
    public int k() {
        n2();
        if (this.f17161t0.f17574a.u()) {
            return this.f17165v0;
        }
        r2 r2Var = this.f17161t0;
        return r2Var.f17574a.f(r2Var.f17575b.f17013a);
    }

    @Override // v0.u2
    /* renamed from: k1, reason: merged with bridge method [inline-methods] */
    public r n() {
        n2();
        return this.f17161t0.f17579f;
    }

    @Override // v0.u2
    public int m() {
        n2();
        if (g()) {
            return this.f17161t0.f17575b.f17015c;
        }
        return -1;
    }

    @Override // v0.u2
    public void o(boolean z8) {
        n2();
        int iP = this.A.p(z8, q());
        j2(z8, iP, i1(z8, iP));
    }

    @Override // v0.u2
    public long p() {
        n2();
        if (!g()) {
            return getCurrentPosition();
        }
        r2 r2Var = this.f17161t0;
        r2Var.f17574a.l(r2Var.f17575b.f17013a, this.f17148n);
        r2 r2Var2 = this.f17161t0;
        return r2Var2.f17576c == -9223372036854775807L ? r2Var2.f17574a.r(x(), this.f17200a).d() : this.f17148n.p() + p2.m0.Y0(this.f17161t0.f17576c);
    }

    @Override // v0.u2
    public int q() {
        n2();
        return this.f17161t0.f17578e;
    }

    @Override // v0.u2
    public long r() {
        n2();
        if (!g()) {
            return e1();
        }
        r2 r2Var = this.f17161t0;
        return r2Var.f17584k.equals(r2Var.f17575b) ? p2.m0.Y0(this.f17161t0.f17590q) : getDuration();
    }

    @Override // v0.u2
    public void stop() {
        n2();
        g2(false);
    }

    @Override // v0.t
    public r1 t() {
        n2();
        return this.R;
    }

    @Override // v0.u2
    public w3 u() {
        n2();
        return this.f17161t0.f17582i.f14922d;
    }

    @Override // v0.u2
    public int w() {
        n2();
        if (g()) {
            return this.f17161t0.f17575b.f17014b;
        }
        return -1;
    }

    @Override // v0.u2
    public int x() {
        n2();
        int iG1 = g1();
        if (iG1 == -1) {
            return 0;
        }
        return iG1;
    }

    @Override // v0.u2
    public int z() {
        n2();
        return this.f17161t0.f17586m;
    }
}
