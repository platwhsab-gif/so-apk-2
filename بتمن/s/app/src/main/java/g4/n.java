package g4;

import android.content.Context;
import android.os.PowerManager;

/* loaded from: classes.dex */
public final class n {
    public static void a(Context context) {
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(805306394, "com.pushpole.sdk.WAKE_LOCK");
        wakeLockNewWakeLock.acquire();
        wakeLockNewWakeLock.release();
    }
}
