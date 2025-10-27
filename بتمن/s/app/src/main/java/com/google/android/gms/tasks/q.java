package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
final class q<TResult, TContinuationResult> implements OnSuccessListener<TContinuationResult>, OnFailureListener, OnCanceledListener, s {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f10349a;

    /* renamed from: b, reason: collision with root package name */
    private final SuccessContinuation<TResult, TContinuationResult> f10350b;

    /* renamed from: c, reason: collision with root package name */
    private final w<TContinuationResult> f10351c;

    public q(Executor executor, SuccessContinuation<TResult, TContinuationResult> successContinuation, w<TContinuationResult> wVar) {
        this.f10349a = executor;
        this.f10350b = successContinuation;
        this.f10351c = wVar;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void a(Exception exc) {
        this.f10351c.p(exc);
    }

    @Override // com.google.android.gms.tasks.s
    public final void b(Task<TResult> task) {
        this.f10349a.execute(new p(this, task));
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void c(TContinuationResult tcontinuationresult) {
        this.f10351c.q(tcontinuationresult);
    }

    @Override // com.google.android.gms.tasks.OnCanceledListener
    public final void d() {
        this.f10351c.r();
    }
}
