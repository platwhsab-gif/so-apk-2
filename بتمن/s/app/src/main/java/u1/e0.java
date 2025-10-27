package u1;

import android.os.Handler;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import u1.x;
import v0.r1;

/* loaded from: classes.dex */
public interface e0 {

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f16766a;

        /* renamed from: b, reason: collision with root package name */
        public final x.b f16767b;

        /* renamed from: c, reason: collision with root package name */
        private final CopyOnWriteArrayList<C0206a> f16768c;

        /* renamed from: d, reason: collision with root package name */
        private final long f16769d;

        /* renamed from: u1.e0$a$a, reason: collision with other inner class name */
        private static final class C0206a {

            /* renamed from: a, reason: collision with root package name */
            public Handler f16770a;

            /* renamed from: b, reason: collision with root package name */
            public e0 f16771b;

            public C0206a(Handler handler, e0 e0Var) {
                this.f16770a = handler;
                this.f16771b = e0Var;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null, 0L);
        }

        private a(CopyOnWriteArrayList<C0206a> copyOnWriteArrayList, int i8, x.b bVar, long j8) {
            this.f16768c = copyOnWriteArrayList;
            this.f16766a = i8;
            this.f16767b = bVar;
            this.f16769d = j8;
        }

        private long h(long j8) {
            long jY0 = p2.m0.Y0(j8);
            if (jY0 == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            return this.f16769d + jY0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void k(e0 e0Var, t tVar) {
            e0Var.O(this.f16766a, this.f16767b, tVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void l(e0 e0Var, q qVar, t tVar) {
            e0Var.G(this.f16766a, this.f16767b, qVar, tVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void m(e0 e0Var, q qVar, t tVar) {
            e0Var.F(this.f16766a, this.f16767b, qVar, tVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void n(e0 e0Var, q qVar, t tVar, IOException iOException, boolean z8) {
            e0Var.a0(this.f16766a, this.f16767b, qVar, tVar, iOException, z8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void o(e0 e0Var, q qVar, t tVar) {
            e0Var.S(this.f16766a, this.f16767b, qVar, tVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void p(e0 e0Var, x.b bVar, t tVar) {
            e0Var.k0(this.f16766a, bVar, tVar);
        }

        public void A(q qVar, int i8, int i9, r1 r1Var, int i10, Object obj, long j8, long j9) {
            B(qVar, new t(i8, i9, r1Var, i10, obj, h(j8), h(j9)));
        }

        public void B(final q qVar, final t tVar) {
            Iterator<C0206a> it = this.f16768c.iterator();
            while (it.hasNext()) {
                C0206a next = it.next();
                final e0 e0Var = next.f16771b;
                p2.m0.K0(next.f16770a, new Runnable() { // from class: u1.z
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f17035g.o(e0Var, qVar, tVar);
                    }
                });
            }
        }

        public void C(e0 e0Var) {
            Iterator<C0206a> it = this.f16768c.iterator();
            while (it.hasNext()) {
                C0206a next = it.next();
                if (next.f16771b == e0Var) {
                    this.f16768c.remove(next);
                }
            }
        }

        public void D(int i8, long j8, long j9) {
            E(new t(1, i8, null, 3, null, h(j8), h(j9)));
        }

        public void E(final t tVar) {
            final x.b bVar = (x.b) p2.a.e(this.f16767b);
            Iterator<C0206a> it = this.f16768c.iterator();
            while (it.hasNext()) {
                C0206a next = it.next();
                final e0 e0Var = next.f16771b;
                p2.m0.K0(next.f16770a, new Runnable() { // from class: u1.d0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f16747g.p(e0Var, bVar, tVar);
                    }
                });
            }
        }

        public a F(int i8, x.b bVar, long j8) {
            return new a(this.f16768c, i8, bVar, j8);
        }

        public void g(Handler handler, e0 e0Var) {
            p2.a.e(handler);
            p2.a.e(e0Var);
            this.f16768c.add(new C0206a(handler, e0Var));
        }

        public void i(int i8, r1 r1Var, int i9, Object obj, long j8) {
            j(new t(1, i8, r1Var, i9, obj, h(j8), -9223372036854775807L));
        }

        public void j(final t tVar) {
            Iterator<C0206a> it = this.f16768c.iterator();
            while (it.hasNext()) {
                C0206a next = it.next();
                final e0 e0Var = next.f16771b;
                p2.m0.K0(next.f16770a, new Runnable() { // from class: u1.c0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f16734g.k(e0Var, tVar);
                    }
                });
            }
        }

        public void q(q qVar, int i8) {
            r(qVar, i8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        public void r(q qVar, int i8, int i9, r1 r1Var, int i10, Object obj, long j8, long j9) {
            s(qVar, new t(i8, i9, r1Var, i10, obj, h(j8), h(j9)));
        }

        public void s(final q qVar, final t tVar) {
            Iterator<C0206a> it = this.f16768c.iterator();
            while (it.hasNext()) {
                C0206a next = it.next();
                final e0 e0Var = next.f16771b;
                p2.m0.K0(next.f16770a, new Runnable() { // from class: u1.a0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f16721g.l(e0Var, qVar, tVar);
                    }
                });
            }
        }

        public void t(q qVar, int i8) {
            u(qVar, i8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        public void u(q qVar, int i8, int i9, r1 r1Var, int i10, Object obj, long j8, long j9) {
            v(qVar, new t(i8, i9, r1Var, i10, obj, h(j8), h(j9)));
        }

        public void v(final q qVar, final t tVar) {
            Iterator<C0206a> it = this.f16768c.iterator();
            while (it.hasNext()) {
                C0206a next = it.next();
                final e0 e0Var = next.f16771b;
                p2.m0.K0(next.f16770a, new Runnable() { // from class: u1.y
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f17026g.m(e0Var, qVar, tVar);
                    }
                });
            }
        }

        public void w(q qVar, int i8, int i9, r1 r1Var, int i10, Object obj, long j8, long j9, IOException iOException, boolean z8) {
            y(qVar, new t(i8, i9, r1Var, i10, obj, h(j8), h(j9)), iOException, z8);
        }

        public void x(q qVar, int i8, IOException iOException, boolean z8) {
            w(qVar, i8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z8);
        }

        public void y(final q qVar, final t tVar, final IOException iOException, final boolean z8) {
            Iterator<C0206a> it = this.f16768c.iterator();
            while (it.hasNext()) {
                C0206a next = it.next();
                final e0 e0Var = next.f16771b;
                p2.m0.K0(next.f16770a, new Runnable() { // from class: u1.b0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f16725g.n(e0Var, qVar, tVar, iOException, z8);
                    }
                });
            }
        }

        public void z(q qVar, int i8) {
            A(qVar, i8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }
    }

    void F(int i8, x.b bVar, q qVar, t tVar);

    void G(int i8, x.b bVar, q qVar, t tVar);

    void O(int i8, x.b bVar, t tVar);

    void S(int i8, x.b bVar, q qVar, t tVar);

    void a0(int i8, x.b bVar, q qVar, t tVar, IOException iOException, boolean z8);

    void k0(int i8, x.b bVar, t tVar);
}
