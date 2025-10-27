package g4;

import android.content.Context;
import android.location.Location;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import com.pushpole.sdk.Constants;
import java.util.List;

/* loaded from: classes.dex */
public final class f {

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public String f11804a;

        /* renamed from: b, reason: collision with root package name */
        public String f11805b;
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private WifiManager f11806a;

        public static WifiInfo b(Context context) {
            if (l.a(context, "android.permission.ACCESS_WIFI_STATE")) {
                return ((WifiManager) context.getSystemService("wifi")).getConnectionInfo();
            }
            return null;
        }

        public final d a(Context context) {
            d dVar = new d();
            if (!l.a(context, "android.permission.ACCESS_WIFI_STATE")) {
                return dVar;
            }
            synchronized (this) {
                try {
                    if ((r3.a.b(context).f() || r3.a.b(context).g()) && !r3.a.b(context).e()) {
                        r3.a.b(context).d();
                        wait(5000L);
                    }
                } catch (c | InterruptedException unused) {
                }
            }
            Location locationA = null;
            try {
                locationA = r3.a.b(context).a();
            } catch (c unused2) {
            }
            WifiManager wifiManager = (WifiManager) context.getSystemService("wifi");
            this.f11806a = wifiManager;
            List<ScanResult> scanResults = wifiManager.getScanResults();
            for (int size = scanResults.size() - 1; size >= 0; size--) {
                try {
                    j jVar = new j();
                    jVar.put(Constants.a("\u0086\u0086|w"), scanResults.get(size).SSID);
                    jVar.put(Constants.a("\u0080tv"), scanResults.get(size).BSSID);
                    jVar.n(Constants.a("\u0086|zr\u007fx\u0089x\u007f"), scanResults.get(size).level);
                    jVar.put(Constants.a("\u007ft\u0087"), locationA != null ? String.valueOf(locationA.getLatitude()) : "0");
                    jVar.put(Constants.a("\u007f\u0082\u0081z"), locationA != null ? String.valueOf(locationA.getLongitude()) : "0");
                    jVar.put(Constants.a("\u0087|\u0080x"), String.valueOf(System.currentTimeMillis()));
                    dVar.add(jVar);
                } catch (Exception unused3) {
                }
            }
            return dVar;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x01cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static g4.f.a a() {
        /*
            Method dump skipped, instructions count: 465
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g4.f.a():g4.f$a");
    }

    public static String b(Context context) {
        try {
            if (Build.VERSION.SDK_INT < 22) {
                return "";
            }
            SubscriptionManager subscriptionManagerFrom = SubscriptionManager.from(context);
            return subscriptionManagerFrom.getActiveSubscriptionInfoCount() == 2 ? subscriptionManagerFrom.getActiveSubscriptionInfoList().get(1).getCarrierName().toString() : "";
        } catch (Exception e8) {
            com.pushpole.sdk.internal.log.f.q(e8.getMessage(), new Object[0]);
            return "";
        }
    }

    public static String c(Context context) throws c {
        try {
            if (!l.a(context, "android.permission.ACCESS_NETWORK_STATE")) {
                throw new c("android.permission.ACCESS_NETWORK_STATE");
            }
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            NetworkInfo networkInfo = connectivityManager.getNetworkInfo(1);
            NetworkInfo networkInfo2 = connectivityManager.getNetworkInfo(0);
            if (networkInfo.isConnectedOrConnecting()) {
                return Constants.a("\u008a|y|");
            }
            if (!networkInfo2.isConnectedOrConnecting()) {
                return Constants.a("\u0081\u0082\u0081x");
            }
            switch (((TelephonyManager) context.getSystemService("phone")).getNetworkType()) {
                case 1:
                    return "gprs";
                case 2:
                    return "edge";
                case 3:
                    return "umts";
                case 4:
                    return "cdma";
                case 5:
                    return "evdo 0";
                case 6:
                    return "evdo a";
                case 7:
                    return "1xrtt";
                case 8:
                    return "hsdpa";
                case 9:
                    return "hsupa";
                case 10:
                    return "hspa";
                case 11:
                    return "iden";
                case 12:
                    return "evdo b";
                case 13:
                    return "lte";
                case 14:
                    return "ehrpd";
                case 15:
                    return "hspap";
                default:
                    return "data";
            }
        } catch (Exception e8) {
            com.pushpole.sdk.internal.log.f.q("couldn't get NetworkTypeName", e8);
            return "couldn't get NetworkTypeName";
        }
    }
}
