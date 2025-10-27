package m1;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.io.IOException;
import java.nio.ByteBuffer;
import v0.r1;

/* loaded from: classes.dex */
public interface l {

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final n f14542a;

        /* renamed from: b, reason: collision with root package name */
        public final MediaFormat f14543b;

        /* renamed from: c, reason: collision with root package name */
        public final r1 f14544c;

        /* renamed from: d, reason: collision with root package name */
        public final Surface f14545d;

        /* renamed from: e, reason: collision with root package name */
        public final MediaCrypto f14546e;

        /* renamed from: f, reason: collision with root package name */
        public final int f14547f;

        private a(n nVar, MediaFormat mediaFormat, r1 r1Var, Surface surface, MediaCrypto mediaCrypto, int i8) {
            this.f14542a = nVar;
            this.f14543b = mediaFormat;
            this.f14544c = r1Var;
            this.f14545d = surface;
            this.f14546e = mediaCrypto;
            this.f14547f = i8;
        }

        public static a a(n nVar, MediaFormat mediaFormat, r1 r1Var, MediaCrypto mediaCrypto) {
            return new a(nVar, mediaFormat, r1Var, null, mediaCrypto, 0);
        }

        public static a b(n nVar, MediaFormat mediaFormat, r1 r1Var, Surface surface, MediaCrypto mediaCrypto) {
            return new a(nVar, mediaFormat, r1Var, surface, mediaCrypto, 0);
        }
    }

    public interface b {
        l a(a aVar) throws IOException;
    }

    public interface c {
        void a(l lVar, long j8, long j9);
    }

    void a();

    boolean b();

    void c(c cVar, Handler handler);

    MediaFormat d();

    void e(Bundle bundle);

    void f(int i8, long j8);

    void flush();

    int g();

    int h(MediaCodec.BufferInfo bufferInfo);

    void i(int i8, boolean z8);

    void j(int i8);

    ByteBuffer k(int i8);

    void l(Surface surface);

    void m(int i8, int i9, int i10, long j8, int i11);

    ByteBuffer n(int i8);

    void o(int i8, int i9, y0.c cVar, long j8, int i10);
}
