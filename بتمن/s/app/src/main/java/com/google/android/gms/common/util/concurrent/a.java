package com.google.android.gms.common.util.concurrent;

import android.os.Process;

/* loaded from: classes.dex */
final class a implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final Runnable f6270g;

    public a(Runnable runnable, int i8) {
        this.f6270g = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() throws SecurityException, IllegalArgumentException {
        Process.setThreadPriority(0);
        this.f6270g.run();
    }
}
