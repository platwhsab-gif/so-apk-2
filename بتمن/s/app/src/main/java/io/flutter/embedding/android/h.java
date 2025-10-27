package io.flutter.embedding.android;

import android.content.Context;
import android.graphics.Region;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.SurfaceView;

/* loaded from: classes.dex */
public class h extends SurfaceView implements h5.c {

    /* renamed from: g, reason: collision with root package name */
    private final boolean f12378g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f12379h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f12380i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f12381j;

    /* renamed from: k, reason: collision with root package name */
    private h5.a f12382k;

    /* renamed from: l, reason: collision with root package name */
    private final SurfaceHolder.Callback f12383l;

    /* renamed from: m, reason: collision with root package name */
    private final h5.b f12384m;

    class a implements SurfaceHolder.Callback {
        a() {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i8, int i9, int i10) {
            u4.b.e("FlutterSurfaceView", "SurfaceHolder.Callback.surfaceChanged()");
            if (h.this.f12381j) {
                h.this.i(i9, i10);
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            u4.b.e("FlutterSurfaceView", "SurfaceHolder.Callback.startRenderingToSurface()");
            h.this.f12379h = true;
            if (h.this.f12381j) {
                h.this.j();
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            u4.b.e("FlutterSurfaceView", "SurfaceHolder.Callback.stopRenderingToSurface()");
            h.this.f12379h = false;
            if (h.this.f12381j) {
                h.this.k();
            }
        }
    }

    class b implements h5.b {
        b() {
        }

        @Override // h5.b
        public void b() {
        }

        @Override // h5.b
        public void d() {
            u4.b.e("FlutterSurfaceView", "onFlutterUiDisplayed()");
            h.this.setAlpha(1.0f);
            if (h.this.f12382k != null) {
                h.this.f12382k.q(this);
            }
        }
    }

    private h(Context context, AttributeSet attributeSet, boolean z8) {
        super(context, attributeSet);
        this.f12379h = false;
        this.f12380i = false;
        this.f12381j = false;
        this.f12383l = new a();
        this.f12384m = new b();
        this.f12378g = z8;
        l();
    }

    public h(Context context, boolean z8) {
        this(context, null, z8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(int i8, int i9) {
        if (this.f12382k == null) {
            throw new IllegalStateException("changeSurfaceSize() should only be called when flutterRenderer is non-null.");
        }
        u4.b.e("FlutterSurfaceView", "Notifying FlutterRenderer that Android surface size has changed to " + i8 + " x " + i9);
        this.f12382k.w(i8, i9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        if (this.f12382k == null || getHolder() == null) {
            throw new IllegalStateException("connectSurfaceToRenderer() should only be called when flutterRenderer and getHolder() are non-null.");
        }
        this.f12382k.u(getHolder().getSurface(), this.f12380i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        h5.a aVar = this.f12382k;
        if (aVar == null) {
            throw new IllegalStateException("disconnectSurfaceFromRenderer() should only be called when flutterRenderer is non-null.");
        }
        aVar.v();
    }

    private void l() {
        if (this.f12378g) {
            getHolder().setFormat(-2);
            setZOrderOnTop(true);
        }
        getHolder().addCallback(this.f12383l);
        setAlpha(0.0f);
    }

    @Override // h5.c
    public void a(h5.a aVar) {
        u4.b.e("FlutterSurfaceView", "Attaching to FlutterRenderer.");
        if (this.f12382k != null) {
            u4.b.e("FlutterSurfaceView", "Already connected to a FlutterRenderer. Detaching from old one and attaching to new one.");
            this.f12382k.v();
            this.f12382k.q(this.f12384m);
        }
        this.f12382k = aVar;
        this.f12381j = true;
        aVar.g(this.f12384m);
        if (this.f12379h) {
            u4.b.e("FlutterSurfaceView", "Surface is available for rendering. Connecting FlutterRenderer to Android surface.");
            j();
        }
        this.f12380i = false;
    }

    @Override // h5.c
    public void b() {
        if (this.f12382k == null) {
            u4.b.f("FlutterSurfaceView", "detachFromRenderer() invoked when no FlutterRenderer was attached.");
            return;
        }
        if (getWindowToken() != null) {
            u4.b.e("FlutterSurfaceView", "Disconnecting FlutterRenderer from Android surface.");
            k();
        }
        setAlpha(0.0f);
        this.f12382k.q(this.f12384m);
        this.f12382k = null;
        this.f12381j = false;
    }

    @Override // android.view.SurfaceView, android.view.View
    public boolean gatherTransparentRegion(Region region) {
        if (getAlpha() < 1.0f) {
            return false;
        }
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        region.op(iArr[0], iArr[1], (iArr[0] + getRight()) - getLeft(), (iArr[1] + getBottom()) - getTop(), Region.Op.DIFFERENCE);
        return true;
    }

    @Override // h5.c
    public h5.a getAttachedRenderer() {
        return this.f12382k;
    }

    @Override // h5.c
    public void pause() {
        if (this.f12382k == null) {
            u4.b.f("FlutterSurfaceView", "pause() invoked when no FlutterRenderer was attached.");
            return;
        }
        this.f12382k = null;
        this.f12380i = true;
        this.f12381j = false;
    }
}
