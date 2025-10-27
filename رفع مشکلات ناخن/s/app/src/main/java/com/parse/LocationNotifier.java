package com.parse;

import android.location.Criteria;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
class LocationNotifier {
    private static Location fakeLocation = null;
    public static final String testProviderName = "Test";

    LocationNotifier() {
    }

    static Task<ParseGeoPoint> getCurrentLocationAsync(long timeout, Criteria criteria) {
        Parse.checkContext();
        final Task<ParseGeoPoint>.TaskCompletionSource tcs = Task.create();
        final Capture<ScheduledFuture<?>> timeoutFuture = new Capture<>();
        final LocationManager manager = (LocationManager) Parse.applicationContext.getSystemService("location");
        final LocationListener listener = new LocationListener() { // from class: com.parse.LocationNotifier.1
            @Override // android.location.LocationListener
            public void onLocationChanged(Location location) {
                ((ScheduledFuture) timeoutFuture.get()).cancel(true);
                ParseGeoPoint geoPoint = null;
                if (location != null) {
                    geoPoint = new ParseGeoPoint(location.getLatitude(), location.getLongitude());
                }
                tcs.trySetResult(geoPoint);
                manager.removeUpdates(this);
            }

            @Override // android.location.LocationListener
            public void onProviderDisabled(String provider) {
            }

            @Override // android.location.LocationListener
            public void onProviderEnabled(String provider) {
            }

            @Override // android.location.LocationListener
            public void onStatusChanged(String provider, int status, Bundle extras) {
            }
        };
        timeoutFuture.set(Parse.getScheduledExecutor().schedule(new Runnable() { // from class: com.parse.LocationNotifier.2
            @Override // java.lang.Runnable
            public void run() {
                tcs.trySetError(new ParseException(ParseException.TIMEOUT, "location fetch timed out"));
                manager.removeUpdates(listener);
            }
        }, timeout, TimeUnit.MILLISECONDS));
        String providerName = manager.getBestProvider(criteria, true);
        if (providerName != null) {
            manager.requestLocationUpdates(providerName, 0L, 0.0f, listener);
        }
        if (fakeLocation != null) {
            listener.onLocationChanged(fakeLocation);
        }
        return tcs.getTask();
    }

    static void setFakeLocation(Location location) {
        fakeLocation = location;
    }
}
