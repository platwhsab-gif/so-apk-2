package ir.tapsell.sdk.utils;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static c f13393a = null;

    /* renamed from: b, reason: collision with root package name */
    public static int f13394b = 5;

    public static synchronized c a() {
        if (f13393a == null) {
            f13393a = new c();
        }
        return f13393a;
    }

    public boolean b(HashMap<String, String> map) {
        return map != null && map.size() > 0;
    }

    public boolean c(HashMap<String, String> map) {
        if (map == null) {
            return true;
        }
        if (map.size() <= f13394b) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry.getKey() == null || entry.getKey().length() > 30 || entry.getValue() == null || entry.getValue().length() > 142) {
                }
            }
            return true;
        }
        return false;
    }
}
