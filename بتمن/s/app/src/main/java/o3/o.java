package o3;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import com.pushpole.sdk.Constants;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class o implements n3.a {

    /* renamed from: a, reason: collision with root package name */
    private Context f15392a;

    public o(Context context) {
        this.f15392a = context;
    }

    private g4.j b() {
        List<ResolveInfo> listQueryBroadcastReceivers = this.f15392a.getPackageManager().queryBroadcastReceivers(new Intent("com.google.android.c2dm.intent.RECEIVE"), 0);
        g4.d dVar = new g4.d();
        Iterator<ResolveInfo> it = listQueryBroadcastReceivers.iterator();
        while (it.hasNext()) {
            ActivityInfo activityInfo = it.next().activityInfo;
            if (activityInfo != null && activityInfo.packageName.equals(this.f15392a.getPackageName())) {
                dVar.add(activityInfo.name);
            }
        }
        g4.j jVar = new g4.j();
        jVar.put(Constants.a("\u0085xvx|\u0089x\u0085\u0086"), dVar);
        try {
            PackageInfo packageInfo = this.f15392a.getPackageManager().getPackageInfo(this.f15392a.getPackageName(), 0);
            jVar.put(Constants.a("t\u0083\u0083r\u0089x\u0085\u0086|\u0082\u0081"), packageInfo.versionName);
            jVar.n(Constants.a("t\u0089rv\u0082wx"), packageInfo.versionCode);
        } catch (PackageManager.NameNotFoundException unused) {
            com.pushpole.sdk.internal.log.f.q("retrieving app version failed.", new Object[0]);
        }
        return jVar;
    }

    @Override // n3.a
    public final void a(t3.h hVar) {
        w3.c.a(this.f15392a).d(Constants.a("\u0087EK"), b());
    }
}
