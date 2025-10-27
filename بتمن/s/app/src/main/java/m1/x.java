package m1;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.io.IOException;
import java.nio.ByteBuffer;
import m1.l;
import p2.j0;
import p2.m0;

/* loaded from: classes.dex */
public final class x implements l {

    /* renamed from: a, reason: collision with root package name */
    private final MediaCodec f14615a;

    /* renamed from: b, reason: collision with root package name */
    private ByteBuffer[] f14616b;

    /* renamed from: c, reason: collision with root package name */
    private ByteBuffer[] f14617c;

    public static class b implements l.b {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [m1.x$a] */
        /* JADX WARN: Type inference failed for: r0v2 */
        /* JADX WARN: Type inference failed for: r0v3 */
        @Override // m1.l.b
        public l a(l.a aVar) throws Throwable {
            MediaCodec mediaCodec = 0;
            mediaCodec = 0;
            try {
                MediaCodec mediaCodecB = b(aVar);
                try {
                    j0.a("configureCodec");
                    mediaCodecB.configure(aVar.f14543b, aVar.f14545d, aVar.f14546e, aVar.f14547f);
                    j0.c();
                    j0.a("startCodec");
                    mediaCodecB.start();
                    j0.c();
                    return new x(mediaCodecB);
                } catch (IOException | RuntimeException e8) {
                    e = e8;
                    mediaCodec = mediaCodecB;
                    if (mediaCodec != 0) {
                        mediaCodec.release();
                    }
                    throw e;
                }
            } catch (IOException e9) {
                e = e9;
            } catch (RuntimeException e10) {
                e = e10;
            }
        }

        protected MediaCodec b(l.a aVar) throws IOException {
            p2.a.e(aVar.f14542a);
            String str = aVar.f14542a.f14550a;
            j0.a("createCodec:" + str);
            MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            j0.c();
            return mediaCodecCreateByCodecName;
        }
    }

    private x(MediaCodec mediaCodec) {
        this.f14615a = mediaCodec;
        if (m0.f15859a < 21) {
            this.f14616b = mediaCodec.getInputBuffers();
            this.f14617c = mediaCodec.getOutputBuffers();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q(l.c cVar, MediaCodec mediaCodec, long j8, long j9) {
        cVar.a(this, j8, j9);
    }

    @Override // m1.l
    public void a() {
        this.f14616b = null;
        this.f14617c = null;
        this.f14615a.release();
    }

    @Override // m1.l
    public boolean b() {
        return false;
    }

    @Override // m1.l
    public void c(final l.c cVar, Handler handler) {
        this.f14615a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: m1.w
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j8, long j9) {
                this.f14613a.q(cVar, mediaCodec, j8, j9);
            }
        }, handler);
    }

    @Override // m1.l
    public MediaFormat d() {
        return this.f14615a.getOutputFormat();
    }

    @Override // m1.l
    public void e(Bundle bundle) {
        this.f14615a.setParameters(bundle);
    }

    @Override // m1.l
    public void f(int i8, long j8) {
        this.f14615a.releaseOutputBuffer(i8, j8);
    }

    @Override // m1.l
    public void flush() {
        this.f14615a.flush();
    }

    @Override // m1.l
    public int g() {
        return this.f14615a.dequeueInputBuffer(0L);
    }

    @Override // m1.l
    public int h(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        do {
            iDequeueOutputBuffer = this.f14615a.dequeueOutputBuffer(bufferInfo, 0L);
            if (iDequeueOutputBuffer == -3 && m0.f15859a < 21) {
                this.f14617c = this.f14615a.getOutputBuffers();
            }
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
    }

    @Override // m1.l
    public void i(int i8, boolean z8) {
        this.f14615a.releaseOutputBuffer(i8, z8);
    }

    @Override // m1.l
    public void j(int i8) {
        this.f14615a.setVideoScalingMode(i8);
    }

    @Override // m1.l
    public ByteBuffer k(int i8) {
        return m0.f15859a >= 21 ? this.f14615a.getInputBuffer(i8) : ((ByteBuffer[]) m0.j(this.f14616b))[i8];
    }

    @Override // m1.l
    public void l(Surface surface) {
        this.f14615a.setOutputSurface(surface);
    }

    @Override // m1.l
    public void m(int i8, int i9, int i10, long j8, int i11) throws MediaCodec.CryptoException {
        this.f14615a.queueInputBuffer(i8, i9, i10, j8, i11);
    }

    @Override // m1.l
    public ByteBuffer n(int i8) {
        return m0.f15859a >= 21 ? this.f14615a.getOutputBuffer(i8) : ((ByteBuffer[]) m0.j(this.f14617c))[i8];
    }

    @Override // m1.l
    public void o(int i8, int i9, y0.c cVar, long j8, int i10) throws MediaCodec.CryptoException {
        this.f14615a.queueSecureInputBuffer(i8, i9, cVar.a(), j8, i10);
    }
}
