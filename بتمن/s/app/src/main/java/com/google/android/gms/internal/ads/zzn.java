package com.google.android.gms.internal.ads;

import android.net.TrafficStats;
import android.os.Process;
import android.os.SystemClock;
import java.util.concurrent.BlockingQueue;

/* loaded from: classes.dex */
public final class zzn extends Thread {

    /* renamed from: g, reason: collision with root package name */
    private final BlockingQueue<zzr<?>> f9426g;

    /* renamed from: h, reason: collision with root package name */
    private final zzm f9427h;

    /* renamed from: i, reason: collision with root package name */
    private final zzb f9428i;

    /* renamed from: j, reason: collision with root package name */
    private final zzaa f9429j;

    /* renamed from: k, reason: collision with root package name */
    private volatile boolean f9430k = false;

    public zzn(BlockingQueue<zzr<?>> blockingQueue, zzm zzmVar, zzb zzbVar, zzaa zzaaVar) {
        this.f9426g = blockingQueue;
        this.f9427h = zzmVar;
        this.f9428i = zzbVar;
        this.f9429j = zzaaVar;
    }

    private final void a() throws InterruptedException {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        zzr<?> zzrVarTake = this.f9426g.take();
        try {
            zzrVarTake.s("network-queue-take");
            zzrVarTake.h();
            TrafficStats.setThreadStatsTag(zzrVarTake.v());
            zzp zzpVarA = this.f9427h.a(zzrVarTake);
            zzrVarTake.s("network-http-complete");
            if (zzpVarA.f9724e && zzrVarTake.C()) {
                zzrVarTake.t("not-modified");
                zzrVarTake.D();
                return;
            }
            zzx<?> zzxVarN = zzrVarTake.n(zzpVarA);
            zzrVarTake.s("network-parse-complete");
            if (zzrVarTake.y() && zzxVarN.f9939b != null) {
                this.f9428i.I0(zzrVarTake.f(), zzxVarN.f9939b);
                zzrVarTake.s("network-cache-written");
            }
            zzrVarTake.B();
            this.f9429j.b(zzrVarTake, zzxVarN);
            zzrVarTake.p(zzxVarN);
        } catch (zzae e8) {
            e8.a(SystemClock.elapsedRealtime() - jElapsedRealtime);
            this.f9429j.c(zzrVarTake, e8);
            zzrVarTake.D();
        } catch (Exception e9) {
            zzaf.e(e9, "Unhandled exception %s", e9.toString());
            zzae zzaeVar = new zzae(e9);
            zzaeVar.a(SystemClock.elapsedRealtime() - jElapsedRealtime);
            this.f9429j.c(zzrVarTake, zzaeVar);
            zzrVarTake.D();
        }
    }

    public final void b() {
        this.f9430k = true;
        interrupt();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() throws SecurityException, IllegalArgumentException {
        Process.setThreadPriority(10);
        while (true) {
            try {
                a();
            } catch (InterruptedException unused) {
                if (this.f9430k) {
                    return;
                }
            }
        }
    }
}
