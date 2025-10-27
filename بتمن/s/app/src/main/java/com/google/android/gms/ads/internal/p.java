package com.google.android.gms.ads.internal;

import android.os.Debug;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzkb;
import com.google.android.gms.internal.ads.zznk;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes.dex */
final class p extends TimerTask {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ CountDownLatch f5145g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ Timer f5146h;

    /* renamed from: i, reason: collision with root package name */
    private final /* synthetic */ zza f5147i;

    p(zza zzaVar, CountDownLatch countDownLatch, Timer timer) {
        this.f5147i = zzaVar;
        this.f5145g = countDownLatch;
        this.f5146h = timer;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        if (((Integer) zzkb.g().c(zznk.f9506k3)).intValue() != this.f5145g.getCount()) {
            zzane.f("Stopping method tracing");
            Debug.stopMethodTracing();
            if (this.f5145g.getCount() == 0) {
                this.f5146h.cancel();
                return;
            }
        }
        String strConcat = String.valueOf(this.f5147i.f5192l.f5313i.getPackageName()).concat("_adsTrace_");
        try {
            zzane.f("Starting method tracing");
            this.f5145g.countDown();
            long jB = zzbv.m().b();
            StringBuilder sb = new StringBuilder(String.valueOf(strConcat).length() + 20);
            sb.append(strConcat);
            sb.append(jB);
            Debug.startMethodTracing(sb.toString(), ((Integer) zzkb.g().c(zznk.f9512l3)).intValue());
        } catch (Exception e8) {
            zzane.g("#007 Could not call remote method.", e8);
        }
    }
}
