package z2;

import android.content.BroadcastReceiver;
import android.content.Intent;
import android.util.Log;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
final class s {

    /* renamed from: a, reason: collision with root package name */
    final Intent f19384a;

    /* renamed from: b, reason: collision with root package name */
    private final BroadcastReceiver.PendingResult f19385b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f19386c = false;

    /* renamed from: d, reason: collision with root package name */
    private final ScheduledFuture<?> f19387d;

    s(final Intent intent, BroadcastReceiver.PendingResult pendingResult, ScheduledExecutorService scheduledExecutorService) {
        this.f19384a = intent;
        this.f19385b = pendingResult;
        this.f19387d = scheduledExecutorService.schedule(new Runnable(this, intent) { // from class: z2.t

            /* renamed from: g, reason: collision with root package name */
            private final s f19388g;

            /* renamed from: h, reason: collision with root package name */
            private final Intent f19389h;

            {
                this.f19388g = this;
                this.f19389h = intent;
            }

            @Override // java.lang.Runnable
            public final void run() {
                s sVar = this.f19388g;
                String action = this.f19389h.getAction();
                StringBuilder sb = new StringBuilder(String.valueOf(action).length() + 61);
                sb.append("Service took too long to process intent: ");
                sb.append(action);
                sb.append(" App may get closed.");
                Log.w("EnhancedIntentService", sb.toString());
                sVar.a();
            }
        }, 9000L, TimeUnit.MILLISECONDS);
    }

    final synchronized void a() {
        if (!this.f19386c) {
            this.f19385b.finish();
            this.f19387d.cancel(false);
            this.f19386c = true;
        }
    }
}
