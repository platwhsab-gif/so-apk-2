package f4;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.iid.FirebaseInstanceId;
import com.pushpole.sdk.PushPole;
import g4.j;
import o3.n;

@c4.c
@c4.a
/* loaded from: classes.dex */
public class a implements b4.c {

    /* renamed from: a, reason: collision with root package name */
    static boolean f11620a = false;

    @Override // b4.c
    public final int a(Context context, j jVar) {
        try {
            if (f11620a) {
                com.pushpole.sdk.internal.log.f.h("Skipping FCM registration", new Object[0]);
                return b4.d.f2945g;
            }
            z2.a aVar = (z2.a) Tasks.a(FirebaseInstanceId.getInstance(PushPole.k(context)).b());
            if (aVar == null) {
                return b4.d.f2947i;
            }
            String strI0 = aVar.i0();
            String strA = aVar.a();
            if (strA.isEmpty()) {
                com.pushpole.sdk.internal.log.f.m("Obtaining Firebase token failed, will reschedule to try again", new Object[0]);
                Log.w("PushPole", "Obtaining Firebase token failed, rescheduling to try again");
                return b4.d.f2947i;
            }
            k3.f fVarB = k3.f.b(context);
            y3.b.e(fVarB.f14017a).k("$instance_id", strI0);
            try {
                com.pushpole.sdk.internal.log.f.l("Firebase Instance Id ready", new com.pushpole.sdk.internal.log.c("Instance ID", strI0, "Sender ID", fVarB.i(), "Token", strA));
            } catch (Exception e8) {
                com.pushpole.sdk.internal.log.f.t("Failed to get sender id", e8);
            }
            Log.i("PushPole", "Firebase token obtained, starting pushpole registration");
            n nVar = new n(context);
            String strA2 = k3.f.b(nVar.f15389a).a();
            if (!strA.equals(strA2)) {
                new x3.c(nVar.f15389a).d("broadcast");
            }
            PackageInfo packageInfo = null;
            if (k3.f.b(nVar.f15389a).f() != 2 || !strA.equals(strA2)) {
                k3.f.b(nVar.f15389a).e(strA);
                k3.f.b(nVar.f15389a).c(1);
                b4.e.e(nVar.f15389a).h(d.class, null, null);
            }
            try {
                packageInfo = nVar.f15389a.getPackageManager().getPackageInfo(nVar.f15389a.getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException unused) {
                com.pushpole.sdk.internal.log.f.t("Retrieving application package info failed", new Object[0]);
            }
            if (packageInfo != null) {
                y3.b.e(nVar.f15389a).i("$latest_registered_version", packageInfo.versionCode);
            }
            f11620a = true;
            return b4.d.f2945g;
        } catch (Exception e9) {
            com.pushpole.sdk.internal.log.f.p("Registering FCM failed - " + e9.getLocalizedMessage(), new com.pushpole.sdk.internal.log.c("Message", e9.getMessage()));
            Log.e("PushPole", "Obtaining FCM token failed: " + e9.getLocalizedMessage(), e9);
            return b4.d.f2947i;
        }
    }
}
