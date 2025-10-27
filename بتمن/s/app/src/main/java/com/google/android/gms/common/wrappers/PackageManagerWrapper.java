package com.google.android.gms.common.wrappers;

import android.annotation.TargetApi;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Binder;
import android.os.Process;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.PlatformVersion;

@KeepForSdk
/* loaded from: classes.dex */
public class PackageManagerWrapper {

    /* renamed from: a, reason: collision with root package name */
    protected final Context f6274a;

    public PackageManagerWrapper(Context context) {
        this.f6274a = context;
    }

    @KeepForSdk
    public int a(String str) {
        return this.f6274a.checkCallingOrSelfPermission(str);
    }

    @KeepForSdk
    public int b(String str, String str2) {
        return this.f6274a.getPackageManager().checkPermission(str, str2);
    }

    @KeepForSdk
    public ApplicationInfo c(String str, int i8) throws PackageManager.NameNotFoundException {
        return this.f6274a.getPackageManager().getApplicationInfo(str, i8);
    }

    @KeepForSdk
    public CharSequence d(String str) throws PackageManager.NameNotFoundException {
        return this.f6274a.getPackageManager().getApplicationLabel(this.f6274a.getPackageManager().getApplicationInfo(str, 0));
    }

    @KeepForSdk
    public PackageInfo e(String str, int i8) throws PackageManager.NameNotFoundException {
        return this.f6274a.getPackageManager().getPackageInfo(str, i8);
    }

    @KeepForSdk
    public boolean f() {
        String nameForUid;
        if (Binder.getCallingUid() == Process.myUid()) {
            return InstantApps.a(this.f6274a);
        }
        if (!PlatformVersion.l() || (nameForUid = this.f6274a.getPackageManager().getNameForUid(Binder.getCallingUid())) == null) {
            return false;
        }
        return this.f6274a.getPackageManager().isInstantApp(nameForUid);
    }

    @TargetApi(19)
    public final boolean g(int i8, String str) {
        if (PlatformVersion.g()) {
            try {
                AppOpsManager appOpsManager = (AppOpsManager) this.f6274a.getSystemService("appops");
                if (appOpsManager == null) {
                    throw new NullPointerException("context.getSystemService(Context.APP_OPS_SERVICE) is null");
                }
                appOpsManager.checkPackage(i8, str);
                return true;
            } catch (SecurityException unused) {
                return false;
            }
        }
        String[] packagesForUid = this.f6274a.getPackageManager().getPackagesForUid(i8);
        if (str != null && packagesForUid != null) {
            for (String str2 : packagesForUid) {
                if (str.equals(str2)) {
                    return true;
                }
            }
        }
        return false;
    }
}
