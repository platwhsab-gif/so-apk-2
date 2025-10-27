package android.support.v4.view;

import android.view.ScaleGestureDetector;

/* JADX WARN: Classes with same name are omitted:
  classes.dex
 */
/* loaded from: saba.hawzah.ir.apk:libs/android-support-v4.jar:android/support/v4/view/ScaleGestureDetectorCompatKitKat.class */
class ScaleGestureDetectorCompatKitKat {
    private ScaleGestureDetectorCompatKitKat() {
    }

    public static void setQuickScaleEnabled(Object scaleGestureDetector, boolean enabled) {
        ((ScaleGestureDetector) scaleGestureDetector).setQuickScaleEnabled(enabled);
    }

    public static boolean isQuickScaleEnabled(Object scaleGestureDetector) {
        return ((ScaleGestureDetector) scaleGestureDetector).isQuickScaleEnabled();
    }
}
