package m1;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import p2.m0;

/* loaded from: classes.dex */
final class g extends MediaCodec.Callback {

    /* renamed from: b, reason: collision with root package name */
    private final HandlerThread f14517b;

    /* renamed from: c, reason: collision with root package name */
    private Handler f14518c;

    /* renamed from: h, reason: collision with root package name */
    private MediaFormat f14523h;

    /* renamed from: i, reason: collision with root package name */
    private MediaFormat f14524i;

    /* renamed from: j, reason: collision with root package name */
    private MediaCodec.CodecException f14525j;

    /* renamed from: k, reason: collision with root package name */
    private long f14526k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f14527l;

    /* renamed from: m, reason: collision with root package name */
    private IllegalStateException f14528m;

    /* renamed from: a, reason: collision with root package name */
    private final Object f14516a = new Object();

    /* renamed from: d, reason: collision with root package name */
    private final k f14519d = new k();

    /* renamed from: e, reason: collision with root package name */
    private final k f14520e = new k();

    /* renamed from: f, reason: collision with root package name */
    private final ArrayDeque<MediaCodec.BufferInfo> f14521f = new ArrayDeque<>();

    /* renamed from: g, reason: collision with root package name */
    private final ArrayDeque<MediaFormat> f14522g = new ArrayDeque<>();

    g(HandlerThread handlerThread) {
        this.f14517b = handlerThread;
    }

    private void b(MediaFormat mediaFormat) {
        this.f14520e.a(-2);
        this.f14522g.add(mediaFormat);
    }

    private void f() {
        if (!this.f14522g.isEmpty()) {
            this.f14524i = this.f14522g.getLast();
        }
        this.f14519d.b();
        this.f14520e.b();
        this.f14521f.clear();
        this.f14522g.clear();
        this.f14525j = null;
    }

    private boolean i() {
        return this.f14526k > 0 || this.f14527l;
    }

    private void j() {
        k();
        l();
    }

    private void k() {
        IllegalStateException illegalStateException = this.f14528m;
        if (illegalStateException == null) {
            return;
        }
        this.f14528m = null;
        throw illegalStateException;
    }

    private void l() {
        MediaCodec.CodecException codecException = this.f14525j;
        if (codecException == null) {
            return;
        }
        this.f14525j = null;
        throw codecException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        synchronized (this.f14516a) {
            if (this.f14527l) {
                return;
            }
            long j8 = this.f14526k - 1;
            this.f14526k = j8;
            if (j8 > 0) {
                return;
            }
            if (j8 < 0) {
                n(new IllegalStateException());
            } else {
                f();
            }
        }
    }

    private void n(IllegalStateException illegalStateException) {
        synchronized (this.f14516a) {
            this.f14528m = illegalStateException;
        }
    }

    public int c() {
        synchronized (this.f14516a) {
            int iE = -1;
            if (i()) {
                return -1;
            }
            j();
            if (!this.f14519d.d()) {
                iE = this.f14519d.e();
            }
            return iE;
        }
    }

    public int d(MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f14516a) {
            if (i()) {
                return -1;
            }
            j();
            if (this.f14520e.d()) {
                return -1;
            }
            int iE = this.f14520e.e();
            if (iE >= 0) {
                p2.a.h(this.f14523h);
                MediaCodec.BufferInfo bufferInfoRemove = this.f14521f.remove();
                bufferInfo.set(bufferInfoRemove.offset, bufferInfoRemove.size, bufferInfoRemove.presentationTimeUs, bufferInfoRemove.flags);
            } else if (iE == -2) {
                this.f14523h = this.f14522g.remove();
            }
            return iE;
        }
    }

    public void e() {
        synchronized (this.f14516a) {
            this.f14526k++;
            ((Handler) m0.j(this.f14518c)).post(new Runnable() { // from class: m1.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f14515g.m();
                }
            });
        }
    }

    public MediaFormat g() {
        MediaFormat mediaFormat;
        synchronized (this.f14516a) {
            mediaFormat = this.f14523h;
            if (mediaFormat == null) {
                throw new IllegalStateException();
            }
        }
        return mediaFormat;
    }

    public void h(MediaCodec mediaCodec) {
        p2.a.f(this.f14518c == null);
        this.f14517b.start();
        Handler handler = new Handler(this.f14517b.getLooper());
        mediaCodec.setCallback(this, handler);
        this.f14518c = handler;
    }

    public void o() {
        synchronized (this.f14516a) {
            this.f14527l = true;
            this.f14517b.quit();
            f();
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.f14516a) {
            this.f14525j = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(MediaCodec mediaCodec, int i8) {
        synchronized (this.f14516a) {
            this.f14519d.a(i8);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputBufferAvailable(MediaCodec mediaCodec, int i8, MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f14516a) {
            MediaFormat mediaFormat = this.f14524i;
            if (mediaFormat != null) {
                b(mediaFormat);
                this.f14524i = null;
            }
            this.f14520e.a(i8);
            this.f14521f.add(bufferInfo);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.f14516a) {
            b(mediaFormat);
            this.f14524i = null;
        }
    }
}
