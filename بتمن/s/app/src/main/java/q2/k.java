package q2;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer;
import android.view.Display;
import android.view.Surface;
import android.view.WindowManager;
import com.google.android.exoplayer2.video.PlaceholderSurface;
import p2.m0;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    private final q2.e f16047a = new q2.e();

    /* renamed from: b, reason: collision with root package name */
    private final b f16048b;

    /* renamed from: c, reason: collision with root package name */
    private final e f16049c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f16050d;

    /* renamed from: e, reason: collision with root package name */
    private Surface f16051e;

    /* renamed from: f, reason: collision with root package name */
    private float f16052f;

    /* renamed from: g, reason: collision with root package name */
    private float f16053g;

    /* renamed from: h, reason: collision with root package name */
    private float f16054h;

    /* renamed from: i, reason: collision with root package name */
    private float f16055i;

    /* renamed from: j, reason: collision with root package name */
    private int f16056j;

    /* renamed from: k, reason: collision with root package name */
    private long f16057k;

    /* renamed from: l, reason: collision with root package name */
    private long f16058l;

    /* renamed from: m, reason: collision with root package name */
    private long f16059m;

    /* renamed from: n, reason: collision with root package name */
    private long f16060n;

    /* renamed from: o, reason: collision with root package name */
    private long f16061o;

    /* renamed from: p, reason: collision with root package name */
    private long f16062p;

    /* renamed from: q, reason: collision with root package name */
    private long f16063q;

    private static final class a {
        public static void a(Surface surface, float f8) {
            try {
                surface.setFrameRate(f8, f8 == 0.0f ? 0 : 1);
            } catch (IllegalStateException e8) {
                p2.r.d("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    interface b {

        public interface a {
            void a(Display display);
        }

        void a(a aVar);

        void b();
    }

    private static final class c implements b {

        /* renamed from: a, reason: collision with root package name */
        private final WindowManager f16064a;

        private c(WindowManager windowManager) {
            this.f16064a = windowManager;
        }

        public static b c(Context context) {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (windowManager != null) {
                return new c(windowManager);
            }
            return null;
        }

        @Override // q2.k.b
        public void a(b.a aVar) {
            aVar.a(this.f16064a.getDefaultDisplay());
        }

        @Override // q2.k.b
        public void b() {
        }
    }

    private static final class d implements b, DisplayManager.DisplayListener {

        /* renamed from: a, reason: collision with root package name */
        private final DisplayManager f16065a;

        /* renamed from: b, reason: collision with root package name */
        private b.a f16066b;

        private d(DisplayManager displayManager) {
            this.f16065a = displayManager;
        }

        private Display c() {
            return this.f16065a.getDisplay(0);
        }

        public static b d(Context context) {
            DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
            if (displayManager != null) {
                return new d(displayManager);
            }
            return null;
        }

        @Override // q2.k.b
        public void a(b.a aVar) {
            this.f16066b = aVar;
            this.f16065a.registerDisplayListener(this, m0.w());
            aVar.a(c());
        }

        @Override // q2.k.b
        public void b() {
            this.f16065a.unregisterDisplayListener(this);
            this.f16066b = null;
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i8) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i8) {
            b.a aVar = this.f16066b;
            if (aVar == null || i8 != 0) {
                return;
            }
            aVar.a(c());
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i8) {
        }
    }

    private static final class e implements Choreographer.FrameCallback, Handler.Callback {

        /* renamed from: l, reason: collision with root package name */
        private static final e f16067l = new e();

        /* renamed from: g, reason: collision with root package name */
        public volatile long f16068g = -9223372036854775807L;

        /* renamed from: h, reason: collision with root package name */
        private final Handler f16069h;

        /* renamed from: i, reason: collision with root package name */
        private final HandlerThread f16070i;

        /* renamed from: j, reason: collision with root package name */
        private Choreographer f16071j;

        /* renamed from: k, reason: collision with root package name */
        private int f16072k;

        private e() {
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
            this.f16070i = handlerThread;
            handlerThread.start();
            Handler handlerV = m0.v(handlerThread.getLooper(), this);
            this.f16069h = handlerV;
            handlerV.sendEmptyMessage(0);
        }

        private void b() {
            Choreographer choreographer = this.f16071j;
            if (choreographer != null) {
                int i8 = this.f16072k + 1;
                this.f16072k = i8;
                if (i8 == 1) {
                    choreographer.postFrameCallback(this);
                }
            }
        }

        private void c() {
            try {
                this.f16071j = Choreographer.getInstance();
            } catch (RuntimeException e8) {
                p2.r.j("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e8);
            }
        }

        public static e d() {
            return f16067l;
        }

        private void f() {
            Choreographer choreographer = this.f16071j;
            if (choreographer != null) {
                int i8 = this.f16072k - 1;
                this.f16072k = i8;
                if (i8 == 0) {
                    choreographer.removeFrameCallback(this);
                    this.f16068g = -9223372036854775807L;
                }
            }
        }

        public void a() {
            this.f16069h.sendEmptyMessage(1);
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j8) {
            this.f16068g = j8;
            ((Choreographer) p2.a.e(this.f16071j)).postFrameCallbackDelayed(this, 500L);
        }

        public void e() {
            this.f16069h.sendEmptyMessage(2);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i8 = message.what;
            if (i8 == 0) {
                c();
                return true;
            }
            if (i8 == 1) {
                b();
                return true;
            }
            if (i8 != 2) {
                return false;
            }
            f();
            return true;
        }
    }

    public k(Context context) {
        b bVarF = f(context);
        this.f16048b = bVarF;
        this.f16049c = bVarF != null ? e.d() : null;
        this.f16057k = -9223372036854775807L;
        this.f16058l = -9223372036854775807L;
        this.f16052f = -1.0f;
        this.f16055i = 1.0f;
        this.f16056j = 0;
    }

    private static boolean c(long j8, long j9) {
        return Math.abs(j8 - j9) <= 20000000;
    }

    private void d() {
        Surface surface;
        if (m0.f15859a < 30 || (surface = this.f16051e) == null || this.f16056j == Integer.MIN_VALUE || this.f16054h == 0.0f) {
            return;
        }
        this.f16054h = 0.0f;
        a.a(surface, 0.0f);
    }

    private static long e(long j8, long j9, long j10) {
        long j11;
        long j12 = j9 + (((j8 - j9) / j10) * j10);
        if (j8 <= j12) {
            j11 = j12 - j10;
        } else {
            j12 = j10 + j12;
            j11 = j12;
        }
        return j12 - j8 < j8 - j11 ? j12 : j11;
    }

    private static b f(Context context) {
        if (context == null) {
            return null;
        }
        Context applicationContext = context.getApplicationContext();
        b bVarD = m0.f15859a >= 17 ? d.d(applicationContext) : null;
        return bVarD == null ? c.c(applicationContext) : bVarD;
    }

    private void n() {
        this.f16059m = 0L;
        this.f16062p = -1L;
        this.f16060n = -1L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(Display display) {
        long j8;
        if (display != null) {
            double refreshRate = display.getRefreshRate();
            Double.isNaN(refreshRate);
            long j9 = (long) (1.0E9d / refreshRate);
            this.f16057k = j9;
            j8 = (j9 * 80) / 100;
        } else {
            p2.r.i("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            j8 = -9223372036854775807L;
            this.f16057k = -9223372036854775807L;
        }
        this.f16058l = j8;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void q() {
        /*
            r8 = this;
            int r0 = p2.m0.f15859a
            r1 = 30
            if (r0 < r1) goto L75
            android.view.Surface r0 = r8.f16051e
            if (r0 != 0) goto Lc
            goto L75
        Lc:
            q2.e r0 = r8.f16047a
            boolean r0 = r0.e()
            if (r0 == 0) goto L1b
            q2.e r0 = r8.f16047a
            float r0 = r0.b()
            goto L1d
        L1b:
            float r0 = r8.f16052f
        L1d:
            float r2 = r8.f16053g
            int r3 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r3 != 0) goto L24
            return
        L24:
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            r4 = 0
            r5 = 1
            int r6 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r6 == 0) goto L61
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 == 0) goto L61
            q2.e r1 = r8.f16047a
            boolean r1 = r1.e()
            if (r1 == 0) goto L49
            q2.e r1 = r8.f16047a
            long r1 = r1.d()
            r6 = 5000000000(0x12a05f200, double:2.470328229E-314)
            int r3 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r3 < 0) goto L49
            r1 = 1
            goto L4a
        L49:
            r1 = 0
        L4a:
            if (r1 == 0) goto L50
            r1 = 1017370378(0x3ca3d70a, float:0.02)
            goto L52
        L50:
            r1 = 1065353216(0x3f800000, float:1.0)
        L52:
            float r2 = r8.f16053g
            float r2 = r0 - r2
            float r2 = java.lang.Math.abs(r2)
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r1 < 0) goto L5f
            goto L6e
        L5f:
            r5 = 0
            goto L6e
        L61:
            int r2 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r2 == 0) goto L66
            goto L6e
        L66:
            q2.e r2 = r8.f16047a
            int r2 = r2.c()
            if (r2 < r1) goto L5f
        L6e:
            if (r5 == 0) goto L75
            r8.f16053g = r0
            r8.r(r4)
        L75:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: q2.k.q():void");
    }

    private void r(boolean z8) {
        Surface surface;
        if (m0.f15859a < 30 || (surface = this.f16051e) == null || this.f16056j == Integer.MIN_VALUE) {
            return;
        }
        float f8 = 0.0f;
        if (this.f16050d) {
            float f9 = this.f16053g;
            if (f9 != -1.0f) {
                f8 = this.f16055i * f9;
            }
        }
        if (z8 || this.f16054h != f8) {
            this.f16054h = f8;
            a.a(surface, f8);
        }
    }

    public long b(long j8) {
        long j9;
        if (this.f16062p == -1 || !this.f16047a.e()) {
            j9 = j8;
        } else {
            long jA = this.f16063q + ((long) ((this.f16047a.a() * (this.f16059m - this.f16062p)) / this.f16055i));
            if (c(j8, jA)) {
                j9 = jA;
            } else {
                n();
                j9 = j8;
            }
        }
        this.f16060n = this.f16059m;
        this.f16061o = j9;
        e eVar = this.f16049c;
        if (eVar == null || this.f16057k == -9223372036854775807L) {
            return j9;
        }
        long j10 = eVar.f16068g;
        return j10 == -9223372036854775807L ? j9 : e(j9, j10, this.f16057k) - this.f16058l;
    }

    public void g(float f8) {
        this.f16052f = f8;
        this.f16047a.g();
        q();
    }

    public void h(long j8) {
        long j9 = this.f16060n;
        if (j9 != -1) {
            this.f16062p = j9;
            this.f16063q = this.f16061o;
        }
        this.f16059m++;
        this.f16047a.f(j8 * 1000);
        q();
    }

    public void i(float f8) {
        this.f16055i = f8;
        n();
        r(false);
    }

    public void j() {
        n();
    }

    public void k() {
        this.f16050d = true;
        n();
        if (this.f16048b != null) {
            ((e) p2.a.e(this.f16049c)).a();
            this.f16048b.a(new b.a() { // from class: q2.j
                @Override // q2.k.b.a
                public final void a(Display display) {
                    this.f16046a.p(display);
                }
            });
        }
        r(false);
    }

    public void l() {
        this.f16050d = false;
        b bVar = this.f16048b;
        if (bVar != null) {
            bVar.b();
            ((e) p2.a.e(this.f16049c)).e();
        }
        d();
    }

    public void m(Surface surface) {
        if (surface instanceof PlaceholderSurface) {
            surface = null;
        }
        if (this.f16051e == surface) {
            return;
        }
        d();
        this.f16051e = surface;
        r(true);
    }

    public void o(int i8) {
        if (this.f16056j == i8) {
            return;
        }
        this.f16056j = i8;
        r(true);
    }
}
