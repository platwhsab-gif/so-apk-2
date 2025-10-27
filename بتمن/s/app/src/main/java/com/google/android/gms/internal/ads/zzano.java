package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.zzbv;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@zzadh
/* loaded from: classes.dex */
public final class zzano {
    public static <V> zzanz<V> a(zzanz<V> zzanzVar, long j8, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        final zzaoj zzaojVar = new zzaoj();
        i(zzaojVar, zzanzVar);
        final ScheduledFuture<?> scheduledFutureSchedule = scheduledExecutorService.schedule(new Runnable(zzaojVar) { // from class: com.google.android.gms.internal.ads.g4

            /* renamed from: g, reason: collision with root package name */
            private final zzaoj f6642g;

            {
                this.f6642g = zzaojVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f6642g.c(new TimeoutException());
            }
        }, j8, timeUnit);
        h(zzanzVar, zzaojVar);
        zzaojVar.h(new Runnable(scheduledFutureSchedule) { // from class: com.google.android.gms.internal.ads.h4

            /* renamed from: g, reason: collision with root package name */
            private final Future f6680g;

            {
                this.f6680g = scheduledFutureSchedule;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Future future = this.f6680g;
                if (future.isDone()) {
                    return;
                }
                future.cancel(true);
            }
        }, zzaoe.f8158b);
        return zzaojVar;
    }

    public static <A, B> zzanz<B> b(final zzanz<A> zzanzVar, final zzanj<? super A, ? extends B> zzanjVar, Executor executor) {
        final zzaoj zzaojVar = new zzaoj();
        zzanzVar.h(new Runnable(zzaojVar, zzanjVar, zzanzVar) { // from class: com.google.android.gms.internal.ads.f4

            /* renamed from: g, reason: collision with root package name */
            private final zzaoj f6610g;

            /* renamed from: h, reason: collision with root package name */
            private final zzanj f6611h;

            /* renamed from: i, reason: collision with root package name */
            private final zzanz f6612i;

            {
                this.f6610g = zzaojVar;
                this.f6611h = zzanjVar;
                this.f6612i = zzanzVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                zzano.j(this.f6610g, this.f6611h, this.f6612i);
            }
        }, executor);
        i(zzaojVar, zzanzVar);
        return zzaojVar;
    }

    public static <A, B> zzanz<B> c(final zzanz<A> zzanzVar, final zzank<A, B> zzankVar, Executor executor) {
        final zzaoj zzaojVar = new zzaoj();
        zzanzVar.h(new Runnable(zzaojVar, zzankVar, zzanzVar) { // from class: com.google.android.gms.internal.ads.e4

            /* renamed from: g, reason: collision with root package name */
            private final zzaoj f6587g;

            /* renamed from: h, reason: collision with root package name */
            private final zzank f6588h;

            /* renamed from: i, reason: collision with root package name */
            private final zzanz f6589i;

            {
                this.f6587g = zzaojVar;
                this.f6588h = zzankVar;
                this.f6589i = zzanzVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                zzaoj zzaojVar2 = this.f6587g;
                try {
                    zzaojVar2.b(this.f6588h.apply(this.f6589i.get()));
                } catch (InterruptedException e8) {
                    Thread.currentThread().interrupt();
                    zzaojVar2.c(e8);
                } catch (CancellationException unused) {
                    zzaojVar2.cancel(true);
                } catch (ExecutionException e9) {
                    e = e9;
                    Throwable cause = e.getCause();
                    if (cause != null) {
                        e = cause;
                    }
                    zzaojVar2.c(e);
                } catch (Exception e10) {
                    zzaojVar2.c(e10);
                }
            }
        }, executor);
        i(zzaojVar, zzanzVar);
        return zzaojVar;
    }

    public static <V, X extends Throwable> zzanz<V> d(final zzanz<? extends V> zzanzVar, final Class<X> cls, final zzanj<? super X, ? extends V> zzanjVar, final Executor executor) {
        final zzaoj zzaojVar = new zzaoj();
        i(zzaojVar, zzanzVar);
        zzanzVar.h(new Runnable(zzaojVar, zzanzVar, cls, zzanjVar, executor) { // from class: com.google.android.gms.internal.ads.i4

            /* renamed from: g, reason: collision with root package name */
            private final zzaoj f6720g;

            /* renamed from: h, reason: collision with root package name */
            private final zzanz f6721h;

            /* renamed from: i, reason: collision with root package name */
            private final Class f6722i;

            /* renamed from: j, reason: collision with root package name */
            private final zzanj f6723j;

            /* renamed from: k, reason: collision with root package name */
            private final Executor f6724k;

            {
                this.f6720g = zzaojVar;
                this.f6721h = zzanzVar;
                this.f6722i = cls;
                this.f6723j = zzanjVar;
                this.f6724k = executor;
            }

            @Override // java.lang.Runnable
            public final void run() {
                zzano.k(this.f6720g, this.f6721h, this.f6722i, this.f6723j, this.f6724k);
            }
        }, zzaoe.f8158b);
        return zzaojVar;
    }

    public static <T> T e(Future<T> future, T t8) {
        try {
            return future.get(((Long) zzkb.g().c(zznk.f9517m2)).longValue(), TimeUnit.MILLISECONDS);
        } catch (InterruptedException e8) {
            e = e8;
            future.cancel(true);
            zzane.e("InterruptedException caught while resolving future.", e);
            Thread.currentThread().interrupt();
            zzbv.j().l(e, "Futures.resolveFuture");
            return t8;
        } catch (Exception e9) {
            e = e9;
            future.cancel(true);
            zzane.d("Error waiting for future.", e);
            zzbv.j().l(e, "Futures.resolveFuture");
            return t8;
        }
    }

