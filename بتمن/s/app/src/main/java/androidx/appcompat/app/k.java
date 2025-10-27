package androidx.appcompat.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import java.util.Calendar;

/* loaded from: classes.dex */
class k {

    /* renamed from: d, reason: collision with root package name */
    private static k f858d;

    /* renamed from: a, reason: collision with root package name */
    private final Context f859a;

    /* renamed from: b, reason: collision with root package name */
    private final LocationManager f860b;

    /* renamed from: c, reason: collision with root package name */
    private final a f861c = new a();

    private static class a {

        /* renamed from: a, reason: collision with root package name */
        boolean f862a;

        /* renamed from: b, reason: collision with root package name */
        long f863b;

        /* renamed from: c, reason: collision with root package name */
        long f864c;

        /* renamed from: d, reason: collision with root package name */
        long f865d;

        /* renamed from: e, reason: collision with root package name */
        long f866e;

        /* renamed from: f, reason: collision with root package name */
        long f867f;

        a() {
        }
    }

    k(Context context, LocationManager locationManager) {
        this.f859a = context;
        this.f860b = locationManager;
    }

    static k a(Context context) {
        if (f858d == null) {
            Context applicationContext = context.getApplicationContext();
            f858d = new k(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
        }
        return f858d;
    }

    @SuppressLint({"MissingPermission"})
    private Location b() {
        Location locationC = androidx.core.content.b.b(this.f859a, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? c("network") : null;
        Location locationC2 = androidx.core.content.b.b(this.f859a, "android.permission.ACCESS_FINE_LOCATION") == 0 ? c("gps") : null;
        return (locationC2 == null || locationC == null) ? locationC2 != null ? locationC2 : locationC : locationC2.getTime() > locationC.getTime() ? locationC2 : locationC;
    }

    private Location c(String str) {
        try {
            if (this.f860b.isProviderEnabled(str)) {
                return this.f860b.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e8) {
            Log.d("TwilightManager", "Failed to get last known location", e8);
            return null;
        }
    }

    private boolean e() {
        return this.f861c.f867f > System.currentTimeMillis();
    }

    private void f(Location location) {
        long j8;
        a aVar = this.f861c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        j jVarB = j.b();
        jVarB.a(jCurrentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
        long j9 = jVarB.f855a;
        jVarB.a(jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z8 = jVarB.f857c == 1;
        long j10 = jVarB.f856b;
        long j11 = jVarB.f855a;
        boolean z9 = z8;
        jVarB.a(86400000 + jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
        long j12 = jVarB.f856b;
        if (j10 == -1 || j11 == -1) {
            j8 = 43200000 + jCurrentTimeMillis;
        } else {
            j8 = (jCurrentTimeMillis > j11 ? 0 + j12 : jCurrentTimeMillis > j10 ? 0 + j11 : 0 + j10) + 60000;
        }
        aVar.f862a = z9;
        aVar.f863b = j9;
        aVar.f864c = j10;
        aVar.f865d = j11;
        aVar.f866e = j12;
        aVar.f867f = j8;
    }

    boolean d() {
        a aVar = this.f861c;
        if (e()) {
            return aVar.f862a;
        }
        Location locationB = b();
        if (locationB != null) {
            f(locationB);
            return aVar.f862a;
        }
        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
        int i8 = Calendar.getInstance().get(11);
        return i8 < 6 || i8 >= 22;
    }
}
