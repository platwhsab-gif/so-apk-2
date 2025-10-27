package com.evernote.android.job;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import com.evernote.android.job.gcm.PlatformGcmService;
import com.google.android.gms.common.GoogleApiAvailability;
import java.util.List;

/* loaded from: classes.dex */
final class a {

    /* renamed from: d, reason: collision with root package name */
    private static boolean f4289d;

    /* renamed from: a, reason: collision with root package name */
    private static final o0.d f4286a = new o0.d("GcmAvailableHelper");

    /* renamed from: c, reason: collision with root package name */
    private static int f4288c = -1;

    /* renamed from: b, reason: collision with root package name */
    private static final boolean f4287b = true;

    private static boolean a(List<ResolveInfo> list) {
        if (list != null && !list.isEmpty()) {
            for (ResolveInfo resolveInfo : list) {
                ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                if (serviceInfo != null && "com.google.android.gms.permission.BIND_NETWORK_TASK_SERVICE".equals(serviceInfo.permission) && resolveInfo.serviceInfo.exported) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean b(Context context) {
        try {
            if (!f4289d) {
                f4289d = true;
                d(context, f4287b);
            }
            if (f4287b && GoogleApiAvailability.p().i(context) == 0) {
                return c(context) == 0;
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static int c(Context context) {
        if (f4288c < 0) {
            synchronized (c.class) {
                if (f4288c < 0) {
                    if (!a(context.getPackageManager().queryIntentServices(new Intent(context, (Class<?>) PlatformGcmService.class), 0))) {
                        f4288c = 1;
                        return 1;
                    }
                    Intent intent = new Intent("com.google.android.gms.gcm.ACTION_TASK_READY");
                    intent.setPackage(context.getPackageName());
                    if (!a(context.getPackageManager().queryIntentServices(intent, 0))) {
                        f4288c = 1;
                        return 1;
                    }
                    f4288c = 0;
                }
            }
        }
        return f4288c;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0040 A[Catch: all -> 0x0048, TRY_LEAVE, TryCatch #0 {all -> 0x0048, blocks: (B:2:0x0000, B:9:0x0033, B:10:0x003a, B:12:0x0040), top: B:16:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void d(android.content.Context r4, boolean r5) {
        /*
            android.content.pm.PackageManager r0 = r4.getPackageManager()     // Catch: java.lang.Throwable -> L48
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L48
            r1.<init>()     // Catch: java.lang.Throwable -> L48
            java.lang.Class<n0.a> r2 = n0.a.class
            java.lang.Package r2 = r2.getPackage()     // Catch: java.lang.Throwable -> L48
            java.lang.String r2 = r2.getName()     // Catch: java.lang.Throwable -> L48
            r1.append(r2)     // Catch: java.lang.Throwable -> L48
            java.lang.String r2 = ".PlatformGcmService"
            r1.append(r2)     // Catch: java.lang.Throwable -> L48
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L48
            android.content.ComponentName r2 = new android.content.ComponentName     // Catch: java.lang.Throwable -> L48
            r2.<init>(r4, r1)     // Catch: java.lang.Throwable -> L48
            int r4 = r0.getComponentEnabledSetting(r2)     // Catch: java.lang.Throwable -> L48
            r1 = 1
            if (r4 == 0) goto L3e
            r3 = 2
            if (r4 == r1) goto L31
            if (r4 == r3) goto L3e
            goto L48
        L31:
            if (r5 != 0) goto L48
            r0.setComponentEnabledSetting(r2, r3, r1)     // Catch: java.lang.Throwable -> L48
            o0.d r4 = com.evernote.android.job.a.f4286a     // Catch: java.lang.Throwable -> L48
            java.lang.String r5 = "GCM service disabled"
        L3a:
            r4.h(r5)     // Catch: java.lang.Throwable -> L48
            goto L48
        L3e:
            if (r5 == 0) goto L48
            r0.setComponentEnabledSetting(r2, r1, r1)     // Catch: java.lang.Throwable -> L48
            o0.d r4 = com.evernote.android.job.a.f4286a     // Catch: java.lang.Throwable -> L48
            java.lang.String r5 = "GCM service enabled"
            goto L3a
        L48:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.evernote.android.job.a.d(android.content.Context, boolean):void");
    }
}
