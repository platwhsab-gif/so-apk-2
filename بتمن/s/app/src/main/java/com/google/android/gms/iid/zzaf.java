package com.google.android.gms.iid;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Process;
import android.util.Log;
import com.google.android.gms.common.util.PlatformVersion;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class zzaf {

    /* renamed from: c, reason: collision with root package name */
    private static final e<Boolean> f6415c = d.b().a("gcm_iid_use_messenger_ipc", true);

    /* renamed from: d, reason: collision with root package name */
    private static String f6416d = null;

    /* renamed from: e, reason: collision with root package name */
    private static boolean f6417e = false;

    /* renamed from: f, reason: collision with root package name */
    private static int f6418f = 0;

    /* renamed from: g, reason: collision with root package name */
    private static int f6419g = 0;

    /* renamed from: h, reason: collision with root package name */
    private static int f6420h = 0;

    /* renamed from: i, reason: collision with root package name */
    private static BroadcastReceiver f6421i = null;

    /* renamed from: a, reason: collision with root package name */
    private Context f6422a;

    /* renamed from: b, reason: collision with root package name */
    private Map<String, Object> f6423b = new m.a();

    public zzaf(Context context) {
        this.f6422a = context;
    }

    private static boolean a(PackageManager packageManager, String str) {
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 0);
            f6416d = applicationInfo.packageName;
            f6419g = applicationInfo.uid;
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    private static boolean b(PackageManager packageManager, String str, String str2) {
        if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", str) == 0) {
            return a(packageManager, str);
        }
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 56 + String.valueOf(str2).length());
        sb.append("Possible malicious package ");
        sb.append(str);
        sb.append(" declares ");
        sb.append(str2);
        sb.append(" without permission");
        Log.w("InstanceID", sb.toString());
        return false;
    }

    public static String c(Context context) {
        boolean z8;
        String str = f6416d;
        if (str != null) {
            return str;
        }
        f6418f = Process.myUid();
        PackageManager packageManager = context.getPackageManager();
        boolean z9 = true;
        if (!PlatformVersion.l()) {
            Iterator<ResolveInfo> it = packageManager.queryIntentServices(new Intent("com.google.android.c2dm.intent.REGISTER"), 0).iterator();
            while (true) {
                if (!it.hasNext()) {
                    z8 = false;
                    break;
                }
                if (b(packageManager, it.next().serviceInfo.packageName, "com.google.android.c2dm.intent.REGISTER")) {
                    f6417e = false;
                    z8 = true;
                    break;
                }
            }
            if (z8) {
                return f6416d;
            }
        }
        Iterator<ResolveInfo> it2 = packageManager.queryBroadcastReceivers(new Intent("com.google.iid.TOKEN_REQUEST"), 0).iterator();
        while (true) {
            if (!it2.hasNext()) {
                z9 = false;
                break;
            }
            if (b(packageManager, it2.next().activityInfo.packageName, "com.google.iid.TOKEN_REQUEST")) {
                f6417e = true;
                break;
            }
        }
        if (z9) {
            return f6416d;
        }
        Log.w("InstanceID", "Failed to resolve IID implementation package, falling back");
        if (a(packageManager, "com.google.android.gms")) {
            f6417e = PlatformVersion.l();
            return f6416d;
        }
        if (PlatformVersion.i() || !a(packageManager, "com.google.android.gsf")) {
            Log.w("InstanceID", "Google Play services is missing, unable to get tokens");
            return null;
        }
        f6417e = false;
        return f6416d;
    }
}
