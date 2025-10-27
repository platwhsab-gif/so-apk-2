package com.google.android.gms.tasks;

import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes.dex */
final class l implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ Task f10337g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ m f10338h;

    l(m mVar, Task task) {
        this.f10338h = mVar;
        this.f10337g = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f10338h.f10340b) {
            m mVar = this.f10338h;
            if (mVar.f10341c != null) {
                mVar.f10341c.a((Exception) Preconditions.k(this.f10337g.i()));
            }
        }
    }
}
