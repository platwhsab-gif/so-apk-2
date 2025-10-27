package android.support.v4.view.accessibility;

import android.view.accessibility.AccessibilityRecord;

/* JADX WARN: Classes with same name are omitted:
  classes.dex
 */
/* loaded from: saba.hawzah.ir.apk:libs/android-support-v4.jar:android/support/v4/view/accessibility/AccessibilityRecordCompatIcsMr1.class */
class AccessibilityRecordCompatIcsMr1 {
    AccessibilityRecordCompatIcsMr1() {
    }

    public static int getMaxScrollX(Object record) {
        return ((AccessibilityRecord) record).getMaxScrollX();
    }

    public static int getMaxScrollY(Object record) {
        return ((AccessibilityRecord) record).getMaxScrollY();
    }

    public static void setMaxScrollX(Object record, int maxScrollX) {
        ((AccessibilityRecord) record).setMaxScrollX(maxScrollX);
    }

    public static void setMaxScrollY(Object record, int maxScrollY) {
        ((AccessibilityRecord) record).setMaxScrollY(maxScrollY);
    }
}
