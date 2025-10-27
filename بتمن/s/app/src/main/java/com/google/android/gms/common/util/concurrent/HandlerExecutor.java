package com.google.android.gms.common.util.concurrent;

import android.os.Handler;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.concurrent.Executor;

@KeepForSdk
/* loaded from: classes.dex */
public class HandlerExecutor implements Executor {

    /* renamed from: g, reason: collision with root package name */
    private final Handler f6264g;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f6264g.post(runnable);
    }
}
