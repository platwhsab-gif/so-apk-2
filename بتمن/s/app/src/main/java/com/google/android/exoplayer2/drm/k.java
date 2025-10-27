package com.google.android.exoplayer2.drm;

import android.os.Handler;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p2.m0;
import u1.x;

/* loaded from: classes.dex */
public interface k {

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f4521a;

        /* renamed from: b, reason: collision with root package name */
        public final x.b f4522b;

        /* renamed from: c, reason: collision with root package name */
        private final CopyOnWriteArrayList<C0072a> f4523c;

        /* renamed from: com.google.android.exoplayer2.drm.k$a$a, reason: collision with other inner class name */
        private static final class C0072a {

            /* renamed from: a, reason: collision with root package name */
            public Handler f4524a;

            /* renamed from: b, reason: collision with root package name */
            public k f4525b;

            public C0072a(Handler handler, k kVar) {
                this.f4524a = handler;
                this.f4525b = kVar;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        private a(CopyOnWriteArrayList<C0072a> copyOnWriteArrayList, int i8, x.b bVar) {
            this.f4523c = copyOnWriteArrayList;
            this.f4521a = i8;
            this.f4522b = bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void n(k kVar) {
            kVar.W(this.f4521a, this.f4522b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void o(k kVar) {
            kVar.R(this.f4521a, this.f4522b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void p(k kVar) {
            kVar.g0(this.f4521a, this.f4522b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void q(k kVar, int i8) {
            kVar.i0(this.f4521a, this.f4522b);
            kVar.j0(this.f4521a, this.f4522b, i8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void r(k kVar, Exception exc) {
            kVar.p0(this.f4521a, this.f4522b, exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void s(k kVar) {
            kVar.h0(this.f4521a, this.f4522b);
        }

        public void g(Handler handler, k kVar) {
            p2.a.e(handler);
            p2.a.e(kVar);
            this.f4523c.add(new C0072a(handler, kVar));
        }

        public void h() {
            Iterator<C0072a> it = this.f4523c.iterator();
            while (it.hasNext()) {
                C0072a next = it.next();
                final k kVar = next.f4525b;
                m0.K0(next.f4524a, new Runnable() { // from class: z0.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f19195g.n(kVar);
                    }
                });
            }
        }

        public void i() {
            Iterator<C0072a> it = this.f4523c.iterator();
            while (it.hasNext()) {
                C0072a next = it.next();
                final k kVar = next.f4525b;
                m0.K0(next.f4524a, new Runnable() { // from class: z0.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f19193g.o(kVar);
                    }
                });
            }
        }

        public void j() {
            Iterator<C0072a> it = this.f4523c.iterator();
            while (it.hasNext()) {
                C0072a next = it.next();
                final k kVar = next.f4525b;
                m0.K0(next.f4524a, new Runnable() { // from class: z0.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f19197g.p(kVar);
                    }
                });
            }
        }

        public void k(final int i8) {
            Iterator<C0072a> it = this.f4523c.iterator();
            while (it.hasNext()) {
                C0072a next = it.next();
                final k kVar = next.f4525b;
                m0.K0(next.f4524a, new Runnable() { // from class: z0.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f19199g.q(kVar, i8);
                    }
                });
            }
        }

        public void l(final Exception exc) {
            Iterator<C0072a> it = this.f4523c.iterator();
            while (it.hasNext()) {
                C0072a next = it.next();
                final k kVar = next.f4525b;
                m0.K0(next.f4524a, new Runnable() { // from class: z0.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f19202g.r(kVar, exc);
                    }
                });
            }
        }

        public void m() {
            Iterator<C0072a> it = this.f4523c.iterator();
            while (it.hasNext()) {
                C0072a next = it.next();
                final k kVar = next.f4525b;
                m0.K0(next.f4524a, new Runnable() { // from class: z0.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f19191g.s(kVar);
                    }
                });
            }
        }

        public void t(k kVar) {
            Iterator<C0072a> it = this.f4523c.iterator();
            while (it.hasNext()) {
                C0072a next = it.next();
                if (next.f4525b == kVar) {
                    this.f4523c.remove(next);
                }
            }
        }

        public a u(int i8, x.b bVar) {
            return new a(this.f4523c, i8, bVar);
        }
    }

    void R(int i8, x.b bVar);

    void W(int i8, x.b bVar);

    void g0(int i8, x.b bVar);

    void h0(int i8, x.b bVar);

    @Deprecated
    void i0(int i8, x.b bVar);

    void j0(int i8, x.b bVar, int i9);

    void p0(int i8, x.b bVar, Exception exc);
}
