package j7;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import h7.c;
import i5.j;
import i5.k;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private final h7.a f13552a;

    public a(h7.a aVar) {
        this.f13552a = aVar;
    }

    @SuppressLint({"MissingPermission"})
    public void a(k.d dVar) {
        Activity activity = this.f13552a.f12033k;
        String string = Settings.Secure.getString(activity.getContentResolver(), "android_id");
        if (string.equals("9774d56d682e549c")) {
            string = null;
        }
        if (Build.VERSION.SDK_INT > 28 && string != null) {
            dVar.a(string);
            return;
        }
        TelephonyManager telephonyManager = (TelephonyManager) activity.getSystemService("phone");
        if (!c.a(activity, "android.permission.READ_PHONE_STATE")) {
            dVar.a("requestPermission");
            return;
        }
        String deviceId = telephonyManager.getDeviceId();
        if (deviceId == null) {
            String macAddress = ((WifiManager) activity.getSystemService("wifi")).getConnectionInfo().getMacAddress();
            if (macAddress != null) {
                string = macAddress;
            }
        } else {
            string = deviceId;
        }
        dVar.a(string);
    }

    public void b(Intent intent) {
        if (intent == null || intent.getScheme() == null || !intent.getScheme().equals("hamrahpay")) {
            return;
        }
        this.f13552a.f12040r.c("onHamrahPayVerify", null);
    }

    public void c(int i8, String[] strArr, int[] iArr) {
        k kVar;
        Boolean bool;
        if (i8 == 12) {
            if (iArr.length <= 0 || iArr[0] != 0) {
                kVar = this.f13552a.f12040r;
                bool = Boolean.FALSE;
            } else {
                kVar = this.f13552a.f12040r;
                bool = Boolean.TRUE;
            }
            kVar.c("onRequestPermissionsResult", bool);
        }
    }

    public void d(k.d dVar) {
        androidx.core.app.a.p(this.f13552a.f12033k, new String[]{"android.permission.READ_PHONE_STATE"}, 12);
        dVar.a("requested");
    }

    public void e(j jVar, k.d dVar) {
        String str = (String) jVar.a("method");
        str.hashCode();
        if (str.equals("requestPermission")) {
            d(dVar);
        } else if (str.equals("getUniqueId")) {
            a(dVar);
        } else {
            dVar.a(null);
        }
    }
}
