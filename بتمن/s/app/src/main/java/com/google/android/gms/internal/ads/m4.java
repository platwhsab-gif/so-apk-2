package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: Access modifiers changed from: package-private */
@zzadh
/* loaded from: classes.dex */
public final class m4<T> implements zzanz<T> {

    /* renamed from: g, reason: collision with root package name */
    private final T f6892g;

    /* renamed from: h, reason: collision with root package name */
    private final o4 f6893h;

    m4(T t8) {
        this.f6892g = t8;
        o4 o4Var = new o4();
        this.f6893h = o4Var;
        o4Var.b();
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z8) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final T get() {
        return this.f6892g;
    }

    @Override // java.util.concurrent.Future
    public final T get(long j8, TimeUnit timeUnit) {
        return this.f6892g;
    }

    @Override // com.google.android.gms.internal.ads.zzanz
    public final void h(Runnable runnable, Executor executor) {
        this.f6893h.a(runnable, executor);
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
