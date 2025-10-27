package com.google.android.gms.tasks;

import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.internal.tasks.zza;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
final class v implements Executor {

    /* renamed from: g, reason: collision with root package name */
    private final Handler f10355g = new zza(Looper.getMainLooper());

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f10355g.post(runnable);
    }
}
