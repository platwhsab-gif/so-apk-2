package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.zzbv;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@zzadh
/* loaded from: classes.dex */
public class zzaoj<T> implements zzanz<T> {

    /* renamed from: h, reason: collision with root package name */
    private T f8163h;

    /* renamed from: i, reason: collision with root package name */
    private Throwable f8164i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f8165j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f8166k;

    /* renamed from: g, reason: collision with root package name */
    private final Object f8162g = new Object();

    /* renamed from: l, reason: collision with root package name */
    private final o4 f8167l = new o4();

    private final boolean d() {
        return this.f8164i != null || this.f8165j;
    }

    public final void b(T t8) {
        synchronized (this.f8162g) {
            if (this.f8166k) {
                return;
            }
            if (d()) {
                zzbv.j().l(new IllegalStateException("Provided SettableFuture with multiple values."), "SettableFuture.set");
                return;
            }
            this.f8165j = true;
            this.f8163h = t8;
            this.f8162g.notifyAll();
            this.f8167l.b();
        }
    }

    public final void c(Throwable th) {
        synchronized (this.f8162g) {
            if (this.f8166k) {
                return;
            }
            if (d()) {
                zzbv.j().l(new IllegalStateException("Provided SettableFuture with multiple values."), "SettableFuture.setException");
                return;
            }
            this.f8164i = th;
            this.f8162g.notifyAll();
            this.f8167l.b();
        }
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z8) {
        if (!z8) {
            return false;
        }
        synchronized (this.f8162g) {
            if (d()) {
                return false;
            }
            this.f8166k = true;
            this.f8165j = true;
            this.f8162g.notifyAll();
            this.f8167l.b();
            return true;
        }
    }

    @Override // java.util.concurrent.Future
    public T get() throws ExecutionException, CancellationException, InterruptedException {
        T t8;
        synchronized (this.f8162g) {
            if (!d()) {
                try {
                    this.f8162g.wait();
                } catch (InterruptedException e8) {
                    throw e8;
                }
            }
            if (this.f8164i != null) {
                throw new ExecutionException(this.f8164i);
            }
            if (this.f8166k) {
                throw new CancellationException("SettableFuture was cancelled.");
            }
            t8 = this.f8163h;
        }
        return t8;
    }

    @Override // java.util.concurrent.Future
    public T get(long j8, TimeUnit timeUnit) throws ExecutionException, CancellationException, InterruptedException, TimeoutException {
        T t8;
        synchronized (this.f8162g) {
            if (!d()) {
                try {
                    long millis = timeUnit.toMillis(j8);
                    if (millis != 0) {
                        this.f8162g.wait(millis);
                    }
                } catch (InterruptedException e8) {
                    throw e8;
                }
            }
            if (this.f8164i != null) {
                throw new ExecutionException(this.f8164i);
            }
            if (!this.f8165j) {
                throw new TimeoutException("SettableFuture timed out.");
            }
            if (this.f8166k) {
                throw new CancellationException("SettableFuture was cancelled.");
            }
            t8 = this.f8163h;
        }
        return t8;
    }

    @Override // com.google.android.gms.internal.ads.zzanz
    public final void h(Runnable runnable, Executor executor) {
        this.f8167l.a(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        boolean z8;
        synchronized (this.f8162g) {
            z8 = this.f8166k;
        }
        return z8;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        boolean zD;
        synchronized (this.f8162g) {
            zD = d();
        }
        return zD;
    }
}
