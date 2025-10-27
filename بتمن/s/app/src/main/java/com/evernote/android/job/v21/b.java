package com.evernote.android.job.v21;

import android.annotation.TargetApi;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import com.evernote.android.job.l;
import com.evernote.android.job.v14.PlatformAlarmServiceExact;
import java.util.concurrent.TimeUnit;
import o0.d;

@TargetApi(21)
/* loaded from: classes.dex */
final class b {

    /* renamed from: a, reason: collision with root package name */
    private static final d f4402a = new d("TransientBundleCompat");

    public static void a(Context context, int i8, PendingIntent pendingIntent) {
        if (pendingIntent == null) {
            try {
                pendingIntent = PendingIntent.getService(context, i8, PlatformAlarmServiceExact.c(context, i8, null), 536870912);
                if (pendingIntent == null) {
                    return;
                }
            } catch (Exception e8) {
                f4402a.f(e8);
                return;
            }
        }
        ((AlarmManager) context.getSystemService("alarm")).cancel(pendingIntent);
        pendingIntent.cancel();
    }

    public static boolean b(Context context, int i8) {
        return PendingIntent.getService(context, i8, PlatformAlarmServiceExact.c(context, i8, null), 536870912) != null;
    }

    public static void c(Context context, l lVar) {
        PendingIntent service = PendingIntent.getService(context, lVar.m(), PlatformAlarmServiceExact.c(context, lVar.m(), lVar.s()), 134217728);
        ((AlarmManager) context.getSystemService("alarm")).setExact(1, System.currentTimeMillis() + TimeUnit.DAYS.toMillis(1000L), service);
    }

    public static boolean d(Context context, l lVar) {
        PendingIntent service = PendingIntent.getService(context, lVar.m(), PlatformAlarmServiceExact.c(context, lVar.m(), null), 536870912);
        if (service == null) {
            return false;
        }
        try {
            f4402a.i("Delegating transient job %s to API 14", lVar);
            service.send();
            if (!lVar.w()) {
                a(context, lVar.m(), service);
            }
            return true;
        } catch (PendingIntent.CanceledException e8) {
            f4402a.f(e8);
            return false;
        }
    }
}
