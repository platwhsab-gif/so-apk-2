package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
final class f implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ Task f10323g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ g f10324h;

    f(g gVar, Task task) {
        this.f10324h = gVar;
        this.f10323g = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Task task = (Task) this.f10324h.f10326b.a(this.f10323g);
            if (task == null) {
                this.f10324h.a(new NullPointerException("Continuation returned null"));
                return;
            }
            Executor executor = TaskExecutors.f10315b;
            task.e(executor, this.f10324h);
            task.d(executor, this.f10324h);
            task.a(executor, this.f10324h);
        } catch (RuntimeExecutionException e8) {
            if (e8.getCause() instanceof Exception) {
                this.f10324h.f10327c.p((Exception) e8.getCause());
            } else {
                this.f10324h.f10327c.p(e8);
            }
        } catch (Exception e9) {
            this.f10324h.f10327c.p(e9);
        }
    }
}
