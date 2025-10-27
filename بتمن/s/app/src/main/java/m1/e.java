package m1;

import android.media.MediaCodec;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import p2.m0;

/* loaded from: classes.dex */
class e {

    /* renamed from: g, reason: collision with root package name */
    private static final ArrayDeque<b> f14500g = new ArrayDeque<>();

    /* renamed from: h, reason: collision with root package name */
    private static final Object f14501h = new Object();

    /* renamed from: a, reason: collision with root package name */
    private final MediaCodec f14502a;

    /* renamed from: b, reason: collision with root package name */
    private final HandlerThread f14503b;

    /* renamed from: c, reason: collision with root package name */
    private Handler f14504c;

    /* renamed from: d, reason: collision with root package name */
    private final AtomicReference<RuntimeException> f14505d;

    /* renamed from: e, reason: collision with root package name */
    private final p2.g f14506e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f14507f;

    class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            e.this.f(message);
        }
    }

    private static class b {

        /* renamed from: a, reason: collision with root package name */
        public int f14509a;

        /* renamed from: b, reason: collision with root package name */
        public int f14510b;

        /* renamed from: c, reason: collision with root package name */
        public int f14511c;

        /* renamed from: d, reason: collision with root package name */
        public final MediaCodec.CryptoInfo f14512d = new MediaCodec.CryptoInfo();

        /* renamed from: e, reason: collision with root package name */
        public long f14513e;

        /* renamed from: f, reason: collision with root package name */
        public int f14514f;

        b() {
        }

        public void a(int i8, int i9, int i10, long j8, int i11) {
            this.f14509a = i8;
            this.f14510b = i9;
            this.f14511c = i10;
            this.f14513e = j8;
            this.f14514f = i11;
        }
    }

    public e(MediaCodec mediaCodec, HandlerThread handlerThread) {
        this(mediaCodec, handlerThread, new p2.g());
    }

    e(MediaCodec mediaCodec, HandlerThread handlerThread, p2.g gVar) {
        this.f14502a = mediaCodec;
        this.f14503b = handlerThread;
        this.f14506e = gVar;
        this.f14505d = new AtomicReference<>();
    }

    private void b() throws InterruptedException {
        this.f14506e.c();
        ((Handler) p2.a.e(this.f14504c)).obtainMessage(2).sendToTarget();
        this.f14506e.a();
    }

    private static void c(y0.c cVar, MediaCodec.CryptoInfo cryptoInfo) {
        cryptoInfo.numSubSamples = cVar.f18968f;
        cryptoInfo.numBytesOfClearData = e(cVar.f18966d, cryptoInfo.numBytesOfClearData);
        cryptoInfo.numBytesOfEncryptedData = e(cVar.f18967e, cryptoInfo.numBytesOfEncryptedData);
        cryptoInfo.key = (byte[]) p2.a.e(d(cVar.f18964b, cryptoInfo.key));
        cryptoInfo.iv = (byte[]) p2.a.e(d(cVar.f18963a, cryptoInfo.iv));
        cryptoInfo.mode = cVar.f18965c;
        if (m0.f15859a >= 24) {
            cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(cVar.f18969g, cVar.f18970h));
        }
    }

    private static byte[] d(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return bArr2;
        }
        if (bArr2 == null || bArr2.length < bArr.length) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    private static int[] e(int[] iArr, int[] iArr2) {
        if (iArr == null) {
            return iArr2;
        }
        if (iArr2 == null || iArr2.length < iArr.length) {
            return Arrays.copyOf(iArr, iArr.length);
        }
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return iArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(Message message) {
        int i8 = message.what;
        b bVar = null;
        if (i8 == 0) {
            bVar = (b) message.obj;
            g(bVar.f14509a, bVar.f14510b, bVar.f14511c, bVar.f14513e, bVar.f14514f);
        } else if (i8 == 1) {
            bVar = (b) message.obj;
            h(bVar.f14509a, bVar.f14510b, bVar.f14512d, bVar.f14513e, bVar.f14514f);
        } else if (i8 != 2) {
            this.f14505d.compareAndSet(null, new IllegalStateException(String.valueOf(message.what)));
        } else {
            this.f14506e.e();
        }
        if (bVar != null) {
            o(bVar);
        }
    }

    private void g(int i8, int i9, int i10, long j8, int i11) {
        try {
            this.f14502a.queueInputBuffer(i8, i9, i10, j8, i11);
        } catch (RuntimeException e8) {
            this.f14505d.compareAndSet(null, e8);
        }
    }

    private void h(int i8, int i9, MediaCodec.CryptoInfo cryptoInfo, long j8, int i10) {
        try {
            synchronized (f14501h) {
                this.f14502a.queueSecureInputBuffer(i8, i9, cryptoInfo, j8, i10);
            }
        } catch (RuntimeException e8) {
            this.f14505d.compareAndSet(null, e8);
        }
    }

    private void j() throws InterruptedException {
        ((Handler) p2.a.e(this.f14504c)).removeCallbacksAndMessages(null);
        b();
    }

    private static b k() {
        ArrayDeque<b> arrayDeque = f14500g;
        synchronized (arrayDeque) {
            if (arrayDeque.isEmpty()) {
                return new b();
            }
            return arrayDeque.removeFirst();
        }
    }

    private void l() {
        RuntimeException andSet = this.f14505d.getAndSet(null);
        if (andSet != null) {
            throw andSet;
        }
    }

    private static void o(b bVar) {
        ArrayDeque<b> arrayDeque = f14500g;
        synchronized (arrayDeque) {
            arrayDeque.add(bVar);
        }
    }

    public void i() {
        if (this.f14507f) {
            try {
                j();
            } catch (InterruptedException e8) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e8);
            }
        }
    }

    public void m(int i8, int i9, int i10, long j8, int i11) {
        l();
        b bVarK = k();
        bVarK.a(i8, i9, i10, j8, i11);
        ((Handler) m0.j(this.f14504c)).obtainMessage(0, bVarK).sendToTarget();
    }

    public void n(int i8, int i9, y0.c cVar, long j8, int i10) {
        l();
        b bVarK = k();
        bVarK.a(i8, i9, 0, j8, i10);
        c(cVar, bVarK.f14512d);
        ((Handler) m0.j(this.f14504c)).obtainMessage(1, bVarK).sendToTarget();
    }

    public void p() {
        if (this.f14507f) {
            i();
            this.f14503b.quit();
        }
        this.f14507f = false;
    }

    public void q() {
        if (this.f14507f) {
            return;
        }
        this.f14503b.start();
        this.f14504c = new a(this.f14503b.getLooper());
        this.f14507f = true;
    }

    public void r() throws InterruptedException {
        b();
    }
}
