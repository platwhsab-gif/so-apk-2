package b7;

import java.util.concurrent.CancellationException;
import n6.g;

/* loaded from: classes.dex */
public interface p1 extends g.b {

    /* renamed from: c, reason: collision with root package name */
    public static final b f3013c = b.f3014g;

    public static final class a {
        public static /* synthetic */ void a(p1 p1Var, CancellationException cancellationException, int i8, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i8 & 1) != 0) {
                cancellationException = null;
            }
            p1Var.L(cancellationException);
        }

        public static <R> R b(p1 p1Var, R r8, u6.p<? super R, ? super g.b, ? extends R> pVar) {
            return (R) g.b.a.a(p1Var, r8, pVar);
        }

        public static <E extends g.b> E c(p1 p1Var, g.c<E> cVar) {
            return (E) g.b.a.b(p1Var, cVar);
        }

        public static /* synthetic */ y0 d(p1 p1Var, boolean z8, boolean z9, u6.l lVar, int i8, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invokeOnCompletion");
            }
            if ((i8 & 1) != 0) {
                z8 = false;
            }
            if ((i8 & 2) != 0) {
                z9 = true;
            }
            return p1Var.e(z8, z9, lVar);
        }

        public static n6.g e(p1 p1Var, g.c<?> cVar) {
            return g.b.a.c(p1Var, cVar);
        }

        public static n6.g f(p1 p1Var, n6.g gVar) {
            return g.b.a.d(p1Var, gVar);
        }
    }

    public static final class b implements g.c<p1> {

        /* renamed from: g, reason: collision with root package name */
        static final /* synthetic */ b f3014g = new b();

        private b() {
        }
    }

    void L(CancellationException cancellationException);

    boolean b();

    y0 e(boolean z8, boolean z9, u6.l<? super Throwable, k6.r> lVar);

    r f(t tVar);

    CancellationException h();

    boolean start();
}
