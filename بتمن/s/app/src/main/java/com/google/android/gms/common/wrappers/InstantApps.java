package com.google.android.gms.common.wrappers;

import android.content.Context;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.PlatformVersion;

@KeepForSdk
/* loaded from: classes.dex */
public class InstantApps {

    /* renamed from: a, reason: collision with root package name */
    private static Context f6272a;

    /* renamed from: b, reason: collision with root package name */
    private static Boolean f6273b;

    @KeepForSdk
    public static synchronized boolean a(Context context) {
        Boolean boolValueOf;
        Boolean bool;
        Context applicationContext = context.getApplicationContext();
        Context context2 = f6272a;
        if (context2 != null && (bool = f6273b) != null && context2 == applicationContext) {
            return bool.booleanValue();
        }
        f6273b = null;
        if (!PlatformVersion.l()) {
            try {
                context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                f6273b = Boolean.TRUE;
            } catch (ClassNotFoundException unused) {
                boolValueOf = Boolean.FALSE;
            }
            f6272a = applicationContext;
            return f6273b.booleanValue();
        }
        boolValueOf = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
        f6273b = boolValueOf;
        f6272a = applicationContext;
        return f6273b.booleanValue();
    }
}
