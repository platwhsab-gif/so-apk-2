package h5;

import android.annotation.TargetApi;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Handler;
import android.view.Surface;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.embedding.engine.renderer.SurfaceTextureWrapper;
import io.flutter.view.d;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;

@TargetApi(16)
/* loaded from: classes.dex */
public class a implements io.flutter.view.d {

    /* renamed from: a, reason: collision with root package name */
    private final FlutterJNI f11981a;

    /* renamed from: c, reason: collision with root package name */
    private Surface f11983c;

    /* renamed from: g, reason: collision with root package name */
    private final h5.b f11987g;

    /* renamed from: b, reason: collision with root package name */
    private final AtomicLong f11982b = new AtomicLong(0);

    /* renamed from: d, reason: collision with root package name */
    private boolean f11984d = false;

    /* renamed from: e, reason: collision with root package name */
    private Handler f11985e = new Handler();

    /* renamed from: f, reason: collision with root package name */
    private final Set<WeakReference<d.b>> f11986f = new HashSet();

    /* renamed from: h5.a$a, reason: collision with other inner class name */
    class C0124a implements h5.b {
        C0124a() {
        }

        @Override // h5.b
        public void b() {
            a.this.f11984d = false;
        }

        @Override // h5.b
        public void d() {
            a.this.f11984d = true;
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final Rect f11989a;

        /* renamed from: b, reason: collision with root package name */
        public final d f11990b;

        /* renamed from: c, reason: collision with root package name */
        public final c f11991c;

        public b(Rect rect, d dVar) {
            this.f11989a = rect;
            this.f11990b = dVar;
            this.f11991c = c.UNKNOWN;
        }

        public b(Rect rect, d dVar, c cVar) {
            this.f11989a = rect;
            this.f11990b = dVar;
            this.f11991c = cVar;
        }
    }

    public enum c {
        UNKNOWN(0),
        POSTURE_FLAT(1),
        POSTURE_HALF_OPENED(2);

        public final int encodedValue;

        c(int i8) {
            this.encodedValue = i8;
        }
    }

    public enum d {
        UNKNOWN(0),
        FOLD(1),
        HINGE(2),
        CUTOUT(3);

        public final int encodedValue;

        d(int i8) {
            this.encodedValue = i8;
        }
    }

    static final class e implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        private final long f11992g;

        /* renamed from: h, reason: collision with root package name */
        private final FlutterJNI f11993h;

