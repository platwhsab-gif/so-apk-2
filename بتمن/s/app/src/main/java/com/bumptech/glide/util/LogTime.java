package com.bumptech.glide.util;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.SystemClock;

/* loaded from: classes.dex */
public final class LogTime {

    /* renamed from: a, reason: collision with root package name */
    private static final double f4263a;

    static {
        f4263a = Build.VERSION.SDK_INT >= 17 ? 1.0d / Math.pow(10.0d, 6.0d) : 1.0d;
    }

    private LogTime() {
    }

    public static double a(long j8) {
        double dB = b() - j8;
        double d8 = f4263a;
        Double.isNaN(dB);
        return dB * d8;
    }

    @TargetApi(17)
    public static long b() {
        return Build.VERSION.SDK_INT >= 17 ? SystemClock.elapsedRealtimeNanos() : SystemClock.uptimeMillis();
    }
}
