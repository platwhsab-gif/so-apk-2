package ir.tapsell.sdk.utils;

import android.content.res.Resources;
import android.util.TypedValue;

/* loaded from: classes.dex */
public class h {
    public static float a(Resources resources, float f8) {
        return (f8 * resources.getDisplayMetrics().density) + 0.5f;
    }

    public static float b(Resources resources, float f8) {
        return TypedValue.applyDimension(1, f8, resources.getDisplayMetrics());
    }

    public static float c(Resources resources, float f8) {
        return f8 * resources.getDisplayMetrics().scaledDensity;
    }
}
