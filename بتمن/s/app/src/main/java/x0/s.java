package x0;

import android.os.Handler;
import p2.m0;
import v0.r1;

/* loaded from: classes.dex */
public interface s {

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final Handler f18563a;

        /* renamed from: b, reason: collision with root package name */
        private final s f18564b;

        public a(Handler handler, s sVar) {
            this.f18563a = sVar != null ? (Handler) p2.a.e(handler) : null;
            this.f18564b = sVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void A(int i8, long j8, long j9) {
            ((s) m0.j(this.f18564b)).x(i8, j8, j9);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void r(Exception exc) {
            ((s) m0.j(this.f18564b)).u(exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void s(Exception exc) {
            ((s) m0.j(this.f18564b)).c(exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void t(String str, long j8, long j9) {
            ((s) m0.j(this.f18564b)).j(str, j8, j9);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void u(String str) {
            ((s) m0.j(this.f18564b)).i(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void v(y0.e eVar) {
            eVar.c();
            ((s) m0.j(this.f18564b)).f(eVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void w(y0.e eVar) {
            ((s) m0.j(this.f18564b)).g(eVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void x(r1 r1Var, y0.i iVar) {
            ((s) m0.j(this.f18564b)).F(r1Var);
            ((s) m0.j(this.f18564b)).t(r1Var, iVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void y(long j8) {
            ((s) m0.j(this.f18564b)).s(j8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void z(boolean z8) {
            ((s) m0.j(this.f18564b)).b(z8);
        }

        public void B(final long j8) {
            Handler handler = this.f18563a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: x0.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f18520g.y(j8);
                    }
                });
            }
        }

        public void C(final boolean z8) {
            Handler handler = this.f18563a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: x0.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f18561g.z(z8);
                    }
                });
            }
        }

        public void D(final int i8, final long j8, final long j9) {
            Handler handler = this.f18563a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: x0.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f18494g.A(i8, j8, j9);
                    }
                });
            }
        }

        public void k(final Exception exc) {
            Handler handler = this.f18563a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: x0.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f18537g.r(exc);
                    }
                });
            }
        }

        public void l(final Exception exc) {
            Handler handler = this.f18563a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: x0.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f18546g.s(exc);
                    }
                });
            }
        }

        public void m(final String str, final long j8, final long j9) {
            Handler handler = this.f18563a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: x0.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f18550g.t(str, j8, j9);
                    }
                });
            }
        }

        public void n(final String str) {
            Handler handler = this.f18563a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: x0.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f18548g.u(str);
                    }
                });
            }
        }

        public void o(final y0.e eVar) {
            eVar.c();
            Handler handler = this.f18563a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: x0.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f18557g.v(eVar);
                    }
                });
            }
        }

        public void p(final y0.e eVar) {
            Handler handler = this.f18563a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: x0.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f18559g.w(eVar);
                    }
                });
            }
        }

        public void q(final r1 r1Var, final y0.i iVar) {
            Handler handler = this.f18563a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: x0.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f18554g.x(r1Var, iVar);
                    }
                });
            }
        }
    }

    @Deprecated
    void F(r1 r1Var);

    void b(boolean z8);

    void c(Exception exc);

    void f(y0.e eVar);

    void g(y0.e eVar);

    void i(String str);

    void j(String str, long j8, long j9);

    void s(long j8);

    void t(r1 r1Var, y0.i iVar);

    void u(Exception exc);

    void x(int i8, long j8, long j9);
}
