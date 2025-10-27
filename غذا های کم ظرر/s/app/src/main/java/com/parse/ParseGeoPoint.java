package com.parse;

import android.location.Criteria;

/* loaded from: classes.dex */
public class ParseGeoPoint {
    static double EARTH_MEAN_RADIUS_KM = 6371.0d;
    static double EARTH_MEAN_RADIUS_MILE = 3958.8d;
    private double latitude = 0.0d;
    private double longitude = 0.0d;

    public ParseGeoPoint() {
    }

    public ParseGeoPoint(double latitude, double longitude) {
        setLatitude(latitude);
        setLongitude(longitude);
    }

    public void setLatitude(double latitude) {
        if (latitude > 90.0d || latitude < -90.0d) {
            throw new IllegalArgumentException("Latitude must be within the range (-90.0, 90.0).");
        }
        this.latitude = latitude;
    }

    public double getLatitude() {
        return this.latitude;
    }

    public void setLongitude(double longitude) {
        if (longitude > 180.0d || longitude < -180.0d) {
            throw new IllegalArgumentException("Longitude must be within the range (-180.0, 180.0).");
        }
        this.longitude = longitude;
    }

    public double getLongitude() {
        return this.longitude;
    }

    public double distanceInRadiansTo(ParseGeoPoint point) {
        double lat1rad = this.latitude * 0.017453292519943295d;
        double long1rad = this.longitude * 0.017453292519943295d;
        double lat2rad = point.getLatitude() * 0.017453292519943295d;
        double long2rad = point.getLongitude() * 0.017453292519943295d;
        double deltaLat = lat1rad - lat2rad;
        double deltaLong = long1rad - long2rad;
        double sinDeltaLatDiv2 = Math.sin(deltaLat / 2.0d);
        double sinDeltaLongDiv2 = Math.sin(deltaLong / 2.0d);
        double a = (sinDeltaLatDiv2 * sinDeltaLatDiv2) + (Math.cos(lat1rad) * Math.cos(lat2rad) * sinDeltaLongDiv2 * sinDeltaLongDiv2);
        return 2.0d * Math.asin(Math.sqrt(Math.min(1.0d, a)));
    }

    public double distanceInKilometersTo(ParseGeoPoint point) {
        return distanceInRadiansTo(point) * EARTH_MEAN_RADIUS_KM;
    }

    public double distanceInMilesTo(ParseGeoPoint point) {
        return distanceInRadiansTo(point) * EARTH_MEAN_RADIUS_MILE;
    }

    public static void getCurrentLocationInBackground(long timeout, LocationCallback callback) {
        Criteria criteria = new Criteria();
        criteria.setAccuracy(0);
        criteria.setPowerRequirement(0);
        getCurrentLocationInBackground(timeout, criteria, callback);
    }

    public static void getCurrentLocationInBackground(long timeout, Criteria criteria, LocationCallback callback) {
        Task<ParseGeoPoint> task = LocationNotifier.getCurrentLocationAsync(timeout, criteria);
        Parse.callbackOnMainThreadAsync(task, callback);
    }
}
