package com.bumptech.glide.request;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.target.SizeReadyCallback;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.Transition;
import com.bumptech.glide.util.Util;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes.dex */
public class RequestFutureTarget<R> implements FutureTarget<R>, RequestListener<R> {

    /* renamed from: q, reason: collision with root package name */
    private static final a f4130q = new a();

    /* renamed from: g, reason: collision with root package name */
    private final int f4131g;

    /* renamed from: h, reason: collision with root package name */
    private final int f4132h;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f4133i;

    /* renamed from: j, reason: collision with root package name */
    private final a f4134j;

    /* renamed from: k, reason: collision with root package name */
    private R f4135k;

    /* renamed from: l, reason: collision with root package name */
    private Request f4136l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f4137m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f4138n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f4139o;

    /* renamed from: p, reason: collision with root package name */
    private GlideException f4140p;

    static class a {
        a() {
        }

        void a(Object obj) {
            obj.notifyAll();
        }

        void b(Object obj, long j8) throws InterruptedException {
            obj.wait(j8);
        }
    }

    private synchronized R l(Long l8) throws ExecutionException, InterruptedException, TimeoutException {
        if (this.f4133i && !isDone()) {
            Util.a();
        }
        if (this.f4137m) {
            throw new CancellationException();
        }
        if (this.f4139o) {
            throw new ExecutionException(this.f4140p);
        }
        if (this.f4138n) {
            return this.f4135k;
        }
        if (l8 == null) {
            this.f4134j.b(this, 0L);
        } else if (l8.longValue() > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jLongValue = l8.longValue() + jCurrentTimeMillis;
            while (!isDone() && jCurrentTimeMillis < jLongValue) {
                this.f4134j.b(this, jLongValue - jCurrentTimeMillis);
                jCurrentTimeMillis = System.currentTimeMillis();
            }
        }
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        if (this.f4139o) {
            throw new ExecutionException(this.f4140p);
        }
        if (this.f4137m) {
            throw new CancellationException();
        }
        if (!this.f4138n) {
            throw new TimeoutException();
        }
        return this.f4135k;
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public void Q() {
    }

    @Override // com.bumptech.glide.request.target.Target
    public void a(SizeReadyCallback sizeReadyCallback) {
    }

    @Override // com.bumptech.glide.request.target.Target
    public synchronized void b(R r8, Transition<? super R> transition) {
    }

    @Override // com.bumptech.glide.request.target.Target
    public synchronized void c(Request request) {
        this.f4136l = request;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z8) {
        synchronized (this) {
            if (isDone()) {
                return false;
            }
            this.f4137m = true;
            this.f4134j.a(this);
            Request request = null;
            if (z8) {
                Request request2 = this.f4136l;
                this.f4136l = null;
                request = request2;
            }
            if (request != null) {
                request.clear();
            }
            return true;
        }
    }

    @Override // com.bumptech.glide.request.RequestListener
    public synchronized boolean d(GlideException glideException, Object obj, Target<R> target, boolean z8) {
        this.f4139o = true;
        this.f4140p = glideException;
        this.f4134j.a(this);
        return false;
    }

    @Override // com.bumptech.glide.request.target.Target
    public synchronized void e(Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.RequestListener
    public synchronized boolean f(R r8, Object obj, Target<R> target, DataSource dataSource, boolean z8) {
        this.f4138n = true;
        this.f4135k = r8;
        this.f4134j.a(this);
        return false;
    }

    @Override // com.bumptech.glide.request.target.Target
    public void g(Drawable drawable) {
    }

    @Override // java.util.concurrent.Future
    public R get() throws ExecutionException, InterruptedException {
        try {
            return l(null);
        } catch (TimeoutException e8) {
            throw new AssertionError(e8);
        }
    }

    @Override // java.util.concurrent.Future
    public R get(long j8, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return l(Long.valueOf(timeUnit.toMillis(j8)));
    }

    @Override // com.bumptech.glide.request.target.Target
    public synchronized Request i() {
        return this.f4136l;
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isCancelled() {
        return this.f4137m;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0010  */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean isDone() {
        /*
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.f4137m     // Catch: java.lang.Throwable -> L13
            if (r0 != 0) goto L10
            boolean r0 = r1.f4138n     // Catch: java.lang.Throwable -> L13
            if (r0 != 0) goto L10
            boolean r0 = r1.f4139o     // Catch: java.lang.Throwable -> L13
            if (r0 == 0) goto Le
            goto L10
        Le:
            r0 = 0
            goto L11
        L10:
            r0 = 1
        L11:
            monitor-exit(r1)
            return r0
        L13:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.RequestFutureTarget.isDone():boolean");
    }

    @Override // com.bumptech.glide.request.target.Target
    public void j(Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.target.Target
    public void k(SizeReadyCallback sizeReadyCallback) {
        sizeReadyCallback.e(this.f4131g, this.f4132h);
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public void onDestroy() {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public void onStart() {
    }
}
