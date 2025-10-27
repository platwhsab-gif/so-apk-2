package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
final class i<TResult> implements s<TResult> {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f10329a;

    /* renamed from: b, reason: collision with root package name */
    private final Object f10330b = new Object();

    /* renamed from: c, reason: collision with root package name */
    private OnCanceledListener f10331c;

    public i(Executor executor, OnCanceledListener onCanceledListener) {
        this.f10329a = executor;
        this.f10331c = onCanceledListener;
    }

    @Override // com.google.android.gms.tasks.s
    public final void b(Task<TResult> task) {
        if (task.l()) {
            synchronized (this.f10330b) {
                if (this.f10331c == null) {
                    return;
                }
                this.f10329a.execute(new h(this));
            }
        }
    }
}
