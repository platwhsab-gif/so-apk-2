package y5;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import ir.tapsell.sdk.models.requestModels.ApplicationsState;
import ir.tapsell.sdk.models.requestModels.userExtraInfo.AppInfo;
import ir.tapsell.sdk.models.requestModels.userExtraInfo.UserExtraInfo;
import ir.tapsell.sdk.models.sdkErrorLogModels.SdkErrorTypeEnum;
import ir.tapsell.sdk.utils.GsonHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class a {

    /* renamed from: c, reason: collision with root package name */
    private static a f19156c;

    /* renamed from: a, reason: collision with root package name */
    private Context f19157a;

    /* renamed from: b, reason: collision with root package name */
    private List<AppInfo> f19158b;

    private a(Context context) {
        this.f19157a = context;
    }

    private int a(List<AppInfo> list) {
        return (list == null || list.size() == 0) ? 1 : 2;
    }

    private AppInfo b(String str) {
        try {
            PackageInfo packageInfo = this.f19157a.getPackageManager().getPackageInfo(str, 0);
            return new AppInfo(str, packageInfo.versionCode, 0, packageInfo.firstInstallTime, packageInfo.lastUpdateTime);
        } catch (PackageManager.NameNotFoundException e8) {
            b6.b.g("AppDataProvider", e8);
            return new AppInfo(str, 0, -1, 0L, 0L);
        }
    }

    private ArrayList<AppInfo> c(List<AppInfo> list, List<AppInfo> list2) {
        ArrayList<AppInfo> arrayList = new ArrayList<>();
        for (AppInfo appInfo : list2) {
            boolean z8 = false;
            Iterator<AppInfo> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                AppInfo next = it.next();
                if (appInfo.getPackageName().equals(next.getPackageName())) {
                    if (appInfo.getPackageVersion() != next.getPackageVersion()) {
                        appInfo.setStatus(3);
                        arrayList.add(appInfo);
                    }
                    list.remove(next);
                    z8 = true;
                }
            }
            if (!z8) {
                appInfo.setStatus(1);
                arrayList.add(appInfo);
            }
        }
        if (list.size() > 0) {
            for (AppInfo appInfo2 : list) {
                appInfo2.setStatus(2);
                arrayList.add(appInfo2);
            }
        }
        return arrayList;
    }

    private List<ApplicationInfo> d() {
        try {
            return this.f19157a.getPackageManager().getInstalledApplications(128);
        } catch (Exception unused) {
            return null;
        }
    }

    public static a e(Context context) {
        if (f19156c == null) {
            i(context);
        }
        return f19156c;
    }

    private boolean g(ApplicationInfo applicationInfo) {
        int i8 = applicationInfo.flags;
        return (i8 & 1) == 0 && (i8 & 128) == 0;
    }

    private static synchronized void i(Context context) {
        if (f19156c == null) {
            f19156c = new a(context);
        }
    }

    void f(UserExtraInfo userExtraInfo) {
        try {
            PackageInfo packageInfo = this.f19157a.getPackageManager().getPackageInfo(this.f19157a.getPackageName(), 0);
            userExtraInfo.setAppVersionName(packageInfo.versionName);
            userExtraInfo.setAppVersionCode(packageInfo.versionCode);
        } catch (PackageManager.NameNotFoundException e8) {
            b6.b.f("AppDataProvider", e8.getMessage(), e8);
        }
    }

    public ApplicationsState h() {
        ApplicationsState applicationsState = new ApplicationsState();
        applicationsState.setUserExtraInfo(b.I().h());
        List<AppInfo> listH = ir.tapsell.sdk.c.G().H();
        applicationsState.setSendingType(a(listH));
        List<AppInfo> listJ = j();
        applicationsState.setCurPackages(listJ);
        ArrayList<AppInfo> arrayListC = c(listH, listJ);
        applicationsState.setHasDifferences(arrayListC.size() > 0);
        int i8 = ir.tapsell.sdk.c.G().J().geteType();
        applicationsState.seteType(i8);
        try {
            applicationsState.setEncodedAppList(ir.tapsell.sdk.utils.b.a(i8, GsonHelper.getCustomGson().r(arrayListC)));
        } catch (Exception e8) {
            b6.b.g("AppDataProvider", e8);
            d6.b.a(this.f19157a, "Encoded AppList error : " + e8.getMessage(), SdkErrorTypeEnum.TAPSELL_E_ERROR);
        }
        return applicationsState;
    }

    public List<AppInfo> j() {
        List<ApplicationInfo> listD;
        if (this.f19158b == null) {
            this.f19158b = new ArrayList();
        }
        if (this.f19158b.size() <= 0 && (listD = d()) != null) {
            for (ApplicationInfo applicationInfo : listD) {
                if (g(applicationInfo)) {
                    this.f19158b.add(b(applicationInfo.packageName));
                }
            }
            return this.f19158b;
        }
        return this.f19158b;
    }
}
