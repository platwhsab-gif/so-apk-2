package com.google.android.gms.tasks;

/* loaded from: classes.dex */
final class d implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ Task f10318g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ e f10319h;

    d(e eVar, Task task) {
        this.f10319h = eVar;
        this.f10318g = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f10318g.l()) {
            this.f10319h.f10322c.r();
            return;
        }
        try {
            this.f10319h.f10322c.q(this.f10319h.f10321b.a(this.f10318g));
        } catch (RuntimeExecutionException e8) {
            if (e8.getCause() instanceof Exception) {
                this.f10319h.f10322c.p((Exception) e8.getCause());
            } else {
                this.f10319h.f10322c.p(e8);
            }
        } catch (Exception e9) {
            this.f10319h.f10322c.p(e9);
        }
    }
}
