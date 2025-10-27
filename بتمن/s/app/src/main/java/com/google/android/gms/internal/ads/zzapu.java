package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.util.Log;
import com.google.android.gms.common.util.VisibleForTesting;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.concurrent.CountDownLatch;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

@TargetApi(14)
@zzadh
/* loaded from: classes.dex */
public final class zzapu extends Thread implements SurfaceTexture.OnFrameAvailableListener, o5 {
    private static final float[] H = {-1.0f, -1.0f, -1.0f, 1.0f, -1.0f, -1.0f, -1.0f, 1.0f, -1.0f, 1.0f, 1.0f, -1.0f};
    private final Object A;
    private EGL10 B;
    private EGLDisplay C;
    private EGLContext D;
    private EGLSurface E;
    private volatile boolean F;
    private volatile boolean G;

    /* renamed from: g, reason: collision with root package name */
    private final m5 f8213g;

    /* renamed from: h, reason: collision with root package name */
    private final float[] f8214h;

    /* renamed from: i, reason: collision with root package name */
    private final float[] f8215i;

    /* renamed from: j, reason: collision with root package name */
    private final float[] f8216j;

    /* renamed from: k, reason: collision with root package name */
    private final float[] f8217k;

    /* renamed from: l, reason: collision with root package name */
    private final float[] f8218l;

    /* renamed from: m, reason: collision with root package name */
    private final float[] f8219m;

    /* renamed from: n, reason: collision with root package name */
    private final float[] f8220n;

    /* renamed from: o, reason: collision with root package name */
    private float f8221o;

    /* renamed from: p, reason: collision with root package name */
    private float f8222p;

    /* renamed from: q, reason: collision with root package name */
    private float f8223q;

    /* renamed from: r, reason: collision with root package name */
    private int f8224r;

    /* renamed from: s, reason: collision with root package name */
    private int f8225s;

    /* renamed from: t, reason: collision with root package name */
    private SurfaceTexture f8226t;

    /* renamed from: u, reason: collision with root package name */
    private SurfaceTexture f8227u;

    /* renamed from: v, reason: collision with root package name */
    private int f8228v;

    /* renamed from: w, reason: collision with root package name */
    private int f8229w;

    /* renamed from: x, reason: collision with root package name */
    private int f8230x;

    /* renamed from: y, reason: collision with root package name */
    private FloatBuffer f8231y;

    /* renamed from: z, reason: collision with root package name */
    private final CountDownLatch f8232z;

    public zzapu(Context context) {
        super("SphericalVideoProcessor");
        float[] fArr = H;
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(fArr.length << 2).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f8231y = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(fArr).position(0);
        this.f8214h = new float[9];
        this.f8215i = new float[9];
        this.f8216j = new float[9];
        this.f8217k = new float[9];
        this.f8218l = new float[9];
        this.f8219m = new float[9];
        this.f8220n = new float[9];
        this.f8221o = Float.NaN;
        m5 m5Var = new m5(context);
        this.f8213g = m5Var;
        m5Var.c(this);
        this.f8232z = new CountDownLatch(1);
        this.A = new Object();
    }

    private static void c(float[] fArr, float f8) {
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        double d8 = f8;
        fArr[4] = (float) Math.cos(d8);
        fArr[5] = (float) (-Math.sin(d8));
        fArr[6] = 0.0f;
        fArr[7] = (float) Math.sin(d8);
        fArr[8] = (float) Math.cos(d8);
    }

    private static void d(float[] fArr, float[] fArr2, float[] fArr3) {
        fArr[0] = (fArr2[0] * fArr3[0]) + (fArr2[1] * fArr3[3]) + (fArr2[2] * fArr3[6]);
        fArr[1] = (fArr2[0] * fArr3[1]) + (fArr2[1] * fArr3[4]) + (fArr2[2] * fArr3[7]);
        fArr[2] = (fArr2[0] * fArr3[2]) + (fArr2[1] * fArr3[5]) + (fArr2[2] * fArr3[8]);
        fArr[3] = (fArr2[3] * fArr3[0]) + (fArr2[4] * fArr3[3]) + (fArr2[5] * fArr3[6]);
        fArr[4] = (fArr2[3] * fArr3[1]) + (fArr2[4] * fArr3[4]) + (fArr2[5] * fArr3[7]);
        fArr[5] = (fArr2[3] * fArr3[2]) + (fArr2[4] * fArr3[5]) + (fArr2[5] * fArr3[8]);
        fArr[6] = (fArr2[6] * fArr3[0]) + (fArr2[7] * fArr3[3]) + (fArr2[8] * fArr3[6]);
        fArr[7] = (fArr2[6] * fArr3[1]) + (fArr2[7] * fArr3[4]) + (fArr2[8] * fArr3[7]);
        fArr[8] = (fArr2[6] * fArr3[2]) + (fArr2[7] * fArr3[5]) + (fArr2[8] * fArr3[8]);
    }

