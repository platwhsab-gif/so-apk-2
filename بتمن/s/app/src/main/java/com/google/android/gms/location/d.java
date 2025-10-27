package com.google.android.gms.location;

import java.util.Comparator;

/* loaded from: classes.dex */
final class d implements Comparator<DetectedActivity> {
    d() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(DetectedActivity detectedActivity, DetectedActivity detectedActivity2) {
        DetectedActivity detectedActivity3 = detectedActivity;
        DetectedActivity detectedActivity4 = detectedActivity2;
        int iCompareTo = Integer.valueOf(detectedActivity4.r()).compareTo(Integer.valueOf(detectedActivity3.r()));
        return iCompareTo == 0 ? Integer.valueOf(detectedActivity3.t()).compareTo(Integer.valueOf(detectedActivity4.t())) : iCompareTo;
    }
}
