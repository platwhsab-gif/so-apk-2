package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
final class m<TResult> implements s<TResult> {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f10339a;

    /* renamed from: b, reason: collision with root package name */
    private final Object f10340b = new Object();

    /* renamed from: c, reason: collision with root package name */
    private OnFailureListener f10341c;

    public m(Executor executor, OnFailureListener onFailureListener) {
        this.f10339a = executor;
        this.f10341c = onFailureListener;
    }

    @Override // com.google.android.gms.tasks.s
    public final void b(Task<TResult> task) {
        if (task.n() || task.l()) {
            return;
        }
        synchronized (this.f10340b) {
            if (this.f10341c == null) {
                return;
            }
            this.f10339a.execute(new l(this, task));
        }
    }
}
