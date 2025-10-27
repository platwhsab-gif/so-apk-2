package x0;

import java.nio.ByteBuffer;
import v0.r1;
import v0.t2;
import w0.u1;

/* loaded from: classes.dex */
public interface t {

    public static final class a extends Exception {

        /* renamed from: g, reason: collision with root package name */
        public final r1 f18565g;

        public a(String str, r1 r1Var) {
            super(str);
            this.f18565g = r1Var;
        }

        public a(Throwable th, r1 r1Var) {
            super(th);
            this.f18565g = r1Var;
        }
    }

    public static final class b extends Exception {

        /* renamed from: g, reason: collision with root package name */
        public final int f18566g;

        /* renamed from: h, reason: collision with root package name */
        public final boolean f18567h;

        /* renamed from: i, reason: collision with root package name */
        public final r1 f18568i;

        public b(int i8, int i9, int i10, int i11, r1 r1Var, boolean z8, Exception exc) {
            StringBuilder sb = new StringBuilder();
            sb.append("AudioTrack init failed ");
            sb.append(i8);
            sb.append(" ");
            sb.append("Config(");
            sb.append(i9);
            sb.append(", ");
            sb.append(i10);
            sb.append(", ");
            sb.append(i11);
            sb.append(")");
            sb.append(z8 ? " (recoverable)" : "");
            super(sb.toString(), exc);
            this.f18566g = i8;
            this.f18567h = z8;
            this.f18568i = r1Var;
        }
    }

    public interface c {
        void a(long j8);

        void b(boolean z8);

        void c(Exception exc);

        void d();

        void e(int i8, long j8, long j9);

        void f();

        void g();
    }

    public static final class d extends Exception {

        /* renamed from: g, reason: collision with root package name */
        public final long f18569g;

        /* renamed from: h, reason: collision with root package name */
        public final long f18570h;

        public d(long j8, long j9) {
            super("Unexpected audio track timestamp discontinuity: expected " + j9 + ", got " + j8);
            this.f18569g = j8;
            this.f18570h = j9;
        }
    }

    public static final class e extends Exception {

        /* renamed from: g, reason: collision with root package name */
        public final int f18571g;

        /* renamed from: h, reason: collision with root package name */
        public final boolean f18572h;

        /* renamed from: i, reason: collision with root package name */
        public final r1 f18573i;

        public e(int i8, r1 r1Var, boolean z8) {
            super("AudioTrack write failed: " + i8);
            this.f18572h = z8;
            this.f18571g = i8;
            this.f18573i = r1Var;
        }
    }

    void S();

    boolean a(r1 r1Var);

    void b(t2 t2Var);

    void c();

    boolean d();

    void e(float f8);

    void f() throws e;

    void flush();

    t2 g();

    boolean h();

    void i(int i8);

    void j(c cVar);

    long k(boolean z8);

    void l();

    void m(x0.e eVar);

    void n();

    int o(r1 r1Var);

    void p(u1 u1Var);

    void pause();

    void q();

    void r(w wVar);

    boolean s(ByteBuffer byteBuffer, long j8, int i8) throws b, e;

    void t(r1 r1Var, int i8, int[] iArr) throws a;

    void u();

    void v(boolean z8);
}
