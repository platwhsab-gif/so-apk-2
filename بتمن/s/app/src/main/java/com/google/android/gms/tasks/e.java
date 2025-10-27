package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
final class e<TResult, TContinuationResult> implements s<TResult> {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f10320a;

    /* renamed from: b, reason: collision with root package name */
    private final Continuation<TResult, TContinuationResult> f10321b;

    /* renamed from: c, reason: collision with root package name */
    private final w<TContinuationResult> f10322c;

    public e(Executor executor, Continuation<TResult, TContinuationResult> continuation, w<TContinuationResult> wVar) {
        this.f10320a = executor;
        this.f10321b = continuation;
        this.f10322c = wVar;
    }

    @Override // com.google.android.gms.tasks.s
    public final void b(Task<TResult> task) {
        this.f10320a.execute(new d(this, task));
    }
}
