package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;

@zzadh
/* loaded from: classes.dex */
final class q4<V> extends FutureTask<V> implements zzanz<V> {

    /* renamed from: g, reason: collision with root package name */
    private final o4 f7032g;

    q4(Runnable runnable, V v8) {
        super(runnable, v8);
        this.f7032g = new o4();
    }

    q4(Callable<V> callable) {
        super(callable);
        this.f7032g = new o4();
    }

    @Override // java.util.concurrent.FutureTask
    protected final void done() {
        this.f7032g.b();
    }

    @Override // com.google.android.gms.internal.ads.zzanz
    public final void h(Runnable runnable, Executor executor) {
        this.f7032g.a(runnable, executor);
    }
}
