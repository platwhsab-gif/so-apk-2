package com.google.android.gms.common;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.HideFirstParty;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.util.DeviceProperties;
import com.google.android.gms.common.wrappers.Wrappers;

@ShowFirstParty
@KeepForSdk
/* loaded from: classes.dex */
public class GoogleApiAvailabilityLight {

    /* renamed from: a, reason: collision with root package name */
    @KeepForSdk
    public static final int f5487a = GooglePlayServicesUtilLight.f5492a;

    /* renamed from: b, reason: collision with root package name */
    private static final GoogleApiAvailabilityLight f5488b = new GoogleApiAvailabilityLight();

    @KeepForSdk
    GoogleApiAvailabilityLight() {
    }

    @KeepForSdk
    public static GoogleApiAvailabilityLight h() {
        return f5488b;
    }

    @KeepForSdk
    public void a(Context context) {
        GooglePlayServicesUtilLight.a(context);
    }

    @ShowFirstParty
    @KeepForSdk
    public int b(Context context) {
        return GooglePlayServicesUtilLight.b(context);
    }

    @ShowFirstParty
    @KeepForSdk
    @Deprecated
    public Intent c(int i8) {
        return d(null, i8, null);
    }

    @ShowFirstParty
    @KeepForSdk
    public Intent d(Context context, int i8, String str) {
        if (i8 != 1 && i8 != 2) {
            if (i8 != 3) {
                return null;
            }
            return com.google.android.gms.common.internal.zzt.c("com.google.android.gms");
        }
        if (context != null && DeviceProperties.d(context)) {
            return com.google.android.gms.common.internal.zzt.a();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("gcore_");
        sb.append(f5487a);
        sb.append("-");
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
        }
        sb.append("-");
        if (context != null) {
            sb.append(context.getPackageName());
        }
        sb.append("-");
        if (context != null) {
            try {
                sb.append(Wrappers.a(context).e(context.getPackageName(), 0).versionCode);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return com.google.android.gms.common.internal.zzt.b("com.google.android.gms", sb.toString());
    }

    @KeepForSdk
    public PendingIntent e(Context context, int i8, int i9) {
        return f(context, i8, i9, null);
    }

    @ShowFirstParty
    @KeepForSdk
    public PendingIntent f(Context context, int i8, int i9, String str) {
        Intent intentD = d(context, i8, str);
        if (intentD == null) {
            return null;
        }
        return com.google.android.gms.internal.common.zzd.a(context, i9, intentD, com.google.android.gms.internal.common.zzd.f10111a | 134217728);
    }

    @KeepForSdk
    public String g(int i8) {
        return GooglePlayServicesUtilLight.c(i8);
    }

    @HideFirstParty
    @KeepForSdk
    public int i(Context context) {
        return j(context, f5487a);
    }

    @KeepForSdk
    public int j(Context context, int i8) {
        int iF = GooglePlayServicesUtilLight.f(context, i8);
        if (GooglePlayServicesUtilLight.g(context, iF)) {
            return 18;
        }
        return iF;
    }

    @ShowFirstParty
    @KeepForSdk
    public boolean k(Context context, int i8) {
        return GooglePlayServicesUtilLight.g(context, i8);
    }

    @KeepForSdk
    public boolean l(Context context, String str) {
        return GooglePlayServicesUtilLight.j(context, str);
    }

    @KeepForSdk
    public boolean m(int i8) {
        return GooglePlayServicesUtilLight.i(i8);
    }
}
