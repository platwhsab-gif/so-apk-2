package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
final class k<TResult> implements s<TResult> {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f10334a;

    /* renamed from: b, reason: collision with root package name */
    private final Object f10335b = new Object();

    /* renamed from: c, reason: collision with root package name */
    private OnCompleteListener<TResult> f10336c;

    public k(Executor executor, OnCompleteListener<TResult> onCompleteListener) {
        this.f10334a = executor;
        this.f10336c = onCompleteListener;
    }

    @Override // com.google.android.gms.tasks.s
    public final void b(Task<TResult> task) {
        synchronized (this.f10335b) {
            if (this.f10336c == null) {
                return;
            }
            this.f10334a.execute(new j(this, task));
        }
    }
}
