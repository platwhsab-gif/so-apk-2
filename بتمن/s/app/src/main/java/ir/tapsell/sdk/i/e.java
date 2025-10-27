package ir.tapsell.sdk.i;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import java.sql.Timestamp;
import java.util.Date;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public class e {

    /* renamed from: h, reason: collision with root package name */
    private static Application.ActivityLifecycleCallbacks f13266h;

    /* renamed from: b, reason: collision with root package name */
    private Context f13268b;

    /* renamed from: a, reason: collision with root package name */
    boolean f13267a = false;

    /* renamed from: c, reason: collision with root package name */
    private boolean f13269c = false;

    /* renamed from: e, reason: collision with root package name */
    private Executor f13271e = Executors.newSingleThreadExecutor();

    /* renamed from: g, reason: collision with root package name */
    private boolean f13273g = false;

    /* renamed from: d, reason: collision with root package name */
    private HashMap<String, Long> f13270d = new HashMap<>();

    /* renamed from: f, reason: collision with root package name */
    private HashMap<String, c> f13272f = new HashMap<>();

    class a implements Application.ActivityLifecycleCallbacks {
        a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            e.this.n("Activity " + activity.getLocalClassName() + " paused!");
            e.this.f13270d.put(activity.getLocalClassName(), Long.valueOf(new Date().getTime()));
            e.this.n(activity.getLocalClassName() + " was added to map at " + new Timestamp(((Long) e.this.f13270d.get(activity.getLocalClassName())).longValue()));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            e.this.n("Activity " + activity.getLocalClassName() + " resumed");
            if (e.this.f13269c) {
                boolean zG = e.this.g(activity.getLocalClassName());
                e.this.n(zG ? "Checking purchases." : "Not checking purchases.");
                if (zG) {
                    e.this.c("MYKET", "inapp");
                    e.this.c("BAZAAR", "inapp");
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }

    public class b implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        private c f13275g;

        /* renamed from: h, reason: collision with root package name */
        private String f13276h;

        public b(c cVar, String str) {
            this.f13275g = cVar;
            this.f13276h = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f13275g.n(this.f13276h);
            } catch (d e8) {
                e.this.n(e8.f13265g.f13279b);
            }
        }
    }

    public e(Application application) {
        this.f13268b = application.getApplicationContext();
        j();
        if (this.f13269c) {
            k();
            p();
            if (this.f13273g) {
                m();
                a(application);
            }
        }
    }

    private void a(Application application) {
        if (this.f13269c) {
            application.registerActivityLifecycleCallbacks(f13266h);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str, String str2) {
        if (this.f13272f.containsKey(str)) {
            this.f13271e.execute(new b(this.f13272f.get(str), str2));
        }
    }

    private boolean d() {
        boolean zD = ir.tapsell.sdk.utils.g.d("com.farsitel.bazaar", this.f13268b.getPackageManager());
        n(zD ? "Bazaar was installed" : "Bazaar is not installed on this device");
        return zD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g(String str) {
        Long l8 = this.f13270d.get(str);
        if (l8 == null) {
            return false;
        }
        long time = new Date().getTime() - l8.longValue();
        this.f13270d.remove(str);
        return time > 5000;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void j() {
        /*
            r1 = this;
            java.lang.String r0 = "com.android.vending.billing.IInAppBillingService$Stub"
            boolean r0 = ir.tapsell.sdk.utils.g.h(r0)
            if (r0 == 0) goto L17
            android.content.Context r0 = r1.f13268b
            boolean r0 = ir.tapsell.sdk.utils.e.c(r0)
            if (r0 == 0) goto L14
            r0 = 1
            r1.f13269c = r0
            goto L1c
        L14:
            java.lang.String r0 = "This app does not have in app billing permission."
            goto L19
        L17:
            java.lang.String r0 = "This app doesn't use in app billing service."
        L19:
            r1.n(r0)
        L1c:
            boolean r0 = r1.f13269c
            if (r0 != 0) goto L25
            java.lang.String r0 = "Can't use TapsellIABManager"
            r1.n(r0)
        L25:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ir.tapsell.sdk.i.e.j():void");
    }

    private void k() {
        if (d() && l("BAZAAR")) {
            n("Trying to setup bazaar.");
            this.f13272f.put("BAZAAR", new c("BAZAAR", "ir.cafebazaar.pardakht.InAppBillingService.BIND", "com.farsitel.bazaar", this.f13268b));
            this.f13273g = true;
        }
        if (o() && l("MYKET")) {
            n("Trying to setup myket.");
            this.f13272f.put("MYKET", new c("MYKET", "ir.mservices.market.InAppBillingService.BIND", "ir.mservices.market", this.f13268b));
            this.f13273g = true;
        }
    }

    private void m() {
        if (this.f13269c) {
            f13266h = new a();
        }
    }

    private boolean o() {
        boolean zD = ir.tapsell.sdk.utils.g.d("ir.mservices.market", this.f13268b.getPackageManager());
        n(zD ? "Myket was installed" : "Myket is not installed on this device");
        return zD;
    }

    private void p() {
        if (this.f13272f.containsKey("BAZAAR")) {
            this.f13272f.get("BAZAAR").m();
        }
        if (this.f13272f.containsKey("MYKET")) {
            this.f13272f.get("MYKET").m();
        }
    }

    public String h(String str) {
        str.hashCode();
        return !str.equals("MYKET") ? !str.equals("BAZAAR") ? "" : "com.farsitel.bazaar.permission.PAY_THROUGH_BAZAAR" : "ir.mservices.market.BILLING";
    }

    public boolean l(String str) {
        if (androidx.core.content.a.a(this.f13268b, h(str)) == 0) {
            n(str + " has permission");
            return true;
        }
        n(str + " does not have permission");
        return false;
    }

    void n(String str) {
        if (this.f13267a) {
            Log.d("TapsellIabManager", str);
        }
    }
}
