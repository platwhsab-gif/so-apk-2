package q2;

import android.os.Handler;
import android.os.SystemClock;
import p2.m0;
import v0.r1;

/* loaded from: classes.dex */
public interface w {

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final Handler f16099a;

        /* renamed from: b, reason: collision with root package name */
        private final w f16100b;

        public a(Handler handler, w wVar) {
            this.f16099a = wVar != null ? (Handler) p2.a.e(handler) : null;
            this.f16100b = wVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void q(String str, long j8, long j9) {
            ((w) m0.j(this.f16100b)).e(str, j8, j9);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void r(String str) {
            ((w) m0.j(this.f16100b)).d(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void s(y0.e eVar) {
            eVar.c();
            ((w) m0.j(this.f16100b)).l(eVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void t(int i8, long j8) {
            ((w) m0.j(this.f16100b)).n(i8, j8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void u(y0.e eVar) {
            ((w) m0.j(this.f16100b)).w(eVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void v(r1 r1Var, y0.i iVar) {
            ((w) m0.j(this.f16100b)).C(r1Var);
            ((w) m0.j(this.f16100b)).r(r1Var, iVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void w(Object obj, long j8) {
            ((w) m0.j(this.f16100b)).p(obj, j8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void x(long j8, int i8) {
            ((w) m0.j(this.f16100b)).y(j8, i8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void y(Exception exc) {
            ((w) m0.j(this.f16100b)).v(exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void z(y yVar) {
            ((w) m0.j(this.f16100b)).h(yVar);
        }

        public void A(final Object obj) {
            if (this.f16099a != null) {
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                this.f16099a.post(new Runnable() { // from class: q2.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f16081g.w(obj, jElapsedRealtime);
                    }
                });
            }
        }

        public void B(final long j8, final int i8) {
            Handler handler = this.f16099a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: q2.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f16076g.x(j8, i8);
                    }
                });
            }
        }

        public void C(final Exception exc) {
            Handler handler = this.f16099a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: q2.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f16079g.y(exc);
                    }
                });
            }
        }

        public void D(final y yVar) {
            Handler handler = this.f16099a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: q2.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f16090g.z(yVar);
                    }
                });
            }
        }

        public void k(final String str, final long j8, final long j9) {
            Handler handler = this.f16099a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: q2.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f16086g.q(str, j8, j9);
                    }
                });
            }
        }

        public void l(final String str) {
            Handler handler = this.f16099a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: q2.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f16084g.r(str);
                    }
                });
            }
        }

        public void m(final y0.e eVar) {
            eVar.c();
            Handler handler = this.f16099a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: q2.u
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f16095g.s(eVar);
                    }
                });
            }
        }

        public void n(final int i8, final long j8) {
            Handler handler = this.f16099a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: q2.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f16073g.t(i8, j8);
                    }
                });
            }
        }

        public void o(final y0.e eVar) {
            Handler handler = this.f16099a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: q2.v
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f16097g.u(eVar);
                    }
                });
            }
        }

        public void p(final r1 r1Var, final y0.i iVar) {
            Handler handler = this.f16099a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: q2.t
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f16092g.v(r1Var, iVar);
                    }
                });
            }
        }
    }

    @Deprecated
    void C(r1 r1Var);

    void d(String str);

    void e(String str, long j8, long j9);

    void h(y yVar);

    void l(y0.e eVar);

    void n(int i8, long j8);

    void p(Object obj, long j8);

    void r(r1 r1Var, y0.i iVar);

    void v(Exception exc);

    void w(y0.e eVar);

    void y(long j8, int i8);
}
