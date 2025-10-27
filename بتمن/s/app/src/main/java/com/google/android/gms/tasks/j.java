package com.google.android.gms.tasks;

/* loaded from: classes.dex */
final class j implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ Task f10332g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ k f10333h;

    j(k kVar, Task task) {
        this.f10333h = kVar;
        this.f10332g = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f10333h.f10335b) {
            k kVar = this.f10333h;
            if (kVar.f10336c != null) {
                kVar.f10336c.a(this.f10332g);
            }
        }
    }
}
