package z5;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import ir.tapsell.sdk.models.requestModels.userExtraInfo.GeoInfo;
import ir.tapsell.sdk.models.requestModels.userExtraInfo.UserExtraInfo;
import java.util.ArrayList;
import java.util.List;
import y5.b;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private final Context f19410a;

    public a(Context context) {
        this.f19410a = context;
    }

    private LocationManager a() {
        return (LocationManager) this.f19410a.getSystemService("location");
    }

    private List<String> b(LocationManager locationManager) {
        return locationManager.getProviders(true);
    }

    private void c(Location location) {
        UserExtraInfo userExtraInfoH = b.I().h();
        if (userExtraInfoH.geoList == null) {
            userExtraInfoH.geoList = new ArrayList();
        }
        GeoInfo geoInfo = new GeoInfo();
        geoInfo.accuracy = location.getAccuracy();
        geoInfo.altitude = location.getAltitude();
        geoInfo.latitude = location.getLatitude();
        geoInfo.longitude = location.getLongitude();
        geoInfo.provider = location.getProvider();
        geoInfo.scanTime = location.getTime();
        userExtraInfoH.geoList.add(geoInfo);
    }

    private void e() {
        Location lastKnownLocation;
        LocationManager locationManagerA = a();
        List<String> listB = b(locationManagerA);
        for (int i8 = 0; i8 < listB.size(); i8++) {
            if (!listB.get(i8).equals("passive") && (lastKnownLocation = locationManagerA.getLastKnownLocation(listB.get(i8))) != null) {
                c(lastKnownLocation);
            }
        }
    }

    public void d() {
        e();
    }
}
