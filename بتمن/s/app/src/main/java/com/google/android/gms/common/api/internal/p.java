package com.google.android.gms.common.api.internal;

/* loaded from: classes.dex */
abstract class p implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ zaaw f5723g;

    protected abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        this.f5723g.f5754b.lock();
        try {
            try {
                if (!Thread.interrupted()) {
                    a();
                }
            } catch (RuntimeException e8) {
                this.f5723g.f5753a.l(e8);
            }
        } finally {
            this.f5723g.f5754b.unlock();
        }
    }
}