    private static void f(float[] fArr, float f8) {
        double d8 = f8;
        fArr[0] = (float) Math.cos(d8);
        fArr[1] = (float) (-Math.sin(d8));
        fArr[2] = 0.0f;
        fArr[3] = (float) Math.sin(d8);
        fArr[4] = (float) Math.cos(d8);
        fArr[5] = 0.0f;
        fArr[6] = 0.0f;
        fArr[7] = 0.0f;
        fArr[8] = 1.0f;
    }

    private static int g(int i8, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i8);
        h("createShader");
        if (iGlCreateShader == 0) {
            return iGlCreateShader;
        }
        GLES20.glShaderSource(iGlCreateShader, str);
        h("shaderSource");
        GLES20.glCompileShader(iGlCreateShader);
        h("compileShader");
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        h("getShaderiv");
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Could not compile shader ");
        sb.append(i8);
        sb.append(":");
        Log.e("SphericalVideoRenderer", sb.toString());
        Log.e("SphericalVideoRenderer", GLES20.glGetShaderInfoLog(iGlCreateShader));
        GLES20.glDeleteShader(iGlCreateShader);
        h("deleteShader");
        return 0;
    }

    private static void h(String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError != 0) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 21);
            sb.append(str);
            sb.append(": glError ");
            sb.append(iGlGetError);
            Log.e("SphericalVideoRenderer", sb.toString());
        }
    }

    @VisibleForTesting
    private final boolean l() {
        EGLSurface eGLSurface;
        EGLSurface eGLSurface2 = this.E;
        boolean zEglDestroyContext = false;
        if (eGLSurface2 != null && eGLSurface2 != (eGLSurface = EGL10.EGL_NO_SURFACE)) {
            zEglDestroyContext = this.B.eglDestroySurface(this.C, this.E) | this.B.eglMakeCurrent(this.C, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT) | false;
            this.E = null;
        }
        EGLContext eGLContext = this.D;
        if (eGLContext != null) {
            zEglDestroyContext |= this.B.eglDestroyContext(this.C, eGLContext);
            this.D = null;
        }
        EGLDisplay eGLDisplay = this.C;
        if (eGLDisplay == null) {
            return zEglDestroyContext;
        }
        boolean zEglTerminate = zEglDestroyContext | this.B.eglTerminate(eGLDisplay);
        this.C = null;
        return zEglTerminate;
    }

    @Override // com.google.android.gms.internal.ads.o5
    public final void a() {
        synchronized (this.A) {
            this.A.notifyAll();
        }
    }

    public final void b(SurfaceTexture surfaceTexture, int i8, int i9) {
        this.f8225s = i8;
        this.f8224r = i9;
        this.f8227u = surfaceTexture;
    }

    public final void e(float f8, float f9) {
        float f10;
        float f11;
        float f12;
        int i8 = this.f8225s;
        int i9 = this.f8224r;
        float f13 = f8 * 1.7453293f;
        if (i8 > i9) {
            f10 = f13 / i8;
            f11 = f9 * 1.7453293f;
            f12 = i8;
        } else {
            f10 = f13 / i9;
            f11 = f9 * 1.7453293f;
            f12 = i9;
        }
        this.f8222p -= f10;
        float f14 = this.f8223q - (f11 / f12);
        this.f8223q = f14;
        if (f14 < -1.5707964f) {
            this.f8223q = -1.5707964f;
        }
        if (this.f8223q > 1.5707964f) {
            this.f8223q = 1.5707964f;
        }
    }

    public final void i(int i8, int i9) {
        synchronized (this.A) {
            this.f8225s = i8;
            this.f8224r = i9;
            this.F = true;
            this.A.notifyAll();
        }
    }

    public final void j() {
        synchronized (this.A) {
            this.G = true;
            this.f8227u = null;
            this.A.notifyAll();
        }
    }

    public final SurfaceTexture k() {
        if (this.f8227u == null) {
            return null;
        }
        try {
            this.f8232z.await();
        } catch (InterruptedException unused) {
        }
        return this.f8226t;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f8230x++;
        synchronized (this.A) {
            this.A.notifyAll();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 1020
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzapu.run():void");
    }
}
