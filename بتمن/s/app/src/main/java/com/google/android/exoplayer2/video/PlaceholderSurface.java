package com.google.android.exoplayer2.video;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import p2.j;
import p2.m;
import p2.r;

/* loaded from: classes.dex */
public final class PlaceholderSurface extends Surface {

    /* renamed from: j, reason: collision with root package name */
    private static int f4870j;

    /* renamed from: k, reason: collision with root package name */
    private static boolean f4871k;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f4872g;

    /* renamed from: h, reason: collision with root package name */
    private final b f4873h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f4874i;

    private static class b extends HandlerThread implements Handler.Callback {

        /* renamed from: g, reason: collision with root package name */
        private j f4875g;

        /* renamed from: h, reason: collision with root package name */
        private Handler f4876h;

        /* renamed from: i, reason: collision with root package name */
        private Error f4877i;

        /* renamed from: j, reason: collision with root package name */
        private RuntimeException f4878j;

        /* renamed from: k, reason: collision with root package name */
        private PlaceholderSurface f4879k;

        public b() {
            super("ExoPlayer:PlaceholderSurface");
        }

        private void b(int i8) {
            p2.a.e(this.f4875g);
            this.f4875g.h(i8);
            this.f4879k = new PlaceholderSurface(this, this.f4875g.g(), i8 != 0);
        }

        private void d() {
            p2.a.e(this.f4875g);
            this.f4875g.i();
        }

        public PlaceholderSurface a(int i8) {
            boolean z8;
            start();
            this.f4876h = new Handler(getLooper(), this);
            this.f4875g = new j(this.f4876h);
            synchronized (this) {
                z8 = false;
                this.f4876h.obtainMessage(1, i8, 0).sendToTarget();
                while (this.f4879k == null && this.f4878j == null && this.f4877i == null) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                        z8 = true;
                    }
                }
            }
            if (z8) {
                Thread.currentThread().interrupt();
            }
            RuntimeException runtimeException = this.f4878j;
            if (runtimeException != null) {
                throw runtimeException;
            }
            Error error = this.f4877i;
            if (error == null) {
                return (PlaceholderSurface) p2.a.e(this.f4879k);
            }
            throw error;
        }

        public void c() {
            p2.a.e(this.f4876h);
            this.f4876h.sendEmptyMessage(2);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i8 = message.what;
            try {
                if (i8 != 1) {
                    if (i8 != 2) {
                        return true;
                    }
                    try {
                        d();
                    } finally {
                        try {
                            return true;
                        } finally {
                        }
                    }
                    return true;
                }
                try {
                    b(message.arg1);
                    synchronized (this) {
                        notify();
                    }
                } catch (Error e8) {
                    r.d("PlaceholderSurface", "Failed to initialize placeholder surface", e8);
                    this.f4877i = e8;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e9) {
                    r.d("PlaceholderSurface", "Failed to initialize placeholder surface", e9);
                    this.f4878j = e9;
                    synchronized (this) {
                        notify();
                    }
                }
                return true;
            } catch (Throwable th) {
                synchronized (this) {
                    notify();
                    throw th;
                }
            }
        }
    }

    private PlaceholderSurface(b bVar, SurfaceTexture surfaceTexture, boolean z8) {
        super(surfaceTexture);
        this.f4873h = bVar;
        this.f4872g = z8;
    }

    private static int a(Context context) {
        if (m.b(context)) {
            return m.c() ? 1 : 2;
        }
        return 0;
    }

    public static synchronized boolean b(Context context) {
        if (!f4871k) {
            f4870j = a(context);
            f4871k = true;
        }
        return f4870j != 0;
    }

    public static PlaceholderSurface c(Context context, boolean z8) {
        p2.a.f(!z8 || b(context));
        return new b().a(z8 ? f4870j : 0);
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        synchronized (this.f4873h) {
            if (!this.f4874i) {
                this.f4873h.c();
                this.f4874i = true;
            }
        }
    }
}
