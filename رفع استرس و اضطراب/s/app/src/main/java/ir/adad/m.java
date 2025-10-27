package ir.adad;

import android.app.Activity;

/* loaded from: classes.dex */
public final class m {
    static void a(Activity activity, String str, String str2) {
        activity.runOnUiThread(new n(activity, str2, str));
    }

    public static void a(String str) {
        if ("true".equalsIgnoreCase(str)) {
            Adad.setDisabled(true);
        } else {
            Adad.setDisabled(false);
        }
    }
}
