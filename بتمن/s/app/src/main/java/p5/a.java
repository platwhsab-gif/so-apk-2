package p5;

import a5.a;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import i5.c;
import i5.j;
import i5.k;
import java.util.HashMap;

/* loaded from: classes.dex */
public class a implements k.c, a5.a {

    /* renamed from: g, reason: collision with root package name */
    private Context f15944g;

    /* renamed from: h, reason: collision with root package name */
    private k f15945h;

    private static long a(PackageInfo packageInfo) {
        return Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode;
    }

    private void b(Context context, c cVar) {
        this.f15944g = context;
        k kVar = new k(cVar, "plugins.flutter.io/package_info");
        this.f15945h = kVar;
        kVar.e(this);
    }

    @Override // i5.k.c
    public void F(j jVar, k.d dVar) {
        try {
            if (jVar.f12313a.equals("getAll")) {
                PackageManager packageManager = this.f15944g.getPackageManager();
                PackageInfo packageInfo = packageManager.getPackageInfo(this.f15944g.getPackageName(), 0);
                HashMap map = new HashMap();
                map.put("appName", packageInfo.applicationInfo.loadLabel(packageManager).toString());
                map.put("packageName", this.f15944g.getPackageName());
                map.put("version", packageInfo.versionName);
                map.put("buildNumber", String.valueOf(a(packageInfo)));
                dVar.a(map);
            } else {
                dVar.c();
            }
        } catch (PackageManager.NameNotFoundException e8) {
            dVar.b("Name not found", e8.getMessage(), null);
        }
    }

    @Override // a5.a
    public void c(a.b bVar) {
        b(bVar.a(), bVar.b());
    }

    @Override // a5.a
    public void j(a.b bVar) {
        this.f15944g = null;
        this.f15945h.e(null);
        this.f15945h = null;
    }
}
