package m1;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import java.nio.ByteBuffer;
import m1.b;
import m1.l;
import p2.j0;

/* loaded from: classes.dex */
final class b implements l {

    /* renamed from: a, reason: collision with root package name */
    private final MediaCodec f14489a;

    /* renamed from: b, reason: collision with root package name */
    private final g f14490b;

    /* renamed from: c, reason: collision with root package name */
    private final e f14491c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f14492d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f14493e;

    /* renamed from: f, reason: collision with root package name */
    private int f14494f;

    /* renamed from: m1.b$b, reason: collision with other inner class name */
    public static final class C0175b implements l.b {

        /* renamed from: a, reason: collision with root package name */
        private final s2.o<HandlerThread> f14495a;

        /* renamed from: b, reason: collision with root package name */
        private final s2.o<HandlerThread> f14496b;

        /* renamed from: c, reason: collision with root package name */
        private final boolean f14497c;

        public C0175b(final int i8, boolean z8) {
            this(new s2.o() { // from class: m1.c
                @Override // s2.o
                public final Object get() {
                    return b.C0175b.e(i8);
                }
            }, new s2.o() { // from class: m1.d
                @Override // s2.o
                public final Object get() {
                    return b.C0175b.f(i8);
                }
            }, z8);
        }

        C0175b(s2.o<HandlerThread> oVar, s2.o<HandlerThread> oVar2, boolean z8) {
            this.f14495a = oVar;
            this.f14496b = oVar2;
            this.f14497c = z8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ HandlerThread e(int i8) {
            return new HandlerThread(b.t(i8));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ HandlerThread f(int i8) {
            return new HandlerThread(b.u(i8));
        }

        @Override // m1.l.b
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public b a(l.a aVar) throws Exception {
            MediaCodec mediaCodecCreateByCodecName;
            String str = aVar.f14542a.f14550a;
            b bVar = null;
            try {
                j0.a("createCodec:" + str);
                mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
                try {
                    b bVar2 = new b(mediaCodecCreateByCodecName, this.f14495a.get(), this.f14496b.get(), this.f14497c);
                    try {
                        j0.c();
                        bVar2.w(aVar.f14543b, aVar.f14545d, aVar.f14546e, aVar.f14547f);
                        return bVar2;
                    } catch (Exception e8) {
                        e = e8;
                        bVar = bVar2;
                        if (bVar != null) {
                            bVar.a();
                        } else if (mediaCodecCreateByCodecName != null) {
                            mediaCodecCreateByCodecName.release();
                        }
                        throw e;
                    }
                } catch (Exception e9) {
                    e = e9;
                }
            } catch (Exception e10) {
                e = e10;
                mediaCodecCreateByCodecName = null;
            }
        }
    }

    private b(MediaCodec mediaCodec, HandlerThread handlerThread, HandlerThread handlerThread2, boolean z8) {
        this.f14489a = mediaCodec;
        this.f14490b = new g(handlerThread);
        this.f14491c = new e(mediaCodec, handlerThread2);
        this.f14492d = z8;
        this.f14494f = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String t(int i8) {
        return v(i8, "ExoPlayer:MediaCodecAsyncAdapter:");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String u(int i8) {
        return v(i8, "ExoPlayer:MediaCodecQueueingThread:");
    }

    private static String v(int i8, String str) {
        String str2;
        StringBuilder sb = new StringBuilder(str);
        if (i8 == 1) {
            str2 = "Audio";
        } else if (i8 == 2) {
            str2 = "Video";
        } else {
            sb.append("Unknown(");
            sb.append(i8);
            str2 = ")";
        }
        sb.append(str2);
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i8) {
        this.f14490b.h(this.f14489a);
        j0.a("configureCodec");
        this.f14489a.configure(mediaFormat, surface, mediaCrypto, i8);
        j0.c();
        this.f14491c.q();
        j0.a("startCodec");
        this.f14489a.start();
        j0.c();
        this.f14494f = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x(l.c cVar, MediaCodec mediaCodec, long j8, long j9) {
        cVar.a(this, j8, j9);
    }

    private void y() {
        if (this.f14492d) {
            try {
                this.f14491c.r();
            } catch (InterruptedException e8) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e8);
            }
        }
    }

    @Override // m1.l
    public void a() {
        try {
            if (this.f14494f == 1) {
                this.f14491c.p();
                this.f14490b.o();
            }
            this.f14494f = 2;
        } finally {
            if (!this.f14493e) {
                this.f14489a.release();
                this.f14493e = true;
            }
        }
    }

    @Override // m1.l
    public boolean b() {
        return false;
    }

    @Override // m1.l
    public void c(final l.c cVar, Handler handler) {
        y();
        this.f14489a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: m1.a
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j8, long j9) {
                this.f14487a.x(cVar, mediaCodec, j8, j9);
            }
        }, handler);
    }

    @Override // m1.l
    public MediaFormat d() {
        return this.f14490b.g();
    }

    @Override // m1.l
    public void e(Bundle bundle) {
        y();
        this.f14489a.setParameters(bundle);
    }

    @Override // m1.l
    public void f(int i8, long j8) {
        this.f14489a.releaseOutputBuffer(i8, j8);
    }

    @Override // m1.l
    public void flush() {
        this.f14491c.i();
        this.f14489a.flush();
        this.f14490b.e();
        this.f14489a.start();
    }

    @Override // m1.l
    public int g() {
        return this.f14490b.c();
    }

    @Override // m1.l
    public int h(MediaCodec.BufferInfo bufferInfo) {
        return this.f14490b.d(bufferInfo);
    }

    @Override // m1.l
    public void i(int i8, boolean z8) {
        this.f14489a.releaseOutputBuffer(i8, z8);
    }

    @Override // m1.l
    public void j(int i8) {
        y();
        this.f14489a.setVideoScalingMode(i8);
    }

    @Override // m1.l
    public ByteBuffer k(int i8) {
        return this.f14489a.getInputBuffer(i8);
    }

    @Override // m1.l
    public void l(Surface surface) {
        y();
        this.f14489a.setOutputSurface(surface);
    }

    @Override // m1.l
    public void m(int i8, int i9, int i10, long j8, int i11) {
        this.f14491c.m(i8, i9, i10, j8, i11);
    }

    @Override // m1.l
    public ByteBuffer n(int i8) {
        return this.f14489a.getOutputBuffer(i8);
    }

    @Override // m1.l
    public void o(int i8, int i9, y0.c cVar, long j8, int i10) {
        this.f14491c.n(i8, i9, cVar, j8, i10);
    }
}
