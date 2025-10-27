package r2;

import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.opengl.GLSurfaceView;
import android.os.Handler;
import android.view.Surface;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import q2.i;

/* loaded from: classes.dex */
public final class f extends GLSurfaceView {

    /* renamed from: g, reason: collision with root package name */
    private final CopyOnWriteArrayList<a> f16335g;

    /* renamed from: h, reason: collision with root package name */
    private final SensorManager f16336h;

    /* renamed from: i, reason: collision with root package name */
    private final Sensor f16337i;

    /* renamed from: j, reason: collision with root package name */
    private final c f16338j;

    /* renamed from: k, reason: collision with root package name */
    private final Handler f16339k;

    /* renamed from: l, reason: collision with root package name */
    private final d f16340l;

    /* renamed from: m, reason: collision with root package name */
    private SurfaceTexture f16341m;

    /* renamed from: n, reason: collision with root package name */
    private Surface f16342n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f16343o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f16344p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f16345q;

    public interface a {
        void D(Surface surface);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b() {
        Surface surface = this.f16342n;
        if (surface != null) {
            Iterator<a> it = this.f16335g.iterator();
            while (it.hasNext()) {
                it.next().D(surface);
            }
        }
        c(this.f16341m, surface);
        this.f16341m = null;
        this.f16342n = null;
    }

    private static void c(SurfaceTexture surfaceTexture, Surface surface) {
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        if (surface != null) {
            surface.release();
        }
    }

    private void e() {
        boolean z8 = this.f16343o && this.f16344p;
        Sensor sensor = this.f16337i;
        if (sensor == null || z8 == this.f16345q) {
            return;
        }
        if (z8) {
            this.f16336h.registerListener(this.f16338j, sensor, 0);
        } else {
            this.f16336h.unregisterListener(this.f16338j);
        }
        this.f16345q = z8;
    }

    public void d(a aVar) {
        this.f16335g.remove(aVar);
    }

    public r2.a getCameraMotionListener() {
        return this.f16340l;
    }

    public i getVideoFrameMetadataListener() {
        return this.f16340l;
    }

    public Surface getVideoSurface() {
        return this.f16342n;
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f16339k.post(new Runnable() { // from class: r2.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f16334g.b();
            }
        });
    }

    @Override // android.opengl.GLSurfaceView
    public void onPause() {
        this.f16344p = false;
        e();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        super.onResume();
        this.f16344p = true;
        e();
    }

    public void setDefaultStereoMode(int i8) {
        throw null;
    }

    public void setUseSensorRotation(boolean z8) {
        this.f16343o = z8;
        e();
    }
}
