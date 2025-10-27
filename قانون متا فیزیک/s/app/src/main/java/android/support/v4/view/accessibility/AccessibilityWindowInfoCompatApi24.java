package android.support.v4.view.accessibility;

import android.view.accessibility.AccessibilityWindowInfo;

/* loaded from: classes.dex */
class AccessibilityWindowInfoCompatApi24 {
    AccessibilityWindowInfoCompatApi24() {
    }

    public static CharSequence getTitle(Object info2) {
        return ((AccessibilityWindowInfo) info2).getTitle();
    }

    public static Object getAnchor(Object info2) {
        return ((AccessibilityWindowInfo) info2).getAnchor();
    }
}
