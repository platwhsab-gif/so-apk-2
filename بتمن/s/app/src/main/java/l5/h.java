package l5;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import io.flutter.view.d;
import java.util.concurrent.atomic.AtomicLong;

@TargetApi(23)
/* loaded from: classes.dex */
class h extends FrameLayout {

    /* renamed from: g, reason: collision with root package name */
    private int f14354g;

    /* renamed from: h, reason: collision with root package name */
    private int f14355h;

    /* renamed from: i, reason: collision with root package name */
    private int f14356i;

    /* renamed from: j, reason: collision with root package name */
    private int f14357j;

    /* renamed from: k, reason: collision with root package name */
    private int f14358k;

    /* renamed from: l, reason: collision with root package name */
    private int f14359l;

    /* renamed from: m, reason: collision with root package name */
    private SurfaceTexture f14360m;

    /* renamed from: n, reason: collision with root package name */
    private Surface f14361n;

    /* renamed from: o, reason: collision with root package name */
    private io.flutter.embedding.android.a f14362o;

    /* renamed from: p, reason: collision with root package name */
    ViewTreeObserver.OnGlobalFocusChangeListener f14363p;

    /* renamed from: q, reason: collision with root package name */
    private final AtomicLong f14364q;

    /* renamed from: r, reason: collision with root package name */
    private final d.a f14365r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f14366s;

    /* renamed from: t, reason: collision with root package name */
    private final d.b f14367t;

    class a implements d.a {
        a() {
        }

        @Override // io.flutter.view.d.a
        public void a() {
            if (Build.VERSION.SDK_INT == 29) {
                h.this.f14364q.decrementAndGet();
            }
        }
    }

    class b implements d.b {
        b() {
        }

        @Override // io.flutter.view.d.b
        public void onTrimMemory(int i8) {
            if (i8 != 80 || Build.VERSION.SDK_INT < 29) {
                return;
            }
            h.this.f14366s = true;
        }
    }

    class c implements ViewTreeObserver.OnGlobalFocusChangeListener {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ View.OnFocusChangeListener f14370g;

        c(View.OnFocusChangeListener onFocusChangeListener) {
            this.f14370g = onFocusChangeListener;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
        public void onGlobalFocusChanged(View view, View view2) {
            View.OnFocusChangeListener onFocusChangeListener = this.f14370g;
            h hVar = h.this;
            onFocusChangeListener.onFocusChange(hVar, u5.e.a(hVar));
        }
    }

    public h(Context context) {
        super(context);
        this.f14364q = new AtomicLong(0L);
        this.f14365r = new a();
        this.f14366s = false;
        this.f14367t = new b();
        setWillNotDraw(false);
    }

    public h(Context context, d.c cVar) {
        this(context);
        cVar.e(this.f14365r);
        cVar.b(this.f14367t);
        l(cVar.c());
    }

    private void f() {
        if (Build.VERSION.SDK_INT == 29) {
            this.f14364q.incrementAndGet();
        }
    }

    private void g() {
        if (this.f14366s) {
            Surface surface = this.f14361n;
            if (surface != null) {
                surface.release();
            }
            this.f14361n = c(this.f14360m);
            this.f14366s = false;
        }
    }

    private boolean n() {
        return Build.VERSION.SDK_INT != 29 || this.f14364q.get() <= 0;
    }

    protected Surface c(SurfaceTexture surfaceTexture) {
        return new Surface(surfaceTexture);
    }

    public int d() {
        return this.f14359l;
    }

    @Override // android.view.View
    @SuppressLint({"NewApi"})
    public void draw(Canvas canvas) {
        String str;
        Surface surface = this.f14361n;
        if (surface == null) {
            super.draw(canvas);
            str = "Platform view cannot be composed without a surface.";
        } else if (surface.isValid()) {
            SurfaceTexture surfaceTexture = this.f14360m;
            if (surfaceTexture != null && !surfaceTexture.isReleased()) {
                if (!n()) {
                    invalidate();
                    return;
                }
                g();
                Canvas canvasLockHardwareCanvas = this.f14361n.lockHardwareCanvas();
                try {
                    if (Build.VERSION.SDK_INT >= 29) {
                        canvasLockHardwareCanvas.drawColor(0, BlendMode.CLEAR);
                    } else {
                        canvasLockHardwareCanvas.drawColor(0);
                    }
                    super.draw(canvasLockHardwareCanvas);
                    f();
                    return;
                } finally {
                    this.f14361n.unlockCanvasAndPost(canvasLockHardwareCanvas);
                }
            }
            str = "Invalid texture. The platform view cannot be displayed.";
        } else {
            str = "Invalid surface. The platform view cannot be displayed.";
        }
        u4.b.b("PlatformViewWrapper", str);
    }

