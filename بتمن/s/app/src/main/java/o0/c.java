package o0;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.PowerManager;
import com.evernote.android.job.l;

/* loaded from: classes.dex */
public final class c {
    @TargetApi(17)
    public static a a(Context context) {
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver == null) {
            return a.f15131c;
        }
        float intExtra = intentRegisterReceiver.getIntExtra("level", -1) / intentRegisterReceiver.getIntExtra("scale", -1);
        boolean z8 = false;
        int intExtra2 = intentRegisterReceiver.getIntExtra("plugged", 0);
        if (intExtra2 == 1 || intExtra2 == 2 || (Build.VERSION.SDK_INT >= 17 && intExtra2 == 4)) {
            z8 = true;
        }
        return new a(z8, intExtra);
    }

    public static l.f b(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            return (activeNetworkInfo == null || !activeNetworkInfo.isConnectedOrConnecting()) ? l.f.ANY : !s.a.a(connectivityManager) ? l.f.UNMETERED : activeNetworkInfo.isRoaming() ? l.f.CONNECTED : l.f.NOT_ROAMING;
        } catch (Throwable unused) {
            return l.f.ANY;
        }
    }

    public static boolean c(Context context) {
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        int i8 = Build.VERSION.SDK_INT;
        return i8 >= 23 ? powerManager.isDeviceIdleMode() || !powerManager.isInteractive() : i8 >= 20 ? !powerManager.isInteractive() : !powerManager.isScreenOn();
    }

    public static boolean d() {
        return false;
    }
}
