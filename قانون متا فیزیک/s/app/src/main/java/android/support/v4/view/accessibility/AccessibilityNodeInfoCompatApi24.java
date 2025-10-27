package android.support.v4.view.accessibility;

import android.view.accessibility.AccessibilityNodeInfo;

/* loaded from: classes.dex */
class AccessibilityNodeInfoCompatApi24 {
    AccessibilityNodeInfoCompatApi24() {
    }

    public static Object getActionSetProgress() {
        return AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS;
    }

    public static int getDrawingOrder(Object info2) {
        return ((AccessibilityNodeInfo) info2).getDrawingOrder();
    }

    public static void setDrawingOrder(Object info2, int drawingOrderInParent) {
        ((AccessibilityNodeInfo) info2).setDrawingOrder(drawingOrderInParent);
    }

    public static boolean isImportantForAccessibility(Object info2) {
        return ((AccessibilityNodeInfo) info2).isImportantForAccessibility();
    }

    public static void setImportantForAccessibility(Object info2, boolean importantForAccessibility) {
        ((AccessibilityNodeInfo) info2).setImportantForAccessibility(importantForAccessibility);
    }
}
