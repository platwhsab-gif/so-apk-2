package v0;

import android.content.Context;
import android.net.wifi.WifiManager;

/* loaded from: classes.dex */
final class y3 {

    /* renamed from: a, reason: collision with root package name */
    private final WifiManager f17735a;

    /* renamed from: b, reason: collision with root package name */
    private WifiManager.WifiLock f17736b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f17737c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f17738d;

    public y3(Context context) {
        this.f17735a = (WifiManager) context.getApplicationContext().getSystemService("wifi");
    }

    private void c() {
        WifiManager.WifiLock wifiLock = this.f17736b;
        if (wifiLock == null) {
            return;
        }
        if (this.f17737c && this.f17738d) {
            wifiLock.acquire();
        } else {
            wifiLock.release();
        }
    }

    public void a(boolean z8) {
        if (z8 && this.f17736b == null) {
            WifiManager wifiManager = this.f17735a;
            if (wifiManager == null) {
                p2.r.i("WifiLockManager", "WifiManager is null, therefore not creating the WifiLock.");
                return;
            } else {
                WifiManager.WifiLock wifiLockCreateWifiLock = wifiManager.createWifiLock(3, "ExoPlayer:WifiLockManager");
                this.f17736b = wifiLockCreateWifiLock;
                wifiLockCreateWifiLock.setReferenceCounted(false);
            }
        }
        this.f17737c = z8;
        c();
    }

    public void b(boolean z8) {
        this.f17738d = z8;
        c();
    }
}