        e(long j8, FlutterJNI flutterJNI) {
            this.f11992g = j8;
            this.f11993h = flutterJNI;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f11993h.isAttached()) {
                u4.b.e("FlutterRenderer", "Releasing a SurfaceTexture (" + this.f11992g + ").");
                this.f11993h.unregisterTexture(this.f11992g);
            }
        }
    }

    final class f implements d.c, d.b {

        /* renamed from: a, reason: collision with root package name */
        private final long f11994a;

        /* renamed from: b, reason: collision with root package name */
        private final SurfaceTextureWrapper f11995b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f11996c;

        /* renamed from: d, reason: collision with root package name */
        private d.b f11997d;

        /* renamed from: e, reason: collision with root package name */
        private d.a f11998e;

        /* renamed from: f, reason: collision with root package name */
        private final Runnable f11999f;

        /* renamed from: g, reason: collision with root package name */
        private SurfaceTexture.OnFrameAvailableListener f12000g;

        /* renamed from: h5.a$f$a, reason: collision with other inner class name */
        class RunnableC0125a implements Runnable {
            RunnableC0125a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (f.this.f11998e != null) {
                    f.this.f11998e.a();
                }
            }
        }

        class b implements SurfaceTexture.OnFrameAvailableListener {
            b() {
            }

            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public void onFrameAvailable(SurfaceTexture surfaceTexture) {
                if (f.this.f11996c || !a.this.f11981a.isAttached()) {
                    return;
                }
                f fVar = f.this;
                a.this.m(fVar.f11994a);
            }
        }

        f(long j8, SurfaceTexture surfaceTexture) {
            RunnableC0125a runnableC0125a = new RunnableC0125a();
            this.f11999f = runnableC0125a;
            this.f12000g = new b();
            this.f11994a = j8;
            this.f11995b = new SurfaceTextureWrapper(surfaceTexture, runnableC0125a);
            if (Build.VERSION.SDK_INT >= 21) {
                c().setOnFrameAvailableListener(this.f12000g, new Handler());
            } else {
                c().setOnFrameAvailableListener(this.f12000g);
            }
        }

        private void i() {
            a.this.r(this);
        }

        @Override // io.flutter.view.d.c
        public void a() {
            if (this.f11996c) {
                return;
            }
            u4.b.e("FlutterRenderer", "Releasing a SurfaceTexture (" + this.f11994a + ").");
            this.f11995b.release();
            a.this.y(this.f11994a);
            i();
            this.f11996c = true;
        }

        @Override // io.flutter.view.d.c
        public void b(d.b bVar) {
            this.f11997d = bVar;
        }

        @Override // io.flutter.view.d.c
        public SurfaceTexture c() {
            return this.f11995b.surfaceTexture();
        }

        @Override // io.flutter.view.d.c
        public long d() {
            return this.f11994a;
        }

        @Override // io.flutter.view.d.c
        public void e(d.a aVar) {
            this.f11998e = aVar;
        }

        protected void finalize() throws Throwable {
            try {
                if (this.f11996c) {
                    return;
                }
                a.this.f11985e.post(new e(this.f11994a, a.this.f11981a));
            } finally {
                super.finalize();
            }
        }

        public SurfaceTextureWrapper j() {
            return this.f11995b;
        }

        @Override // io.flutter.view.d.b
        public void onTrimMemory(int i8) {
            d.b bVar = this.f11997d;
            if (bVar != null) {
                bVar.onTrimMemory(i8);
            }
        }
    }

    public static final class g {

        /* renamed from: a, reason: collision with root package name */
        public float f12004a = 1.0f;

        /* renamed from: b, reason: collision with root package name */
        public int f12005b = 0;

        /* renamed from: c, reason: collision with root package name */
        public int f12006c = 0;

        /* renamed from: d, reason: collision with root package name */
        public int f12007d = 0;

        /* renamed from: e, reason: collision with root package name */
        public int f12008e = 0;

        /* renamed from: f, reason: collision with root package name */
        public int f12009f = 0;

        /* renamed from: g, reason: collision with root package name */
        public int f12010g = 0;

        /* renamed from: h, reason: collision with root package name */
        public int f12011h = 0;

        /* renamed from: i, reason: collision with root package name */
        public int f12012i = 0;

        /* renamed from: j, reason: collision with root package name */
        public int f12013j = 0;

        /* renamed from: k, reason: collision with root package name */
        public int f12014k = 0;

        /* renamed from: l, reason: collision with root package name */
        public int f12015l = 0;

        /* renamed from: m, reason: collision with root package name */
        public int f12016m = 0;

        /* renamed from: n, reason: collision with root package name */
        public int f12017n = 0;

        /* renamed from: o, reason: collision with root package name */
        public int f12018o = 0;

        /* renamed from: p, reason: collision with root package name */
        public int f12019p = -1;

        /* renamed from: q, reason: collision with root package name */
        public List<b> f12020q = new ArrayList();

        boolean a() {
            return this.f12005b > 0 && this.f12006c > 0 && this.f12004a > 0.0f;
        }
    }

    public a(FlutterJNI flutterJNI) {
        C0124a c0124a = new C0124a();
        this.f11987g = c0124a;
        this.f11981a = flutterJNI;
        flutterJNI.addIsDisplayingFlutterUiListener(c0124a);
    }

    private void i() {
        Iterator<WeakReference<d.b>> it = this.f11986f.iterator();
        while (it.hasNext()) {
            if (it.next().get() == null) {
                it.remove();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(long j8) {
        this.f11981a.markTextureFrameAvailable(j8);
    }

    private void p(long j8, SurfaceTextureWrapper surfaceTextureWrapper) {
        this.f11981a.registerTexture(j8, surfaceTextureWrapper);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y(long j8) {
        this.f11981a.unregisterTexture(j8);
    }

    @Override // io.flutter.view.d
    public d.c a() {
        u4.b.e("FlutterRenderer", "Creating a SurfaceTexture.");
        return o(new SurfaceTexture(0));
    }

    public void g(h5.b bVar) {
        this.f11981a.addIsDisplayingFlutterUiListener(bVar);
        if (this.f11984d) {
            bVar.d();
        }
    }

    void h(d.b bVar) {
        i();
        this.f11986f.add(new WeakReference<>(bVar));
    }

    public void j(ByteBuffer byteBuffer, int i8) {
        this.f11981a.dispatchPointerDataPacket(byteBuffer, i8);
    }

    public boolean k() {
        return this.f11984d;
    }

    public boolean l() {
        return this.f11981a.getIsSoftwareRenderingEnabled();
    }

    public void n(int i8) {
        Iterator<WeakReference<d.b>> it = this.f11986f.iterator();
        while (it.hasNext()) {
            d.b bVar = it.next().get();
            if (bVar != null) {
                bVar.onTrimMemory(i8);
            } else {
                it.remove();
            }
        }
    }

    public d.c o(SurfaceTexture surfaceTexture) {
        surfaceTexture.detachFromGLContext();
        f fVar = new f(this.f11982b.getAndIncrement(), surfaceTexture);
        u4.b.e("FlutterRenderer", "New SurfaceTexture ID: " + fVar.d());
        p(fVar.d(), fVar.j());
        h(fVar);
        return fVar;
    }

    public void q(h5.b bVar) {
        this.f11981a.removeIsDisplayingFlutterUiListener(bVar);
    }

    void r(d.b bVar) {
        for (WeakReference<d.b> weakReference : this.f11986f) {
            if (weakReference.get() == bVar) {
                this.f11986f.remove(weakReference);
                return;
            }
        }
    }

    public void s(boolean z8) {
        this.f11981a.setSemanticsEnabled(z8);
    }

    public void t(g gVar) {
        if (gVar.a()) {
            u4.b.e("FlutterRenderer", "Setting viewport metrics\nSize: " + gVar.f12005b + " x " + gVar.f12006c + "\nPadding - L: " + gVar.f12010g + ", T: " + gVar.f12007d + ", R: " + gVar.f12008e + ", B: " + gVar.f12009f + "\nInsets - L: " + gVar.f12014k + ", T: " + gVar.f12011h + ", R: " + gVar.f12012i + ", B: " + gVar.f12013j + "\nSystem Gesture Insets - L: " + gVar.f12018o + ", T: " + gVar.f12015l + ", R: " + gVar.f12016m + ", B: " + gVar.f12016m + "\nDisplay Features: " + gVar.f12020q.size());
            int[] iArr = new int[gVar.f12020q.size() * 4];
            int[] iArr2 = new int[gVar.f12020q.size()];
            int[] iArr3 = new int[gVar.f12020q.size()];
            for (int i8 = 0; i8 < gVar.f12020q.size(); i8++) {
                b bVar = gVar.f12020q.get(i8);
                int i9 = i8 * 4;
                Rect rect = bVar.f11989a;
                iArr[i9] = rect.left;
                iArr[i9 + 1] = rect.top;
                iArr[i9 + 2] = rect.right;
                iArr[i9 + 3] = rect.bottom;
                iArr2[i8] = bVar.f11990b.encodedValue;
                iArr3[i8] = bVar.f11991c.encodedValue;
            }
            this.f11981a.setViewportMetrics(gVar.f12004a, gVar.f12005b, gVar.f12006c, gVar.f12007d, gVar.f12008e, gVar.f12009f, gVar.f12010g, gVar.f12011h, gVar.f12012i, gVar.f12013j, gVar.f12014k, gVar.f12015l, gVar.f12016m, gVar.f12017n, gVar.f12018o, gVar.f12019p, iArr, iArr2, iArr3);
        }
    }

    public void u(Surface surface, boolean z8) {
        if (this.f11983c != null && !z8) {
            v();
        }
        this.f11983c = surface;
        this.f11981a.onSurfaceCreated(surface);
    }

    public void v() {
        this.f11981a.onSurfaceDestroyed();
        this.f11983c = null;
        if (this.f11984d) {
            this.f11987g.b();
        }
        this.f11984d = false;
    }

    public void w(int i8, int i9) {
        this.f11981a.onSurfaceChanged(i8, i9);
    }

    public void x(Surface surface) {
        this.f11983c = surface;
        this.f11981a.onSurfaceWindowChanged(surface);
    }
}
