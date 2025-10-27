package y5;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class d {
    public static String a() {
        String strW = b.I().w();
        if (strW == null) {
            return "";
        }
        return "bearer " + strW;
    }

    public static Map<String, String> b() {
        HashMap map = new HashMap();
        map.put("device-model", b.I().F());
        map.put("device-os", b.I().G());
        map.put("t-network-type", b.I().K());
        map.put("app-package-name", b.I().M());
        map.put("device-os-version", String.valueOf(b.I().L()));
        map.put("device-client-date", String.valueOf(System.currentTimeMillis()));
        map.put("sdk-version", "4.7.5-rc01");
        map.put("dev-platform", "Android");
        map.put("device-imei", b.I().H());
        map.put("User-Agent", b.I().g());
        map.put("developer-key", b.I().A());
        map.put("Content-Type", "application/json; charset=utf-8");
        if (a() != null) {
            map.put("authorization", a());
        }
        if (b.I().i() != null) {
            map.put("t-user-id", b.I().i());
        }
        if (b.I().y() != null) {
            map.put("customer-user-id", b.I().y());
        }
        return map;
    }

    public static Map<String, String> c() {
        HashMap map = new HashMap();
        map.put("device-model", b.I().F());
        map.put("device-os", b.I().G());
        map.put("t-network-type", b.I().K());
        map.put("app-package-name", b.I().M());
        map.put("device-os-version", String.valueOf(b.I().L()));
        map.put("device-client-date", String.valueOf(System.currentTimeMillis()));
        map.put("sdk-version", "4.7.5-rc01");
        map.put("dev-platform", "Android");
        map.put("device-imei", b.I().H());
        map.put("developer-key", b.I().A());
        map.put("Content-Type", "application/json; charset=utf-8");
        if (a() != null) {
            map.put("authorization", a());
        }
        if (b.I().i() != null) {
            map.put("t-user-id", b.I().i());
        }
        if (b.I().y() != null) {
            map.put("customer-user-id", b.I().y());
        }
        return map;
    }
}
