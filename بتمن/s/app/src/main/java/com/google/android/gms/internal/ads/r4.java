package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.ads.internal.zzbv;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
final class r4 implements Executor {

    /* renamed from: g, reason: collision with root package name */
    private final Handler f7068g = new zzakc(Looper.getMainLooper());

    r4() {
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            this.f7068g.post(runnable);
            return;
        }
        try {
            runnable.run();
        } catch (Throwable th) {
            zzbv.f();
            zzakk.p(zzbv.j().b(), th);
            throw th;
        }
    }
}
