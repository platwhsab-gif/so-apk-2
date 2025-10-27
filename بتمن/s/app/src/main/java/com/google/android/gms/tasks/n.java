package com.google.android.gms.tasks;

/* loaded from: classes.dex */
final class n implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ Task f10342g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ o f10343h;

    n(o oVar, Task task) {
        this.f10343h = oVar;
        this.f10342g = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f10343h.f10345b) {
            o oVar = this.f10343h;
            if (oVar.f10346c != null) {
                oVar.f10346c.c(this.f10342g.j());
            }
        }
    }
}
