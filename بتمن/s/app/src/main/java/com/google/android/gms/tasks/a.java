package com.google.android.gms.tasks;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
final class a implements b {

    /* renamed from: a, reason: collision with root package name */
    private final CountDownLatch f10316a = new CountDownLatch(1);

    /* synthetic */ a(zzac zzacVar) {
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void a(Exception exc) {
        this.f10316a.countDown();
    }

    public final void b() throws InterruptedException {
        this.f10316a.await();
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void c(Object obj) {
        this.f10316a.countDown();
    }

    @Override // com.google.android.gms.tasks.OnCanceledListener
    public final void d() {
        this.f10316a.countDown();
    }

    public final boolean e(long j8, TimeUnit timeUnit) throws InterruptedException {
        return this.f10316a.await(j8, timeUnit);
    }
}