    public static <T> T f(Future<T> future, T t8, long j8, TimeUnit timeUnit) {
        try {
            return future.get(j8, timeUnit);
        } catch (InterruptedException e8) {
            e = e8;
            future.cancel(true);
            zzane.e("InterruptedException caught while resolving future.", e);
            Thread.currentThread().interrupt();
            zzbv.j().g(e, "Futures.resolveFuture");
            return t8;
        } catch (Exception e9) {
            e = e9;
            future.cancel(true);
            zzane.d("Error waiting for future.", e);
            zzbv.j().g(e, "Futures.resolveFuture");
            return t8;
        }
    }

    public static <V> void g(final zzanz<V> zzanzVar, final zzanl<V> zzanlVar, Executor executor) {
        zzanzVar.h(new Runnable(zzanlVar, zzanzVar) { // from class: com.google.android.gms.internal.ads.d4

            /* renamed from: g, reason: collision with root package name */
            private final zzanl f6545g;

            /* renamed from: h, reason: collision with root package name */
            private final zzanz f6546h;

            {
                this.f6545g = zzanlVar;
                this.f6546h = zzanzVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                zzanl zzanlVar2 = this.f6545g;
                try {
                    zzanlVar2.b(this.f6546h.get());
                } catch (InterruptedException e8) {
                    e = e8;
                    Thread.currentThread().interrupt();
                    zzanlVar2.a(e);
                } catch (ExecutionException e9) {
                    e = e9.getCause();
                    zzanlVar2.a(e);
                } catch (Exception e10) {
                    e = e10;
                    zzanlVar2.a(e);
                }
            }
        }, executor);
    }

    private static <V> void h(final zzanz<? extends V> zzanzVar, final zzaoj<V> zzaojVar) {
        i(zzaojVar, zzanzVar);
        zzanzVar.h(new Runnable(zzaojVar, zzanzVar) { // from class: com.google.android.gms.internal.ads.j4

            /* renamed from: g, reason: collision with root package name */
            private final zzaoj f6756g;

            /* renamed from: h, reason: collision with root package name */
            private final zzanz f6757h;

            {
                this.f6756g = zzaojVar;
                this.f6757h = zzanzVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Throwable e8;
                zzaoj zzaojVar2 = this.f6756g;
                try {
                    zzaojVar2.b(this.f6757h.get());
                } catch (InterruptedException e9) {
                    e8 = e9;
                    Thread.currentThread().interrupt();
                    zzaojVar2.c(e8);
                } catch (ExecutionException e10) {
                    e8 = e10.getCause();
                    zzaojVar2.c(e8);
                } catch (Exception e11) {
                    zzaojVar2.c(e11);
                }
            }
        }, zzaoe.f8158b);
    }

    private static <A, B> void i(final zzanz<A> zzanzVar, final Future<B> future) {
        zzanzVar.h(new Runnable(zzanzVar, future) { // from class: com.google.android.gms.internal.ads.k4

            /* renamed from: g, reason: collision with root package name */
            private final zzanz f6807g;

            /* renamed from: h, reason: collision with root package name */
            private final Future f6808h;

            {
                this.f6807g = zzanzVar;
                this.f6808h = future;
            }

            @Override // java.lang.Runnable
            public final void run() {
                zzanz zzanzVar2 = this.f6807g;
                Future future2 = this.f6808h;
                if (zzanzVar2.isCancelled()) {
                    future2.cancel(true);
                }
            }
        }, zzaoe.f8158b);
    }

    static final /* synthetic */ void j(zzaoj zzaojVar, zzanj zzanjVar, zzanz zzanzVar) {
        if (zzaojVar.isCancelled()) {
            return;
        }
        try {
            h(zzanjVar.b(zzanzVar.get()), zzaojVar);
        } catch (InterruptedException e8) {
            Thread.currentThread().interrupt();
            zzaojVar.c(e8);
        } catch (CancellationException unused) {
            zzaojVar.cancel(true);
        } catch (ExecutionException e9) {
            zzaojVar.c(e9.getCause());
        } catch (Exception e10) {
            zzaojVar.c(e10);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static final /* synthetic */ void k(com.google.android.gms.internal.ads.zzaoj r1, com.google.android.gms.internal.ads.zzanz r2, java.lang.Class r3, com.google.android.gms.internal.ads.zzanj r4, java.util.concurrent.Executor r5) {
        /*
            java.lang.Object r2 = r2.get()     // Catch: java.lang.Exception -> L8 java.lang.InterruptedException -> La java.util.concurrent.ExecutionException -> L13
            r1.b(r2)     // Catch: java.lang.Exception -> L8 java.lang.InterruptedException -> La java.util.concurrent.ExecutionException -> L13
            return
        L8:
            r2 = move-exception
            goto L18
        La:
            r2 = move-exception
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
            goto L18
        L13:
            r2 = move-exception
            java.lang.Throwable r2 = r2.getCause()
        L18:
            boolean r3 = r3.isInstance(r2)
            if (r3 == 0) goto L2a
            com.google.android.gms.internal.ads.m4 r2 = m(r2)
            com.google.android.gms.internal.ads.zzanz r2 = b(r2, r4, r5)
            h(r2, r1)
            return
        L2a:
            r1.c(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzano.k(com.google.android.gms.internal.ads.zzaoj, com.google.android.gms.internal.ads.zzanz, java.lang.Class, com.google.android.gms.internal.ads.zzanj, java.util.concurrent.Executor):void");
    }

    public static <T> l4<T> l(Throwable th) {
        return new l4<>(th);
    }

    public static <T> m4<T> m(T t8) {
        return new m4<>(t8);
    }
}
