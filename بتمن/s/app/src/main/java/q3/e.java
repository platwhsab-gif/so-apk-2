package q3;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public enum e {
    PHONE("P"),
    TABLET("T"),
    BROWSER("B");


    /* renamed from: d, reason: collision with root package name */
    private static Map<String, e> f16124d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    private String f16126e;

    static {
        for (e eVar : values()) {
            f16124d.put(eVar.f16126e, eVar);
        }
    }

    e(String str) {
        this.f16126e = str;
    }
}
