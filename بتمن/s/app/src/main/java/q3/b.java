package q3;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private Context f16116a;

    public b(Context context) {
        this.f16116a = context;
    }

    public final List<a> a() {
        ArrayList arrayList = new ArrayList();
        PackageManager packageManager = this.f16116a.getPackageManager();
        for (PackageInfo packageInfo : packageManager.getInstalledPackages(0)) {
            if ((packageInfo.applicationInfo.flags & 1) != 1) {
                a aVar = new a();
                aVar.f16108g = packageInfo.packageName;
                aVar.f16109h = packageInfo.versionName;
                aVar.f16110i = packageInfo.firstInstallTime;
                aVar.f16111j = packageInfo.lastUpdateTime;
                aVar.f16113l = String.valueOf(packageInfo.applicationInfo.nonLocalizedLabel);
                aVar.f16115n = b(packageInfo.packageName);
                try {
                    aVar.f16112k = packageManager.getInstallerPackageName(packageInfo.packageName);
                } catch (IllegalArgumentException unused) {
                }
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    public final boolean b(String str) {
        PackageManager packageManager = this.f16116a.getPackageManager();
        Intent intent = new Intent();
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.setPackage(str);
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 131584);
        if (listQueryIntentActivities == null || listQueryIntentActivities.size() == 0) {
            return true;
        }
        for (ResolveInfo resolveInfo : listQueryIntentActivities) {
            if (resolveInfo.activityInfo.packageName.equals(str)) {
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                int componentEnabledSetting = this.f16116a.getPackageManager().getComponentEnabledSetting(new ComponentName(activityInfo.packageName, activityInfo.name));
                if (componentEnabledSetting == 0) {
                    return !resolveInfo.activityInfo.isEnabled();
                }
                if (2 == componentEnabledSetting || 4 == componentEnabledSetting) {
                    return true;
                }
            }
        }
        return false;
    }

    public final String c() {
        try {
            return this.f16116a.getPackageManager().getInstallerPackageName(this.f16116a.getPackageName());
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }
}
