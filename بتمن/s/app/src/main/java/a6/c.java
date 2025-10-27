package a6;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiManager;
import android.os.Build;
import java.util.List;

/* loaded from: classes.dex */
public class c extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    private final Context f353a;

    /* renamed from: b, reason: collision with root package name */
    private d f354b;

    public c(Context context) {
        this.f353a = context;
    }

    private WifiManager d() {
        return (WifiManager) this.f353a.getApplicationContext().getSystemService("wifi");
    }

    public WifiManager.WifiLock a() {
        return d().createWifiLock(2, "Tapsell");
    }

    public synchronized void b(d dVar) {
        this.f354b = dVar;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
        intentFilter.addAction("android.net.wifi.SCAN_RESULTS");
        this.f353a.registerReceiver(this, intentFilter);
    }

    public List<ScanResult> c() {
        if (d() == null) {
            return null;
        }
        return d().getScanResults();
    }

    public boolean e() {
        WifiManager wifiManagerD = d();
        boolean zIsWifiEnabled = wifiManagerD.isWifiEnabled();
        return Build.VERSION.SDK_INT >= 18 ? zIsWifiEnabled | wifiManagerD.isScanAlwaysAvailable() : zIsWifiEnabled;
    }

    public void f() {
        try {
            d().startScan();
        } catch (Throwable unused) {
        }
    }

    public void g() {
        try {
            this.f353a.unregisterReceiver(this);
        } catch (IllegalArgumentException unused) {
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        try {
            this.f354b.b(intent);
        } catch (NullPointerException e8) {
            b6.b.p("Error occurred in WifiManagerProxy : ".concat(e8.getMessage()));
        }
    }
}
