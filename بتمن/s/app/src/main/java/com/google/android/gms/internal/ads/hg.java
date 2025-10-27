package com.google.android.gms.internal.ads;

import android.os.Handler;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
final class hg implements Executor {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ Handler f6704g;

    hg(zzi zziVar, Handler handler) {
        this.f6704g = handler;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f6704g.post(runnable);
    }
}
