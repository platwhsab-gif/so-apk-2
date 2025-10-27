package io.flutter.embedding.android;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;

/* loaded from: classes.dex */
public class i extends TextureView implements h5.c {

    /* renamed from: g, reason: collision with root package name */
    private boolean f12387g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f12388h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f12389i;

    /* renamed from: j, reason: collision with root package name */
    private h5.a f12390j;

    /* renamed from: k, reason: collision with root package name */
    private Surface f12391k;

    /* renamed from: l, reason: collision with root package name */
    private final TextureView.SurfaceTextureListener f12392l;

    class a implements TextureView.SurfaceTextureListener {
        a() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i8, int i9) {
            u4.b.e("FlutterTextureView", "SurfaceTextureListener.onSurfaceTextureAvailable()");
            i.this.f12387g = true;
            if (i.this.f12388h) {
                i.this.k();
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            u4.b.e("FlutterTextureView", "SurfaceTextureListener.onSurfaceTextureDestroyed()");
            i.this.f12387g = false;
            if (i.this.f12388h) {
                i.this.l();
            }
            if (i.this.f12391k == null) {
                return true;
            }
            i.this.f12391k.release();
            i.this.f12391k = null;
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i8, int i9) {
            u4.b.e("FlutterTextureView", "SurfaceTextureListener.onSurfaceTextureSizeChanged()");
            if (i.this.f12388h) {
                i.this.j(i8, i9);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }
    }

    public i(Context context) {
        this(context, null);
    }

    public i(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f12387g = false;
        this.f12388h = false;
        this.f12389i = false;
        this.f12392l = new a();
        m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(int i8, int i9) {
        if (this.f12390j == null) {
            throw new IllegalStateException("changeSurfaceSize() should only be called when flutterRenderer is non-null.");
        }
        u4.b.e("FlutterTextureView", "Notifying FlutterRenderer that Android surface size has changed to " + i8 + " x " + i9);
        this.f12390j.w(i8, i9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        if (this.f12390j == null || getSurfaceTexture() == null) {
            throw new IllegalStateException("connectSurfaceToRenderer() should only be called when flutterRenderer and getSurfaceTexture() are non-null.");
        }
        Surface surface = this.f12391k;
        if (surface != null) {
            surface.release();
            this.f12391k = null;
        }
        Surface surface2 = new Surface(getSurfaceTexture());
        this.f12391k = surface2;
        this.f12390j.u(surface2, this.f12389i);
        this.f12389i = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        h5.a aVar = this.f12390j;
        if (aVar == null) {
            throw new IllegalStateException("disconnectSurfaceFromRenderer() should only be called when flutterRenderer is non-null.");
        }
        aVar.v();
        Surface surface = this.f12391k;
        if (surface != null) {
            surface.release();
            this.f12391k = null;
        }
    }

    private void m() {
        setSurfaceTextureListener(this.f12392l);
    }

    @Override // h5.c
    public void a(h5.a aVar) {
        u4.b.e("FlutterTextureView", "Attaching to FlutterRenderer.");
        if (this.f12390j != null) {
            u4.b.e("FlutterTextureView", "Already connected to a FlutterRenderer. Detaching from old one and attaching to new one.");
            this.f12390j.v();
        }
        this.f12390j = aVar;
        this.f12388h = true;
        if (this.f12387g) {
            u4.b.e("FlutterTextureView", "Surface is available for rendering. Connecting FlutterRenderer to Android surface.");
            k();
        }
    }

    @Override // h5.c
    public void b() {
        if (this.f12390j == null) {
            u4.b.f("FlutterTextureView", "detachFromRenderer() invoked when no FlutterRenderer was attached.");
            return;
        }
        if (getWindowToken() != null) {
            u4.b.e("FlutterTextureView", "Disconnecting FlutterRenderer from Android surface.");
            l();
        }
        this.f12390j = null;
        this.f12388h = false;
    }

    @Override // h5.c
    public h5.a getAttachedRenderer() {
        return this.f12390j;
    }

    @Override // h5.c
    public void pause() {
        if (this.f12390j == null) {
            u4.b.f("FlutterTextureView", "pause() invoked when no FlutterRenderer was attached.");
            return;
        }
        this.f12390j = null;
        this.f12389i = true;
        this.f12388h = false;
    }

    public void setRenderSurface(Surface surface) {
        this.f12391k = surface;
    }
}
