package y5;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class f {
    public static Map<String, String> a(HashMap<String, String> map) {
        HashMap map2 = new HashMap();
        b bVarI = b.I();
        map2.put("secretKey", bVarI.A());
        map2.put("targetPlatform", bVarI.f());
        map2.put("dev-platform", bVarI.B());
        map2.put("app-package-name", bVarI.M());
        map2.put("device-imei", bVarI.H());
        map2.put("osAdvertisingId", bVarI.q());
        map2.put("app_set_id", bVarI.s());
        map2.put("app_set_scope", bVarI.t());
        map2.put("device-model", bVarI.F());
        map2.put("osVersion", String.valueOf(bVarI.L()));
        map2.put("deviceManufacturer", bVarI.E());
        map2.put("networkType", bVarI.K());
        map2.put("carrier", bVarI.x());
        map2.put("sdkVersion", bVarI.a());
        map2.put("osId", bVarI.r());
        if (bVarI.J() != null) {
            map2.put("limitAdTrackingEnabled", String.valueOf(bVarI.J()));
        }
        map2.put("appVersionCode", String.valueOf(bVarI.u()));
        map2.put("appVersionName", bVarI.v());
        map2.put("dataAvailability", String.valueOf(bVarI.z()));
        map2.put("deviceBrand", bVarI.C());
        map2.put("deviceLanguage", bVarI.D());
        map2.put("screenDensity", String.valueOf(bVarI.b()));
        map2.put("screenHeight", String.valueOf(bVarI.c()));
        map2.put("screenOrientation", String.valueOf(bVarI.d()));
        map2.put("screenWidth", String.valueOf(bVarI.e()));
        map2.put("t-user-id", bVarI.i());
        map2.put("customer-user-id", bVarI.y());
        map2.put("device-os", bVarI.G());
        map2.put("device-client-date", String.valueOf(System.currentTimeMillis()));
        map2.put("npa", String.valueOf(b.I().h().getNpa()));
        if (ir.tapsell.sdk.utils.c.a().b(map)) {
            map2.put("extraParams", new com.google.gson.f().r(map));
        }
        return map2;
    }
}
