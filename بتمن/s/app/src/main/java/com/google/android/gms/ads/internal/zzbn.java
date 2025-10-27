package com.google.android.gms.ads.internal;

import android.os.Handler;

/* loaded from: classes.dex */
public final class zzbn {

    /* renamed from: a, reason: collision with root package name */
    private final Handler f5275a;

    public zzbn(Handler handler) {
        this.f5275a = handler;
    }

    public final boolean a(Runnable runnable, long j8) {
        return this.f5275a.postDelayed(runnable, j8);
    }

    public final void b(Runnable runnable) {
        this.f5275a.removeCallbacks(runnable);
    }
}
