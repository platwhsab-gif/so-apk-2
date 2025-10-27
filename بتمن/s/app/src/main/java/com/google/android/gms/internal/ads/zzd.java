package com.google.android.gms.internal.ads;

import android.os.Process;
import java.util.concurrent.BlockingQueue;

/* loaded from: classes.dex */
public final class zzd extends Thread {

    /* renamed from: m, reason: collision with root package name */
    private static final boolean f8891m = zzaf.f7672b;

    /* renamed from: g, reason: collision with root package name */
    private final BlockingQueue<zzr<?>> f8892g;

    /* renamed from: h, reason: collision with root package name */
    private final BlockingQueue<zzr<?>> f8893h;

    /* renamed from: i, reason: collision with root package name */
    private final zzb f8894i;

    /* renamed from: j, reason: collision with root package name */
    private final zzaa f8895j;

    /* renamed from: k, reason: collision with root package name */
    private volatile boolean f8896k = false;

    /* renamed from: l, reason: collision with root package name */
    private final we f8897l = new we(this);

    public zzd(BlockingQueue<zzr<?>> blockingQueue, BlockingQueue<zzr<?>> blockingQueue2, zzb zzbVar, zzaa zzaaVar) {
        this.f8892g = blockingQueue;
        this.f8893h = blockingQueue2;
        this.f8894i = zzbVar;
        this.f8895j = zzaaVar;
    }

    private final void a() throws InterruptedException {
        zzr<?> zzrVarTake = this.f8892g.take();
        zzrVarTake.s("cache-queue-take");
        zzrVarTake.h();
        zzc zzcVarJ0 = this.f8894i.J0(zzrVarTake.f());
        if (zzcVarJ0 == null) {
            zzrVarTake.s("cache-miss");
            if (this.f8897l.d(zzrVarTake)) {
                return;
            }
            this.f8893h.put(zzrVarTake);
            return;
        }
        if (zzcVarJ0.a()) {
            zzrVarTake.s("cache-hit-expired");
            zzrVarTake.k(zzcVarJ0);
            if (this.f8897l.d(zzrVarTake)) {
                return;
            }
            this.f8893h.put(zzrVarTake);
            return;
        }
        zzrVarTake.s("cache-hit");
        zzx<?> zzxVarN = zzrVarTake.n(new zzp(zzcVarJ0.f8821a, zzcVarJ0.f8827g));
        zzrVarTake.s("cache-hit-parsed");
        if (zzcVarJ0.f8826f < System.currentTimeMillis()) {
            zzrVarTake.s("cache-hit-refresh-needed");
            zzrVarTake.k(zzcVarJ0);
            zzxVarN.f9941d = true;
            if (!this.f8897l.d(zzrVarTake)) {
                this.f8895j.a(zzrVarTake, zzxVarN, new re(this, zzrVarTake));
                return;
            }
        }
        this.f8895j.b(zzrVarTake, zzxVarN);
    }

    public final void b() {
        this.f8896k = true;
        interrupt();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() throws SecurityException, IllegalArgumentException {
        if (f8891m) {
            zzaf.c("start new dispatcher", new Object[0]);
        }
        Process.setThreadPriority(10);
        this.f8894i.H0();
        while (true) {
            try {
                a();
            } catch (InterruptedException unused) {
                if (this.f8896k) {
                    return;
                }
            }
        }
    }
}
