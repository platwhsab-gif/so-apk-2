package com.google.android.gms.iid;

import android.content.BroadcastReceiver;
import android.content.Intent;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
final class g {

    /* renamed from: a, reason: collision with root package name */
    final Intent f6407a;

    /* renamed from: b, reason: collision with root package name */
    private final BroadcastReceiver.PendingResult f6408b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f6409c = false;

    /* renamed from: d, reason: collision with root package name */
    private final ScheduledFuture<?> f6410d;

    g(Intent intent, BroadcastReceiver.PendingResult pendingResult, ScheduledExecutorService scheduledExecutorService) {
        this.f6407a = intent;
        this.f6408b = pendingResult;
        this.f6410d = scheduledExecutorService.schedule(new h(this, intent), 9500L, TimeUnit.MILLISECONDS);
    }

    final synchronized void a() {
        if (!this.f6409c) {
            this.f6408b.finish();
            this.f6410d.cancel(false);
            this.f6409c = true;
        }
    }
}
