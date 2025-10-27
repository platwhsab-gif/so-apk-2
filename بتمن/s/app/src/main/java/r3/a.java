package r3;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.provider.Settings;
import com.pushpole.sdk.internal.log.f;
import g4.c;
import g4.l;
import java.util.Date;

/* loaded from: classes.dex */
public class a implements LocationListener {

    /* renamed from: d, reason: collision with root package name */
    private static volatile a f16346d;

    /* renamed from: a, reason: collision with root package name */
    private boolean f16347a = false;

    /* renamed from: b, reason: collision with root package name */
    private Location f16348b;

    /* renamed from: c, reason: collision with root package name */
    private Context f16349c;

    private a() {
    }

    public static a b(Context context) {
        if (f16346d == null) {
            synchronized (a.class) {
                if (f16346d == null) {
                    f16346d = new a();
                }
            }
        }
        if (context != null) {
            f16346d.f16349c = context;
        }
        return f16346d;
    }

    private static boolean c(Location location, Location location2) {
        if (location2 == null) {
            return true;
        }
        if (location == null) {
            return false;
        }
        if (Math.abs(location2.getTime() - location.getTime()) > 60000) {
            return location.getTime() > location2.getTime();
        }
        if (!location.hasAccuracy() || !location2.hasAccuracy()) {
            return location.getTime() > location2.getTime();
        }
        if (location.getAccuracy() >= location2.getAccuracy() || location2.getAccuracy() / location.getAccuracy() <= 3.0f) {
            return (location2.getAccuracy() >= location.getAccuracy() || location.getAccuracy() / location2.getAccuracy() <= 3.0f) && location.getTime() > location2.getTime();
        }
        return true;
    }

    private void h() throws c {
        Location lastKnownLocation = i().getLastKnownLocation("network");
        if (c(lastKnownLocation, this.f16348b)) {
            this.f16348b = lastKnownLocation;
        }
    }

    private LocationManager i() throws c {
        if (l.a(this.f16349c, "android.permission.ACCESS_COARSE_LOCATION") || l.a(this.f16349c, "android.permission.ACCESS_FINE_LOCATION")) {
            return (LocationManager) this.f16349c.getSystemService("location");
        }
        throw new c("android.permission.ACCESS_COARSE_LOCATION");
    }

    public final Location a() throws c {
        h();
        return this.f16348b;
    }

    public final void d() throws c {
        i().requestSingleUpdate("network", this, this.f16349c.getMainLooper());
    }

    public final boolean e() throws c {
        h();
        return this.f16348b != null && new Date().getTime() - this.f16348b.getTime() < 3600000;
    }

    public final boolean f() {
        try {
            if (l.a(this.f16349c, "android.permission.ACCESS_COARSE_LOCATION") || l.a(this.f16349c, "android.permission.ACCESS_FINE_LOCATION")) {
                return ((LocationManager) this.f16349c.getSystemService("location")).isProviderEnabled("network");
            }
            return false;
        } catch (SecurityException unused) {
            f.t("Network Permissions not given to application", new Object[0]);
            return false;
        }
    }

    public final boolean g() {
        String string = Settings.Secure.getString(this.f16349c.getContentResolver(), "location_providers_allowed");
        f.h("locationProviderAllowed: ".concat(String.valueOf(string)), new Object[0]);
        return string.toLowerCase().contains("network");
    }

    @Override // android.location.LocationListener
    public void onLocationChanged(Location location) {
        f.g("Location received", new com.pushpole.sdk.internal.log.c("Location", location.toString()));
        if (c(location, this.f16348b)) {
            this.f16348b = location;
        }
    }

    @Override // android.location.LocationListener
    public void onProviderDisabled(String str) {
    }

    @Override // android.location.LocationListener
    public void onProviderEnabled(String str) {
    }

    @Override // android.location.LocationListener
    public void onStatusChanged(String str, int i8, Bundle bundle) {
    }
}
