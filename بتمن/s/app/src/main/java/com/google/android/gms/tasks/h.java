package com.google.android.gms.tasks;

/* loaded from: classes.dex */
final class h implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ i f10328g;

    h(i iVar) {
        this.f10328g = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f10328g.f10330b) {
            i iVar = this.f10328g;
            if (iVar.f10331c != null) {
                iVar.f10331c.d();
            }
        }
    }
}
