package com.evernote.android.job;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import android.util.SparseArray;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
final class o {

    /* renamed from: a, reason: collision with root package name */
    private static final o0.d f4382a = new o0.d("WakeLockUtil");

    /* renamed from: b, reason: collision with root package name */
    private static final SparseArray<PowerManager.WakeLock> f4383b = new SparseArray<>();

    /* renamed from: c, reason: collision with root package name */
    private static int f4384c = 1;

    static PowerManager.WakeLock a(Context context, String str, long j8) {
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(1, str);
        wakeLockNewWakeLock.setReferenceCounted(false);
        if (b(context, wakeLockNewWakeLock, j8)) {
            return wakeLockNewWakeLock;
        }
        return null;
    }

    static boolean b(Context context, PowerManager.WakeLock wakeLock, long j8) {
        if (wakeLock == null || wakeLock.isHeld() || !o0.g.c(context)) {
            return false;
        }
        try {
            wakeLock.acquire(j8);
            return true;
        } catch (Exception e8) {
            f4382a.f(e8);
            return false;
        }
    }

    public static boolean c(Intent intent) {
        int intExtra;
        if (intent == null || (intExtra = intent.getIntExtra("com.evernote.android.job.wakelockid", 0)) == 0) {
            return false;
        }
        SparseArray<PowerManager.WakeLock> sparseArray = f4383b;
        synchronized (sparseArray) {
            d(sparseArray.get(intExtra));
            sparseArray.remove(intExtra);
        }
        return true;
    }

    static void d(PowerManager.WakeLock wakeLock) {
        if (wakeLock != null) {
            try {
                if (wakeLock.isHeld()) {
                    wakeLock.release();
                }
            } catch (Exception e8) {
                f4382a.f(e8);
            }
        }
    }

    public static ComponentName e(Context context, Intent intent) {
        SparseArray<PowerManager.WakeLock> sparseArray = f4383b;
        synchronized (sparseArray) {
            int i8 = f4384c;
            int i9 = i8 + 1;
            f4384c = i9;
            if (i9 <= 0) {
                f4384c = 1;
            }
            intent.putExtra("com.evernote.android.job.wakelockid", i8);
            ComponentName componentNameStartService = context.startService(intent);
            if (componentNameStartService == null) {
                return null;
            }
            PowerManager.WakeLock wakeLockA = a(context, "wake:" + componentNameStartService.flattenToShortString(), TimeUnit.MINUTES.toMillis(3L));
            if (wakeLockA != null) {
                sparseArray.put(i8, wakeLockA);
            }
            return componentNameStartService;
        }
    }
}
