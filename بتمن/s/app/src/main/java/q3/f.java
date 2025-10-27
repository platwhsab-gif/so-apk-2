package q3;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public enum f {
    ANDROID("A", "android"),
    IOS("I", "ios");


    /* renamed from: d, reason: collision with root package name */
    private static Map<String, f> f16129d = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public String f16131c;

    /* renamed from: e, reason: collision with root package name */
    private String f16132e;

    static {
        for (f fVar : values()) {
            f16129d.put(fVar.f16132e, fVar);
        }
    }

    f(String str, String str2) {
        this.f16132e = str;
        this.f16131c = str2;
    }
}