    public int e() {
        return this.f14358k;
    }

    public void h() {
        this.f14360m = null;
        Surface surface = this.f14361n;
        if (surface != null) {
            surface.release();
            this.f14361n = null;
        }
    }

    public void i(int i8, int i9) {
        this.f14358k = i8;
        this.f14359l = i9;
        SurfaceTexture surfaceTexture = this.f14360m;
        if (surfaceTexture != null) {
            surfaceTexture.setDefaultBufferSize(i8, i9);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        invalidate();
        return super.invalidateChildInParent(iArr, rect);
    }

    public void j(FrameLayout.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        this.f14356i = layoutParams.leftMargin;
        this.f14357j = layoutParams.topMargin;
    }

    public void k(View.OnFocusChangeListener onFocusChangeListener) {
        o();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive() && this.f14363p == null) {
            c cVar = new c(onFocusChangeListener);
            this.f14363p = cVar;
            viewTreeObserver.addOnGlobalFocusChangeListener(cVar);
        }
    }

    @SuppressLint({"NewApi"})
    public void l(SurfaceTexture surfaceTexture) {
        int i8;
        int i9 = Build.VERSION.SDK_INT;
        if (i9 < 23) {
            u4.b.b("PlatformViewWrapper", "Platform views cannot be displayed below API level 23. You can prevent this issue by setting `minSdkVersion: 23` in build.gradle.");
            return;
        }
        this.f14360m = surfaceTexture;
        int i10 = this.f14358k;
        if (i10 > 0 && (i8 = this.f14359l) > 0) {
            surfaceTexture.setDefaultBufferSize(i10, i8);
        }
        Surface surface = this.f14361n;
        if (surface != null) {
            surface.release();
        }
        Surface surfaceC = c(surfaceTexture);
        this.f14361n = surfaceC;
        Canvas canvasLockHardwareCanvas = surfaceC.lockHardwareCanvas();
        try {
            if (i9 >= 29) {
                canvasLockHardwareCanvas.drawColor(0, BlendMode.CLEAR);
            } else {
                canvasLockHardwareCanvas.drawColor(0);
            }
            f();
        } finally {
            this.f14361n.unlockCanvasAndPost(canvasLockHardwareCanvas);
        }
    }

    public void m(io.flutter.embedding.android.a aVar) {
        this.f14362o = aVar;
    }

    public void o() {
        ViewTreeObserver.OnGlobalFocusChangeListener onGlobalFocusChangeListener;
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (!viewTreeObserver.isAlive() || (onGlobalFocusChangeListener = this.f14363p) == null) {
            return;
        }
        this.f14363p = null;
        viewTreeObserver.removeOnGlobalFocusChangeListener(onGlobalFocusChangeListener);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    @SuppressLint({"NewApi"})
    public void onDescendantInvalidated(View view, View view2) {
        super.onDescendantInvalidated(view, view2);
        invalidate();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i8;
        float f8;
        if (this.f14362o == null) {
            return super.onTouchEvent(motionEvent);
        }
        Matrix matrix = new Matrix();
        int action = motionEvent.getAction();
        if (action == 0) {
            int i9 = this.f14356i;
            this.f14354g = i9;
            i8 = this.f14357j;
            this.f14355h = i8;
            f8 = i9;
        } else {
            if (action == 2) {
                matrix.postTranslate(this.f14354g, this.f14355h);
                this.f14354g = this.f14356i;
                this.f14355h = this.f14357j;
                return this.f14362o.f(motionEvent, matrix);
            }
            f8 = this.f14356i;
            i8 = this.f14357j;
        }
        matrix.postTranslate(f8, i8);
        return this.f14362o.f(motionEvent, matrix);
    }
}
