package com.google.android.gms.internal.ads;

import java.util.concurrent.CountDownLatch;

/* loaded from: classes.dex */
final class j implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ CountDownLatch f6750g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ zzabr f6751h;

    j(zzabr zzabrVar, CountDownLatch countDownLatch) {
        this.f6751h = zzabrVar;
        this.f6750g = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f6751h.f7481g) {
            zzabr zzabrVar = this.f6751h;
            zzabrVar.f7497p = com.google.android.gms.ads.internal.zzas.g(zzabrVar.f7496o, this.f6751h.f7494m, this.f6750g);
        }
    }
}
