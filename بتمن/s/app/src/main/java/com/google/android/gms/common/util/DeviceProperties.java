package com.google.android.gms.common.util;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageManager;
import com.google.android.gms.common.annotation.KeepForSdk;

@KeepForSdk
/* loaded from: classes.dex */
public final class DeviceProperties {

    /* renamed from: a, reason: collision with root package name */
    private static Boolean f6241a;

    /* renamed from: b, reason: collision with root package name */
    private static Boolean f6242b;

    /* renamed from: c, reason: collision with root package name */
    private static Boolean f6243c;

    /* renamed from: d, reason: collision with root package name */
    private static Boolean f6244d;

    private DeviceProperties() {
    }

    @KeepForSdk
    public static boolean a(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (f6244d == null) {
            boolean z8 = false;
            if (PlatformVersion.l() && packageManager.hasSystemFeature("android.hardware.type.automotive")) {
                z8 = true;
            }
            f6244d = Boolean.valueOf(z8);
        }
        return f6244d.booleanValue();
    }

    @KeepForSdk
    @TargetApi(21)
    public static boolean b(Context context) {
        return e(context);
    }

    @KeepForSdk
    @TargetApi(20)
    public static boolean c(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (f6241a == null) {
            boolean z8 = false;
            if (PlatformVersion.h() && packageManager.hasSystemFeature("android.hardware.type.watch")) {
                z8 = true;
            }
            f6241a = Boolean.valueOf(z8);
        }
        return f6241a.booleanValue();
    }

    @KeepForSdk
    @TargetApi(26)
    public static boolean d(Context context) {
        if (c(context)) {
            if (!PlatformVersion.k()) {
                return true;
            }
            if (e(context) && !PlatformVersion.l()) {
                return true;
            }
        }
        return false;
    }

    @TargetApi(21)
    public static boolean e(Context context) {
        if (f6242b == null) {
            boolean z8 = false;
            if (PlatformVersion.i() && context.getPackageManager().hasSystemFeature("cn.google")) {
                z8 = true;
            }
            f6242b = Boolean.valueOf(z8);
        }
        return f6242b.booleanValue();
    }

    public static boolean f(Context context) {
        if (f6243c == null) {
            boolean z8 = true;
            if (!context.getPackageManager().hasSystemFeature("android.hardware.type.iot") && !context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
                z8 = false;
            }
            f6243c = Boolean.valueOf(z8);
        }
        return f6243c.booleanValue();
    }
}
