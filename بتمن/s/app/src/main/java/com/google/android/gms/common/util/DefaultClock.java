package com.google.android.gms.common.util;

import android.os.SystemClock;
import com.google.android.gms.common.annotation.KeepForSdk;

@KeepForSdk
/* loaded from: classes.dex */
public class DefaultClock implements Clock {

    /* renamed from: a, reason: collision with root package name */
    private static final DefaultClock f6240a = new DefaultClock();

    private DefaultClock() {
    }

    @KeepForSdk
    public static Clock d() {
        return f6240a;
    }

    @Override // com.google.android.gms.common.util.Clock
    public final long a() {
        return SystemClock.elapsedRealtime();
    }

    @Override // com.google.android.gms.common.util.Clock
    public final long b() {
        return System.currentTimeMillis();
    }

    @Override // com.google.android.gms.common.util.Clock
    public final long c() {
        return System.nanoTime();
    }
}
