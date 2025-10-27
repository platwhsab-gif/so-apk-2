package y5;

import ir.tapsell.sdk.models.requestModels.userExtraInfo.UserExtraInfo;

/* loaded from: classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private static String f19164a;

    /* renamed from: b, reason: collision with root package name */
    private static String f19165b;

    static String a() {
        String str = f19164a;
        if (str == null || str.isEmpty()) {
            j();
        }
        return f19164a;
    }

    static void b(UserExtraInfo userExtraInfo) {
        userExtraInfo.setUserId(ir.tapsell.sdk.c.G().K());
    }

    private static void c(String str) {
        ir.tapsell.sdk.c.G().r(str);
    }

    public static String d() {
        String str = f19165b;
        return str == null ? "" : str;
    }

    public static void e(String str) {
        f19164a = str;
        c(str);
    }

    static String f() {
        return "Android";
    }

    public static void g(String str) {
        f19165b = str;
    }

    static String h() {
        return "4.7.5-rc01";
    }

    public static String i() {
        return "1";
    }

    private static void j() {
        f19164a = ir.tapsell.sdk.c.G().D();
    }
}
