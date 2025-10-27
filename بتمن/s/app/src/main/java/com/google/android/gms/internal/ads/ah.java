package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;

/* loaded from: classes.dex */
final class ah implements Callable {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ zzna f6464a;

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ zzni f6465b;

    ah(zzni zzniVar, zzna zznaVar) {
        this.f6465b = zzniVar;
        this.f6464a = zznaVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return this.f6464a.i(this.f6465b.f9440d);
    }
}
