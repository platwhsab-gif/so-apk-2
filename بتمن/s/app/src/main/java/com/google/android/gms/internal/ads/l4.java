package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

@zzadh
/* loaded from: classes.dex */
final class l4<T> implements zzanz<T> {

    /* renamed from: g, reason: collision with root package name */
    private final Throwable f6856g;

    /* renamed from: h, reason: collision with root package name */
    private final o4 f6857h;

    l4(Throwable th) {
        this.f6856g = th;
        o4 o4Var = new o4();
        this.f6857h = o4Var;
        o4Var.b();
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z8) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final T get() throws ExecutionException {
        throw new ExecutionException(this.f6856g);
    }

    @Override // java.util.concurrent.Future
    public final T get(long j8, TimeUnit timeUnit) throws ExecutionException {
        throw new ExecutionException(this.f6856g);
    }

    @Override // com.google.android.gms.internal.ads.zzanz
    public final void h(Runnable runnable, Executor executor) {
        this.f6857h.a(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return true;
    }
}
