package com.google.android.gms.tasks;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
final class p implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ Task f10347g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ q f10348h;

    p(q qVar, Task task) {
        this.f10348h = qVar;
        this.f10347g = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Task taskA = this.f10348h.f10350b.a(this.f10347g.j());
            if (taskA == null) {
                this.f10348h.a(new NullPointerException("Continuation returned null"));
                return;
            }
            Executor executor = TaskExecutors.f10315b;
            taskA.e(executor, this.f10348h);
            taskA.d(executor, this.f10348h);
            taskA.a(executor, this.f10348h);
        } catch (RuntimeExecutionException e8) {
            if (e8.getCause() instanceof Exception) {
                this.f10348h.a((Exception) e8.getCause());
            } else {
                this.f10348h.a(e8);
            }
        } catch (CancellationException unused) {
            this.f10348h.d();
        } catch (Exception e9) {
            this.f10348h.a(e9);
        }
    }
}
