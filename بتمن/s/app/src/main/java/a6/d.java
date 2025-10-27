package a6;

import android.content.Context;
import android.content.Intent;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiManager;
import ir.tapsell.sdk.models.requestModels.userExtraInfo.UserExtraInfo;
import ir.tapsell.sdk.models.requestModels.userExtraInfo.WifiInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private final c f355a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f356b;

    /* renamed from: c, reason: collision with root package name */
    private AtomicInteger f357c = new AtomicInteger();

    /* renamed from: d, reason: collision with root package name */
    private WifiManager.WifiLock f358d;

    public d(Context context) {
        this.f355a = new c(context);
    }

    private synchronized void a() {
        try {
            WifiManager.WifiLock wifiLockA = this.f355a.a();
            this.f358d = wifiLockA;
            wifiLockA.acquire();
            if (this.f357c.getAndIncrement() > 1) {
                h();
            } else {
                this.f355a.f();
            }
        } catch (Throwable unused) {
        }
    }

    private void c(ArrayList<ScanResult> arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        UserExtraInfo userExtraInfoH = y5.b.I().h();
        if (userExtraInfoH.wifiList == null) {
            userExtraInfoH.wifiList = new ArrayList();
        }
        userExtraInfoH.wifiList.clear();
        for (int i8 = 0; i8 < arrayList.size(); i8++) {
            WifiInfo wifiInfo = new WifiInfo();
            wifiInfo.BSSID = arrayList.get(i8).BSSID;
            wifiInfo.SSID = arrayList.get(i8).SSID;
            userExtraInfoH.wifiList.add(wifiInfo);
        }
    }

    private static boolean d(ScanResult scanResult) {
        StringBuilder sb;
        String str;
        String string;
        if (b.b(scanResult)) {
            string = "Blocked opt-out SSID";
        } else {
            if (a.b(scanResult)) {
                sb = new StringBuilder();
                str = "Blocked BSSID: ";
            } else {
                if (!b.a(scanResult)) {
                    return true;
                }
                sb = new StringBuilder();
                str = "Blocked SSID: ";
            }
            sb.append(str);
            sb.append(scanResult);
            string = sb.toString();
        }
        b6.b.l(false, "WifiScanner", string);
        return false;
    }

    private synchronized void e() {
        WifiManager.WifiLock wifiLock = this.f358d;
        if (wifiLock == null) {
            return;
        }
        wifiLock.release();
        this.f358d = null;
    }

    private boolean f() {
        return this.f355a.e();
    }

    private synchronized void h() {
        if (this.f356b) {
            this.f355a.g();
        }
        e();
        this.f356b = false;
    }

    void b(Intent intent) {
        List<ScanResult> listC;
        String action = intent.getAction();
        if ("android.net.wifi.WIFI_STATE_CHANGED".equals(action)) {
            if (f()) {
                a();
                return;
            } else {
                e();
                return;
            }
        }
        if (!"android.net.wifi.SCAN_RESULTS".equals(action) || (listC = this.f355a.c()) == null) {
            return;
        }
        ArrayList<ScanResult> arrayList = new ArrayList<>();
        for (ScanResult scanResult : listC) {
            scanResult.BSSID = a.a(scanResult.BSSID);
            if (d(scanResult)) {
                arrayList.add(scanResult);
            }
        }
        c(arrayList);
    }

    public synchronized void g() {
        this.f357c.set(0);
        if (this.f356b) {
            return;
        }
        this.f356b = true;
        if (f()) {
            a();
        }
        this.f355a.b(this);
    }
}
