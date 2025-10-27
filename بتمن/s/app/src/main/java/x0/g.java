package x0;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import p2.m0;

/* loaded from: classes.dex */
public interface g {

    /* renamed from: a, reason: collision with root package name */
    public static final ByteBuffer f18476a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    public static final class a {

        /* renamed from: e, reason: collision with root package name */
        public static final a f18477e = new a(-1, -1, -1);

        /* renamed from: a, reason: collision with root package name */
        public final int f18478a;

        /* renamed from: b, reason: collision with root package name */
        public final int f18479b;

        /* renamed from: c, reason: collision with root package name */
        public final int f18480c;

        /* renamed from: d, reason: collision with root package name */
        public final int f18481d;

        public a(int i8, int i9, int i10) {
            this.f18478a = i8;
            this.f18479b = i9;
            this.f18480c = i10;
            this.f18481d = m0.t0(i10) ? m0.d0(i10, i9) : -1;
        }

        public String toString() {
            return "AudioFormat[sampleRate=" + this.f18478a + ", channelCount=" + this.f18479b + ", encoding=" + this.f18480c + ']';
        }
    }

    public static final class b extends Exception {
        public b(a aVar) {
            super("Unhandled format: " + aVar);
        }
    }

    ByteBuffer a();

    boolean b();

    void c();

    boolean d();

    void e(ByteBuffer byteBuffer);

    void f();

    void flush();

    a g(a aVar) throws b;
}
