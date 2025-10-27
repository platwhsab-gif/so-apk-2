package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
final class o<TResult> implements s<TResult> {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f10344a;

    /* renamed from: b, reason: collision with root package name */
    private final Object f10345b = new Object();

    /* renamed from: c, reason: collision with root package name */
    private OnSuccessListener<? super TResult> f10346c;

    public o(Executor executor, OnSuccessListener<? super TResult> onSuccessListener) {
        this.f10344a = executor;
        this.f10346c = onSuccessListener;
    }

    @Override // com.google.android.gms.tasks.s
    public final void b(Task<TResult> task) {
        if (task.n()) {
            synchronized (this.f10345b) {
                if (this.f10346c == null) {
                    return;
                }
                this.f10344a.execute(new n(this, task));
            }
        }
    }
}
