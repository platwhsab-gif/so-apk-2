package com.google.android.gms.iid;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@Deprecated
/* loaded from: classes.dex */
public class InstanceID {

    /* renamed from: c, reason: collision with root package name */
    private static Map<String, InstanceID> f6393c = new m.a();

    /* renamed from: d, reason: collision with root package name */
    private static long f6394d = TimeUnit.DAYS.toSeconds(7);

    /* renamed from: e, reason: collision with root package name */
    private static zzak f6395e;

    /* renamed from: f, reason: collision with root package name */
    private static zzaf f6396f;

    /* renamed from: g, reason: collision with root package name */
    private static String f6397g;

    /* renamed from: a, reason: collision with root package name */
    private Context f6398a;

    /* renamed from: b, reason: collision with root package name */
    private String f6399b;

    private InstanceID(Context context, String str) {
        this.f6399b = "";
        this.f6398a = context.getApplicationContext();
        this.f6399b = str;
    }

    @KeepForSdk
    public static synchronized InstanceID a(Context context, Bundle bundle) {
        InstanceID instanceID;
        String string = bundle == null ? "" : bundle.getString("subtype");
        if (string == null) {
            string = "";
        }
        Context applicationContext = context.getApplicationContext();
        if (f6395e == null) {
            String packageName = applicationContext.getPackageName();
            StringBuilder sb = new StringBuilder(String.valueOf(packageName).length() + 73);
            sb.append("Instance ID SDK is deprecated, ");
            sb.append(packageName);
            sb.append(" should update to use Firebase Instance ID");
            Log.w("InstanceID", sb.toString());
            f6395e = new zzak(applicationContext);
            f6396f = new zzaf(applicationContext);
        }
        f6397g = Integer.toString(b(applicationContext));
        instanceID = f6393c.get(string);
        if (instanceID == null) {
            instanceID = new InstanceID(applicationContext, string);
            f6393c.put(string, instanceID);
        }
        return instanceID;
    }

    static int b(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e8) {
            String strValueOf = String.valueOf(e8);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 38);
            sb.append("Never happens: can't find own package ");
            sb.append(strValueOf);
            Log.w("InstanceID", sb.toString());
            return 0;
        }
    }

    public static zzak d() {
        return f6395e;
    }

    final void c() {
        f6395e.c(this.f6399b);
    }
}
