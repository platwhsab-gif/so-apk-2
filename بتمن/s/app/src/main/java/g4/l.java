package g4;

import android.content.Context;

/* loaded from: classes.dex */
public final class l {
    public static boolean a(Context context, String str) {
        return context.checkCallingOrSelfPermission(str) == 0;
    }
}
