package u1;

import android.os.Handler;
import java.io.IOException;
import v0.r3;
import v0.z1;
import w0.u1;

/* loaded from: classes.dex */
public interface x {

    public interface a {
    }

    public static final class b extends v {
        public b(Object obj) {
            super(obj);
        }

        public b(Object obj, int i8, int i9, long j8) {
            super(obj, i8, i9, j8);
        }

        public b(Object obj, long j8) {
            super(obj, j8);
        }

        public b(Object obj, long j8, int i8) {
            super(obj, j8, i8);
        }

        public b(v vVar) {
            super(vVar);
        }

        public b c(Object obj) {
            return new b(super.a(obj));
        }
    }

    public interface c {
        void a(x xVar, r3 r3Var);
    }

    void a(c cVar);

    void b(e0 e0Var);

    void c(c cVar, o2.q0 q0Var, u1 u1Var);

    void d(c cVar);

    void f(c cVar);

    z1 g();

    void h(Handler handler, e0 e0Var);

    void i(Handler handler, com.google.android.exoplayer2.drm.k kVar);

    void j(u uVar);

    void k(com.google.android.exoplayer2.drm.k kVar);

    void l() throws IOException;

    boolean n();

    r3 o();

    u p(b bVar, o2.b bVar2, long j8);
}
